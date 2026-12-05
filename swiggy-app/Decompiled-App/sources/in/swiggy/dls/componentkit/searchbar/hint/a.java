package in.swiggy.dls.componentkit.searchbar.hint;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82010a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f82014f;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(boolean z, String str, String str2, List list, boolean z2, String str3, int i2) {
        boolean z3 = (i2 & 1) != 0 ? true : z;
        this((i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 32) != 0 ? null : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, z3, (i2 & 16) != 0 ? false : z2);
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.f82011c;
    }

    public final List c() {
        return this.f82012d;
    }

    public final boolean d() {
        return this.f82013e;
    }

    public final boolean e() {
        return this.f82010a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82010a == aVar.f82010a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f82011c, aVar.f82011c) && Intrinsics.e(this.f82012d, aVar.f82012d) && this.f82013e == aVar.f82013e && Intrinsics.e(this.f82014f, aVar.f82014f);
    }

    public final int hashCode() {
        int iC = w.c(l.d(w.b(w.b(Boolean.hashCode(this.f82010a) * 31, 31, this.b), 31, this.f82011c), 31, this.f82012d), 31, this.f82013e);
        String str = this.f82014f;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("PlaceholderData(isSearchBarQueryEmpty=", ", fallbackPlaceholderHint=", this.b, this.f82010a, ", hintPlaceholder=");
        androidx.activity.a.A(sbH, this.f82011c, ", hintTokens=", this.f82012d, ", shouldShuffleList=");
        sbH.append(this.f82013e);
        sbH.append(", staticPlaceholder=");
        sbH.append(this.f82014f);
        sbH.append(")");
        return sbH.toString();
    }

    public a(String str, String str2, String str3, List list, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f82010a = z;
        this.b = str;
        this.f82011c = str2;
        this.f82012d = list;
        this.f82013e = z2;
        this.f82014f = str3;
    }
}
