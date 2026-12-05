package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43493a;
    public final /* synthetic */ s b;

    public /* synthetic */ q(s sVar, int i2) {
        this.f43493a = i2;
        this.b = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43493a;
        boolean z = false;
        int i3 = 1;
        s sVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) sVar.S).b.c()) * 0.8d));
            case 1:
                ObservableInt observableInt = sVar.H;
                observableInt.f(observableInt.b + 1);
                sVar.Z3();
                return Unit.f87273a;
            case 2:
                ObservableInt observableInt2 = sVar.H;
                observableInt2.f(observableInt2.b - 1);
                if (observableInt2.b == 0) {
                    sVar.g4();
                }
                sVar.Z3();
                return Unit.f87273a;
            case 3:
                new r(sVar, 1).run();
                return Unit.f87273a;
            case 4:
                ObservableInt observableInt3 = sVar.H;
                observableInt3.f(observableInt3.b + 1);
                sVar.Z3();
                return Unit.f87273a;
            case 5:
                ObservableInt observableInt4 = sVar.H;
                observableInt4.f(observableInt4.b - 1);
                if (observableInt4.b == 0) {
                    sVar.g4();
                }
                sVar.Z3();
                return Unit.f87273a;
            case 6:
                in.swiggy.android.mvvm.services.k kVar = sVar.Q;
                kVar.getClass();
                in.swiggy.android.commons.utils.a aVar = sVar.Y;
                if (aVar == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
                if (sVar.f43492m && sVar.f43490k != null) {
                    z = true;
                }
                in.swiggy.android.dish.customisation.utils.a aVar2 = new in.swiggy.android.dish.customisation.utils.a(kVar, appTypeA, z, new q(sVar, 3));
                if (sVar.C0.b) {
                    aVar2.a(sVar.H.b, sVar.s.b);
                } else {
                    aVar2.b(kVar.getString(z ? in.swiggy.android.dish.j.update_item_to_cart : in.swiggy.android.dish.j.add_item_to_cart));
                }
                return aVar2;
            case 7:
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                q qVar2 = new q(sVar, 4);
                q qVar3 = new q(sVar, 5);
                int i4 = sVar.H.b;
                ThemeType themeType = sVar.Z;
                if (themeType == ThemeType.GOURMET_DARK) {
                    themeType = ThemeType.DARK;
                }
                return new in.swiggy.android.dls.addbutton.g(qVar, qVar2, qVar3, null, null, i4, null, null, null, null, themeType, null, null, null, null, null, null, 260032);
            case 8:
                ThemeType themeType2 = sVar.Z;
                return themeType2 == ThemeType.GOURMET_DARK ? ThemeType.DARK : themeType2;
            case 9:
                in.swiggy.android.commons.utils.a aVar3 = sVar.Y;
                if (aVar3 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar3);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 10:
                in.swiggy.android.commons.utils.a aVar4 = sVar.Y;
                if (aVar4 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar4);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 11:
                return com.airbnb.lottie.compose.a.h(sVar.V, "wp_customization_quantity_change_cart_update_fix", false);
            default:
                return new in.swiggy.android.dls.addbutton.f(new q(sVar, i3), new q(sVar, 2), null, null, sVar.H.b, null, 96);
        }
    }
}
