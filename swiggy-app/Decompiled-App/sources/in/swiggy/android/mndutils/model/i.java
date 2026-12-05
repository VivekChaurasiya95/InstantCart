package in.swiggy.android.mndutils.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57209a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f57210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f57211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeType f57214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f57215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f57216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f57217j;

    public i(String str, int i2, float f2, List list, int i3, int i4, ThemeType themeType, Function0 function0) {
        str.getClass();
        this.f57209a = str;
        this.b = i2;
        this.f57210c = f2;
        this.f57211d = list;
        this.f57212e = i3;
        this.f57213f = i4;
        this.f57214g = themeType;
        this.f57215h = function0;
    }

    public final ThemeType a() {
        return this.f57214g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f57209a, iVar.f57209a) && this.b == iVar.b && Float.compare(this.f57210c, iVar.f57210c) == 0 && Intrinsics.e(this.f57211d, iVar.f57211d) && this.f57212e == iVar.f57212e && this.f57213f == iVar.f57213f && this.f57214g == iVar.f57214g && this.f57215h.equals(iVar.f57215h);
    }

    public final int hashCode() {
        int iC = a1.c(this.f57210c, androidx.camera.camera2.internal.l.b(this.b, this.f57209a.hashCode() * 31, 31), 31);
        List list = this.f57211d;
        int iB = androidx.camera.camera2.internal.l.b(this.f57213f, androidx.camera.camera2.internal.l.b(this.f57212e, (iC + (list == null ? 0 : list.hashCode())) * 31, 31), 31);
        ThemeType themeType = this.f57214g;
        return this.f57215h.hashCode() + ((iB + (themeType != null ? themeType.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "LottieConfigData(lottieUrl=", this.f57209a, ", lottieHeight=", ", widgetBottomPaddingPx=");
        sbR.append(this.f57210c);
        sbR.append(", dynamicInfoV2=");
        sbR.append(this.f57211d);
        sbR.append(", lottieRepeatCount=");
        androidx.camera.camera2.internal.l.B(this.f57212e, this.f57213f, ", lottieRepeatMode=", ", themeType=", sbR);
        sbR.append(this.f57214g);
        sbR.append(", onClick=");
        sbR.append(this.f57215h);
        sbR.append(")");
        return sbR.toString();
    }
}
