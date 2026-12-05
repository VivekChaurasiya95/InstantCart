package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", l = {68, 73, 77, 83, 83}, m = "execute", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HttpStatement$execute$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f86075a;
    public io.ktor.client.call.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f86076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f86077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f86080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f86081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86082i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpStatement$execute$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f86081h = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86080g = obj;
        this.f86082i |= Integer.MIN_VALUE;
        return this.f86081h.b(null, this);
    }
}
