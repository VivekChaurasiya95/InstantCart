package in.swiggy.android.track.v4.data.criticalcomms.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66448a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LabelFont f66449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LabelFont f66452f;

    public d(String str, String str2, String str3, String str4, LabelFont labelFont, LabelFont labelFont2) {
        this.f66448a = str;
        this.b = str2;
        this.f66449c = labelFont;
        this.f66450d = str3;
        this.f66451e = str4;
        this.f66452f = labelFont2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f66448a.equals(dVar.f66448a) && Intrinsics.e(this.b, dVar.b) && this.f66449c == dVar.f66449c && this.f66450d.equals(dVar.f66450d) && Intrinsics.e(this.f66451e, dVar.f66451e) && this.f66452f == dVar.f66452f;
    }

    public final int hashCode() {
        int iHashCode = this.f66448a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LabelFont labelFont = this.f66449c;
        int iB = w.b((iHashCode2 + (labelFont == null ? 0 : labelFont.hashCode())) * 31, 31, this.f66450d);
        String str2 = this.f66451e;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont2 = this.f66452f;
        return iHashCode3 + (labelFont2 != null ? labelFont2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackCriticalCommsTextData(text=", this.f66448a, ", textColor=", this.b, ", textFontName=");
        sbW.append(this.f66449c);
        sbW.append(", subtext=");
        sbW.append(this.f66450d);
        sbW.append(", subtextColor=");
        sbW.append(this.f66451e);
        sbW.append(", subtextFontName=");
        sbW.append(this.f66452f);
        sbW.append(")");
        return sbW.toString();
    }
}
