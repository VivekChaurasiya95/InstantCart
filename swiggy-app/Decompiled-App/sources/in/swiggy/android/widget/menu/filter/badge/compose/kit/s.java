package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75282a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75284d;

    public s(String str, int i2, String str2, boolean z) {
        str.getClass();
        this.f75282a = str;
        this.b = i2;
        this.f75283c = str2;
        this.f75284d = z;
    }

    @Override // in.swiggy.android.widget.menu.filter.badge.compose.kit.t
    public final String a() {
        return this.f75282a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f75282a, sVar.f75282a) && this.b == sVar.b && this.f75283c.equals(sVar.f75283c) && this.f75284d == sVar.f75284d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75284d) + w.b(androidx.camera.camera2.internal.l.b(this.b, this.f75282a.hashCode() * 31, 31), 31, this.f75283c);
    }

    public final String toString() {
        return x0.n(androidx.activity.a.r(this.b, "Text(filterId=", this.f75282a, ", chipIndex=", ", text="), this.f75283c, ", isVisible=", this.f75284d, ")");
    }
}
