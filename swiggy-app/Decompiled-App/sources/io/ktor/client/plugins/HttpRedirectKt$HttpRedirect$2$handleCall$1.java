package io.ktor.client.plugins;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpRedirectKt", f = "HttpRedirect.kt", l = {PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE}, m = "HttpRedirect$lambda$0$handleCall", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HttpRedirectKt$HttpRedirect$2$handleCall$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.client.plugins.api.f f85938a;
    public io.ktor.client.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$ObjectRef f85939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f85940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$ObjectRef f85941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f85942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f85943g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85942f = obj;
        this.f85943g |= Integer.MIN_VALUE;
        return s.a(null, null, null, null, this);
    }
}
