package androidx.camera.core.impl;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1425a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1426c;

    public c(String str, Class cls, CaptureRequest.Key key) {
        this.f1425a = str;
        if (cls == null) {
            com.google.gson.internal.c.s("Null valueClass");
            throw null;
        }
        this.b = cls;
        this.f1426c = key;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f1425a.equals(cVar.f1425a) || !this.b.equals(cVar.b)) {
            return false;
        }
        Object obj2 = cVar.f1426c;
        Object obj3 = this.f1426c;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        int iHashCode = (((this.f1425a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        Object obj = this.f1426c;
        return (obj == null ? 0 : obj.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Option{id=");
        sb.append(this.f1425a);
        sb.append(", valueClass=");
        sb.append(this.b);
        sb.append(", token=");
        return androidx.activity.a.o(sb, this.f1426c, "}");
    }
}
