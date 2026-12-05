package in.swiggy.android.widget.cart.crouton.compose;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.AppearAnimatables", f = "CartCroutonAppearLayer.kt", l = {45, 46, 47, SkeinParameters.PARAM_TYPE_MESSAGE, 49, 50, 51, 52, 53}, m = "snapToStart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppearAnimatables$snapToStart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.unit.d f69067a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f69068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppearAnimatables$snapToStart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69068c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f69069d |= Integer.MIN_VALUE;
        return this.f69068c.b(null, this);
    }
}
