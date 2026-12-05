package androidx.camera.camera2.internal;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f931a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.o1 f932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.w1 f933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.camera.core.impl.g f935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f936g;

    public b(String str, Class cls, androidx.camera.core.impl.o1 o1Var, androidx.camera.core.impl.w1 w1Var, Size size, androidx.camera.core.impl.g gVar, ArrayList arrayList) {
        this.f931a = str;
        this.b = cls;
        if (o1Var == null) {
            com.google.gson.internal.c.s("Null sessionConfig");
            throw null;
        }
        this.f932c = o1Var;
        if (w1Var == null) {
            com.google.gson.internal.c.s("Null useCaseConfig");
            throw null;
        }
        this.f933d = w1Var;
        this.f934e = size;
        this.f935f = gVar;
        this.f936g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f931a.equals(bVar.f931a) || !this.b.equals(bVar.b) || !this.f932c.equals(bVar.f932c) || !this.f933d.equals(bVar.f933d)) {
            return false;
        }
        Size size = bVar.f934e;
        Size size2 = this.f934e;
        if (size2 == null) {
            if (size != null) {
                return false;
            }
        } else if (!size2.equals(size)) {
            return false;
        }
        androidx.camera.core.impl.g gVar = bVar.f935f;
        androidx.camera.core.impl.g gVar2 = this.f935f;
        if (gVar2 == null) {
            if (gVar != null) {
                return false;
            }
        } else if (!gVar2.equals(gVar)) {
            return false;
        }
        List list = bVar.f936g;
        List list2 = this.f936g;
        if (list2 == null) {
            return list == null;
        }
        return list2.equals(list);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f931a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f932c.hashCode()) * 1000003) ^ this.f933d.hashCode()) * 1000003;
        Size size = this.f934e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        androidx.camera.core.impl.g gVar = this.f935f;
        int iHashCode3 = (iHashCode2 ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003;
        List list = this.f936g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UseCaseInfo{useCaseId=");
        sb.append(this.f931a);
        sb.append(", useCaseType=");
        sb.append(this.b);
        sb.append(", sessionConfig=");
        sb.append(this.f932c);
        sb.append(", useCaseConfig=");
        sb.append(this.f933d);
        sb.append(", surfaceResolution=");
        sb.append(this.f934e);
        sb.append(", streamSpec=");
        sb.append(this.f935f);
        sb.append(", captureTypes=");
        return androidx.appcompat.widget.a1.m(sb, this.f936g, "}");
    }
}
