package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.sample.migration.toolbar.ToolbarHelper
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@BindingContainer
object ToolbarHelperBindings {

  @Provides
  @SingleIn(AppScope::class)
  fun provideToolbarHelper(): ToolbarHelper {
    return ToolbarHelper()
  }
}
