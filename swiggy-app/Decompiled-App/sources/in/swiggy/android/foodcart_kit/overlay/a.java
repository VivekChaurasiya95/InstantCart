package in.swiggy.android.foodcart_kit.overlay;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51275a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51277d;

    public a(String str, int i2, boolean z, boolean z2) {
        this.f51275a = str;
        this.b = i2;
        this.f51276c = z;
        this.f51277d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51275a, aVar.f51275a) && this.b == aVar.b && this.f51276c == aVar.f51276c && this.f51277d == aVar.f51277d;
    }

    public final int hashCode() {
        String str = this.f51275a;
        return Boolean.hashCode(this.f51277d) + w.c(l.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.f51276c);
    }

    public final String toString() {
        return k.k(androidx.activity.a.r(this.b, "TransparentCartOverlayGeometry(sessionId=", this.f51275a, ", heightPx=", ", isVisible="), this.f51276c, ", isFullScreen=", this.f51277d, ")");
    }

    public /* synthetic */ a() {
        this(null, 0, false, false);
    }
}
