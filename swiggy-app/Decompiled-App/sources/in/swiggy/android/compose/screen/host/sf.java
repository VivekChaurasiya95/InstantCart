package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sf implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35587a;
    public final /* synthetic */ int b;

    public /* synthetic */ sf(int i2, int i3) {
        this.f35587a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f35587a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).intValue();
                ((androidx.compose.foundation.lazy.grid.v) obj).getClass();
                ((in.swiggy.android.widget.compose.kit.h0) obj3).getClass();
                return new androidx.compose.foundation.lazy.grid.b(androidx.compose.foundation.lazy.grid.n.a(i3));
            case 1:
                in.swiggy.android.dls.compose.textview.a aVar = (in.swiggy.android.dls.compose.textview.a) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                aVar.getClass();
                androidx.compose.ui.text.d dVar = aVar.f44532a;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((androidx.compose.runtime.i0) mVar).g(aVar) : ((androidx.compose.runtime.i0) mVar).i(aVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    TextStyle textStyle = TextStyle.BODY2_REGULAR;
                    int i4 = (iIntValue << 9) & 7168;
                    i0Var.j0(-404966681);
                    int i5 = (((4102 | i4) >> 3) & 896) | 518;
                    int iC = aVar.c(textStyle, null, i0Var, i5);
                    i0Var.j0(1645516480);
                    dVar.c("Saving ");
                    i0Var.s(false);
                    dVar.f(iC);
                    i0Var.s(false);
                    TextStyle textStyle2 = TextStyle.BODY2_BOLD;
                    TextColor textColor = TextColor.SPECIAL_POSITIVE;
                    i0Var.j0(-404966681);
                    int iC2 = aVar.c(textStyle2, textColor, i0Var, (((i4 | 4150) >> 3) & 896) | 566);
                    i0Var.j0(-978956437);
                    dVar.c(i3 + " mins");
                    i0Var.s(false);
                    dVar.f(iC2);
                    i0Var.s(false);
                    i0Var.j0(-404966681);
                    int iC3 = aVar.c(textStyle, null, i0Var, i5);
                    i0Var.j0(1983211720);
                    dVar.c(" of your time by using\nyour list to search on Instamart");
                    i0Var.s(false);
                    dVar.f(iC3);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var2, 0), null, androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.5f, 1, androidx.compose.foundation.layout.n2.f3607c), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var3, 0), null, androidx.compose.foundation.layout.n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 440, 120);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var4, 0), null, androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, androidx.compose.foundation.layout.n2.f3607c), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 440, 120);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var5, 0), null, androidx.compose.foundation.layout.n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 440, 120);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
        }
    }
}
