package in.swiggy.android.widget.dish.compose;

import android.content.Context;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.dish.compose.kit.DishBadgeSlotPosition;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstBadgeSlotPosition;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70743a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f70744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f70745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f70746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f70747f;

    public /* synthetic */ c(String str, BusinessLine businessLine, boolean z, String str2, List list) {
        this.f70744c = str;
        this.f70746e = businessLine;
        this.b = z;
        this.f70745d = str2;
        this.f70747f = list;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        c0 c0Var;
        String str;
        Object obj4;
        androidx.compose.ui.g gVar;
        boolean z;
        int i2 = this.f70743a;
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
        Object obj5 = this.f70747f;
        Object obj6 = this.f70746e;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        switch (i2) {
            case 0:
                BusinessLine businessLine = (BusinessLine) obj6;
                List list = (List) obj5;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6880c;
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).g(yVar) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    int iS = dVar.S(yVar.d());
                    int iS2 = dVar.S(yVar.c());
                    coil.request.k kVarC = in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 224, businessLine, this.f70744c, true, false, false, false), ImageBucket.AGGRESSIVE, i0Var, 48);
                    androidx.compose.ui.graphics.painter.c cVarM = t.M(i0Var);
                    androidx.compose.ui.graphics.painter.c cVarM2 = t.M(i0Var);
                    boolean z2 = this.b;
                    if (z2) {
                        i0Var.j0(-1595955055);
                        c0 c0VarN = t.N();
                        i0Var.s(false);
                        c0Var = c0VarN;
                    } else {
                        i0Var.j0(2065023261);
                        i0Var.s(false);
                        c0Var = null;
                    }
                    coil.compose.l.b(kVarC, null, wVar.b(nVar), cVarM, cVarM2, null, null, null, null, androidx.compose.ui.layout.o.f7679a, c0Var, i0Var, 36912, 6, 11232);
                    androidx.compose.ui.q qVarA = wVar.a(nVar, gVar2);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(1482171088);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        t.j((in.swiggy.android.widget.dish.compose.kit.s) it.next(), yVar.d(), z2, businessLine, null, i0Var, 0, 16);
                        gVar2 = gVar2;
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.IMAGE_TOP_LEFT, wVar.a(nVar, androidx.compose.ui.b.f6879a), null, i0Var, 6, 4);
                    in.swiggy.android.widget.instamart.item.kit.marker.c.a(DishBadgeSlotPosition.IMAGE_TOP_RIGHT, wVar.a(nVar, gVar2), null, i0Var, 6, 4);
                    String str2 = this.f70745d;
                    if (str2 == null) {
                        i0Var.j0(2065816706);
                    } else {
                        i0Var.j0(2065816707);
                        coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 224, businessLine, str2, true, false, false, false), ImageBucket.AGGRESSIVE, i0Var, 48), null, n2.o(wVar.a(nVar, androidx.compose.ui.b.f6882e), 150.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) obj6;
                Map map = (Map) obj5;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6880c;
                yVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar2).g(yVar2) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    float fN0 = dVar2.n0(1);
                    int iS3 = dVar2.S(yVar2.d() - (2.0f * fN0));
                    if (iS3 < 1) {
                        iS3 = 1;
                    }
                    boolean z3 = this.b;
                    boolean zH = i0Var2.h(z3);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zH || objU == w0Var) {
                        if (z3) {
                            float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                            in.swiggy.android.accounts.utils.b.C(fArrG);
                            objU = new c0(fArrG);
                        } else {
                            objU = null;
                        }
                        i0Var2.t0(objU);
                    }
                    b0 b0Var = (b0) objU;
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var2, 0);
                    boolean zG = i0Var2.g(context);
                    String str3 = this.f70744c;
                    boolean zG2 = zG | i0Var2.g(str3) | i0Var2.e(iS3);
                    int i3 = iS3;
                    Object objU2 = i0Var2.U();
                    if (zG2 || objU2 == w0Var) {
                        if (str3 == null) {
                            str = null;
                        } else {
                            String str4 = !StringsKt.T(str3) ? str3 : null;
                            if (str4 != null) {
                                BusinessLine businessLine2 = BusinessLine.Food;
                                context.getClass();
                                businessLine2.getClass();
                                boolean zX = kotlin.text.x.x(str4, "http", false);
                                String strJ = str4;
                                if (!zX) {
                                    strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, str4, i3, i3, false, false, false, businessLine2, false, false, 1536);
                                }
                                str = strJ;
                            } else {
                                str = null;
                            }
                        }
                        i0Var2.t0(str);
                        obj4 = str;
                    } else {
                        b0Var = b0Var;
                        str3 = str3;
                        i3 = i3;
                        obj4 = objU2;
                    }
                    String str5 = (String) obj4;
                    float fN1 = dVar2.n0(i3);
                    String str6 = str3 == null ? "" : str3;
                    if (StringsKt.T(str6) || aVar == null) {
                        String str7 = str6;
                        gVar = gVar3;
                        if (StringsKt.T(str7)) {
                            i0Var2.j0(2029213230);
                            in.swiggy.android.dls.compose.imagecard.g.a(null, n2.o(n1.g(nVar, fN0, fN0), fN1), cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 224774, 0, 1920);
                            z = false;
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(2028718997);
                            coil.compose.l.b(str5, null, n2.o(n1.g(nVar, fN0, fN0), fN1), cVarA0, cVarA0, cVarA0, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var2, 299056, 6, 11200);
                            z = false;
                            i0Var2.s(false);
                        }
                    } else {
                        i0Var2.j0(2028223617);
                        String str8 = str6;
                        gVar = gVar3;
                        in.swiggy.android.dls.compose.imagecard.g.b(str8, aVar, n2.o(n1.g(nVar, fN0, fN0), fN1), cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 1798144, 16128);
                        z = false;
                        i0Var2.s(false);
                    }
                    k0 k0Var = n2.f3607c;
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(k0Var, fN0, wVar2.X1(), androidx.compose.foundation.shape.g.b(16.0f)), i0Var2, z ? 1 : 0);
                    String str9 = this.f70745d;
                    if (str9 == null || StringsKt.T(str9)) {
                        str9 = null;
                    }
                    if (str9 == null) {
                        i0Var2.j0(2030114740);
                    } else {
                        i0Var2.j0(2030114741);
                        int i4 = (int) (i3 * 0.3f);
                        int i5 = i4 < 1 ? 1 : i4;
                        boolean zG3 = i0Var2.g(str9) | i0Var2.e(i5) | i0Var2.e(i5);
                        Object objU3 = i0Var2.U();
                        if (zG3 || objU3 == w0Var) {
                            objU3 = in.swiggy.android.widget.compose.kit.r.a(i5, i5, 248, null, str9, false, false, false, false);
                            i0Var2.t0(objU3);
                        }
                        coil.compose.l.a((String) objU3, null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(wVar.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), dVar2.n0(i5)), dVar2.n0(i5)), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                        z = false;
                    }
                    i0Var2.s(z);
                    in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.IMAGE_TOP_LEFT, map, wVar.a(nVar, androidx.compose.ui.b.f6879a), i0Var2, 6, 0);
                    in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.IMAGE_TOP_RIGHT, map, wVar.a(nVar, gVar), i0Var2, 6, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(boolean z, String str, in.swiggy.android.dls.imageloading.a aVar, String str2, Map map) {
        this.b = z;
        this.f70744c = str;
        this.f70746e = aVar;
        this.f70745d = str2;
        this.f70747f = map;
    }
}
