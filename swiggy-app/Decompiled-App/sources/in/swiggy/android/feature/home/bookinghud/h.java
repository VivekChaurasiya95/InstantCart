package in.swiggy.android.feature.home.bookinghud;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.foundation.lazy.layout.v0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PaymentSuccessData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridNBAWidgetV2Section;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAHeaderData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAHeaderIconData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBALiteMediaData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ActionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ItemData;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageCornerSize;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageSize;
import in.swiggy.dls.componentkit.basecrouton.models.NudgeVariant;
import in.swiggy.dls.componentkit.basecrouton.models.g0;
import in.swiggy.dls.componentkit.basecrouton.models.h0;
import in.swiggy.dls.componentkit.basecrouton.models.i0;
import in.swiggy.dls.componentkit.basecrouton.models.j0;
import in.swiggy.dls.componentkit.basecrouton.models.n0;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.p0;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.t;
import in.swiggy.dls.componentkit.basecrouton.models.t0;
import in.swiggy.dls.componentkit.basecrouton.models.u0;
import in.swiggy.dls.componentkit.basecrouton.models.v;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f49001a;
    public final in.swiggy.android.commonsui.utils.dls.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f49002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f49003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f49004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f49007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f49008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f49009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CardGrid f49010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BusinessLine f49011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.discovery.pageviewmodels.e f49012m;
    public final LinkedHashSet n;
    public final LinkedHashSet o;
    public final LinkedHashSet p;
    public final LinkedHashSet q;
    public final Lazy r;

    public h(dagger.a aVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, p pVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, k kVar, d0 d0Var, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        jVar.getClass();
        iVar.getClass();
        pVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        aVar3.getClass();
        kVar.getClass();
        d0Var.getClass();
        iFeatureFlags.getClass();
        this.f49001a = aVar;
        this.b = jVar;
        this.f49002c = iVar;
        this.f49003d = pVar;
        this.f49004e = sharedPreferences;
        this.f49005f = aVar2;
        this.f49006g = aVar3;
        this.f49007h = kVar;
        this.f49008i = d0Var;
        this.f49009j = iFeatureFlags;
        this.f49011l = BusinessLine.Dineout;
        this.n = new LinkedHashSet();
        this.o = new LinkedHashSet();
        this.p = new LinkedHashSet();
        this.q = new LinkedHashSet();
        this.r = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 27));
    }

    public static Integer a(Dimension dimension) {
        if (dimension != null) {
            if (dimension.getType() != DimensionType.TYPE_ABSOLUTE || dimension.getValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                dimension = null;
            }
            if (dimension != null) {
                return Integer.valueOf((int) dimension.getValue());
            }
        }
        return null;
    }

    public static boolean c(String str) {
        return StringsKt.K(str, "cross", true) || StringsKt.K(str, "close", true);
    }

    public static Float h(CornerRadius cornerRadius) {
        if (cornerRadius != null && cornerRadius.getTopLeft() == cornerRadius.getTopRight() && cornerRadius.getTopLeft() == cornerRadius.getBottomLeft() && cornerRadius.getTopLeft() == cornerRadius.getBottomRight()) {
            return Float.valueOf(cornerRadius.getTopLeft());
        }
        return null;
    }

    public final in.swiggy.android.dls.imageloading.a b() {
        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.b, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(this.f49002c, null, null, 3));
    }

    /* JADX WARN: Code duplicated, block: B:130:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:202:0x031f  */
    /* JADX WARN: Code duplicated, block: B:226:0x0381  */
    /* JADX WARN: Code duplicated, block: B:283:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:328:0x0550  */
    /* JADX WARN: Code duplicated, block: B:90:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ActionData$PrimaryButton] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55, types: [in.swiggy.android.tejas.commons.listing.grid.model.Dimension] */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58, types: [in.swiggy.android.tejas.commons.listing.grid.model.Dimension] */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61, types: [in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ActionData$PrimaryButton] */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ActionData$ActionImage] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [in.swiggy.dls.componentkit.basecrouton.models.p0] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [in.swiggy.dls.componentkit.basecrouton.models.p0] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r15v10, types: [in.swiggy.dls.componentkit.basecrouton.models.p0] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [in.swiggy.dls.componentkit.basecrouton.models.p0] */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6, types: [in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo] */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [in.swiggy.dls.componentkit.basecrouton.models.g0] */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v8, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r39v0, types: [in.swiggy.android.feature.home.bookinghud.h, java.lang.Object] */
    public final void d() {
        Object failure;
        Long lS0;
        Object obj;
        Set set;
        Object aVar;
        ?? r10;
        Pair pair;
        ?? d0Var;
        in.swiggy.dls.componentkit.basecrouton.models.a aVar2;
        u0 u0Var;
        Function0 bVar;
        boolean z;
        TextInfoV2 text;
        String title;
        j0 j0Var;
        i0 i0Var;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        String id;
        String title2;
        AnalyticsData analytics;
        in.swiggy.android.tejas.feature.superbutton.model.a data;
        in.swiggy.android.tejas.feature.superbutton.model.a data2;
        CTA ctaB;
        String link;
        in.swiggy.android.tejas.feature.superbutton.model.a data3;
        CTA ctaB2;
        in.swiggy.android.tejas.feature.superbutton.model.a data4;
        CTA ctaB3;
        ?? p0Var;
        in.swiggy.dls.componentkit.basecrouton.models.b bVar2;
        CornerRadius cornerRadius;
        String id2;
        String title3;
        in.swiggy.android.tejas.feature.superbutton.model.a data5;
        CTA ctaB4;
        String link2;
        Object failure2;
        u uVar = null;
        String string = this.f49004e.getString("lastPaymentData", null);
        LinkedHashSet linkedHashSet = this.p;
        String str = "";
        if (string != null) {
            try {
                kotlin.k kVar = Result.b;
                failure = (PaymentSuccessData) m.t().a(string, PaymentSuccessData.class);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            PaymentSuccessData paymentSuccessData = (PaymentSuccessData) failure;
            if (paymentSuccessData != null) {
                String value = this.f49009j.getValue("payment_success_crouton_display_time");
                if (System.currentTimeMillis() - paymentSuccessData.getTime() < ((value == null || (lS0 = StringsKt.s0(10, value)) == null) ? Long.parseLong(ComposeSessionReplayConstants.CSS.WEIGHT_BLACK) : lS0.longValue()) * 1000) {
                    in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f49005f;
                    if (fVar.T()) {
                        String strT = fVar.t();
                        if (strT == null) {
                            strT = "";
                        }
                        if (strT.equals(paymentSuccessData.getUserId())) {
                            String restaurantId = paymentSuccessData.getRestaurantId();
                            if (StringsKt.T(restaurantId)) {
                                restaurantId = null;
                            }
                            if (restaurantId != null) {
                                linkedHashSet.add(restaurantId);
                            }
                        }
                    }
                }
            }
        }
        in.swiggy.android.discovery.pageviewmodels.e eVar = this.f49012m;
        if (eVar != null) {
            CardGrid cardGrid = this.f49010k;
            if (cardGrid != null) {
                GridWidgetItem widgetItem = cardGrid.getWidgetItem();
                GridNBAWidgetV2Section gridNBAWidgetV2Section = widgetItem instanceof GridNBAWidgetV2Section ? (GridNBAWidgetV2Section) widgetItem : null;
                if (gridNBAWidgetV2Section != null) {
                    GridLayout layout = cardGrid.getLayout();
                    List<NBAWidgetV2ItemData> info = gridNBAWidgetV2Section.getData().getInfo();
                    ArrayList arrayList = new ArrayList();
                    final int i2 = 0;
                    Set set2 = linkedHashSet;
                    for (Object obj2 : info) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            a0.p();
                            throw null;
                        }
                        final NBAWidgetV2ItemData nBAWidgetV2ItemData = (NBAWidgetV2ItemData) obj2;
                        NBAWidgetV2ActionData action = nBAWidgetV2ItemData.getAction();
                        ?? r0 = action instanceof NBAWidgetV2ActionData.PrimaryButton ? (NBAWidgetV2ActionData.PrimaryButton) action : uVar;
                        if (r0 == 0 || (data5 = r0.getData()) == null || (ctaB4 = data5.b()) == null || (link2 = ctaB4.getLink()) == null || StringsKt.T(link2)) {
                            obj = uVar;
                        } else {
                            try {
                                kotlin.k kVar3 = Result.b;
                                failure2 = Uri.parse(link2);
                            } catch (Throwable th2) {
                                kotlin.k kVar4 = Result.b;
                                failure2 = new Result.Failure(th2);
                            }
                            if (failure2 instanceof Result.Failure) {
                                failure2 = uVar;
                            }
                            Uri uri = (Uri) failure2;
                            if (uri != null && Intrinsics.e(uri.getScheme(), "swiggydiners") && Intrinsics.e(uri.getHost(), "pay")) {
                                List<String> pathSegments = uri.getPathSegments();
                                pathSegments.getClass();
                                String str2 = (String) CollectionsKt.firstOrNull(pathSegments);
                                if (str2 != null) {
                                    boolean zT = StringsKt.T(str2);
                                    obj = str2;
                                    if (zT) {
                                        obj = uVar;
                                    }
                                } else {
                                    obj = uVar;
                                }
                            } else {
                                obj = uVar;
                            }
                        }
                        if (obj == null || !set2.contains(obj)) {
                            CTA cta = nBAWidgetV2ItemData.getCta();
                            Object link3 = cta != null ? cta.getLink() : uVar;
                            NBAWidgetV2ActionData action2 = nBAWidgetV2ItemData.getAction();
                            ?? r11 = action2 instanceof NBAWidgetV2ActionData.ActionImage ? (NBAWidgetV2ActionData.ActionImage) action2 : uVar;
                            if ((nBAWidgetV2ItemData.getAction() == null || (r11 != 0 && c(r11.getData().getId()))) && (this.o.contains(Integer.valueOf(i2)) || (link3 != null && this.n.contains(link3)))) {
                                set = set2;
                                str = str;
                                cardGrid = cardGrid;
                                layout = layout;
                                aVar = null;
                            } else {
                                TextInfoV2 title4 = nBAWidgetV2ItemData.getTitle();
                                ?? title5 = title4 != null ? title4.getTitle() : uVar;
                                if (title5 == 0) {
                                    title5 = str;
                                }
                                if (StringsKt.T(title5)) {
                                    set = set2;
                                    str = str;
                                    cardGrid = cardGrid;
                                    layout = layout;
                                    aVar = uVar;
                                } else {
                                    TextInfoV2 subTitle = nBAWidgetV2ItemData.getSubTitle();
                                    if (subTitle == null || (title3 = subTitle.getTitle()) == null) {
                                        r10 = uVar;
                                    } else {
                                        boolean zT2 = StringsKt.T(title3);
                                        r10 = title3;
                                        if (zT2) {
                                            r10 = uVar;
                                        }
                                    }
                                    if (r10 != 0) {
                                        TextInfoV2 subTitle2 = nBAWidgetV2ItemData.getSubTitle();
                                        o0 o0Var = new o0(r10, subTitle2 != null ? g(subTitle2) : uVar);
                                        TextInfoV2 title6 = nBAWidgetV2ItemData.getTitle();
                                        pair = new Pair(new r0(o0Var), new o0(title5, title6 != null ? g(title6) : uVar));
                                    } else {
                                        TextInfoV2 title7 = nBAWidgetV2ItemData.getTitle();
                                        pair = new Pair(new r0(new o0(title5, title7 != null ? g(title7) : uVar)), uVar);
                                    }
                                    r0 r0Var = (r0) pair.f87263a;
                                    o0 o0Var2 = (o0) pair.b;
                                    NBALiteMediaData media = nBAWidgetV2ItemData.getMedia();
                                    if (media == null || (id2 = media.getId()) == null) {
                                        d0Var = uVar;
                                    } else {
                                        boolean zT3 = StringsKt.T(id2);
                                        ?? r1 = id2;
                                        if (zT3) {
                                            r1 = uVar;
                                        }
                                        if (r1 != 0) {
                                            in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(r1, in.swiggy.android.commonsui.utils.dls.j.b(this.b, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f49002c, 0, false, null, false, 31));
                                            LeadingImageSize leadingImageSize = LeadingImageSize.LARGE;
                                            LeadingImageCornerSize leadingImageCornerSize = LeadingImageCornerSize.MEDIUM;
                                            Integer numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_booking_hud_image_placeholder);
                                            NBALiteMediaData media2 = nBAWidgetV2ItemData.getMedia();
                                            Integer numA = a(media2 != null ? media2.getWidth() : uVar);
                                            NBALiteMediaData media3 = nBAWidgetV2ItemData.getMedia();
                                            Integer numA2 = a(media3 != null ? media3.getHeight() : uVar);
                                            NBALiteMediaData media4 = nBAWidgetV2ItemData.getMedia();
                                            Float fH = h(media4 != null ? media4.getCornerRadius() : uVar);
                                            NBALiteMediaData media5 = nBAWidgetV2ItemData.getMedia();
                                            ?? strokeWidth = media5 != null ? media5.getStrokeWidth() : uVar;
                                            NBALiteMediaData media6 = nBAWidgetV2ItemData.getMedia();
                                            d0Var = new in.swiggy.dls.componentkit.basecrouton.models.d0(eVar2, leadingImageSize, leadingImageCornerSize, false, numValueOf, numA, numA2, fH, strokeWidth, e(media6 != null ? media6.getStrokeColor() : uVar));
                                        } else {
                                            d0Var = uVar;
                                        }
                                    }
                                    CTA cta2 = nBAWidgetV2ItemData.getCta();
                                    Object link4 = cta2 != null ? cta2.getLink() : uVar;
                                    NBAWidgetV2ActionData action3 = nBAWidgetV2ItemData.getAction();
                                    ?? r12 = action3 instanceof NBAWidgetV2ActionData.PrimaryButton ? (NBAWidgetV2ActionData.PrimaryButton) action3 : uVar;
                                    if (r12 == 0 || (data4 = r12.getData()) == null || (ctaB3 = data4.b()) == null) {
                                        cardGrid = cardGrid;
                                        layout = layout;
                                        aVar2 = null;
                                    } else {
                                        CtaMetaInfo meta = ctaB3.getMeta();
                                        String strE = e(meta != null ? meta.getCtaTextColor() : uVar);
                                        if (strE == null) {
                                            p0Var = uVar;
                                        } else {
                                            ?? r26 = !StringsKt.T(strE) ? strE : uVar;
                                            if (r26 != 0) {
                                                p0Var = new p0(null, null, false, r26, 15);
                                            } else {
                                                p0Var = uVar;
                                            }
                                        }
                                        CtaMetaInfo meta2 = ctaB3.getMeta();
                                        ?? paddingInfo = meta2 != null ? meta2.getPaddingInfo() : uVar;
                                        AnalyticsData analytics2 = ctaB3.getAnalytics();
                                        if (analytics2 == null) {
                                            analytics2 = r12.getData().a();
                                        }
                                        AnalyticsData analyticsData = analytics2;
                                        String text2 = ctaB3.getText();
                                        if (text2 != null) {
                                            str = text2;
                                        }
                                        o0 o0Var3 = new o0(str, p0Var);
                                        CtaMetaInfo meta3 = ctaB3.getMeta();
                                        String strE2 = e(meta3 != null ? meta3.getCtaBgColor() : null);
                                        String strC = r12.getData().c();
                                        if (strC == null) {
                                            bVar2 = null;
                                        } else {
                                            if (StringsKt.T(strC)) {
                                                strC = null;
                                            }
                                            if (strC != null) {
                                                bVar2 = new in.swiggy.dls.componentkit.basecrouton.models.b(strC, b());
                                            } else {
                                                bVar2 = null;
                                            }
                                        }
                                        in.swiggy.dls.componentkit.basecrouton.models.c cVar = paddingInfo != 0 ? new in.swiggy.dls.componentkit.basecrouton.models.c(paddingInfo.getStart(), paddingInfo.getEnd(), paddingInfo.getTop(), paddingInfo.getBottom()) : null;
                                        CtaMetaInfo meta4 = ctaB3.getMeta();
                                        Integer numA3 = a(meta4 != null ? meta4.getHeight() : null);
                                        CtaMetaInfo meta5 = ctaB3.getMeta();
                                        Float fValueOf = (meta5 == null || (cornerRadius = meta5.getCornerRadius()) == null) ? null : Float.valueOf(cornerRadius.getTopLeft());
                                        CtaMetaInfo meta6 = ctaB3.getMeta();
                                        String strE3 = e(meta6 != null ? meta6.getCtaBorderColor() : null);
                                        aVar2 = new in.swiggy.dls.componentkit.basecrouton.models.a(o0Var3, null, new in.swiggy.android.feature.collection.compose.b(2, this, analyticsData, ctaB3), null, strE2, bVar2, numA3, cVar, fValueOf, (strE3 == null || StringsKt.T(strE3)) ? null : strE3, true);
                                    }
                                    NBAWidgetV2ActionData action4 = nBAWidgetV2ItemData.getAction();
                                    NBAWidgetV2ActionData.ActionImage actionImage = action4 instanceof NBAWidgetV2ActionData.ActionImage ? (NBAWidgetV2ActionData.ActionImage) action4 : null;
                                    if (r12 != 0) {
                                        u0Var = null;
                                    } else if (actionImage != null) {
                                        String id3 = actionImage.getData().getId();
                                        v0 v0Var = c(id3) ? v.f80159c : t.f80151c;
                                        if (Intrinsics.e(v0Var, v.f80159c)) {
                                            final int i4 = 0;
                                            bVar = new Function0(this) { // from class: in.swiggy.android.feature.home.bookinghud.g
                                                public final /* synthetic */ h b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    String link5;
                                                    int i5 = i4;
                                                    int i6 = i2;
                                                    NBAWidgetV2ItemData nBAWidgetV2ItemData2 = nBAWidgetV2ItemData;
                                                    h hVar = this.b;
                                                    switch (i5) {
                                                        case 0:
                                                            CTA cta3 = nBAWidgetV2ItemData2.getCta();
                                                            hVar.f(cta3 != null ? cta3.getAnalytics() : null);
                                                            CTA cta4 = nBAWidgetV2ItemData2.getCta();
                                                            link5 = cta4 != null ? cta4.getLink() : null;
                                                            if (link5 == null || StringsKt.T(link5)) {
                                                                hVar.o.add(Integer.valueOf(i6));
                                                            } else {
                                                                hVar.n.add(link5);
                                                            }
                                                            hVar.d();
                                                            break;
                                                        default:
                                                            CTA cta5 = nBAWidgetV2ItemData2.getCta();
                                                            hVar.f(cta5 != null ? cta5.getAnalytics() : null);
                                                            CTA cta6 = nBAWidgetV2ItemData2.getCta();
                                                            link5 = cta6 != null ? cta6.getLink() : null;
                                                            if (link5 == null || StringsKt.T(link5)) {
                                                                hVar.o.add(Integer.valueOf(i6));
                                                            } else {
                                                                hVar.n.add(link5);
                                                            }
                                                            hVar.d();
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            z = true;
                                        } else {
                                            z = true;
                                            bVar = new in.swiggy.android.feature.home.b(1, (Object) this, nBAWidgetV2ItemData);
                                        }
                                        String str3 = (StringsKt.T(id3) || c(id3) || StringsKt.K(id3, "chevron", z)) ? null : id3;
                                        u0Var = new u0(v0Var, bVar, str3 != null ? new t0(str3, b(), a(actionImage.getData().getWidth()), a(actionImage.getData().getHeight()), h(actionImage.getData().getCornerRadius())) : null);
                                    } else {
                                        final int i5 = 1;
                                        u0Var = new u0(v.f80159c, new Function0(this) { // from class: in.swiggy.android.feature.home.bookinghud.g
                                            public final /* synthetic */ h b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                String link5;
                                                int i6 = i5;
                                                int i7 = i2;
                                                NBAWidgetV2ItemData nBAWidgetV2ItemData2 = nBAWidgetV2ItemData;
                                                h hVar = this.b;
                                                switch (i6) {
                                                    case 0:
                                                        CTA cta3 = nBAWidgetV2ItemData2.getCta();
                                                        hVar.f(cta3 != null ? cta3.getAnalytics() : null);
                                                        CTA cta4 = nBAWidgetV2ItemData2.getCta();
                                                        link5 = cta4 != null ? cta4.getLink() : null;
                                                        if (link5 == null || StringsKt.T(link5)) {
                                                            hVar.o.add(Integer.valueOf(i7));
                                                        } else {
                                                            hVar.n.add(link5);
                                                        }
                                                        hVar.d();
                                                        break;
                                                    default:
                                                        CTA cta5 = nBAWidgetV2ItemData2.getCta();
                                                        hVar.f(cta5 != null ? cta5.getAnalytics() : null);
                                                        CTA cta6 = nBAWidgetV2ItemData2.getCta();
                                                        link5 = cta6 != null ? cta6.getLink() : null;
                                                        if (link5 == null || StringsKt.T(link5)) {
                                                            hVar.o.add(Integer.valueOf(i7));
                                                        } else {
                                                            hVar.n.add(link5);
                                                        }
                                                        hVar.d();
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, 4);
                                    }
                                    NBAHeaderData header = nBAWidgetV2ItemData.getHeader();
                                    if (header == null || (text = header.getText()) == null || (title = text.getTitle()) == null) {
                                        i0Var = null;
                                    } else {
                                        String str4 = !StringsKt.T(title) ? title : null;
                                        if (str4 == null) {
                                            i0Var = null;
                                        } else {
                                            TextInfoV2 subText = header.getSubText();
                                            String str5 = (subText == null || (title2 = subText.getTitle()) == null || StringsKt.T(title2)) ? null : title2;
                                            NudgeVariant nudgeVariant = NudgeVariant.DINEOUT_HEADER;
                                            TextInfoV2 text3 = header.getText();
                                            String strE4 = e(text3 != null ? text3.getColor() : null);
                                            TextInfoV2 subText2 = header.getSubText();
                                            String strE5 = e(subText2 != null ? subText2.getColor() : null);
                                            TextInfoV2 text4 = header.getText();
                                            String strE6 = e(text4 != null ? text4.getBackgroundColor() : null);
                                            NBAHeaderIconData icon = header.getIcon();
                                            String strE7 = e(icon != null ? icon.getColor() : null);
                                            NBAHeaderIconData icon2 = header.getIcon();
                                            if (icon2 == null || (id = icon2.getId()) == null) {
                                                j0Var = null;
                                            } else {
                                                if (StringsKt.T(id)) {
                                                    id = null;
                                                }
                                                if (id != null) {
                                                    j0Var = new j0(id, b());
                                                } else {
                                                    j0Var = null;
                                                }
                                            }
                                            TextInfoV2 text5 = header.getText();
                                            i0Var = new i0(nudgeVariant, str4, str5, strE4, strE5, strE6, strE7, j0Var, (text5 == null || (font = text5.getFont()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
                                        }
                                    }
                                    CTA cta3 = nBAWidgetV2ItemData.getCta();
                                    if (cta3 == null || (analytics = cta3.getAnalytics()) == null) {
                                        analytics = (r12 == 0 || (data2 = r12.getData()) == null || (ctaB = data2.b()) == null) ? null : ctaB.getAnalytics();
                                        if (analytics == null) {
                                            analytics = (r12 == 0 || (data = r12.getData()) == null) ? null : data.a();
                                        }
                                    }
                                    if (r12 == 0 || (data3 = r12.getData()) == null || (ctaB2 = data3.b()) == null || (link = ctaB2.getLink()) == null) {
                                        CTA cta4 = nBAWidgetV2ItemData.getCta();
                                        link = cta4 != null ? cta4.getLink() : null;
                                        if (link == null) {
                                            link = "booking_hud_item";
                                        }
                                    }
                                    String strI = androidx.compose.ui.unit.a.i(i2, link, "_");
                                    aVar = new a(new in.swiggy.dls.componentkit.basecrouton.models.i(r0Var, o0Var2, (g0) d0Var, u0Var, aVar2, i0Var, (n0) null, new in.swiggy.dls.componentkit.basecrouton.models.d(null, null, link4 != null ? new in.swiggy.android.feature.collection.compose.b(3, this, nBAWidgetV2ItemData, link4) : null, null, 11), new h0(i0Var != null ? in.swiggy.dls.componentkit.basecrouton.models.g.f80025c : in.swiggy.dls.componentkit.basecrouton.models.f.f80020c), (Icon) null, (in.swiggy.android.dls.cardcontainer.a) null, (String) null, 7744), new in.swiggy.android.feature.collection.compose.b(4, this, analytics, strI), strI);
                                    set = set2;
                                }
                            }
                        } else {
                            set = set2;
                            str = str;
                            cardGrid = cardGrid;
                            layout = layout;
                            aVar = uVar;
                        }
                        if (aVar != null) {
                            arrayList.add(aVar);
                        }
                        i2 = i3;
                        set2 = set;
                        str = str;
                        cardGrid = cardGrid;
                        layout = layout;
                        uVar = null;
                    }
                    u uVar2 = uVar;
                    CardGrid cardGrid2 = cardGrid;
                    GridLayout gridLayout = layout;
                    if (arrayList.isEmpty()) {
                        uVar = uVar2;
                    } else {
                        ContainerStyle containerStyle = gridLayout.getContainerStyle();
                        b bVar3 = new b(arrayList, containerStyle.getContainerPadding(), gridLayout.getBorderStyle(), e(containerStyle.getContainerColor()), arrayList.size() == 1);
                        Padding widgetPadding = gridLayout.getWidgetPadding();
                        in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.feature.listing.factories.c) this.f49001a.get()).c(0, new GridEntity(cardGrid2.copy((16382 & 1) != 0 ? cardGrid2.header : null, (16382 & 2) != 0 ? cardGrid2.layout : GridLayout.copy$default(gridLayout, 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(containerStyle, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, widgetPadding.getTop(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, widgetPadding.getBottom()), null, null, null, null, null, null, null, null, 508, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16776943, null), (16382 & 4) != 0 ? cardGrid2.widgetItem : bVar3, (16382 & 8) != 0 ? cardGrid2.id : null, (16382 & 16) != 0 ? cardGrid2.footer : null, (16382 & 32) != 0 ? cardGrid2.type : null, (16382 & 64) != 0 ? cardGrid2.isMenuVisitable : false, (16382 & 128) != 0 ? cardGrid2.analytics : null, (16382 & 256) != 0 ? cardGrid2.animationConfig : null, (16382 & 512) != 0 ? cardGrid2.shouldUsePercTracker : false, (16382 & 1024) != 0 ? cardGrid2.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? cardGrid2.entityType : null, (16382 & 4096) != 0 ? cardGrid2.frequencyCapping : null, (16382 & 8192) != 0 ? cardGrid2.entityId : null), null, null, null, null, false, null, null, null, 510, null), EmptyList.f87280a, null, this.f49011l, null, null);
                        uVar = aVarC instanceof u ? (u) aVarC : uVar2;
                        if (uVar != null) {
                            uVar.init();
                        }
                    }
                }
            }
            eVar.invoke(uVar);
        }
    }

    public final String e(String str) {
        return in.swiggy.android.restaurantlistingpage.repeatitems.e.G(this.f49007h, str, this.f49008i.b());
    }

    public final void f(AnalyticsData analyticsData) {
        in.swiggy.android.overlays.trackCrouton.analytics.a aVar = (in.swiggy.android.overlays.trackCrouton.analytics.a) this.r.getF87262a();
        if (analyticsData == null) {
            CardGrid cardGrid = this.f49010k;
            analyticsData = cardGrid != null ? cardGrid.getAnalytics() : null;
        }
        aVar.a(analyticsData);
    }

    public final p0 g(TextInfoV2 textInfoV2) {
        DlsFontV2 dlsFontV2B0;
        String strE = e(textInfoV2.getColor());
        String str = (strE == null || StringsKt.T(strE)) ? null : strE;
        LabelFont font = textInfoV2.getFont();
        TextStyleV2 textStyleV2L0 = (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) == null) ? null : androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
        if (str == null && textStyleV2L0 == null) {
            return null;
        }
        return new p0(null, textStyleV2L0, false, str, 13);
    }
}
