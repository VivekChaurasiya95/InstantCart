package androidx.compose.ui.text.style;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f8646a;
    public final float b;

    public b(x0 x0Var, float f2) {
        this.f8646a = x0Var;
        this.b = f2;
    }

    @Override // androidx.compose.ui.text.style.n
    public final float a() {
        return this.b;
    }

    @Override // androidx.compose.ui.text.style.n
    public final long b() {
        int i2 = a0.f7016l;
        return a0.f7015k;
    }

    @Override // androidx.compose.ui.text.style.n
    public final w c() {
        return this.f8646a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f8646a, bVar.f8646a) && Float.compare(this.b, bVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f8646a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f8646a);
        sb.append(", alpha=");
        return a1.k(sb, this.b, ')');
    }
}
