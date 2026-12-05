package in.swiggy.android.dosplitbill.presentation.mvi;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47291a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f47294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f47295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f47296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f47297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f47298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f47299j;

    public j(String str, String str2, boolean z, int i2, List list, List list2, List list3, String str3, boolean z2, String str4) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f47291a = str;
        this.b = str2;
        this.f47292c = z;
        this.f47293d = i2;
        this.f47294e = list;
        this.f47295f = list2;
        this.f47296g = list3;
        this.f47297h = str3;
        this.f47298i = z2;
        this.f47299j = str4;
    }

    public static j a(j jVar, String str, String str2, boolean z, int i2, List list, List list2, ArrayList arrayList, String str3, boolean z2, String str4, int i3) {
        if ((i3 & 1) != 0) {
            str = jVar.f47291a;
        }
        String str5 = str;
        if ((i3 & 2) != 0) {
            str2 = jVar.b;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            z = jVar.f47292c;
        }
        boolean z3 = z;
        if ((i3 & 8) != 0) {
            i2 = jVar.f47293d;
        }
        int i4 = i2;
        List list3 = (i3 & 16) != 0 ? jVar.f47294e : list;
        List list4 = (i3 & 32) != 0 ? jVar.f47295f : list2;
        List list5 = (i3 & 64) != 0 ? jVar.f47296g : arrayList;
        String str7 = (i3 & 128) != 0 ? jVar.f47297h : str3;
        boolean z4 = (i3 & 256) != 0 ? jVar.f47298i : z2;
        String str8 = (i3 & 512) != 0 ? jVar.f47299j : str4;
        jVar.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        str7.getClass();
        return new j(str5, str6, z3, i4, list3, list4, list5, str7, z4, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f47291a.equals(jVar.f47291a) && this.b.equals(jVar.b) && this.f47292c == jVar.f47292c && this.f47293d == jVar.f47293d && Intrinsics.e(this.f47294e, jVar.f47294e) && Intrinsics.e(this.f47295f, jVar.f47295f) && Intrinsics.e(this.f47296g, jVar.f47296g) && this.f47297h.equals(jVar.f47297h) && this.f47298i == jVar.f47298i && Intrinsics.e(this.f47299j, jVar.f47299j);
    }

    public final int hashCode() {
        int iC = w.c(w.b(l.d(l.d(l.d(l.b(this.f47293d, w.c(w.b(this.f47291a.hashCode() * 31, 31, this.b), 31, this.f47292c), 31), 31, this.f47294e), 31, this.f47295f), 31, this.f47296g), 31, this.f47297h), 31, this.f47298i);
        String str = this.f47299j;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("ContactState(title=", this.f47291a, ", ctaText=", this.b, ", multiSelect=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f47292c, ", maxSelection=", this.f47293d, ", allContacts=");
        com.google.android.gms.internal.ads.a.y(sbW, this.f47294e, ", filteredContacts=", this.f47295f, ", selectedContacts=");
        androidx.activity.a.B(sbW, this.f47296g, ", searchQuery=", this.f47297h, ", isLoading=");
        sbW.append(this.f47298i);
        sbW.append(", error=");
        sbW.append(this.f47299j);
        sbW.append(")");
        return sbW.toString();
    }
}
