package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44399a;
    public final boolean b;

    public g(String str, boolean z) {
        this.f44399a = str;
        this.b = z;
    }

    public final String a() {
        return this.f44399a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f44399a, gVar.f44399a) && this.b == gVar.b;
    }

    public final int hashCode() {
        String str = this.f44399a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("Unfilled(hintText=", this.f44399a, ", isEnabled=", this.b, ")");
    }
}
