package androidx.camera.camera2.internal;

import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements androidx.camera.core.impl.utils.futures.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1275a;
    public final /* synthetic */ r1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f1276c;

    public /* synthetic */ z(g0 g0Var, r1 r1Var, int i2) {
        this.f1275a = i2;
        this.f1276c = g0Var;
        this.b = r1Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    @Override // androidx.camera.core.impl.utils.futures.c
    public final void onFailure(Throwable th) {
        g0 g0Var;
        androidx.camera.core.impl.utils.executor.d dVarC;
        androidx.camera.core.impl.m1 m1Var;
        switch (this.f1275a) {
            case 0:
                break;
            default:
                boolean z = th instanceof DeferrableSurface$SurfaceClosedException;
                g0 g0Var2 = this.f1276c;
                androidx.camera.core.impl.o1 o1Var = null;
                if (z) {
                    androidx.camera.core.impl.h0 h0Var = ((DeferrableSurface$SurfaceClosedException) th).f1408a;
                    for (androidx.camera.core.impl.o1 o1Var2 : g0Var2.f1076a.w()) {
                        if (o1Var2.b().contains(h0Var)) {
                            o1Var = o1Var2;
                            if (o1Var != null) {
                                g0Var = this.f1276c;
                                dVarC = in.swiggy.android.dodineoutwidgets.di.a.C();
                                m1Var = o1Var.f1521f;
                                if (m1Var != null) {
                                    g0Var.u("Posting surface closed", new Throwable());
                                    dVarC.execute(new k(3, m1Var, o1Var));
                                }
                            }
                            break;
                        }
                    }
                    if (o1Var != null) {
                        g0Var = this.f1276c;
                        dVarC = in.swiggy.android.dodineoutwidgets.di.a.C();
                        m1Var = o1Var.f1521f;
                        if (m1Var != null) {
                            g0Var.u("Posting surface closed", new Throwable());
                            dVarC.execute(new k(3, m1Var, o1Var));
                        }
                    }
                } else if (th instanceof CancellationException) {
                    g0Var2.u("Unable to configure camera cancelled", null);
                } else {
                    Camera2CameraImpl$InternalState camera2CameraImpl$InternalState = g0Var2.f1079e;
                    Camera2CameraImpl$InternalState camera2CameraImpl$InternalState2 = Camera2CameraImpl$InternalState.OPENED;
                    if (camera2CameraImpl$InternalState == camera2CameraImpl$InternalState2) {
                        this.f1276c.G(camera2CameraImpl$InternalState2, new androidx.camera.core.e(4, th), true);
                    }
                    in.swiggy.android.instamart_widgets.di.b.v("Camera2CameraImpl", "Unable to configure camera " + this.f1276c, th);
                    g0 g0Var3 = this.f1276c;
                    if (g0Var3.f1087m == this.b) {
                        g0Var3.E();
                    }
                }
                break;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public final void onSuccess(Object obj) {
        switch (this.f1275a) {
            case 0:
                this.f1276c.n.remove(this.b);
                int iOrdinal = this.f1276c.f1079e.ordinal();
                if (iOrdinal != 1 && iOrdinal != 4) {
                    if (iOrdinal == 5 || (iOrdinal == 6 && this.f1276c.f1086l != 0)) {
                        this.f1276c.u("Camera reopen required. Checking if the current camera can be closed safely.", null);
                    }
                }
                if (this.f1276c.n.isEmpty()) {
                    g0 g0Var = this.f1276c;
                    if (g0Var.f1085k != null) {
                        g0Var.u("closing camera", null);
                        this.f1276c.f1085k.close();
                        this.f1276c.f1085k = null;
                    }
                }
                break;
            default:
                g0 g0Var2 = this.f1276c;
                if (g0Var2.q.b == 2 && g0Var2.f1079e == Camera2CameraImpl$InternalState.OPENED) {
                    this.f1276c.F(Camera2CameraImpl$InternalState.CONFIGURED);
                    break;
                }
                break;
        }
    }

    private final void a(Throwable th) {
    }
}
