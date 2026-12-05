package in.swiggy.android.perfkit.memory;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Integer f61931a;
    public volatile long b;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        this.f61931a = Integer.valueOf(i2);
        this.b = SystemClock.elapsedRealtime();
    }
}
