package in.swiggy.android.dagger;

import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class h5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39711a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f39712c;

    public /* synthetic */ h5(w1 w1Var, c2 c2Var, int i2) {
        this.f39711a = i2;
        this.b = w1Var;
        this.f39712c = c2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39711a;
        c2 c2Var = this.f39712c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((IMFeedbackFragment) obj).getClass();
                return new k4(w1Var, c2Var, 25);
            case 1:
                ((InstamartVariantSelectionFragment) obj).getClass();
                return new k4(w1Var, c2Var, 26);
            case 2:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new k4(w1Var, c2Var, 27);
            case 3:
                ((ShoppingListFragment) obj).getClass();
                return new m5(w1Var, c2Var);
            default:
                ShoppingListResultsFragment shoppingListResultsFragment = (ShoppingListResultsFragment) obj;
                shoppingListResultsFragment.getClass();
                return new z5(w1Var, c2Var, shoppingListResultsFragment);
        }
    }
}
