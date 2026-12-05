package in.swiggy.dls.im.componentkit.stackedWidget;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f84285a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f84286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f84290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f84291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f84292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f84293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f84294k;

    public c(boolean z, TextColor textColor, TextColor textColor2, String str, String str2, String str3, in.swiggy.android.dls.imageloading.e eVar, b bVar, boolean z2, boolean z3, int i2) {
        textColor.getClass();
        textColor2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f84285a = z;
        this.b = textColor;
        this.f84286c = textColor2;
        this.f84287d = str;
        this.f84288e = str2;
        this.f84289f = str3;
        this.f84290g = eVar;
        this.f84291h = bVar;
        this.f84292i = z2;
        this.f84293j = z3;
        this.f84294k = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f84285a == cVar.f84285a && this.b == cVar.b && this.f84286c == cVar.f84286c && Intrinsics.e(this.f84287d, cVar.f84287d) && Intrinsics.e(this.f84288e, cVar.f84288e) && Intrinsics.e(this.f84289f, cVar.f84289f) && this.f84290g.equals(cVar.f84290g) && this.f84291h.equals(cVar.f84291h) && this.f84292i == cVar.f84292i && this.f84293j == cVar.f84293j && this.f84294k == cVar.f84294k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84294k) + w.c(w.c((this.f84291h.hashCode() + o6.a(w.b(w.b(w.b(x0.c(this.f84286c, x0.c(this.b, Boolean.hashCode(this.f84285a) * 31, 31), 31), 31, this.f84287d), 31, this.f84288e), 31, this.f84289f), 31, this.f84290g)) * 31, 31, this.f84292i), 31, this.f84293j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackedWidgetImageTabDataModel(isSelected=");
        sb.append(this.f84285a);
        sb.append(", selectedTitleColor=");
        sb.append(this.b);
        sb.append(", unSelectedTitleColor=");
        sb.append(this.f84286c);
        sb.append(", selectedBackgroundColor=");
        sb.append(this.f84287d);
        sb.append(", unSelectedBackgroundColor=");
        androidx.compose.ui.unit.a.z(sb, this.f84288e, ", selectedBorderColor=", this.f84289f, ", imageData=");
        sb.append(this.f84290g);
        sb.append(", selectionLister=");
        sb.append(this.f84291h);
        sb.append(", useCircularImageView=");
        com.airbnb.lottie.compose.a.A(sb, this.f84292i, ", isCentered=", this.f84293j, ", circularImageSizePx=");
        return androidx.camera.camera2.internal.l.r(sb, this.f84294k, ")");
    }
}
