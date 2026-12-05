package in.swiggy.android.mxn.instamart.shoppingList.listing;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.shoppingList.listing.ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2", f = "ShoppingListItemViewModel.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59960a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f59961c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(d dVar, kotlin.coroutines.d dVar2) {
        super(dVar2);
        this.f59961c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59960a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f59961c.emit(null, this);
    }
}
