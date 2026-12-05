package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y8 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35934a;
    public final /* synthetic */ String b;

    public /* synthetic */ y8(String str, int i2) {
        this.f35934a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35934a;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                e9.e(str, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                num.getClass();
                e9.k(str, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                num.getClass();
                s0.g(str, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                num.getClass();
                s0.g(str, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                int iIntValue = num.intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_back_arrow_20dp, i0Var, 0);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    androidx.compose.material.k1.b(cVarA0, this.b, com.google.android.gms.ads.y.j(androidx.compose.ui.n.b, 0.6f), wVar.f(), i0Var, 392, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int iIntValue2 = num.intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.menu.a.ic_scrolled_search_slate15, i0Var2, 0), this.b, androidx.compose.foundation.layout.n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 392, 120);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ y8(String str, int i2, int i3) {
        this.f35934a = i3;
        this.b = str;
    }
}
