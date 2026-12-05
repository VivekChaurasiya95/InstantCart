package in.swiggy.android.discovery.pageskeleton.request;

import androidx.compose.animation.n;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageskeleton.request.SkeletonRequester$request$$inlined$map$1$2", f = "SkeletonRequester.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SkeletonRequester$request$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42029a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f42030c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonRequester$request$$inlined$map$1$2$1(n nVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f42030c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f42029a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f42030c.emit(null, this);
    }
}
