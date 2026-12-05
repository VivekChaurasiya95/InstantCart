package coil.decode;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", l = {210, 32}, m = "decode")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class BitmapFactoryDecoder$decode$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f13120a;
    public kotlinx.coroutines.sync.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f13122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapFactoryDecoder$decode$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13122d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13121c = obj;
        this.f13123e |= Integer.MIN_VALUE;
        return this.f13122d.a(this);
    }
}
