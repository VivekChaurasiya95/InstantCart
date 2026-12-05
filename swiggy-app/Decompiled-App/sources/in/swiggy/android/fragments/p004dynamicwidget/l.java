package in.swiggy.android.fragments.p004dynamicwidget;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.utils.a;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import utils.b;

/* JADX INFO: loaded from: classes6.dex */
public final class l {
    public static i a(f fVar, b bVar) {
        fVar.getClass();
        CardType cardType = fVar.getCardType();
        BannerType bannerType = fVar.getBannerType();
        String url = fVar.getUrl();
        boolean dismissible = fVar.getDismissible();
        PopUpWidgetCrossButtonPosition position = fVar.getPosition();
        float aspectRatio = fVar.getAspectRatio();
        float horizontalMargin = fVar.getHorizontalMargin();
        String strC = a.a().c(fVar);
        strC.getClass();
        CTA cta = fVar.getCta();
        int autoCloseTime = fVar.getAutoCloseTime();
        return new i(cardType, bannerType, url, dismissible, position, aspectRatio, horizontalMargin, strC, cta, Integer.valueOf(autoCloseTime), fVar.getAutoDismiss(), fVar.getBackgroundTransparency(), fVar.getEntityId(), fVar.getEntityType(), fVar.getPage(), fVar.getFrequencyCapping(), fVar.getServerTimeStamp(), fVar.getBusinessLine(), fVar.getCardTransparency(), fVar.getLottieStyle(), fVar.getDynamicDataList(), fVar.getDynamicInfoV2(), fVar.getPopUpPeriodicFrequencyCap(), false, false, bVar, fVar.getSource(), fVar.getBackgroundImageUrl(), null, null, null, null, null, -243269632, 1);
    }
}
