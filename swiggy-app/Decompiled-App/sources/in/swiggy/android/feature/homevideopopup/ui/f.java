package in.swiggy.android.feature.homevideopopup.ui;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import androidx.databinding.n;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.dls.icon.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49172a;
    public final /* synthetic */ FloatingVideoFragment b;

    public /* synthetic */ f(FloatingVideoFragment floatingVideoFragment, int i2) {
        this.f49172a = i2;
        this.b = floatingVideoFragment;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f49172a;
        FloatingVideoFragment floatingVideoFragment = this.b;
        switch (i3) {
            case 0:
                if (floatingVideoFragment.A1) {
                    ObservableBoolean observableBoolean = floatingVideoFragment.I1().f49124i;
                    in.swiggy.android.composer.dls.superbutton.a aVar = (in.swiggy.android.composer.dls.superbutton.a) floatingVideoFragment.I1().z.b;
                    String str = aVar != null ? aVar.f37780a : null;
                    observableBoolean.f(true ^ (str == null || str.length() == 0));
                    return;
                }
                return;
            case 1:
                boolean z = floatingVideoFragment.I1().f49125j.b;
                boolean z2 = floatingVideoFragment.I1().f49123h.b;
                in.swiggy.android.feature.homevideopopup.a aVarI1 = floatingVideoFragment.I1();
                ObservableInt observableInt = aVarI1.o;
                ObservableInt observableInt2 = aVarI1.n;
                ObservableInt observableInt3 = aVarI1.f49128m;
                if (z2) {
                    observableInt3.f((int) aVarI1.Z3().s(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                    observableInt2.f((int) aVarI1.Z3().s(in.swiggy.android.commonsui.ui.g.dimen_48dp));
                    observableInt.f((int) aVarI1.Z3().s(in.swiggy.android.commonsui.ui.g.dimen_30dp));
                } else {
                    observableInt3.f((int) aVarI1.Z3().s(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                    observableInt2.f((int) aVarI1.Z3().s(in.swiggy.android.commonsui.ui.g.dimen_32dp));
                    observableInt.f((int) aVarI1.Z3().s(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                }
                if (z2) {
                    ((w1) floatingVideoFragment.t1()).B.setIcon(Icon.GENERIC_CLOSE_16_DP);
                    if (z) {
                        ((w1) floatingVideoFragment.t1()).w.setIcon(Icon.UNMUTE_20_DP);
                        return;
                    } else {
                        ((w1) floatingVideoFragment.t1()).w.setIcon(Icon.MUTE_20_DP);
                        return;
                    }
                }
                ((w1) floatingVideoFragment.t1()).B.setIcon(Icon.GENERIC_CLOSE_12_DP);
                if (z) {
                    ((w1) floatingVideoFragment.t1()).w.setIcon(Icon.UNMUTE_16_DP);
                    return;
                } else {
                    ((w1) floatingVideoFragment.t1()).w.setIcon(Icon.MUTE_16_DP);
                    return;
                }
            default:
                boolean z3 = floatingVideoFragment.I1().f49123h.b;
                if (floatingVideoFragment.I1().f49125j.b) {
                    ((w1) floatingVideoFragment.t1()).w.setIcon(z3 ? Icon.UNMUTE_20_DP : Icon.UNMUTE_16_DP);
                    r rVar = floatingVideoFragment.P;
                    if (rVar != null) {
                        rVar.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        return;
                    } else {
                        Intrinsics.l("player");
                        throw null;
                    }
                }
                ((w1) floatingVideoFragment.t1()).w.setIcon(z3 ? Icon.MUTE_20_DP : Icon.MUTE_16_DP);
                r rVar2 = floatingVideoFragment.P;
                if (rVar2 != null) {
                    rVar2.T(1.0f);
                    return;
                } else {
                    Intrinsics.l("player");
                    throw null;
                }
        }
    }
}
