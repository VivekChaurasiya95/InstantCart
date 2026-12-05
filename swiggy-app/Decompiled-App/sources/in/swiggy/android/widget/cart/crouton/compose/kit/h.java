package in.swiggy.android.widget.cart.crouton.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69182a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69183c;

    public h(String str, String str2, String str3) {
        this.f69182a = str;
        this.b = str2;
        this.f69183c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f69182a.equals(hVar.f69182a) && this.b.equals(hVar.b) && Intrinsics.e(this.f69183c, hVar.f69183c);
    }

    public final int hashCode() {
        int iB = w.b(this.f69182a.hashCode() * 31, 31, this.b);
        String str = this.f69183c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(w.w("CartCroutonPostNudgeState(title=", this.f69182a, ", subtitle=", this.b, ", lottieUrl="), this.f69183c, ")");
    }
}
