package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35801a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35805f;

    public vb(String str, String str2, int i2, int i3, float f2, boolean z, int i4) {
        f2 = (i4 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        z = (i4 & 32) != 0 ? false : z;
        str2.getClass();
        this.f35801a = str;
        this.b = str2;
        this.f35802c = i2;
        this.f35803d = i3;
        this.f35804e = f2;
        this.f35805f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb)) {
            return false;
        }
        vb vbVar = (vb) obj;
        return this.f35801a.equals(vbVar.f35801a) && Intrinsics.e(this.b, vbVar.b) && this.f35802c == vbVar.f35802c && this.f35803d == vbVar.f35803d && Float.compare(this.f35804e, vbVar.f35804e) == 0 && this.f35805f == vbVar.f35805f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35805f) + androidx.appcompat.widget.a1.c(this.f35804e, androidx.camera.camera2.internal.l.b(this.f35803d, androidx.camera.camera2.internal.l.b(this.f35802c, defpackage.w.b(this.f35801a.hashCode() * 31, 31, this.b), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuFabItem(id=", this.f35801a, ", title=", this.b, ", itemCount=");
        androidx.camera.camera2.internal.l.B(this.f35802c, this.f35803d, ", slotIndex=", ", stickyTopOffsetDp=", sbW);
        sbW.append(this.f35804e);
        sbW.append(", isNewCategory=");
        sbW.append(this.f35805f);
        sbW.append(")");
        return sbW.toString();
    }
}
