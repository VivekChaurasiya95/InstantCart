package in.swiggy.android.systemcheck;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.systemcheck.tools.a f66129a;
    public final in.swiggy.android.systemcheck.tools.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f66130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f66131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f66132e;

    public g(in.swiggy.android.systemcheck.tools.a aVar, in.swiggy.android.systemcheck.tools.a aVar2, dagger.a aVar3, IFeatureFlags iFeatureFlags, b bVar) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        this.f66129a = aVar;
        this.b = aVar2;
        this.f66130c = aVar3;
        this.f66131d = iFeatureFlags;
        this.f66132e = bVar;
    }

    public final void a() {
        boolean zA = false;
        boolean zO = j.O(this.f66131d.getValue("analyze_android_operational_state"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zO2 = j.O(this.f66131d.getValue("xp_initiate_platform_review"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        if (zO && zO2) {
            zA = ((in.swiggy.android.systemcheck.tools.a) this.f66130c.get()).a();
        }
        b bVar = this.f66132e;
        synchronized (bVar) {
            if (!Intrinsics.e(bVar.b, Boolean.TRUE)) {
                bVar.b = Boolean.valueOf(zA);
            }
        }
    }

    public final boolean b() {
        boolean z = this.f66129a.a() || this.b.a();
        b bVar = this.f66132e;
        synchronized (bVar) {
            if (!Intrinsics.e(bVar.f66128a, Boolean.TRUE)) {
                bVar.f66128a = Boolean.valueOf(z);
            }
        }
        return z;
    }
}
