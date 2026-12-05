package androidx.compose.ui.res;

import androidx.compose.ui.graphics.vector.f;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f8182a;
    public final int b;

    public a(f fVar, int i2) {
        this.f8182a = fVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8182a.equals(aVar.f8182a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f8182a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f8182a);
        sb.append(", configFlags=");
        return w.o(sb, this.b, ')');
    }
}
