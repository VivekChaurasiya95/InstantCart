package in.swiggy.android.mxn.instamart.shoppingList.search;

import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.shoppingList.search.ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2", f = "ShoppingListVariantSelectionItemViewModel.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59976a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f59977c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListVariantSelectionItemViewModel$updateTriggerFlow_delegate$lambda$0$$inlined$filter$1$2$1(com.bureau.base.extensions.a aVar, d dVar) {
        super(dVar);
        this.f59977c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59976a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f59977c.emit(null, this);
    }
}
