package in.swiggy.android.imCart.halfcard.flashSale;

import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.j;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.k;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52348a = 0;
    public final /* synthetic */ ItemQuantityHalfCardBottomSheet b;

    public b(ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet) {
        this.b = itemQuantityHalfCardBottomSheet;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f52348a;
        ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    itemQuantityHalfCardBottomSheet.dismissAllowingStateLoss();
                }
                break;
            default:
                Pair pair = (Pair) obj;
                String str = (String) pair.f87263a;
                String str2 = (String) pair.b;
                try {
                    k kVar = Result.b;
                    ShoppingListV2Activity shoppingListV2Activity = (ShoppingListV2Activity) ((in.swiggy.android.imCart.halfcard.a) itemQuantityHalfCardBottomSheet.a2.getValue(itemQuantityHalfCardBottomSheet, ItemQuantityHalfCardBottomSheet.c2[1]));
                    str.getClass();
                    str2.getClass();
                    ((in.swiggy.android.mxn.instamart.shoppingList.state.a) ((j) shoppingListV2Activity.D0()).U3().get()).c(new in.swiggy.android.mxn.instamart.shoppingList.f(str, str2));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                }
                break;
        }
        return Unit.f87273a;
    }

    public b(d0 d0Var, ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet) {
        this.b = itemQuantityHalfCardBottomSheet;
    }
}
