package androidx.compose.foundation.contextmenu;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.a0;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2981a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2984e;

    public d(long j2, long j3, long j4, long j5, long j6) {
        this.f2981a = j2;
        this.b = j3;
        this.f2982c = j4;
        this.f2983d = j5;
        this.f2984e = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a0.d(this.f2981a, dVar.f2981a) && a0.d(this.b, dVar.b) && a0.d(this.f2982c, dVar.f2982c) && a0.d(this.f2983d, dVar.f2983d) && a0.d(this.f2984e, dVar.f2984e);
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f2984e) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(Long.hashCode(this.f2981a) * 31, 31, this.b), 31, this.f2982c), 31, this.f2983d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        a1.u(this.f2981a, ", textColor=", sb);
        a1.u(this.b, ", iconColor=", sb);
        a1.u(this.f2982c, ", disabledTextColor=", sb);
        a1.u(this.f2983d, ", disabledIconColor=", sb);
        sb.append((Object) a0.j(this.f2984e));
        sb.append(')');
        return sb.toString();
    }
}
