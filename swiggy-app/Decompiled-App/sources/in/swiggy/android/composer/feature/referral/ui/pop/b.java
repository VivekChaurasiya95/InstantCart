package in.swiggy.android.composer.feature.referral.ui.pop;

import android.content.Context;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.i0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.facebook.internal.x;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38508a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38509c;

    public /* synthetic */ b(in.swiggy.android.composer.feature.referral.data.a aVar, Function1 function1) {
        this.f38508a = 0;
        this.b = aVar;
        this.f38509c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38508a;
        Object obj3 = this.f38509c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                final in.swiggy.android.composer.feature.referral.data.a aVar = (in.swiggy.android.composer.feature.referral.data.a) obj4;
                final Function1 function1 = (Function1) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z2.a(androidx.compose.foundation.p.d(androidx.compose.ui.n.b, a0.f7009e, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(693106666, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.referral.ui.pop.c
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj5, Object obj6, Object obj7) {
                            in.swiggy.android.composer.feature.referral.data.n nVar;
                            y yVar = (y) obj5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj6;
                            int iIntValue2 = ((Integer) obj7).intValue();
                            yVar.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                float fD = yVar.d();
                                long j2 = a0.f7009e;
                                u0 u0Var = androidx.compose.ui.graphics.i0.b;
                                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(nVar2, j2, u0Var);
                                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                                int iHashCode = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function0 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function0);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                                int iS = dVar.S(fD);
                                int iS2 = dVar.S(fD);
                                in.swiggy.android.composer.feature.referral.data.a aVar2 = aVar;
                                String strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, aVar2 != null ? aVar2.f38134c : null, iS2, iS, false, false, false, BusinessLine.Food, false, false, 1728);
                                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.m(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(nVar2, 1.0f), fD)), androidx.compose.foundation.shape.g.b(20.0f));
                                int iIntValue3 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                                Integer num = com.bumptech.glide.d.f14991h;
                                if (num != null) {
                                    iIntValue3 = num.intValue();
                                }
                                int i3 = iIntValue3;
                                int iIntValue4 = in.swiggy.android.commonsui.ui.h.green_placeholder;
                                Integer num2 = com.bumptech.glide.d.f14991h;
                                if (num2 != null) {
                                    iIntValue4 = num2.intValue();
                                }
                                in.swiggy.android.composer.common.g.f(strJ, iS2, iS, androidx.compose.ui.layout.o.b, iIntValue4, i3, null, qVarA, in.swiggy.android.commons.utils.imageutil.g.f(aVar2 != null ? aVar2.f38134c : null, false, null, 56), i0Var2, 1575936);
                                i0 i0Var3 = i0Var2;
                                n1.a(i0Var3, n2.g(nVar2, 6.0f));
                                String str = aVar2 != null ? aVar2.f38133a : null;
                                if (str == null) {
                                    i0Var3.j0(-1013499756);
                                } else {
                                    i0Var3.j0(-1013499755);
                                    x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, 19.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
                                    i0Var3 = i0Var3;
                                }
                                i0Var3.s(false);
                                n1.a(i0Var3, n2.g(nVar2, 5.0f));
                                String str2 = aVar2 != null ? aVar2.b : null;
                                if (str2 == null) {
                                    i0Var3.j0(-1012857653);
                                } else {
                                    i0Var3.j0(-1012857652);
                                    i0 i0Var4 = i0Var3;
                                    x.g(str2, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(19.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), 2, null, 2, false, null, false, null, null, null, i0Var4, 1600944, 0, 8096);
                                    i0Var3 = i0Var4;
                                }
                                i0Var3.s(false);
                                n1.a(i0Var3, n2.g(nVar2, 12.0f));
                                String str3 = (aVar2 == null || (nVar = (in.swiggy.android.composer.feature.referral.data.n) CollectionsKt.W(0, aVar2.f38135d.b)) == null) ? null : nVar.f38253a;
                                if (str3 == null || str3.length() == 0) {
                                    i0Var3.j0(-1020810578);
                                } else {
                                    i0Var3.j0(-1012165577);
                                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(13.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar2, 1.0f).then(new b1(androidx.compose.ui.b.n)));
                                    in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
                                    in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.b;
                                    Function1 function2 = function1;
                                    boolean zG = i0Var3.g(function2) | i0Var3.i(aVar2);
                                    Object objU = i0Var3.U();
                                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                        objU = new d(0, function2, aVar2);
                                        i0Var3.t0(objU);
                                    }
                                    in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, (String) null, hVar, (Function0) objU, 1280), qVarM, null, null, null, null, i0Var3, 0, 60);
                                }
                                i0Var3.s(false);
                                com.swiggy.gandalf.widgets.v2.h.D(nVar2, 16.0f, i0Var3, true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 3078, 6);
                    Unit unit = Unit.f87273a;
                    boolean zI = i0Var.i(aVar);
                    Object objU = i0Var.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new GroupShareInviteCardKt$GroupShareInviteCard$1$2$1(aVar, null);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                m.a((String) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                m.c(iT, (androidx.compose.runtime.m) obj, (androidx.compose.ui.q) obj3, (String) obj4);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(String str, int i2, int i3, Object obj) {
        this.f38508a = i3;
        this.b = str;
        this.f38509c = obj;
    }
}
