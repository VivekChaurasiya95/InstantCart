package coil3.network.ktor3.internal;

import coil3.network.k;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.ktor3.internal.UtilsKt", f = "utils.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "toNetworkResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class UtilsKt$toNetworkResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.client.call.e f13745a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f13749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13750g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13749f = obj;
        this.f13750g |= Integer.MIN_VALUE;
        return d.b(null, this);
    }
}
