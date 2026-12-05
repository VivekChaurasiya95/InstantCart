package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends j0 implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7338a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f7345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f7346j;

    public h0(String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, List list, ArrayList arrayList) {
        this.f7338a = str;
        this.b = f2;
        this.f7339c = f3;
        this.f7340d = f4;
        this.f7341e = f5;
        this.f7342f = f6;
        this.f7343g = f7;
        this.f7344h = f8;
        this.f7345i = list;
        this.f7346j = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h0)) {
            h0 h0Var = (h0) obj;
            return Intrinsics.e(this.f7338a, h0Var.f7338a) && this.b == h0Var.b && this.f7339c == h0Var.f7339c && this.f7340d == h0Var.f7340d && this.f7341e == h0Var.f7341e && this.f7342f == h0Var.f7342f && this.f7343g == h0Var.f7343g && this.f7344h == h0Var.f7344h && Intrinsics.e(this.f7345i, h0Var.f7345i) && Intrinsics.e(this.f7346j, h0Var.f7346j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7346j.hashCode() + androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.c(this.f7344h, androidx.appcompat.widget.a1.c(this.f7343g, androidx.appcompat.widget.a1.c(this.f7342f, androidx.appcompat.widget.a1.c(this.f7341e, androidx.appcompat.widget.a1.c(this.f7340d, androidx.appcompat.widget.a1.c(this.f7339c, androidx.appcompat.widget.a1.c(this.b, this.f7338a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f7345i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g0(this);
    }
}
