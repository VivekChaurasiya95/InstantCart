package in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82352a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f82353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f82354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f82355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DoTextInfoV2 f82356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DoTextInfoV2 f82357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f82358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f82359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f82360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DoTextInfoV2 f82361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f82362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f82363m;
    public final in.swiggy.android.dodigitalmenu.navigator.b n;

    public a(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, e eVar, DoTextInfoV2 doTextInfoV4, e eVar2, DoTextInfoV2 doTextInfoV5, DoTextInfoV2 doTextInfoV6, e eVar3, ArrayList arrayList, Function0 function0, DoTextInfoV2 doTextInfoV7, boolean z, boolean z2, in.swiggy.android.dodigitalmenu.navigator.b bVar) {
        this.f82352a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f82353c = eVar;
        this.f82354d = doTextInfoV4;
        this.f82355e = eVar2;
        this.f82356f = doTextInfoV5;
        this.f82357g = doTextInfoV6;
        this.f82358h = eVar3;
        this.f82359i = arrayList;
        this.f82360j = function0;
        this.f82361k = doTextInfoV7;
        this.f82362l = z;
        this.f82363m = z2;
        this.n = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f82352a.equals(aVar.f82352a) && this.b.equals(aVar.b) && Intrinsics.e(this.f82353c, aVar.f82353c) && this.f82354d.equals(aVar.f82354d) && Intrinsics.e(this.f82355e, aVar.f82355e) && this.f82356f.equals(aVar.f82356f) && Intrinsics.e(this.f82357g, aVar.f82357g) && Intrinsics.e(this.f82358h, aVar.f82358h) && this.f82359i.equals(aVar.f82359i) && this.f82360j.equals(aVar.f82360j) && this.f82361k.equals(aVar.f82361k) && this.f82362l == aVar.f82362l && this.f82363m == aVar.f82363m && this.n == aVar.n;
        }
        return false;
    }

    public final int hashCode() {
        int iA = n0.a(this.b, this.f82352a.hashCode() * 31, 31);
        e eVar = this.f82353c;
        int iA2 = n0.a(this.f82354d, (iA + (eVar == null ? 0 : eVar.hashCode())) * 31, 31);
        e eVar2 = this.f82355e;
        int iA3 = n0.a(this.f82356f, (iA2 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31, 31);
        DoTextInfoV2 doTextInfoV2 = this.f82357g;
        int iHashCode = (iA3 + (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode())) * 31;
        e eVar3 = this.f82358h;
        return this.n.hashCode() + w.c(w.c(n0.a(this.f82361k, w.c(androidx.activity.a.e(this.f82360j, l.d((iHashCode + (eVar3 != null ? eVar3.hashCode() : 0)) * 31, 31, this.f82359i), 31), 31, true), 31), 31, this.f82362l), 31, this.f82363m);
    }

    public final String toString() {
        return "BalanceSummaryWidgetDataModel(headerText=" + this.f82352a + ", balanceText=" + this.b + ", balanceIcon=" + this.f82353c + ", infoText=" + this.f82354d + ", infoIcon=" + this.f82355e + ", dineCashInfoTitle=" + this.f82356f + ", videoGuideCta=" + this.f82357g + ", videoGuideIcon=" + this.f82358h + ", stepList=" + this.f82359i + ", onVideoGuideClick=" + this.f82360j + ", applyToolbarOverlayInset=true, footerText=" + this.f82361k + ", collapseEnabled=" + this.f82362l + ", initiallyCollapsed=" + this.f82363m + ", onCollapseStateChanged=" + this.n + ")";
    }
}
