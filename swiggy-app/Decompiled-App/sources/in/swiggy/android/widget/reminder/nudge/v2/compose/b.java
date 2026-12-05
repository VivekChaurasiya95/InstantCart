package in.swiggy.android.widget.reminder.nudge.v2.compose;

import android.net.Uri;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.MediaCreativeTypeInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.f;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.model.d;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.CreativePosition;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.MediaCreativeType;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.ReminderWidgetV2DataModel$ViewType;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {
    public final q0 A;
    public final e0 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f76712a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f76714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f76716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f76717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f76718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f76720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f76721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f76722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76723m;
    public final k n;
    public final b2 o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final Lazy s;
    public e t;
    public e u;
    public e v;
    public TextColor w;
    public TextColor x;
    public TextColor y;
    public e z;

    public b(f fVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, AnalyticsData analyticsData, String str, boolean z, String str2, BusinessLine businessLine, String str3, d0 d0Var, j jVar, i iVar, in.swiggy.android.analytics.interfaces.a aVar3, k kVar, b2 b2Var) {
        fVar.getClass();
        str2.getClass();
        businessLine.getClass();
        d0Var.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar3.getClass();
        kVar.getClass();
        b2Var.getClass();
        this.f76712a = fVar;
        this.b = aVar;
        this.f76713c = aVar2;
        this.f76714d = analyticsData;
        this.f76715e = str;
        this.f76716f = z;
        this.f76717g = str2;
        this.f76718h = businessLine;
        this.f76719i = str3;
        this.f76720j = d0Var;
        this.f76721k = jVar;
        this.f76722l = iVar;
        this.f76723m = aVar3;
        this.n = kVar;
        this.o = b2Var;
        this.s = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 11));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(g());
        this.A = q0VarA;
        this.B = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.B;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        CTA ctaA;
        CTA ctaA2;
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.reminder.nudge.v2.compose.kit.a.f76735a)) {
            i(false);
            f fVar = this.f76712a;
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
            String link = null;
            String type = (cVarF == null || (ctaA2 = cVarF.a()) == null) ? null : ctaA2.getType();
            if (type == null) {
                type = "";
            }
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF2 = fVar.f();
            if (cVarF2 != null && (ctaA = cVarF2.a()) != null) {
                link = ctaA.getLink();
            }
            if (link == null) {
                link = "";
            }
            this.o.f69854a.a(new h1(type, link, null, null, null, null, null, null, 252));
        }
    }

    public final in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b g() {
        ExpiryTimerDataModel expiryTimerDataModel;
        MediaCreativeType mediaCreativeType;
        CreativePosition creativePosition;
        ThemeType themeTypeH;
        LabelFont labelFontC;
        DlsFontV2 dlsFontV2B0;
        LabelFont labelFontE;
        DlsFontV2 dlsFontV2B1;
        PaddingInfo paddingInfoA;
        PaddingInfo paddingInfoA2;
        PaddingInfo paddingInfoA3;
        PaddingInfo paddingInfoA4;
        CTA ctaF;
        CTA ctaF2;
        CTA ctaF3;
        CTA ctaF4;
        CTA ctaF5;
        CTA ctaA;
        CTA ctaA2;
        CTA ctaA3;
        CTA ctaA4;
        CTA ctaA5;
        CTA ctaA6;
        f fVar = this.f76712a;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
        CtaMetaInfo meta = (cVarF == null || (ctaA6 = cVarF.a()) == null) ? null : ctaA6.getMeta();
        d dVar = new d(meta != null ? meta.getCtaBgColor() : null, meta != null ? meta.getCtaTextColor() : null, meta != null ? meta.getCtaSubTextColor() : null, meta != null ? meta.getFloating() : null, meta != null ? Boolean.valueOf(meta.getUnderlined()) : null, meta != null ? meta.getCtaBgImage() : null, meta != null ? meta.getCtaImage() : null);
        in.swiggy.dls.common_component_kit.model.c cVar = new in.swiggy.dls.common_component_kit.model.c((cVarF == null || (ctaA5 = cVarF.a()) == null) ? null : ctaA5.getLink(), (cVarF == null || (ctaA4 = cVarF.a()) == null) ? null : ctaA4.getText(), (cVarF == null || (ctaA3 = cVarF.a()) == null) ? null : ctaA3.getType(), dVar, (cVarF == null || (ctaA2 = cVarF.a()) == null) ? null : ctaA2.getSubText(), (cVarF == null || (ctaA = cVarF.a()) == null) ? null : ctaA.getDisabledText());
        in.swiggy.dls.common_component_kit.model.c cVar2 = new in.swiggy.dls.common_component_kit.model.c((cVarF == null || (ctaF5 = cVarF.f()) == null) ? null : ctaF5.getLink(), (cVarF == null || (ctaF4 = cVarF.f()) == null) ? null : ctaF4.getText(), (cVarF == null || (ctaF3 = cVarF.f()) == null) ? null : ctaF3.getType(), dVar, (cVarF == null || (ctaF2 = cVarF.f()) == null) ? null : ctaF2.getSubText(), (cVarF == null || (ctaF = cVarF.f()) == null) ? null : ctaF.getDisabledText());
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC = cVarF != null ? cVarF.c() : null;
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.b bVar = new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.b(new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c((dVarC == null || (paddingInfoA4 = dVarC.a()) == null) ? null : paddingInfoA4.getTop(), (dVarC == null || (paddingInfoA3 = dVarC.a()) == null) ? null : paddingInfoA3.getBottom(), (dVarC == null || (paddingInfoA2 = dVarC.a()) == null) ? null : paddingInfoA2.getStart(), (dVarC == null || (paddingInfoA = dVarC.a()) == null) ? null : paddingInfoA.getEnd()), dVarC != null ? dVarC.d() : null, (dVarC == null || (labelFontE = dVarC.e()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontE, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1), dVarC != null ? dVarC.b() : null, (dVarC == null || (labelFontC = dVarC.c()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontC, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
        boolean zW = s.w(h());
        int i2 = in.swiggy.android.dls.f.textColorHighestEmphasis;
        int iV = h.v(h());
        k kVar = this.n;
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.a aVar = new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.a(cVarF != null ? cVarF.h() : null, cVarF != null ? cVarF.g() : null, cVar, cVarF != null ? cVarF.d() : null, bVar, cVarF != null ? cVarF.e() : null, cVarF != null ? cVarF.i() : null, cVar2, cVarF != null ? Boolean.valueOf(cVarF.b()) : null, kVar.t(i2, iV));
        Timer timerH = fVar.h();
        if (timerH != null) {
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(timerH.getColor(), "text_color_high_emphasis");
            LabelFont font = timerH.getFont();
            DlsFontV2 dlsFontV2B2 = font != null ? in.swiggy.android.instamart_widgets.di.b.b0(font, null) : null;
            expiryTimerDataModel = new ExpiryTimerDataModel(this.z, timerH.getPrefixText(), Long.valueOf((timerH.getExpiresInSeconds() * 1000) + System.currentTimeMillis()), textColorC, dlsFontV2B2 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2) : null, timerH.getIsTimerEnabled());
        } else {
            expiryTimerDataModel = null;
        }
        int iT = kVar.t(in.swiggy.android.dls.f.containerBorderTertiary, h.v(h()));
        BusinessLine businessLine = BusinessLine.Dineout;
        BusinessLine businessLine2 = this.f76718h;
        String strC = businessLine2 == businessLine ? in.swiggy.android.dlsutils.a.c(fVar.b(), h.v(h()), new ReminderNudgeV2ComposeViewModel$asDataModel$backgroundColor$1(2, this.n, k.class, "getColorFromAttr", "getColorFromAttr(II)I", 0)) : fVar.b();
        String strC2 = fVar.c();
        MediaCreativeTypeInfo mediaCreativeTypeInfoD = fVar.d();
        int i3 = mediaCreativeTypeInfoD == null ? -1 : a.b[mediaCreativeTypeInfoD.ordinal()];
        if (i3 == 1) {
            mediaCreativeType = MediaCreativeType.Invalid;
        } else if (i3 == 2) {
            mediaCreativeType = MediaCreativeType.Image;
        } else if (i3 == 3) {
            mediaCreativeType = MediaCreativeType.Lottie;
        } else if (i3 != 4) {
            mediaCreativeType = i3 != 5 ? MediaCreativeType.Unrecognized : MediaCreativeType.Unrecognized;
        } else {
            mediaCreativeType = MediaCreativeType.Video;
        }
        MediaCreativeType mediaCreativeType2 = mediaCreativeType;
        CreativePositionInfo creativePositionInfoG = fVar.g();
        switch (creativePositionInfoG != null ? a.f76711c[creativePositionInfoG.ordinal()] : -1) {
            case 1:
                creativePosition = CreativePosition.POSITION_INVALID;
                break;
            case 2:
                creativePosition = CreativePosition.POSITION_TOP_LEFT;
                break;
            case 3:
                creativePosition = CreativePosition.POSITION_TOP_RIGHT;
                break;
            case 4:
                creativePosition = CreativePosition.POSITION_BOTTOM_LEFT;
                break;
            case 5:
                creativePosition = CreativePosition.POSITION_BOTTOM_RIGHT;
                break;
            case 6:
                creativePosition = CreativePosition.POSITION_CENTER_RIGHT;
                break;
            default:
                creativePosition = CreativePosition.POSITION_CENTER_RIGHT;
                break;
        }
        CreativePosition creativePosition2 = creativePosition;
        ReminderNudgeV2ComposeViewModel$asDataModel$2 reminderNudgeV2ComposeViewModel$asDataModel$2 = new ReminderNudgeV2ComposeViewModel$asDataModel$2(0, this, b.class, "onClickSecondary", "onClickSecondary()V", 0);
        ExpiryTimerDataModel expiryTimerDataModel2 = timerH != null ? Intrinsics.e(timerH.getIsTimerEnabled(), Boolean.TRUE) : false ? expiryTimerDataModel : null;
        ReminderWidgetV2DataModel$ViewType reminderWidgetV2DataModel$ViewType = a.f76710a[fVar.i().ordinal()] == 1 ? ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_COMPACT : ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_INVALID;
        if (in.swiggy.android.foodcartcommons.services.c.F(h())) {
            themeTypeH = h();
        } else if (zW && businessLine2 == BusinessLine.Instamart) {
            themeTypeH = ThemeType.INSTAMART_DARK;
        } else if (zW) {
            themeTypeH = ThemeType.DARK;
        } else {
            themeTypeH = businessLine2 == BusinessLine.Instamart ? ThemeType.INSTAMART_LIGHT : ThemeType.LIGHT;
        }
        return new in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b(this.f76719i, this.b, this.f76713c, new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d(aVar, strC2, mediaCreativeType2, creativePosition2, strC, iT, reminderNudgeV2ComposeViewModel$asDataModel$2, this.f76716f, zW, expiryTimerDataModel2, reminderWidgetV2DataModel$ViewType, themeTypeH), this.t, this.u, this.v, this.w, this.x, this.y, this.f76716f);
    }

    public final ThemeType h() {
        return (ThemeType) this.s.getF87262a();
    }

    public final void i(boolean z) {
        CTA ctaA;
        CTA ctaF;
        CTA ctaA2;
        f fVar = this.f76712a;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
        String text = null;
        String link = (cVarF == null || (ctaA2 = cVarF.a()) == null) ? null : ctaA2.getLink();
        boolean z2 = false;
        if (link != null && !StringsKt.T(link)) {
            try {
                String queryParameter = Uri.parse(link).getQueryParameter("subPage");
                if (queryParameter != null && queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                    z2 = true;
                }
            } catch (Exception unused) {
            }
        }
        if (z) {
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF2 = fVar.f();
            if (cVarF2 != null && (ctaF = cVarF2.f()) != null) {
                text = ctaF.getText();
            }
        } else if (z2) {
            text = "Scan-Qr-Pay-now";
        } else {
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF3 = fVar.f();
            if (cVarF3 != null && (ctaA = cVarF3.a()) != null) {
                text = ctaA.getText();
            }
        }
        String str = text;
        AnalyticsData analyticsData = this.f76714d;
        String screenName = analyticsData.getScreenName();
        String clickObjectName = analyticsData.getClickObjectName();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        Pair pair = new Pair("business_line", m.c(fVar.a().b()));
        Pair pair2 = new Pair("nba_action", m.c(str));
        String str2 = this.f76715e;
        if (str2 == null) {
            str2 = "Reminder_Nudge_Widget";
        }
        String string = new z(kotlin.collections.p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, m.c(str2)))).toString();
        Map<String, String> extraData = analyticsData.getExtraData();
        in.swiggy.android.analytics.interfaces.a aVar = this.f76723m;
        aVar.d(aVar.s(screenName, clickObjectName, str, iIntValue, string, extraData));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        TextColor textColorC;
        CTA ctaA;
        CtaMetaInfo meta;
        String ctaTextColor;
        e eVar;
        e eVar2;
        e eVar3;
        CTA ctaF;
        CTA ctaF2;
        CTA ctaF3;
        CTA ctaF4;
        CTA ctaA2;
        CtaMetaInfo meta2;
        CTA ctaF5;
        CtaMetaInfo meta3;
        String strD;
        CTA ctaF6;
        CtaMetaInfo meta4;
        String ctaTextColor2;
        CTA ctaF7;
        CTA ctaF8;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC2;
        if (this.r) {
            return;
        }
        this.r = true;
        f fVar = this.f76712a;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
        String strD2 = (cVarF == null || (dVarC2 = cVarF.c()) == null) ? null : dVarC2.d();
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF2 = fVar.f();
        String strB = (cVarF2 == null || (dVarC = cVarF2.c()) == null) ? null : dVarC.b();
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF3 = fVar.f();
        String text = (cVarF3 == null || (ctaF8 = cVarF3.f()) == null) ? null : ctaF8.getText();
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF4 = fVar.f();
        String link = (cVarF4 == null || (ctaF7 = cVarF4.f()) == null) ? null : ctaF7.getLink();
        if (strD2 == null) {
            strD2 = "text_color_highest_emphasis";
        }
        this.w = in.swiggy.android.dlsutils.e.c(strD2, "text_color_high_emphasis");
        if (strB == null) {
            strB = "text_color_high_emphasis";
        }
        this.x = in.swiggy.android.dlsutils.e.c(strB, "text_color_high_emphasis");
        String str = "color_primary";
        if (text == null || text.length() == 0 || link == null || link.length() == 0) {
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF5 = fVar.f();
            if (cVarF5 != null && (ctaA = cVarF5.a()) != null && (meta = ctaA.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                str = ctaTextColor;
            }
            textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        } else {
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF6 = fVar.f();
            if (cVarF6 != null && (ctaF6 = cVarF6.f()) != null && (meta4 = ctaF6.getMeta()) != null && (ctaTextColor2 = meta4.getCtaTextColor()) != null) {
                str = ctaTextColor2;
            }
            textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        }
        this.y = textColorC;
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.f76721k, this.f76718h, null, null, false, false, 958);
        g gVarC = i.c(this.f76722l, this.f76718h == BusinessLine.Events ? in.swiggy.dls.componentkit.f.dls_ck_camera_shape_trans : in.swiggy.dls.componentkit.f.dls_ck_bg_dinersone_rx_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        String strC = fVar.c();
        if (strC != null) {
            try {
                if (StringsKt.K(strC, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    strC = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(strC, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused) {
            }
            eVar = new e(strC, aVarA, gVarC);
        } else {
            eVar = null;
        }
        this.t = eVar;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF7 = fVar.f();
        if (cVarF7 == null || (strD = cVarF7.d()) == null) {
            eVar2 = null;
        } else {
            try {
                if (StringsKt.K(strD, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    strD = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(strD, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused2) {
            }
            eVar2 = new e(strD, aVarA, gVarC);
        }
        this.u = eVar2;
        Timer timerH = fVar.h();
        String icon = timerH != null ? timerH.getIcon() : null;
        if (icon != null) {
            try {
                if (StringsKt.K(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    icon = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused3) {
            }
        } else {
            icon = null;
        }
        this.z = icon != null ? new e(icon, aVarA, gVarC) : null;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF8 = fVar.f();
        String ctaImage = (cVarF8 == null || (ctaF5 = cVarF8.f()) == null || (meta3 = ctaF5.getMeta()) == null) ? null : meta3.getCtaImage();
        if (ctaImage == null || StringsKt.T(ctaImage)) {
            ctaImage = null;
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF9 = fVar.f();
        String ctaImage2 = (cVarF9 == null || (ctaA2 = cVarF9.a()) == null || (meta2 = ctaA2.getMeta()) == null) ? null : meta2.getCtaImage();
        if (ctaImage2 == null || StringsKt.T(ctaImage2)) {
            ctaImage2 = null;
        }
        if (ctaImage == null) {
            ctaImage = ctaImage2;
        }
        if (ctaImage != null) {
            try {
                if (StringsKt.K(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    ctaImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused4) {
            }
            eVar3 = new e(ctaImage, aVarA, gVarC);
        } else {
            eVar3 = null;
        }
        this.v = eVar3;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF10 = fVar.f();
        String text2 = (cVarF10 == null || (ctaF4 = cVarF10.f()) == null) ? null : ctaF4.getText();
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF11 = fVar.f();
        String link2 = (cVarF11 == null || (ctaF3 = cVarF11.f()) == null) ? null : ctaF3.getLink();
        if (text2 != null && text2.length() != 0 && link2 != null && link2.length() != 0 && !this.q) {
            this.q = true;
            AnalyticsData analyticsData = this.f76714d;
            String screenName = analyticsData.getScreenName();
            String impressionObjectName = analyticsData.getImpressionObjectName();
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF12 = fVar.f();
            String text3 = (cVarF12 == null || (ctaF2 = cVarF12.f()) == null) ? null : ctaF2.getText();
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            Pair pair = new Pair("business_line", m.c(fVar.a().b()));
            in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF13 = fVar.f();
            Pair pair2 = new Pair("nba_action", m.c((cVarF13 == null || (ctaF = cVarF13.f()) == null) ? null : ctaF.getText()));
            String str2 = this.f76715e;
            if (str2 == null) {
                str2 = "Reminder_Nudge_Widget";
            }
            String string = new z(kotlin.collections.p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, m.c(str2)))).toString();
            Map<String, String> extraData = analyticsData.getExtraData();
            in.swiggy.android.analytics.interfaces.a aVar = this.f76723m;
            aVar.a(aVar.s(screenName, impressionObjectName, text3, iIntValue, string, extraData));
        }
        in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b bVarG = g();
        q0 q0Var = this.A;
        q0Var.getClass();
        q0Var.l(null, bVarG);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        CTA ctaA;
        if (this.p) {
            return;
        }
        this.p = true;
        AnalyticsData analyticsData = this.f76714d;
        String screenName = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        f fVar = this.f76712a;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF = fVar.f();
        String text = null;
        String strH = cVarF != null ? cVarF.h() : null;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        Pair pair = new Pair("business_line", m.c(fVar.a().b()));
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVarF2 = fVar.f();
        if (cVarF2 != null && (ctaA = cVarF2.a()) != null) {
            text = ctaA.getText();
        }
        Pair pair2 = new Pair("nba_action", m.c(text));
        String str = this.f76715e;
        if (str == null) {
            str = "Reminder_Nudge_Widget";
        }
        String string = new z(kotlin.collections.p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, m.c(str)))).toString();
        Map<String, String> extraData = analyticsData.getExtraData();
        in.swiggy.android.analytics.interfaces.a aVar = this.f76723m;
        aVar.a(aVar.s(screenName, impressionObjectName, strH, iIntValue, string, extraData));
    }
}
