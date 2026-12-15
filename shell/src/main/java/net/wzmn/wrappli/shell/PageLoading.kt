package net.wzmn.wrappli.shell

/** Loading decisions shared by the main page and site popups. Views own the delay and fade. */
class PageLoading {
    private var everPainted = false
    private var delayElapsed = false
    private var failed = false
    var isLoading = false
        private set

    var lineProgress = 0
        private set

    val showCover: Boolean get() = !everPainted && isLoading
    val showLine: Boolean get() = isLoading && delayElapsed && lineProgress < 100

    fun onStart() {
        if (!isLoading) {
            lineProgress = 0
            delayElapsed = false
            failed = false
        }
        isLoading = true
    }

    fun onProgress(progress: Int) { lineProgress = progress.coerceIn(0, 100) }
    fun onDelayElapsed() { delayElapsed = true }
    fun onPaint() { everPainted = true }

    fun onFinish() {
        if (!failed) everPainted = true
        isLoading = false
        lineProgress = 100
    }

    fun onError() { failed = true; isLoading = false }
}
