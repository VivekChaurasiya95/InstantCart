package in.swiggy.android.commonsui.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32297a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PreInflationPriority f32298c;

    public a(int i2, int i3, PreInflationPriority preInflationPriority) {
        preInflationPriority.getClass();
        this.f32297a = i2;
        this.b = i3;
        this.f32298c = preInflationPriority;
    }

    public static a a(a aVar, int i2, int i3) {
        PreInflationPriority preInflationPriority = aVar.f32298c;
        preInflationPriority.getClass();
        return new a(i2, i3, preInflationPriority);
    }

    public final int b() {
        return this.f32297a;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f32297a == aVar.f32297a && this.b == aVar.b && this.f32298c == aVar.f32298c;
    }

    public final int hashCode() {
        return this.f32298c.hashCode() + l.b(this.b, Integer.hashCode(this.f32297a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("CachedLayoutInfo(darkThemeCount=", ", lightThemeCount=", this.f32297a, this.b, ", priority=");
        sbU.append(this.f32298c);
        sbU.append(")");
        return sbU.toString();
    }

    public /* synthetic */ a(int i2, int i3) {
        this(i2, i3, PreInflationPriority.DEFAULT);
    }
}
