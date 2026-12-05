package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44398a;
    public final boolean b;

    public f(String str, boolean z) {
        this.f44398a = str;
        this.b = z;
    }

    public final String a() {
        return this.f44398a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f44398a, fVar.f44398a) && this.b == fVar.b;
    }

    public final int hashCode() {
        String str = this.f44398a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("Typing(hintText=", this.f44398a, ", isError=", this.b, ")");
    }
}
