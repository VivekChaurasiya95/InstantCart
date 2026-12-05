package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import java.util.Optional;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35925a;
    public final /* synthetic */ j1 b;

    public /* synthetic */ y0(j1 j1Var, int i2) {
        this.f35925a = i2;
        this.b = j1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object failure;
        int i2 = this.f35925a;
        j1 j1Var = this.b;
        switch (i2) {
            case 0:
                j1 j1Var2 = this.b;
                return new t0(new w0(j1Var2, 0), new ComposeCollectionViewModel$composeCarouselCartNavigationUseCase$2$2(0, j1Var2, j1.class, "isMenuNavigationOnAddEnabled", "isMenuNavigationOnAddEnabled()Z", 0), new w0(j1Var2, 1));
            case 1:
                j1 j1Var3 = this.b;
                return new in.swiggy.android.partialcart.m(j1Var3.p, j1Var3.z, ViewModelKt.getViewModelScope(j1Var3), new y0(j1Var3, 5), new ComposeCollectionViewModel$aipPartialCartDelegate$2$2(0, j1Var3, j1.class, "isSavingsAnimationForeground", "isSavingsAnimationForeground()Z", 0), j1Var3.A, j1Var3.K, j1Var3.J, new y0(j1Var3, 6), io.reactivex.android.schedulers.b.a(), new w0(j1Var3, 6));
            case 2:
                return (in.swiggy.android.floatingcta.g) ((Optional) j1Var.N.get()).orElse(null);
            case 3:
                return (in.swiggy.android.floatingcta.kit.b) ((Optional) j1Var.O.get()).orElse(null);
            case 4:
                return j1Var.M2;
            case 5:
                return Boolean.valueOf(j1Var.N2);
            case 6:
                return MroCartScope.INSTANCE.normalizeScopeValue(j1Var.I.L);
            case 7:
                return j1Var.U;
            case 8:
                return j1Var.U;
            case 9:
                return Integer.valueOf(j1Var.p3);
            case 10:
                j1Var.Z3();
                return Unit.f87273a;
            case 11:
                in.swiggy.android.analytics.interfaces.a aVar = j1Var.f35092i;
                String str = j1Var.U;
                in.swiggy.android.analytics.impl.a aVar2 = j1Var.f35094k;
                i3 i3Var = j1Var.n;
                String str2 = i3Var.z;
                if (str2 == null) {
                    str2 = "";
                }
                return new in.swiggy.android.compose.screen.host.usecase.c(aVar, str, aVar2, str2, j1Var.f35095l, j1Var.f35096m, j1Var.f35093j, j1Var.f35088e, i3Var);
            case 12:
                return new in.swiggy.android.compose.screen.host.usecase.b(j1Var.f35092i, j1Var.f35094k, j1Var.p, j1Var.f35088e, new y0(j1Var, 7), j1Var.n.f35034d);
            case 13:
                try {
                    kotlin.k kVar = Result.b;
                    String value = j1Var.z.getValue("enable_android_titlebar");
                    failure = value != null ? StringsKt.q0(value) : null;
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Boolean bool = (Boolean) (failure instanceof Result.Failure ? null : failure);
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            case 14:
                in.swiggy.android.floatingcta.g gVarP3 = j1Var.P3();
                if (gVarP3 != null) {
                    gVarP3.b();
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.commons.utils.e0 e0Var = j1Var.L2.f68436k;
                if (e0Var != null) {
                    e0Var.run();
                }
                return Unit.f87273a;
        }
    }
}
