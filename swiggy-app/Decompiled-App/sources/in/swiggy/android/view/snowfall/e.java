package in.swiggy.android.view.snowfall;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f68338a;

    public e() {
        super("SnowflakesComputations");
        start();
        this.f68338a = new Handler(getLooper());
    }
}
