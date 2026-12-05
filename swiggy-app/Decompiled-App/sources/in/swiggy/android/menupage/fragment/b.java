package in.swiggy.android.menupage.fragment;

import in.swiggy.android.menupage.databinding.t0;
import in.swiggy.android.menupage.view.CartFabV4;
import in.swiggy.android.mvvm.viewmodels.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56293a;
    public final /* synthetic */ MenuFragmentV4 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f56294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f56295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f56296e;

    public /* synthetic */ b(MenuFragmentV4 menuFragmentV4, t0 t0Var, Ref$BooleanRef ref$BooleanRef, k kVar) {
        this.f56293a = 0;
        this.b = menuFragmentV4;
        this.f56296e = t0Var;
        this.f56294c = ref$BooleanRef;
        this.f56295d = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f56293a;
        Ref$BooleanRef ref$BooleanRef = this.f56294c;
        MenuFragmentV4 menuFragmentV4 = this.b;
        k kVar = this.f56295d;
        t0 t0Var = this.f56296e;
        switch (i2) {
            case 0:
                int i3 = MenuFragmentV4.p2;
                CartFabV4 cartFabV4 = t0Var.x;
                cartFabV4.getClass();
                menuFragmentV4.O1(cartFabV4, 0L, new b(menuFragmentV4, ref$BooleanRef, kVar, t0Var));
                break;
            case 1:
                int i4 = MenuFragmentV4.p2;
                if (menuFragmentV4.isAdded() && menuFragmentV4.getView() != null) {
                    MenuFragmentV4.U1(5, t0Var, menuFragmentV4, kVar, ref$BooleanRef);
                }
                break;
            case 2:
                MenuFragmentV4.T1(t0Var, kVar);
                MenuFragmentV4.U1(5, t0Var, menuFragmentV4, kVar, ref$BooleanRef);
                break;
            default:
                MenuFragmentV4.T1(t0Var, kVar);
                MenuFragmentV4.U1(5, t0Var, menuFragmentV4, kVar, ref$BooleanRef);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(int i2, t0 t0Var, MenuFragmentV4 menuFragmentV4, k kVar, Ref$BooleanRef ref$BooleanRef) {
        this.f56293a = i2;
        this.f56296e = t0Var;
        this.f56295d = kVar;
        this.b = menuFragmentV4;
        this.f56294c = ref$BooleanRef;
    }

    public /* synthetic */ b(MenuFragmentV4 menuFragmentV4, Ref$BooleanRef ref$BooleanRef, k kVar, t0 t0Var) {
        this.f56293a = 1;
        this.b = menuFragmentV4;
        this.f56294c = ref$BooleanRef;
        this.f56295d = kVar;
        this.f56296e = t0Var;
    }
}
