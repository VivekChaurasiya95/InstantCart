package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardType f56094a;
    public final BannerType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PopUpWidgetCrossButtonPosition f56096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f56097e;

    public s0(CardType cardType, BannerType bannerType, String str, PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition, float f2) {
        this.f56094a = cardType;
        this.b = bannerType;
        this.f56095c = str;
        this.f56096d = popUpWidgetCrossButtonPosition;
        this.f56097e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f56094a == s0Var.f56094a && this.b == s0Var.b && this.f56095c.equals(s0Var.f56095c) && this.f56096d == s0Var.f56096d && Float.compare(0.9f, 0.9f) == 0 && Float.compare(this.f56097e, s0Var.f56097e) == 0;
    }

    public final int hashCode() {
        return ((Boolean.hashCode(false) + defpackage.w.c(androidx.appcompat.widget.a1.c(this.f56097e, androidx.appcompat.widget.a1.c(0.9f, (this.f56096d.hashCode() + defpackage.w.c(defpackage.w.b((this.b.hashCode() + (this.f56094a.hashCode() * 31)) * 31, 31, this.f56095c), 31, true)) * 31, 31), 923521), 31, false)) * 31) + 3347807;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowDynamicWidget(cardType=");
        sb.append(this.f56094a);
        sb.append(", bannerType=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.f56095c);
        sb.append(", isDismissible=true, position=");
        sb.append(this.f56096d);
        sb.append(", ratio=0.9, horizontalMargin=");
        return androidx.activity.a.h(this.f56097e, ", cta=null, nextStepData=, autoCloseTime=null, autoDismiss=false, backgroundTransparency=false, pageName=menu)", sb);
    }
}
