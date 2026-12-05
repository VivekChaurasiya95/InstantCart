package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8424a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8427e;

    public e0(i iVar, t tVar, int i2, int i3, Object obj) {
        this.f8424a = iVar;
        this.b = tVar;
        this.f8425c = i2;
        this.f8426d = i3;
        this.f8427e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f8424a, e0Var.f8424a) && Intrinsics.e(this.b, e0Var.b) && this.f8425c == e0Var.f8425c && this.f8426d == e0Var.f8426d && Intrinsics.e(this.f8427e, e0Var.f8427e);
    }

    public final int hashCode() {
        i iVar = this.f8424a;
        int iB = androidx.camera.camera2.internal.l.b(this.f8426d, androidx.camera.camera2.internal.l.b(this.f8425c, (((iVar == null ? 0 : iVar.hashCode()) * 31) + this.b.f8460a) * 31, 31), 31);
        Object obj = this.f8427e;
        return iB + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f8424a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        String str2 = "Invalid";
        int i2 = this.f8425c;
        if (i2 == 0) {
            str = "Normal";
        } else {
            str = i2 == 1 ? "Italic" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", fontSynthesis=");
        int i3 = this.f8426d;
        if (i3 == 0) {
            str2 = "None";
        } else if (i3 == 1) {
            str2 = "Weight";
        } else if (i3 == 2) {
            str2 = "Style";
        } else if (i3 == 65535) {
            str2 = "All";
        }
        sb.append((Object) str2);
        sb.append(", resourceLoaderCacheKey=");
        return androidx.camera.camera2.internal.l.s(sb, this.f8427e, ')');
    }
}
