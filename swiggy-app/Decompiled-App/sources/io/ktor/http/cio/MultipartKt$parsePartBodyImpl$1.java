package io.ktor.http.cio;

import io.ktor.utils.io.o;
import io.ktor.utils.io.t;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", l = {155, 156, 156, 159}, m = "parsePartBodyImpl", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MultipartKt$parsePartBodyImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.io.bytestring.a f86154a;
    public t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f86155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f86156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f86158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86159g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86158f = obj;
        this.f86159g |= Integer.MIN_VALUE;
        return h.a(null, null, null, null, 0L, this);
    }
}
