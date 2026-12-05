package in.swiggy.android.widget.animated.carousel.compose;

import android.view.Surface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68859a;
    public final /* synthetic */ com.google.android.exoplayer2.r b;

    public /* synthetic */ h(com.google.android.exoplayer2.r rVar, int i2) {
        this.f68859a = i2;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f68859a;
        com.google.android.exoplayer2.r rVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.s sVar = (androidx.compose.foundation.s) obj;
                sVar.getClass();
                sVar.b = new AnimatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1(rVar, null);
                break;
            default:
                rVar.h((Surface) obj);
                break;
        }
        return Unit.f87273a;
    }
}
