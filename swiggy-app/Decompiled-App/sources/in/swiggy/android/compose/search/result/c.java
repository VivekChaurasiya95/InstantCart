package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36571a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f36572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f36573d;

    public c(String str, long j2, b0 b0Var, a0 a0Var) {
        str.getClass();
        b0Var.getClass();
        a0Var.getClass();
        this.f36571a = str;
        this.b = j2;
        this.f36572c = b0Var;
        this.f36573d = a0Var;
    }

    @Override // in.swiggy.android.compose.search.result.e
    public final long a() {
        return this.b;
    }

    @Override // in.swiggy.android.compose.search.result.e
    public final String b() {
        return this.f36571a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f36571a, cVar.f36571a) && this.b == cVar.b && Intrinsics.e(this.f36572c, cVar.f36572c) && Intrinsics.e(this.f36573d, cVar.f36573d);
    }

    public final int hashCode() {
        return this.f36573d.hashCode() + ((this.f36572c.hashCode() + androidx.camera.camera2.internal.l.c(this.f36571a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "Redirect(launchId=", this.f36571a, ", sessionId=");
        sbO.append(", request=");
        sbO.append(this.f36572c);
        sbO.append(", redirection=");
        sbO.append(this.f36573d);
        sbO.append(")");
        return sbO.toString();
    }
}
