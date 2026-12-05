package in.swiggy.android.track.v4.data.criticalcomms.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66438a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LabelFont f66439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66440d;

    public b(String str, String str2, LabelFont labelFont, boolean z) {
        this.f66438a = str;
        this.b = str2;
        this.f66439c = labelFont;
        this.f66440d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f66438a, bVar.f66438a) && Intrinsics.e(this.b, bVar.b) && this.f66439c == bVar.f66439c && this.f66440d == bVar.f66440d;
    }

    public final int hashCode() {
        String str = this.f66438a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont = this.f66439c;
        return Boolean.hashCode(this.f66440d) + ((iHashCode2 + (labelFont != null ? labelFont.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackCriticalCommsFooterData(text=", this.f66438a, ", textColor=", this.b, ", textFontName=");
        sbW.append(this.f66439c);
        sbW.append(", showLoader=");
        sbW.append(this.f66440d);
        sbW.append(")");
        return sbW.toString();
    }
}
