<script lang="ts">
	export let tabs: string[];
	export let tabsContents: string[];
	export let currentTab: string = tabs[0];

	import hljs from 'highlight.js/lib/core';
	import java from 'highlight.js/lib/languages/java';
	import kotlin from 'highlight.js/lib/languages/kotlin';
	import gradle from 'highlight.js/lib/languages/gradle';
	import maven from 'highlight.js/lib/languages/xml';

	hljs.registerLanguage('java', java);
	hljs.registerLanguage('kotlin', kotlin);
	hljs.registerLanguage('gradle groovy', gradle);
	hljs.registerLanguage('gradle kotlin', gradle);
	hljs.registerLanguage('maven', maven);
</script>

<div
	class="my-4 overflow-hidden rounded-lg border border-[#343434] bg-[#181818] text-sm text-white"
>
	<div class="flex flex-wrap gap-1 border-b border-[#343434] bg-[#222] px-2 pt-2">
		{#each tabs as tab}
			<button
				type="button"
				class="rounded-t-md px-3 py-1.5 text-xs font-medium transition-colors {currentTab === tab
					? 'bg-[#2f2f2f] text-white'
					: 'text-[#a3a3a3] hover:bg-[#292929] hover:text-white'}"
				on:click={() => (currentTab = tab)}
			>
				{tab}
			</button>
		{/each}
	</div>
	{#key currentTab}
		<pre class="m-0 overflow-x-auto p-4 font-cascadia text-[13px] leading-relaxed"><code
				class="language-{currentTab}"
				>{@html hljs.highlight(tabsContents[tabs.indexOf(currentTab)], { language: currentTab })
					.value}</code
			></pre>
	{/key}
</div>
