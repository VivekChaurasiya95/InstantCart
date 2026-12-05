package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {383}, m = "readPacket", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteReadChannelOperationsKt$readPacket$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f86353a;
    public kotlinx.io.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f86355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86356e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86355d = obj;
        this.f86356e |= Integer.MIN_VALUE;
        return j.j(null, 0, this);
    }
}
