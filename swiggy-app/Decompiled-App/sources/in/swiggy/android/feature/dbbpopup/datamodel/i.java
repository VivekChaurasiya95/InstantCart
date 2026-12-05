package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomBarPopupCardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f48332a;
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g f48333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CTAInfo f48334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f48335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BottomBarPopupCardType f48336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ActionScrollToWidgetType f48337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BannerType f48338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BottomToolTipCardType f48339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Float f48340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f48341k;

    public i(in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar2, CTAInfo cTAInfo, List list, BottomBarPopupCardType bottomBarPopupCardType, ActionScrollToWidgetType actionScrollToWidgetType, BannerType bannerType, BottomToolTipCardType bottomToolTipCardType, Float f2, List list2) {
        gVar.getClass();
        list.getClass();
        bottomBarPopupCardType.getClass();
        actionScrollToWidgetType.getClass();
        list2.getClass();
        this.f48332a = eVar;
        this.b = gVar;
        this.f48333c = gVar2;
        this.f48334d = cTAInfo;
        this.f48335e = list;
        this.f48336f = bottomBarPopupCardType;
        this.f48337g = actionScrollToWidgetType;
        this.f48338h = bannerType;
        this.f48339i = bottomToolTipCardType;
        this.f48340j = f2;
        this.f48341k = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f48332a.equals(iVar.f48332a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f48333c, iVar.f48333c) && Intrinsics.e(this.f48334d, iVar.f48334d) && Intrinsics.e(this.f48335e, iVar.f48335e) && this.f48336f == iVar.f48336f && this.f48337g == iVar.f48337g && this.f48338h == iVar.f48338h && this.f48339i == iVar.f48339i && Intrinsics.e(this.f48340j, iVar.f48340j) && Intrinsics.e(this.f48341k, iVar.f48341k);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f48332a.hashCode() * 31)) * 31;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar = this.f48333c;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        CTAInfo cTAInfo = this.f48334d;
        int iHashCode3 = (this.f48337g.hashCode() + ((this.f48336f.hashCode() + l.d((iHashCode2 + (cTAInfo == null ? 0 : cTAInfo.hashCode())) * 31, 31, this.f48335e)) * 31)) * 31;
        BannerType bannerType = this.f48338h;
        int iHashCode4 = (iHashCode3 + (bannerType == null ? 0 : bannerType.hashCode())) * 31;
        BottomToolTipCardType bottomToolTipCardType = this.f48339i;
        int iHashCode5 = (iHashCode4 + (bottomToolTipCardType == null ? 0 : bottomToolTipCardType.hashCode())) * 31;
        Float f2 = this.f48340j;
        return this.f48341k.hashCode() + ((iHashCode5 + (f2 != null ? f2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PopupItem(mainImage=");
        sb.append(this.f48332a);
        sb.append(", topText=");
        sb.append(this.b);
        sb.append(", greeting=");
        sb.append(this.f48333c);
        sb.append(", cta=");
        sb.append(this.f48334d);
        sb.append(", textLines=");
        sb.append(this.f48335e);
        sb.append(", type=");
        sb.append(this.f48336f);
        sb.append(", actionScrollToWidgetType=");
        sb.append(this.f48337g);
        sb.append(", bannerType=");
        sb.append(this.f48338h);
        sb.append(", cardSizeType=");
        sb.append(this.f48339i);
        sb.append(", aspectRatio=");
        sb.append(this.f48340j);
        sb.append(", dynamicInfoV2List=");
        return a1.m(sb, this.f48341k, ")");
    }
}
