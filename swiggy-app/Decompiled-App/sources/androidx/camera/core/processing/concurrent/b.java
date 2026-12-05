package androidx.camera.core.processing.concurrent;

import androidx.camera.core.processing.m;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f1749a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1750c;

    public b(m mVar, m mVar2, ArrayList arrayList) {
        if (mVar == null) {
            com.google.gson.internal.c.s("Null primarySurfaceEdge");
            throw null;
        }
        this.f1749a = mVar;
        if (mVar2 == null) {
            com.google.gson.internal.c.s("Null secondarySurfaceEdge");
            throw null;
        }
        this.b = mVar2;
        this.f1750c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1749a.equals(bVar.f1749a) && this.b.equals(bVar.b) && this.f1750c.equals(bVar.f1750c);
    }

    public final int hashCode() {
        return this.f1750c.hashCode() ^ ((((this.f1749a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{primarySurfaceEdge=");
        sb.append(this.f1749a);
        sb.append(", secondarySurfaceEdge=");
        sb.append(this.b);
        sb.append(", outConfigs=");
        return androidx.activity.a.l("}", sb, this.f1750c);
    }
}
