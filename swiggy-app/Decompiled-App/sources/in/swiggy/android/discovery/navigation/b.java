package in.swiggy.android.discovery.navigation;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.b2;
import in.swiggy.android.mndutils.navigation.c1;
import in.swiggy.android.mndutils.navigation.c2;
import in.swiggy.android.mndutils.navigation.d1;
import in.swiggy.android.mndutils.navigation.d2;
import in.swiggy.android.mndutils.navigation.d3;
import in.swiggy.android.mndutils.navigation.e2;
import in.swiggy.android.mndutils.navigation.f1;
import in.swiggy.android.mndutils.navigation.f2;
import in.swiggy.android.mndutils.navigation.f4;
import in.swiggy.android.mndutils.navigation.g2;
import in.swiggy.android.mndutils.navigation.i1;
import in.swiggy.android.mndutils.navigation.i3;
import in.swiggy.android.mndutils.navigation.j1;
import in.swiggy.android.mndutils.navigation.k1;
import in.swiggy.android.mndutils.navigation.k3;
import in.swiggy.android.mndutils.navigation.n3;
import in.swiggy.android.mndutils.navigation.o;
import in.swiggy.android.mndutils.navigation.o2;
import in.swiggy.android.mndutils.navigation.p0;
import in.swiggy.android.mndutils.navigation.p2;
import in.swiggy.android.mndutils.navigation.q1;
import in.swiggy.android.mndutils.navigation.q3;
import in.swiggy.android.mndutils.navigation.r;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.s0;
import in.swiggy.android.mndutils.navigation.s1;
import in.swiggy.android.mndutils.navigation.u1;
import in.swiggy.android.mndutils.navigation.v1;
import in.swiggy.android.mndutils.navigation.w0;
import in.swiggy.android.mndutils.navigation.x1;
import in.swiggy.android.mndutils.navigation.x3;
import in.swiggy.android.mndutils.navigation.y1;
import in.swiggy.android.mndutils.navigation.z0;
import in.swiggy.android.mndutils.navigation.z3;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f42012a;
    public final MutableLiveData b;

    public b() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f42012a = mutableLiveData;
        this.b = mutableLiveData;
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void A(String str) {
        this.f42012a.setValue(new l(new v1(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void B(String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f42012a.setValue(new l(new z0(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void C(String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f42012a.setValue(new l(new d1(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void D(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f42012a.setValue(new l(new q3(toolTipTargetData)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void E(String str, String str2) {
        this.f42012a.setValue(new l(new n3(str, str2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void F(HashMap map) {
        this.f42012a.setValue(new l(new u1(map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void G(IMProductWithAnalytics iMProductWithAnalytics, boolean z, ArrayList arrayList, HashMap map) {
        this.f42012a.setValue(new l(new g2(iMProductWithAnalytics, Boolean.valueOf(z), arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void H(String str, String str2) {
        this.f42012a.setValue(new l(new b2(str, str2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void I(String str, ArrayList arrayList, HashMap map) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f42012a.setValue(new l(new r0(str, arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void J(String str, String str2, String str3, HashMap map) {
        str2.getClass();
        this.f42012a.setValue(new l(new f1(str, str2, str3, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void K(String str, boolean z) {
        this.f42012a.setValue(new l(new p0(str, z)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void L() {
        this.f42012a.setValue(new l(new s0()));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void a(int i2) {
        this.f42012a.setValue(new l(new p2(i2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void b(IMProductWithAnalytics iMProductWithAnalytics) {
        this.f42012a.setValue(new l(new d2(iMProductWithAnalytics)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void c(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list, boolean z) {
        list.getClass();
        this.f42012a.setValue(new l(new k3(iMProductWithAnalytics, arrayList, map, list, z)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final MutableLiveData f() {
        return this.b;
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void g(HashMap map) {
        this.f42012a.setValue(new l(new d3(map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void h(ArrayList arrayList, HashMap map, HashMap map2) {
        map.getClass();
        this.f42012a.setValue(new l(new i3(arrayList, map, map2)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void i(String str, String str2, String str3, String str4, ArrayList arrayList) {
        this.f42012a.setValue(new l(new f4("contextual_discovery", str, str2, str3, str4, null, null, arrayList)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void j(IMFeedback iMFeedback) {
        this.f42012a.setValue(new l(new e2(iMFeedback)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void k(HashMap map) {
        this.f42012a.setValue(new l(new q1(map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void l(String str) {
        this.f42012a.setValue(new l(new o(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void m() {
        this.f42012a.setValue(new l(y1.f57429a));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void n() {
        this.f42012a.setValue(new l(k1.f57311a));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void o(String str, PopupInfo popupInfo) {
        str.getClass();
        popupInfo.getClass();
        this.f42012a.setValue(new l(new i1(str, popupInfo)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void p() {
        this.f42012a.setValue(new l(w0.f57410a));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void q(String str, boolean z) {
        str.getClass();
        this.f42012a.setValue(new l(new c1(str, z)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void r(String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f42012a.setValue(new l(new j1(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void s(String str, List list, String str2, ArrayList arrayList, HashMap map) {
        this.f42012a.setValue(new l(new x3(str, list, str2, arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void t(String str) {
        this.f42012a.setValue(new l(new o2(str)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void u(IMProductWithAnalytics iMProductWithAnalytics, String str, boolean z, ArrayList arrayList, HashMap map) {
        this.f42012a.setValue(new l(new f2(iMProductWithAnalytics, Boolean.valueOf(z), str, arrayList, map)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void v(OfferHalfCardInfo offerHalfCardInfo) {
        this.f42012a.setValue(new l(new x1(offerHalfCardInfo)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void w() {
        this.f42012a.setValue(new l(r.f57365a));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void x(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list) {
        list.getClass();
        this.f42012a.setValue(new l(new z3(iMProductWithAnalytics, arrayList, map, list)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void y(ProductCardWidgetDataModel productCardWidgetDataModel, List list) {
        list.getClass();
        this.f42012a.setValue(new l(new c2(productCardWidgetDataModel, list)));
    }

    @Override // in.swiggy.android.mndutils.interfaces.p
    public final void z() {
        this.f42012a.setValue(new l(s1.f57377a));
    }
}
