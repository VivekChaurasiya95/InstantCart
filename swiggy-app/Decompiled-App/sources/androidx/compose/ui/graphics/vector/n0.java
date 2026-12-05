package androidx.compose.ui.graphics.vector;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7371a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.graphics.w f7373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.graphics.w f7375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f7380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f7381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f7382m;
    public final float n;

    public n0(String str, List list, int i2, androidx.compose.ui.graphics.w wVar, float f2, androidx.compose.ui.graphics.w wVar2, float f3, float f4, int i3, int i4, float f5, float f6, float f7, float f8) {
        this.f7371a = str;
        this.b = list;
        this.f7372c = i2;
        this.f7373d = wVar;
        this.f7374e = f2;
        this.f7375f = wVar2;
        this.f7376g = f3;
        this.f7377h = f4;
        this.f7378i = i3;
        this.f7379j = i4;
        this.f7380k = f5;
        this.f7381l = f6;
        this.f7382m = f7;
        this.n = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f7371a.equals(n0Var.f7371a) && Intrinsics.e(this.f7373d, n0Var.f7373d) && this.f7374e == n0Var.f7374e && Intrinsics.e(this.f7375f, n0Var.f7375f) && this.f7376g == n0Var.f7376g && this.f7377h == n0Var.f7377h && this.f7378i == n0Var.f7378i && this.f7379j == n0Var.f7379j && this.f7380k == n0Var.f7380k && this.f7381l == n0Var.f7381l && this.f7382m == n0Var.f7382m && this.n == n0Var.n && this.f7372c == n0Var.f7372c && Intrinsics.e(this.b, n0Var.b);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(this.f7371a.hashCode() * 31, 31, this.b);
        androidx.compose.ui.graphics.w wVar = this.f7373d;
        int iC = androidx.appcompat.widget.a1.c(this.f7374e, (iD + (wVar != null ? wVar.hashCode() : 0)) * 31, 31);
        androidx.compose.ui.graphics.w wVar2 = this.f7375f;
        return Integer.hashCode(this.f7372c) + androidx.appcompat.widget.a1.c(this.n, androidx.appcompat.widget.a1.c(this.f7382m, androidx.appcompat.widget.a1.c(this.f7381l, androidx.appcompat.widget.a1.c(this.f7380k, androidx.camera.camera2.internal.l.b(this.f7379j, androidx.camera.camera2.internal.l.b(this.f7378i, androidx.appcompat.widget.a1.c(this.f7377h, androidx.appcompat.widget.a1.c(this.f7376g, (iC + (wVar2 != null ? wVar2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
