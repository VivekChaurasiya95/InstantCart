package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", l = {325}, m = "awaitContent", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteChannel$awaitContent$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86304a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f86305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f86306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f86307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86308f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannel$awaitContent$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f86307e = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86306d = obj;
        this.f86308f |= Integer.MIN_VALUE;
        return this.f86307e.g(0, this);
    }
}
