package io.ktor.client.engine;

import com.google.android.gms.ads.internal.client.r;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.HttpClientEngine", f = "HttpClientEngine.kt", l = {175, 184}, m = "executeWithinCallContext", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HttpClientEngine$executeWithinCallContext$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f85828a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f85829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85830d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClientEngine$executeWithinCallContext$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f85829c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f85830d |= Integer.MIN_VALUE;
        return a.u2(this.f85829c, null, this);
    }
}
