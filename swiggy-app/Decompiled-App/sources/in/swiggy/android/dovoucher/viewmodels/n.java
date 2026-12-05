package in.swiggy.android.dovoucher.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Badge;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CategoryType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Status;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VegClassifier;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.EventTriggerCtaConfigModel$EventTriggerCtaType;
import in.swiggy.dls.common_component_kit.model.DealNoteType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f47546a;
    public final /* synthetic */ in.swiggy.android.tejas.f b;

    public n(p pVar, in.swiggy.android.tejas.f fVar) {
        this.f47546a = pVar;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [in.swiggy.android.dls.textview.TextStyleV2] */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [in.swiggy.android.tejas.commons.feature.dineout.widgets.model.ButtonTypeData] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3, types: [androidx.databinding.ObservableField] */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r49v0 */
    /* JADX WARN: Type inference failed for: r49v1, types: [in.swiggy.android.commonsui.swipeslider.c] */
    /* JADX WARN: Type inference failed for: r49v2 */
    /* JADX WARN: Type inference failed for: r50v0 */
    /* JADX WARN: Type inference failed for: r50v1, types: [in.swiggy.android.commonsui.swipeslider.b] */
    /* JADX WARN: Type inference failed for: r50v2 */
    /* JADX WARN: Type inference failed for: r53v0 */
    /* JADX WARN: Type inference failed for: r53v1, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r53v2 */
    /* JADX WARN: Type inference failed for: r54v0 */
    /* JADX WARN: Type inference failed for: r54v1, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r54v2 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r7v10, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r7v98 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ?? cVar;
        ?? mVar;
        CTA buttonCTA;
        CTA buttonCTA2;
        CTA buttonCTA3;
        CTA cta;
        CTA cta2;
        Badge badge;
        Badge badge2;
        Badge badge3;
        Media media;
        Rating rating;
        Integer offerPrice;
        Integer mrp;
        in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar;
        LabelFont font;
        Badge badge4;
        SkuData data;
        boolean z;
        String screenName;
        String impressionObjectName;
        String value;
        Integer position;
        SkuInfoData info;
        DealInformation deal;
        DealInformation deal2;
        in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) this.b;
        final p pVar = this.f47546a;
        ObservableInt observableInt = pVar.M;
        ObservableBoolean observableBoolean = pVar.o;
        hVar.getClass();
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        pVar.p.clear();
        ArrayList<DealNoteEntity> arrayList = pVar.C;
        arrayList.clear();
        String icon = null;
        pVar.A = null;
        ObservableBoolean observableBoolean2 = pVar.q;
        observableBoolean2.f(true);
        observableBoolean2.b();
        int i2 = 0;
        for (Object obj : lVar.i()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            if ((listingCardEntity instanceof SkuEntity) && (data = ((SkuEntity) listingCardEntity).getData()) != null) {
                pVar.n = data;
                SkuInfoData info2 = data.getInfo();
                if (((info2 == null || (deal2 = info2.getDeal()) == null) ? null : deal2.getStatus()) == null) {
                    z = false;
                } else {
                    SkuData skuData = pVar.n;
                    if (((skuData == null || (info = skuData.getInfo()) == null || (deal = info.getDeal()) == null) ? null : deal.getStatus()) == Status.STATUS_IN_STOCK) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                observableBoolean.f(z);
                pVar.c4().g(observableInt, data);
                AnalyticsData analyticsData = data.getAnalyticsData();
                in.swiggy.android.analytics.interfaces.a aVarA4 = pVar.a4();
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "voucher_half_card";
                }
                String str = screenName;
                if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                    impressionObjectName = "voucher_half_card_object";
                }
                String str2 = impressionObjectName;
                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                    value = "voucher_half_card_value";
                }
                pVar.a4().a(aVarA4.s(str, str2, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null));
            }
            if (listingCardEntity instanceof CtaListEntity) {
                for (CTA cta3 : ((CtaListEntity) listingCardEntity).getData().getCta()) {
                    if (Intrinsics.e(cta3 != null ? cta3.getType() : null, "primary")) {
                        pVar.y = new CTA(cta3.getLink(), cta3.getText(), cta3.getType(), null, null, null, null, null, null, cta3.getAnalytics(), null, null, 3576, null);
                        pVar.S3(cta3.getAnalytics());
                    } else if (Intrinsics.e(cta3 != null ? cta3.getType() : null, "secondary")) {
                        pVar.z = new CTA(cta3.getLink(), cta3.getText(), cta3.getType(), null, null, null, null, null, null, cta3.getAnalytics(), null, null, 3576, null);
                        pVar.S3(cta3.getAnalytics());
                    }
                }
            }
            if (listingCardEntity instanceof DealNoteEntity) {
                arrayList.add(listingCardEntity);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.a) {
                pVar.A = ((in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.a) listingCardEntity).a();
            }
            i2 = i3;
        }
        SkuData skuData2 = pVar.n;
        if (skuData2 != null) {
            SkuInfoData info3 = skuData2.getInfo();
            final DealInformation deal3 = info3 != null ? info3.getDeal() : null;
            VendorInfo vendorInfo = info3 != null ? info3.getVendorInfo() : null;
            Category category = info3 != null ? info3.getCategory() : null;
            Timer expiryTimer = (deal3 == null || (badge4 = deal3.getBadge()) == null) ? null : badge4.getExpiryTimer();
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(expiryTimer != null ? expiryTimer.getColor() : null, "text_color_high_emphasis");
            DlsFontV2 dlsFontV2B0 = (expiryTimer == null || (font = expiryTimer.getFont()) == null) ? null : in.swiggy.android.instamart_widgets.di.b.b0(font, null);
            long expiresInSeconds = ((expiryTimer != null ? expiryTimer.getExpiresInSeconds() : 0L) * 1000) + System.currentTimeMillis();
            if (expiryTimer != null) {
                icon = expiryTimer.getIcon();
            }
            ExpiryTimerDataModel expiryTimerDataModel = new ExpiryTimerDataModel(pVar.W3(in.swiggy.android.commonsui.ui.h.red_placeholder, icon), expiryTimer != null ? expiryTimer.getPrefixText() : icon, Long.valueOf(expiresInSeconds), textColorC, dlsFontV2B0 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0) : icon, expiryTimer != null ? expiryTimer.getIsTimerEnabled() : icon);
            expiryTimerDataModel.f79609g = new k(pVar, 0);
            boolean z2 = (category != null ? category.getCategoryType() : icon) == CategoryType.CATEGORY_TYPE_DINECASH_OFFER;
            if (!z2 || (bVar = pVar.A) == null) {
                cVar = icon;
            } else {
                String strF = bVar.f();
                String strM = bVar.m();
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(bVar.g(), "text_color_high_emphasis");
                TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(bVar.n(), "text_color_high_emphasis");
                String strJ = bVar.j();
                in.swiggy.android.tejas.commons.gradient.b bVarE = bVar.e();
                cVar = new in.swiggy.android.commonsui.swipeslider.c(strF, strM, textColorC2, textColorC3, strJ, bVarE != null ? bVarE.a() : null, null, bVar.h() == EventTriggerCtaConfigModel$EventTriggerCtaType.STATIC, bVar.c(), bVar.b(), bVar.l(), true, bVar.p());
            }
            boolean z3 = cVar != 0;
            boolean z4 = deal3 == null || deal3.getStatus() == Status.STATUS_OOS;
            double dIntValue = (deal3 == null || (mrp = deal3.getMrp()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : mrp.intValue();
            double dDoubleValue = (deal3 == null || (offerPrice = deal3.getOfferPrice()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : Double.valueOf(offerPrice.intValue()).doubleValue();
            DoTextInfoV2 doTextInfoV2C = g0.c(vendorInfo != null ? vendorInfo.getVendorName() : icon);
            in.swiggy.android.dls.imageloading.e eVarW3 = pVar.W3(in.swiggy.android.commonsui.ui.h.red_placeholder, vendorInfo != null ? vendorInfo.getVendorLogo() : icon);
            DoTextInfoV2 doTextInfoV2C2 = g0.c(info3 != null ? info3.getDishName() : icon);
            DoTextInfoV2 doTextInfoV2C3 = g0.c(info3 != null ? info3.getDescription() : icon);
            String value2 = (vendorInfo == null || (rating = vendorInfo.getRating()) == null) ? icon : rating.getValue();
            DoTextInfoV2 doTextInfoV2C4 = g0.c(vendorInfo != null ? vendorInfo.getDisplayAddress() : icon);
            in.swiggy.android.dls.imageloading.e eVarW4 = pVar.W3(pVar.B ? in.swiggy.dls.do_component_kit.e.dls_ck_dinecash_detail_placeholder_dark : in.swiggy.android.commonsui.ui.h.red_placeholder, (info3 == null || (media = info3.getMedia()) == null) ? icon : media.getUrl());
            boolean z5 = (category != null ? category.getVegClassifier() : icon) == VegClassifier.VEG_CLASSIFIER_PURE_VEG;
            boolean z6 = (category != null ? category.getVegClassifier() : icon) == VegClassifier.VEG_CLASSIFIER_PURE_NONVEG;
            DoTextInfoV2 doTextInfoV2C5 = g0.c((deal3 == null || (badge3 = deal3.getBadge()) == null) ? icon : badge3.getBadgeText());
            String backgroundColor = (deal3 == null || (badge2 = deal3.getBadge()) == null) ? icon : badge2.getBackgroundColor();
            in.swiggy.android.dls.imageloading.e eVarW5 = pVar.W3(in.swiggy.android.commonsui.ui.h.red_placeholder, (deal3 == null || (badge = deal3.getBadge()) == null) ? icon : badge.getIcon());
            ?? ValueOf = info3 != null ? Boolean.valueOf(info3.getShowSeparator()) : icon;
            final int i4 = 1;
            CTA cta4 = pVar.y;
            String text = cta4 != null ? cta4.getText() : icon;
            CTA cta5 = pVar.z;
            String text2 = cta5 != null ? cta5.getText() : icon;
            ArrayList arrayList2 = new ArrayList();
            DoTextInfoV2 doTextInfoV2C6 = g0.c(deal3 != null ? deal3.getTncTitle() : icon);
            DoTextInfoV2 doTextInfoV2C7 = g0.c(deal3 != null ? deal3.getTncSubTitle() : icon);
            String str3 = doTextInfoV2C6.f79601a;
            if (str3 != null && str3.length() != 0) {
                arrayList2.add(new in.swiggy.dls.common_component_kit.model.f(doTextInfoV2C6.f79601a, doTextInfoV2C7.f79601a, DealNoteType.TNC, false, null, null, true, false, doTextInfoV2C6.f79602c, doTextInfoV2C6.b, doTextInfoV2C7.f79602c, doTextInfoV2C7.b, Boolean.TRUE, 176));
            }
            for (DealNoteEntity dealNoteEntity : arrayList) {
                TextInfo tnc = dealNoteEntity.getData().getTnc();
                String title = tnc != null ? tnc.getTitle() : icon;
                if (title != null && title.length() != 0) {
                    TextInfo tnc2 = dealNoteEntity.getData().getTnc();
                    arrayList2.add(new in.swiggy.dls.common_component_kit.model.f(title, tnc2 != null ? tnc2.getSubtitle() : icon, DealNoteType.TNC, dealNoteEntity.getData().getDefaultCollapsed(), new a(pVar, dealNoteEntity, 2), null, false, false, null, null, null, null, Boolean.FALSE, 4000));
                }
            }
            String link = (vendorInfo == null || (cta2 = vendorInfo.getCta()) == null) ? icon : cta2.getLink();
            final int i5 = 0;
            String type = (vendorInfo == null || (cta = vendorInfo.getCta()) == null) ? icon : cta.getType();
            String statusCommText = deal3 != null ? deal3.getStatusCommText() : icon;
            if (pVar.f47552g == null) {
                Intrinsics.l("voucherUseCase");
                throw icon;
            }
            w wVarR3 = in.swiggy.android.dovoucher.usecase.f.R3(deal3 != null ? deal3.getButtonType() : icon);
            in.swiggy.dls.common_component_kit.model.c cVar2 = new in.swiggy.dls.common_component_kit.model.c((deal3 == null || (buttonCTA3 = deal3.getButtonCTA()) == null) ? icon : buttonCTA3.getText(), (deal3 == null || (buttonCTA2 = deal3.getButtonCTA()) == null) ? icon : buttonCTA2.getLink(), (deal3 == null || (buttonCTA = deal3.getButtonCTA()) == null) ? icon : buttonCTA.getType(), null, null, null);
            VoucherDetailCardViewModel$getDataModel$1 voucherDetailCardViewModel$getDataModel$1 = new VoucherDetailCardViewModel$getDataModel$1(1, pVar, p.class, "onAddButtonClick", "onAddButtonClick(Ljava/lang/String;)V", 0);
            double d2 = dIntValue;
            int i6 = observableInt.b;
            ObservableField observableField = pVar.N;
            ObservableField observableField2 = pVar.O;
            ObservableField observableField3 = pVar.P;
            ?? r41 = z2 ? pVar.S : icon;
            boolean z7 = observableBoolean.b;
            boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) pVar.b4()).T();
            k kVar = new k(pVar, 3);
            k kVar2 = new k(pVar, 2);
            SkuInfoData info4 = skuData2.getInfo();
            in.swiggy.android.dls.imageloading.e eVarW6 = pVar.W3(in.swiggy.android.commonsui.ui.h.red_placeholder, info4 != null ? info4.getIcon() : icon);
            if (!z2 || cVar == 0) {
                mVar = icon;
            } else {
                in.swiggy.android.analytics.interfaces.a aVarA5 = pVar.a4();
                in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar2 = pVar.A;
                mVar = new m(aVarA5, bVar2 != null ? bVar2.d() : icon);
            }
            pVar.f47558m.setValue(new Pair(new in.swiggy.dls.do_component_kit.vouchercard.datamodel.e(Boolean.valueOf(z4), d2, dDoubleValue, doTextInfoV2C, doTextInfoV2C2, value2, eVarW4, i6, new Function0() { // from class: in.swiggy.android.dovoucher.viewmodels.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i4;
                    DealInformation dealInformation = deal3;
                    p pVar2 = pVar;
                    switch (i7) {
                        case 0:
                            SkuData skuData3 = pVar2.n;
                            if (skuData3 != null) {
                                kotlinx.coroutines.n.w(pVar2.v, null, null, new VoucherDetailCardViewModel$handleDecrementClick$1(pVar2, skuData3, dealInformation, null), 3);
                            }
                            break;
                        default:
                            pVar2.e4(dealInformation, true);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0() { // from class: in.swiggy.android.dovoucher.viewmodels.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i5;
                    DealInformation dealInformation = deal3;
                    p pVar2 = pVar;
                    switch (i7) {
                        case 0:
                            SkuData skuData3 = pVar2.n;
                            if (skuData3 != null) {
                                kotlinx.coroutines.n.w(pVar2.v, null, null, new VoucherDetailCardViewModel$handleDecrementClick$1(pVar2, skuData3, dealInformation, null), 3);
                            }
                            break;
                        default:
                            pVar2.e4(dealInformation, true);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, wVarR3, expiryTimerDataModel, Boolean.valueOf(z5), Boolean.valueOf(z6), ValueOf, doTextInfoV2C5, backgroundColor, eVarW5, eVarW3, doTextInfoV2C3, doTextInfoV2C4, cVar2, voucherDetailCardViewModel$getDataModel$1, text, text2, arrayList2, link, type, statusCommText, observableInt, observableField, observableField2, observableField3, r41, z7, zT, kVar, kVar2, null, z2, eVarW6, cVar, mVar, null, z3, z2 ? pVar.Q : icon, z2 ? pVar.R : icon, pVar.B), skuData2));
        }
        return Unit.f87273a;
    }
}
