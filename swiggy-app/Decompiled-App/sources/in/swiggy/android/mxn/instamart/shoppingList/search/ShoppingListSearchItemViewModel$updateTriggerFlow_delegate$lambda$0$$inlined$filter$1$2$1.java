package in.swiggy.android.mxn.instamart.shoppingList.search;

import in.swiggy.android.mxn.instamart.shoppingList.listing.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.shoppingList.search.ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2", f = "ShoppingListSearchItemViewModel.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59972a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f59973c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(d dVar, kotlin.coroutines.d dVar2) {
        super(dVar2);
        this.f59973c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59972a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f59973c.emit(null, this);
    }
}
