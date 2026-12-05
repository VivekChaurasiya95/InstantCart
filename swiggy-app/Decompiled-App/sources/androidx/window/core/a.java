package androidx.window.core;

import android.graphics.Rect;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12316a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12318d;

    static {
        new a(0, 0, 0, 0);
    }

    public a(int i2, int i3, int i4, int i5) {
        this.f12316a = i2;
        this.b = i3;
        this.f12317c = i4;
        this.f12318d = i5;
        if (i2 > i4) {
            kotlinx.io.a.q(w.g(i2, i4, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i3 <= i5) {
            return;
        }
        kotlinx.io.a.q(w.g(i3, i5, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        a aVar = (a) obj;
        return this.f12316a == aVar.f12316a && this.b == aVar.b && this.f12317c == aVar.f12317c && this.f12318d == aVar.f12318d;
    }

    public final int hashCode() {
        return (((((this.f12316a * 31) + this.b) * 31) + this.f12317c) * 31) + this.f12318d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(a.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f12316a);
        sb.append(',');
        sb.append(this.b);
        sb.append(',');
        sb.append(this.f12317c);
        sb.append(',');
        return l.r(sb, this.f12318d, "] }");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        rect.getClass();
    }
}
