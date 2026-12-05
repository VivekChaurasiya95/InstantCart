package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73198a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f73201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f73202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f73204h;

    public l(String str, String str2, boolean z, String str3, TextStyleV2 textStyleV2, TextColor textColor, int i2, in.swiggy.android.dls.imageloading.a aVar) {
        str2.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f73198a = str;
        this.b = str2;
        this.f73199c = z;
        this.f73200d = str3;
        this.f73201e = textStyleV2;
        this.f73202f = textColor;
        this.f73203g = i2;
        this.f73204h = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f73198a.equals(lVar.f73198a) && Intrinsics.e(this.b, lVar.b) && this.f73199c == lVar.f73199c && this.f73200d.equals(lVar.f73200d) && this.f73201e == lVar.f73201e && this.f73202f == lVar.f73202f && this.f73203g == lVar.f73203g && this.f73204h.equals(lVar.f73204h);
    }

    public final int hashCode() {
        return this.f73204h.hashCode() + androidx.camera.camera2.internal.l.b(this.f73203g, x0.c(this.f73202f, com.swiggy.gandalf.widgets.v2.h.b(this.f73201e, defpackage.w.b(defpackage.w.c(defpackage.w.b(this.f73198a.hashCode() * 31, 31, this.b), 31, this.f73199c), 31, this.f73200d), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("HorizontalMenuItemPriceComparisonItemUiModel(assetId=", this.f73198a, ", assetUrl=", this.b, ", isLottie=");
        androidx.compose.ui.unit.a.B(sbW, this.f73199c, ", text=", this.f73200d, ", textStyle=");
        j4.s(this.f73202f, this.f73201e, ", textColor=", ", maxLines=", sbW);
        sbW.append(this.f73203g);
        sbW.append(", imageBuilder=");
        sbW.append(this.f73204h);
        sbW.append(")");
        return sbW.toString();
    }
}
