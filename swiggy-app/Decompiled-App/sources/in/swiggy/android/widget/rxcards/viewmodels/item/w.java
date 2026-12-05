package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.commonsui.view.fonts.Font;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77980a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Font f77981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f77982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f77983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f77984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f77985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f77986h;

    public w(String str, int i2, Font font, int i3, int i4, int i5, int i6, int i7, int i8) {
        i4 = (i8 & 16) != 0 ? 0 : i4;
        i5 = (i8 & 32) != 0 ? 0 : i5;
        i6 = (i8 & 64) != 0 ? in.swiggy.android.commonsui.ui.f.transparent : i6;
        i7 = (i8 & 128) != 0 ? 1 : i7;
        str.getClass();
        font.getClass();
        this.f77980a = str;
        this.b = i2;
        this.f77981c = font;
        this.f77982d = i3;
        this.f77983e = i4;
        this.f77984f = i5;
        this.f77985g = i6;
        this.f77986h = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f77980a, wVar.f77980a) && this.b == wVar.b && this.f77981c == wVar.f77981c && this.f77982d == wVar.f77982d && this.f77983e == wVar.f77983e && this.f77984f == wVar.f77984f && this.f77985g == wVar.f77985g && this.f77986h == wVar.f77986h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f77986h) + androidx.camera.camera2.internal.l.b(this.f77985g, androidx.camera.camera2.internal.l.b(this.f77984f, androidx.camera.camera2.internal.l.b(this.f77983e, androidx.camera.camera2.internal.l.b(this.f77982d, (this.f77981c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f77980a.hashCode() * 31, 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "TextProperties(text=", this.f77980a, ", textColor=", ", textFont=");
        sbR.append(this.f77981c);
        sbR.append(", textFontSize=");
        sbR.append(this.f77982d);
        sbR.append(", paddingTop=");
        androidx.camera.camera2.internal.l.B(this.f77983e, this.f77984f, ", padding=", ", background=", sbR);
        return androidx.compose.ui.unit.a.h(this.f77985g, this.f77986h, ", maxLines=", ")", sbR);
    }
}
