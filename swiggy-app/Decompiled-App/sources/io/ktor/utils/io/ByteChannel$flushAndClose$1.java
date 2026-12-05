package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", l = {150}, m = "flushAndClose", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteChannel$flushAndClose$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f86313a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannel$flushAndClose$1(h hVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86313a = obj;
        this.f86314c |= Integer.MIN_VALUE;
        return this.b.d(this);
    }
}
