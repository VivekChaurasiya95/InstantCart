package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43413a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ d0(f0 f0Var, int i2) {
        this.f43413a = i2;
        this.b = f0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43413a;
        int i3 = 0;
        char c2 = 1;
        f0 f0Var = this.b;
        switch (i2) {
            case 0:
                new c0(f0Var, 0).run();
                return Unit.f87273a;
            case 1:
                ObservableInt observableInt = f0Var.C;
                observableInt.f(observableInt.b + 1);
                f0Var.s4();
                return Unit.f87273a;
            case 2:
                ObservableInt observableInt2 = f0Var.C;
                observableInt2.f(observableInt2.b - 1);
                if (observableInt2.b == 0) {
                    f0Var.l4();
                }
                f0Var.s4();
                return Unit.f87273a;
            case 3:
                in.swiggy.android.commons.utils.contextservice.c cVar = f0Var.Q;
                if (cVar != null) {
                    return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()) * 0.8d));
                }
                Intrinsics.l("contextService");
                throw null;
            case 4:
                in.swiggy.android.mvvm.services.k kVarF4 = f0Var.f4();
                in.swiggy.android.commons.utils.a aVar = f0Var.S;
                if (aVar == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
                boolean z = f0Var.f43427i && f0Var.f43426h != null;
                in.swiggy.android.dish.customisation.utils.a aVar2 = new in.swiggy.android.dish.customisation.utils.a(kVarF4, appTypeA, z, new d0(f0Var, i3));
                if (f0Var.e1.b) {
                    aVar2.a(f0Var.C.b, f0Var.r.b);
                } else {
                    aVar2.b(kVarF4.getString(z ? in.swiggy.android.dish.j.update_item_to_cart : in.swiggy.android.dish.j.add_item_to_cart));
                }
                return aVar2;
            case 5:
                in.swiggy.android.commons.utils.a aVar3 = f0Var.S;
                if (aVar3 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar3);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 6:
                in.swiggy.android.commons.utils.a aVar4 = f0Var.S;
                if (aVar4 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar4);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 7:
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                d0 d0Var = new d0(f0Var, c2 == true ? 1 : 0);
                d0 d0Var2 = new d0(f0Var, 2);
                int i4 = f0Var.C.b;
                ThemeType themeType = f0Var.f43424f;
                if (themeType == ThemeType.GOURMET_DARK) {
                    themeType = ThemeType.DARK;
                }
                return new in.swiggy.android.dls.addbutton.g(qVar, d0Var, d0Var2, null, null, i4, null, null, null, null, themeType, null, null, null, null, null, null, 260032);
            default:
                ThemeType themeType2 = f0Var.f43424f;
                return themeType2 == ThemeType.GOURMET_DARK ? ThemeType.DARK : themeType2;
        }
    }
}
