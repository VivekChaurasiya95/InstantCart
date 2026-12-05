package androidx.compose.ui.graphics.drawscope;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7089a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f7092e;

    public h(float f2, float f3, int i2, int i3, m mVar, int i4) {
        f3 = (i4 & 2) != 0 ? 4.0f : f3;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? 0 : i3;
        mVar = (i4 & 16) != 0 ? null : mVar;
        this.f7089a = f2;
        this.b = f3;
        this.f7090c = i2;
        this.f7091d = i3;
        this.f7092e = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f7089a == hVar.f7089a && this.b == hVar.b && this.f7090c == hVar.f7090c && this.f7091d == hVar.f7091d && Intrinsics.e(this.f7092e, hVar.f7092e);
    }

    public final int hashCode() {
        int iB = l.b(this.f7091d, l.b(this.f7090c, a1.c(this.b, Float.hashCode(this.f7089a) * 31, 31), 31), 31);
        m mVar = this.f7092e;
        return iB + (mVar != null ? mVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f7089a);
        sb.append(", miter=");
        sb.append(this.b);
        sb.append(", cap=");
        String str2 = "Unknown";
        int i2 = this.f7090c;
        if (i2 == 0) {
            str = "Butt";
        } else if (i2 == 1) {
            str = "Round";
        } else {
            str = i2 == 2 ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i3 = this.f7091d;
        if (i3 == 0) {
            str2 = "Miter";
        } else if (i3 == 1) {
            str2 = "Round";
        } else if (i3 == 2) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=");
        sb.append(this.f7092e);
        sb.append(')');
        return sb.toString();
    }
}
