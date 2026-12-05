package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8400a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8402d;

    public f(String str, int i2, int i3, Object obj) {
        this.f8400a = obj;
        this.b = i2;
        this.f8401c = i3;
        this.f8402d = str;
        if (i2 <= i3) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("Reversed range is not supported");
    }

    public static f a(f fVar, b bVar, int i2, int i3) {
        Object obj = bVar;
        if ((i3 & 1) != 0) {
            obj = fVar.f8400a;
        }
        int i4 = fVar.b;
        if ((i3 & 4) != 0) {
            i2 = fVar.f8401c;
        }
        String str = fVar.f8402d;
        fVar.getClass();
        return new f(str, i4, i2, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f8400a, fVar.f8400a) && this.b == fVar.b && this.f8401c == fVar.f8401c && Intrinsics.e(this.f8402d, fVar.f8402d);
    }

    public final int hashCode() {
        Object obj = this.f8400a;
        return this.f8402d.hashCode() + androidx.camera.camera2.internal.l.b(this.f8401c, androidx.camera.camera2.internal.l.b(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.f8400a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.f8401c);
        sb.append(", tag=");
        return androidx.camera.camera2.internal.l.t(sb, this.f8402d, ')');
    }

    public f(Object obj, int i2, int i3) {
        this("", i2, i3, obj);
    }
}
