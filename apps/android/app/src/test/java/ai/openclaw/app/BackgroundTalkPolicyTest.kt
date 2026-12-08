package ai.openclaw.app

import org.junit.Assert.assertEquals
import org.junit.Test

class BackgroundTalkPolicyTest {
  @Test
  fun onlyOptedInContinuousTalkWithLiveMicrophoneServiceSurvives() {
    for (mode in VoiceCaptureMode.entries) {
      for (enabled in listOf(false, true)) {
        for (running in listOf(false, true)) {
          for (serviceReady in listOf(false, true)) {
            assertEquals(
              mode == VoiceCaptureMode.TalkMode && enabled && running && serviceReady,
              retainBackgroundTalk(enabled, mode, running, serviceReady),
            )
          }
        }
      }
    }
  }
}
