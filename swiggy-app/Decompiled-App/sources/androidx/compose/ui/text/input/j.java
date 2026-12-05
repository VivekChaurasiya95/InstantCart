package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f8514g = new j(false, 0, true, 1, 1, androidx.compose.ui.text.intl.b.f8544c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8515a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.intl.b f8519f;

    public j(boolean z, int i2, boolean z2, int i3, int i4, androidx.compose.ui.text.intl.b bVar) {
        this.f8515a = z;
        this.b = i2;
        this.f8516c = z2;
        this.f8517d = i3;
        this.f8518e = i4;
        this.f8519f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f8515a == jVar.f8515a && this.b == jVar.b && this.f8516c == jVar.f8516c && this.f8517d == jVar.f8517d && this.f8518e == jVar.f8518e && Intrinsics.e(this.f8519f, jVar.f8519f);
    }

    public final int hashCode() {
        return this.f8519f.f8545a.hashCode() + androidx.camera.camera2.internal.l.b(this.f8518e, androidx.camera.camera2.internal.l.b(this.f8517d, defpackage.w.c(androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f8515a) * 31, 31), 31, this.f8516c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.f8515a + ", capitalization=" + ((Object) l.a(this.b)) + ", autoCorrect=" + this.f8516c + ", keyboardType=" + ((Object) m.a(this.f8517d)) + ", imeAction=" + ((Object) i.a(this.f8518e)) + ", platformImeOptions=null, hintLocales=" + this.f8519f + ')';
    }
}
