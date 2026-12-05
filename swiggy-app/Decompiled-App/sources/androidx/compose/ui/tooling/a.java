package androidx.compose.ui.tooling;

import android.graphics.Color;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.b;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.s0;
import com.bumptech.glide.f;
import com.facebook.internal.x;
import in.swiggy.android.accounts.components.ui.header.t;
import in.swiggy.android.composer.c;
import in.swiggy.android.composer.common.e;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8720a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8721c;

    public /* synthetic */ a(int i2, int i3, String str, String str2) {
        this.f8720a = i3;
        this.b = str;
        this.f8721c = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        int i2 = this.f8720a;
        String str = this.f8721c;
        String str2 = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = PreviewActivity.f8718j;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    f.z(str2, str, i0Var, new Object[0]);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                t.k(str2, str, (m) obj, j.t(1));
                break;
            case 2:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i2 i2VarA = g2.a(k.f3589e, b.f6887j, i0Var2, 54);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    n nVar = n.b;
                    q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
                    g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    p.a(com.google.android.play.core.appupdate.b.A0(c.ic_plan_offer_tag, i0Var2, 0), "", k.o(n2.y(nVar, null, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                    h hVarA = i.a(str2, new s0((str.length() != 0 && e.a(str)) ? androidx.compose.ui.graphics.i0.b(Color.parseColor(str)) : in.swiggy.android.composer.feature.applycouponv2.a.b, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), null);
                    q qVarO = k.o(n2.y(nVar, null, 3), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i0Var2.j0(1076531830);
                    g0 g0Var = (g0) i0Var2.k(l0.f44793a);
                    i0Var2.s(false);
                    in.swiggy.android.commons.utils.c.q(hVarA, qVarO, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, null, g0Var.q, false, i0Var2, 48, 3120, 382972);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            case 3:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    n nVar2 = n.b;
                    q qVarO2 = k.o(nVar2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    a0 a0VarA = z.a(k.f3587c, b.f6890m, i0Var3, 0);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO2);
                    g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function1);
                    } else {
                        i0Var3.w0();
                    }
                    j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                    String str3 = str2 == null ? "" : str2;
                    TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                    TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    x.g(str3, textStyleV2, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var3, 805331376, 0, 7656);
                    x.g(str == null ? "" : str, TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD, textColor, k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var3, 805334448, 0, 7648);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.u(str2, str, (m) obj, j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.p.k(str2, str, (m) obj, j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.t.i(str2, str, (m) obj, j.t(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.license.compose.c.d(str2, str, (m) obj, j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                o.h(str2, str, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(String str, String str2, int i2) {
        this.f8720a = i2;
        this.b = str;
        this.f8721c = str2;
    }
}
