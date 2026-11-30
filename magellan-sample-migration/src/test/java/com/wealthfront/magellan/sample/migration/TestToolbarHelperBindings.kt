package com.wealthfront.magellan.sample.migration

import com.wealthfront.magellan.sample.migration.toolbar.ToolbarHelper
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import io.mockk.mockk

@BindingContainer
object TestToolbarHelperBindings {

  @Provides
  @SingleIn(AppScope::class)
  fun provideToolbarHelper(): ToolbarHelper {
    return mockk<ToolbarHelper>(relaxed = true)
  }
}
