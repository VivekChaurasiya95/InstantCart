package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableBoolean;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56926a;
    public final /* synthetic */ s b;

    public /* synthetic */ o(s sVar, int i2) {
        this.f56926a = i2;
        this.b = sVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        int i3 = this.f56926a;
        boolean z = true;
        s sVar = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                in.swiggy.android.mvvm.viewmodels.k kVar = sVar.D;
                Boolean boolValueOf = Boolean.valueOf(kVar.a2.b);
                Boolean bool = Boolean.TRUE;
                if (boolValueOf.equals(bool) && Intrinsics.e(sVar.c5().Y1.b, bool)) {
                    sVar.U4().f55871k.f(true);
                }
                kVar.a2.f(false);
                break;
            case 1:
                if (!sVar.C2.b) {
                    x xVar = sVar.c5().g1;
                    if (xVar != null && (observableBoolean2 = xVar.f56949j) != null) {
                        observableBoolean2.f(true);
                        break;
                    }
                } else {
                    x xVar2 = sVar.c5().g1;
                    if (xVar2 != null && (observableBoolean = xVar2.f56949j) != null) {
                        observableBoolean.f(false);
                        break;
                    }
                }
                break;
            case 2:
                sVar.w5();
                if (!sVar.D.v.b) {
                    sVar.O2.f(false);
                    sVar.J2.f(0);
                    Timer timer = sVar.v2;
                    if (timer != null) {
                        timer.cancel();
                    }
                    sVar.v2 = null;
                } else {
                    sVar.u5();
                }
                break;
            case 3:
                if ((!sVar.q4.b || !sVar.b5()) && (!sVar.L4.t.b || sVar.b5())) {
                    z = false;
                }
                sVar.Q2.f(z);
                break;
            case 4:
                if ((!sVar.q4.b || !sVar.b5()) && (!sVar.L4.t.b || sVar.b5())) {
                    z = false;
                }
                sVar.Q2.f(z);
                break;
            default:
                if ((nVar instanceof ObservableBoolean) && ((ObservableBoolean) nVar).b && Intrinsics.e((Boolean) sVar.c5().Y1.b, Boolean.TRUE)) {
                    sVar.U4().s.f(((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.c());
                    break;
                }
                break;
        }
    }
}
