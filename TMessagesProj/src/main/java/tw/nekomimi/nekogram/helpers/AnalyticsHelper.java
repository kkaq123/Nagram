package tw.nekomimi.nekogram.helpers;

import android.app.Application;

// XAgram: crash reporting is disabled in this personal build.
// Kept as a no-op so existing call sites compile unchanged.
public class AnalyticsHelper {
    public static boolean loaded = false;

    public static void start(Application application) {
        loaded = false;
    }

    public static void captureException(Throwable e) {
        // no-op
    }

    public static boolean getSentryStatus(Application application) {
        return false;
    }
}
