package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n9 implements r9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35306a;
    public final in.swiggy.dls.common_component_kit.model.k b;

    public n9(String str, in.swiggy.dls.common_component_kit.model.k kVar) {
        str.getClass();
        this.f35306a = str;
        this.b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9)) {
            return false;
        }
        n9 n9Var = (n9) obj;
        return Intrinsics.e(this.f35306a, n9Var.f35306a) && this.b.equals(n9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35306a.hashCode() * 31);
    }

    public final String toString() {
        return "ContentNudge(nudgeId=" + this.f35306a + ", model=" + this.b + ")";
    }
}
