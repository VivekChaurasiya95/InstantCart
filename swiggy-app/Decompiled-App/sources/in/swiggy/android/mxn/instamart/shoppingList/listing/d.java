package in.swiggy.android.mxn.instamart.shoppingList.listing;

import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mxn.instamart.shoppingList.search.ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59965a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMProductWithAnalytics f59966c;

    public /* synthetic */ d(h hVar, IMProductWithAnalytics iMProductWithAnalytics, int i2) {
        this.f59965a = i2;
        this.b = hVar;
        this.f59966c = iMProductWithAnalytics;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1;
        ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1;
        int i2 = this.f59965a;
        IMProductWithAnalytics iMProductWithAnalytics = this.f59966c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) {
                    shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = (ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) dVar;
                    int i3 = shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = new ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = new ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj2 = shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.f59960a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b;
                if (i4 == 0) {
                    l.b(obj2);
                    String str = (String) obj;
                    List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
                    if (!(variations instanceof Collection) || !variations.isEmpty()) {
                        Iterator<T> it = variations.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.e(((Variation) it.next()).getSpinId(), str)) {
                                shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b = 1;
                                if (hVar.emit(obj, shoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        }
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj2);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) {
                    shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = (ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) dVar;
                    int i5 = shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = new ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 = new ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj3 = shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.f59972a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b;
                if (i6 == 0) {
                    l.b(obj3);
                    if (Intrinsics.e((String) obj, iMProductWithAnalytics.getItem().getProductId())) {
                        shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, shoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj3);
                }
                return Unit.f87273a;
        }
    }
}
