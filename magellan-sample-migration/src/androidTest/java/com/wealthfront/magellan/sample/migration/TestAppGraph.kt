package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.sample.migration.uitest.NavigationTest
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph

@DependencyGraph(
  AppScope::class,
  bindingContainers = [AppBindings::class, ToolbarHelperBindings::class, TestDogApiBindings::class]
)
interface TestAppGraph : AppGraph {

  fun inject(test: NavigationTest)
}
