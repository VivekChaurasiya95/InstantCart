package com.google.android.gms.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.u0;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.ads.internal.client.n0;
import com.google.android.gms.internal.ads.zzbph;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.OfferTimerContent;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.FloatyWidgetPosition;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevron;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevronType;
import in.swiggy.android.tejas.commons.widgets.model.NudgeContent;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayData;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.dls.common_component_kit.model.CreativePositionInfo;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.NudgeVariant;
import in.swiggy.dls.componentkit.orderitemcard.models.CardActionButtonType;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile n0 f20272a;
    public static in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f20273c;

    public static String A(String str) {
        switch (str) {
            case "js":
                return "text/javascript";
            case "css":
                return "text/css";
            case "eot":
                return "application/x-font-opentype";
            case "ico":
                return "image/x-icon";
            case "jpg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "svg":
                return "image/svg+xml";
            case "ttf":
                return "application/x-font-opentype";
            case "html":
                return "text/html";
            case "json":
                return "application/json";
            case "woff":
                return "application/x-font-opentype";
            case "woff2":
                return "application/font-woff2";
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:267:0x0384  */
    /* JADX WARN: Multi-variable type inference failed */
    public static in.swiggy.dls.common_component_kit.model.k B(NudgeData nudgeData, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function1 function1, in.swiggy.android.dls.imageloading.h hVar2) {
        String image;
        String str;
        BackgroundDetailsV2 background;
        TextColor textColorC;
        CreativePositionInfo creativePositionInfoValueOf;
        String str2;
        Media infoIcon;
        String url;
        Media subInfoIcon;
        FloatyWidgetPosition position;
        Media infoIcon2;
        FloatyWidgetPosition position2;
        ContainerStyleV2 containerStyle;
        NudgeChevron chevron;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo position3;
        ContainerStyleV2 containerStyle2;
        NudgeChevron chevron2;
        CtaMetaInfo meta;
        String ctaBgColor;
        CornerRadius cornerRadius;
        CornerRadius cornerRadius2;
        CornerRadius cornerRadius3;
        CornerRadius cornerRadius4;
        BackgroundDetailsV2 background2;
        NudgeChevron chevron3;
        ContainerStyleV2 containerStyle3;
        BackgroundDetailsV2 background3;
        Media subInfoIcon2;
        String url2;
        Media infoIcon3;
        String url3;
        Media subInfoIcon3;
        Dimension height;
        Media subInfoIcon4;
        Dimension width;
        Media infoIcon4;
        Dimension height2;
        Media infoIcon5;
        Dimension width2;
        in.swiggy.android.tejas.commons.gradient.b linearGradient;
        in.swiggy.android.tejas.commons.gradient.b linearGradient2;
        if (nudgeData == null) {
            return null;
        }
        NudgeContent content = nudgeData.getContent();
        ContainerStyleV2 containerStyle4 = content != null ? content.getContainerStyle() : null;
        BackgroundDetailsV2 background4 = containerStyle4 != null ? containerStyle4.getBackground() : null;
        List listJ = a0.j("#F3FDE0", "#E9FFED");
        List listA = (background4 == null || (linearGradient2 = background4.getLinearGradient()) == null) ? null : linearGradient2.a();
        List list = listA;
        if (list != null && !list.isEmpty()) {
            listJ = listA.size() == 1 ? a0.j(CollectionsKt.U(listA), CollectionsKt.U(listA)) : listA;
        }
        GradientDirection gradientDirectionB = (background4 == null || (linearGradient = background4.getLinearGradient()) == null) ? null : linearGradient.b();
        Integer numValueOf = (content == null || (infoIcon5 = content.getInfoIcon()) == null || (width2 = infoIcon5.getWidth()) == null) ? null : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(width2.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        Integer numValueOf2 = (content == null || (infoIcon4 = content.getInfoIcon()) == null || (height2 = infoIcon4.getHeight()) == null) ? null : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(height2.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        Integer numValueOf3 = (content == null || (subInfoIcon4 = content.getSubInfoIcon()) == null || (width = subInfoIcon4.getWidth()) == null) ? null : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(width.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        Integer numValueOf4 = (content == null || (subInfoIcon3 = content.getSubInfoIcon()) == null || (height = subInfoIcon3.getHeight()) == null) ? null : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(height.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        int iQ = com.google.android.play.core.appupdate.b.Q(24.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        CTA secondaryCta = nudgeData.getSecondaryCta();
        DoTextInfoV2 doTextInfoV2C = g0.c(content != null ? content.getInfo() : null);
        DoTextInfoV2 doTextInfoV2C2 = g0.c(content != null ? content.getSubInfo() : null);
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e((content == null || (infoIcon3 = content.getInfoIcon()) == null || (url3 = infoIcon3.getUrl()) == null) ? "" : url3, hVar, gVar);
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e((content == null || (subInfoIcon2 = content.getSubInfoIcon()) == null || (url2 = subInfoIcon2.getUrl()) == null) ? "" : url2, hVar2, gVar);
        if (content == null || (containerStyle3 = content.getContainerStyle()) == null || (background3 = containerStyle3.getBackground()) == null || (image = background3.getImage()) == null) {
            image = "";
        }
        in.swiggy.android.dls.imageloading.e eVar3 = new in.swiggy.android.dls.imageloading.e(image, hVar, gVar);
        boolean z = ((containerStyle4 == null || (chevron3 = containerStyle4.getChevron()) == null) ? null : chevron3.getChevronType()) == NudgeChevronType.CHEVRON_TYPE_ARROW;
        in.swiggy.dls.common_component_kit.model.g gVar2 = new in.swiggy.dls.common_component_kit.model.g(containerStyle4 != null ? containerStyle4.getWidth() : -2, containerStyle4 != null ? containerStyle4.getHeight() : 35);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        Integer numValueOf5 = Integer.valueOf(iIntValue);
        if (iIntValue <= 0) {
            numValueOf5 = null;
        }
        int iIntValue2 = numValueOf5 != null ? numValueOf5.intValue() : iQ;
        int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        Integer numValueOf6 = Integer.valueOf(iIntValue3);
        if (iIntValue3 <= 0) {
            numValueOf6 = null;
        }
        in.swiggy.dls.common_component_kit.model.g gVar3 = new in.swiggy.dls.common_component_kit.model.g(iIntValue2, numValueOf6 != null ? numValueOf6.intValue() : iQ);
        int iIntValue4 = numValueOf3 != null ? numValueOf3.intValue() : 0;
        Integer numValueOf7 = Integer.valueOf(iIntValue4);
        if (iIntValue4 <= 0) {
            numValueOf7 = null;
        }
        int iIntValue5 = numValueOf7 != null ? numValueOf7.intValue() : iQ;
        int iIntValue6 = numValueOf4 != null ? numValueOf4.intValue() : 0;
        Integer numValueOf8 = Integer.valueOf(iIntValue6);
        if (iIntValue6 <= 0) {
            numValueOf8 = null;
        }
        if (numValueOf8 != null) {
            iQ = numValueOf8.intValue();
        }
        in.swiggy.dls.common_component_kit.model.g gVar4 = new in.swiggy.dls.common_component_kit.model.g(iIntValue5, iQ);
        if (containerStyle4 != null && (background2 = containerStyle4.getBackground()) != null && (backgroundColor = background2.getColor()) != null) {
            str = backgroundColor;
        } else if (containerStyle4 == null || (background = containerStyle4.getBackground()) == null) {
            str = null;
        } else {
            String backgroundColor = background.getBackgroundColor();
            str = backgroundColor;
        }
        in.swiggy.dls.common_component_kit.model.i iVar = new in.swiggy.dls.common_component_kit.model.i((String) CollectionsKt.U(listJ), (String) CollectionsKt.c0(listJ), in.swiggy.android.tejas.commons.gradient.c.a(gradientDirectionB));
        in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius5 = new in.swiggy.dls.common_component_kit.model.CornerRadius((containerStyle4 == null || (cornerRadius4 = containerStyle4.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius4.getTopLeft()), (containerStyle4 == null || (cornerRadius3 = containerStyle4.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius3.getTopRight()), (containerStyle4 == null || (cornerRadius2 = containerStyle4.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius2.getBottomLeft()), (containerStyle4 == null || (cornerRadius = containerStyle4.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius.getBottomRight()));
        in.swiggy.dls.common_component_kit.model.c cVarU = U(nudgeData.getCta());
        in.swiggy.dls.common_component_kit.model.c cVarU2 = U(secondaryCta);
        DoTextInfoV2 doTextInfoV2V = V(secondaryCta);
        if (secondaryCta == null || (meta = secondaryCta.getMeta()) == null || (ctaBgColor = meta.getCtaBgColor()) == null) {
            textColorC = null;
        } else {
            if (StringsKt.T(ctaBgColor)) {
                ctaBgColor = null;
            }
            if (ctaBgColor != null) {
                textColorC = in.swiggy.android.dlsutils.e.c(ctaBgColor, "text_color_high_emphasis");
            } else {
                textColorC = null;
            }
        }
        String color = (content == null || (containerStyle2 = content.getContainerStyle()) == null || (chevron2 = containerStyle2.getChevron()) == null) ? null : chevron2.getColor();
        String strName = (content == null || (containerStyle = content.getContainerStyle()) == null || (chevron = containerStyle.getChevron()) == null || (position3 = chevron.getPosition()) == null) ? null : position3.name();
        if (strName != null) {
            try {
                creativePositionInfoValueOf = CreativePositionInfo.valueOf(strName);
                if (creativePositionInfoValueOf == null) {
                    creativePositionInfoValueOf = CreativePositionInfo.POSITION_INVALID;
                }
            } catch (IllegalArgumentException unused) {
                creativePositionInfoValueOf = CreativePositionInfo.POSITION_INVALID;
            }
        } else {
            creativePositionInfoValueOf = CreativePositionInfo.POSITION_INVALID;
        }
        CreativePositionInfo creativePositionInfo = creativePositionInfoValueOf;
        Boolean boolValueOf = content != null ? Boolean.valueOf(content.getTextIconSeparator()) : null;
        in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition floatyWidgetPositionC = C((content == null || (infoIcon2 = content.getInfoIcon()) == null || (position2 = infoIcon2.getPosition()) == null) ? null : position2.name());
        in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition floatyWidgetPositionC2 = C((content == null || (subInfoIcon = content.getSubInfoIcon()) == null || (position = subInfoIcon.getPosition()) == null) ? null : position.name());
        DoTextInfoV2 doTextInfoV2C3 = g0.c(content != null ? content.getDescription() : null);
        DoTextInfoV2 doTextInfoV2 = !StringsKt.T(doTextInfoV2C3.f79601a) ? doTextInfoV2C3 : null;
        if (content == null || (infoIcon = content.getInfoIcon()) == null || (url = infoIcon.getUrl()) == null) {
            str2 = null;
        } else {
            Media infoIcon6 = content.getInfoIcon();
            String type = infoIcon6 != null ? infoIcon6.getType() : null;
            Media infoIcon7 = content.getInfoIcon();
            if (L(type, infoIcon7 != null ? infoIcon7.getUrl() : null)) {
                str2 = url;
            } else {
                str2 = null;
            }
        }
        return new in.swiggy.dls.common_component_kit.model.k(doTextInfoV2C, doTextInfoV2C2, eVar, eVar2, eVar3, Boolean.valueOf(z), gVar2, gVar3, gVar4, str, iVar, "color_background_secondary", cornerRadius5, cVarU, cVarU2, boolValueOf, color, floatyWidgetPositionC, floatyWidgetPositionC2, creativePositionInfo, function1, NudgeVariant.NUDGE_CALLOUT_VARIANT_V1, null, null, false, doTextInfoV2, str2, doTextInfoV2V, textColorC, null);
    }

    public static in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition C(String str) {
        return (str == null || !StringsKt.K(str, "RIGHT", true)) ? in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition.LEFT : in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition.RIGHT;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0197  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01db  */
    /* JADX WARN: Code duplicated, block: B:142:0x01df  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:154:0x0203  */
    /* JADX WARN: Code duplicated, block: B:166:0x022b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0236  */
    /* JADX WARN: Code duplicated, block: B:176:0x0248  */
    public static in.swiggy.dls.do_component_kit.offerwidget.model.d D(DineoutOffer dineoutOffer, int i2, boolean z, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, DynamicTooltipV2Entity dynamicTooltipV2Entity, in.swiggy.android.dls.imageloading.h hVar2, in.swiggy.android.dls.imageloading.h hVar3) {
        String logo;
        String logo2;
        in.swiggy.dls.common_component_kit.model.tooltip.a aVar;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        String str;
        String str2;
        in.swiggy.dls.common_component_kit.model.s sVar;
        in.swiggy.android.dls.imageloading.e eVar;
        Iterator it;
        LogoCtx logoCtx;
        String logo3;
        String title;
        TextColor textColorP;
        in.swiggy.dls.common_component_kit.model.s sVar2;
        String logo4;
        Timer timer;
        OfferTimerContent expiredText;
        Timer timer2;
        OfferTimerContent expiredText2;
        TextInfoV2 text;
        LabelFont font;
        Timer timer3;
        OfferTimerContent expiredText3;
        TextInfoV2 text2;
        String color;
        Timer timer4;
        OfferTimerContent expiredText4;
        TextInfoV2 text3;
        Timer timer5;
        OfferTimerContent defaultText;
        Timer timer6;
        OfferTimerContent defaultText2;
        TextInfoV2 text4;
        LabelFont font2;
        Timer timer7;
        OfferTimerContent defaultText3;
        TextInfoV2 text5;
        Timer timer8;
        OfferTimerContent defaultText4;
        TextInfoV2 text6;
        String title2;
        Timer timer9;
        Timer timer10;
        Timer timer11;
        Boolean boolIsTimerEnabled;
        LabelFont textFont;
        DlsFontV2 dlsFontV2B2;
        String textColor;
        String logo5;
        LogoCtx offerLogo = dineoutOffer.getOfferLogo();
        String logo6 = offerLogo != null ? offerLogo.getLogo() : null;
        String str3 = "";
        if (logo6 == null) {
            logo6 = "";
        }
        in.swiggy.android.dls.imageloading.h hVar4 = kotlin.text.x.p(StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, logo6, logo6), "_girf.png", true) ? hVar : hVar3;
        String id = dineoutOffer.getId();
        DoTextInfoV2 doTextInfoV2C = g0.c(dineoutOffer.getTitleV2());
        String description = dineoutOffer.getDescription();
        String str4 = description == null ? "" : description;
        String subtitle = dineoutOffer.getSubtitle();
        String str5 = subtitle == null ? "" : subtitle;
        String adjoiningSubtext = dineoutOffer.getAdjoiningSubtext();
        String str6 = adjoiningSubtext == null ? "" : adjoiningSubtext;
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(logo6, hVar4, gVar);
        boolean z2 = i2 > 1;
        LogoCtx offerTheme = dineoutOffer.getOfferTheme();
        if (offerTheme == null || (logo = offerTheme.getLogo()) == null) {
            logo = "";
        }
        in.swiggy.android.dls.imageloading.e eVar3 = new in.swiggy.android.dls.imageloading.e(logo, hVar2, gVar);
        ArrayList<LogoCtx> offerCalloutList = dineoutOffer.getOfferCalloutList();
        ArrayList arrayList = new ArrayList(b0.q(offerCalloutList, 10));
        Iterator it2 = offerCalloutList.iterator();
        while (it2.hasNext()) {
            LogoCtx logoCtx2 = (LogoCtx) it2.next();
            String text7 = logoCtx2 != null ? logoCtx2.getText() : null;
            if (logoCtx2 == null || (logo5 = logoCtx2.getLogo()) == null) {
                str = str3;
                str2 = str;
            } else {
                str2 = str3;
                str = logo5;
            }
            in.swiggy.android.dls.imageloading.e eVar4 = new in.swiggy.android.dls.imageloading.e(str, hVar3, gVar);
            TextColor textColorP2 = (logoCtx2 == null || (textColor = logoCtx2.getTextColor()) == null) ? null : in.swiggy.android.instamart_widgets.di.a.P(textColor, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            TextStyleV2 textStyleV2L0 = (logoCtx2 == null || (textFont = logoCtx2.getTextFont()) == null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(textFont, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2);
            boolean zBooleanValue = (logoCtx2 == null || (timer11 = logoCtx2.getTimer()) == null || (boolIsTimerEnabled = timer11.isTimerEnabled()) == null) ? false : boolIsTimerEnabled.booleanValue();
            Long endTimeStamp = (logoCtx2 == null || (timer10 = logoCtx2.getTimer()) == null) ? null : timer10.getEndTimeStamp();
            String format = (logoCtx2 == null || (timer9 = logoCtx2.getTimer()) == null) ? null : timer9.getFormat();
            String str7 = (logoCtx2 == null || (timer8 = logoCtx2.getTimer()) == null || (defaultText4 = timer8.getDefaultText()) == null || (text6 = defaultText4.getText()) == null || (title2 = text6.getTitle()) == null) ? str2 : title2;
            if (logoCtx2 == null || (timer7 = logoCtx2.getTimer()) == null || (defaultText3 = timer7.getDefaultText()) == null || (text5 = defaultText3.getText()) == null) {
                eVar = eVar3;
                it = it2;
            } else {
                eVar = eVar3;
                String color2 = text5.getColor();
                it = it2;
                if (color2 == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(color2, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                }
                if (logoCtx2 != null || (timer6 = logoCtx2.getTimer()) == null || (defaultText2 = timer6.getDefaultText()) == null || (text4 = defaultText2.getText()) == null || (font2 = text4.getFont()) == null) {
                    logoCtx = logoCtx2;
                } else {
                    logoCtx = logoCtx2;
                    DlsFontV2 dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(font2, null);
                    TextStyleV2 textStyleV2L1 = dlsFontV2B3 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3) : null;
                    DoTextInfoV2 doTextInfoV2 = new DoTextInfoV2(8, textColorP, textStyleV2L1, str7);
                    if (logoCtx != null || (timer5 = logoCtx.getTimer()) == null || (defaultText = timer5.getDefaultText()) == null || (logo3 = defaultText.getLogo()) == null) {
                        logo3 = str2;
                    }
                    sVar = new in.swiggy.dls.common_component_kit.model.s(doTextInfoV2, new in.swiggy.android.dls.imageloading.e(logo3, hVar, gVar));
                    if (logoCtx != null || (timer4 = logoCtx.getTimer()) == null || (expiredText4 = timer4.getExpiredText()) == null || (text3 = expiredText4.getText()) == null || (title = text3.getTitle()) == null) {
                        title = str2;
                    }
                    if (logoCtx != null || (timer3 = logoCtx.getTimer()) == null || (expiredText3 = timer3.getExpiredText()) == null || (text2 = expiredText3.getText()) == null || (color = text2.getColor()) == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGH_EMPHASIS)) == null) {
                        textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    if (logoCtx != null || (timer2 = logoCtx.getTimer()) == null || (expiredText2 = timer2.getExpiredText()) == null || (text = expiredText2.getText()) == null || (font = text.getFont()) == null) {
                        sVar2 = sVar;
                    } else {
                        sVar2 = sVar;
                        DlsFontV2 dlsFontV2B4 = in.swiggy.android.instamart_widgets.di.b.b0(font, null);
                        TextStyleV2 textStyleV2L2 = dlsFontV2B4 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B4) : null;
                        DoTextInfoV2 doTextInfoV3 = new DoTextInfoV2(8, textColorP, textStyleV2L2, title);
                        if (logoCtx != null || (timer = logoCtx.getTimer()) == null || (expiredText = timer.getExpiredText()) == null || (logo4 = expiredText.getLogo()) == null) {
                            logo4 = str2;
                        }
                        arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.c(text7, eVar4, textColorP2, textStyleV2L0, new in.swiggy.dls.common_component_kit.model.t(zBooleanValue, endTimeStamp, format, sVar2, new in.swiggy.dls.common_component_kit.model.s(doTextInfoV3, new in.swiggy.android.dls.imageloading.e(logo4, hVar, gVar)))));
                        eVar3 = eVar;
                        str3 = str2;
                        it2 = it;
                    }
                    DoTextInfoV2 doTextInfoV4 = new DoTextInfoV2(8, textColorP, textStyleV2L2, title);
                    if (logoCtx != null) {
                        logo4 = str2;
                    } else {
                        logo4 = str2;
                    }
                    arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.c(text7, eVar4, textColorP2, textStyleV2L0, new in.swiggy.dls.common_component_kit.model.t(zBooleanValue, endTimeStamp, format, sVar2, new in.swiggy.dls.common_component_kit.model.s(doTextInfoV4, new in.swiggy.android.dls.imageloading.e(logo4, hVar, gVar)))));
                    eVar3 = eVar;
                    str3 = str2;
                    it2 = it;
                }
                DoTextInfoV2 doTextInfoV5 = new DoTextInfoV2(8, textColorP, textStyleV2L1, str7);
                if (logoCtx != null) {
                    logo3 = str2;
                } else {
                    logo3 = str2;
                }
                sVar = new in.swiggy.dls.common_component_kit.model.s(doTextInfoV5, new in.swiggy.android.dls.imageloading.e(logo3, hVar, gVar));
                if (logoCtx != null) {
                    title = str2;
                } else {
                    title = str2;
                }
                if (logoCtx != null) {
                    textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                } else {
                    textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                if (logoCtx != null) {
                    sVar2 = sVar;
                } else {
                    sVar2 = sVar;
                }
                DoTextInfoV2 doTextInfoV6 = new DoTextInfoV2(8, textColorP, textStyleV2L2, title);
                if (logoCtx != null) {
                    logo4 = str2;
                } else {
                    logo4 = str2;
                }
                arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.c(text7, eVar4, textColorP2, textStyleV2L0, new in.swiggy.dls.common_component_kit.model.t(zBooleanValue, endTimeStamp, format, sVar2, new in.swiggy.dls.common_component_kit.model.s(doTextInfoV6, new in.swiggy.android.dls.imageloading.e(logo4, hVar, gVar)))));
                eVar3 = eVar;
                str3 = str2;
                it2 = it;
            }
            TextColor textColorP3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            if (logoCtx2 != null) {
                logoCtx = logoCtx2;
            } else {
                logoCtx = logoCtx2;
            }
            DoTextInfoV2 doTextInfoV7 = new DoTextInfoV2(8, textColorP3, textStyleV2L1, str7);
            if (logoCtx != null) {
                logo3 = str2;
            } else {
                logo3 = str2;
            }
            sVar = new in.swiggy.dls.common_component_kit.model.s(doTextInfoV7, new in.swiggy.android.dls.imageloading.e(logo3, hVar, gVar));
            if (logoCtx != null) {
                title = str2;
            } else {
                title = str2;
            }
            if (logoCtx != null) {
                textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            } else {
                textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
            if (logoCtx != null) {
                sVar2 = sVar;
            } else {
                sVar2 = sVar;
            }
            DoTextInfoV2 doTextInfoV8 = new DoTextInfoV2(8, textColorP, textStyleV2L2, title);
            if (logoCtx != null) {
                logo4 = str2;
            } else {
                logo4 = str2;
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.c(text7, eVar4, textColorP2, textStyleV2L0, new in.swiggy.dls.common_component_kit.model.t(zBooleanValue, endTimeStamp, format, sVar2, new in.swiggy.dls.common_component_kit.model.s(doTextInfoV8, new in.swiggy.android.dls.imageloading.e(logo4, hVar, gVar)))));
            eVar3 = eVar;
            str3 = str2;
            it2 = it;
        }
        String str8 = str3;
        in.swiggy.android.dls.imageloading.e eVar5 = eVar3;
        ArrayList arrayList2 = new ArrayList(arrayList);
        LogoCtx offerTheme2 = dineoutOffer.getOfferTheme();
        if (offerTheme2 == null || (logo2 = offerTheme2.getLogo()) == null) {
            logo2 = str8;
        }
        in.swiggy.android.dls.imageloading.e eVar6 = new in.swiggy.android.dls.imageloading.e(logo2, hVar2, gVar);
        if (dynamicTooltipV2Entity != null) {
            TextInfoV2 title3 = dynamicTooltipV2Entity.getTitle();
            DoTextInfoV2 doTextInfoV2C2 = title3 != null ? g0.c(title3) : null;
            TextInfoV2 description2 = dynamicTooltipV2Entity.getDescription();
            DoTextInfoV2 doTextInfoV2C3 = description2 != null ? g0.c(description2) : null;
            String thumbnailImage = dynamicTooltipV2Entity.getThumbnailImage();
            in.swiggy.android.dls.imageloading.e eVar7 = thumbnailImage != null ? new in.swiggy.android.dls.imageloading.e(thumbnailImage, hVar, gVar) : null;
            in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a frequencyCapping = dynamicTooltipV2Entity.getFrequencyCapping();
            aVar = new in.swiggy.dls.common_component_kit.model.tooltip.a(doTextInfoV2C2, doTextInfoV2C3, eVar7, frequencyCapping != null ? new in.swiggy.dls.common_component_kit.model.tooltip.b(frequencyCapping.b(), frequencyCapping.c()) : null);
        } else {
            aVar = null;
        }
        LabelFont titleTypography = dineoutOffer.getTitleTypography();
        TextStyleV2 textStyleV2L3 = (titleTypography == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1);
        LabelFont subtitleTypography = dineoutOffer.getSubtitleTypography();
        return new in.swiggy.dls.do_component_kit.offerwidget.model.d(id, doTextInfoV2C, str5, str4, str6, eVar2, z2, z, eVar5, arrayList2, eVar6, aVar, textStyleV2L3, (subtitleTypography == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
    }

    public static in.swiggy.dls.do_component_kit.offerwidget.model.j E(String str, OffersInfo offersInfo, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, boolean z, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, Function2 function2, Function2 function3, in.swiggy.android.commons.utils.contextservice.c cVar3, Function1 function1, androidx.compose.foundation.lazy.b0 b0Var, in.swiggy.android.dls.imageloading.h hVar2, in.swiggy.android.dls.imageloading.h hVar3) {
        String logo;
        str.getClass();
        cVar3.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = offersInfo.getOffers().iterator();
        while (it.hasNext()) {
            LogoCtx offerTheme = ((DineoutOffer) it.next()).getOfferTheme();
            if (offerTheme == null || (logo = offerTheme.getLogo()) == null) {
                logo = "";
            }
            arrayList.add(new in.swiggy.android.dls.imageloading.e(logo, hVar2, gVar));
        }
        String title = offersInfo.getTitle();
        String title2 = offersInfo.getTitle();
        List<DineoutOffer> offers = offersInfo.getOffers();
        ArrayList arrayList2 = new ArrayList(b0.q(offers, 10));
        for (DineoutOffer dineoutOffer : offers) {
            arrayList2.add(D(dineoutOffer, offersInfo.getOffers().size(), z, hVar, gVar, dineoutOffer.getDinecashToolTip(), hVar2, hVar3));
        }
        return new in.swiggy.dls.do_component_kit.offerwidget.model.j(str, title, title2, false, arrayList2, v(offersInfo.getOffers().size(), offersInfo.getDotIndicator(), z, b0Var), t(offersInfo.getAutoscrollConfig()), arrayList, cVar, cVar2, function2, function3, B(offersInfo.getNudge(), hVar, gVar, cVar3, function1, hVar2));
    }

    public static final ThemeType F(AppType appType) {
        appType.getClass();
        return com.bumptech.glide.d.h0(appType) ? ThemeType.TOING : ThemeType.DEFAULT;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    public static final BottomBarItemThemeConfig G(PathwayData pathwayData) {
        String backgroundOverlayColor;
        IconOpacity iconOpacity;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ2;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ3;
        StrokeDetails unselectedStrokeDetails;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ4;
        StrokeDetails unselectedStrokeDetails2;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ5;
        StrokeDetails selectedStrokeDetails;
        BottomBarItemThemeConfig bottomBarItemThemeConfigJ6;
        StrokeDetails selectedStrokeDetails2;
        pathwayData.getClass();
        String str = null;
        String str2 = null;
        String str3 = null;
        BottomBarBackgroundDetails bottomBarBackgroundDetails = new BottomBarBackgroundDetails(pathwayData.getColorAttributes().getSelectedBackgroundColor(), null, str, str2, str3, 30, null);
        BottomBarBackgroundDetails bottomBarBackgroundDetails2 = new BottomBarBackgroundDetails(pathwayData.getColorAttributes().getUnselectedTitleColor(), str, str2, str3, null, 30, null);
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarJ = pathwayData.getThemeDrop();
        int radius = (lVarJ == null || (bottomBarItemThemeConfigJ6 = lVarJ.j()) == null || (selectedStrokeDetails2 = bottomBarItemThemeConfigJ6.getSelectedStrokeDetails()) == null) ? 0 : selectedStrokeDetails2.getRadius();
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarJ2 = pathwayData.getThemeDrop();
        StrokeDetails strokeDetails = new StrokeDetails(radius, (lVarJ2 == null || (bottomBarItemThemeConfigJ5 = lVarJ2.j()) == null || (selectedStrokeDetails = bottomBarItemThemeConfigJ5.getSelectedStrokeDetails()) == null) ? 0 : selectedStrokeDetails.getWidth(), pathwayData.getColorAttributes().getSelectedTitleColor());
        int width = 0;
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarJ3 = pathwayData.getThemeDrop();
        int radius2 = (lVarJ3 == null || (bottomBarItemThemeConfigJ4 = lVarJ3.j()) == null || (unselectedStrokeDetails2 = bottomBarItemThemeConfigJ4.getUnselectedStrokeDetails()) == null) ? 0 : unselectedStrokeDetails2.getRadius();
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarJ4 = pathwayData.getThemeDrop();
        if (lVarJ4 != null && (bottomBarItemThemeConfigJ3 = lVarJ4.j()) != null && (unselectedStrokeDetails = bottomBarItemThemeConfigJ3.getUnselectedStrokeDetails()) != null) {
            width = unselectedStrokeDetails.getWidth();
        }
        StrokeDetails strokeDetails2 = new StrokeDetails(radius2, width, pathwayData.getColorAttributes().getUnselectedTitleColor());
        String strB = pathwayData.getColorAttributes().getSelectedTitleColor();
        String strC = pathwayData.getColorAttributes().getUnselectedTitleColor();
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarJ5 = pathwayData.getThemeDrop();
        if (lVarJ5 == null || (bottomBarItemThemeConfigJ2 = lVarJ5.j()) == null || (backgroundOverlayColor = bottomBarItemThemeConfigJ2.getBackgroundOverlayColor()) == null) {
            backgroundOverlayColor = "";
        } else {
            if (backgroundOverlayColor.length() <= 0) {
                backgroundOverlayColor = null;
            }
            if (backgroundOverlayColor == null) {
                backgroundOverlayColor = "";
            }
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarJ6 = pathwayData.getThemeDrop();
        if (lVarJ6 == null || (bottomBarItemThemeConfigJ = lVarJ6.j()) == null || (iconOpacity = bottomBarItemThemeConfigJ.getIconOpacity()) == null) {
            iconOpacity = new IconOpacity(null, null);
        }
        return new BottomBarItemThemeConfig(bottomBarBackgroundDetails, bottomBarBackgroundDetails2, strokeDetails, strokeDetails2, strB, strC, backgroundOverlayColor, iconOpacity);
    }

    public static final in.swiggy.android.searchlandingkit.model.d H(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        if (((Boolean) LazyKt.lazy(new in.swiggy.android.accounts.instamart.a(5, iFeatureFlags)).getF87262a()).booleanValue()) {
            String value = iFeatureFlags.getValue("recent_search_config");
            if (value == null) {
                value = "{\"maximumNumberOfLines\": 3, \"maximumItems\": 6}";
            }
            return W(value);
        }
        String value2 = iFeatureFlags.getValue("recent_searches_tab_config");
        if (value2 == null) {
            value2 = "{\"maximumNumberOfLines\": 2, \"maximumItems\": 5}";
        }
        return W(value2);
    }

    public static androidx.camera.core.impl.utils.o I(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.moengage.richnotification.internal.models.n nVar = (com.moengage.richnotification.internal.models.n) it.next();
            if (nVar instanceof com.moengage.richnotification.internal.models.d) {
                com.moengage.richnotification.internal.models.b bVar = ((com.moengage.richnotification.internal.models.d) nVar).f24824g;
                return new androidx.camera.core.impl.utils.o(bVar.f24820c, bVar.f24821d, 1, (byte) 0);
            }
            if (nVar instanceof com.moengage.richnotification.internal.models.l) {
                com.moengage.richnotification.internal.models.k kVar = ((com.moengage.richnotification.internal.models.l) nVar).f24840g;
                return new androidx.camera.core.impl.utils.o(kVar.f24838c, kVar.f24839d, 1, (byte) 0);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public static com.moengage.richnotification.internal.models.m J(JSONObject jSONObject) throws JSONException {
        androidx.camera.core.impl.utils.o oVar;
        androidx.profileinstaller.a aVarU = u(jSONObject);
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVarU.f11313f;
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVarU.f11314g;
        if (cVar != null) {
            ArrayList arrayList = (ArrayList) cVar.f85984d;
            if (arrayList.isEmpty()) {
                oVar = null;
            } else {
                oVar = I(((com.moengage.richnotification.internal.models.a) arrayList.get(0)).b);
            }
        } else {
            oVar = null;
        }
        if (oVar == null && dVar != null && !((List) dVar.f899f).isEmpty()) {
            oVar = I(((com.moengage.richnotification.internal.models.a) ((List) dVar.f899f).get(0)).b);
        }
        if (oVar == null) {
            oVar = new androidx.camera.core.impl.utils.o(-1L, -1L, 1, (byte) 0);
        }
        return new com.moengage.richnotification.internal.models.m(aVarU, oVar);
    }

    public static final int K(kotlinx.io.i iVar, byte b2, int i2, int i3) {
        if (i2 < 0 || i2 >= iVar.b()) {
            kotlinx.io.a.q(String.valueOf(i2));
            return 0;
        }
        if (i2 > i3 || i3 > iVar.b()) {
            kotlinx.io.a.q(String.valueOf(i3));
            return 0;
        }
        int i4 = iVar.b;
        byte[] bArr = iVar.f88446a;
        while (i2 < i3) {
            if (bArr[i4 + i2] == b2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static boolean L(String str, String str2) {
        if (str == null || !StringsKt.K(str, "lottie", true)) {
            if (str2 == null) {
                return false;
            }
            String strN0 = StringsKt.n0(StringsKt.n0(str2, '?'), '#');
            if (!kotlin.text.x.p(strN0, AbstractFileStore.FILE_SUFFIX, true) && !kotlin.text.x.p(strN0, ".lottie", true)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean M(String str) {
        str.getClass();
        return (com.bumptech.glide.d.a0(str) || str.equalsIgnoreCase("restaurants") || kotlin.text.x.p(str, "-restaurants", false)) ? false : true;
    }

    public static com.moengage.richnotification.internal.models.i N(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(ComposeSessionReplayConstants.CSS.STYLE) || !jSONObject.getJSONObject(ComposeSessionReplayConstants.CSS.STYLE).has("bgColor")) {
            return null;
        }
        String string = jSONObject.getJSONObject(ComposeSessionReplayConstants.CSS.STYLE).getString("bgColor");
        string.getClass();
        return new com.moengage.richnotification.internal.models.i(string);
    }

    public static androidx.profileinstaller.a O(String str) {
        JSONObject jSONObject;
        String string;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.length() != 0 && jSONObject2.has("richPush") && (jSONObject = jSONObject2.getJSONObject("richPush")) != null) {
                String str2 = "";
                if (jSONObject.has("collapsed") && (string = jSONObject.getJSONObject("collapsed").getString("type")) != null && (string.equals("timer") || string.equals("timerWithProgressbar"))) {
                    str2 = "timer";
                }
                return str2.equals("timer") ? J(jSONObject) : u(jSONObject);
            }
            return null;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.richnotification.internal.builder.i(18), 4);
            return null;
        }
    }

    public static Metadata P(com.google.android.exoplayer2.extractor.k kVar, boolean z) {
        com.google.android.exoplayer2.extractor.mp3.d dVar = z ? null : com.google.android.exoplayer2.metadata.id3.b.f18012e;
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(10);
        Metadata metadataH0 = null;
        int i2 = 0;
        while (true) {
            try {
                kVar.n(0, aVar.f15602a, 10);
                aVar.A(0);
                if (aVar.s() != 4801587) {
                    break;
                }
                aVar.B(3);
                int iP = aVar.p();
                int i3 = iP + 10;
                if (metadataH0 == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(aVar.f15602a, 0, bArr, 0, 10);
                    kVar.n(10, bArr, iP);
                    metadataH0 = new com.google.android.exoplayer2.metadata.id3.b(dVar).h0(i3, bArr);
                } else {
                    kVar.r(iP);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        kVar.l();
        kVar.r(i2);
        if (metadataH0 == null || metadataH0.f17953a.length == 0) {
            return null;
        }
        return metadataH0;
    }

    public static com.airbnb.lottie.network.f Q(com.bumptech.glide.util.a aVar) {
        aVar.B(1);
        int iS = aVar.s();
        long j2 = ((long) aVar.b) + ((long) iS);
        int i2 = iS / 18;
        long[] jArrCopyOf = new long[i2];
        long[] jArrCopyOf2 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            long jK = aVar.k();
            if (jK == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                break;
            }
            jArrCopyOf[i3] = jK;
            jArrCopyOf2[i3] = aVar.k();
            aVar.B(2);
        }
        aVar.B((int) (j2 - ((long) aVar.b)));
        return new com.airbnb.lottie.network.f(7, jArrCopyOf, jArrCopyOf2);
    }

    public static void R() {
        f20273c = true;
    }

    public static final void S(in.swiggy.android.discovery.itemremover.a aVar, in.swiggy.android.mvvm.base.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        in.swiggy.android.feature.listing.reminderbanner.a aVar3 = aVar2 instanceof in.swiggy.android.feature.listing.reminderbanner.a ? (in.swiggy.android.feature.listing.reminderbanner.a) aVar2 : null;
        if (aVar3 != null) {
            aVar3.C = aVar;
        }
    }

    public static final void T(View view, in.swiggy.android.widget.instamart.item.kit.helpers.m mVar) {
        view.getClass();
        try {
            if (view.getContext() != null) {
                Object tag = view.getRootView().getTag(in.swiggy.android.widget_instamart_item.e.snack_bar_component_tag_key);
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = tag instanceof in.swiggy.dls.componentkit.snackbar.helpers.e ? (in.swiggy.dls.componentkit.snackbar.helpers.e) tag : null;
                if (eVar != null) {
                    eVar.b();
                }
                if (mVar != null) {
                    View rootView = view.getRootView();
                    rootView.getClass();
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(rootView, mVar.f74429a, null, mVar.b, false, 20);
                    eVarE.c();
                    View rootView2 = view.getRootView();
                    rootView2.getClass();
                    if (rootView2.isAttachedToWindow()) {
                        rootView2.addOnAttachStateChangeListener(new in.swiggy.android.mxn.bindingadapters.v(rootView2, eVarE, rootView2, 1));
                    } else {
                        eVarE.b();
                        rootView2.setTag(in.swiggy.android.widget_instamart_item.e.snack_bar_component_tag_key, null);
                    }
                    rootView2.setTag(in.swiggy.android.widget_instamart_item.e.snack_bar_component_tag_key, eVarE);
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("CustomSnackbar", e2.getMessage());
        }
    }

    public static in.swiggy.dls.common_component_kit.model.c U(CTA cta) {
        CtaMetaInfo meta;
        return new in.swiggy.dls.common_component_kit.model.c(cta != null ? cta.getLink() : null, cta != null ? cta.getText() : null, cta != null ? cta.getType() : null, (cta == null || (meta = cta.getMeta()) == null) ? null : new in.swiggy.dls.common_component_kit.model.d(meta.getCtaBgColor(), meta.getCtaTextColor(), meta.getCtaSubTextColor(), meta.getFloating(), Boolean.valueOf(meta.getUnderlined()), meta.getCtaBgImage(), meta.getCtaImage()), cta != null ? cta.getSubText() : null, cta != null ? cta.getDisabledText() : null);
    }

    public static DoTextInfoV2 V(CTA cta) {
        String text;
        LabelFont ctaTextFont;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0 = null;
        if (cta != null && (text = cta.getText()) != null) {
            if (StringsKt.T(text)) {
                text = null;
            }
            if (text != null) {
                CtaMetaInfo meta = cta.getMeta();
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(meta != null ? meta.getCtaTextColor() : null, "text_color_high_emphasis");
                CtaMetaInfo meta2 = cta.getMeta();
                if (meta2 != null && (ctaTextFont = meta2.getCtaTextFont()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(ctaTextFont, null)) != null) {
                    textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                }
                return new DoTextInfoV2(8, textColorC, textStyleV2L0, text);
            }
        }
        return null;
    }

    public static final in.swiggy.android.searchlandingkit.model.d W(String str) {
        try {
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            Object objB = null;
            if (!StringsKt.T(str)) {
                try {
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    objB = rVar2.b(str, in.swiggy.android.searchlandingkit.model.d.Companion.serializer());
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception("Something wrong while decoding : " + th.getMessage()));
                }
            }
            in.swiggy.android.searchlandingkit.model.d dVar = (in.swiggy.android.searchlandingkit.model.d) objB;
            return dVar == null ? new in.swiggy.android.searchlandingkit.model.d() : dVar;
        } catch (Exception unused) {
            return new in.swiggy.android.searchlandingkit.model.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e1  */
    public static ArrayList X(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        Object objL;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            jSONObject2.getClass();
            String string = jSONObject2.getString("type");
            if (string == null) {
                string.getClass();
                objL = l(string, jSONObject2);
            } else {
                int iHashCode = string.hashCode();
                if (iHashCode != 100313435) {
                    if (iHashCode != 110364485) {
                        if (iHashCode == 1131540166 && string.equals("progressbar")) {
                            com.moengage.richnotification.internal.models.n nVarL = l("progressbar", jSONObject2);
                            String string2 = jSONObject2.getString("prop");
                            string2.getClass();
                            JSONObject jSONObjectW = w(string2, jSONObject);
                            objL = new com.moengage.richnotification.internal.models.l(nVarL, new com.moengage.richnotification.internal.models.k(jSONObjectW.getLong("duration"), jSONObjectW.getLong("expiry"), new com.mixpanel.android.mpmetrics.m(jSONObjectW)));
                        } else {
                            string.getClass();
                            objL = l(string, jSONObject2);
                        }
                    } else if (string.equals("timer")) {
                        com.moengage.richnotification.internal.models.n nVarL2 = l("timer", jSONObject2);
                        String string3 = jSONObject2.getString("prop");
                        string3.getClass();
                        JSONObject jSONObjectW2 = w(string3, jSONObject);
                        long j2 = jSONObjectW2.getLong("duration");
                        long j3 = jSONObjectW2.getLong("expiry");
                        String string4 = jSONObjectW2.getString("format");
                        string4.getClass();
                        objL = new com.moengage.richnotification.internal.models.d(nVarL2, new com.moengage.richnotification.internal.models.b(j2, j3, string4, new com.mixpanel.android.mpmetrics.m(jSONObjectW2)));
                    } else {
                        string.getClass();
                        objL = l(string, jSONObject2);
                    }
                } else if (string.equals(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
                    com.moengage.richnotification.internal.models.n nVarL3 = l(string, jSONObject2);
                    String strOptString = jSONObject2.optString("scaleType", "");
                    ImageView.ScaleType scaleType = (!Intrinsics.e(strOptString, "cc") && Intrinsics.e(strOptString, "ci")) ? ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP;
                    objL = new com.moengage.richnotification.internal.models.h(nVarL3, scaleType);
                } else {
                    string.getClass();
                    objL = l(string, jSONObject2);
                }
            }
            arrayList.add(objL);
        }
        return arrayList;
    }

    public static n0 Y(Context context) {
        if (f20272a == null) {
            synchronized (y.class) {
                try {
                    if (f20272a == null) {
                        com.google.android.gms.ads.internal.client.r rVar = com.google.android.gms.ads.internal.client.u.f20132e.b;
                        zzbph zzbphVar = new zzbph();
                        rVar.getClass();
                        f20272a = (n0) new com.google.android.gms.ads.internal.client.n(rVar, context, zzbphVar).d(context, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20272a;
    }

    public static final void a(ArrowPosition arrowPosition, Function1 function1, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.g gVar;
        arrowPosition.getClass();
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-770580294);
        int i3 = (i0Var.i(function1) ? 32 : 16) | i2;
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            boolean zG = i0Var.g(dVar);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = Integer.valueOf(dVar.S(56.0f));
                i0Var.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            int i4 = in.swiggy.address.formV2.ui.buildingPhoto.p.f28181a[arrowPosition.ordinal()];
            if (i4 != 1) {
                gVar = i4 != 2 ? androidx.compose.ui.b.f6885h : androidx.compose.ui.b.f6884g;
            } else {
                gVar = androidx.compose.ui.b.f6886i;
            }
            in.swiggy.android.composer.common.w.a(gVar, ((long) (-iIntValue)) & 4294967295L, function0, new androidx.compose.ui.window.v(30, true, false, false), androidx.compose.runtime.internal.g.d(-470357430, new androidx.compose.foundation.j(14, arrowPosition, function0, function1), i0Var), i0Var, (i3 & 896) | 27648, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(arrowPosition, function1, function0, i2, 18);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, in.swiggy.dls.componentkit.orderitemcard.models.b bVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        Haptic haptic2;
        long jS0;
        boolean z;
        TextColor textColor;
        IconColor iconColor;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-440362654);
        int i3 = i2 | 48 | (i0Var.g(bVar) ? 256 : 128) | 3072;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            j0 j0Var = (j0) i0Var.k(k0.f44780a);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(j2.a(nVar, 1.0f), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d)));
            boolean z2 = bVar.f81367d;
            CardActionButtonType cardActionButtonType = bVar.f81368e;
            int i4 = 2;
            if (z2) {
                i0Var.j0(-2013175801);
                int i5 = in.swiggy.dls.componentkit.orderitemcard.ui.action.a.f81410a[cardActionButtonType.ordinal()];
                if (i5 == 1) {
                    i0Var.j0(2013271257);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jS0 = wVar.g();
                    i0Var.s(false);
                } else if (i5 == 2) {
                    i0Var.j0(2013274107);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jS0 = wVar2.S0();
                    i0Var.s(false);
                } else {
                    if (i5 != 3) {
                        throw defpackage.w.y(2013268827, i0Var, false);
                    }
                    i0Var.j0(2013276596);
                    i0Var.s(false);
                    jS0 = in.swiggy.dls.componentkit.orderitemcard.ui.a.f81406h;
                }
                i0Var.s(false);
            } else {
                i0Var.j0(-2012887842);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jS0 = wVar3.S0();
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, jS0, androidx.compose.ui.graphics.i0.b);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean z3 = bVar.f81367d;
            int i6 = i3 & 896;
            boolean zI = i0Var.i(view) | (i6 == 256);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new r1(5, view, haptic3, bVar);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarD, lVar, null, z3, null, null, (Function0) objU2, 24);
            boolean z4 = i6 == 256;
            Object objU3 = i0Var.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new in.swiggy.dls.componentkit.orderitemcard.ui.c(bVar, i4);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3), 16.0f, 10.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, fVar, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            String str = bVar.f81365a;
            TextStyleV2 textStyleV2 = bVar.f81366c ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_BOLD;
            if (z2) {
                int i7 = in.swiggy.dls.componentkit.orderitemcard.ui.action.a.f81410a[cardActionButtonType.ordinal()];
                z = true;
                if (i7 == 1) {
                    textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                } else if (i7 == 2) {
                    textColor = TextColor.COLOR_PRIMARY;
                } else {
                    if (i7 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    textColor = TextColor.COLOR_POSITIVE;
                }
            } else {
                z = true;
                textColor = TextColor.TEXT_COLOR_BUTTON_DISABLED;
            }
            qVar2 = nVar;
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 0, 0, 8152);
            n1.a(i0Var, n2.s(qVar2, 4.0f));
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar.b;
            if (bVar2 == null) {
                i0Var.j0(-1680304893);
            } else {
                i0Var.j0(-1680304892);
                String str2 = bVar.f81365a;
                if (z2) {
                    int i8 = in.swiggy.dls.componentkit.orderitemcard.ui.action.a.f81410a[cardActionButtonType.ordinal()];
                    if (i8 == 1) {
                        iconColor = IconColor.TEXT_COLOR_BUTTON_PRIMARY;
                    } else if (i8 == 2) {
                        iconColor = IconColor.COLOR_PRIMARY;
                    } else {
                        if (i8 != 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        iconColor = IconColor.COLOR_POSITIVE;
                    }
                } else {
                    iconColor = IconColor.TEXT_COLOR_BUTTON_DISABLED;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, str2, null, iconColor, false, i0Var, 0, 20);
            }
            i0Var.s(false);
            i0Var.s(true);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.text.info.widget.compose.b(qVar2, bVar, haptic2, i2);
        }
    }

    public static final void c(String str, androidx.compose.ui.graphics.painter.c cVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1192575920);
        int i3 = i2 | (i0Var.i(cVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean zI = ((i3 & 896) == 256) | i0Var.i(view);
            Object objU = i0Var.U();
            int i4 = 3;
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(i4, view, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(in.swiggy.android.network.interceptors.v.v(qVarE, (Function0) objU), 16.0f, 12.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, androidx.compose.ui.node.f.f7794d, 1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            i0Var = i0Var;
            androidx.compose.ui.q qVarO = n2.o(nVar, 16.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVar, str, qVarO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.g0(), 5), i0Var, ((i3 >> 3) & 14) | 440, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(str, cVar, function0, i2, 15);
        }
    }

    public static final void d(boolean z, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1494973405);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.a((i3 & 14) | 384 | (i3 & 112), i0Var, function0, z, false);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.poac_empty_state, i0Var, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.post_order_no_saved_address), androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 25.0f, 1, nVar).then(new b1(androidx.compose.ui.b.n)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 120);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.post_order_no_saved_address_message);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jF = wVar.f();
            i0Var.j0(1076531830);
            in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(strA, androidx.compose.foundation.layout.k.o(nVar, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, 36.0f, 2), jF, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(g0Var.f44743l, i0Var), false, i0Var, 48, 0, 196088);
            i0Var = i0Var;
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.add_new_address);
            boolean z2 = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(20, function1);
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.a.b(0, i0Var, androidx.compose.foundation.p.k(nVar, false, null, null, null, (Function0) objU, 15), strA2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(z, function0, function1, i2, 2);
        }
    }

    public static final void e(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2113955926);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = Executors.newSingleThreadExecutor();
                i0Var.t0(objU);
            }
            ExecutorService executorService = (ExecutorService) objU;
            boolean zI = i0Var.i(executorService);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.a0(executorService, 18);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.e(executorService, (Function1) objU2, i0Var);
            androidx.compose.runtime.j.a(androidx.compose.foundation.text.s.f5033a.a(executorService), fVar, i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s0(fVar, i2, 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x0151  */
    /* JADX WARN: Code duplicated, block: B:104:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x016f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0175  */
    /* JADX WARN: Code duplicated, block: B:108:0x0177  */
    /* JADX WARN: Code duplicated, block: B:111:0x0189  */
    /* JADX WARN: Code duplicated, block: B:117:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:122:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8 A[PHI: r6 r9
  0x00d8: PHI (r6v10 kotlin.jvm.functions.Function2) = (r6v5 kotlin.jvm.functions.Function2), (r6v2 kotlin.jvm.functions.Function2) binds: [B:83:0x00e6, B:76:0x00d5] A[DONT_GENERATE, DONT_INLINE]
  0x00d8: PHI (r9v21 androidx.compose.foundation.layout.a2) = (r9v5 androidx.compose.foundation.layout.a2), (r9v3 androidx.compose.foundation.layout.a2) binds: [B:83:0x00e6, B:76:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0130 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0132  */
    public static final void f(List list, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.q qVar, d0 d0Var, Function2 function2, a2 a2Var, Set set, androidx.compose.runtime.m mVar, int i2, int i3) {
        in.swiggy.android.widget.compose.factory.a aVar2;
        Function2 function3;
        int i4;
        a2 a2VarA;
        int i5;
        int i6;
        Set set2;
        int i7;
        boolean z;
        Function2 function4;
        a2 a2Var2;
        Set set3;
        y1 y1VarW;
        Set set4;
        Function2 function5;
        Object objU;
        w0 w0Var;
        Object objU2;
        in.swiggy.android.widget.slot.list.compose.a aVar3;
        Object objU3;
        androidx.compose.ui.layout.a0 a0Var;
        boolean zG;
        Object objU4;
        boolean zI;
        Object objU5;
        boolean zG2;
        Object objU6;
        ArrayList arrayList;
        list.getClass();
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-857792658);
        int i8 = (i2 & 6) == 0 ? (i0Var.i(list) ? 4 : 2) | i2 : i2;
        int i9 = 16;
        if ((i2 & 48) == 0) {
            aVar2 = aVar;
            i8 |= i0Var.i(aVar2) ? 32 : 16;
        } else {
            aVar2 = aVar;
        }
        if ((i2 & 384) == 0) {
            i8 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i8 |= i0Var.g(d0Var) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                function3 = function2;
                i8 |= i0Var.i(function3) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 != 0) {
                if ((196608 & i2) == 0) {
                    a2VarA = a2Var;
                    if (i0Var.g(a2VarA)) {
                        i5 = 131072;
                    } else {
                        i5 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i8 |= i5;
                }
                i6 = i3 & 64;
                if (i6 != 0) {
                    if ((1572864 & i2) == 0) {
                        set2 = set;
                        if (i0Var.i(set2)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i8 |= i7;
                    }
                    if ((599187 & i8) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i8 & 1, z)) {
                        i0Var.e0();
                        if ((i2 & 1) != 0 || i0Var.F()) {
                            if (i10 != 0) {
                                function3 = null;
                            }
                            if (i4 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            }
                            if (i6 != 0) {
                                set4 = EmptySet.f87282a;
                                function5 = function3;
                            }
                            a2 a2Var3 = a2VarA;
                            i0Var.t();
                            objU = i0Var.U();
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (objU == w0Var) {
                                objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                                i0Var.t0(objU);
                            }
                            in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) objU;
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                                i0Var.t0(objU2);
                            }
                            aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                            objU3 = i0Var.U();
                            if (objU3 == w0Var) {
                                objU3 = new androidx.compose.ui.layout.a0();
                                i0Var.t0(objU3);
                            }
                            a0Var = (androidx.compose.ui.layout.a0) objU3;
                            zG = i0Var.g(a0Var);
                            objU4 = i0Var.U();
                            if (zG || objU4 == w0Var) {
                                objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                                i0Var.t0(objU4);
                            }
                            in.swiggy.android.widget.compose.kit.v vVar = (in.swiggy.android.widget.compose.kit.v) objU4;
                            zI = i0Var.i(aVar3) | i0Var.i(list);
                            objU5 = i0Var.U();
                            if (zI || objU5 == w0Var) {
                                objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                                i0Var.t0(objU5);
                            }
                            androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                            zG2 = i0Var.g(list) | i0Var.g(set4);
                            objU6 = i0Var.U();
                            if (zG2 || objU6 == w0Var) {
                                if (set4.isEmpty()) {
                                    objU6 = list;
                                } else {
                                    arrayList = new ArrayList();
                                    for (Object obj : list) {
                                        if (!set4.contains(((h0) obj).f69896i)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    objU6 = arrayList;
                                }
                                i0Var.t0(objU6);
                            }
                            e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var3, (List) objU6, function5, aVar3, aVar2, vVar, k0Var), i0Var), i0Var, 6);
                            set3 = set4;
                            a2Var2 = a2Var3;
                            function4 = function5;
                        } else {
                            i0Var.c0();
                        }
                        function5 = function3;
                        set4 = set2;
                        a2 a2Var4 = a2VarA;
                        i0Var.t();
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                            i0Var.t0(objU);
                        }
                        in.swiggy.android.widget.compose.kit.k0 k0Var2 = (in.swiggy.android.widget.compose.kit.k0) objU;
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                            i0Var.t0(objU2);
                        }
                        aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = new androidx.compose.ui.layout.a0();
                            i0Var.t0(objU3);
                        }
                        a0Var = (androidx.compose.ui.layout.a0) objU3;
                        zG = i0Var.g(a0Var);
                        objU4 = i0Var.U();
                        if (zG) {
                            objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                            i0Var.t0(objU4);
                        }
                        in.swiggy.android.widget.compose.kit.v vVar2 = (in.swiggy.android.widget.compose.kit.v) objU4;
                        zI = i0Var.i(aVar3) | i0Var.i(list);
                        objU5 = i0Var.U();
                        if (zI) {
                            objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                            i0Var.t0(objU5);
                        }
                        androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                        zG2 = i0Var.g(list) | i0Var.g(set4);
                        objU6 = i0Var.U();
                        if (zG2) {
                            if (set4.isEmpty()) {
                                objU6 = list;
                            } else {
                                arrayList = new ArrayList();
                                while (r4.hasNext()) {
                                    if (!set4.contains(((h0) obj).f69896i)) {
                                        arrayList.add(obj);
                                    }
                                }
                                objU6 = arrayList;
                            }
                            i0Var.t0(objU6);
                        } else {
                            if (set4.isEmpty()) {
                                objU6 = list;
                            } else {
                                arrayList = new ArrayList();
                                while (r4.hasNext()) {
                                    if (!set4.contains(((h0) obj).f69896i)) {
                                        arrayList.add(obj);
                                    }
                                }
                                objU6 = arrayList;
                            }
                            i0Var.t0(objU6);
                        }
                        e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var4, (List) objU6, function5, aVar3, aVar2, vVar2, k0Var2), i0Var), i0Var, 6);
                        set3 = set4;
                        a2Var2 = a2Var4;
                        function4 = function5;
                    } else {
                        i0Var.c0();
                        function4 = function3;
                        a2Var2 = a2VarA;
                        set3 = set2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
                    }
                }
                i8 |= 1572864;
                set2 = set;
                if ((599187 & i8) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i8 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            function3 = null;
                        }
                        if (i4 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if (i6 != 0) {
                            set4 = EmptySet.f87282a;
                            function5 = function3;
                        } else {
                            function5 = function3;
                            set4 = set2;
                        }
                    } else {
                        if (i10 != 0) {
                            function3 = null;
                        }
                        if (i4 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if (i6 != 0) {
                            set4 = EmptySet.f87282a;
                            function5 = function3;
                        } else {
                            function5 = function3;
                            set4 = set2;
                        }
                    }
                    a2 a2Var5 = a2VarA;
                    i0Var.t();
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.widget.compose.kit.k0 k0Var3 = (in.swiggy.android.widget.compose.kit.k0) objU;
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                        i0Var.t0(objU2);
                    }
                    aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new androidx.compose.ui.layout.a0();
                        i0Var.t0(objU3);
                    }
                    a0Var = (androidx.compose.ui.layout.a0) objU3;
                    zG = i0Var.g(a0Var);
                    objU4 = i0Var.U();
                    if (zG) {
                        objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                        i0Var.t0(objU4);
                    }
                    in.swiggy.android.widget.compose.kit.v vVar3 = (in.swiggy.android.widget.compose.kit.v) objU4;
                    zI = i0Var.i(aVar3) | i0Var.i(list);
                    objU5 = i0Var.U();
                    if (zI) {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                        i0Var.t0(objU5);
                    }
                    androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                    zG2 = i0Var.g(list) | i0Var.g(set4);
                    objU6 = i0Var.U();
                    if (zG2) {
                        if (set4.isEmpty()) {
                            objU6 = list;
                        } else {
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (!set4.contains(((h0) obj).f69896i)) {
                                    arrayList.add(obj);
                                }
                            }
                            objU6 = arrayList;
                        }
                        i0Var.t0(objU6);
                    } else {
                        if (set4.isEmpty()) {
                            objU6 = list;
                        } else {
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (!set4.contains(((h0) obj).f69896i)) {
                                    arrayList.add(obj);
                                }
                            }
                            objU6 = arrayList;
                        }
                        i0Var.t0(objU6);
                    }
                    e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var5, (List) objU6, function5, aVar3, aVar2, vVar3, k0Var3), i0Var), i0Var, 6);
                    set3 = set4;
                    a2Var2 = a2Var5;
                    function4 = function5;
                } else {
                    i0Var.c0();
                    function4 = function3;
                    a2Var2 = a2VarA;
                    set3 = set2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
                }
            }
            i8 |= 196608;
            a2VarA = a2Var;
            i6 = i3 & 64;
            if (i6 != 0) {
                if ((1572864 & i2) == 0) {
                    set2 = set;
                    if (i0Var.i(set2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i8 |= i7;
                }
                if ((599187 & i8) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i8 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            function3 = null;
                        }
                        if (i4 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if (i6 != 0) {
                            set4 = EmptySet.f87282a;
                            function5 = function3;
                        } else {
                            function5 = function3;
                            set4 = set2;
                        }
                    } else {
                        if (i10 != 0) {
                            function3 = null;
                        }
                        if (i4 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if (i6 != 0) {
                            set4 = EmptySet.f87282a;
                            function5 = function3;
                        } else {
                            function5 = function3;
                            set4 = set2;
                        }
                    }
                    a2 a2Var6 = a2VarA;
                    i0Var.t();
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.widget.compose.kit.k0 k0Var4 = (in.swiggy.android.widget.compose.kit.k0) objU;
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                        i0Var.t0(objU2);
                    }
                    aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new androidx.compose.ui.layout.a0();
                        i0Var.t0(objU3);
                    }
                    a0Var = (androidx.compose.ui.layout.a0) objU3;
                    zG = i0Var.g(a0Var);
                    objU4 = i0Var.U();
                    if (zG) {
                        objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                        i0Var.t0(objU4);
                    }
                    in.swiggy.android.widget.compose.kit.v vVar4 = (in.swiggy.android.widget.compose.kit.v) objU4;
                    zI = i0Var.i(aVar3) | i0Var.i(list);
                    objU5 = i0Var.U();
                    if (zI) {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                        i0Var.t0(objU5);
                    }
                    androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                    zG2 = i0Var.g(list) | i0Var.g(set4);
                    objU6 = i0Var.U();
                    if (zG2) {
                        if (set4.isEmpty()) {
                            objU6 = list;
                        } else {
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (!set4.contains(((h0) obj).f69896i)) {
                                    arrayList.add(obj);
                                }
                            }
                            objU6 = arrayList;
                        }
                        i0Var.t0(objU6);
                    } else {
                        if (set4.isEmpty()) {
                            objU6 = list;
                        } else {
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (!set4.contains(((h0) obj).f69896i)) {
                                    arrayList.add(obj);
                                }
                            }
                            objU6 = arrayList;
                        }
                        i0Var.t0(objU6);
                    }
                    e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var6, (List) objU6, function5, aVar3, aVar2, vVar4, k0Var4), i0Var), i0Var, 6);
                    set3 = set4;
                    a2Var2 = a2Var6;
                    function4 = function5;
                } else {
                    i0Var.c0();
                    function4 = function3;
                    a2Var2 = a2VarA;
                    set3 = set2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
                }
            }
            i8 |= 1572864;
            set2 = set;
            if ((599187 & i8) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i8 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if (i6 != 0) {
                        set4 = EmptySet.f87282a;
                        function5 = function3;
                    } else {
                        function5 = function3;
                        set4 = set2;
                    }
                } else {
                    if (i10 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if (i6 != 0) {
                        set4 = EmptySet.f87282a;
                        function5 = function3;
                    } else {
                        function5 = function3;
                        set4 = set2;
                    }
                }
                a2 a2Var7 = a2VarA;
                i0Var.t();
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                    i0Var.t0(objU);
                }
                in.swiggy.android.widget.compose.kit.k0 k0Var5 = (in.swiggy.android.widget.compose.kit.k0) objU;
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                    i0Var.t0(objU2);
                }
                aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new androidx.compose.ui.layout.a0();
                    i0Var.t0(objU3);
                }
                a0Var = (androidx.compose.ui.layout.a0) objU3;
                zG = i0Var.g(a0Var);
                objU4 = i0Var.U();
                if (zG) {
                    objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                    i0Var.t0(objU4);
                }
                in.swiggy.android.widget.compose.kit.v vVar5 = (in.swiggy.android.widget.compose.kit.v) objU4;
                zI = i0Var.i(aVar3) | i0Var.i(list);
                objU5 = i0Var.U();
                if (zI) {
                    objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                    i0Var.t0(objU5);
                }
                androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                zG2 = i0Var.g(list) | i0Var.g(set4);
                objU6 = i0Var.U();
                if (zG2) {
                    if (set4.isEmpty()) {
                        objU6 = list;
                    } else {
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!set4.contains(((h0) obj).f69896i)) {
                                arrayList.add(obj);
                            }
                        }
                        objU6 = arrayList;
                    }
                    i0Var.t0(objU6);
                } else {
                    if (set4.isEmpty()) {
                        objU6 = list;
                    } else {
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!set4.contains(((h0) obj).f69896i)) {
                                arrayList.add(obj);
                            }
                        }
                        objU6 = arrayList;
                    }
                    i0Var.t0(objU6);
                }
                e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var7, (List) objU6, function5, aVar3, aVar2, vVar5, k0Var5), i0Var), i0Var, 6);
                set3 = set4;
                a2Var2 = a2Var7;
                function4 = function5;
            } else {
                i0Var.c0();
                function4 = function3;
                a2Var2 = a2VarA;
                set3 = set2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
            }
        }
        i8 |= 24576;
        function3 = function2;
        i4 = i3 & 32;
        if (i4 != 0) {
            if ((196608 & i2) == 0) {
                a2VarA = a2Var;
                if (i0Var.g(a2VarA)) {
                    i5 = 131072;
                } else {
                    i5 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i8 |= i5;
            }
            i6 = i3 & 64;
            if (i6 != 0) {
                if ((1572864 & i2) == 0) {
                    set2 = set;
                    if (i0Var.i(set2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i8 |= i7;
                }
                if ((599187 & i8) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i8 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            function3 = null;
                        }
                        if (i4 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if (i6 != 0) {
                            set4 = EmptySet.f87282a;
                            function5 = function3;
                        } else {
                            function5 = function3;
                            set4 = set2;
                        }
                    } else {
                        if (i10 != 0) {
                            function3 = null;
                        }
                        if (i4 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if (i6 != 0) {
                            set4 = EmptySet.f87282a;
                            function5 = function3;
                        } else {
                            function5 = function3;
                            set4 = set2;
                        }
                    }
                    a2 a2Var8 = a2VarA;
                    i0Var.t();
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.widget.compose.kit.k0 k0Var6 = (in.swiggy.android.widget.compose.kit.k0) objU;
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                        i0Var.t0(objU2);
                    }
                    aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new androidx.compose.ui.layout.a0();
                        i0Var.t0(objU3);
                    }
                    a0Var = (androidx.compose.ui.layout.a0) objU3;
                    zG = i0Var.g(a0Var);
                    objU4 = i0Var.U();
                    if (zG) {
                        objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                        i0Var.t0(objU4);
                    }
                    in.swiggy.android.widget.compose.kit.v vVar6 = (in.swiggy.android.widget.compose.kit.v) objU4;
                    zI = i0Var.i(aVar3) | i0Var.i(list);
                    objU5 = i0Var.U();
                    if (zI) {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                        i0Var.t0(objU5);
                    }
                    androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                    zG2 = i0Var.g(list) | i0Var.g(set4);
                    objU6 = i0Var.U();
                    if (zG2) {
                        if (set4.isEmpty()) {
                            objU6 = list;
                        } else {
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (!set4.contains(((h0) obj).f69896i)) {
                                    arrayList.add(obj);
                                }
                            }
                            objU6 = arrayList;
                        }
                        i0Var.t0(objU6);
                    } else {
                        if (set4.isEmpty()) {
                            objU6 = list;
                        } else {
                            arrayList = new ArrayList();
                            while (r4.hasNext()) {
                                if (!set4.contains(((h0) obj).f69896i)) {
                                    arrayList.add(obj);
                                }
                            }
                            objU6 = arrayList;
                        }
                        i0Var.t0(objU6);
                    }
                    e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var8, (List) objU6, function5, aVar3, aVar2, vVar6, k0Var6), i0Var), i0Var, 6);
                    set3 = set4;
                    a2Var2 = a2Var8;
                    function4 = function5;
                } else {
                    i0Var.c0();
                    function4 = function3;
                    a2Var2 = a2VarA;
                    set3 = set2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
                }
            }
            i8 |= 1572864;
            set2 = set;
            if ((599187 & i8) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i8 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if (i6 != 0) {
                        set4 = EmptySet.f87282a;
                        function5 = function3;
                    } else {
                        function5 = function3;
                        set4 = set2;
                    }
                } else {
                    if (i10 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if (i6 != 0) {
                        set4 = EmptySet.f87282a;
                        function5 = function3;
                    } else {
                        function5 = function3;
                        set4 = set2;
                    }
                }
                a2 a2Var9 = a2VarA;
                i0Var.t();
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                    i0Var.t0(objU);
                }
                in.swiggy.android.widget.compose.kit.k0 k0Var7 = (in.swiggy.android.widget.compose.kit.k0) objU;
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                    i0Var.t0(objU2);
                }
                aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new androidx.compose.ui.layout.a0();
                    i0Var.t0(objU3);
                }
                a0Var = (androidx.compose.ui.layout.a0) objU3;
                zG = i0Var.g(a0Var);
                objU4 = i0Var.U();
                if (zG) {
                    objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                    i0Var.t0(objU4);
                }
                in.swiggy.android.widget.compose.kit.v vVar7 = (in.swiggy.android.widget.compose.kit.v) objU4;
                zI = i0Var.i(aVar3) | i0Var.i(list);
                objU5 = i0Var.U();
                if (zI) {
                    objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                    i0Var.t0(objU5);
                }
                androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                zG2 = i0Var.g(list) | i0Var.g(set4);
                objU6 = i0Var.U();
                if (zG2) {
                    if (set4.isEmpty()) {
                        objU6 = list;
                    } else {
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!set4.contains(((h0) obj).f69896i)) {
                                arrayList.add(obj);
                            }
                        }
                        objU6 = arrayList;
                    }
                    i0Var.t0(objU6);
                } else {
                    if (set4.isEmpty()) {
                        objU6 = list;
                    } else {
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!set4.contains(((h0) obj).f69896i)) {
                                arrayList.add(obj);
                            }
                        }
                        objU6 = arrayList;
                    }
                    i0Var.t0(objU6);
                }
                e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var9, (List) objU6, function5, aVar3, aVar2, vVar7, k0Var7), i0Var), i0Var, 6);
                set3 = set4;
                a2Var2 = a2Var9;
                function4 = function5;
            } else {
                i0Var.c0();
                function4 = function3;
                a2Var2 = a2VarA;
                set3 = set2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
            }
        }
        i8 |= 196608;
        a2VarA = a2Var;
        i6 = i3 & 64;
        if (i6 != 0) {
            if ((1572864 & i2) == 0) {
                set2 = set;
                if (i0Var.i(set2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i8 |= i7;
            }
            if ((599187 & i8) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i8 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if (i6 != 0) {
                        set4 = EmptySet.f87282a;
                        function5 = function3;
                    } else {
                        function5 = function3;
                        set4 = set2;
                    }
                } else {
                    if (i10 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if (i6 != 0) {
                        set4 = EmptySet.f87282a;
                        function5 = function3;
                    } else {
                        function5 = function3;
                        set4 = set2;
                    }
                }
                a2 a2Var10 = a2VarA;
                i0Var.t();
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                    i0Var.t0(objU);
                }
                in.swiggy.android.widget.compose.kit.k0 k0Var8 = (in.swiggy.android.widget.compose.kit.k0) objU;
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                    i0Var.t0(objU2);
                }
                aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new androidx.compose.ui.layout.a0();
                    i0Var.t0(objU3);
                }
                a0Var = (androidx.compose.ui.layout.a0) objU3;
                zG = i0Var.g(a0Var);
                objU4 = i0Var.U();
                if (zG) {
                    objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                    i0Var.t0(objU4);
                }
                in.swiggy.android.widget.compose.kit.v vVar8 = (in.swiggy.android.widget.compose.kit.v) objU4;
                zI = i0Var.i(aVar3) | i0Var.i(list);
                objU5 = i0Var.U();
                if (zI) {
                    objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                    i0Var.t0(objU5);
                }
                androidx.compose.runtime.j.k((Function0) objU5, i0Var);
                zG2 = i0Var.g(list) | i0Var.g(set4);
                objU6 = i0Var.U();
                if (zG2) {
                    if (set4.isEmpty()) {
                        objU6 = list;
                    } else {
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!set4.contains(((h0) obj).f69896i)) {
                                arrayList.add(obj);
                            }
                        }
                        objU6 = arrayList;
                    }
                    i0Var.t0(objU6);
                } else {
                    if (set4.isEmpty()) {
                        objU6 = list;
                    } else {
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!set4.contains(((h0) obj).f69896i)) {
                                arrayList.add(obj);
                            }
                        }
                        objU6 = arrayList;
                    }
                    i0Var.t0(objU6);
                }
                e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var10, (List) objU6, function5, aVar3, aVar2, vVar8, k0Var8), i0Var), i0Var, 6);
                set3 = set4;
                a2Var2 = a2Var10;
                function4 = function5;
            } else {
                i0Var.c0();
                function4 = function3;
                a2Var2 = a2VarA;
                set3 = set2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
            }
        }
        i8 |= 1572864;
        set2 = set;
        if ((599187 & i8) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i8 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    function3 = null;
                }
                if (i4 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                }
                if (i6 != 0) {
                    set4 = EmptySet.f87282a;
                    function5 = function3;
                } else {
                    function5 = function3;
                    set4 = set2;
                }
            } else {
                if (i10 != 0) {
                    function3 = null;
                }
                if (i4 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                }
                if (i6 != 0) {
                    set4 = EmptySet.f87282a;
                    function5 = function3;
                } else {
                    function5 = function3;
                    set4 = set2;
                }
            }
            a2 a2Var11 = a2VarA;
            i0Var.t();
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.k0 k0Var9 = (in.swiggy.android.widget.compose.kit.k0) objU;
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.slot.list.compose.a();
                i0Var.t0(objU2);
            }
            aVar3 = (in.swiggy.android.widget.slot.list.compose.a) objU2;
            objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new androidx.compose.ui.layout.a0();
                i0Var.t0(objU3);
            }
            a0Var = (androidx.compose.ui.layout.a0) objU3;
            zG = i0Var.g(a0Var);
            objU4 = i0Var.U();
            if (zG) {
                objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                i0Var.t0(objU4);
            } else {
                objU4 = new in.swiggy.android.widget.compose.kit.v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var, 3);
                i0Var.t0(objU4);
            }
            in.swiggy.android.widget.compose.kit.v vVar9 = (in.swiggy.android.widget.compose.kit.v) objU4;
            zI = i0Var.i(aVar3) | i0Var.i(list);
            objU5 = i0Var.U();
            if (zI) {
                objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                i0Var.t0(objU5);
            } else {
                objU5 = new in.swiggy.android.widget.menu.filter.badge.compose.b(i9, aVar3, list);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.k((Function0) objU5, i0Var);
            zG2 = i0Var.g(list) | i0Var.g(set4);
            objU6 = i0Var.U();
            if (zG2) {
                if (set4.isEmpty()) {
                    objU6 = list;
                } else {
                    arrayList = new ArrayList();
                    while (r4.hasNext()) {
                        if (!set4.contains(((h0) obj).f69896i)) {
                            arrayList.add(obj);
                        }
                    }
                    objU6 = arrayList;
                }
                i0Var.t0(objU6);
            } else {
                if (set4.isEmpty()) {
                    objU6 = list;
                } else {
                    arrayList = new ArrayList();
                    while (r4.hasNext()) {
                        if (!set4.contains(((h0) obj).f69896i)) {
                            arrayList.add(obj);
                        }
                    }
                    objU6 = arrayList;
                }
                i0Var.t0(objU6);
            }
            e(androidx.compose.runtime.internal.g.d(194654606, new in.swiggy.address.formV2.ui.u(qVar, a0Var, d0Var, a2Var11, (List) objU6, function5, aVar3, aVar2, vVar9, k0Var9), i0Var), i0Var, 6);
            set3 = set4;
            a2Var2 = a2Var11;
            function4 = function5;
        } else {
            i0Var.c0();
            function4 = function3;
            a2Var2 = a2VarA;
            set3 = set2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n0(list, aVar, qVar, d0Var, function4, a2Var2, set3, i2, i3);
        }
    }

    public static List g(String str) {
        str.getClass();
        EmptyList emptyList = EmptyList.f87280a;
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            processExec.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            ArrayList arrayListR = com.facebook.appevents.cloudbridge.c.R(bufferedReader);
            bufferedReader.close();
            return arrayListR;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }

    public static List h(String[] strArr) {
        List listR = EmptyList.f87280a;
        try {
            Process processExec = Runtime.getRuntime().exec(strArr);
            processExec.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            listR = com.facebook.appevents.cloudbridge.c.R(bufferedReader);
            bufferedReader.close();
            return listR;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return listR;
        }
    }

    public static com.moengage.pushbase.model.action.a[] i(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        com.google.android.gms.measurement.internal.w wVar = new com.google.android.gms.measurement.internal.w(22);
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            jSONObject.getClass();
            com.moengage.pushbase.model.action.a aVarG = wVar.g(jSONObject);
            if (aVarG != null) {
                arrayList.add(aVarG);
            }
        }
        return (com.moengage.pushbase.model.action.a[]) arrayList.toArray(new com.moengage.pushbase.model.action.a[0]);
    }

    public static final androidx.compose.ui.q j(androidx.compose.ui.q qVar, float f2) {
        return f2 == 1.0f ? qVar : androidx.compose.ui.graphics.i0.j(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 520187);
    }

    public static androidx.browser.customtabs.d k(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONArray jSONArray;
        boolean zOptBoolean = Build.VERSION.SDK_INT <= 29 ? jSONObject.optBoolean("autoStart", false) : false;
        String string = jSONObject.getString("type");
        string.getClass();
        com.moengage.richnotification.internal.models.i iVarN = N(jSONObject);
        List listX = (!jSONObject.has("actionButton") || (jSONArray = jSONObject.getJSONArray("actionButton")) == null || jSONArray.length() == 0) ? EmptyList.f87280a : X(jSONArray, jSONObject2);
        return new androidx.browser.customtabs.d(string, iVarN, listX, m(jSONObject, jSONObject2), zOptBoolean);
    }

    public static com.moengage.richnotification.internal.models.n l(String str, JSONObject jSONObject) throws JSONException {
        com.google.common.base.k kVar;
        com.moengage.pushbase.model.action.a[] aVarArrI;
        com.google.common.base.k kVar2;
        int i2 = jSONObject.getInt("id");
        String string = (str.equals("timer") || str.equals("progressbar")) ? "" : jSONObject.getString(FirebaseAnalytics.Param.CONTENT);
        string.getClass();
        if (jSONObject.has(ComposeSessionReplayConstants.CSS.STYLE)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(ComposeSessionReplayConstants.CSS.STYLE);
            jSONObject2.getClass();
            if (str.equals("timer")) {
                kVar2 = new com.moengage.richnotification.internal.models.c(jSONObject2.getString("color"));
            } else {
                String string2 = jSONObject2.getString("bgColor");
                string2.getClass();
                kVar2 = new com.google.common.base.k(string2, 1);
            }
            kVar = kVar2;
        } else {
            kVar = null;
        }
        if (jSONObject.has("actions")) {
            JSONArray jSONArray = jSONObject.getJSONArray("actions");
            jSONArray.getClass();
            aVarArrI = i(jSONArray);
        } else {
            aVarArrI = new com.moengage.pushbase.model.action.a[0];
        }
        return new com.moengage.richnotification.internal.models.n(str, i2, string, kVar, aVarArrI, jSONObject.has("iat") ? new com.moengage.campaigns.core.model.c(jSONObject.getString("iat")) : null);
    }

    public static ArrayList m(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        com.moengage.pushbase.model.action.a[] aVarArrI;
        if (!jSONObject.has("cards")) {
            return CollectionsKt.G0(EmptyList.f87280a);
        }
        JSONArray jSONArray = jSONObject.getJSONArray("cards");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
            jSONObject3.getClass();
            int i3 = jSONObject3.getInt("id");
            JSONArray jSONArray2 = jSONObject3.getJSONArray("widgets");
            jSONArray2.getClass();
            ArrayList arrayListX = X(jSONArray2, jSONObject2);
            String string = jSONObject3.getString("type");
            string.getClass();
            if (jSONObject3.has("actions")) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray("actions");
                jSONArray3.getClass();
                aVarArrI = i(jSONArray3);
            } else {
                aVarArrI = new com.moengage.pushbase.model.action.a[0];
            }
            arrayList.add(new com.moengage.richnotification.internal.models.a(i3, arrayListX, string, aVarArrI));
        }
        return arrayList;
    }

    public static int n(Context context, String str, int i2, int i3, String str2) {
        int iNoteProxyOpNoThrow;
        if (context.checkPermission(str, i2, i3) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (str2 == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(i3);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        str2 = packagesForUid[0];
                    }
                }
                int iMyUid = Process.myUid();
                String packageName = context.getPackageName();
                if (iMyUid == i3 && Objects.equals(packageName, str2) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), str2);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, i3, u0.b(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, str2);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static int o(Context context, String str) {
        return n(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }

    public static in.swiggy.android.appscanner.c p(PackageManager packageManager) {
        packageManager.getClass();
        return new in.swiggy.android.appscanner.c(packageManager);
    }

    public static String q(androidx.camera.camera2.internal.compat.r rVar, Integer num, List list) {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) rVar.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) rVar.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    public static final String r(String str, Decoder decoder) {
        decoder.getClass();
        return "Cannot deserialize " + str + " with '" + kotlin.jvm.internal.q.a(decoder.getClass()).f() + "'. This serializer can only be used with SavedStateDecoder. Use 'decodeFromSavedState' instead.";
    }

    public static final String s(String str, Encoder encoder) {
        encoder.getClass();
        return "Cannot serialize " + str + " with '" + kotlin.jvm.internal.q.a(encoder.getClass()).f() + "'. This serializer can only be used with SavedStateEncoder. Use 'encodeToSavedState' instead.";
    }

    public static in.swiggy.dls.do_component_kit.view.recyclerview.a t(AutoscrollConfig autoscrollConfig) {
        int durationInSec = autoscrollConfig != null ? autoscrollConfig.getDurationInSec() : 0;
        int resetDurationInSec = autoscrollConfig != null ? autoscrollConfig.getResetDurationInSec() : 0;
        if (durationInSec <= 0 || resetDurationInSec < 0) {
            return null;
        }
        return new in.swiggy.dls.do_component_kit.view.recyclerview.a(((long) durationInSec) * 1000, ((long) resetDurationInSec) * 1000);
    }

    public static androidx.profileinstaller.a u(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        String string;
        io.ktor.client.plugins.api.c eVar;
        JSONObject jSONObject3;
        String string2;
        androidx.browser.customtabs.d fVar;
        String string3 = jSONObject.getString("displayName");
        string3.getClass();
        String strOptString = jSONObject.optString(EntityTileTextContainer.TITLE, "");
        strOptString.getClass();
        String strOptString2 = jSONObject.optString(Constants.SessionReplay.OFFLINE_KEY_BODY, "");
        strOptString2.getClass();
        String strOptString3 = jSONObject.optString(in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, "");
        strOptString3.getClass();
        com.moengage.pushbase.model.e eVar2 = new com.moengage.pushbase.model.e(strOptString, strOptString2, strOptString3, 1);
        JSONArray jSONArray = jSONObject.getJSONArray("defaultActions");
        jSONArray.getClass();
        com.moengage.pushbase.model.action.a[] aVarArrI = i(jSONArray);
        if (!jSONObject.has("collapsed") || (string = (jSONObject2 = jSONObject.getJSONObject("collapsed")).getString("type")) == null) {
            eVar = null;
        } else if (string.equals("imageBannerText") || string.equals("imageBanner")) {
            String string4 = jSONObject2.getString("type");
            string4.getClass();
            eVar = new com.moengage.richnotification.internal.models.e(new io.ktor.client.plugins.api.c(string4, N(jSONObject2), m(jSONObject2, jSONObject)), jSONObject2.optBoolean("showHeader", false));
        } else {
            String string5 = jSONObject2.getString("type");
            string5.getClass();
            eVar = new io.ktor.client.plugins.api.c(string5, N(jSONObject2), m(jSONObject2, jSONObject));
        }
        if (jSONObject.has("expanded") && (string2 = (jSONObject3 = jSONObject.getJSONObject("expanded")).getString("type")) != null) {
            fVar = (string2.equals("imageBannerText") || string2.equals("imageBanner")) ? new com.moengage.richnotification.internal.models.f(k(jSONObject3, jSONObject), jSONObject3.optBoolean("showHeader", false)) : k(jSONObject3, jSONObject);
        } else {
            fVar = null;
        }
        String strOptString4 = jSONObject.getJSONObject("android").optString("indicatorColor", "lightGrey");
        strOptString4.getClass();
        boolean z = jSONObject.getJSONObject("android").getBoolean("showLargeIcon");
        com.moengage.richnotification.internal.models.g gVar = !jSONObject.has("appNameColor") ? new com.moengage.richnotification.internal.models.g((String) null, 0) : new com.moengage.richnotification.internal.models.g(jSONObject.getString("appNameColor"), 0);
        io.ktor.client.plugins.api.c cVar = eVar;
        String strOptString5 = jSONObject.optString("dismissCta", "Dismiss");
        strOptString5.getClass();
        return new androidx.profileinstaller.a(string3, eVar2, aVarArrI, cVar, fVar, strOptString4, z, gVar, new androidx.camera.camera2.internal.compat.workaround.b(strOptString5, 4));
    }

    public static in.swiggy.dls.common_component_kit.view.dotIndicator.model.f v(int i2, GridScrollDotIndicator gridScrollDotIndicator, boolean z, androidx.compose.foundation.lazy.b0 b0Var) {
        if (gridScrollDotIndicator == null || i2 < 2) {
            return null;
        }
        int windowSize = gridScrollDotIndicator.getWindowSize();
        float dotSpacing = gridScrollDotIndicator.getDotSpacing();
        Boolean boolValueOf = Boolean.valueOf(gridScrollDotIndicator.getShowCount());
        int i3 = 56;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(((Number) b0Var.invoke(gridScrollDotIndicator.getActiveColor())).intValue(), gridScrollDotIndicator.getActiveHeight(), 1.0f, i3);
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.e eVar2 = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(((Number) b0Var.invoke(gridScrollDotIndicator.getInactiveColor())).intValue(), gridScrollDotIndicator.getInactiveMediumHeight(), z ? 0.15f : 1.0f, i3);
        float inactiveSmallHeight = gridScrollDotIndicator.getInactiveSmallHeight();
        return new in.swiggy.dls.common_component_kit.view.dotIndicator.model.f(i2, windowSize, dotSpacing, boolValueOf, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, eVar, eVar2, new in.swiggy.dls.common_component_kit.view.dotIndicator.model.e(((Number) b0Var.invoke(gridScrollDotIndicator.getInactiveColor())).intValue(), inactiveSmallHeight, z ? 0.15f : 1.0f, i3), false, 2288);
    }

    public static JSONObject w(String str, JSONObject jSONObject) throws JSONException {
        String[] strArr = (String[]) StringsKt__StringsKt.split$default(str, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null).toArray(new String[0]);
        int length = strArr.length;
        for (int i2 = 1; i2 < length; i2++) {
            jSONObject = jSONObject.getJSONObject(strArr[i2]);
        }
        return jSONObject;
    }

    public abstract int x();

    public abstract int y();

    public abstract int z();
}
