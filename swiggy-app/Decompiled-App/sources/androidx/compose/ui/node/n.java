package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final long a(androidx.compose.ui.unit.d dVar) {
        int i2 = a2.b;
        return z1.c(dVar.S(10.0f), dVar.S(40.0f), dVar.S(10.0f), dVar.S(40.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && androidx.compose.ui.unit.g.c(10.0f, 10.0f) && androidx.compose.ui.unit.g.c(40.0f, 40.0f) && androidx.compose.ui.unit.g.c(10.0f, 10.0f) && androidx.compose.ui.unit.g.c(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + androidx.appcompat.widget.a1.c(40.0f, androidx.appcompat.widget.a1.c(10.0f, androidx.appcompat.widget.a1.c(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) androidx.compose.ui.unit.g.d(10.0f)) + ", top=" + ((Object) androidx.compose.ui.unit.g.d(40.0f)) + ", end=" + ((Object) androidx.compose.ui.unit.g.d(10.0f)) + ", bottom=" + ((Object) androidx.compose.ui.unit.g.d(40.0f)) + ", isLayoutDirectionAware=true)";
    }
}
