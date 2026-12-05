package in.swiggy.android.notificationkit.models;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60382a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f60385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f60386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f60387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f60389i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f60390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f60391k;

    public c(String str, String str2, boolean z, String str3, Integer num, Integer num2, boolean z2, String str4, String str5, String str6, List list) {
        list.getClass();
        this.f60382a = str;
        this.b = str2;
        this.f60383c = z;
        this.f60384d = str3;
        this.f60385e = num;
        this.f60386f = num2;
        this.f60387g = z2;
        this.f60388h = str4;
        this.f60389i = str5;
        this.f60390j = str6;
        this.f60391k = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f60382a, cVar.f60382a) && Intrinsics.e(this.b, cVar.b) && this.f60383c == cVar.f60383c && Intrinsics.e(this.f60384d, cVar.f60384d) && Intrinsics.e(this.f60385e, cVar.f60385e) && Intrinsics.e(this.f60386f, cVar.f60386f) && this.f60387g == cVar.f60387g && Intrinsics.e(this.f60388h, cVar.f60388h) && Intrinsics.e(this.f60389i, cVar.f60389i) && Intrinsics.e(this.f60390j, cVar.f60390j) && Intrinsics.e(this.f60391k, cVar.f60391k);
    }

    public final int hashCode() {
        String str = this.f60382a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f60383c);
        String str3 = this.f60384d;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f60385e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f60386f;
        int iC2 = w.c((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.f60387g);
        String str4 = this.f60388h;
        int iHashCode4 = (iC2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f60389i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f60390j;
        return this.f60391k.hashCode() + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LiveUpdateMeta(chipText=", this.f60382a, ", themeColor=", this.b, ", alertOnUpdate=");
        androidx.compose.ui.unit.a.B(sbW, this.f60383c, ", heroImageUrl=", this.f60384d, ", progress=");
        a1.A(sbW, this.f60385e, ", progressMax=", this.f60386f, ", progressIndeterminate=");
        androidx.compose.ui.unit.a.B(sbW, this.f60387g, ", startIcon=", this.f60388h, ", endIcon=");
        androidx.compose.ui.unit.a.z(sbW, this.f60389i, ", trackerIcon=", this.f60390j, ", actions=");
        return a1.m(sbW, this.f60391k, ")");
    }

    public c() {
        this(null, null, false, null, null, null, false, null, null, null, EmptyList.f87280a);
    }
}
