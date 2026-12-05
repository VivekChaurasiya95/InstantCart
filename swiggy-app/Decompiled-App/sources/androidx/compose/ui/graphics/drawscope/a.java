package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.y;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.unit.d f7080a;
    public LayoutDirection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f7081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7082d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f7080a, aVar.f7080a) && this.b == aVar.b && Intrinsics.e(this.f7081c, aVar.f7081c) && androidx.compose.ui.geometry.e.a(this.f7082d, aVar.f7082d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f7082d) + ((this.f7081c.hashCode() + ((this.b.hashCode() + (this.f7080a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f7080a + ", layoutDirection=" + this.b + ", canvas=" + this.f7081c + ", size=" + ((Object) androidx.compose.ui.geometry.e.f(this.f7082d)) + ')';
    }
}
