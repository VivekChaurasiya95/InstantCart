package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f8558a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8559c;

    public m(l lVar, int i2, int i3) {
        this.f8558a = lVar;
        this.b = i2;
        this.f8559c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f8558a, mVar.f8558a) && this.b == mVar.b && this.f8559c == mVar.f8559c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8559c) + androidx.camera.camera2.internal.l.b(this.b, this.f8558a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BulletSpanWithLevel(bullet=");
        sb.append(this.f8558a);
        sb.append(", indentationLevel=");
        sb.append(this.b);
        sb.append(", start=");
        return defpackage.w.o(sb, this.f8559c, ')');
    }
}
