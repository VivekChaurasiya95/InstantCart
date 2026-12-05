package in.swiggy.dls.componentkit.reminderWidgetV2.datamodels;

import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f81727a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f81728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f81730e;

    public b(c cVar, String str, TextStyleV2 textStyleV2, String str2, TextStyleV2 textStyleV3) {
        this.f81727a = cVar;
        this.b = str;
        this.f81728c = textStyleV2;
        this.f81729d = str2;
        this.f81730e = textStyleV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f81727a.equals(bVar.f81727a) && Intrinsics.e(this.b, bVar.b) && this.f81728c == bVar.f81728c && Intrinsics.e(this.f81729d, bVar.f81729d) && this.f81730e == bVar.f81730e;
    }

    public final int hashCode() {
        int iHashCode = this.f81727a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f81728c;
        int iHashCode3 = (iHashCode2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        String str2 = this.f81729d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextStyleV2 textStyleV3 = this.f81730e;
        return iHashCode4 + (textStyleV3 != null ? textStyleV3.hashCode() : 0);
    }

    public final String toString() {
        return "HeaderStyleInfo(padding=" + this.f81727a + ", titleColor=" + this.b + ", titleFontStyleV2=" + this.f81728c + ", subtitleColor=" + this.f81729d + ", subtitleFontStyleV2=" + this.f81730e + ")";
    }
}
