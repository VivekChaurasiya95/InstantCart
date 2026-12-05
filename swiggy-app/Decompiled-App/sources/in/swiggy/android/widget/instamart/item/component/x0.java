package in.swiggy.android.widget.instamart.item.component;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74116a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c f74117c;

    public x0(String str, int i2, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar) {
        str.getClass();
        this.f74116a = str;
        this.b = i2;
        this.f74117c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.e(this.f74116a, x0Var.f74116a) && this.b == x0Var.b && Intrinsics.e(this.f74117c, x0Var.f74117c);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f74116a.hashCode() * 31, 31);
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.f74117c;
        return iB + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "SwitchItemAnimationRequest(overlayText=", this.f74116a, ", requiredDismissalCount=", ", completionToken=");
        sbR.append(this.f74117c);
        sbR.append(")");
        return sbR.toString();
    }
}
