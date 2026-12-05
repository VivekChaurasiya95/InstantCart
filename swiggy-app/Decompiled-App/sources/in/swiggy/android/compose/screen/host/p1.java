package in.swiggy.android.compose.screen.host;

import android.os.Build;
import android.os.SystemClock;
import android.view.Window;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35355a;
    public final /* synthetic */ ComposeHostActivity b;

    public /* synthetic */ p1(ComposeHostActivity composeHostActivity, int i2) {
        this.f35355a = i2;
        this.b = composeHostActivity;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        com.facebook.appevents.cloudbridge.c m2Var;
        com.facebook.appevents.cloudbridge.c m2Var2;
        com.facebook.appevents.cloudbridge.c m2Var3;
        switch (this.f35355a) {
            case 0:
                z1 z1Var = (z1) obj;
                ComposeHostActivity composeHostActivity = this.b;
                int i2 = ComposeHostActivity.F;
                if (!(z1Var instanceof t1)) {
                    if (Intrinsics.e(z1Var, u1.f35670a)) {
                        composeHostActivity.finish();
                    } else if (z1Var instanceof v1) {
                        composeHostActivity.setResult(-1, ((v1) z1Var).f35762a);
                        composeHostActivity.finish();
                    } else if (z1Var instanceof x1) {
                        if (((x1) z1Var).f35855a) {
                            Window window = composeHostActivity.getWindow();
                            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(composeHostActivity.getWindow().getDecorView());
                            int i3 = Build.VERSION.SDK_INT;
                            if (i3 >= 35) {
                                m2Var3 = new androidx.core.view.o2(window, vVar);
                            } else if (i3 >= 30) {
                                m2Var3 = new androidx.core.view.n2(window, vVar);
                            } else {
                                m2Var3 = i3 >= 26 ? new androidx.core.view.m2(window, vVar) : new androidx.core.view.l2(window, vVar);
                            }
                            m2Var3.f0();
                            composeHostActivity.getWindow().getDecorView().setSystemUiVisibility(composeHostActivity.getWindow().getDecorView().getSystemUiVisibility() & (-4103));
                        } else {
                            Window window2 = composeHostActivity.getWindow();
                            androidx.appcompat.app.v vVar2 = new androidx.appcompat.app.v(composeHostActivity.getWindow().getDecorView());
                            int i4 = Build.VERSION.SDK_INT;
                            if (i4 >= 35) {
                                m2Var2 = new androidx.core.view.o2(window2, vVar2);
                            } else if (i4 >= 30) {
                                m2Var2 = new androidx.core.view.n2(window2, vVar2);
                            } else {
                                m2Var2 = i4 >= 26 ? new androidx.core.view.m2(window2, vVar2) : new androidx.core.view.l2(window2, vVar2);
                            }
                            m2Var2.y();
                            m2Var2.e0();
                            composeHostActivity.getWindow().getDecorView().setSystemUiVisibility(composeHostActivity.getWindow().getDecorView().getSystemUiVisibility() | 4102);
                        }
                    } else if (z1Var instanceof y1) {
                        y1 y1Var = (y1) z1Var;
                        boolean z = y1Var.f35926a;
                        boolean z2 = y1Var.b;
                        Window window3 = composeHostActivity.getWindow();
                        androidx.appcompat.app.v vVar3 = new androidx.appcompat.app.v(composeHostActivity.getWindow().getDecorView());
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 35) {
                            m2Var = new androidx.core.view.o2(window3, vVar3);
                        } else if (i5 >= 30) {
                            m2Var = new androidx.core.view.n2(window3, vVar3);
                        } else {
                            m2Var = i5 >= 26 ? new androidx.core.view.m2(window3, vVar3) : new androidx.core.view.l2(window3, vVar3);
                        }
                        m2Var.Z(!z);
                        m2Var.Y(!z2);
                    } else {
                        if (!(z1Var instanceof w1)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        composeHostActivity.J0().e(((w1) z1Var).f35820a);
                    }
                }
                return Unit.f87273a;
            default:
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj;
                ComposeHostActivity composeHostActivity2 = this.b;
                if (composeHostActivity2 != null) {
                    String str = composeHostActivity2.A;
                    str.getClass();
                    s0.f35547h = new q1(str, composeHostRoute, SystemClock.elapsedRealtime());
                    this.b.C0();
                }
                return Unit.f87273a;
        }
    }
}
