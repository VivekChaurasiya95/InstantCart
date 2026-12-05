package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardType f69913a;
    public final BannerType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PopUpWidgetCrossButtonPosition f69915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f69916e;

    public k(CardType cardType, BannerType bannerType, String str, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, float f2) {
        cardType.getClass();
        bannerType.getClass();
        popUpWidgetCrossButtonPosition.getClass();
        this.f69913a = cardType;
        this.b = bannerType;
        this.f69914c = str;
        this.f69915d = popUpWidgetCrossButtonPosition;
        this.f69916e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f69913a == kVar.f69913a && this.b == kVar.b && this.f69914c.equals(kVar.f69914c) && this.f69915d == kVar.f69915d && Float.compare(0.9f, 0.9f) == 0 && Float.compare(this.f69916e, kVar.f69916e) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((((Boolean.hashCode(false) + defpackage.w.c(androidx.appcompat.widget.a1.c(this.f69916e, androidx.appcompat.widget.a1.c(0.9f, (this.f69915d.hashCode() + defpackage.w.c(defpackage.w.b((this.b.hashCode() + (this.f69913a.hashCode() * 31)) * 31, 31, this.f69914c), 31, true)) * 31, 31), 923521), 31, false)) * 31) + 3347807) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DynamicWidgetRequest(cardType=");
        sb.append(this.f69913a);
        sb.append(", bannerType=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.f69914c);
        sb.append(", isDismissible=true, position=");
        sb.append(this.f69915d);
        sb.append(", ratio=0.9, horizontalMargin=");
        return androidx.activity.a.h(this.f69916e, ", cta=null, nextStepData=, autoCloseTime=null, autoDismiss=false, backgroundTransparency=false, pageName=menu, darkStatusBarIcons=true)", sb);
    }
}
