package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66646a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.gradient.b f66648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.gradient.b f66649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RemoteLottieItem f66650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f66651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PILLTYPE f66652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f66653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f66654j;

    public m(String str, String str2, String str3, in.swiggy.android.tejas.commons.gradient.b bVar, in.swiggy.android.tejas.commons.gradient.b bVar2, RemoteLottieItem remoteLottieItem, c cVar, PILLTYPE pilltype, String str4, String str5) {
        str.getClass();
        str3.getClass();
        pilltype.getClass();
        this.f66646a = str;
        this.b = str2;
        this.f66647c = str3;
        this.f66648d = bVar;
        this.f66649e = bVar2;
        this.f66650f = remoteLottieItem;
        this.f66651g = cVar;
        this.f66652h = pilltype;
        this.f66653i = str4;
        this.f66654j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f66646a, mVar.f66646a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f66647c, mVar.f66647c) && Intrinsics.e(this.f66648d, mVar.f66648d) && Intrinsics.e(this.f66649e, mVar.f66649e) && Intrinsics.e(this.f66650f, mVar.f66650f) && Intrinsics.e(this.f66651g, mVar.f66651g) && this.f66652h == mVar.f66652h && Intrinsics.e(this.f66653i, mVar.f66653i) && Intrinsics.e(this.f66654j, mVar.f66654j);
    }

    public final int hashCode() {
        int iHashCode = this.f66646a.hashCode() * 31;
        String str = this.b;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f66647c);
        in.swiggy.android.tejas.commons.gradient.b bVar = this.f66648d;
        int iHashCode2 = (iB + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.f66649e;
        int iHashCode3 = (iHashCode2 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        RemoteLottieItem remoteLottieItem = this.f66650f;
        int iHashCode4 = (iHashCode3 + (remoteLottieItem == null ? 0 : remoteLottieItem.hashCode())) * 31;
        c cVar = this.f66651g;
        int iHashCode5 = (this.f66652h.hashCode() + ((iHashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31)) * 31;
        String str2 = this.f66653i;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66654j;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StatusWidgetPill(text=", this.f66646a, ", projectedSlaValue=", this.b, ", subText=");
        sbW.append(this.f66647c);
        sbW.append(", backgroundGradientStyle=");
        sbW.append(this.f66648d);
        sbW.append(", foregroundGradientStyle=");
        sbW.append(this.f66649e);
        sbW.append(", lottieInfo=");
        sbW.append(this.f66650f);
        sbW.append(", headerSection=");
        sbW.append(this.f66651g);
        sbW.append(", pillType=");
        sbW.append(this.f66652h);
        sbW.append(", textColor=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f66653i, ", subtextColor=", this.f66654j, ")");
    }
}
