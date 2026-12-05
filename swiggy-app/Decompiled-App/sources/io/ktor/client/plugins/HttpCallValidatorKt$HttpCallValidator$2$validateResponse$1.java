package io.ktor.client.plugins;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpCallValidatorKt", f = "HttpCallValidator.kt", l = {125}, m = "HttpCallValidator$lambda$0$validateResponse", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.client.call.e f85924a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f85926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85927e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85926d = obj;
        this.f85927e |= Integer.MIN_VALUE;
        return l.b(null, null, this);
    }
}
