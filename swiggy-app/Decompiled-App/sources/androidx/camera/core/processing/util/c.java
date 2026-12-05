package androidx.camera.core.processing.util;

import android.opengl.EGLSurface;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EGLSurface f1833a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1834c;

    public c(EGLSurface eGLSurface, int i2, int i3) {
        if (eGLSurface == null) {
            com.google.gson.internal.c.s("Null eglSurface");
            throw null;
        }
        this.f1833a = eGLSurface;
        this.b = i2;
        this.f1834c = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f1833a.equals(cVar.f1833a) && this.b == cVar.b && this.f1834c == cVar.f1834c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1834c ^ ((((this.f1833a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.f1833a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return l.r(sb, this.f1834c, "}");
    }
}
