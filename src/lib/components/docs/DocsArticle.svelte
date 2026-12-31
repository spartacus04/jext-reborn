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
		<article class="mx-auto w-full max-w-4xl px-4 py-6 text-white md:px-8 md:py-8">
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
