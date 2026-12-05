package in.swiggy.android.dagger;

import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;

/* JADX INFO: loaded from: classes4.dex */
public final class g5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39655a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6 f39656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d6 f39657d;

    public /* synthetic */ g5(w1 w1Var, c6 c6Var, d6 d6Var, int i2) {
        this.f39655a = i2;
        this.b = w1Var;
        this.f39656c = c6Var;
        this.f39657d = d6Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39655a;
        d6 d6Var = this.f39657d;
        c6 c6Var = this.f39656c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new c5(w1Var, c6Var, d6Var, menuItemDetailsBottomSheetV4Fragment);
            default:
                ((MenuComboPdpFragment) obj).getClass();
                return new q(w1Var, c6Var, d6Var);
        }
    }
}
