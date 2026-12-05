package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersList;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.OfferTimerContent;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.q;
import in.swiggy.dls.common_component_kit.model.s;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.common_component_kit.model.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantOffersInfoEntity f45467a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f45469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f45470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f45471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.gson.c f45472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f45473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f45474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f45475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f45476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f45477l;

    public h(RestaurantOffersInfoEntity restaurantOffersInfoEntity, String str, String str2) {
        str.getClass();
        this.f45467a = restaurantOffersInfoEntity;
        this.b = str;
        this.f45468c = str2;
        final int i2 = 0;
        this.f45473h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.docamerapaybill.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = hVar.f45469d;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = hVar.f45470e;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.f45474i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.docamerapaybill.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.j jVar = hVar.f45469d;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = hVar.f45470e;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        this.f45475j = new ObservableBoolean(false);
        this.f45476k = new ArrayList();
        this.f45477l = new HashMap();
    }

    public final in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b a() {
        String title;
        RestaurantOffersInfoEntity restaurantOffersInfoEntity = this.f45467a;
        List<RestaurantOffersList> offersList = restaurantOffersInfoEntity.getData().getOffersList();
        ArrayList arrayList = this.f45476k;
        arrayList.clear();
        List<RestaurantOffersList> list = offersList;
        ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
        for (RestaurantOffersList restaurantOffersList : list) {
            DoTextInfoV2 doTextInfoV2C = g0.c(restaurantOffersList.getHeader());
            List<RestaurantOffer> restaurantOfferList = restaurantOffersList.getRestaurantOfferList();
            TextInfoV2 header = restaurantOffersList.getHeader();
            String title2 = null;
            ArrayList arrayListB = b(header != null ? header.getTitle() : null, restaurantOfferList);
            AutoscrollConfig scrollConfig = restaurantOffersList.getScrollConfig();
            Boolean boolValueOf = scrollConfig != null ? Boolean.valueOf(scrollConfig.isEnabled()) : null;
            AutoscrollConfig scrollConfig2 = restaurantOffersList.getScrollConfig();
            q qVar = new q(boolValueOf, scrollConfig2 != null ? Integer.valueOf(scrollConfig2.getDurationInSec()) : null);
            List<RestaurantOffer> nextBestOffersList = restaurantOffersList.getNextBestOffersList();
            TextInfoV2 header2 = restaurantOffersList.getHeader();
            if (header2 != null) {
                title2 = header2.getTitle();
            }
            arrayList2.add(new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c(doTextInfoV2C, arrayListB, qVar, b(title2, nextBestOffersList)));
        }
        DoTextInfoV2 doTextInfoV2A = in.swiggy.android.doutils.f.a(restaurantOffersInfoEntity.getData().getAdditionalInfo());
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b bVar = new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b(arrayList2, doTextInfoV2A, restaurantOffersInfoEntity.getData().getLottieUrl());
        this.f45475j.f((offersList.isEmpty() && doTextInfoV2A.f79601a.length() == 0) ? false : true);
        TextInfoV2 additionalInfo = restaurantOffersInfoEntity.getData().getAdditionalInfo();
        if (additionalInfo == null || (title = additionalInfo.getTitle()) == null) {
            title = "";
        }
        HashMap map = this.f45477l;
        map.put("additionalOffer", title);
        map.put("offers", arrayList);
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:118:0x0219  */
    /* JADX WARN: Code duplicated, block: B:129:0x023a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0260  */
    /* JADX WARN: Code duplicated, block: B:148:0x0278  */
    /* JADX WARN: Code duplicated, block: B:150:0x0295  */
    /* JADX WARN: Code duplicated, block: B:153:0x029f  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:161:0x02be  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:169:0x02de  */
    /* JADX WARN: Code duplicated, block: B:170:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:181:0x0303  */
    /* JADX WARN: Code duplicated, block: B:184:0x030c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0313  */
    /* JADX WARN: Code duplicated, block: B:188:0x031b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0322  */
    /* JADX WARN: Code duplicated, block: B:194:0x033b  */
    /* JADX WARN: Code duplicated, block: B:201:0x0354  */
    /* JADX WARN: Code duplicated, block: B:209:0x0372  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:230:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:66:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:70:0x016d  */
    /* JADX WARN: Code duplicated, block: B:79:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ac  */
    public final ArrayList b(String str, List list) {
        in.swiggy.android.dls.imageloading.e eVar;
        String text;
        String str2;
        boolean z;
        String str3;
        t tVar;
        ToolTipInfoEntity expiredTooltip;
        String text2;
        ToolTipInfoEntity expiredTooltip2;
        String textColor;
        ToolTipInfoEntity expiredTooltip3;
        String bgColor;
        CardThemeColor cardThemeColor;
        CardThemeColor cardThemeColorA;
        ToolTipInfoEntity expiredTooltip4;
        TextStyleV2 textStyleV2L0;
        ToolTipInfoEntity expiredTooltip5;
        Integer frequency;
        ToolTipInfoEntity expiredTooltip6;
        Integer duration;
        TextInfoV2 textInfoV2;
        String title;
        TextInfoV2 textInfoV3;
        TextColor textColorP;
        TextInfoV2 textInfoV4;
        TextStyleV2 textStyleV2L1;
        TextInfoV2 expired;
        TextInfoV2 expired2;
        TextColor textColorP2;
        TextInfoV2 expired3;
        TextStyleV2 textStyleV2L2;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        String color;
        String title2;
        LabelFont font2;
        DlsFontV2 dlsFontV2B1;
        String color2;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B2;
        Timer timer;
        boolean zBooleanValue;
        Timer timer2;
        Long endTimeStamp;
        Timer timer3;
        String format;
        Timer timer4;
        String title3;
        Timer timer5;
        TextColor textColorP3;
        Timer timer6;
        TextStyleV2 textStyleV2L3;
        Timer timer7;
        String logo;
        Timer timer8;
        String title4;
        Timer timer9;
        TextColor textColorP4;
        Timer timer10;
        TextStyleV2 textStyleV2L4;
        Timer timer11;
        String logo2;
        OfferTimerContent expiredText;
        OfferTimerContent expiredText2;
        TextInfoV2 text3;
        LabelFont font3;
        DlsFontV2 dlsFontV2B3;
        OfferTimerContent expiredText3;
        TextInfoV2 text4;
        String color3;
        OfferTimerContent expiredText4;
        TextInfoV2 text5;
        OfferTimerContent defaultText;
        OfferTimerContent defaultText2;
        TextInfoV2 text6;
        LabelFont font4;
        DlsFontV2 dlsFontV2B4;
        OfferTimerContent defaultText3;
        TextInfoV2 text7;
        String color4;
        OfferTimerContent defaultText4;
        TextInfoV2 text8;
        Boolean boolIsTimerEnabled;
        String icon;
        String str4 = "https://media-assets.swiggy.com/swiggy/image/upload/";
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            RestaurantOffer restaurantOffer = (RestaurantOffer) it.next();
            Pair pair = new Pair("header", str);
            Pair pair2 = new Pair(EntityTileTextContainer.TITLE, restaurantOffer.getText().getTitle());
            TextInfoV2 subText = restaurantOffer.getSubText();
            HashMap mapE = p0.e(pair, pair2, new Pair("subtitle", subText != null ? subText.getTitle() : null));
            ToolTipInfoEntity expiredTooltip7 = restaurantOffer.getExpiredTooltip();
            String icon2 = expiredTooltip7 != null ? expiredTooltip7.getIcon() : null;
            Lazy lazy = this.f45474i;
            Lazy lazy2 = this.f45473h;
            String str5 = "";
            if (icon2 == null || icon2.length() == 0) {
                eVar = null;
            } else {
                ToolTipInfoEntity expiredTooltip8 = restaurantOffer.getExpiredTooltip();
                if (expiredTooltip8 == null || (icon = expiredTooltip8.getIcon()) == null) {
                    icon = "";
                }
                eVar = new in.swiggy.android.dls.imageloading.e(icon, (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a());
            }
            this.f45476k.add(mapE);
            LogoCtx logoCtx = restaurantOffer.getLogoCtx();
            in.swiggy.android.commonsui.utils.dls.i iVar = this.f45470e;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(logoCtx != null ? logoCtx.getTextColor() : null, "text_color_high_emphasis");
            if (logoCtx == null || (text = logoCtx.getText()) == null) {
                text = "";
            }
            in.swiggy.android.commonsui.utils.dls.j jVar = this.f45469d;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            String logo3 = logoCtx != null ? logoCtx.getLogo() : null;
            in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Dineout, null, null, false, false, 958);
            Iterator it2 = it;
            if (logo3 == null) {
                logo3 = "";
            }
            try {
                if (StringsKt.K(logo3, str4, false)) {
                    String strT = x.t(logo3, str4, "", false);
                    try {
                        str2 = str4;
                        z = false;
                        try {
                            str3 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(strT, new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                        } catch (Exception unused) {
                            str3 = logo3;
                        }
                    } catch (Exception unused2) {
                        str2 = str4;
                        z = false;
                    }
                    in.swiggy.dls.common_component_kit.model.h hVar = new in.swiggy.dls.common_component_kit.model.h(new in.swiggy.android.dls.imageloading.e(str3, aVarA, gVarC), textColorC, text);
                    DoTextInfoV2 doTextInfoV2A = in.swiggy.android.doutils.f.a(restaurantOffer.getText());
                    DoTextInfoV2 doTextInfoV2C = g0.c(restaurantOffer.getSubText());
                    if (restaurantOffer.getTimer() != null) {
                        timer = restaurantOffer.getTimer();
                        if (timer != null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) {
                            zBooleanValue = z;
                        } else {
                            zBooleanValue = boolIsTimerEnabled.booleanValue();
                        }
                        timer2 = restaurantOffer.getTimer();
                        if (timer2 != null) {
                            endTimeStamp = timer2.getEndTimeStamp();
                        } else {
                            endTimeStamp = null;
                        }
                        timer3 = restaurantOffer.getTimer();
                        if (timer3 != null) {
                            format = timer3.getFormat();
                        } else {
                            format = null;
                        }
                        timer4 = restaurantOffer.getTimer();
                        if (timer4 != null || (defaultText4 = timer4.getDefaultText()) == null || (text8 = defaultText4.getText()) == null || (title3 = text8.getTitle()) == null) {
                            title3 = "";
                        }
                        timer5 = restaurantOffer.getTimer();
                        if (timer5 != null || (defaultText3 = timer5.getDefaultText()) == null || (text7 = defaultText3.getText()) == null || (color4 = text7.getColor()) == null || (textColorP3 = in.swiggy.android.instamart_widgets.di.a.P(color4, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                            textColorP3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        }
                        timer6 = restaurantOffer.getTimer();
                        if (timer6 != null || (defaultText2 = timer6.getDefaultText()) == null || (text6 = defaultText2.getText()) == null || (font4 = text6.getFont()) == null || (dlsFontV2B4 = in.swiggy.android.instamart_widgets.di.b.b0(font4, null)) == null) {
                            textStyleV2L3 = null;
                        } else {
                            textStyleV2L3 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B4);
                        }
                        DoTextInfoV2 doTextInfoV2 = new DoTextInfoV2(8, textColorP3, textStyleV2L3, title3);
                        timer7 = restaurantOffer.getTimer();
                        if (timer7 != null || (defaultText = timer7.getDefaultText()) == null || (logo = defaultText.getLogo()) == null) {
                            logo = "";
                        }
                        s sVar = new s(doTextInfoV2, new in.swiggy.android.dls.imageloading.e(logo, (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a()));
                        timer8 = restaurantOffer.getTimer();
                        if (timer8 != null || (expiredText4 = timer8.getExpiredText()) == null || (text5 = expiredText4.getText()) == null || (title4 = text5.getTitle()) == null) {
                            title4 = "";
                        }
                        timer9 = restaurantOffer.getTimer();
                        if (timer9 != null || (expiredText3 = timer9.getExpiredText()) == null || (text4 = expiredText3.getText()) == null || (color3 = text4.getColor()) == null || (textColorP4 = in.swiggy.android.instamart_widgets.di.a.P(color3, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                            textColorP4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        }
                        timer10 = restaurantOffer.getTimer();
                        if (timer10 != null || (expiredText2 = timer10.getExpiredText()) == null || (text3 = expiredText2.getText()) == null || (font3 = text3.getFont()) == null || (dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font3, null)) == null) {
                            textStyleV2L4 = null;
                        } else {
                            textStyleV2L4 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3);
                        }
                        DoTextInfoV2 doTextInfoV3 = new DoTextInfoV2(8, textColorP4, textStyleV2L4, title4);
                        timer11 = restaurantOffer.getTimer();
                        if (timer11 != null || (expiredText = timer11.getExpiredText()) == null || (logo2 = expiredText.getLogo()) == null) {
                            logo2 = "";
                        }
                        tVar = new t(zBooleanValue, endTimeStamp, format, sVar, new s(doTextInfoV3, new in.swiggy.android.dls.imageloading.e(logo2, (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a())));
                    } else {
                        tVar = null;
                    }
                    expiredTooltip = restaurantOffer.getExpiredTooltip();
                    if (expiredTooltip != null) {
                        text2 = expiredTooltip.getText();
                    } else {
                        text2 = null;
                    }
                    expiredTooltip2 = restaurantOffer.getExpiredTooltip();
                    if (expiredTooltip2 != null) {
                        textColor = expiredTooltip2.getTextColor();
                    } else {
                        textColor = null;
                    }
                    TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                    expiredTooltip3 = restaurantOffer.getExpiredTooltip();
                    if (expiredTooltip3 != null) {
                        bgColor = expiredTooltip3.getBgColor();
                    } else {
                        bgColor = null;
                    }
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
                    cardThemeColor.getClass();
                    if (Intrinsics.e(bgColor, "button_background_secondary")) {
                        cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
                    } else if (Intrinsics.e(bgColor, "background_primary")) {
                        cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                    } else {
                        cardThemeColorA = in.swiggy.android.dlsutils.a.a(bgColor, cardThemeColor);
                    }
                    CardThemeColor cardThemeColor2 = cardThemeColorA;
                    expiredTooltip4 = restaurantOffer.getExpiredTooltip();
                    if (expiredTooltip4 != null || (textFontName = expiredTooltip4.getTextFontName()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) {
                        textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                    }
                    TextStyleV2 textStyleV2 = textStyleV2L0;
                    expiredTooltip5 = restaurantOffer.getExpiredTooltip();
                    if (expiredTooltip5 != null) {
                        frequency = expiredTooltip5.getFrequency();
                    } else {
                        frequency = null;
                    }
                    expiredTooltip6 = restaurantOffer.getExpiredTooltip();
                    if (expiredTooltip6 != null) {
                        duration = expiredTooltip6.getDuration();
                    } else {
                        duration = null;
                    }
                    u uVar = new u(text2, textColorC2, cardThemeColor2, textStyleV2, frequency, duration, eVar);
                    textInfoV2 = restaurantOffer.getHeader().getDefault();
                    if (textInfoV2 != null || (title = textInfoV2.getTitle()) == null) {
                        title = "";
                    }
                    textInfoV3 = restaurantOffer.getHeader().getDefault();
                    if (textInfoV3 != null || (color2 = textInfoV3.getColor()) == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                        textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    textInfoV4 = restaurantOffer.getHeader().getDefault();
                    if (textInfoV4 != null || (font2 = textInfoV4.getFont()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null)) == null) {
                        textStyleV2L1 = null;
                    } else {
                        textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1);
                    }
                    DoTextInfoV2 doTextInfoV4 = new DoTextInfoV2(8, textColorP, textStyleV2L1, title);
                    expired = restaurantOffer.getHeader().getExpired();
                    if (expired != null && (title2 = expired.getTitle()) != null) {
                        str5 = title2;
                    }
                    expired2 = restaurantOffer.getHeader().getExpired();
                    if (expired2 != null || (color = expired2.getColor()) == null || (textColorP2 = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                        textColorP2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    expired3 = restaurantOffer.getHeader().getExpired();
                    if (expired3 != null || (font = expired3.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null) {
                        textStyleV2L2 = null;
                    } else {
                        textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                    }
                    arrayList.add(new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d(hVar, doTextInfoV2A, doTextInfoV2C, tVar, uVar, restaurantOffer.getOfferIds(), new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.a(doTextInfoV4, new DoTextInfoV2(8, textColorP2, textStyleV2L2, str5)), new in.swiggy.android.dinersone.ui.scenes.a(this, 24)));
                    it = it2;
                    str4 = str2;
                } else {
                    str2 = str4;
                    z = false;
                }
            } catch (Exception unused3) {
            }
            str3 = logo3;
            in.swiggy.dls.common_component_kit.model.h hVar2 = new in.swiggy.dls.common_component_kit.model.h(new in.swiggy.android.dls.imageloading.e(str3, aVarA, gVarC), textColorC, text);
            DoTextInfoV2 doTextInfoV2A2 = in.swiggy.android.doutils.f.a(restaurantOffer.getText());
            DoTextInfoV2 doTextInfoV2C2 = g0.c(restaurantOffer.getSubText());
            if (restaurantOffer.getTimer() != null) {
                timer = restaurantOffer.getTimer();
                if (timer != null) {
                    zBooleanValue = z;
                } else {
                    zBooleanValue = z;
                }
                timer2 = restaurantOffer.getTimer();
                if (timer2 != null) {
                    endTimeStamp = timer2.getEndTimeStamp();
                } else {
                    endTimeStamp = null;
                }
                timer3 = restaurantOffer.getTimer();
                if (timer3 != null) {
                    format = timer3.getFormat();
                } else {
                    format = null;
                }
                timer4 = restaurantOffer.getTimer();
                if (timer4 != null) {
                    title3 = "";
                } else {
                    title3 = "";
                }
                timer5 = restaurantOffer.getTimer();
                if (timer5 != null) {
                    textColorP3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                } else {
                    textColorP3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                timer6 = restaurantOffer.getTimer();
                if (timer6 != null) {
                    textStyleV2L3 = null;
                } else {
                    textStyleV2L3 = null;
                }
                DoTextInfoV2 doTextInfoV5 = new DoTextInfoV2(8, textColorP3, textStyleV2L3, title3);
                timer7 = restaurantOffer.getTimer();
                if (timer7 != null) {
                    logo = "";
                } else {
                    logo = "";
                }
                s sVar2 = new s(doTextInfoV5, new in.swiggy.android.dls.imageloading.e(logo, (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a()));
                timer8 = restaurantOffer.getTimer();
                if (timer8 != null) {
                    title4 = "";
                } else {
                    title4 = "";
                }
                timer9 = restaurantOffer.getTimer();
                if (timer9 != null) {
                    textColorP4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                } else {
                    textColorP4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                timer10 = restaurantOffer.getTimer();
                if (timer10 != null) {
                    textStyleV2L4 = null;
                } else {
                    textStyleV2L4 = null;
                }
                DoTextInfoV2 doTextInfoV6 = new DoTextInfoV2(8, textColorP4, textStyleV2L4, title4);
                timer11 = restaurantOffer.getTimer();
                if (timer11 != null) {
                    logo2 = "";
                } else {
                    logo2 = "";
                }
                tVar = new t(zBooleanValue, endTimeStamp, format, sVar2, new s(doTextInfoV6, new in.swiggy.android.dls.imageloading.e(logo2, (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a())));
            } else {
                tVar = null;
            }
            expiredTooltip = restaurantOffer.getExpiredTooltip();
            if (expiredTooltip != null) {
                text2 = expiredTooltip.getText();
            } else {
                text2 = null;
            }
            expiredTooltip2 = restaurantOffer.getExpiredTooltip();
            if (expiredTooltip2 != null) {
                textColor = expiredTooltip2.getTextColor();
            } else {
                textColor = null;
            }
            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
            expiredTooltip3 = restaurantOffer.getExpiredTooltip();
            if (expiredTooltip3 != null) {
                bgColor = expiredTooltip3.getBgColor();
            } else {
                bgColor = null;
            }
            cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
            cardThemeColor.getClass();
            if (Intrinsics.e(bgColor, "button_background_secondary")) {
                cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
            } else if (Intrinsics.e(bgColor, "background_primary")) {
                cardThemeColorA = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
            } else {
                cardThemeColorA = in.swiggy.android.dlsutils.a.a(bgColor, cardThemeColor);
            }
            CardThemeColor cardThemeColor3 = cardThemeColorA;
            expiredTooltip4 = restaurantOffer.getExpiredTooltip();
            if (expiredTooltip4 != null) {
                textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            } else {
                textStyleV2L0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            }
            TextStyleV2 textStyleV3 = textStyleV2L0;
            expiredTooltip5 = restaurantOffer.getExpiredTooltip();
            if (expiredTooltip5 != null) {
                frequency = expiredTooltip5.getFrequency();
            } else {
                frequency = null;
            }
            expiredTooltip6 = restaurantOffer.getExpiredTooltip();
            if (expiredTooltip6 != null) {
                duration = expiredTooltip6.getDuration();
            } else {
                duration = null;
            }
            u uVar2 = new u(text2, textColorC3, cardThemeColor3, textStyleV3, frequency, duration, eVar);
            textInfoV2 = restaurantOffer.getHeader().getDefault();
            if (textInfoV2 != null) {
                title = "";
            } else {
                title = "";
            }
            textInfoV3 = restaurantOffer.getHeader().getDefault();
            if (textInfoV3 != null) {
                textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            } else {
                textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
            textInfoV4 = restaurantOffer.getHeader().getDefault();
            if (textInfoV4 != null) {
                textStyleV2L1 = null;
            } else {
                textStyleV2L1 = null;
            }
            DoTextInfoV2 doTextInfoV7 = new DoTextInfoV2(8, textColorP, textStyleV2L1, title);
            expired = restaurantOffer.getHeader().getExpired();
            if (expired != null) {
                str5 = title2;
            }
            expired2 = restaurantOffer.getHeader().getExpired();
            if (expired2 != null) {
                textColorP2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            } else {
                textColorP2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
            expired3 = restaurantOffer.getHeader().getExpired();
            if (expired3 != null) {
                textStyleV2L2 = null;
            } else {
                textStyleV2L2 = null;
            }
            arrayList.add(new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d(hVar2, doTextInfoV2A2, doTextInfoV2C2, tVar, uVar2, restaurantOffer.getOfferIds(), new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.a(doTextInfoV7, new DoTextInfoV2(8, textColorP2, textStyleV2L2, str5)), new in.swiggy.android.dinersone.ui.scenes.a(this, 24)));
            it = it2;
            str4 = str2;
        }
        return arrayList;
    }
}
