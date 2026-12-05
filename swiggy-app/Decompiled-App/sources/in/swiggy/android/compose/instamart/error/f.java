package in.swiggy.android.compose.instamart.error;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33150a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f33152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f33153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f33154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f33155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a f33156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f33157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f33158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f33159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f33160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f33161m;
    public final /* synthetic */ Function1 n;

    public /* synthetic */ f(q qVar, int i2, float f2, boolean z, String str, j jVar, in.swiggy.android.dls.imageloading.a aVar, String str2, String str3, int i3, androidx.compose.ui.unit.d dVar, String str4, Function1 function1, int i4) {
        this.f33150a = i4;
        this.b = qVar;
        this.f33151c = i2;
        this.f33152d = f2;
        this.f33153e = z;
        this.f33154f = str;
        this.f33155g = jVar;
        this.f33156h = aVar;
        this.f33157i = str2;
        this.f33158j = str3;
        this.f33159k = i3;
        this.f33160l = dVar;
        this.f33161m = str4;
        this.n = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        q qVarG;
        int i2;
        Function0 function0;
        Function1 function1;
        Function2 function2;
        boolean z;
        i0 i0Var;
        boolean z2;
        Function0 function3;
        w0 w0Var;
        i0 i0Var2;
        boolean z3;
        switch (this.f33150a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-1474047377, new f(this.b, this.f33151c, this.f33152d, this.f33153e, this.f33154f, this.f33155g, this.f33156h, this.f33157i, this.f33158j, this.f33159k, this.f33160l, this.f33161m, this.n, 1), i0Var3), i0Var3, 48, 1);
                } else {
                    i0Var3.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar2;
                if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q qVarE = n2.e(this.b, 1.0f);
                    n nVar = n.b;
                    q qVarThen = qVarE.then(this.f33151c > 0 ? k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f33152d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13) : nVar);
                    if (this.f33153e) {
                        i0Var4.j0(779691540);
                        qVarG = f2.g(nVar, f2.f(i0Var4), true);
                        i0Var4.s(false);
                    } else {
                        i0Var4.j0(779692887);
                        i0Var4.s(false);
                        qVarG = nVar;
                    }
                    q qVarThen2 = qVarThen.then(qVarG);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var4, qVarThen2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function4 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function4);
                    } else {
                        i0Var4.w0();
                    }
                    Function2 function5 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var4, z0VarD, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var4, kVarM, function6);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function7 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var4, numValueOf, function7);
                    Function1 function8 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var4, function8);
                    Function2 function9 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var4, qVarD, function9);
                    q qVarM = k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 1, n2.e(nVar, 0.8f));
                    androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
                    a0 a0VarA = z.a(k.f3587c, eVar, i0Var4, 48);
                    int iHashCode2 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarM);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function4);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, a0VarA, function5);
                    androidx.compose.runtime.j.r(i0Var4, kVarM2, function6);
                    androidx.activity.a.u(iHashCode2, i0Var4, function7, i0Var4, function8);
                    androidx.compose.runtime.j.r(i0Var4, qVarD2, function9);
                    j jVar = this.f33155g;
                    i0 i0Var5 = i0Var4;
                    i.a(this.f33154f, jVar.f33172c, this.f33156h, null, i0Var5, 0);
                    String str = this.f33157i;
                    if (str.length() > 0) {
                        i0Var5.j0(1532050740);
                        i2 = 1525975639;
                        function0 = function4;
                        function1 = function8;
                        function2 = function5;
                        x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar, 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var5, 3504, 0, 8144);
                        i0Var5 = i0Var5;
                        z = false;
                    } else {
                        i2 = 1525975639;
                        function0 = function4;
                        function1 = function8;
                        function2 = function5;
                        z = false;
                        i0Var5.j0(1525975639);
                    }
                    i0Var5.s(z);
                    String str2 = this.f33158j;
                    if (str2.length() > 0) {
                        i0Var5.j0(1532602509);
                        i0 i0Var6 = i0Var5;
                        x.g(str2, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str.length() == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var6, 432, 0, 8144);
                        i0Var = i0Var6;
                        z2 = false;
                    } else {
                        i0Var = i0Var5;
                        z2 = false;
                        i0Var.j0(i2);
                    }
                    i0Var.s(z2);
                    q qVarO = k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    a0 a0VarA2 = z.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(z2)), eVar, i0Var, 54);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        function3 = function0;
                        i0Var.l(function3);
                    } else {
                        function3 = function0;
                        i0Var.w0();
                    }
                    Function2 function10 = function2;
                    androidx.compose.runtime.j.r(i0Var, a0VarA2, function10);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
                    Function1 function11 = function1;
                    androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function11);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
                    in.swiggy.android.dlsutils.state.a aVar = jVar.f33175f;
                    Function1 function12 = this.n;
                    w0 w0Var2 = l.f6605a;
                    if (aVar == null) {
                        i0Var.j0(330866971);
                        i0Var.s(false);
                        w0Var = w0Var2;
                    } else {
                        i0Var.j0(330866972);
                        q qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 288.0f, 1, nVar);
                        z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode4 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                        q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarU);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function3);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD2, function10);
                        androidx.compose.runtime.j.r(i0Var, kVarM4, function6);
                        androidx.activity.a.u(iHashCode4, i0Var, function7, i0Var, function11);
                        androidx.compose.runtime.j.r(i0Var, qVarD4, function9);
                        boolean zG = i0Var.g(function12);
                        Object objU = i0Var.U();
                        if (zG) {
                            w0Var = w0Var2;
                        } else {
                            w0Var = w0Var2;
                            if (objU == w0Var) {
                            }
                            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.g(in.swiggy.android.dlsutils.state.a.a(aVar, null, null, null, (Function0) objU, null, 131063), i0Var, 0);
                            i0Var.s(true);
                            i0Var.s(false);
                        }
                        objU = new in.swiggy.address.formV2.ui.common.d(6, function12);
                        i0Var.t0(objU);
                        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.g(in.swiggy.android.dlsutils.state.a.a(aVar, null, null, null, (Function0) objU, null, 131063), i0Var, 0);
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    String str3 = this.f33161m;
                    if (str3.length() > 0) {
                        i0Var.j0(331469178);
                        ButtonType buttonType = ButtonType.Primary;
                        NormalButtonSize normalButtonSize = NormalButtonSize.Medium;
                        boolean zG2 = i0Var.g(function12);
                        Object objU2 = i0Var.U();
                        if (zG2 || objU2 == w0Var) {
                            objU2 = new in.swiggy.address.formV2.ui.common.d(7, function12);
                            i0Var.t0(objU2);
                        }
                        androidx.camera.core.impl.utils.executor.i.g(buttonType, str3, null, normalButtonSize, false, null, (Function0) objU2, i0Var, 3078);
                        i0Var2 = i0Var;
                        z3 = false;
                    } else {
                        i0Var2 = i0Var;
                        z3 = false;
                        i0Var2.j0(323404993);
                    }
                    i0Var2.s(z3);
                    i0Var2.s(true);
                    int i3 = this.f33159k;
                    if (i3 > 0) {
                        i0Var2.j0(1534797309);
                        n1.a(i0Var2, n2.g(nVar, this.f33160l.n0(i3)));
                    } else {
                        i0Var2.j0(1525975639);
                    }
                    i0Var2.s(z3);
                    i0Var2.s(true);
                    i0Var2.s(true);
                } else {
                    i0Var4.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
