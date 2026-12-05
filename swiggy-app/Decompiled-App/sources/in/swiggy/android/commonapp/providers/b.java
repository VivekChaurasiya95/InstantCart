package in.swiggy.android.commonapp.providers;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.systemcheck.b f31374a;

    public b(in.swiggy.android.systemcheck.b bVar) {
        bVar.getClass();
        this.f31374a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0021  */
    public final void a(Context context, IFeatureFlags iFeatureFlags) {
        Boolean bool;
        boolean z;
        Boolean bool2;
        iFeatureFlags.getClass();
        in.swiggy.android.systemcheck.b bVar = this.f31374a;
        synchronized (bVar) {
            bool = bVar.f66128a;
        }
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool3)) {
            z = true;
        } else {
            synchronized (bVar) {
                bool2 = bVar.b;
            }
            if (Intrinsics.e(bool2, bool3)) {
                z = true;
            } else {
                z = false;
            }
        }
        AtomicBoolean atomicBoolean = TnsApiWorker.o;
        in.swiggy.android.analytics.gtm.b.e(context, iFeatureFlags, z);
    }
}
