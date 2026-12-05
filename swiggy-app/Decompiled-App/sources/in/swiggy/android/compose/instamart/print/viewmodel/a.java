package in.swiggy.android.compose.instamart.print.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33652a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f33656f;

    public a(String str, String str2, String str3, String str4, boolean z, f fVar) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f33652a = str;
        this.b = str2;
        this.f33653c = str3;
        this.f33654d = str4;
        this.f33655e = z;
        this.f33656f = fVar;
    }

    public static a a(a aVar, f fVar) {
        String str = aVar.f33652a;
        String str2 = aVar.b;
        String str3 = aVar.f33653c;
        String str4 = aVar.f33654d;
        boolean z = aVar.f33655e;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new a(str, str2, str3, str4, z, fVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f33652a, aVar.f33652a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f33653c, aVar.f33653c) && Intrinsics.e(this.f33654d, aVar.f33654d) && this.f33655e == aVar.f33655e && this.f33656f.equals(aVar.f33656f);
    }

    public final int hashCode() {
        return this.f33656f.hashCode() + defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f33652a.hashCode() * 31, 31, this.b), 31, this.f33653c), 31, this.f33654d), 31, this.f33655e);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ConfigOptionUiItem(docId=", this.f33652a, ", controllerId=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f33653c, ", subTitle=", this.f33654d, ", isDividerVisible=");
        sbW.append(this.f33655e);
        sbW.append(", widget=");
        sbW.append(this.f33656f);
        sbW.append(")");
        return sbW.toString();
    }
}
