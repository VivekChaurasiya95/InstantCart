package androidx.camera.core.imagecapture;

import androidx.camera.core.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f1350a;
    public final x0 b;

    public d(o oVar, x0 x0Var) {
        if (oVar == null) {
            com.google.gson.internal.c.s("Null processingRequest");
            throw null;
        }
        this.f1350a = oVar;
        this.b = x0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f1350a.equals(dVar.f1350a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1350a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.f1350a + ", imageProxy=" + this.b + "}";
    }
}
