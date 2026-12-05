package io.ktor.client.engine.okhttp;

import com.google.android.gms.ads.internal.client.r;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT, JPAKEParticipant.STATE_ROUND_3_VALIDATED, 71}, m = "execute", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OkHttpEngine$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f85848a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f85849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngine$execute$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f85849c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f85850d |= Integer.MIN_VALUE;
        return this.f85849c.a(null, this);
    }
}
