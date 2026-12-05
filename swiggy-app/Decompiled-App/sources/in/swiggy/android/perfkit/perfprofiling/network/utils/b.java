package in.swiggy.android.perfkit.perfprofiling.network.utils;

import android.net.TrafficStats;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.perfkit.perfprofiling.utils.a f61993a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f61994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f61995d;

    public b(in.swiggy.android.perfkit.perfprofiling.utils.a aVar) {
        aVar.getClass();
        this.f61993a = aVar;
        this.b = SystemClock.elapsedRealtime();
        this.f61994c = TrafficStats.getTotalRxBytes();
        this.f61995d = new a();
    }
}
