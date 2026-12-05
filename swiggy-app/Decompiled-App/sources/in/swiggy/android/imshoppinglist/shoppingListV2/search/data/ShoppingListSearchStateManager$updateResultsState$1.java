package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import in.swiggy.address.requestAddress.ui.g;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.data.ShoppingListSearchStateManager", f = "ShoppingListSearchStateManager.kt", l = {183}, m = "updateResultsState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ShoppingListSearchStateManager$updateResultsState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53224a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f53225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f53226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f53227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f53228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f53229g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchStateManager$updateResultsState$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f53228f = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f53227e = obj;
        this.f53229g |= Integer.MIN_VALUE;
        return this.f53228f.f(null, null, null, null, this);
    }
}
