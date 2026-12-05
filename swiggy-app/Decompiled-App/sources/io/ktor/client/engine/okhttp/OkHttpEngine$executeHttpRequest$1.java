package io.ktor.client.engine.okhttp;

import com.google.android.gms.ads.internal.client.r;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE}, m = "executeHttpRequest", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OkHttpEngine$executeHttpRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoroutineContext f85851a;
    public r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.ktor.util.date.d f85852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f85853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f85854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85855f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngine$executeHttpRequest$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f85854e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85853d = obj;
        this.f85855f |= Integer.MIN_VALUE;
        return this.f85854e.d(null, null, null, null, this);
    }
}
