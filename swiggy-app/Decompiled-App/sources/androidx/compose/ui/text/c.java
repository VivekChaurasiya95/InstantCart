package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8381a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8383d;

    public /* synthetic */ c(String str, int i2, int i3, int i4, Object obj) {
        this((i4 & 8) != 0 ? "" : str, i2, (i4 & 4) != 0 ? Integer.MIN_VALUE : i3, obj);
    }

    public final f a(int i2) {
        int i3 = this.f8382c;
        if (i3 != Integer.MIN_VALUE) {
            i2 = i3;
        }
        if (!(i2 != Integer.MIN_VALUE)) {
            androidx.compose.ui.text.internal.a.c("Item.end should be set first");
        }
        return new f(this.f8383d, this.b, i2, this.f8381a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f8381a, cVar.f8381a) && this.b == cVar.b && this.f8382c == cVar.f8382c && Intrinsics.e(this.f8383d, cVar.f8383d);
    }

    public final int hashCode() {
        Object obj = this.f8381a;
        return this.f8383d.hashCode() + androidx.camera.camera2.internal.l.b(this.f8382c, androidx.camera.camera2.internal.l.b(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.f8381a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.f8382c);
        sb.append(", tag=");
        return androidx.camera.camera2.internal.l.t(sb, this.f8383d, ')');
    }

    public c(String str, int i2, int i3, Object obj) {
        this.f8381a = obj;
        this.b = i2;
        this.f8382c = i3;
        this.f8383d = str;
    }
}
