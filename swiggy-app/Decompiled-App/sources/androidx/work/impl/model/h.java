package androidx.work.impl.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12626a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12627c;

    public h(String str, int i2, int i3) {
        str.getClass();
        this.f12626a = str;
        this.b = i2;
        this.f12627c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f12626a, hVar.f12626a) && this.b == hVar.b && this.f12627c == hVar.f12627c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12627c) + androidx.camera.camera2.internal.l.b(this.b, this.f12626a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.f12626a);
        sb.append(", generation=");
        sb.append(this.b);
        sb.append(", systemId=");
        return defpackage.w.o(sb, this.f12627c, ')');
    }
}
