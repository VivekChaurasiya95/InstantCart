package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import android.graphics.drawable.GradientDrawable;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends in.swiggy.android.widget.list.expandable.cta.di.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f81347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GradientDrawable.Orientation f81348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f81349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GradientDrawable.Orientation f81350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.lottie.a f81351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f81352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f81353m;
    public final in.swiggy.android.commonsui.utils.dls.g n;
    public final TextColor o;
    public final TextColor p;

    public n(String str, String str2, String str3, List list, GradientDrawable.Orientation orientation, List list2, GradientDrawable.Orientation orientation2, in.swiggy.dls.componentkit.lottie.a aVar, k kVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.commonsui.utils.dls.g gVar, TextColor textColor, TextColor textColor2) {
        str.getClass();
        str3.getClass();
        list.getClass();
        orientation.getClass();
        list2.getClass();
        orientation2.getClass();
        this.f81344d = str;
        this.f81345e = str2;
        this.f81346f = str3;
        this.f81347g = list;
        this.f81348h = orientation;
        this.f81349i = list2;
        this.f81350j = orientation2;
        this.f81351k = aVar;
        this.f81352l = kVar;
        this.f81353m = aVar2;
        this.n = gVar;
        this.o = textColor;
        this.p = textColor2;
    }

    public final boolean T() {
        Integer intOrNull = StringsKt.toIntOrNull(this.f81344d);
        String str = this.f81345e;
        Integer intOrNull2 = str != null ? StringsKt.toIntOrNull(str) : null;
        return (intOrNull == null || intOrNull2 == null || intOrNull2.intValue() == 0 || intOrNull.intValue() == 0 || intOrNull2.intValue() <= intOrNull.intValue()) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (Intrinsics.e(this.f81344d, nVar.f81344d) && Intrinsics.e(this.f81345e, nVar.f81345e) && Intrinsics.e(this.f81346f, nVar.f81346f) && Intrinsics.e(this.f81347g, nVar.f81347g) && this.f81348h == nVar.f81348h && Intrinsics.e(this.f81349i, nVar.f81349i) && this.f81350j == nVar.f81350j && Intrinsics.e(this.f81351k, nVar.f81351k) && Intrinsics.e(this.f81352l, nVar.f81352l) && this.f81353m == nVar.f81353m && this.n == nVar.n && this.o == nVar.o && this.p == nVar.p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f81344d.hashCode() * 31;
        String str = this.f81345e;
        int iHashCode2 = (this.f81350j.hashCode() + androidx.camera.camera2.internal.l.d((this.f81348h.hashCode() + androidx.camera.camera2.internal.l.d(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f81346f), 31, this.f81347g)) * 31, 31, this.f81349i)) * 31;
        in.swiggy.dls.componentkit.lottie.a aVar = this.f81351k;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        k kVar = this.f81352l;
        int iHashCode4 = (this.n.hashCode() + ((this.f81353m.hashCode() + ((iHashCode3 + (kVar == null ? 0 : kVar.hashCode())) * 31)) * 31)) * 31;
        TextColor textColor = this.o;
        int iHashCode5 = (iHashCode4 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.p;
        return iHashCode5 + (textColor2 != null ? textColor2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExpressSlaConfig(slaValue=", this.f81344d, ", projectedSlaValue=", this.f81345e, ", slaUnit=");
        androidx.activity.a.A(sbW, this.f81346f, ", backgroundGradientColorList=", this.f81347g, ", backgroundGradientOrientation=");
        sbW.append(this.f81348h);
        sbW.append(", foregroundGradientColorList=");
        sbW.append(this.f81349i);
        sbW.append(", foregroundGradientOrientation=");
        sbW.append(this.f81350j);
        sbW.append(", slaOverlayLottieDataModel=");
        sbW.append(this.f81351k);
        sbW.append(", headerConfig=");
        sbW.append(this.f81352l);
        sbW.append(", urlBuilder=");
        sbW.append(this.f81353m);
        sbW.append(", imageLoader=");
        sbW.append(this.n);
        sbW.append(", textColor=");
        sbW.append(this.o);
        sbW.append(", subtextColor=");
        return o6.p(sbW, this.p, ")");
    }
}
