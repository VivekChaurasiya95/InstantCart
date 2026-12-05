package in.swiggy.android.mndutils.litemode;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57162a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f57163c;

    public /* synthetic */ b(e eVar, int i2, int i3) {
        this.f57162a = i3;
        this.b = eVar;
        this.f57163c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f57162a;
        int i3 = this.f57163c;
        e eVar = this.b;
        int i4 = 0;
        switch (i2) {
            case 0:
                if (!eVar.r) {
                    eVar.r = true;
                    int iD = r.d(Math.max(eVar.f57168f.b, i3), 0, 85);
                    eVar.T3(iD);
                    eVar.W3();
                    if (iD < 85) {
                        eVar.V3(iD);
                    }
                }
                break;
            default:
                int i5 = eVar.f57167e;
                eVar.S3();
                ValueAnimator valueAnimator = eVar.o;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                eVar.o = null;
                ValueAnimator valueAnimator2 = eVar.f57175m;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                eVar.f57175m = null;
                eVar.r = false;
                eVar.R3(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                eVar.T3(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ValueAnimator valueAnimator3 = eVar.n;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                eVar.n = null;
                eVar.f57170h.f(i5);
                eVar.f57171i.f(i5);
                eVar.W3();
                if (i3 > 0) {
                    eVar.U3(new b(eVar, i3, i4));
                } else {
                    eVar.U3(new in.swiggy.android.instamart_widgets.pdp.infocard.d(eVar, 23));
                }
                eVar.S3();
                in.swiggy.android.imOverlay.ui.b bVar = new in.swiggy.android.imOverlay.ui.b(eVar, 4);
                eVar.p = bVar;
                eVar.q.postDelayed(bVar, 1500L);
                break;
        }
        return Unit.f87273a;
    }
}
