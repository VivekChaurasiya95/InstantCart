package androidx.camera.camera2.internal;

import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements androidx.camera.core.impl.utils.futures.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1260a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1261c;

    public /* synthetic */ w(int i2, Object obj, Object obj2) {
        this.f1260a = i2;
        this.b = obj;
        this.f1261c = obj2;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public final com.google.common.util.concurrent.j apply(Object obj) {
        int i2 = this.f1260a;
        Object obj2 = this.f1261c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                r1 r1Var = (r1) obj3;
                r1Var.a();
                ((androidx.camera.core.o1) obj2).a();
                return r1Var.l();
            case 1:
                return in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(3000L, (androidx.concurrent.futures.m) obj2, ((a1) obj3).f916c, 0));
            default:
                ArrayList arrayList = (ArrayList) obj2;
                List list = (List) obj;
                in.swiggy.android.instamart_widgets.di.b.s("SyncCaptureSessionBase", "[" + ((m2) obj3) + "] getSurface done with results: " + list);
                if (list.isEmpty()) {
                    return new androidx.camera.core.impl.utils.futures.m(new IllegalArgumentException("Unable to open capture session without surfaces"), 1);
                }
                return list.contains(null) ? new androidx.camera.core.impl.utils.futures.m(new DeferrableSurface$SurfaceClosedException("Surface closed", (androidx.camera.core.impl.h0) arrayList.get(list.indexOf(null))), 1) : androidx.camera.core.impl.utils.futures.k.c(list);
        }
    }
}
