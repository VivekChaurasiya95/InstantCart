package in.swiggy.android.dagger;

import in.swiggy.android.docombinedinventory.ui.CombinedInventoryFragment;
import in.swiggy.android.fragments.combinedinventory.OfferAlertDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39694a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0 f39695c;

    public /* synthetic */ h1(w1 w1Var, x0 x0Var, int i2) {
        this.f39694a = i2;
        this.b = w1Var;
        this.f39695c = x0Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39694a;
        x0 x0Var = this.f39695c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                CombinedInventoryFragment combinedInventoryFragment = (CombinedInventoryFragment) obj;
                combinedInventoryFragment.getClass();
                return new i1(w1Var, x0Var, combinedInventoryFragment);
            default:
                ((OfferAlertDialogFragment) obj).getClass();
                return new k4(w1Var, x0Var);
        }
    }
}
