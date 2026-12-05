package in.swiggy.android.dodineoutwidgets.viewmodels;

import com.google.android.gms.ads.y;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.FloatyWidgetPosition;
import in.swiggy.android.tejas.commons.widgets.model.AutoHide;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevron;
import in.swiggy.android.tejas.commons.widgets.model.NudgeChevronType;
import in.swiggy.android.tejas.commons.widgets.model.NudgeContent;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.CreativePositionInfo;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.NudgeVariant;
import in.swiggy.dls.common_component_kit.model.l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.listingkit.widgets.d implements j, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NudgeData f46752a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f46753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final NudgeVariant f46754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f46755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f46756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f46757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f46758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f46759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f46760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f46761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.b f46762l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.dls.common_component_kit.model.k f46763m;
    public boolean n;
    public final String o;

    public f(NudgeData nudgeData, String str, BusinessLine businessLine, NudgeVariant nudgeVariant) {
        nudgeData.getClass();
        str.getClass();
        businessLine.getClass();
        nudgeVariant.getClass();
        this.f46752a = nudgeData;
        this.b = str;
        this.f46753c = businessLine;
        this.f46754d = nudgeVariant;
        this.o = nudgeData.getNudgeId();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:117:0x0200  */
    /* JADX WARN: Code duplicated, block: B:120:0x020c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0211  */
    /* JADX WARN: Code duplicated, block: B:125:0x0219  */
    /* JADX WARN: Code duplicated, block: B:127:0x021d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0222  */
    /* JADX WARN: Code duplicated, block: B:130:0x0226  */
    /* JADX WARN: Code duplicated, block: B:131:0x022b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0233  */
    /* JADX WARN: Code duplicated, block: B:137:0x0237  */
    /* JADX WARN: Code duplicated, block: B:138:0x023c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0245  */
    /* JADX WARN: Code duplicated, block: B:142:0x024a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0252  */
    /* JADX WARN: Code duplicated, block: B:148:0x0256  */
    /* JADX WARN: Code duplicated, block: B:149:0x025b  */
    /* JADX WARN: Code duplicated, block: B:151:0x025f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0264  */
    /* JADX WARN: Code duplicated, block: B:156:0x026c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0270  */
    /* JADX WARN: Code duplicated, block: B:159:0x0275  */
    /* JADX WARN: Code duplicated, block: B:162:0x027e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0285  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:177:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:179:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:182:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:183:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:199:0x0329  */
    /* JADX WARN: Code duplicated, block: B:206:0x0340  */
    /* JADX WARN: Code duplicated, block: B:215:0x035b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0365  */
    /* JADX WARN: Code duplicated, block: B:221:0x0369 A[Catch: IllegalArgumentException -> 0x036c, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x036c, blocks: (B:217:0x035f, B:221:0x0369), top: B:276:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0371  */
    /* JADX WARN: Code duplicated, block: B:226:0x037c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0391  */
    /* JADX WARN: Code duplicated, block: B:241:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:252:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:253:0x0407  */
    /* JADX WARN: Code duplicated, block: B:255:0x040b  */
    /* JADX WARN: Code duplicated, block: B:256:0x040e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0412  */
    /* JADX WARN: Code duplicated, block: B:259:0x0417  */
    /* JADX WARN: Code duplicated, block: B:262:0x0425  */
    /* JADX WARN: Code duplicated, block: B:263:0x0428  */
    /* JADX WARN: Code duplicated, block: B:270:0x0443  */
    /* JADX WARN: Code duplicated, block: B:276:0x035f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.swiggy.gandalf.widgets.v2.GradientDirection] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [in.swiggy.android.tejas.commons.model.TextInfoV2] */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r49v0 */
    /* JADX WARN: Type inference failed for: r49v1, types: [in.swiggy.dls.common_component_kit.model.l] */
    /* JADX WARN: Type inference failed for: r49v2 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v51, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v57, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r50v0 */
    /* JADX WARN: Type inference failed for: r50v1, types: [in.swiggy.dls.common_component_kit.model.a] */
    /* JADX WARN: Type inference failed for: r50v2 */
    /* JADX WARN: Type inference failed for: r52v0 */
    /* JADX WARN: Type inference failed for: r52v1, types: [in.swiggy.dls.common_component_kit.model.DoTextInfoV2] */
    /* JADX WARN: Type inference failed for: r52v2 */
    /* JADX WARN: Type inference failed for: r53v0 */
    /* JADX WARN: Type inference failed for: r53v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r53v2 */
    /* JADX WARN: Type inference failed for: r55v0 */
    /* JADX WARN: Type inference failed for: r55v1, types: [in.swiggy.android.dls.textview.TextColor] */
    /* JADX WARN: Type inference failed for: r55v2 */
    /* JADX WARN: Type inference failed for: r56v0 */
    /* JADX WARN: Type inference failed for: r56v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r56v2 */
    /* JADX WARN: Type inference failed for: r58v0, types: [in.swiggy.android.dodineoutwidgets.viewmodels.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Float] */
    public final in.swiggy.dls.common_component_kit.model.k F0() throws Throwable {
        double d2;
        double d3;
        Throwable th;
        Integer numValueOf;
        BackgroundDetailsV2 backgroundDetailsV2;
        ?? r38;
        String backgroundColor;
        ?? info;
        ?? subInfo;
        ?? url;
        ?? url2;
        boolean z;
        ?? image;
        boolean z2;
        int iIntValue;
        ?? ValueOf;
        int iIntValue2;
        int iIntValue3;
        ?? ValueOf2;
        int iIntValue4;
        int iIntValue5;
        ?? ValueOf3;
        int iIntValue6;
        int iIntValue7;
        ?? ValueOf4;
        int iIntValue8;
        ?? color;
        ?? ValueOf5;
        ?? ValueOf6;
        ?? ValueOf7;
        ?? ValueOf8;
        ?? ValueOf9;
        ?? C;
        ?? color2;
        ?? Name;
        CreativePositionInfo creativePositionInfoValueOf;
        ?? ValueOf10;
        ?? Name2;
        ?? Name3;
        ?? lVar;
        AutoHide autoHide;
        ?? aVar;
        boolean z3;
        ?? description;
        DoTextInfoV2 doTextInfoV2C;
        ?? r52;
        ?? r53;
        String url3;
        ContainerStyleV2 containerStyle;
        WidgetMargin margin;
        Media subInfoIcon;
        FloatyWidgetPosition position;
        Media infoIcon;
        FloatyWidgetPosition position2;
        ContainerStyleV2 containerStyle2;
        NudgeChevron chevron;
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo position3;
        ContainerStyleV2 containerStyle3;
        NudgeChevron chevron2;
        CtaMetaInfo meta;
        String ctaBgColor;
        String color3;
        ContainerStyleV2 containerStyle4;
        in.swiggy.android.tejas.commons.gradient.b linearGradient;
        in.swiggy.android.tejas.commons.gradient.b linearGradient2;
        List listA;
        Dimension height;
        Dimension width;
        Dimension height2;
        Dimension width2;
        ContainerStyleV2 containerStyle5;
        NudgeChevron chevron3;
        ContainerStyleV2 containerStyle6;
        in.swiggy.dls.common_component_kit.model.k kVar = this.f46763m;
        if (kVar != null) {
            return kVar;
        }
        NudgeData nudgeData = this.f46752a;
        NudgeContent content = nudgeData.getContent();
        Media infoIcon2 = content != null ? content.getInfoIcon() : null;
        Media subInfoIcon2 = content != null ? content.getSubInfoIcon() : null;
        int iQ = com.google.android.play.core.appupdate.b.Q(24.0f, ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a);
        BackgroundDetailsV2 background = (content == null || (containerStyle6 = content.getContainerStyle()) == null) ? null : containerStyle6.getBackground();
        boolean z4 = ((content == null || (containerStyle5 = content.getContainerStyle()) == null || (chevron3 = containerStyle5.getChevron()) == null) ? null : chevron3.getChevronType()) == NudgeChevronType.CHEVRON_TYPE_ARROW;
        k kVar2 = this.f46759i;
        if (kVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int iQ2 = kVar2.q();
        int iC = com.facebook.appevents.c.c(iQ2, I0());
        if (z4) {
            int iQ3 = com.google.android.play.core.appupdate.b.Q(34.0f, ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a);
            iQ2 -= iQ3;
            d2 = iC - iQ3;
            d3 = 0.134d;
        } else {
            d2 = iC;
            d3 = 0.155d;
        }
        int i2 = (int) (d2 * d3);
        Integer numValueOf2 = (infoIcon2 == null || (width2 = infoIcon2.getWidth()) == null) ? null : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(width2.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a));
        if (infoIcon2 == null || (height2 = infoIcon2.getHeight()) == null) {
            th = null;
            numValueOf = null;
        } else {
            th = null;
            numValueOf = Integer.valueOf(com.google.android.play.core.appupdate.b.Q(height2.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a));
        }
        ?? ValueOf11 = (subInfoIcon2 == null || (width = subInfoIcon2.getWidth()) == null) ? th : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(width.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a));
        ?? ValueOf12 = (subInfoIcon2 == null || (height = subInfoIcon2.getHeight()) == null) ? th : Integer.valueOf(com.google.android.play.core.appupdate.b.Q(height.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a));
        Media media = subInfoIcon2;
        List listJ = a0.j("#F3FDE0", "#E9FFED");
        if (background != null && (linearGradient2 = background.getLinearGradient()) != null && (listA = linearGradient2.a()) != null) {
            listJ = listA;
        }
        ?? B = (background == null || (linearGradient = background.getLinearGradient()) == null) ? th : linearGradient.b();
        ?? cornerRadius = (content == null || (containerStyle4 = content.getContainerStyle()) == null) ? th : containerStyle4.getCornerRadius();
        CTA secondaryCta = nudgeData.getSecondaryCta();
        BusinessLine businessLine = BusinessLine.Dineout;
        BusinessLine businessLine2 = this.f46753c;
        if (businessLine2 != businessLine) {
            listJ = listJ;
            backgroundDetailsV2 = background;
            if (backgroundDetailsV2 != null) {
                backgroundColor = backgroundDetailsV2.getBackgroundColor();
            } else {
                r38 = th;
            }
            if (content != null) {
                info = content.getInfo();
            } else {
                info = th;
            }
            DoTextInfoV2 doTextInfoV2C2 = g0.c(info);
            if (content != null) {
                subInfo = content.getSubInfo();
            } else {
                subInfo = th;
            }
            DoTextInfoV2 doTextInfoV2C3 = g0.c(subInfo);
            if (infoIcon2 != null) {
                url = infoIcon2.getUrl();
            } else {
                url = th;
            }
            in.swiggy.android.dls.imageloading.e eVarK0 = K0(url, false);
            if (media != null) {
                url2 = media.getUrl();
            } else {
                url2 = th;
            }
            if (businessLine2 == businessLine || !M0().i()) {
                z = false;
            } else {
                z = true;
            }
            in.swiggy.android.dls.imageloading.e eVarK1 = K0(url2, z);
            if (backgroundDetailsV2 != null) {
                image = backgroundDetailsV2.getImage();
            } else {
                image = th;
            }
            if (businessLine2 == businessLine || !M0().i()) {
                z2 = false;
            } else {
                z2 = true;
            }
            in.swiggy.android.dls.imageloading.e eVarK2 = K0(image, z2);
            in.swiggy.dls.common_component_kit.model.g gVar = new in.swiggy.dls.common_component_kit.model.g(iQ2, i2);
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = 0;
            }
            ValueOf = Integer.valueOf(iIntValue);
            if (iIntValue <= 0) {
                ValueOf = th;
            }
            if (ValueOf != 0) {
                iIntValue2 = ValueOf.intValue();
            } else {
                iIntValue2 = iQ;
            }
            if (numValueOf != null) {
                iIntValue3 = numValueOf.intValue();
            } else {
                iIntValue3 = 0;
            }
            ValueOf2 = Integer.valueOf(iIntValue3);
            if (iIntValue3 <= 0) {
                ValueOf2 = th;
            }
            if (ValueOf2 != 0) {
                iIntValue4 = ValueOf2.intValue();
            } else {
                iIntValue4 = iQ;
            }
            in.swiggy.dls.common_component_kit.model.g gVar2 = new in.swiggy.dls.common_component_kit.model.g(iIntValue2, iIntValue4);
            if (ValueOf11 != 0) {
                iIntValue5 = ValueOf11.intValue();
            } else {
                iIntValue5 = 0;
            }
            ValueOf3 = Integer.valueOf(iIntValue5);
            if (iIntValue5 <= 0) {
                ValueOf3 = th;
            }
            if (ValueOf3 != 0) {
                iIntValue6 = ValueOf3.intValue();
            } else {
                iIntValue6 = iQ;
            }
            if (ValueOf12 != 0) {
                iIntValue7 = ValueOf12.intValue();
            } else {
                iIntValue7 = 0;
            }
            ValueOf4 = Integer.valueOf(iIntValue7);
            if (iIntValue7 <= 0) {
                ValueOf4 = th;
            }
            if (ValueOf4 != 0) {
                iIntValue8 = ValueOf4.intValue();
            } else {
                iIntValue8 = iQ;
            }
            in.swiggy.dls.common_component_kit.model.g gVar3 = new in.swiggy.dls.common_component_kit.model.g(iIntValue6, iIntValue8);
            if (backgroundDetailsV2 != null) {
                color = backgroundDetailsV2.getColor();
            } else {
                color = th;
            }
            if (backgroundDetailsV2 != null || (color3 = backgroundDetailsV2.getColor()) == null) {
                ValueOf5 = th;
            } else {
                boolean zI = in.swiggy.android.dlsutils.e.i(color3);
                ?? r4 = color3;
                if (!zI) {
                    r4 = th;
                }
                if (r4 != 0) {
                    ValueOf5 = Integer.valueOf(in.swiggy.android.dlsutils.e.f(r4, "button_background_primary"));
                } else {
                    ValueOf5 = th;
                }
            }
            in.swiggy.dls.common_component_kit.model.i iVar = new in.swiggy.dls.common_component_kit.model.i((String) CollectionsKt.U(listJ), (String) CollectionsKt.c0(listJ), in.swiggy.android.tejas.commons.gradient.c.a(B));
            if (cornerRadius != 0) {
                ValueOf6 = Float.valueOf(cornerRadius.getTopLeft());
            } else {
                ValueOf6 = th;
            }
            if (cornerRadius != 0) {
                ValueOf7 = Float.valueOf(cornerRadius.getTopRight());
            } else {
                ValueOf7 = th;
            }
            if (cornerRadius != 0) {
                ValueOf8 = Float.valueOf(cornerRadius.getBottomLeft());
            } else {
                ValueOf8 = th;
            }
            if (cornerRadius != 0) {
                ValueOf9 = Float.valueOf(cornerRadius.getBottomRight());
            } else {
                ValueOf9 = th;
            }
            CornerRadius cornerRadius2 = new CornerRadius(ValueOf6, ValueOf7, ValueOf8, ValueOf9);
            in.swiggy.dls.common_component_kit.model.c cVarU = y.U(nudgeData.getCta());
            in.swiggy.dls.common_component_kit.model.c cVarU2 = y.U(secondaryCta);
            DoTextInfoV2 doTextInfoV2V = y.V(secondaryCta);
            if (secondaryCta != null || (meta = secondaryCta.getMeta()) == null || (ctaBgColor = meta.getCtaBgColor()) == null) {
                C = th;
            } else {
                boolean zT = StringsKt.T(ctaBgColor);
                ?? r5 = ctaBgColor;
                if (zT) {
                    r5 = th;
                }
                if (r5 != 0) {
                    C = in.swiggy.android.dlsutils.e.c(r5, "text_color_high_emphasis");
                } else {
                    C = th;
                }
            }
            if (content != null || (containerStyle3 = content.getContainerStyle()) == null || (chevron2 = containerStyle3.getChevron()) == null) {
                color2 = th;
            } else {
                color2 = chevron2.getColor();
            }
            if (content != null || (containerStyle2 = content.getContainerStyle()) == null || (chevron = containerStyle2.getChevron()) == null || (position3 = chevron.getPosition()) == null) {
                Name = th;
            } else {
                Name = position3.name();
            }
            if (Name != 0) {
                try {
                    creativePositionInfoValueOf = CreativePositionInfo.valueOf(Name);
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
            if (content != null) {
                ValueOf10 = Boolean.valueOf(content.getTextIconSeparator());
            } else {
                ValueOf10 = th;
            }
            if (content != null || (infoIcon = content.getInfoIcon()) == null || (position2 = infoIcon.getPosition()) == null) {
                Name2 = th;
            } else {
                Name2 = position2.name();
            }
            in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition floatyWidgetPositionC = y.C(Name2);
            if (content != null || (subInfoIcon = content.getSubInfoIcon()) == null || (position = subInfoIcon.getPosition()) == null) {
                Name3 = th;
            } else {
                Name3 = position.name();
            }
            in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition floatyWidgetPositionC2 = y.C(Name3);
            NudgeCallOutViewModel$asDataModel$1$7 nudgeCallOutViewModel$asDataModel$1$7 = new NudgeCallOutViewModel$asDataModel$1$7(1, this, f.class, "onNudgeClick", "onNudgeClick(Ljava/lang/String;)V", 0);
            if (content != null || (containerStyle = content.getContainerStyle()) == null || (margin = containerStyle.getMargin()) == null) {
                lVar = th;
            } else {
                lVar = new l(margin.getStart(), margin.getTop(), margin.getEnd(), margin.getBottom());
            }
            autoHide = nudgeData.getAutoHide();
            if (autoHide != null) {
                aVar = new in.swiggy.dls.common_component_kit.model.a(autoHide.getHide(), autoHide.getDuration());
            } else {
                aVar = th;
            }
            if (businessLine2 == businessLine) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (content != null) {
                description = content.getDescription();
            } else {
                description = th;
            }
            doTextInfoV2C = g0.c(description);
            if (StringsKt.T(doTextInfoV2C.f79601a)) {
                r52 = th;
            } else {
                r52 = doTextInfoV2C;
            }
            if (infoIcon2 == null && (url3 = infoIcon2.getUrl()) != null && y.L(infoIcon2.getType(), infoIcon2.getUrl())) {
                r53 = url3;
            } else {
                r53 = th;
            }
            in.swiggy.dls.common_component_kit.model.k kVar3 = new in.swiggy.dls.common_component_kit.model.k(doTextInfoV2C2, doTextInfoV2C3, eVarK0, eVarK1, eVarK2, Boolean.valueOf(z4), gVar, gVar2, gVar3, color, iVar, r38, cornerRadius2, cVarU, cVarU2, ValueOf10, color2, floatyWidgetPositionC, floatyWidgetPositionC2, creativePositionInfo, nudgeCallOutViewModel$asDataModel$1$7, this.f46754d, lVar, aVar, z3, r52, r53, doTextInfoV2V, C, ValueOf5);
            this.f46763m = kVar3;
            return kVar3;
        }
        ?? backgroundColor2 = background != null ? background.getBackgroundColor() : th;
        backgroundDetailsV2 = background;
        int iB = M0().b();
        k kVar4 = this.f46759i;
        if (kVar4 == null) {
            Intrinsics.l("resourceService");
            throw th;
        }
        backgroundColor = in.swiggy.android.dlsutils.a.c(backgroundColor2, iB, new NudgeCallOutViewModel$asDataModel$1$defaultBackgroundColor$1(2, kVar4, k.class, "getColorFromAttr", "getColorFromAttr(II)I", 0));
        r38 = backgroundColor;
        if (content != null) {
            info = content.getInfo();
        } else {
            info = th;
        }
        DoTextInfoV2 doTextInfoV2C4 = g0.c(info);
        if (content != null) {
            subInfo = content.getSubInfo();
        } else {
            subInfo = th;
        }
        DoTextInfoV2 doTextInfoV2C5 = g0.c(subInfo);
        if (infoIcon2 != null) {
            url = infoIcon2.getUrl();
        } else {
            url = th;
        }
        in.swiggy.android.dls.imageloading.e eVarK3 = K0(url, false);
        if (media != null) {
            url2 = media.getUrl();
        } else {
            url2 = th;
        }
        if (businessLine2 == businessLine) {
            z = false;
        } else {
            z = false;
        }
        in.swiggy.android.dls.imageloading.e eVarK4 = K0(url2, z);
        if (backgroundDetailsV2 != null) {
            image = backgroundDetailsV2.getImage();
        } else {
            image = th;
        }
        if (businessLine2 == businessLine) {
            z2 = false;
        } else {
            z2 = false;
        }
        in.swiggy.android.dls.imageloading.e eVarK5 = K0(image, z2);
        in.swiggy.dls.common_component_kit.model.g gVar4 = new in.swiggy.dls.common_component_kit.model.g(iQ2, i2);
        if (numValueOf2 != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        ValueOf = Integer.valueOf(iIntValue);
        if (iIntValue <= 0) {
            ValueOf = th;
        }
        if (ValueOf != 0) {
            iIntValue2 = ValueOf.intValue();
        } else {
            iIntValue2 = iQ;
        }
        if (numValueOf != null) {
            iIntValue3 = numValueOf.intValue();
        } else {
            iIntValue3 = 0;
        }
        ValueOf2 = Integer.valueOf(iIntValue3);
        if (iIntValue3 <= 0) {
            ValueOf2 = th;
        }
        if (ValueOf2 != 0) {
            iIntValue4 = ValueOf2.intValue();
        } else {
            iIntValue4 = iQ;
        }
        in.swiggy.dls.common_component_kit.model.g gVar5 = new in.swiggy.dls.common_component_kit.model.g(iIntValue2, iIntValue4);
        if (ValueOf11 != 0) {
            iIntValue5 = ValueOf11.intValue();
        } else {
            iIntValue5 = 0;
        }
        ValueOf3 = Integer.valueOf(iIntValue5);
        if (iIntValue5 <= 0) {
            ValueOf3 = th;
        }
        if (ValueOf3 != 0) {
            iIntValue6 = ValueOf3.intValue();
        } else {
            iIntValue6 = iQ;
        }
        if (ValueOf12 != 0) {
            iIntValue7 = ValueOf12.intValue();
        } else {
            iIntValue7 = 0;
        }
        ValueOf4 = Integer.valueOf(iIntValue7);
        if (iIntValue7 <= 0) {
            ValueOf4 = th;
        }
        if (ValueOf4 != 0) {
            iIntValue8 = ValueOf4.intValue();
        } else {
            iIntValue8 = iQ;
        }
        in.swiggy.dls.common_component_kit.model.g gVar6 = new in.swiggy.dls.common_component_kit.model.g(iIntValue6, iIntValue8);
        if (backgroundDetailsV2 != null) {
            color = backgroundDetailsV2.getColor();
        } else {
            color = th;
        }
        if (backgroundDetailsV2 != null) {
            ValueOf5 = th;
        } else {
            ValueOf5 = th;
        }
        in.swiggy.dls.common_component_kit.model.i iVar2 = new in.swiggy.dls.common_component_kit.model.i((String) CollectionsKt.U(listJ), (String) CollectionsKt.c0(listJ), in.swiggy.android.tejas.commons.gradient.c.a(B));
        if (cornerRadius != 0) {
            ValueOf6 = Float.valueOf(cornerRadius.getTopLeft());
        } else {
            ValueOf6 = th;
        }
        if (cornerRadius != 0) {
            ValueOf7 = Float.valueOf(cornerRadius.getTopRight());
        } else {
            ValueOf7 = th;
        }
        if (cornerRadius != 0) {
            ValueOf8 = Float.valueOf(cornerRadius.getBottomLeft());
        } else {
            ValueOf8 = th;
        }
        if (cornerRadius != 0) {
            ValueOf9 = Float.valueOf(cornerRadius.getBottomRight());
        } else {
            ValueOf9 = th;
        }
        CornerRadius cornerRadius3 = new CornerRadius(ValueOf6, ValueOf7, ValueOf8, ValueOf9);
        in.swiggy.dls.common_component_kit.model.c cVarU3 = y.U(nudgeData.getCta());
        in.swiggy.dls.common_component_kit.model.c cVarU4 = y.U(secondaryCta);
        DoTextInfoV2 doTextInfoV2V2 = y.V(secondaryCta);
        if (secondaryCta != null) {
            C = th;
        } else {
            C = th;
        }
        if (content != null) {
            color2 = th;
        } else {
            color2 = th;
        }
        if (content != null) {
            Name = th;
        } else {
            Name = th;
        }
        if (Name != 0) {
            creativePositionInfoValueOf = CreativePositionInfo.valueOf(Name);
            if (creativePositionInfoValueOf == null) {
                creativePositionInfoValueOf = CreativePositionInfo.POSITION_INVALID;
            }
        } else {
            creativePositionInfoValueOf = CreativePositionInfo.POSITION_INVALID;
        }
        CreativePositionInfo creativePositionInfo2 = creativePositionInfoValueOf;
        if (content != null) {
            ValueOf10 = Boolean.valueOf(content.getTextIconSeparator());
        } else {
            ValueOf10 = th;
        }
        if (content != null) {
            Name2 = th;
        } else {
            Name2 = th;
        }
        in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition floatyWidgetPositionC3 = y.C(Name2);
        if (content != null) {
            Name3 = th;
        } else {
            Name3 = th;
        }
        in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition floatyWidgetPositionC4 = y.C(Name3);
        NudgeCallOutViewModel$asDataModel$1$7 nudgeCallOutViewModel$asDataModel$1$8 = new NudgeCallOutViewModel$asDataModel$1$7(1, this, f.class, "onNudgeClick", "onNudgeClick(Ljava/lang/String;)V", 0);
        if (content != null) {
            lVar = th;
        } else {
            lVar = th;
        }
        autoHide = nudgeData.getAutoHide();
        if (autoHide != null) {
            aVar = new in.swiggy.dls.common_component_kit.model.a(autoHide.getHide(), autoHide.getDuration());
        } else {
            aVar = th;
        }
        if (businessLine2 == businessLine) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (content != null) {
            description = content.getDescription();
        } else {
            description = th;
        }
        doTextInfoV2C = g0.c(description);
        if (StringsKt.T(doTextInfoV2C.f79601a)) {
            r52 = doTextInfoV2C;
        } else {
            r52 = th;
        }
        if (infoIcon2 == null) {
            r53 = th;
        } else {
            r53 = th;
        }
        in.swiggy.dls.common_component_kit.model.k kVar5 = new in.swiggy.dls.common_component_kit.model.k(doTextInfoV2C4, doTextInfoV2C5, eVarK3, eVarK4, eVarK5, Boolean.valueOf(z4), gVar4, gVar5, gVar6, color, iVar2, r38, cornerRadius3, cVarU3, cVarU4, ValueOf10, color2, floatyWidgetPositionC3, floatyWidgetPositionC4, creativePositionInfo2, nudgeCallOutViewModel$asDataModel$1$8, this.f46754d, lVar, aVar, z3, r52, r53, doTextInfoV2V2, C, ValueOf5);
        this.f46763m = kVar5;
        return kVar5;
    }

    public final in.swiggy.android.commons.utils.contextservice.c I0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f46760j;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.dls.imageloading.e K0(String str, boolean z) {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f46757g;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, this.f46753c, null, null, z, z && M0().h(), 254);
        i iVar = this.f46758h;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = i.c(iVar, 0, false, null, false, 30);
        if (str != null) {
            try {
                if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                    str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                }
            } catch (Exception unused) {
            }
            if (str != null) {
                return new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
            }
        }
        return null;
    }

    public final d0 M0() {
        d0 d0Var = this.f46756f;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.n) {
            return;
        }
        this.n = true;
        n.w(in.swiggy.android.commons.utils.f.a(), null, null, new NudgeCallOutViewModel$onImpression$1(this, null), 3);
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return M0().e(this.f46753c, null, this.b) == in.swiggy.android.dls.theme.ThemeType.DARK ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
    }

    public /* synthetic */ f(NudgeData nudgeData, String str, BusinessLine businessLine, int i2) {
        this(nudgeData, str, (i2 & 4) != 0 ? BusinessLine.Dineout : businessLine, NudgeVariant.NUDGE_CALLOUT_VARIANT_V1);
    }
}
