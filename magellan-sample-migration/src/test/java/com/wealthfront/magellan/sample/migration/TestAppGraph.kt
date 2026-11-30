package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.sample.migration.api.DogApi
import com.wealthfront.magellan.sample.migration.tide.DogListStepFactory
import com.wealthfront.magellan.sample.migration.toolbar.ToolbarHelper
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph

@DependencyGraph(
  AppScope::class,
  bindingContainers = [AppBindings::class, TestDogApiBindings::class, TestToolbarHelperBindings::class]
)
interface TestAppGraph : AppGraph {

  val toolbarHelper: ToolbarHelper
  val api: DogApi
  val dogListStepFactory: DogListStepFactory
}
