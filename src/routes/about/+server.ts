import fs from 'node:fs';
import child_process from 'node:child_process';
import toml from 'toml';
import { json } from '@sveltejs/kit';

export const prerender = true;

const getJsDependencies = () => {
    const { dependencies, devDependencies } = JSON.parse(fs.readFileSync('package.json', 'utf8'))

    const jsDependenciesTitles = Object.keys({ ...dependencies, ...devDependencies })

    return jsDependenciesTitles.map((name: string) => {
        const { version } = JSON.parse(fs.readFileSync(`node_modules/${name}/package.json`, 'utf8'))
        
        const licenseFiles = fs.readdirSync(`node_modules/${name}`).filter((file: string) => file.match(/license/i))

        const license = licenseFiles.map((file: string) => fs.readFileSync(`node_modules/${name}/${file}`, 'utf8')).join('\n---\n')

        return {
            name,
            version,
            license: license.length > 0 ? license : 'Unknown',
        }
    })
}

const getRustDependencies = () => {
    const data = toml.parse(fs.readFileSync('src-tauri/Cargo.toml', 'utf8'))

    const dependencies = Object.assign({ ...data.dependencies, ...data['build-dependencies'] })

    const userPath = process.env.HOME || process.env.USERPROFILE

    const cargoRegistryPath = `${userPath}/.cargo/registry/src`

    if (!userPath || !fs.existsSync(cargoRegistryPath)) {
        return []
    }

    const registries = fs.readdirSync(cargoRegistryPath).filter((registry: string) =>
        fs.statSync(`${cargoRegistryPath}/${registry}`).isDirectory()
    )

    if (registries.length === 0) {
        return []
    }

    const rustDependencies = []

    for (const key in dependencies) {
        const version = typeof dependencies[key] === 'string' ? dependencies[key] : dependencies[key].version

        let registry: string | undefined
        let dependencyPath: string | undefined

        for (const candidateRegistry of registries) {
            const registryPath = `${cargoRegistryPath}/${candidateRegistry}`

            const match = fs.readdirSync(registryPath).find((file: string) =>
                file.startsWith(`${key}-${version}`)
            )

            if (match) {
                registry = candidateRegistry
                dependencyPath = match
                break
            }
        }

        if (!registry || !dependencyPath) {
            rustDependencies.push({
                name: key,
                version,
                license: 'Unknown',
            })
            continue
        }

        const dependencyDir = `${cargoRegistryPath}/${registry}/${dependencyPath}`

        const licenseFiles = fs.readdirSync(dependencyDir).filter((file: string) => file.match(/license/i))

        const license = licenseFiles.map((file: string) => fs.readFileSync(`${dependencyDir}/${file}`, 'utf8')).join('\n---\n')

        rustDependencies.push({
            name: key,
            version,
            license: license.length > 0 ? license : 'Unknown',
        })
    }

    return rustDependencies
}

const executeCommand = async (command: string) : Promise<string> => {
    return new Promise((resolve, reject) => {
        child_process.exec(command, (error, stdout) => {
            if (error) {
                reject(error);
            }
            resolve(stdout.trim());
        });
    });
}

export const GET = async () => {
    const webuiVersion = JSON.parse(fs.readFileSync('package.json', 'utf8')).version
    const desktopVersion = JSON.parse(fs.readFileSync('src-tauri/tauri.conf.json', 'utf8')).version
    const commit = await executeCommand('git rev-parse HEAD');
    const date = await executeCommand('git --no-pager log -1 --pretty="format:%cd" --date="format:%Y-%m-%d %H:%M:%S"');

    return json({
        webuiVersion,
        desktopVersion,
        commit,
        date: new Date(date).toLocaleString('en-US', { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric', hour: 'numeric', minute: 'numeric', second: 'numeric', hour12: true }),
        jsLicenses: getJsDependencies(),
        rustLicenses: getRustDependencies(),
    })
}