package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35697a;
    public final androidx.compose.ui.layout.c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35698c;

    public u7(String str, androidx.compose.ui.layout.c0 c0Var, String str2) {
        str.getClass();
        c0Var.getClass();
        str2.getClass();
        this.f35697a = str;
        this.b = c0Var;
        this.f35698c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) obj;
        return Intrinsics.e(this.f35697a, u7Var.f35697a) && Intrinsics.e(this.b, u7Var.b) && Intrinsics.e(this.f35698c, u7Var.f35698c);
    }

    public final int hashCode() {
        return this.f35698c.hashCode() + ((this.b.hashCode() + (this.f35697a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegisteredMealAnchor(tooltipId=");
        sb.append(this.f35697a);
        sb.append(", coordinates=");
        sb.append(this.b);
        sb.append(", screenName=");
        return androidx.camera.camera2.internal.l.v(sb, this.f35698c, ")");
    }
}
