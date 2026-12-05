package in.swiggy.android.widget.im.cross.sell.compose.factory;

import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.im.cross.sell.compose.factory.IMCrossSellRevealUseCase$RevealScroll$1$1$1", f = "IMCrossSellRevealUseCase.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888, 36, 40}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.crosssell.core.f f73451a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f73452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellRevealUseCase$RevealScroll$1$1$1$emit$1(j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f73452c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f73453d |= Integer.MIN_VALUE;
        return this.f73452c.emit(null, this);
    }
}
