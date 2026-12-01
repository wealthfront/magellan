package com.wealthfront.magellan.sample.migration

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph

interface AppGraph {

  fun inject(activity: MainActivity)
  fun inject(expedition: Expedition)
}

@DependencyGraph(
  AppScope::class,
  bindingContainers = [AppBindings::class, DogApiBindings::class, ToolbarHelperBindings::class]
)
interface SampleAppGraph : AppGraph
