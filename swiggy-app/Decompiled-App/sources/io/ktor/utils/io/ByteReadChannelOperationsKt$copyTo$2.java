package io.ktor.utils.io;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 209, 216, 216}, m = "copyTo", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteReadChannelOperationsKt$copyTo$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f86322a;
    public o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f86323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f86324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f86326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86327g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86326f = obj;
        this.f86327g |= Integer.MIN_VALUE;
        return j.b(null, null, 0L, this);
    }
}
