package in.swiggy.android.imshoppinglist.databinding;

import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel;
import in.swiggy.android.tejas.im.actionMenu.ActionMenuItemEntity;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53049a;
    public ShoppingListV2FragmentViewModel b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String cta;
        switch (this.f53049a) {
            case 0:
                ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.b;
                HashMap mapE = p0.e(new Pair("listId", String.valueOf(shoppingListV2FragmentViewModel.C)), new Pair("bl", "IM"));
                String str2 = (String) shoppingListV2FragmentViewModel.B.getF87262a();
                if (Intrinsics.e(str2, "ENTITY_LIST_TYPE_DS_POWERED")) {
                    str = "dsp_powered";
                } else {
                    str = Intrinsics.e(str2, "ENTITY_LIST_TYPE_PAST_ORDER") ? "previous_order" : null;
                }
                if (str != null) {
                }
                ((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).d(((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).s(shoppingListV2FragmentViewModel.j(), "click-save-list-cta", "-", 9999, "-", mapE));
                ActionMenuItemEntity actionMenuItemEntity = (ActionMenuItemEntity) shoppingListV2FragmentViewModel.K.b;
                if (actionMenuItemEntity != null && (cta = actionMenuItemEntity.getCta()) != null) {
                    dagger.a aVar = shoppingListV2FragmentViewModel.t;
                    if (aVar == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    Object obj = aVar.get();
                    obj.getClass();
                    in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "deeplink", cta, null, 4);
                }
                return null;
            default:
                this.b.V3(in.swiggy.android.imshoppinglist.shoppingListV2.listing.b.f53084a);
                return null;
        }
    }
}
