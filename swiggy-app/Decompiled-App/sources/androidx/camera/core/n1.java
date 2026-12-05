package androidx.camera.core;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements androidx.camera.core.impl.utils.futures.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1727a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1728c;

    public /* synthetic */ n1(int i2, Object obj, Object obj2) {
        this.f1727a = i2;
        this.b = obj;
        this.f1728c = obj2;
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public final void onFailure(Throwable th) {
        int i2 = this.f1727a;
        Object obj = this.f1728c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                if (!(th instanceof SurfaceRequest$RequestCancelledException)) {
                    in.swiggy.android.feature.logout.a.o(((androidx.concurrent.futures.j) obj2).b(null), null);
                } else {
                    in.swiggy.android.feature.logout.a.o(((androidx.concurrent.futures.m) obj).cancel(false), null);
                }
                break;
            default:
                in.swiggy.android.feature.logout.a.o(th instanceof SurfaceRequest$RequestCancelledException, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
                ((androidx.core.util.a) obj2).accept(new j(1, (Surface) obj));
                break;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public final void onSuccess(Object obj) {
        int i2 = this.f1727a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.feature.logout.a.o(((androidx.concurrent.futures.j) obj2).b(null), null);
                break;
            default:
                ((androidx.core.util.a) obj2).accept(new j(0, (Surface) this.f1728c));
                break;
        }
    }
}
