package in.swiggy.android.dagger;

import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListVariantSelectionFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class i5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39765a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p4 f39766c;

    public /* synthetic */ i5(w1 w1Var, p4 p4Var, int i2) {
        this.f39765a = i2;
        this.b = w1Var;
        this.f39766c = p4Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39765a;
        p4 p4Var = this.f39766c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((MiniOverlayFragment) obj).getClass();
                return new q(w1Var, p4Var);
            case 1:
                ((ShoppingListGenericPopup) obj).getClass();
                return new j5(w1Var, p4Var);
            case 2:
                ((SaveShoppingListPopup) obj).getClass();
                return new a0(w1Var, p4Var, 24);
            case 3:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new c5(w1Var, p4Var, voiceSearchHalfCardFragment);
            case 4:
                ((ShoppingListSearchFragment) obj).getClass();
                return new a0(w1Var, p4Var, 27);
            default:
                ((ShoppingListVariantSelectionFragment) obj).getClass();
                return new m5(w1Var, p4Var);
        }
    }
}
