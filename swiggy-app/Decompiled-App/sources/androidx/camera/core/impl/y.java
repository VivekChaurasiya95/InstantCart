package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements androidx.camera.core.i1 {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.i1 f1642c;

    public y(long j2, int i2) {
        this.b = i2;
        switch (i2) {
            case 1:
                this.f1642c = new t1(j2, new x(j2));
                break;
            default:
                this.f1642c = new y(j2, 1);
                break;
        }
    }

    @Override // androidx.camera.core.i1
    public final long a() {
        switch (this.b) {
            case 0:
                return ((t1) ((y) this.f1642c).f1642c).b;
            default:
                return ((t1) this.f1642c).b;
        }
    }

    @Override // androidx.camera.core.i1
    public final androidx.camera.core.h1 b(w wVar) {
        int i2 = this.b;
        androidx.camera.core.i1 i1Var = this.f1642c;
        switch (i2) {
            case 0:
                if (((t1) ((y) i1Var).f1642c).b(wVar).b) {
                    return androidx.camera.core.h1.f1332e;
                }
                Throwable th = (Throwable) wVar.f1636c;
                if (th instanceof CameraValidator$CameraIdListIncorrectException) {
                    in.swiggy.android.instamart_widgets.di.b.u("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((CameraValidator$CameraIdListIncorrectException) th).f1407a > 0) {
                        return androidx.camera.core.h1.f1333f;
                    }
                }
                return androidx.camera.core.h1.f1331d;
            default:
                return ((t1) i1Var).b(wVar);
        }
    }
}
