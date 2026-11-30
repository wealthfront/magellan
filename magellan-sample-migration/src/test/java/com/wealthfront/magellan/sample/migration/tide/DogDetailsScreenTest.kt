package com.wealthfront.magellan.sample.migration.tide

import android.app.Application
import android.content.Context
import android.os.Looper.getMainLooper
import androidx.activity.ComponentActivity
import androidx.test.core.app.ApplicationProvider
import com.wealthfront.magellan.lifecycle.LifecycleState
import com.wealthfront.magellan.lifecycle.transitionToState
import com.wealthfront.magellan.sample.migration.AppGraphContainer
import com.wealthfront.magellan.sample.migration.TestAppGraph
import com.wealthfront.magellan.sample.migration.api.DogImageResponse
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric.buildActivity
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf

@RunWith(RobolectricTestRunner::class)
class DogDetailsScreenTest {

  private lateinit var screen: DogDetailsScreen
  private val activity = buildActivity(ComponentActivity::class.java).get()
  private val breedData = DogImageResponse(
    message = "image-url",
    status = "success"
  )

  private val dogDetailsView = mockk<DogDetailsView>(relaxed = true)

  @Before
  fun setup() {
    val context = ApplicationProvider.getApplicationContext<Application>()
    val graph = ((context as AppGraphContainer).injector() as TestAppGraph)

    screen = object : DogDetailsScreen(
      graph.api,
      graph.toolbarHelper,
      "robotic"
    ) {
      override fun createView(context: Context): DogDetailsView {
        super.createView(context)
        return dogDetailsView
      }
    }

    coEvery { graph.api.getRandomImageForBreed("robotic") } returns breedData
  }

  @Test
  fun fetchesDogBreedOnShow() {
    screen.transitionToState(LifecycleState.Shown(activity))
    shadowOf(getMainLooper()).idle()
    verify { dogDetailsView.setDogPic("image-url") }
  }
}
