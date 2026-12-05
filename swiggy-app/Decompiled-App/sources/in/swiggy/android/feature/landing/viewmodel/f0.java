package in.swiggy.android.feature.landing.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49367a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ f0(k0 k0Var, int i2) {
        this.f49367a = i2;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49367a;
        k0 k0Var = this.b;
        switch (i2) {
            case 0:
                ObservableBoolean observableBoolean = k0Var.L;
                if (!observableBoolean.b && !k0Var.Z) {
                    k0.Z(k0Var, "click-expand-cart-crouton", k0Var.x());
                    k0Var.V = false;
                    observableBoolean.f(true);
                }
                return Unit.f87273a;
            case 1:
                return ((in.swiggy.android.mvvm.services.k) k0Var.E().get()).f(com.bumptech.glide.d.Q());
            case 2:
                k0Var.g0(k0Var.G());
                return Unit.f87273a;
            default:
                Object obj = k0Var.E().get();
                obj.getClass();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj;
                dagger.a aVar = k0Var.w;
                if (aVar == null) {
                    Intrinsics.l("cartCommunicationService");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                in.swiggy.android.cartkit.interfaces.a aVar2 = (in.swiggy.android.cartkit.interfaces.a) obj2;
                dagger.a aVar3 = k0Var.r;
                if (aVar3 == null) {
                    Intrinsics.l("flowUtil");
                    throw null;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                in.swiggy.android.apputils.f fVar = (in.swiggy.android.apputils.f) obj3;
                dagger.a aVar4 = k0Var.q;
                if (aVar4 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Object obj4 = aVar4.get();
                obj4.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj4;
                dagger.a aVar5 = k0Var.p;
                if (aVar5 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                Object obj5 = aVar5.get();
                obj5.getClass();
                in.swiggy.android.feature.menuv2.service.menuclickservice.a aVar6 = new in.swiggy.android.feature.menuv2.service.menuclickservice.a(kVar, aVar2, null, fVar, sharedPreferences, (in.swiggy.android.repositories.interfaces.b) obj5);
                in.swiggy.android.interfaces.b bVar = k0Var.v;
                if (bVar != null) {
                    return new d0(aVar6, bVar, new f0(k0Var, 2));
                }
                Intrinsics.l("injectService");
                throw null;
        }
    }
}
