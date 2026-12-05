package in.swiggy.android.widget.stacked.widget.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78433a;
    public final kotlinx.collections.immutable.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f78435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f78438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f78439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f78440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f78441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f78442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f78443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f78444m;
    public final float n;
    public final boolean o;
    public final e p;

    public d(String str, kotlinx.collections.immutable.b bVar, int i2, int i3, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, e eVar) {
        str.getClass();
        bVar.getClass();
        this.f78433a = str;
        this.b = bVar;
        this.f78434c = i2;
        this.f78435d = i3;
        this.f78436e = f2;
        this.f78437f = f3;
        this.f78438g = f4;
        this.f78439h = f5;
        this.f78440i = f6;
        this.f78441j = f7;
        this.f78442k = f8;
        this.f78443l = f9;
        this.f78444m = f10;
        this.n = f11;
        this.o = z;
        this.p = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f78433a, dVar.f78433a) && Intrinsics.e(this.b, dVar.b) && this.f78434c == dVar.f78434c && this.f78435d == dVar.f78435d && Float.compare(this.f78436e, dVar.f78436e) == 0 && Float.compare(this.f78437f, dVar.f78437f) == 0 && Float.compare(this.f78438g, dVar.f78438g) == 0 && Float.compare(this.f78439h, dVar.f78439h) == 0 && Float.compare(this.f78440i, dVar.f78440i) == 0 && Float.compare(this.f78441j, dVar.f78441j) == 0 && Float.compare(this.f78442k, dVar.f78442k) == 0 && Float.compare(this.f78443l, dVar.f78443l) == 0 && Float.compare(this.f78444m, dVar.f78444m) == 0 && Float.compare(this.n, dVar.n) == 0 && this.o == dVar.o && Intrinsics.e(this.p, dVar.p);
    }

    public final int hashCode() {
        int iC = w.c(a1.c(this.n, a1.c(this.f78444m, a1.c(this.f78443l, a1.c(this.f78442k, a1.c(this.f78441j, a1.c(this.f78440i, a1.c(this.f78439h, a1.c(this.f78438g, a1.c(this.f78437f, a1.c(this.f78436e, androidx.camera.camera2.internal.l.b(this.f78435d, androidx.camera.camera2.internal.l.b(this.f78434c, (this.b.hashCode() + (this.f78433a.hashCode() * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.o);
        e eVar = this.p;
        return iC + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackedTabContentUiModel(tabId=");
        sb.append(this.f78433a);
        sb.append(", children=");
        sb.append(this.b);
        sb.append(", rows=");
        androidx.camera.camera2.internal.l.B(this.f78434c, this.f78435d, ", columns=", ", itemSpacingDp=", sb);
        com.google.android.gms.internal.ads.a.x(sb, this.f78436e, ", lineSpacingDp=", this.f78437f, ", widgetPaddingStartDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78438g, ", widgetPaddingTopDp=", this.f78439h, ", widgetPaddingEndDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78440i, ", widgetPaddingBottomDp=", this.f78441j, ", contentPaddingStartDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78442k, ", contentPaddingTopDp=", this.f78443l, ", contentPaddingEndDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f78444m, ", contentPaddingBottomDp=", this.n, ", horizontalScrollEnabled=");
        sb.append(this.o);
        sb.append(", cta=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
