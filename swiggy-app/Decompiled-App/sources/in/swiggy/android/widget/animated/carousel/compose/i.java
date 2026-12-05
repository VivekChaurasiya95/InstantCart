package in.swiggy.android.widget.animated.carousel.compose;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68860a;
    public final /* synthetic */ in.swiggy.android.widget.animated.carousel.compose.kit.a b;

    public /* synthetic */ i(in.swiggy.android.widget.animated.carousel.compose.kit.a aVar, int i2) {
        this.f68860a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f68860a;
        in.swiggy.android.widget.animated.carousel.compose.kit.a aVar = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                coil.compose.l.a(aVar.b, null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, (androidx.compose.runtime.m) obj2, 1573296, 952);
                break;
            default:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(aVar.f68892l ? in.swiggy.android.dls.i.dls_ic_veg_12dp : in.swiggy.android.dls.i.dls_ic_non_veg_12dp, i0Var, 0), null, n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
