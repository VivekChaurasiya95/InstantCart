package in.swiggy.android.foodcart.fragments;

import androidx.navigation3.ui.j;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.fragments.CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2", f = "CartLynxFragment.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51145a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f51146c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLynxFragment$observeMatchState$1$invokeSuspend$$inlined$filter$1$2$1(j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f51146c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51145a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f51146c.emit(null, this);
    }
}
