package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42205a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ e0(f0 f0Var, int i2) {
        this.f42205a = i2;
        this.b = f0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42205a;
        f0 f0Var = this.b;
        switch (i2) {
            case 0:
                f0Var.n.f(f0Var.o.b * (-1));
                return Unit.f87273a;
            case 1:
                return Boolean.valueOf(Intrinsics.e(f0Var.f42214i.getValue("ux4_search_bar_sticky_xp"), "true"));
            case 2:
                return ((in.swiggy.android.commons.utils.contextservice.b) f0Var.f42208c).u().z();
            case 3:
                return new ObservableInt(f0Var.a());
            case 4:
                return Integer.valueOf(f0Var.b.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
            default:
                return Integer.valueOf(f0Var.b.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_50dp));
        }
    }
}
