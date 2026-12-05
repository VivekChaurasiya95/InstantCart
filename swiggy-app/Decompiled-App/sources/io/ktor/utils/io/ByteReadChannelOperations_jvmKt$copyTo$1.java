package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {217, 221}, m = "copyTo", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteReadChannelOperations_jvmKt$copyTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f86364a;
    public Ref$LongRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f86365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f86366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f86367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f86368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f86369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86370h;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86369g = obj;
        this.f86370h |= Integer.MIN_VALUE;
        return n.b(null, null, 0L, this);
    }
}
