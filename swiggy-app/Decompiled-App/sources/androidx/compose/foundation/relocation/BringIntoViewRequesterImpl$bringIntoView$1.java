package androidx.compose.foundation.relocation;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", l = {102}, m = "bringIntoView", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class BringIntoViewRequesterImpl$bringIntoView$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f4454a;
    public Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f4458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4459g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BringIntoViewRequesterImpl$bringIntoView$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f4458f = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f4457e = obj;
        this.f4459g |= Integer.MIN_VALUE;
        return this.f4458f.a(null, this);
    }
}
