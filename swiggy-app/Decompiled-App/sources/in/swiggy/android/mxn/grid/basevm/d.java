package in.swiggy.android.mxn.grid.basevm;

import android.view.View;
import androidx.compose.foundation.lazy.b0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.helpers.h;
import in.swiggy.android.mxn.grid.model.GridScrollEffectConfig$EffectType;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.viewmodels.y;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridStoryDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends in.swiggy.android.landingkit.viewmodels.a implements j, IScrollAnchor {
    public io.reactivex.d A;
    public final Lazy A0;
    public final boolean A1;
    public final boolean A2;
    public in.swiggy.android.mxn.grid.nativemxn.j B;
    public final y B2;
    public boolean C;
    public final Lazy C0;
    public int C1;
    public final Lazy C2;
    public WeakReference D;
    public final Lazy D2;
    public boolean E;
    public final boolean E2;
    public LambdaSubscriber F;
    public final boolean F2;
    public final CardGrid G;
    public final boolean G2;
    public boolean H;
    public final int H2;
    public final ArrayList I;
    public in.swiggy.android.widget.commons.grid.a I2;
    public final ObservableBoolean J;
    public boolean J2;
    public final ObservableField K;
    public final ObservableField K2;
    public final ObservableInt L;
    public final ObservableField L2;
    public final ObservableInt M;
    public final boolean M2;
    public final HashMap N;
    public final boolean N2;
    public final boolean O;
    public final Lazy O2;
    public final int P;
    public final Lazy P2;
    public final Padding Q;
    public final b Q2;
    public final in.swiggy.android.tejas.feature.home.model.f R;
    public final int R2;
    public final Lazy S;
    public final int S2;
    public final GridLayout T;
    public final Lazy T1;
    public final int T2;
    public final ThemeType U;
    public final Lazy U1;
    public final Lazy U2;
    public final ObservableBoolean V;
    public final ObservableBoolean V1;
    public final in.swiggy.android.mxn.grid.viewmodels.decorations.b V2;
    public final Lazy W;
    public final Lazy W1;
    public final in.swiggy.android.mxn.grid.viewmodels.decorations.a W2;
    public final Lazy X;
    public final Lazy X1;
    public in.swiggy.android.mxn.grid.helpers.a X2;
    public final Lazy Y;
    public final Padding Y1;
    public final ObservableBoolean Y2;
    public final Lazy Z;
    public final in.swiggy.android.widget.commons.cardheader.g Z1;
    public boolean Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridEntity f59351a;
    public final in.swiggy.android.widget.commons.cardheader.b a2;
    public boolean a3;
    public final in.swiggy.android.mvvm.e b;
    public final in.swiggy.android.widget.commons.cardheader.b b2;
    public boolean b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f59352c;
    public final Lazy c0;
    public final Lazy c1;
    public final ObservableBoolean c2;
    public boolean c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f59353d;
    public final ObservableInt d2;
    public boolean d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59354e;
    public final Lazy e1;
    public final boolean e2;
    public final Lazy e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f59355f;
    public final boolean f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f59356g;
    public final Lazy g1;
    public final boolean g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f59357h;
    public final boolean h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f59358i;
    public final in.swiggy.android.widget.commons.cardheader.c i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59359j;
    public final boolean j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59360k;
    public final boolean k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f59361l;
    public final int l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p f59362m;
    public final int m2;
    public final String n;
    public final int n2;
    public final io.reactivex.internal.disposables.a o;
    public final int o2;
    public final WidgetVariant p;
    public final Lazy p0;
    public final Lazy p1;
    public final int p2;
    public final String q;
    public final int q2;
    public final BusinessLine r;
    public final Padding r2;
    public final Map s;
    public final boolean s2;
    public final in.swiggy.android.dls.theme.ThemeType t;
    public GridLayoutOrientation t2;
    public final Function0 u;
    public final in.swiggy.android.mxn.grid.viewmodels.footer.a u2;
    public final HashMap v;
    public final int v2;
    public final HashMap w;
    public final int w2;
    public final in.swiggy.android.viewmodelfactoryutils.b x;
    public final Lazy x1;
    public final int x2;
    public final AnalyticsData y;
    public final boolean y1;
    public final int y2;
    public final ThemeCategories z;
    public final f z2;

    /* JADX WARN: Code duplicated, block: B:237:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:253:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:271:0x065a  */
    /* JADX WARN: Code duplicated, block: B:318:0x082f  */
    /* JADX WARN: Code duplicated, block: B:341:0x088b  */
    /* JADX WARN: Code duplicated, block: B:369:0x0911  */
    /* JADX WARN: Code duplicated, block: B:40:0x0153  */
    /* JADX WARN: Multi-variable type inference failed */
    public d(GridEntity gridEntity, in.swiggy.android.mvvm.e eVar, k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags, dagger.b bVar2, dagger.b bVar3, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, String str, io.reactivex.internal.disposables.a aVar2, WidgetVariant widgetVariant, String str2, BusinessLine businessLine, Map map, in.swiggy.android.dls.theme.ThemeType themeType, Function0 function0, HashMap map2, HashMap map3, in.swiggy.android.viewmodelfactoryutils.b bVar4, AnalyticsData analyticsData, ThemeCategories themeCategories, int i3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ThemeInfo defaultMode;
        ObservableField observableField;
        ThemeInfo defaultMode2;
        CTA cta;
        CTA action;
        WidgetBorder bottom;
        WidgetBorder top;
        ThemeInfo defaultMode3;
        HeaderStyling headerStyling;
        HeaderStyling headerStyling2;
        HeaderStyling headerStyling3;
        HeaderStyling headerStyling4;
        HeaderStyling headerStyling5;
        HeaderStyling headerStyling6;
        HeaderStyling headerStyling7;
        HeaderStyling headerStyling8;
        String leadingText;
        HeaderStyling headerStyling9;
        WidgetVariant widgetVariant2 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : widgetVariant;
        String str3 = (i3 & 131072) != 0 ? null : str2;
        Map map4 = (i3 & 524288) != 0 ? null : map;
        in.swiggy.android.dls.theme.ThemeType themeType2 = (i3 & 1048576) != 0 ? in.swiggy.android.dls.theme.ThemeType.LIGHT : themeType;
        HashMap map5 = (i3 & 8388608) != 0 ? null : map3;
        gridEntity.getClass();
        eVar.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        bVar3.getClass();
        cVar.getClass();
        kVar2.getClass();
        pVar.getClass();
        str.getClass();
        aVar2.getClass();
        businessLine.getClass();
        themeType2.getClass();
        bVar4.getClass();
        analyticsData.getClass();
        themeCategories.getClass();
        this.f59351a = gridEntity;
        this.b = eVar;
        this.f59352c = kVar;
        this.f59353d = dVar;
        this.f59354e = aVar;
        this.f59355f = bVar;
        this.f59356g = iFeatureFlags;
        this.f59357h = bVar2;
        this.f59358i = bVar3;
        this.f59359j = i2;
        this.f59360k = cVar;
        this.f59361l = kVar2;
        this.f59362m = pVar;
        this.n = str;
        this.o = aVar2;
        this.p = widgetVariant2;
        this.q = str3;
        this.r = businessLine;
        this.s = map4;
        this.t = themeType2;
        this.u = function0;
        this.v = map2;
        this.w = map5;
        this.x = bVar4;
        this.y = analyticsData;
        this.z = themeCategories;
        this.D = new WeakReference(null);
        int i4 = 1;
        this.E = true;
        CardGrid data = this.f59351a.getData();
        this.G = data;
        data.getId();
        this.I = new ArrayList();
        int i5 = 0;
        this.J = new ObservableBoolean(false);
        this.K = new ObservableField(new in.swiggy.android.mxn.grid.model.b(GridScrollEffectConfig$EffectType.NONE));
        this.L = new ObservableInt(-1);
        this.M = new ObservableInt(0);
        this.N = new HashMap();
        if ((map2 != null ? (WidgetVariant) map2.get(q.a(u.class)) : null) == WidgetVariant.VARIANT_AI_BOT) {
            z = true;
        } else {
            if ((map2 != null ? (WidgetVariant) map2.get(q.a(u.class)) : null) == WidgetVariant.VARIANT_DO_DIGITAL_MENU) {
                z = true;
            } else {
                if ((map2 != null ? (WidgetVariant) map2.get(q.a(u.class)) : null) == WidgetVariant.VARIANT_IM_REELS) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        this.O = z;
        k kVar3 = this.f59352c;
        int i6 = themeCategories == ThemeCategories.THEME_GOURMET ? in.swiggy.android.commonsui.ui.f.darker_dialog_bg_color : (z || themeType2 == in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT || themeType2 == in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK) ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.commonsui.ui.f.white;
        this.P = kVar3.a(i6);
        GridHeaderData header = data.getHeader();
        Padding padding = (header == null || (headerStyling9 = header.getHeaderStyling()) == null || (padding = headerStyling9.getPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        this.Q = padding;
        GridHeaderData header2 = data.getHeader();
        String str4 = "";
        String title = (header2 == null || (title = header2.getTitle()) == null) ? "" : title;
        GridHeaderData header3 = data.getHeader();
        String subtitle = (header3 == null || (subtitle = header3.getSubtitle()) == null) ? "" : subtitle;
        GridHeaderData header4 = data.getHeader();
        String imageId = (header4 == null || (imageId = header4.getImageId()) == null) ? "" : imageId;
        GridHeaderData header5 = data.getHeader();
        Integer titleSize = header5 != null ? header5.getTitleSize() : null;
        GridHeaderData header6 = data.getHeader();
        if (header6 != null && (leadingText = header6.getLeadingText()) != null) {
            str4 = leadingText;
        }
        GridHeaderData header7 = data.getHeader();
        Integer subtitleSize = (header7 == null || (headerStyling8 = header7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
        GridHeaderData header8 = data.getHeader();
        String titleColor = (header8 == null || (headerStyling7 = header8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
        GridHeaderData header9 = data.getHeader();
        String subtitleColor = (header9 == null || (headerStyling6 = header9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
        GridHeaderData header10 = data.getHeader();
        LabelFont titleTypography = (header10 == null || (headerStyling5 = header10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
        GridHeaderData header11 = data.getHeader();
        LabelFont subtitleTypography = (header11 == null || (headerStyling4 = header11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
        GridHeaderData header12 = data.getHeader();
        Integer subtitleTopPadding = (header12 == null || (headerStyling3 = header12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
        GridHeaderData header13 = data.getHeader();
        boolean showSeparator = (header13 == null || (headerStyling2 = header13.getHeaderStyling()) == null) ? false : headerStyling2.getShowSeparator();
        GridHeaderData header14 = data.getHeader();
        ItemStyle imageStyle = (header14 == null || (headerStyling = header14.getHeaderStyling()) == null) ? null : headerStyling.getImageStyle();
        GridHeaderData header15 = data.getHeader();
        boolean hideHeader = header15 != null ? header15.getHideHeader() : false;
        GridHeaderData header16 = data.getHeader();
        in.swiggy.android.tejas.feature.home.model.f fVar = new in.swiggy.android.tejas.feature.home.model.f(title, subtitle, imageId, padding, titleSize, str4, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, imageStyle, hideHeader, header16 != null ? header16.getSubtitleSuffixIcon() : null, 16384);
        this.R = fVar;
        this.S = LazyKt.lazy(new b(this, 25));
        GridLayout layout = data.getLayout();
        this.T = layout;
        WidgetTheme widgetTheme = data.getLayout().getWidgetTheme();
        ThemeType themeType3 = (widgetTheme == null || (defaultMode3 = widgetTheme.getDefaultMode()) == null || (themeType3 = defaultMode3.getThemeType()) == null) ? ThemeType.THEME_TYPE_LIGHT : themeType3;
        this.U = themeType3;
        this.V = new ObservableBoolean(layout.getSeparatorConfig() != null);
        this.W = LazyKt.lazy(new b(this, 9));
        this.X = LazyKt.lazy(new b(this, 17));
        this.Y = LazyKt.lazy(new b(this, 18));
        this.Z = LazyKt.lazy(new b(this, 19));
        this.c0 = LazyKt.lazy(new b(this, 20));
        this.p0 = LazyKt.lazy(new b(this, 21));
        this.A0 = LazyKt.lazy(new b(this, 22));
        this.C0 = LazyKt.lazy(new b(this, 23));
        this.c1 = LazyKt.lazy(new b(this, 24));
        this.e1 = LazyKt.lazy(new b(this, 26));
        this.g1 = LazyKt.lazy(new b(this, i5));
        this.p1 = LazyKt.lazy(new b(this, i4));
        this.x1 = LazyKt.lazy(new b(this, 2));
        WidgetBorderStyle borderStyle = layout.getBorderStyle();
        this.y1 = ((borderStyle == null || (top = borderStyle.getTop()) == null) ? 0.0f : top.getHeight()) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        WidgetBorderStyle borderStyle2 = layout.getBorderStyle();
        this.A1 = ((borderStyle2 == null || (bottom = borderStyle2.getBottom()) == null) ? 0.0f : bottom.getHeight()) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.T1 = LazyKt.lazy(new b(this, 3));
        this.U1 = LazyKt.lazy(new b(this, 4));
        this.V1 = new ObservableBoolean(false);
        this.W1 = LazyKt.lazy(new b(this, 5));
        this.X1 = LazyKt.lazy(new b(this, 6));
        Padding containerPadding = layout.getContainerStyle().getContainerPadding();
        this.Y1 = containerPadding;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f59360k;
        k kVar4 = this.f59352c;
        in.swiggy.android.commonsui.view.fonts.d dVar2 = this.f59353d;
        int iI0 = I0(padding.getBottom());
        int iI1 = I0(padding.getLeft());
        int iI2 = I0(padding.getTop());
        int iI3 = I0(padding.getRight());
        BusinessLine businessLine2 = this.r;
        IFeatureFlags iFeatureFlags2 = this.f59356g;
        in.swiggy.android.dls.theme.ThemeType themeType4 = this.t;
        BusinessLine businessLine3 = this.r;
        BusinessLine businessLine4 = BusinessLine.Dineout;
        this.Z1 = new in.swiggy.android.widget.commons.cardheader.g(fVar, cVar2, kVar4, dVar2, iI0, iI1, iI2, iI3, businessLine2, iFeatureFlags2, (businessLine3 == businessLine4 && in.swiggy.android.foodcartcommons.services.c.F(themeType4)) ? themeType4 : null);
        float f2 = this.Q.getRight() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : 16.0f;
        GridHeaderData header17 = this.G.getHeader();
        CollapseConfig collapseConfig = header17 != null ? header17.getCollapseConfig() : null;
        GridHeaderData header18 = this.G.getHeader();
        CTA action2 = header18 != null ? header18.getAction() : null;
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f59354e;
        String str5 = this.n;
        String id = this.G.getId();
        in.swiggy.android.dls.theme.ThemeType themeType5 = this.t;
        CollapseConfig collapseConfig2 = collapseConfig;
        this.a2 = new in.swiggy.android.widget.commons.cardheader.b(action2, id, aVar3, str5, f2, collapseConfig2, new b(this, 7), null, this.f59355f, this.f59352c, this.f59360k, this.r, themeType3, (this.r == businessLine4 && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null, false, false, 98564);
        FooterEntity footer = this.G.getFooter();
        this.b2 = new in.swiggy.android.widget.commons.cardheader.b(footer != null ? footer.getCta() : null, this.G.getId(), this.f59354e, this.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, this.f59355f, this.f59352c, null, null, themeType3, null, false, false, 121316);
        ObservableBoolean observableBoolean = collapseConfig2 != null ? new ObservableBoolean(collapseConfig2.isCollapsed()) : null;
        this.c2 = observableBoolean;
        this.d2 = new ObservableInt((observableBoolean == null || !observableBoolean.b) ? 0 : 8);
        boolean z6 = this.R.c() != null;
        this.e2 = z6;
        this.f2 = (!com.google.android.play.core.appupdate.b.v0(this.R.m()) || z6 || this.R.a()) ? false : true;
        GridHeaderData header19 = this.G.getHeader();
        if ((header19 != null ? header19.getAction() : null) == null) {
            z2 = false;
        } else {
            GridHeaderData header20 = this.G.getHeader();
            if (x.q((header20 == null || (action = header20.getAction()) == null) ? null : action.getType(), CTAData.TYPE_TRANSITION, true)) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        this.g2 = z2;
        FooterEntity footer2 = this.G.getFooter();
        if ((footer2 != null ? footer2.getCta() : null) == null) {
            z3 = false;
        } else {
            FooterEntity footer3 = this.G.getFooter();
            if (x.q((footer3 == null || (cta = footer3.getCta()) == null) ? null : cta.getType(), CTAData.TYPE_TRANSITION, true)) {
                z3 = false;
            } else {
                z3 = true;
            }
        }
        this.h2 = z3;
        this.i2 = new in.swiggy.android.widget.commons.cardheader.c(this.f59360k, new BaseGridCardViewModel$container$1(this), I0(containerPadding.getTop()), I0(containerPadding.getBottom()));
        boolean z7 = (this.f59351a.getData().getWidgetItem() instanceof GridCollectionDiscoveryCardSection) || (this.f59351a.getData().getWidgetItem() instanceof GridStoryDiscoveryCardSection);
        this.j2 = z7;
        if (!this.T.getShouldSnap() || z7) {
            z4 = false;
        } else {
            AutoscrollConfig autoscrollConfig = this.G.getLayout().getAutoscrollConfig();
            if ((autoscrollConfig != null ? autoscrollConfig.getAutoScollType() : null) != AutoscrollType.CONTINUOUS) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        this.k2 = z4;
        this.l2 = I0(this.T.getItemSpacing());
        this.m2 = I0(this.T.getLineSpacing());
        this.n2 = I0(containerPadding.getLeft());
        this.o2 = I0(containerPadding.getRight());
        this.p2 = this.T.getRows();
        this.q2 = this.T.getColumns();
        Padding widgetPadding = this.T.getWidgetPadding();
        this.r2 = widgetPadding;
        this.s2 = true;
        this.t2 = GridLayoutOrientation.DEFAULT;
        CardGrid cardGrid = this.G;
        this.u2 = new in.swiggy.android.mxn.grid.viewmodels.footer.a(cardGrid.getFooter(), cardGrid.getId(), this.f59354e, this.f59360k, new c(this, 0), this.n);
        this.v2 = I0(widgetPadding.getLeft());
        this.w2 = I0(widgetPadding.getTop());
        this.x2 = I0(widgetPadding.getRight());
        this.y2 = I0(widgetPadding.getBottom());
        in.swiggy.android.mvvm.e eVar2 = this.b;
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f59360k;
        k kVar5 = this.f59352c;
        in.swiggy.android.analytics.interfaces.a aVar4 = this.f59354e;
        String str6 = this.n;
        p pVar2 = this.f59362m;
        io.reactivex.internal.disposables.a aVar5 = this.o;
        WidgetVariant widgetVariant3 = this.p;
        BusinessLine businessLine5 = this.r;
        BaseGridCardViewModel$sectionVMFactoryV2$1 baseGridCardViewModel$sectionVMFactoryV2$1 = new BaseGridCardViewModel$sectionVMFactoryV2$1(this);
        BaseGridCardViewModel$sectionVMFactoryV2$2 baseGridCardViewModel$sectionVMFactoryV2$2 = new BaseGridCardViewModel$sectionVMFactoryV2$2(this);
        RequestContextMetadata contextMetadata = this.f59351a.getContextMetadata();
        Map<String, String> metaData = contextMetadata != null ? contextMetadata.getMetaData() : null;
        Map map6 = this.s;
        Function0 function1 = this.u;
        HashMap map7 = this.v;
        boolean z8 = z7;
        HashMap map8 = this.w;
        WidgetTheme widgetTheme2 = this.G.getLayout().getWidgetTheme();
        ThemeInfo defaultMode4 = widgetTheme2 != null ? widgetTheme2.getDefaultMode() : null;
        h hVar = this instanceof h ? (h) this : null;
        RequestContextMetadata contextMetadata2 = this.f59351a.getContextMetadata();
        this.z2 = new f(eVar2, cVar3, kVar5, aVar4, str6, pVar2, aVar5, widgetVariant3, businessLine5, baseGridCardViewModel$sectionVMFactoryV2$1, baseGridCardViewModel$sectionVMFactoryV2$2, metaData, map6, function1, map7, map8, defaultMode4, hVar, contextMetadata2 != null ? contextMetadata2.getHighPriorityMetaData() : null, new b(this, 8), this.z);
        boolean z9 = (this.T.getHorizontalScrollEnabled() || this.T.getShouldSnap()) && !z8;
        this.A2 = z9;
        this.B2 = new y(this.T.getScrollBarInfo(), this.f59352c, this.f59360k, z9 && this.T.getScrollDotIndicator() == null);
        b bVar5 = new b(this, 10);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.C2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) bVar5);
        this.D2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new b(this, 11));
        AutoscrollConfig autoscrollConfig2 = this.G.getLayout().getAutoscrollConfig();
        if (!Intrinsics.e(autoscrollConfig2 != null ? Boolean.valueOf(autoscrollConfig2.isEnabled()) : null, Boolean.TRUE) || this.j2) {
            z5 = false;
        } else {
            AutoscrollConfig autoscrollConfig3 = this.G.getLayout().getAutoscrollConfig();
            if ((autoscrollConfig3 != null ? autoscrollConfig3.getAutoScollType() : null) == AutoscrollType.CONTINUOUS || ((in.swiggy.android.commons.utils.contextservice.b) this.f59360k).L()) {
                z5 = false;
            } else {
                z5 = true;
            }
        }
        this.E2 = z5;
        this.F2 = z5 && !this.j2;
        AutoscrollConfig autoscrollConfig4 = this.f59351a.getData().getLayout().getAutoscrollConfig();
        boolean z10 = (autoscrollConfig4 != null ? autoscrollConfig4.getAutoScollType() : null) == AutoscrollType.CONTINUOUS;
        this.G2 = z10;
        this.H2 = z10 ? this.f59351a.getData().getWidgetItem().getItemsCount() * 500 : 0;
        in.swiggy.android.dls.theme.ThemeType themeType6 = this.t;
        in.swiggy.android.dls.theme.ThemeType themeType7 = in.swiggy.android.dls.theme.ThemeType.DARK;
        WidgetTheme widgetTheme3 = this.G.getLayout().getWidgetTheme();
        if (themeType6 == themeType7) {
            if (widgetTheme3 != null) {
                defaultMode = widgetTheme3.getDarkMode();
            } else {
                defaultMode = null;
            }
        } else if (widgetTheme3 != null) {
            defaultMode = widgetTheme3.getDefaultMode();
        } else {
            defaultMode = null;
        }
        k kVar6 = this.f59352c;
        int i7 = (this.O || themeType6 == in.swiggy.android.dls.theme.ThemeType.DINEOUT_LIGHT || themeType6 == in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK) ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.commonsui.ui.f.pale_grey_two;
        this.K2 = new ObservableField(Integer.valueOf(h1(kVar6.a(i7), defaultMode != null ? defaultMode.getBackgroundColor() : null)));
        String containerColor = this.G.getLayout().getContainerStyle().getContainerColor();
        if (containerColor == null || StringsKt.T(containerColor)) {
            in.swiggy.android.dls.theme.ThemeType themeType8 = this.t;
            CardGrid cardGrid2 = this.G;
            if (themeType8 == themeType7) {
                WidgetTheme widgetTheme4 = cardGrid2.getLayout().getWidgetTheme();
                if (widgetTheme4 != null) {
                    defaultMode2 = widgetTheme4.getDarkMode();
                } else {
                    defaultMode2 = null;
                }
            } else {
                WidgetTheme widgetTheme5 = cardGrid2.getLayout().getWidgetTheme();
                if (widgetTheme5 != null) {
                    defaultMode2 = widgetTheme5.getDefaultMode();
                } else {
                    defaultMode2 = null;
                }
            }
            observableField = new ObservableField(Integer.valueOf(h1(this.P, defaultMode2 != null ? defaultMode2.getBackgroundColor() : null)));
        } else {
            observableField = new ObservableField(Integer.valueOf(h1(this.P, this.G.getLayout().getContainerStyle().getContainerColor())));
        }
        this.L2 = observableField;
        String backgroundAsset = this.G.getLayout().getBackgroundAsset();
        this.M2 = !(backgroundAsset == null || backgroundAsset.length() == 0);
        AssetData foregroundAsset = this.G.getLayout().getForegroundAsset();
        String imageUrl = foregroundAsset != null ? foregroundAsset.getImageUrl() : null;
        this.N2 = !(imageUrl == null || imageUrl.length() == 0);
        this.O2 = LazyKt.lazy(new b(this, 12));
        this.P2 = LazyKt.lazy(new b(this, 13));
        this.Q2 = new b(this, 14);
        this.R2 = com.facebook.appevents.internal.e.Q(this.G.getLayout().getBackgroundColor(), this.f59352c.a(in.swiggy.android.commonsui.ui.f.transparent));
        this.S2 = com.facebook.appevents.internal.e.Q(this.G.getLayout().getBackgroundColor(), this.P);
        this.T2 = ((in.swiggy.android.differentialapps.c) this.f59355f).f41486a.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.U2 = LazyKt.lazy(new b(this, 15));
        this.V2 = new in.swiggy.android.mxn.grid.viewmodels.decorations.b(this.n2, this.o2, this.l2, this.m2, this.I.size(), this.p2, this.q2, this.T.getSeparatorsVisible());
        this.W2 = new in.swiggy.android.mxn.grid.viewmodels.decorations.a(this);
        boolean zO = com.facebook.appevents.j.O(this.f59356g.getValue("grid_item_in_init_block_v2"), true);
        this.s2 = zO;
        if (zO) {
            Y0();
        }
        this.Y2 = new ObservableBoolean(false);
        this.a3 = true;
        this.c3 = true;
        this.e3 = LazyKt.lazy(new b(this, 16));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    public final void F0() {
        String string;
        String type;
        String string2;
        String link;
        String link2;
        String string3;
        String type2;
        CardGrid cardGrid = this.G;
        GridHeaderData header = cardGrid.getHeader();
        CTA action = header != null ? header.getAction() : null;
        FooterEntity footer = cardGrid.getFooter();
        CTA cta = footer != null ? footer.getCta() : null;
        String str = "";
        if (action == null || (type2 = action.getType()) == null || (string = StringsKt.u0(type2).toString()) == null) {
            if (cta != null || (type = cta.getType()) == null || (string = StringsKt.u0(type).toString()) == null || StringsKt.T(string)) {
                string = null;
            }
            if (string == null) {
                string = "";
            }
        } else {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string == null) {
                if (cta != null) {
                    string = null;
                } else {
                    string = null;
                }
                if (string == null) {
                    string = "";
                }
            }
        }
        if (action == null || (link2 = action.getLink()) == null || (string3 = StringsKt.u0(link2).toString()) == null) {
            if (cta != null || (link = cta.getLink()) == null || (string2 = StringsKt.u0(link).toString()) == null || StringsKt.T(string2)) {
                string2 = null;
            }
            if (string2 != null) {
                str = string2;
            }
        } else {
            if (StringsKt.T(string3)) {
                string3 = null;
            }
            if (string3 != null) {
                str = string3;
            } else {
                if (cta != null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                if (string2 != null) {
                    str = string2;
                }
            }
        }
        Function0 function0 = this.u;
        X0(string, str, in.swiggy.android.widget.instamart.item.kit.a.a(this.r, function0 != null ? (ArrayList) function0.invoke() : null, this.s, this.n), null);
    }

    public final int I0(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) this.f59360k).f31949a);
    }

    public abstract Function0 K0();

    public abstract int M0();

    public final in.swiggy.android.mxn.grid.nativemxn.j P0() {
        in.swiggy.android.mxn.grid.nativemxn.j jVar = this.B;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("gridWidgetViewProviderV2");
        throw null;
    }

    public final in.swiggy.android.mxn.grid.viewmodels.gridPageIndicator.c Q0() {
        return (in.swiggy.android.mxn.grid.viewmodels.gridPageIndicator.c) this.D2.getF87262a();
    }

    public final in.swiggy.android.listingkit.handlers.c R0() {
        return (in.swiggy.android.listingkit.handlers.c) this.D.get();
    }

    public abstract Function0 T0();

    public String U0() {
        return "MANUAL";
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0177  */
    public final void V0(HashMap map, String str, String str2) {
        String strT;
        String str3;
        HttpUrl httpUrl;
        String host;
        String strSubstring;
        String strT2;
        String strSubstring2;
        String widgetId;
        List<String> listPathSegments;
        List<String> listPathSegments2;
        String str4 = str2 == null ? "" : str2;
        if (x.x(str4, "swiggy://", false)) {
            strT = x.t(str4, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str4, "toing://", false)) {
            strT = x.t(str4, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(str4, "instamart://", false) ? x.t(str4, "instamart://", "https://www.swiggy.com/", false) : str4;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(str4, "swiggy://", false) || x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str4, "instamart://", false) || x.x(str4, "swiggydiners://", false) || x.x(str4, "toing://", false)) {
            try {
                int length = str4.length();
                str3 = "";
                httpUrl = httpUrlV;
                try {
                    int iQ = StringsKt.Q(str4, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str4.charAt(iQ + 1) == '/' && str4.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str4.charAt(i4);
                            int i5 = length;
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                            length = i5;
                        }
                        strSubstring = str4.substring(i3, i4);
                    } else {
                        strSubstring = str3;
                    }
                    host = strSubstring;
                } catch (Exception unused) {
                    host = str3;
                }
            } catch (Exception unused2) {
                str3 = "";
                httpUrl = httpUrlV;
            }
        } else {
            if (httpUrlV == null || (host = httpUrlV.getHost()) == null) {
                host = "";
                str3 = host;
            } else {
                str3 = "";
            }
            httpUrl = httpUrlV;
        }
        if (httpUrl != null) {
            httpUrl.query();
        }
        if (httpUrl == null || (listPathSegments2 = httpUrl.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments2);
        }
        if (httpUrl != null) {
            httpUrl.encodedPath();
        }
        if (host.equals("pageRefresh") && R0() != null) {
            in.swiggy.android.listingkit.handlers.c cVarR0 = R0();
            if (cVarR0 != null) {
                cVarR0.x0(str2, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return;
            }
            return;
        }
        String str5 = str2 == null ? str3 : str2;
        if (x.x(str5, "swiggy://", false)) {
            strT2 = x.t(str5, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT2 = x.t(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str5, "toing://", false)) {
            strT2 = x.t(str5, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT2 = x.x(str5, "instamart://", false) ? x.t(str5, "instamart://", "https://www.swiggy.com/", false) : str5;
        }
        HttpUrl httpUrlV2 = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
        if (x.x(str5, "swiggy://", false) || x.x(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str5, "instamart://", false) || x.x(str5, "swiggydiners://", false) || x.x(str5, "toing://", false)) {
            try {
                int length2 = str5.length();
                int iQ2 = StringsKt.Q(str5, ':', 0, 6);
                int i6 = iQ2 + 2;
                if (length2 > i6 && str5.charAt(iQ2 + 1) == '/' && str5.charAt(i6) == '/') {
                    int i7 = iQ2 + 3;
                    int i8 = i7;
                    while (i8 < length2) {
                        char cCharAt2 = str5.charAt(i8);
                        if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    strSubstring2 = str5.substring(i7, i8);
                } else {
                    strSubstring2 = str3;
                }
            } catch (Exception unused3) {
            }
        } else if (httpUrlV2 == null || (strSubstring2 = httpUrlV2.getHost()) == null) {
            strSubstring2 = str3;
        }
        if (httpUrlV2 != null) {
            httpUrlV2.query();
        }
        if (httpUrlV2 == null || (listPathSegments = httpUrlV2.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV2 != null) {
            httpUrlV2.encodedPath();
        }
        if (strSubstring2.equals("mastheadLocalRefresh") && R0() != null) {
            in.swiggy.android.listingkit.handlers.c cVarR1 = R0();
            if (cVarR1 != null) {
                HashMap map2 = this.w;
                if (map2 == null || (widgetId = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID)) == null) {
                    widgetId = this.f59351a.getWidgetId();
                }
                cVarR1.V2(widgetId);
                return;
            }
            return;
        }
        boolean zEquals = "menu".equals(str);
        HashMap map3 = this.N;
        if (!zEquals) {
            for (Map.Entry entry : map3.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                String strK = w.k("nav_search_meta_", str6);
                if (map != null) {
                    map.put(strK, str7);
                }
            }
        } else if (map != null) {
            map.put("nav_search_meta_map", map3);
        }
        this.f59361l.c(map, str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0177  */
    public final void X0(String str, String str2, ArrayList arrayList, HashMap map) {
        String strT;
        String str3;
        HttpUrl httpUrl;
        String host;
        String strSubstring;
        String strT2;
        String strSubstring2;
        Object obj;
        in.swiggy.android.mndutils.model.j jVar;
        View viewA;
        in.swiggy.android.mndutils.model.j jVar2;
        View viewA2;
        in.swiggy.android.mndutils.model.j jVar3;
        View viewA3;
        String widgetId;
        List<String> listPathSegments;
        List<String> listPathSegments2;
        String str4 = str2 == null ? "" : str2;
        if (x.x(str4, "swiggy://", false)) {
            strT = x.t(str4, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str4, "toing://", false)) {
            strT = x.t(str4, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(str4, "instamart://", false) ? x.t(str4, "instamart://", "https://www.swiggy.com/", false) : str4;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(str4, "swiggy://", false) || x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str4, "instamart://", false) || x.x(str4, "swiggydiners://", false) || x.x(str4, "toing://", false)) {
            try {
                int length = str4.length();
                str3 = "";
                httpUrl = httpUrlV;
                try {
                    int iQ = StringsKt.Q(str4, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str4.charAt(iQ + 1) == '/' && str4.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str4.charAt(i4);
                            int i5 = length;
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                            length = i5;
                        }
                        strSubstring = str4.substring(i3, i4);
                    } else {
                        strSubstring = str3;
                    }
                    host = strSubstring;
                } catch (Exception unused) {
                    host = str3;
                }
            } catch (Exception unused2) {
                str3 = "";
                httpUrl = httpUrlV;
            }
        } else {
            if (httpUrlV == null || (host = httpUrlV.getHost()) == null) {
                host = "";
                str3 = host;
            } else {
                str3 = "";
            }
            httpUrl = httpUrlV;
        }
        if (httpUrl != null) {
            httpUrl.query();
        }
        if (httpUrl == null || (listPathSegments2 = httpUrl.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments2);
        }
        if (httpUrl != null) {
            httpUrl.encodedPath();
        }
        if (host.equals("pageRefresh") && R0() != null) {
            in.swiggy.android.listingkit.handlers.c cVarR0 = R0();
            if (cVarR0 != null) {
                cVarR0.x0(str2, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return;
            }
            return;
        }
        String str5 = str2 == null ? str3 : str2;
        if (x.x(str5, "swiggy://", false)) {
            strT2 = x.t(str5, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT2 = x.t(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str5, "toing://", false)) {
            strT2 = x.t(str5, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT2 = x.x(str5, "instamart://", false) ? x.t(str5, "instamart://", "https://www.swiggy.com/", false) : str5;
        }
        HttpUrl httpUrlV2 = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
        if (x.x(str5, "swiggy://", false) || x.x(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str5, "instamart://", false) || x.x(str5, "swiggydiners://", false) || x.x(str5, "toing://", false)) {
            try {
                int length2 = str5.length();
                int iQ2 = StringsKt.Q(str5, ':', 0, 6);
                int i6 = iQ2 + 2;
                if (length2 > i6 && str5.charAt(iQ2 + 1) == '/' && str5.charAt(i6) == '/') {
                    int i7 = iQ2 + 3;
                    int i8 = i7;
                    while (i8 < length2) {
                        char cCharAt2 = str5.charAt(i8);
                        if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    strSubstring2 = str5.substring(i7, i8);
                } else {
                    strSubstring2 = str3;
                }
            } catch (Exception unused3) {
            }
        } else if (httpUrlV2 == null || (strSubstring2 = httpUrlV2.getHost()) == null) {
            strSubstring2 = str3;
        }
        if (httpUrlV2 != null) {
            httpUrlV2.query();
        }
        if (httpUrlV2 == null || (listPathSegments = httpUrlV2.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV2 != null) {
            httpUrlV2.encodedPath();
        }
        boolean zEquals = strSubstring2.equals("mastheadLocalRefresh");
        GridEntity gridEntity = this.f59351a;
        if (zEquals && R0() != null) {
            in.swiggy.android.listingkit.handlers.c cVarR1 = R0();
            if (cVarR1 != null) {
                HashMap map2 = this.w;
                if (map2 == null || (widgetId = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID)) == null) {
                    widgetId = gridEntity.getWidgetId();
                }
                cVarR1.V2(widgetId);
                return;
            }
            return;
        }
        if (Intrinsics.e(str, "IM_PDP_V2") && R0() != null) {
            if (map != null) {
                try {
                    obj = map.get("QUICK_OVERLAY_SHARED_VIEWS");
                } catch (Exception unused4) {
                }
            } else {
                obj = null;
            }
            List list = obj instanceof List ? (List) obj : null;
            Object obj2 = map != null ? map.get("INSTAMART_PRODUCT_POSITION") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue = num != null ? num.intValue() : 0;
            int[] iArr = new int[2];
            if (list != null && (jVar3 = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list)) != null && (viewA3 = jVar3.a()) != null) {
                viewA3.getLocationInWindow(iArr);
            }
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) this.f59360k).u().z();
            int i9 = iArr[0];
            int i10 = iArr[1];
            numZ.getClass();
            int[] iArr2 = {i9, i10 + numZ.intValue(), (list == null || (jVar2 = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list)) == null || (viewA2 = jVar2.a()) == null) ? 0 : viewA2.getWidth(), (list == null || (jVar = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list)) == null || (viewA = jVar.a()) == null) ? 0 : viewA.getHeight()};
            in.swiggy.android.listingkit.handlers.c cVarR2 = R0();
            if (cVarR2 != null) {
                cVarR2.U1(this.I, gridEntity.getData().getLayout().getHorizontalScrollEnabled(), iIntValue, this.f59359j, this.L, iArr2, this.M, false);
            }
        }
        boolean zEquals2 = "menu".equals(str);
        HashMap map3 = this.N;
        if (!zEquals2) {
            for (Map.Entry entry : map3.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                String strK = w.k("nav_search_meta_", str6);
                if (map != null) {
                    map.put(strK, str7);
                }
            }
        } else if (map != null) {
            map.put("nav_search_meta_map", map3);
        }
        this.f59361l.h(str, str2, arrayList, map);
    }

    public final void Y0() {
        String requestId;
        char c2 = 1;
        this.E = com.facebook.appevents.j.O(this.f59356g.getValue("android_enable_cpv_impression_logic"), true);
        this.f59357h.injectMembers(this.z2);
        CardGrid cardGrid = this.G;
        GridWidgetItem widgetItem = cardGrid.getWidgetItem();
        String id = cardGrid.getId();
        widgetItem.getItemsCount();
        boolean z = this.E;
        GridEntity gridEntity = this.f59351a;
        RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String str = requestId;
        AnalyticsData analyticsData = gridEntity.getAnalyticsData();
        in.swiggy.android.widget.commons.grid.a aVarD = this.z2.d(cardGrid, id, this.p2, this.f59359j, this.q2, this.T, z, str, this.q, this.y, analyticsData != null ? analyticsData.getExtraData() : null, new c(this, 1), new in.swiggy.address.formV2.ui.buildingPhoto.e(this, 12), new a(this, c2 == true ? 1 : 0), gridEntity.getParentStyling());
        this.I2 = aVarD;
        in.swiggy.android.widget.commons.relevance.a aVar = aVarD instanceof in.swiggy.android.widget.commons.relevance.a ? (in.swiggy.android.widget.commons.relevance.a) aVarD : null;
        if (aVar != null) {
            ((in.swiggy.android.widget.griddishfirst.e) aVar).x(this.J2);
        }
        in.swiggy.android.widget.commons.grid.a aVar2 = this.I2;
        ArrayList arrayList = this.I;
        if (aVar2 != null) {
            this.t2 = aVar2.m();
            arrayList.addAll(aVar2.j());
            this.K.f(in.swiggy.android.widget.grid.meals.view.di.a.F(aVar2));
            if (this.F2) {
                GridLayout gridLayout = this.T;
                int columns = (gridLayout.getColumns() * gridLayout.getRows()) - arrayList.size();
                int iG = aVar2.g();
                int iH = aVar2.h();
                for (int i2 = 0; i2 < columns; i2++) {
                    arrayList.add(new in.swiggy.swiggy.mxn_kit.common.e(iG, iH, this.f59360k));
                }
            }
            i1(this.t2 == GridLayoutOrientation.DEFAULT ? ((this.p2 - 1) * this.m2) + aVar2.o() : aVar2.o());
            this.J.f(true);
        }
        this.B2.c(arrayList.size() > 1);
        ((in.swiggy.android.mxn.grid.viewmodels.a0) this.C2.getF87262a()).c(arrayList.size() > 1);
        Q0().e(arrayList.size() > 1);
        this.x.b(this, arrayList, this.n);
    }

    public final void a1() {
        int i2 = 0;
        if (this.E) {
            Lazy lazy = this.e3;
            if (((Boolean) lazy.getF87262a()).booleanValue() && !this.Z2) {
                this.Z2 = true;
                this.C1 = 100;
                if (this.E && ((Boolean) lazy.getF87262a()).booleanValue()) {
                    LambdaSubscriber lambdaSubscriber = this.F;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                    io.reactivex.d dVar = this.A;
                    if (dVar == null) {
                        Intrinsics.l("appForegroundStream");
                        throw null;
                    }
                    io.reactivex.disposables.b bVarL = dVar.l(new in.swiggy.android.menupage.provider.c(new a(this, i2), 8), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(2), 9));
                    this.F = (LambdaSubscriber) bVarL;
                    this.o.b(bVarL);
                }
                if (!this.a3 || ((this.b3 || this.d3) && this.c3)) {
                    this.Y2.f(true);
                    this.a3 = true;
                }
            }
        }
        this.c3 = false;
    }

    public final void d1() {
        this.b3 = true;
        if (this.E && ((Boolean) this.e3.getF87262a()).booleanValue() && this.Z2) {
            LambdaSubscriber lambdaSubscriber = this.F;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            this.Z2 = false;
            this.Y2.f(false);
        }
    }

    public final int f1(String str, int i2, Function2 function2) {
        return this.r != BusinessLine.Dineout ? ((Number) function2.invoke(str, Integer.valueOf(i2))).intValue() : in.swiggy.android.dlsutils.a.b(str, i2, function2, new b0(this, in.swiggy.android.widget.rxcards.viewmodels.rig.h.v(this.t), 14));
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final Integer getAnchorItemCount() {
        return this.f59351a.getAnchorItemCount();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final String getAnchorName() {
        return this.f59351a.getAnchorName();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final ScrollAnchorBehaviourType getBehaviourType() {
        return this.f59351a.getBehaviourType();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final String getScrollAnchorId() {
        return this.f59351a.getScrollAnchorId();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final boolean getScrollToAnchorPosition() {
        return this.f59351a.getScrollToAnchorPosition();
    }

    public final int h1(int i2, String str) {
        return f1(str, i2, new in.swiggy.android.dosplitbill.presentation.ui.c(19));
    }

    public abstract void i1(int i2);

    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public void init() {
        in.swiggy.android.listingkit.handlers.c cVarR0;
        if (this.H) {
            return;
        }
        if (!this.s2) {
            Y0();
        }
        this.H = true;
        if (this.E2 && this.X2 == null) {
            CardGrid cardGrid = this.G;
            if (cardGrid.getWidgetItem().getItemsCount() > 1) {
                AutoscrollConfig autoscrollConfig = cardGrid.getLayout().getAutoscrollConfig();
                in.swiggy.android.mxn.grid.helpers.a aVar = autoscrollConfig != null ? new in.swiggy.android.mxn.grid.helpers.a(autoscrollConfig, K0(), this.o) : null;
                this.X2 = aVar;
                if (aVar != null) {
                    this.f59358i.injectMembers(aVar);
                    if (this.r != BusinessLine.Events || (cVarR0 = R0()) == null) {
                        return;
                    }
                    cVarR0.d1();
                }
            }
        }
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59354e;
    }

    public final boolean k1() {
        boolean zE = Intrinsics.e(this.n, "explore");
        IFeatureFlags iFeatureFlags = this.f59356g;
        if (zE) {
            String value = iFeatureFlags.getValue("retain_scroll_state_for_search");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            return com.facebook.appevents.j.O(value, false);
        }
        String value2 = iFeatureFlags.getValue("retain_scroll_state");
        if (value2 == null) {
            value2 = "none";
        }
        if (value2.equals("none")) {
            return false;
        }
        return value2.equals("all") || this.r == BusinessLine.Dineout;
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.U;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final void setScrollAnchorId(String str) {
        this.f59351a.setScrollAnchorId(str);
    }
}
