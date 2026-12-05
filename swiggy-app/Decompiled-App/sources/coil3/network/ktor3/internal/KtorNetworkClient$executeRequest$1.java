package coil3.network.ktor3.internal;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.ktor3.internal.KtorNetworkClient", f = "utils.kt", l = {34, 34}, m = "executeRequest-impl", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class KtorNetworkClient$executeRequest$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SuspendLambda f13738a;
    public io.ktor.client.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13740d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13739c = obj;
        this.f13740d |= Integer.MIN_VALUE;
        return a.a(null, null, null, this);
    }
}
