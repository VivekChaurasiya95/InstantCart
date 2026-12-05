package in.swiggy.android.track.v4.data.criticalcomms.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66441a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f66443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LabelFont f66445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LabelFont f66447h;

    public c(String str, String str2, String str3, Long l2, String str4, LabelFont labelFont, String str5, LabelFont labelFont2) {
        this.f66441a = str;
        this.b = str2;
        this.f66442c = str3;
        this.f66443d = l2;
        this.f66444e = str4;
        this.f66445f = labelFont;
        this.f66446g = str5;
        this.f66447h = labelFont2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66441a, cVar.f66441a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66442c, cVar.f66442c) && Intrinsics.e(this.f66443d, cVar.f66443d) && Intrinsics.e(this.f66444e, cVar.f66444e) && this.f66445f == cVar.f66445f && Intrinsics.e(this.f66446g, cVar.f66446g) && this.f66447h == cVar.f66447h;
    }

    public final int hashCode() {
        String str = this.f66441a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66442c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.f66443d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.f66444e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LabelFont labelFont = this.f66445f;
        int iHashCode6 = (iHashCode5 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str5 = this.f66446g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LabelFont labelFont2 = this.f66447h;
        return iHashCode7 + (labelFont2 != null ? labelFont2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackCriticalCommsOverlayData(imageId=", this.f66441a, ", text=", this.b, ", textSubtext=");
        sbW.append(this.f66442c);
        sbW.append(", endTimeEpochMillis=");
        sbW.append(this.f66443d);
        sbW.append(", textColor=");
        sbW.append(this.f66444e);
        sbW.append(", textFontName=");
        sbW.append(this.f66445f);
        sbW.append(", subtextColor=");
        sbW.append(this.f66446g);
        sbW.append(", subtextFontName=");
        sbW.append(this.f66447h);
        sbW.append(")");
        return sbW.toString();
    }
}
