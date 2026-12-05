package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.CountedByteReadChannel", f = "CountedByteReadChannel.kt", l = {SkeinParameters.PARAM_TYPE_MESSAGE}, m = "awaitContent", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CountedByteReadChannel$awaitContent$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f86376a;
    public final /* synthetic */ t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86377c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountedByteReadChannel$awaitContent$1(t tVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86376a = obj;
        this.f86377c |= Integer.MIN_VALUE;
        return this.b.g(0, this);
    }
}
