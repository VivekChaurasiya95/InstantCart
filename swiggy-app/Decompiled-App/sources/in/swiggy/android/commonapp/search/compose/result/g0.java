package in.swiggy.android.commonapp.search.compose.result;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.usecases.z1;
import in.swiggy.android.menupage.databinding.t0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.view.CartFabV4;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31556a = 1;
    public final /* synthetic */ Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31559e;

    public g0(z1 z1Var, ObservableBoolean observableBoolean, Function0 function0, Function0 function1, Function0 function2) {
        this.b = observableBoolean;
        this.f31557c = function0;
        this.f31558d = function1;
        this.f31559e = function2;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f31556a;
        Serializable serializable = this.b;
        Object obj = this.f31559e;
        Object obj2 = this.f31558d;
        Object obj3 = this.f31557c;
        switch (i3) {
            case 0:
                if (!((Ref$BooleanRef) serializable).f87424a) {
                    kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) obj3;
                    in.swiggy.android.widget.searchlanding.loading.compose.d dVar = (in.swiggy.android.widget.searchlanding.loading.compose.d) obj2;
                    String str = (String) ((in.swiggy.android.lottieloader.l) obj).q.b;
                    if (str == null) {
                        str = "";
                    }
                    q0Var.l(null, new in.swiggy.android.widget.searchlanding.loading.compose.f(new in.swiggy.android.widget.searchlanding.loading.compose.d(dVar.f78139a, dVar.b, dVar.f78140c, str)));
                }
                break;
            case 1:
                Function0 function0 = (Function0) obj3;
                Function0 function1 = (Function0) obj2;
                if (((ObservableBoolean) serializable).b && ((Boolean) function0.invoke()).booleanValue() && !((Boolean) function1.invoke()).booleanValue()) {
                    ((Function0) obj).invoke();
                    break;
                }
                break;
            default:
                t0 t0Var = (t0) obj3;
                t0Var.j();
                MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) obj2;
                CartFabV4 cartFabV4 = t0Var.x;
                cartFabV4.getClass();
                in.swiggy.android.menupage.fragment.b bVar = new in.swiggy.android.menupage.fragment.b(3, t0Var, menuFragmentV4, (in.swiggy.android.mvvm.viewmodels.k) obj, (Ref$BooleanRef) serializable);
                int i4 = MenuFragmentV4.p2;
                menuFragmentV4.O1(cartFabV4, 0L, bVar);
                break;
        }
    }

    public g0(MenuFragmentV4 menuFragmentV4, t0 t0Var, Ref$BooleanRef ref$BooleanRef, in.swiggy.android.mvvm.viewmodels.k kVar) {
        this.f31557c = t0Var;
        this.f31558d = menuFragmentV4;
        this.f31559e = kVar;
        this.b = ref$BooleanRef;
    }

    public g0(Ref$BooleanRef ref$BooleanRef, kotlinx.coroutines.flow.q0 q0Var, in.swiggy.android.widget.searchlanding.loading.compose.d dVar, in.swiggy.android.lottieloader.l lVar) {
        this.b = ref$BooleanRef;
        this.f31557c = q0Var;
        this.f31558d = dVar;
        this.f31559e = lVar;
    }
}
