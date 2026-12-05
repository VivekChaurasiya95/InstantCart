package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {686, 759, 766, 778, 787}, m = "internalReadLineTo", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ByteReadChannelOperationsKt$internalReadLineTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f86332a;
    public Appendable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.io.k f86333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$LongRef f86334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f86336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f86337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f86338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f86339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f86340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f86341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f86342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f86343m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86342l = obj;
        this.f86343m |= Integer.MIN_VALUE;
        return j.e(null, null, 0L, false, false, this);
    }
}
