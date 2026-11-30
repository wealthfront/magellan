package com.wealthfront.magellan.sample.migration

import android.content.Context
import com.wealthfront.magellan.LegacyJourney
import com.wealthfront.magellan.lifecycle.attachFieldToLifecycle
import com.wealthfront.magellan.lifecycle.attachLateinitFieldToLifecycle
import com.wealthfront.magellan.navigation.LoggingNavigableListener
import com.wealthfront.magellan.sample.migration.SampleApplication.Companion.app
import com.wealthfront.magellan.sample.migration.databinding.ExpeditionBinding
import com.wealthfront.magellan.sample.migration.tide.DogDetailsScreenFactory
import com.wealthfront.magellan.sample.migration.tide.DogListStepFactory
import com.wealthfront.magellan.sample.migration.toolbar.ToolbarHelper
import dev.zacsweers.metro.Inject

class Expedition : LegacyJourney<ExpeditionBinding>(
  ExpeditionBinding::inflate,
  ExpeditionBinding::container
) {

  var navListener: LoggingNavigableListener by attachLateinitFieldToLifecycle()
  @Inject lateinit var toolbarHelper: ToolbarHelper
  @Inject lateinit var dogDetailsScreenFactory: DogDetailsScreenFactory
  @Inject lateinit var dogListStepFactory: DogListStepFactory
  private val lifecycleMetricsListener by attachFieldToLifecycle(LifecycleMetricsListener())

  @Inject
  private fun injectNavListener(navListener: LoggingNavigableListener) {
    this.navListener = navListener
  }

  override fun onCreate(context: Context) {
    app(context).injector().inject(this)
    attachToLifecycle(toolbarHelper)
  }

  override fun onShow(context: Context, binding: ExpeditionBinding) {
    toolbarHelper.init(viewBinding!!.menu, navigator)
    navigator.showNow(dogListStepFactory.create(::goToDetailsScreen))
  }

  override fun onDestroy(context: Context) {
    removeFromLifecycle(toolbarHelper)
  }

  private fun goToDetailsScreen(name: String) {
    navigator.show(dogDetailsScreenFactory.create(name))
  }
}
