package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", l = {325}, m = "flush", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteChannel$flush$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f86309a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f86310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f86311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86312e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannel$flush$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f86311d = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86310c = obj;
        this.f86312e |= Integer.MIN_VALUE;
        return this.f86311d.a(this);
    }
}
