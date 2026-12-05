package androidx.camera.core.impl;

import android.util.Size;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f1473a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f1474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f1476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1478g;

    public i(Size size, HashMap map, Size size2, HashMap map2, Size size3, HashMap map3, HashMap map4) {
        if (size == null) {
            com.google.gson.internal.c.s("Null analysisSize");
            throw null;
        }
        this.f1473a = size;
        this.b = map;
        if (size2 == null) {
            com.google.gson.internal.c.s("Null previewSize");
            throw null;
        }
        this.f1474c = size2;
        this.f1475d = map2;
        if (size3 == null) {
            com.google.gson.internal.c.s("Null recordSize");
            throw null;
        }
        this.f1476e = size3;
        this.f1477f = map3;
        this.f1478g = map4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f1473a.equals(iVar.f1473a) && this.b.equals(iVar.b) && this.f1474c.equals(iVar.f1474c) && this.f1475d.equals(iVar.f1475d) && this.f1476e.equals(iVar.f1476e) && this.f1477f.equals(iVar.f1477f) && this.f1478g.equals(iVar.f1478g);
    }

    public final int hashCode() {
        return this.f1478g.hashCode() ^ ((((((((((((this.f1473a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f1474c.hashCode()) * 1000003) ^ this.f1475d.hashCode()) * 1000003) ^ this.f1476e.hashCode()) * 1000003) ^ this.f1477f.hashCode()) * 1000003);
    }

    public final String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f1473a + ", s720pSizeMap=" + this.b + ", previewSize=" + this.f1474c + ", s1440pSizeMap=" + this.f1475d + ", recordSize=" + this.f1476e + ", maximumSizeMap=" + this.f1477f + ", ultraMaximumSizeMap=" + this.f1478g + "}";
    }
}
