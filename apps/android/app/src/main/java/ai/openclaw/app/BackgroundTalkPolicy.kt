package ai.openclaw.app

/** Keep only continuous Talk already running under an admitted microphone foreground service. */
internal fun retainBackgroundTalk(
  enabled: Boolean,
  mode: VoiceCaptureMode,
  talkRunning: Boolean,
  microphoneServiceReady: Boolean,
): Boolean = enabled && mode == VoiceCaptureMode.TalkMode && talkRunning && microphoneServiceReady
