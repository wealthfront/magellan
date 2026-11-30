package com.wealthfront.magellan.sample.advanced

import com.wealthfront.magellan.sample.advanced.api.ApiClient
import com.wealthfront.magellan.sample.advanced.cerealcollection.BrowseCollectionJourney
import com.wealthfront.magellan.sample.advanced.designcereal.DesignCerealJourney
import com.wealthfront.magellan.sample.advanced.ordertickets.OrderTicketsBasketStep
import com.wealthfront.magellan.sample.advanced.ordertickets.OrderTicketsConfirmationStep
import com.wealthfront.magellan.sample.advanced.ordertickets.OrderTicketsSuccessStep
import com.wealthfront.magellan.sample.advanced.paymentinfo.PaymentInfoJourney
import com.wealthfront.magellan.sample.advanced.suggestexhibit.SuggestConfirmationStep
import com.wealthfront.magellan.sample.advanced.suggestexhibit.SuggestExhibitJourney
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@DependencyGraph(AppScope::class)
interface AppGraph {

  fun inject(mainActivity: MainActivity)

  fun inject(mainMenuStep: MainMenuStep)

  fun inject(orderTicketsBasketStep: OrderTicketsBasketStep)

  fun inject(orderTicketsSuccessStep: OrderTicketsSuccessStep)

  fun inject(orderTicketsConfirmationStep: OrderTicketsConfirmationStep)

  fun inject(suggestExhibitJourney: SuggestExhibitJourney)

  fun inject(suggestConfirmationStep: SuggestConfirmationStep)

  fun inject(paymentInfoJourney: PaymentInfoJourney)

  fun inject(designCerealJourney: DesignCerealJourney)

  fun inject(journey: BrowseCollectionJourney)

  @Provides
  @SingleIn(AppScope::class)
  fun provideRootJourney(): RootJourney {
    return RootJourney()
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideApiClient(): ApiClient {
    return ApiClient.buildClient()
  }

  @Provides
  @SingleIn(AppScope::class)
  fun provideToolbarHelper(): ToolbarHelper {
    return ToolbarHelper()
  }
}
