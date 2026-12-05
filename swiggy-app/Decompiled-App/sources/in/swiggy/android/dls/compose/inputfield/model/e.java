package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44396a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44397c;

    public e(String str, boolean z, boolean z2) {
        this.f44396a = str;
        this.b = z;
        this.f44397c = z2;
    }

    public final String a() {
        return this.f44396a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.f44397c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f44396a, eVar.f44396a) && this.b == eVar.b && this.f44397c == eVar.f44397c;
    }

    public final int hashCode() {
        String str = this.f44396a;
        return Boolean.hashCode(this.f44397c) + defpackage.w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(com.airbnb.lottie.compose.a.r("Filled(hintText=", this.f44396a, ", isEnabled=", this.b, ", isError="), this.f44397c, ")");
    }
}
