package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import android.graphics.drawable.GradientDrawable;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81301a;
    public final GradientDrawable.Orientation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f81302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f81307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f81308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.lottie.a f81309j;

    public c(List list, GradientDrawable.Orientation orientation, List list2, String str, in.swiggy.android.dls.imageloading.e eVar, String str2, String str3, TextColor textColor, boolean z, in.swiggy.dls.componentkit.lottie.a aVar) {
        list.getClass();
        orientation.getClass();
        list2.getClass();
        textColor.getClass();
        this.f81301a = list;
        this.b = orientation;
        this.f81302c = list2;
        this.f81303d = str;
        this.f81304e = eVar;
        this.f81305f = str2;
        this.f81306g = str3;
        this.f81307h = textColor;
        this.f81308i = z;
        this.f81309j = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f81301a, cVar.f81301a) && this.b == cVar.b && Intrinsics.e(this.f81302c, cVar.f81302c) && Intrinsics.e(this.f81303d, cVar.f81303d) && Intrinsics.e(this.f81304e, cVar.f81304e) && this.f81305f.equals(cVar.f81305f) && this.f81306g.equals(cVar.f81306g) && this.f81307h == cVar.f81307h && this.f81308i == cVar.f81308i && Intrinsics.e(this.f81309j, cVar.f81309j);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d((this.b.hashCode() + (this.f81301a.hashCode() * 31)) * 31, 31, this.f81302c);
        String str = this.f81303d;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f81304e;
        int iC = w.c(x0.c(this.f81307h, w.b(w.b((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f81305f), 31, this.f81306g), 31), 31, this.f81308i);
        in.swiggy.dls.componentkit.lottie.a aVar = this.f81309j;
        return iC + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollapsedStateSectionConfig(gradientColors=");
        sb.append(this.f81301a);
        sb.append(", gradientDirection=");
        sb.append(this.b);
        sb.append(", gradientOpacities=");
        androidx.activity.a.B(sb, this.f81302c, ", leadingIconId=", this.f81303d, ", leadingIconImageData=");
        sb.append(this.f81304e);
        sb.append(", leadingText=");
        sb.append(this.f81305f);
        sb.append(", trailingText=");
        o6.y(sb, this.f81306g, ", headerTextColor=", this.f81307h, ", isMinimized=");
        sb.append(this.f81308i);
        sb.append(", collapsedStateLottie=");
        sb.append(this.f81309j);
        sb.append(")");
        return sb.toString();
    }
}
