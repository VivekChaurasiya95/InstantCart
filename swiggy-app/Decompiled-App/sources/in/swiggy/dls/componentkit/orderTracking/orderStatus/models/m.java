package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import android.graphics.drawable.GradientDrawable;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends in.swiggy.android.widget.list.expandable.cta.di.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f81337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GradientDrawable.Orientation f81338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f81339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GradientDrawable.Orientation f81340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.lottie.a f81341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f81342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f81343l;

    public m(String str, String str2, List list, GradientDrawable.Orientation orientation, List list2, GradientDrawable.Orientation orientation2, in.swiggy.dls.componentkit.lottie.a aVar, TextColor textColor, TextColor textColor2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        orientation.getClass();
        list2.getClass();
        orientation2.getClass();
        this.f81335d = str;
        this.f81336e = str2;
        this.f81337f = list;
        this.f81338g = orientation;
        this.f81339h = list2;
        this.f81340i = orientation2;
        this.f81341j = aVar;
        this.f81342k = textColor;
        this.f81343l = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f81335d, mVar.f81335d) && Intrinsics.e(this.f81336e, mVar.f81336e) && Intrinsics.e(this.f81337f, mVar.f81337f) && this.f81338g == mVar.f81338g && Intrinsics.e(this.f81339h, mVar.f81339h) && this.f81340i == mVar.f81340i && Intrinsics.e(this.f81341j, mVar.f81341j) && this.f81342k == mVar.f81342k && this.f81343l == mVar.f81343l;
    }

    public final int hashCode() {
        int iHashCode = (this.f81340i.hashCode() + androidx.camera.camera2.internal.l.d((this.f81338g.hashCode() + androidx.camera.camera2.internal.l.d(w.b(this.f81335d.hashCode() * 31, 31, this.f81336e), 31, this.f81337f)) * 31, 31, this.f81339h)) * 31;
        in.swiggy.dls.componentkit.lottie.a aVar = this.f81341j;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        TextColor textColor = this.f81342k;
        int iHashCode3 = (iHashCode2 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f81343l;
        return iHashCode3 + (textColor2 != null ? textColor2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DefaultSlaConfig(slaValue=", this.f81335d, ", slaUnit=", this.f81336e, ", backgroundGradientColorList=");
        sbW.append(this.f81337f);
        sbW.append(", backgroundGradientOrientation=");
        sbW.append(this.f81338g);
        sbW.append(", foregroundGradientColorList=");
        sbW.append(this.f81339h);
        sbW.append(", foregroundGradientOrientation=");
        sbW.append(this.f81340i);
        sbW.append(", slaOverlayLottieDataModel=");
        sbW.append(this.f81341j);
        sbW.append(", textColor=");
        sbW.append(this.f81342k);
        sbW.append(", subtextColor=");
        return o6.p(sbW, this.f81343l, ")");
    }
}
