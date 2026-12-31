<script lang="ts">
	import { base } from '$app/paths';
	import { undo } from '$lib/assets';

	export let title: string;
</script>

<svelte:head>
	<title>{title} | JEXT Documentation</title>
</svelte:head>

<div class="flex h-full min-w-0 w-full flex-col bg-[#131313]">
	<header
		class="flex shrink-0 items-center gap-3 border-b border-surface-separator bg-surface-background px-4 py-3"
	>
		<a
			href="{base}/docs"
			aria-label="Back to documentation"
			title="Back to documentation"
			class="group flex h-8 w-8 shrink-0 items-center justify-center rounded-sm border border-surface-separator bg-[#191919] transition-colors hover:border-[#0dd166] hover:bg-[#242424]"
		>
			<img
				src={undo}
				alt=""
				class="h-4 w-4 opacity-80 transition-opacity group-hover:opacity-100"
			/>
		</a>
		<div class="min-w-0">
			<a
				href="{base}/docs"
				class="font-minecraft text-[10px] uppercase tracking-wider text-[#8a8a8a] transition-colors hover:text-[#aeaeae]"
			>
				Documentation
			</a>
			<b class="block truncate font-minecraft text-xs uppercase text-white">{title}</b>
		</div>
	</header>

	<div class="min-h-0 flex-1 overflow-y-auto overflow-x-hidden">
		<article class="docs-article mx-auto w-full max-w-4xl px-4 py-6 text-[#d4d4d4] md:px-8 md:py-8">
			<slot />

			<div class="mt-10 border-t border-surface-separator pt-4">
				<a
					href="{base}/docs"
					class="inline-flex items-center gap-2 font-minecraft text-xs text-[#aeaeae] transition-colors hover:text-white"
				>
					<img src={undo} alt="" class="h-3.5 w-3.5" />
					Back to all documentation
				</a>
			</div>
		</article>
	</div>
</div>

<style>
	.docs-article {
		font-size: 1rem;
		line-height: 1.75;
	}

	.docs-article :global(p) {
		margin: 0 0 1rem;
		color: #d4d4d4;
	}

	.docs-article :global(a) {
		color: #7cc4ff;
		text-decoration: underline;
		text-decoration-color: rgba(124, 196, 255, 0.45);
		text-underline-offset: 2px;
		transition: color 0.15s ease;
	}

	.docs-article :global(a:hover) {
		color: #bae6fd;
		text-decoration-color: currentColor;
	}

	.docs-article :global(strong),
	.docs-article :global(b) {
		color: #fff;
	}

	.docs-article :global(h1),
	.docs-article :global(h2) {
		margin: 2.5rem 0 1rem;
		padding-bottom: 0.55rem;
		border-bottom: 1px solid #303030;
		color: #fff;
		font-size: 1.55rem;
		font-weight: 700;
		line-height: 1.3;
		letter-spacing: -0.01em;
	}

	.docs-article > :global(h1:first-child),
	.docs-article > :global(h2:first-child) {
		margin-top: 0;
	}

	.docs-article :global(h3) {
		margin: 2rem 0 0.8rem;
		padding-left: 0.75rem;
		border-left: 3px solid #1f8a5b;
		color: #f5f5f5;
		font-size: 1.15rem;
		font-weight: 600;
		line-height: 1.4;
	}

	.docs-article :global(h4) {
		margin: 0 0 0.75rem;
		color: #fff;
		font-size: 1.15rem;
		font-weight: 700;
		line-height: 1.4;
	}

	.docs-article :global(h5) {
		margin: 1.1rem 0 0.4rem;
		color: #a3a3a3;
		font-size: 0.78rem;
		font-weight: 700;
		line-height: 1.4;
		letter-spacing: 0.08em;
		text-transform: uppercase;
	}

	.docs-article :global(ul),
	.docs-article :global(ol) {
		margin: 1rem 0;
		padding-left: 1.5rem;
	}

	.docs-article :global(ul) {
		list-style: disc;
	}

	.docs-article :global(ol) {
		list-style: decimal;
	}

	.docs-article :global(li) {
		margin: 0.45rem 0;
		padding-left: 0.15rem;
		color: #d4d4d4;
	}

	.docs-article :global(li::marker) {
		color: #4ade80;
	}

	.docs-article :global(blockquote) {
		margin: 0.35rem 0 1rem;
		color: #c9c9c9;
	}

	.docs-article :global(code) {
		padding: 0.1rem 0.35rem;
		border: 1px solid #3a3a3a;
		border-radius: 0.3rem;
		background: #242424;
		color: #93c5fd;
		font-family: 'Cascadia Code', ui-monospace, SFMono-Regular, Menlo, monospace;
		font-size: 0.85em;
		overflow-wrap: anywhere;
	}

	.docs-article :global(pre) {
		overflow-x: auto;
		font-family: 'Cascadia Code', ui-monospace, SFMono-Regular, Menlo, monospace;
	}

	.docs-article :global(pre code) {
		padding: 0;
		border: 0;
		border-radius: 0;
		background: transparent;
		color: inherit;
		font-size: inherit;
		overflow-wrap: normal;
	}

	.docs-article :global(.docs-pre) {
		margin: 1rem 0;
		padding: 1rem 1.15rem;
		border: 1px solid #343434;
		border-radius: 0.6rem;
		background: #181818;
		color: #e5e7eb;
		font-size: 0.86rem;
		line-height: 1.65;
	}

	.docs-article :global(.docs-table-wrap) {
		margin: 1rem 0;
		overflow-x: auto;
		border: 1px solid #343434;
		border-radius: 0.6rem;
		background: #181818;
	}

	.docs-article :global(table) {
		width: 100%;
		margin: 1rem 0;
		border: 1px solid #343434;
		border-collapse: collapse;
		background: #181818;
		color: #d4d4d4;
		font-size: 0.92rem;
		line-height: 1.55;
	}

	.docs-article :global(.docs-table-wrap table) {
		min-width: 44rem;
		margin: 0;
		border: 0;
		border-radius: 0;
	}

	.docs-article :global(thead) {
		background: #232323;
	}

	.docs-article :global(th) {
		padding: 0.7rem 0.85rem;
		border: 0;
		border-bottom: 1px solid #3d3d3d;
		color: #d4d4d4;
		font-size: 0.78rem;
		font-weight: 700;
		line-height: 1.4;
		letter-spacing: 0.04em;
		text-align: left;
		text-transform: uppercase;
		vertical-align: top;
	}

	.docs-article :global(td) {
		padding: 0.7rem 0.85rem;
		border: 0;
		border-bottom: 1px solid #2c2c2c;
		color: #d4d4d4;
		line-height: 1.55;
		vertical-align: top;
	}

	.docs-article :global(tbody tr:nth-child(even)) {
		background: #1d1d1d;
	}

	.docs-article :global(tbody tr:last-child td) {
		border-bottom: 0;
	}

	.docs-article :global(.docs-callout) {
		display: flex;
		align-items: flex-start;
		gap: 1rem;
		margin: 1.25rem 0;
		padding: 1rem 1.15rem;
		border: 1px solid #3a3a3a;
		border-left-width: 4px;
		border-radius: 0.55rem;
		background: #1c1c1c;
		color: #e5e5e5;
		line-height: 1.65;
	}

	.docs-article :global(.docs-callout > img),
	.docs-article :global(.docs-callout > div > img) {
		flex: 0 0 auto;
		width: 1.75rem;
		height: 1.75rem;
		margin-top: 0.1rem;
		object-fit: contain;
	}

	.docs-article :global(.docs-callout > div) {
		flex: 1;
		min-width: 0;
	}

	.docs-article :global(.docs-callout p) {
		margin-bottom: 0.5rem;
		color: inherit;
	}

	.docs-article :global(.docs-callout p:last-child) {
		margin-bottom: 0;
	}

	.docs-article :global(.docs-callout a) {
		color: #93c5fd;
	}

	.docs-article :global(.docs-callout-warning) {
		border-color: #6b4421;
		border-left-color: #f59e0b;
		background: #231915;
	}

	.docs-article :global(.docs-callout-tip) {
		border-color: #246147;
		border-left-color: #0dd166;
		background: #12231b;
	}

	.docs-article :global(.docs-callout-info) {
		border-color: #24537d;
		border-left-color: #38bdf8;
		background: #132131;
	}

	.docs-article :global(.endpoint-card) {
		margin: 1rem 0;
		padding: 1.15rem 1.25rem;
		border: 1px solid #353535;
		border-radius: 0.65rem;
		background: #181818;
	}

	.docs-article :global(.endpoint-card h4) {
		display: flex;
		flex-wrap: wrap;
		align-items: center;
		gap: 0.5rem;
		margin: 0 0 0.6rem;
		font-family: 'Cascadia Code', ui-monospace, SFMono-Regular, Menlo, monospace;
		font-size: 1.05rem;
	}

	.docs-article :global(.endpoint-card h4 b) {
		display: inline-flex;
		align-items: center;
		justify-content: center;
		min-width: 3.25rem;
		padding: 0.15rem 0.45rem;
		border: 1px solid #3a3a3a;
		border-radius: 0.3rem;
		background: #242424;
		font-size: 0.75rem;
		letter-spacing: 0.03em;
	}
</style>
