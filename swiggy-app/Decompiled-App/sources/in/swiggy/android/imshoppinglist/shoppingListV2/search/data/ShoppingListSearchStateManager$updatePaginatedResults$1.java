package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.data.ShoppingListSearchStateManager", f = "ShoppingListSearchStateManager.kt", l = {225}, m = "updatePaginatedResults", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ShoppingListSearchStateManager$updatePaginatedResults$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53219a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f53220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f53221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f53222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53223f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchStateManager$updatePaginatedResults$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f53222e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f53221d = obj;
        this.f53223f |= Integer.MIN_VALUE;
        return this.f53222e.e(null, null, null, null, null, this);
    }
}
