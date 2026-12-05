package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handle f5121a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SelectionHandleAnchor f5122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5123d;

    public a0(Handle handle, long j2, SelectionHandleAnchor selectionHandleAnchor, boolean z) {
        this.f5121a = handle;
        this.b = j2;
        this.f5122c = selectionHandleAnchor;
        this.f5123d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f5121a == a0Var.f5121a && androidx.compose.ui.geometry.b.b(this.b, a0Var.b) && this.f5122c == a0Var.f5122c && this.f5123d == a0Var.f5123d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5123d) + ((this.f5122c.hashCode() + androidx.camera.camera2.internal.l.c(this.f5121a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f5121a);
        sb.append(", position=");
        sb.append((Object) androidx.compose.ui.geometry.b.i(this.b));
        sb.append(", anchor=");
        sb.append(this.f5122c);
        sb.append(", visible=");
        return androidx.camera.camera2.internal.l.x(sb, this.f5123d, ')');
    }
}
