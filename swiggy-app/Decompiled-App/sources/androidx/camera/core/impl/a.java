package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f1409a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f1410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.w f1411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f1413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Range f1414g;

    public a(h hVar, int i2, Size size, androidx.camera.core.w wVar, List list, e0 e0Var, Range range) {
        if (hVar == null) {
            com.google.gson.internal.c.s("Null surfaceConfig");
            throw null;
        }
        this.f1409a = hVar;
        this.b = i2;
        if (size == null) {
            com.google.gson.internal.c.s("Null size");
            throw null;
        }
        this.f1410c = size;
        if (wVar == null) {
            com.google.gson.internal.c.s("Null dynamicRange");
            throw null;
        }
        this.f1411d = wVar;
        if (list == null) {
            com.google.gson.internal.c.s("Null captureTypes");
            throw null;
        }
        this.f1412e = list;
        this.f1413f = e0Var;
        this.f1414g = range;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f1409a.equals(aVar.f1409a) && this.b == aVar.b && this.f1410c.equals(aVar.f1410c) && this.f1411d.equals(aVar.f1411d) && this.f1412e.equals(aVar.f1412e)) {
                e0 e0Var = aVar.f1413f;
                e0 e0Var2 = this.f1413f;
                if (e0Var2 != null ? e0Var2.equals(e0Var) : e0Var == null) {
                    Range range = aVar.f1414g;
                    Range range2 = this.f1414g;
                    if (range2 != null ? range2.equals(range) : range == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.f1409a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f1410c.hashCode()) * 1000003) ^ this.f1411d.hashCode()) * 1000003) ^ this.f1412e.hashCode()) * 1000003;
        e0 e0Var = this.f1413f;
        int iHashCode2 = (iHashCode ^ (e0Var == null ? 0 : e0Var.hashCode())) * 1000003;
        Range range = this.f1414g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f1409a + ", imageFormat=" + this.b + ", size=" + this.f1410c + ", dynamicRange=" + this.f1411d + ", captureTypes=" + this.f1412e + ", implementationOptions=" + this.f1413f + ", targetFrameRate=" + this.f1414g + "}";
    }
}
