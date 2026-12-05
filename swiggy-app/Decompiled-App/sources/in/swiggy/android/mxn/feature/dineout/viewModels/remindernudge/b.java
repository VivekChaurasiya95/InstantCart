package in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge;

import android.net.Uri;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.MediaCreativeTypeInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.c;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.f;
import in.swiggy.android.widget.commons.d;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.CreativePosition;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.MediaCreativeType;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.ReminderWidgetV2DataModel$ViewType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.serialization.json.z;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f58671a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f58672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f58673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f58675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f58677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d0 f58678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j f58679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f58680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f58681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f58682m;
    public in.swiggy.android.cappingsdk.b n;
    public final q o;
    public final ObservableInt p;
    public final Lazy q;
    public e r;
    public e s;
    public e t;
    public TextColor u;
    public TextColor v;
    public TextColor w;
    public e x;
    public final ObservableInt y;

    public b(f fVar, int i2, AnalyticsData analyticsData, k kVar, String str, boolean z, String str2, BusinessLine businessLine) {
        fVar.getClass();
        kVar.getClass();
        str2.getClass();
        businessLine.getClass();
        this.f58671a = fVar;
        this.b = i2;
        this.f58672c = analyticsData;
        this.f58673d = kVar;
        this.f58674e = str;
        this.f58675f = z;
        this.f58676g = str2;
        this.f58677h = businessLine;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.o = n.a(g.c(w1VarD, m.f88127a.f87714d));
        this.p = new ObservableInt(z ? -1 : -2);
        this.q = LazyKt.lazy(new x(this, 7));
        this.y = new ObservableInt(-1);
    }

    public final in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d F0() {
        ExpiryTimerDataModel expiryTimerDataModel;
        String strB;
        MediaCreativeType mediaCreativeType;
        CreativePosition creativePosition;
        ThemeType themeTypeI0;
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
        CTA ctaF6;
        CTA ctaF7;
        CTA ctaA;
        CTA ctaA2;
        CTA ctaA3;
        CTA ctaA4;
        CTA ctaA5;
        CTA ctaA6;
        int i2 = this.b;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        this.y.f(numValueOf != null ? numValueOf.intValue() : -1);
        f fVar = this.f58671a;
        c cVarF = fVar.f();
        CtaMetaInfo meta = (cVarF == null || (ctaA6 = cVarF.a()) == null) ? null : ctaA6.getMeta();
        in.swiggy.dls.common_component_kit.model.d dVar = new in.swiggy.dls.common_component_kit.model.d(meta != null ? meta.getCtaBgColor() : null, meta != null ? meta.getCtaTextColor() : null, meta != null ? meta.getCtaSubTextColor() : null, meta != null ? meta.getFloating() : null, meta != null ? Boolean.valueOf(meta.getUnderlined()) : null, meta != null ? meta.getCtaBgImage() : null, meta != null ? meta.getCtaImage() : null);
        in.swiggy.dls.common_component_kit.model.c cVar = new in.swiggy.dls.common_component_kit.model.c((cVarF == null || (ctaA5 = cVarF.a()) == null) ? null : ctaA5.getLink(), (cVarF == null || (ctaA4 = cVarF.a()) == null) ? null : ctaA4.getText(), (cVarF == null || (ctaA3 = cVarF.a()) == null) ? null : ctaA3.getType(), dVar, (cVarF == null || (ctaA2 = cVarF.a()) == null) ? null : ctaA2.getSubText(), (cVarF == null || (ctaA = cVarF.a()) == null) ? null : ctaA.getDisabledText());
        String link = (cVarF == null || (ctaF7 = cVarF.f()) == null) ? null : ctaF7.getLink();
        String text = (cVarF == null || (ctaF6 = cVarF.f()) == null) ? null : ctaF6.getText();
        in.swiggy.dls.common_component_kit.model.c cVar2 = new in.swiggy.dls.common_component_kit.model.c(link, text, (cVarF == null || (ctaF5 = cVarF.f()) == null) ? null : ctaF5.getType(), dVar, (cVarF == null || (ctaF4 = cVarF.f()) == null) ? null : ctaF4.getSubText(), (cVarF == null || (ctaF3 = cVarF.f()) == null) ? null : ctaF3.getDisabledText());
        if (link != null && link.length() != 0 && text != null && text.length() != 0) {
            in.swiggy.android.analytics.interfaces.a aVar = this.f58681l;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventHandler");
                throw null;
            }
            AnalyticsData analyticsData = this.f58672c;
            if (analyticsData != null) {
                String screenName = analyticsData.getScreenName();
                String impressionObjectName = analyticsData.getImpressionObjectName();
                c cVarF2 = fVar.f();
                String text2 = (cVarF2 == null || (ctaF2 = cVarF2.f()) == null) ? null : ctaF2.getText();
                Integer position = analyticsData.getPosition();
                int iIntValue = position != null ? position.intValue() : 9999;
                Pair pair = new Pair("business_line", kotlinx.serialization.json.m.c(fVar.a().b()));
                c cVarF3 = fVar.f();
                Pair pair2 = new Pair("nba_action", kotlinx.serialization.json.m.c((cVarF3 == null || (ctaF = cVarF3.f()) == null) ? null : ctaF.getText()));
                String str = this.f58674e;
                if (str == null) {
                    str = "Reminder_Nudge_Widget";
                }
                aVar.a(aVar.s(screenName, impressionObjectName, text2, iIntValue, new z(p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, kotlinx.serialization.json.m.c(str)))).toString(), analyticsData.getExtraData()));
            }
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC = cVarF != null ? cVarF.c() : null;
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.b bVar = new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.b(new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c((dVarC == null || (paddingInfoA4 = dVarC.a()) == null) ? null : paddingInfoA4.getTop(), (dVarC == null || (paddingInfoA3 = dVarC.a()) == null) ? null : paddingInfoA3.getBottom(), (dVarC == null || (paddingInfoA2 = dVarC.a()) == null) ? null : paddingInfoA2.getStart(), (dVarC == null || (paddingInfoA = dVarC.a()) == null) ? null : paddingInfoA.getEnd()), dVarC != null ? dVarC.d() : null, (dVarC == null || (labelFontE = dVarC.e()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontE, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1), dVarC != null ? dVarC.b() : null, (dVarC == null || (labelFontC = dVarC.c()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontC, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
        boolean zW = in.swiggy.android.menu.header.s.w(I0());
        in.swiggy.android.mvvm.services.k kVar = this.f58682m;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.a aVar2 = new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.a(cVarF != null ? cVarF.h() : null, cVarF != null ? cVarF.g() : null, cVar, cVarF != null ? cVarF.d() : null, bVar, cVarF != null ? cVarF.e() : null, cVarF != null ? cVarF.i() : null, cVar2, cVarF != null ? Boolean.valueOf(cVarF.b()) : null, kVar.t(in.swiggy.android.dls.f.textColorHighestEmphasis, h.v(I0())));
        Timer timerH = fVar.h();
        if (timerH != null) {
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(timerH.getColor(), "text_color_high_emphasis");
            LabelFont font = timerH.getFont();
            DlsFontV2 dlsFontV2B2 = font != null ? in.swiggy.android.instamart_widgets.di.b.b0(font, null) : null;
            expiryTimerDataModel = new ExpiryTimerDataModel(this.x, timerH.getPrefixText(), Long.valueOf((timerH.getExpiresInSeconds() * 1000) + System.currentTimeMillis()), textColorC, dlsFontV2B2 != null ? androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2) : null, timerH.getIsTimerEnabled());
        } else {
            expiryTimerDataModel = null;
        }
        in.swiggy.android.mvvm.services.k kVar2 = this.f58682m;
        if (kVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int iT = kVar2.t(in.swiggy.android.dls.f.containerBorderTertiary, h.v(I0()));
        BusinessLine businessLine = BusinessLine.Dineout;
        BusinessLine businessLine2 = this.f58677h;
        if (businessLine2 == businessLine) {
            String strB2 = fVar.b();
            int iV = h.v(I0());
            in.swiggy.android.mvvm.services.k kVar3 = this.f58682m;
            if (kVar3 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            strB = in.swiggy.android.dlsutils.a.c(strB2, iV, new ReminderWidgetV2ViewModel$asDataModel$2$backgroundColor$1(2, kVar3, in.swiggy.android.mvvm.services.k.class, "getColorFromAttr", "getColorFromAttr(II)I", 0));
        } else {
            strB = fVar.b();
        }
        String str2 = strB;
        String strC = fVar.c();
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
        switch (creativePositionInfoG == null ? -1 : a.f58670c[creativePositionInfoG.ordinal()]) {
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
        ReminderWidgetV2ViewModel$asDataModel$2$2 reminderWidgetV2ViewModel$asDataModel$2$2 = new ReminderWidgetV2ViewModel$asDataModel$2$2(0, this, b.class, "onClickSecondary", "onClickSecondary()V", 0);
        ExpiryTimerDataModel expiryTimerDataModel2 = timerH != null ? Intrinsics.e(timerH.getIsTimerEnabled(), Boolean.TRUE) : false ? expiryTimerDataModel : null;
        ReminderWidgetV2DataModel$ViewType reminderWidgetV2DataModel$ViewType = a.f58669a[fVar.i().ordinal()] == 1 ? ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_COMPACT : ReminderWidgetV2DataModel$ViewType.VIEW_TYPE_INVALID;
        if (in.swiggy.android.foodcartcommons.services.c.F(I0())) {
            themeTypeI0 = I0();
        } else if (zW && businessLine2 == BusinessLine.Instamart) {
            themeTypeI0 = ThemeType.INSTAMART_DARK;
        } else if (zW) {
            themeTypeI0 = ThemeType.DARK;
        } else {
            themeTypeI0 = businessLine2 == BusinessLine.Instamart ? ThemeType.INSTAMART_LIGHT : ThemeType.LIGHT;
        }
        return new in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d(aVar2, strC, mediaCreativeType2, creativePosition2, str2, iT, reminderWidgetV2ViewModel$asDataModel$2$2, this.f58675f, zW, expiryTimerDataModel2, reminderWidgetV2DataModel$ViewType, themeTypeI0);
    }

    public final ThemeType I0() {
        return (ThemeType) this.q.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    public final void K0(boolean z) {
        boolean z2;
        CTA ctaA;
        String text;
        String str;
        CTA ctaF;
        CTA ctaA2;
        in.swiggy.android.analytics.interfaces.a aVar = this.f58681l;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        f fVar = this.f58671a;
        AnalyticsData analyticsData = this.f58672c;
        if (analyticsData != null) {
            c cVarF = fVar.f();
            String link = (cVarF == null || (ctaA2 = cVarF.a()) == null) ? null : ctaA2.getLink();
            if (link != null && !StringsKt.T(link)) {
                try {
                    String queryParameter = Uri.parse(link).getQueryParameter("subPage");
                    if (queryParameter != null) {
                        z2 = queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT");
                    }
                } catch (Exception unused) {
                }
            }
            if (z) {
                c cVarF2 = fVar.f();
                if (cVarF2 == null || (ctaF = cVarF2.f()) == null) {
                    str = null;
                } else {
                    text = ctaF.getText();
                    str = text;
                }
            } else {
                if (z2) {
                    text = "Scan-Qr-Pay-now";
                } else {
                    c cVarF3 = fVar.f();
                    if (cVarF3 == null || (ctaA = cVarF3.a()) == null) {
                        str = null;
                    } else {
                        text = ctaA.getText();
                    }
                }
                str = text;
            }
            String screenName = analyticsData.getScreenName();
            String clickObjectName = analyticsData.getClickObjectName();
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            Pair pair = new Pair("business_line", kotlinx.serialization.json.m.c(fVar.a().b()));
            Pair pair2 = new Pair("nba_action", kotlinx.serialization.json.m.c(str));
            String str2 = this.f58674e;
            if (str2 == null) {
                str2 = "Reminder_Nudge_Widget";
            }
            aVar.d(aVar.s(screenName, clickObjectName, str, iIntValue, new z(p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, kotlinx.serialization.json.m.c(str2)))).toString(), analyticsData.getExtraData()));
        }
        in.swiggy.android.cappingsdk.b bVar = this.n;
        if (bVar == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        CappingMode cappingMode = CappingMode.CLICK;
        FrequencyCappingInfo frequencyCappingInfoE = fVar.e();
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(frequencyCappingInfoE.getEntityId(), frequencyCappingInfoE.getEntityType(), fVar.e().getFrequencyCapping(), false));
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        TextColor textColorC;
        CTA ctaA;
        CtaMetaInfo meta;
        String ctaTextColor;
        e eVar;
        e eVar2;
        CTA ctaA2;
        CtaMetaInfo meta2;
        CTA ctaF;
        CtaMetaInfo meta3;
        String strD;
        CTA ctaF2;
        CtaMetaInfo meta4;
        String ctaTextColor2;
        CTA ctaF3;
        CTA ctaF4;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.d dVarC2;
        f fVar = this.f58671a;
        c cVarF = fVar.f();
        e eVar3 = null;
        String strD2 = (cVarF == null || (dVarC2 = cVarF.c()) == null) ? null : dVarC2.d();
        c cVarF2 = fVar.f();
        String strB = (cVarF2 == null || (dVarC = cVarF2.c()) == null) ? null : dVarC.b();
        c cVarF3 = fVar.f();
        String text = (cVarF3 == null || (ctaF4 = cVarF3.f()) == null) ? null : ctaF4.getText();
        c cVarF4 = fVar.f();
        String link = (cVarF4 == null || (ctaF3 = cVarF4.f()) == null) ? null : ctaF3.getLink();
        if (strD2 == null) {
            strD2 = "text_color_highest_emphasis";
        }
        this.u = in.swiggy.android.dlsutils.e.c(strD2, "text_color_high_emphasis");
        if (strB == null) {
            strB = "text_color_high_emphasis";
        }
        this.v = in.swiggy.android.dlsutils.e.c(strB, "text_color_high_emphasis");
        String str = "color_primary";
        if (text == null || text.length() == 0 || link == null || link.length() == 0) {
            c cVarF5 = fVar.f();
            if (cVarF5 != null && (ctaA = cVarF5.a()) != null && (meta = ctaA.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                str = ctaTextColor;
            }
            textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        } else {
            c cVarF6 = fVar.f();
            if (cVarF6 != null && (ctaF2 = cVarF6.f()) != null && (meta4 = ctaF2.getMeta()) != null && (ctaTextColor2 = meta4.getCtaTextColor()) != null) {
                str = ctaTextColor2;
            }
            textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        }
        this.w = textColorC;
        j jVar = this.f58679j;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, this.f58677h, null, null, false, false, 958);
        i iVar = this.f58680k;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = i.c(iVar, this.f58677h == BusinessLine.Events ? in.swiggy.dls.componentkit.f.dls_ck_camera_shape_trans : in.swiggy.dls.componentkit.f.dls_ck_bg_dinersone_rx_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        String strC = fVar.c();
        if (strC != null) {
            try {
                if (StringsKt.K(strC, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    strC = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(strC, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused) {
            }
            eVar = new e(strC, aVarA, gVarC);
        } else {
            eVar = null;
        }
        this.r = eVar;
        c cVarF7 = fVar.f();
        if (cVarF7 == null || (strD = cVarF7.d()) == null) {
            eVar2 = null;
        } else {
            try {
                if (StringsKt.K(strD, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    strD = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(strD, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused2) {
            }
            eVar2 = new e(strD, aVarA, gVarC);
        }
        this.s = eVar2;
        Timer timerH = fVar.h();
        String icon = timerH != null ? timerH.getIcon() : null;
        if (icon != null) {
            try {
                if (StringsKt.K(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    icon = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(icon, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused3) {
            }
        } else {
            icon = null;
        }
        this.x = icon != null ? new e(icon, aVarA, gVarC) : null;
        c cVarF8 = fVar.f();
        String ctaImage = (cVarF8 == null || (ctaF = cVarF8.f()) == null || (meta3 = ctaF.getMeta()) == null) ? null : meta3.getCtaImage();
        if (ctaImage == null || StringsKt.T(ctaImage)) {
            ctaImage = null;
        }
        c cVarF9 = fVar.f();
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
                    ctaImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(ctaImage, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused4) {
            }
            eVar3 = new e(ctaImage, aVarA, gVarC);
        }
        this.t = eVar3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        CTA ctaA;
        in.swiggy.android.analytics.interfaces.a aVar = this.f58681l;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        f fVar = this.f58671a;
        AnalyticsData analyticsData = this.f58672c;
        if (analyticsData != null) {
            String screenName = analyticsData.getScreenName();
            String impressionObjectName = analyticsData.getImpressionObjectName();
            c cVarF = fVar.f();
            String strH = cVarF != null ? cVarF.h() : null;
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : 9999;
            Pair pair = new Pair("business_line", kotlinx.serialization.json.m.c(fVar.a().b()));
            c cVarF2 = fVar.f();
            Pair pair2 = new Pair("nba_action", kotlinx.serialization.json.m.c((cVarF2 == null || (ctaA = cVarF2.a()) == null) ? null : ctaA.getText()));
            String str = this.f58674e;
            if (str == null) {
                str = "Reminder_Nudge_Widget";
            }
            aVar.a(aVar.s(screenName, impressionObjectName, strH, iIntValue, new z(p0.g(pair, pair2, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, kotlinx.serialization.json.m.c(str)))).toString(), analyticsData.getExtraData()));
        }
        in.swiggy.android.cappingsdk.b bVar = this.n;
        if (bVar == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        CappingMode cappingMode = CappingMode.VIEW;
        FrequencyCappingInfo frequencyCappingInfoE = fVar.e();
        bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(frequencyCappingInfoE.getEntityId(), frequencyCappingInfoE.getEntityType(), fVar.e().getFrequencyCapping(), false));
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        n.h(this.o, null);
    }
}
