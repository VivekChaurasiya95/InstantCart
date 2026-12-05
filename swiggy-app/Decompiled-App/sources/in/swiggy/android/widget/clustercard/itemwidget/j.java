package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.android.compose.screen.host.o6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69373a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f69374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f69376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f69377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f69378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f69380i;

    public j(String str, String str2, in.swiggy.android.dls.imageloading.e eVar, boolean z, s sVar, t tVar, String str3, String str4, int i2) {
        str.getClass();
        this.f69373a = str;
        this.b = str2;
        this.f69374c = eVar;
        this.f69375d = z;
        this.f69376e = sVar;
        this.f69377f = tVar;
        this.f69378g = str3;
        this.f69379h = str4;
        this.f69380i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (Intrinsics.e(this.f69373a, jVar.f69373a) && Intrinsics.e(this.b, jVar.b) && this.f69374c.equals(jVar.f69374c) && this.f69375d == jVar.f69375d && this.f69376e == jVar.f69376e && this.f69377f == jVar.f69377f && this.f69378g.equals(jVar.f69378g) && this.f69379h.equals(jVar.f69379h) && this.f69380i == jVar.f69380i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f69373a.hashCode() * 31;
        String str = this.b;
        return Integer.hashCode(this.f69380i) + defpackage.w.b(defpackage.w.b((this.f69377f.hashCode() + ((this.f69376e.hashCode() + defpackage.w.c(o6.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f69374c), 31, this.f69375d)) * 31)) * 31, 31, this.f69378g), 31, this.f69379h);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ItemWidgetListItemDataModel(title=", this.f69373a, ", quantityDescription=", this.b, ", imageData=");
        sbW.append(this.f69374c);
        sbW.append(", inStock=");
        sbW.append(this.f69375d);
        sbW.append(", onItemClick=");
        sbW.append(this.f69376e);
        sbW.append(", onItemClickWithView=");
        sbW.append(this.f69377f);
        sbW.append(", actualPrice=");
        androidx.compose.ui.unit.a.z(sbW, this.f69378g, ", finalPrice=", this.f69379h, ", imageSize=");
        return androidx.camera.camera2.internal.l.r(sbW, this.f69380i, ")");
    }
}
