package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.data.ShoppingListSearchStateManager", f = "ShoppingListSearchStateManager.kt", l = {117}, m = "updateAutoSuggestState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ShoppingListSearchStateManager$updateAutoSuggestState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f53210a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f53211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f53212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f53213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53214f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchStateManager$updateAutoSuggestState$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f53213e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f53212d = obj;
        this.f53214f |= Integer.MIN_VALUE;
        return this.f53213e.c(null, null, this);
    }
}
