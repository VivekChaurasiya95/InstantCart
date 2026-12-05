package androidx.camera.core.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f1441a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.core.w f1444e;

    public e(h0 h0Var, List list, int i2, int i3, androidx.camera.core.w wVar) {
        this.f1441a = h0Var;
        this.b = list;
        this.f1442c = i2;
        this.f1443d = i3;
        this.f1444e = wVar;
    }

    public static androidx.camera.core.imagecapture.k a(h0 h0Var) {
        androidx.camera.core.imagecapture.k kVar = new androidx.camera.core.imagecapture.k(2);
        if (h0Var == null) {
            com.google.gson.internal.c.s("Null surface");
            return null;
        }
        kVar.f1365c = h0Var;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            com.google.gson.internal.c.s("Null sharedSurfaces");
            return null;
        }
        kVar.f1366d = list;
        kVar.f1367e = -1;
        kVar.b = -1;
        kVar.f1368f = androidx.camera.core.w.f1945d;
        return kVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1441a.equals(eVar.f1441a) && this.b.equals(eVar.b) && this.f1442c == eVar.f1442c && this.f1443d == eVar.f1443d && this.f1444e.equals(eVar.f1444e);
    }

    public final int hashCode() {
        return this.f1444e.hashCode() ^ ((((((((this.f1441a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * (-721379959)) ^ this.f1442c) * 1000003) ^ this.f1443d) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.f1441a + ", sharedSurfaces=" + this.b + ", physicalCameraId=null, mirrorMode=" + this.f1442c + ", surfaceGroupId=" + this.f1443d + ", dynamicRange=" + this.f1444e + "}";
    }
}
