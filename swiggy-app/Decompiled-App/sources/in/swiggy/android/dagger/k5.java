package in.swiggy.android.dagger;

import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FullScreenFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2HalfCard;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;

/* JADX INFO: loaded from: classes4.dex */
public final class k5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39837a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f39838c;

    public /* synthetic */ k5(w1 w1Var, c2 c2Var, int i2) {
        this.f39837a = i2;
        this.b = w1Var;
        this.f39838c = c2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        switch (this.f39837a) {
            case 0:
                ((MiniOverlayFragment) obj).getClass();
                return new x0(this.b, this.f39838c);
            case 1:
                ((ShoppingListGenericPopup) obj).getClass();
                return new j5(this.b, this.f39838c);
            case 2:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new k4(this.b, this.f39838c, (char) 0);
            case 3:
                ((SaveShoppingListPopup) obj).getClass();
                return new a0(this.b, this.f39838c);
            case 4:
                ((ShoppingListV2FullScreenFragment) obj).getClass();
                return new z(this.b, this.f39838c, 3);
            default:
                ((ShoppingListV2HalfCard) obj).getClass();
                return new z(this.b, this.f39838c, 4);
        }
    }
}
