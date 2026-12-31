<script lang="ts">
	import { onDestroy } from 'svelte';
	import { writeText } from '@tauri-apps/plugin-clipboard-manager';
	import { isTauri } from '$lib/state';
	import LauncherButton from '../buttons/LauncherButton.svelte';

	type LicenseEntry = {
		name: string;
		version: string;
		license: string;
	};

	type DisplayLicense = {
		name: string;
		version: string;
		key: string;
		text: string;
		label: string;
	};

	export let licenses: LicenseEntry[] = [];
	export let title = 'Third-party licenses';

	let dialog: HTMLDialogElement;
	let query = '';
	let copiedKey = '';
	let copyTimeout: ReturnType<typeof setTimeout> | undefined;

	const detectSingleLicense = (text: string): string => {
		const lower = text.toLowerCase();

		if (lower.includes('gnu affero general public license') && lower.includes('version 3')) {
			return 'AGPL-3.0';
		}
		if (lower.includes('gnu lesser general public license')) {
			if (lower.includes('version 3')) return 'LGPL-3.0';
			if (lower.includes('version 2.1')) return 'LGPL-2.1';
			if (lower.includes('version 2')) return 'LGPL-2.0';
		}
		if (lower.includes('gnu general public license')) {
			if (lower.includes('version 3')) return 'GPL-3.0';
			if (lower.includes('version 2')) return 'GPL-2.0';
		}
		if (lower.includes('apache license') && lower.includes('version 2.0')) return 'Apache-2.0';
		if (lower.includes('mozilla public license') && lower.includes('2.0')) return 'MPL-2.0';
		if (
			lower.includes('mit license') ||
			lower.includes('permission is hereby granted, free of charge, to any person obtaining a copy')
		) {
			return 'MIT';
		}
		if (
			lower.includes('isc license') ||
			lower.includes(
				'permission to use, copy, modify, and/or distribute this software for any purpose'
			)
		) {
			return 'ISC';
		}
		if (
			lower.includes('bsd 3-clause') ||
			(lower.includes('redistribution and use in source and binary forms') &&
				(lower.includes('neither the name of') || lower.includes('may not be used to endorse')))
		) {
			return 'BSD-3-Clause';
		}
		if (
			lower.includes('bsd 2-clause') ||
			lower.includes('redistribution and use in source and binary forms')
		) {
			return 'BSD-2-Clause';
		}
		if (
			lower.includes('this is free and unencumbered software released into the public domain') ||
			lower.includes('the unlicense')
		) {
			return 'Unlicense';
		}
		if (
			lower.includes('cc0 1.0') ||
			(lower.includes('creative commons') && lower.includes('cc0'))
		) {
			return 'CC0-1.0';
		}
		if (lower.includes('do what the fuck you want to public license')) return 'WTFPL';
		if (lower.includes('zlib license')) return 'Zlib';
		if (lower.includes('business source license')) return 'BSL';
		if (lower.includes('python software foundation license')) return 'PSF-2.0';

		return '';
	};

	const detectLicense = (text: string): string => {
		if (text.trim() === '' || text.trim().toLowerCase() === 'unknown') return 'Unknown';

		const labels = [
			...new Set(
				text
					.split(/\n---\n/)
					.map((part) => detectSingleLicense(part))
					.filter(Boolean)
			)
		];

		return labels.slice(0, 2).join(' · ');
	};

	$: sortedLicenses = licenses
		.map((license) => {
			const text = license.license || 'Unknown';

			return {
				name: license.name,
				version: license.version,
				text,
				key: `${license.name}@${license.version}`,
				label: detectLicense(text)
			};
		})
		.sort(
			(a, b) =>
				a.name.localeCompare(b.name, undefined, { sensitivity: 'base' }) ||
				a.version.localeCompare(b.version)
		);

	$: normalizedQuery = query.trim().toLowerCase();
	$: filterTokens = normalizedQuery.split(/\s+/).filter(Boolean);
	$: filteredLicenses =
		filterTokens.length === 0
			? sortedLicenses
			: sortedLicenses.filter((license) => {
					const haystack =
						`${license.name} ${license.version} ${license.label} ${license.text}`.toLowerCase();
					return filterTokens.every((token) => haystack.includes(token));
				});

	$: countLabel =
		filteredLicenses.length === sortedLicenses.length
			? `${sortedLicenses.length} ${sortedLicenses.length === 1 ? 'dependency' : 'dependencies'}`
			: `${filteredLicenses.length} of ${sortedLicenses.length} dependencies`;

	const resetState = () => {
		query = '';
		copiedKey = '';
		clearTimeout(copyTimeout);
	};

	export const open = () => {
		resetState();
		dialog.show();
	};
	export const close = () => dialog.close();
	export const isOpen = () => dialog.open;
	export const toggle = () => (dialog.open ? close() : open());
	export const openModal = () => {
		resetState();
		dialog.showModal();
	};

	const onClick = (e: MouseEvent) => {
		if (e.target === e.currentTarget) close();
	};

	const copyLicense = async (license: DisplayLicense) => {
		try {
			if (isTauri) await writeText(license.text);
			else await navigator.clipboard.writeText(license.text);

			copiedKey = license.key;
			clearTimeout(copyTimeout);
			copyTimeout = setTimeout(() => (copiedKey = ''), 1600);
		} catch (err) {
			console.error('Failed to copy license text', err);
		}
	};

	onDestroy(() => clearTimeout(copyTimeout));
</script>

<!-- svelte-ignore a11y-no-noninteractive-element-interactions a11y-click-events-have-key-events -->
<dialog
	bind:this={dialog}
	on:click={onClick}
	aria-label={title}
	class="m-auto max-h-none w-[calc(100vw_-_1.5rem)] max-w-[52rem] overflow-visible border-0 bg-transparent p-0 text-white backdrop:bg-black/60 md:w-[52rem]"
>
	<div
		class="flex max-h-[85dvh] flex-col overflow-hidden rounded-md border border-surface-separator bg-surface-background shadow-xl"
	>
		<div class="shrink-0 border-b border-surface-separator px-4 pb-3 pt-4 font-minecraft">
			<h2 class="font-minecraft-title text-2xl leading-tight">{title}</h2>
			<p class="mt-1 text-xs text-[#aeaeae]">{countLabel}</p>
			<div class="relative mt-3">
				<svg
					class="pointer-events-none absolute left-2.5 top-1/2 h-4 w-4 -translate-y-1/2 text-[#7a7a7a]"
					viewBox="0 0 20 20"
					fill="none"
					stroke="currentColor"
					stroke-width="1.5"
					aria-hidden="true"
				>
					<circle cx="8.5" cy="8.5" r="5.5" />
					<path d="m13 13 4 4" stroke-linecap="round" />
				</svg>
				<input
					bind:value={query}
					type="text"
					placeholder="Search name, version or license..."
					aria-label="Search licenses"
					class="w-full rounded-sm border-2 border-[#0dd166] bg-[#0e0e0e] py-1.5 pl-9 pr-8 text-sm text-white placeholder:text-[#7a7a7a] focus:border-white focus:outline-none"
				/>
				{#if query}
					<button
						type="button"
						aria-label="Clear search"
						class="absolute right-1.5 top-1/2 flex h-6 w-6 -translate-y-1/2 items-center justify-center rounded-sm text-lg leading-none text-[#aeaeae] hover:bg-[#353535] hover:text-white"
						on:click={() => (query = '')}
					>
						&times;
					</button>
				{/if}
			</div>
		</div>

		<div class="min-h-0 flex-1 overflow-y-auto px-4 py-3">
			{#if licenses.length === 0}
				<p class="py-8 text-center text-sm text-[#aeaeae]">
					No third-party license information is available.
				</p>
			{:else if filteredLicenses.length === 0}
				<div class="flex flex-col items-center gap-3 py-8 text-center">
					<p class="text-sm text-[#aeaeae]">No licenses match “{query.trim()}”.</p>
					<LauncherButton text="Clear search" type="secondary" on:click={() => (query = '')} />
				</div>
			{:else}
				<div class="flex flex-col gap-2">
					{#each filteredLicenses as license (license.key)}
						<details
							class="group shrink-0 overflow-hidden rounded-sm border border-surface-separator bg-[#191919] open:bg-[#1c1c1c]"
						>
							<summary
								class="flex cursor-pointer select-none list-none items-center gap-3 px-3 py-2 hover:bg-[#252525] focus-visible:outline focus-visible:outline-1 focus-visible:outline-mc-light-green [&::-webkit-details-marker]:hidden"
							>
								<svg
									class="h-3.5 w-3.5 shrink-0 text-[#aeaeae] transition-transform duration-100 group-open:rotate-90"
									viewBox="0 0 20 20"
									fill="none"
									stroke="currentColor"
									stroke-width="2"
									aria-hidden="true"
								>
									<path d="m7 4 6 6-6 6" stroke-linecap="round" stroke-linejoin="round" />
								</svg>
								<span class="min-w-0 flex-1 truncate font-minecraft text-sm text-white">
									{license.name}
								</span>
								<span class="shrink-0 font-minecraft text-[10px] text-[#aeaeae]">
									v{license.version}
								</span>
								{#if license.label}
									<span
										class="shrink-0 rounded-sm border px-1.5 py-0.5 font-minecraft text-[9px] uppercase tracking-wide {license.label ===
										'Unknown'
											? 'border-red-400/30 bg-red-400/10 text-red-300'
											: 'border-surface-separator bg-surface-background text-mc-light-gray'}"
									>
										{license.label}
									</span>
								{/if}
							</summary>

							<div class="border-t border-surface-separator p-3">
								<div class="mb-2 flex items-center justify-between gap-2">
									<span class="font-minecraft text-[10px] uppercase tracking-wide text-[#aeaeae]">
										License text
									</span>
									<button
										type="button"
										class="rounded-sm border border-black bg-[#404040] px-2 py-1 font-minecraft text-[10px] text-[#d6d6d6] transition-colors hover:bg-[#505050]"
										aria-label={`Copy license text for ${license.name}`}
										on:click={() => copyLicense(license)}
									>
										{copiedKey === license.key ? 'Copied!' : 'Copy'}
									</button>
								</div>
								<pre
									class="max-h-72 select-text overflow-auto whitespace-pre-wrap break-words rounded-sm border border-surface-separator bg-surface-background p-3 font-mono text-xs leading-relaxed text-mc-light-gray">{license.text}</pre>
							</div>
						</details>
					{/each}
				</div>
			{/if}
		</div>

		<div
			class="flex shrink-0 items-center justify-between gap-3 border-t border-surface-separator px-4 py-3 font-minecraft"
		>
			<span class="hidden text-[10px] text-[#7a7a7a] sm:inline">Press Esc to close</span>
			<LauncherButton
				text="Close"
				type="tertiary"
				classes="ml-auto font-bold text-white"
				on:click={() => {
					close();
				}}
			/>
		</div>
	</div>
</dialog>

<style lang="postcss">
	dialog {
		transition:
			display 0.1s allow-discrete,
			overlay 0.1s allow-discrete;

		animation: open 0.1s forwards;
	}

	dialog:not([open]) {
		animation: close 0.1s forwards;
	}

	summary::-webkit-details-marker {
		display: none;
	}

	@keyframes open {
		from {
			opacity: 0;
			transform: translateY(-2%);
		}
		to {
			opacity: 1;
			transform: translateY(0);
		}
	}

	@keyframes close {
		from {
			opacity: 1;
			transform: translateY(0);
		}
		to {
			opacity: 0;
			transform: translateY(-2%);
		}
	}
</style>
