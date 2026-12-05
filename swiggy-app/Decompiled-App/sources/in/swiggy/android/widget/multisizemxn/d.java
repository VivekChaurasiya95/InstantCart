package in.swiggy.android.widget.multisizemxn;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.gandalf.widgets.v2.MediaType;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.commonsui.view.video.VideoState;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.listingkit.interfaces.v;
import in.swiggy.android.mndutils.h;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.home.model.pageconfig.m;
import in.swiggy.android.tejas.feature.home.model.staggeredgrid.f;
import in.swiggy.android.widget.multisizemxn.item.i;
import in.swiggy.android.widget.multisizemxn.item.o;
import in.swiggy.android.widget.multisizemxn.item.r;
import in.swiggy.android.widget.multisizemxn.view.GridContainer;
import in.swiggy.android.widget.multisizemxn.view.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends in.swiggy.android.listingkit.widgets.d implements j, s, g {
    public final Function0 A;
    public final float A0;
    public final ObservableField A1;
    public final dagger.b B;
    public final in.swiggy.android.commonsui.utils.dls.j C;
    public final float C0;
    public final Lazy C1;
    public final boolean D;
    public final boolean E;
    public final ObservableField F;
    public final f G;
    public final MediaConfig H;
    public final boolean I;
    public final boolean J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableBoolean N;
    public final ObservableField O;
    public final Lazy P;
    public final ObservableBoolean Q;
    public boolean R;
    public final ObservableField S;
    public final ObservableField T;
    public final Padding T1;
    public final ObservableField U;
    public final int U1;
    public final Lazy V;
    public final int V1;
    public final boolean W;
    public final int W1;
    public final int X;
    public final int X1;
    public final int Y;
    public final Lazy Y1;
    public final int Z;
    public final in.swiggy.android.feature.scenes.viewmodel.a Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.staggeredgrid.d f75881a;
    public final Lazy a2;
    public final String b;
    public final l b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75882c;
    public final int c0;
    public final int c1;
    public final ObservableBoolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75883d;
    public boolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f75884e;
    public final int e1;
    public final Lazy e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f75885f;
    public final Padding f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f75886g;
    public final float g1;
    public final Lazy g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f75887h;
    public final Lazy h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f75888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f75889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.d f75890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f75891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f75892m;
    public final MutableLiveData n;
    public final w o;
    public final p p;
    public final String p0;
    public final float p1;
    public final in.swiggy.android.listingkit.handlers.c q;
    public final MutableLiveData r;
    public final h s;
    public final n t;
    public final IFeatureFlags u;
    public final v v;
    public final HashMap w;
    public final in.swiggy.android.commonsui.view.fonts.d x;
    public final float x1;
    public final BusinessLine y;
    public final float y1;
    public final ThemeType z;

    /* JADX WARN: Code duplicated, block: B:68:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x00da  */
    public d(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar, String str, int i2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar2, io.reactivex.d dVar2, io.reactivex.internal.disposables.a aVar2, in.swiggy.android.cappingsdk.b bVar3, MutableLiveData mutableLiveData, w wVar, p pVar2, in.swiggy.android.listingkit.handlers.c cVar2, MutableLiveData mutableLiveData2, h hVar, n nVar, IFeatureFlags iFeatureFlags, v vVar, HashMap map, in.swiggy.android.commonsui.view.fonts.d dVar3, BusinessLine businessLine, ThemeType themeType, Function0 function0, in.swiggy.android.differentialapps.b bVar4, dagger.b bVar5, in.swiggy.android.commonsui.utils.dls.j jVar, boolean z, boolean z2) {
        ThemeInfo defaultMode;
        String creativeId;
        HeaderStyling headerStyling;
        Padding padding;
        CornerRadius cornerRadius;
        CornerRadius cornerRadius2;
        CornerRadius cornerRadius3;
        CornerRadius cornerRadius4;
        String title;
        String creativeId2;
        String creativeId3;
        String creativeId4;
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        pVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        dVar2.getClass();
        aVar2.getClass();
        bVar3.getClass();
        mutableLiveData.getClass();
        mutableLiveData2.getClass();
        hVar.getClass();
        nVar.getClass();
        iFeatureFlags.getClass();
        dVar3.getClass();
        themeType.getClass();
        bVar4.getClass();
        bVar5.getClass();
        jVar.getClass();
        this.f75881a = dVar;
        this.b = str;
        this.f75882c = i2;
        this.f75883d = aVar;
        this.f75884e = cVar;
        this.f75885f = kVar;
        this.f75886g = kVar2;
        this.f75887h = bVar;
        this.f75888i = sharedPreferences;
        this.f75889j = bVar2;
        this.f75890k = dVar2;
        this.f75891l = aVar2;
        this.f75892m = bVar3;
        this.n = mutableLiveData;
        this.o = wVar;
        this.p = pVar2;
        this.q = cVar2;
        this.r = mutableLiveData2;
        this.s = hVar;
        this.t = nVar;
        this.u = iFeatureFlags;
        this.v = vVar;
        this.w = map;
        this.x = dVar3;
        this.y = businessLine;
        this.z = themeType;
        this.A = function0;
        this.B = bVar5;
        this.C = jVar;
        this.D = z;
        this.E = z2;
        if (themeType == ThemeType.DARK) {
            WidgetTheme widgetTheme = dVar.a().f().getWidgetTheme();
            if (widgetTheme != null) {
                defaultMode = widgetTheme.getDarkMode();
            } else {
                defaultMode = null;
            }
        } else {
            WidgetTheme widgetTheme2 = dVar.a().f().getWidgetTheme();
            if (widgetTheme2 != null) {
                defaultMode = widgetTheme2.getDefaultMode();
            } else {
                defaultMode = null;
            }
        }
        this.F = new ObservableField(Integer.valueOf(M0(kVar.a(themeType == ThemeType.DINEOUT_LIGHT ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.commonsui.ui.f.pale_grey_two), defaultMode != null ? defaultMode.getBackgroundColor() : null)));
        f fVarA = dVar.a();
        this.G = fVarA;
        BackgroundInfo backGroundInfo = dVar.a().f().getBackGroundInfo();
        MediaConfig mediaConfig = backGroundInfo != null ? backGroundInfo.getMediaConfig() : null;
        this.H = mediaConfig;
        final int i3 = 1;
        final int i4 = 0;
        boolean z3 = (!Intrinsics.e(mediaConfig != null ? mediaConfig.getMediaType() : null, MediaType.MEDIA_TYPE_VIDEO.INSTANCE) || (creativeId4 = mediaConfig.getCreativeId()) == null || creativeId4.length() == 0) ? false : true;
        this.I = z3;
        boolean z4 = (!Intrinsics.e(mediaConfig != null ? mediaConfig.getMediaType() : null, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE) || (creativeId3 = mediaConfig.getCreativeId()) == null || creativeId3.length() == 0) ? false : true;
        this.J = z4;
        boolean z5 = (!Intrinsics.e(mediaConfig != null ? mediaConfig.getMediaType() : null, MediaType.MEDIA_TYPE_IMAGE.INSTANCE) || (creativeId2 = mediaConfig.getCreativeId()) == null || creativeId2.length() == 0) ? false : true;
        this.K = new ObservableBoolean(z3);
        this.L = new ObservableBoolean(z4);
        this.M = new ObservableBoolean(z5);
        this.N = new ObservableBoolean(false);
        if (z4) {
            creativeId = mediaConfig != null ? mediaConfig.getCreativeId() : null;
            creativeId = creativeId == null ? "" : creativeId;
        }
        this.O = new ObservableField(creativeId);
        final int i5 = 2;
        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i6 = i5;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i6) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC = fVar.c();
                        if (gridHeaderDataC == null || (title2 = gridHeaderDataC.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC2 = fVar.c();
                        if (gridHeaderDataC2 == null || (subtitle = gridHeaderDataC2.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (imageId = gridHeaderDataC3.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        Integer titleSize = gridHeaderDataC4 != null ? gridHeaderDataC4.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        String str2 = (gridHeaderDataC5 == null || (leadingText = gridHeaderDataC5.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC6 == null || (headerStyling8 = gridHeaderDataC6.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        String titleColor = (gridHeaderDataC7 == null || (headerStyling7 = gridHeaderDataC7.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        String subtitleColor = (gridHeaderDataC8 == null || (headerStyling6 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC9 == null || (headerStyling5 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC10 == null || (headerStyling4 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        if (gridHeaderDataC11 != null && (headerStyling3 = gridHeaderDataC11.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        if (gridHeaderDataC12 != null && (headerStyling2 = gridHeaderDataC12.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId5 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId5, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        String creativeId5 = mediaConfig != null ? mediaConfig.getCreativeId() : null;
        this.Q = new ObservableBoolean(!(creativeId5 == null || creativeId5.length() == 0));
        this.R = true;
        this.S = new ObservableField(Boolean.TRUE);
        this.T = new ObservableField(Boolean.FALSE);
        this.U = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
        final int i6 = 3;
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i7 = i6;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i7) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC = fVar.c();
                        if (gridHeaderDataC == null || (title2 = gridHeaderDataC.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC2 = fVar.c();
                        if (gridHeaderDataC2 == null || (subtitle = gridHeaderDataC2.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (imageId = gridHeaderDataC3.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        Integer titleSize = gridHeaderDataC4 != null ? gridHeaderDataC4.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        String str2 = (gridHeaderDataC5 == null || (leadingText = gridHeaderDataC5.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC6 == null || (headerStyling8 = gridHeaderDataC6.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        String titleColor = (gridHeaderDataC7 == null || (headerStyling7 = gridHeaderDataC7.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        String subtitleColor = (gridHeaderDataC8 == null || (headerStyling6 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC9 == null || (headerStyling5 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC10 == null || (headerStyling4 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        if (gridHeaderDataC11 != null && (headerStyling3 = gridHeaderDataC11.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        if (gridHeaderDataC12 != null && (headerStyling2 = gridHeaderDataC12.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId6 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId6, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        GridHeaderData gridHeaderDataC = fVarA.c();
        this.W = (gridHeaderDataC == null || (title = gridHeaderDataC.getTitle()) == null || title.length() == 0) ? false : true;
        float left = dVar.a().f().getWidgetPadding().getLeft();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.X = com.google.android.play.core.appupdate.b.Q(left, context);
        this.Y = com.google.android.play.core.appupdate.b.Q(dVar.a().f().getWidgetPadding().getTop(), context);
        this.Z = com.google.android.play.core.appupdate.b.Q(dVar.a().f().getWidgetPadding().getRight(), context);
        this.c0 = com.google.android.play.core.appupdate.b.Q(dVar.a().f().getWidgetPadding().getBottom(), context);
        this.p0 = dVar.a().d();
        CardListStyle parentStyling = dVar.getParentStyling();
        this.A0 = parentStyling != null ? parentStyling.getContainerWidthPx() : 0;
        CardListStyle parentStyling2 = dVar.getParentStyling();
        this.C0 = parentStyling2 != null ? parentStyling2.getContainerHeightPx() : 0;
        CardListStyle parentStyling3 = dVar.getParentStyling();
        int containerWidthPx = parentStyling3 != null ? parentStyling3.getContainerWidthPx() : 0;
        this.c1 = containerWidthPx;
        CardListStyle parentStyling4 = dVar.getParentStyling();
        int containerHeightPx = parentStyling4 != null ? parentStyling4.getContainerHeightPx() : 0;
        this.e1 = containerHeightPx;
        CardListStyle parentStyling5 = dVar.getParentStyling();
        this.g1 = in.swiggy.android.utils.k.d((parentStyling5 == null || (cornerRadius4 = parentStyling5.getCornerRadius()) == null) ? 0.0f : cornerRadius4.getTopLeft(), cVar);
        CardListStyle parentStyling6 = dVar.getParentStyling();
        this.p1 = in.swiggy.android.utils.k.d((parentStyling6 == null || (cornerRadius3 = parentStyling6.getCornerRadius()) == null) ? 0.0f : cornerRadius3.getTopRight(), cVar);
        CardListStyle parentStyling7 = dVar.getParentStyling();
        this.x1 = in.swiggy.android.utils.k.d((parentStyling7 == null || (cornerRadius2 = parentStyling7.getCornerRadius()) == null) ? 0.0f : cornerRadius2.getBottomRight(), cVar);
        CardListStyle parentStyling8 = dVar.getParentStyling();
        this.y1 = in.swiggy.android.utils.k.d((parentStyling8 == null || (cornerRadius = parentStyling8.getCornerRadius()) == null) ? 0.0f : cornerRadius.getBottomLeft(), cVar);
        String creativeId6 = mediaConfig != null ? mediaConfig.getCreativeId() : null;
        this.A1 = new ObservableField(z5 ? in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine, Integer.valueOf(containerWidthPx), Integer.valueOf(containerHeightPx), false, false, 994).b(containerHeightPx, containerWidthPx, creativeId6 == null ? "" : creativeId6) : "");
        final int i7 = 4;
        this.C1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i8 = i7;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i8) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC2 = fVar.c();
                        if (gridHeaderDataC2 == null || (title2 = gridHeaderDataC2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (subtitle = gridHeaderDataC3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        if (gridHeaderDataC4 == null || (imageId = gridHeaderDataC4.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        Integer titleSize = gridHeaderDataC5 != null ? gridHeaderDataC5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        String str2 = (gridHeaderDataC6 == null || (leadingText = gridHeaderDataC6.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC7 == null || (headerStyling8 = gridHeaderDataC7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        String titleColor = (gridHeaderDataC8 == null || (headerStyling7 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        String subtitleColor = (gridHeaderDataC9 == null || (headerStyling6 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC10 == null || (headerStyling5 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC11 == null || (headerStyling4 = gridHeaderDataC11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        if (gridHeaderDataC12 != null && (headerStyling3 = gridHeaderDataC12.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC13 = fVar.c();
                        if (gridHeaderDataC13 != null && (headerStyling2 = gridHeaderDataC13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context2 = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context2), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context2), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId7 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId7, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        Padding containerPadding = dVar.a().f().getContainerStyle().getContainerPadding();
        this.T1 = containerPadding;
        this.U1 = com.google.android.play.core.appupdate.b.Q(containerPadding.getLeft(), context);
        this.V1 = com.google.android.play.core.appupdate.b.Q(containerPadding.getTop(), context);
        this.W1 = com.google.android.play.core.appupdate.b.Q(containerPadding.getRight(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.X1 = com.google.android.play.core.appupdate.b.Q(containerPadding.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        final int i8 = 5;
        this.Y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i9 = i8;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i9) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC2 = fVar.c();
                        if (gridHeaderDataC2 == null || (title2 = gridHeaderDataC2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (subtitle = gridHeaderDataC3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        if (gridHeaderDataC4 == null || (imageId = gridHeaderDataC4.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        Integer titleSize = gridHeaderDataC5 != null ? gridHeaderDataC5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        String str2 = (gridHeaderDataC6 == null || (leadingText = gridHeaderDataC6.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC7 == null || (headerStyling8 = gridHeaderDataC7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        String titleColor = (gridHeaderDataC8 == null || (headerStyling7 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        String subtitleColor = (gridHeaderDataC9 == null || (headerStyling6 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC10 == null || (headerStyling5 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC11 == null || (headerStyling4 = gridHeaderDataC11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        if (gridHeaderDataC12 != null && (headerStyling3 = gridHeaderDataC12.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC13 = fVar.c();
                        if (gridHeaderDataC13 != null && (headerStyling2 = gridHeaderDataC13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context2 = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context2), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context2), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId7 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId7, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        this.Z1 = new in.swiggy.android.feature.scenes.viewmodel.a(i8);
        final int i9 = 6;
        this.a2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i10 = i9;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i10) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC2 = fVar.c();
                        if (gridHeaderDataC2 == null || (title2 = gridHeaderDataC2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (subtitle = gridHeaderDataC3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        if (gridHeaderDataC4 == null || (imageId = gridHeaderDataC4.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        Integer titleSize = gridHeaderDataC5 != null ? gridHeaderDataC5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        String str2 = (gridHeaderDataC6 == null || (leadingText = gridHeaderDataC6.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC7 == null || (headerStyling8 = gridHeaderDataC7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        String titleColor = (gridHeaderDataC8 == null || (headerStyling7 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        String subtitleColor = (gridHeaderDataC9 == null || (headerStyling6 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC10 == null || (headerStyling5 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC11 == null || (headerStyling4 = gridHeaderDataC11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        if (gridHeaderDataC12 != null && (headerStyling3 = gridHeaderDataC12.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC13 = fVar.c();
                        if (gridHeaderDataC13 != null && (headerStyling2 = gridHeaderDataC13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context2 = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context2), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context2), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId7 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId7, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        this.b2 = new l(this, 8);
        this.c2 = new ObservableBoolean(false);
        this.e2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i10 = i4;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i10) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC2 = fVar.c();
                        if (gridHeaderDataC2 == null || (title2 = gridHeaderDataC2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (subtitle = gridHeaderDataC3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        if (gridHeaderDataC4 == null || (imageId = gridHeaderDataC4.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        Integer titleSize = gridHeaderDataC5 != null ? gridHeaderDataC5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        String str2 = (gridHeaderDataC6 == null || (leadingText = gridHeaderDataC6.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC7 == null || (headerStyling8 = gridHeaderDataC7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        String titleColor = (gridHeaderDataC8 == null || (headerStyling7 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        String subtitleColor = (gridHeaderDataC9 == null || (headerStyling6 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC10 == null || (headerStyling5 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC11 == null || (headerStyling4 = gridHeaderDataC11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        if (gridHeaderDataC12 != null && (headerStyling3 = gridHeaderDataC12.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC13 = fVar.c();
                        if (gridHeaderDataC13 != null && (headerStyling2 = gridHeaderDataC13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context2 = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context2), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context2), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId7 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId7, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        GridHeaderData gridHeaderDataC2 = fVarA.c();
        this.f2 = (gridHeaderDataC2 == null || (headerStyling = gridHeaderDataC2.getHeaderStyling()) == null || (padding = headerStyling.getPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        this.g2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                String subtitle;
                String imageId;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                int i10 = i3;
                boolean showSeparator = false;
                Integer subtitleTopPadding = null;
                subtitleTopPadding = null;
                d dVar4 = this.b;
                switch (i10) {
                    case 0:
                        f fVar = dVar4.G;
                        GridHeaderData gridHeaderDataC3 = fVar.c();
                        if (gridHeaderDataC3 == null || (title2 = gridHeaderDataC3.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataC4 = fVar.c();
                        if (gridHeaderDataC4 == null || (subtitle = gridHeaderDataC4.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataC5 = fVar.c();
                        if (gridHeaderDataC5 == null || (imageId = gridHeaderDataC5.getImageId()) == null) {
                            imageId = "";
                        }
                        Padding padding2 = dVar4.f2;
                        GridHeaderData gridHeaderDataC6 = fVar.c();
                        Integer titleSize = gridHeaderDataC6 != null ? gridHeaderDataC6.getTitleSize() : null;
                        GridHeaderData gridHeaderDataC7 = fVar.c();
                        String str2 = (gridHeaderDataC7 == null || (leadingText = gridHeaderDataC7.getLeadingText()) == null) ? "" : leadingText;
                        GridHeaderData gridHeaderDataC8 = fVar.c();
                        Integer subtitleSize = (gridHeaderDataC8 == null || (headerStyling8 = gridHeaderDataC8.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataC9 = fVar.c();
                        String titleColor = (gridHeaderDataC9 == null || (headerStyling7 = gridHeaderDataC9.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataC10 = fVar.c();
                        String subtitleColor = (gridHeaderDataC10 == null || (headerStyling6 = gridHeaderDataC10.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataC11 = fVar.c();
                        LabelFont titleTypography = (gridHeaderDataC11 == null || (headerStyling5 = gridHeaderDataC11.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataC12 = fVar.c();
                        LabelFont subtitleTypography = (gridHeaderDataC12 == null || (headerStyling4 = gridHeaderDataC12.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataC13 = fVar.c();
                        if (gridHeaderDataC13 != null && (headerStyling3 = gridHeaderDataC13.getHeaderStyling()) != null) {
                            subtitleTopPadding = headerStyling3.getSubtitleTopPadding();
                        }
                        Integer num = subtitleTopPadding;
                        GridHeaderData gridHeaderDataC14 = fVar.c();
                        if (gridHeaderDataC14 != null && (headerStyling2 = gridHeaderDataC14.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(title2, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, num, showSeparator, null, false, null, 122880);
                    case 1:
                        in.swiggy.android.tejas.feature.home.model.f fVar2 = (in.swiggy.android.tejas.feature.home.model.f) dVar4.e2.getF87262a();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar4.f75884e;
                        k kVar3 = dVar4.f75885f;
                        in.swiggy.android.commonsui.view.fonts.d dVar5 = dVar4.x;
                        Padding padding3 = dVar4.f2;
                        int iQ = com.google.android.play.core.appupdate.b.Q(padding3.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                        in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) dVar4.f75884e;
                        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding3.getLeft(), bVar6.f31949a);
                        float top = padding3.getTop();
                        Context context2 = bVar6.f31949a;
                        return new in.swiggy.android.widget.commons.cardheader.g(fVar2, cVar3, kVar3, dVar5, iQ, iQ2, com.google.android.play.core.appupdate.b.Q(top, context2), com.google.android.play.core.appupdate.b.Q(padding3.getRight(), context2), dVar4.y, dVar4.u, 1024);
                    case 2:
                        if (dVar4.y != BusinessLine.Instamart || !dVar4.J) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar7 = dVar4.f75887h;
                        String str3 = dVar4.p0;
                        String str4 = dVar4.b;
                        MediaConfig mediaConfig2 = dVar4.H;
                        return new in.swiggy.android.analytics.newrelic.c(bVar7, "staggered_grid_lottie", str3, str4, mediaConfig2 != null ? mediaConfig2.getCreativeId() : null);
                    case 3:
                        boolean z6 = dVar4.I;
                        MediaConfig mediaConfig3 = dVar4.H;
                        if (!z6) {
                            return null;
                        }
                        String creativeId7 = mediaConfig3 != null ? mediaConfig3.getCreativeId() : null;
                        String thumbnailId = mediaConfig3 != null ? mediaConfig3.getThumbnailId() : null;
                        VideoState videoState = new VideoState(0, 0L);
                        videoState.isVideoMuted = true;
                        return new ExoPlayerCustomVideoModel(creativeId7, thumbnailId, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, dVar4.y, 21700, null);
                    case 4:
                        float f2 = dVar4.A0;
                        float f3 = dVar4.C0;
                        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar6 = dVar4.f75881a;
                        return new e(f2, f3, dVar6.a().f().getItemSpacing(), dVar6.a().f().getLineSpacing());
                    case 5:
                        return new i(dVar4.f75881a, dVar4.f75884e, dVar4.f75885f, dVar4.f75883d, dVar4.b, dVar4.f75887h, dVar4.f75888i, dVar4.f75889j, dVar4.f75892m, dVar4.o, dVar4.p, dVar4.q, dVar4.s, dVar4.t, dVar4.u, dVar4.v, dVar4.z, dVar4.B, dVar4.C, dVar4.D, dVar4.E);
                    default:
                        ArrayList arrayList = new ArrayList();
                        HashMap map2 = (HashMap) in.swiggy.android.widget.multisizemxn.item.j.f75961a.getF87262a();
                        ContainerAnimation containerAnimationB = dVar4.G.b();
                        in.swiggy.android.widget.multisizemxn.view.d dVar7 = new in.swiggy.android.widget.multisizemxn.view.d(arrayList, map2, containerAnimationB != null ? containerAnimationB.getType() : null);
                        in.swiggy.android.feature.scenes.viewmodel.a aVar3 = dVar4.Z1;
                        aVar3.getClass();
                        dVar7.f76006f = aVar3;
                        return dVar7;
                }
            }
        });
        this.h2 = LazyKt.lazy(new in.swiggy.android.widget.menu.filter.badge.compose.b(2, this, bVar4));
    }

    public final in.swiggy.android.widget.multisizemxn.view.d F0() {
        return (in.swiggy.android.widget.multisizemxn.view.d) this.a2.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    public final void I0(String str, String str2, ArrayList arrayList, HashMap map) {
        String strT;
        String strSubstring;
        List<String> listPathSegments;
        String str3 = str2 == null ? "" : str2;
        if (x.x(str3, "swiggy://", false)) {
            strT = x.t(str3, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str3, "toing://", false)) {
            strT = x.t(str3, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(str3, "instamart://", false) ? x.t(str3, "instamart://", "https://www.swiggy.com/", false) : str3;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(str3, "swiggy://", false) || x.x(str3, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str3, "instamart://", false) || x.x(str3, "swiggydiners://", false) || x.x(str3, "toing://", false)) {
            try {
                int length = str3.length();
                int iQ = StringsKt.Q(str3, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str3.charAt(iQ + 1) == '/' && str3.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str3.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    strSubstring = str3.substring(i3, i4);
                } else {
                    strSubstring = "";
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
            strSubstring = "";
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        boolean zEquals = strSubstring.equals("pageRefresh");
        in.swiggy.android.listingkit.handlers.c cVar = this.q;
        if (zEquals && cVar != null) {
            cVar.x0(str2, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
            return;
        }
        if (StringsKt.K(str2 != null ? str2 : "", "scrollTo", false) && cVar != null && cVar.a3(str2)) {
            return;
        }
        this.f75886g.h(str, str2, arrayList, map);
    }

    public final void K0(m mVar) {
        mVar.getClass();
        WidgetTheme widgetTheme = this.f75881a.a().f().getWidgetTheme();
        ThemeInfo defaultMode = widgetTheme != null ? widgetTheme.getDefaultMode() : null;
        int i2 = this.z == ThemeType.DINEOUT_LIGHT ? 0 : -1;
        boolean zB = mVar.b();
        ObservableField observableField = this.F;
        if (!zB) {
            observableField.f(Integer.valueOf(M0(i2, defaultMode != null ? defaultMode.getBackgroundColor() : null)));
            return;
        }
        String backgroundColor = defaultMode != null ? defaultMode.getBackgroundColor() : null;
        if (backgroundColor == null || StringsKt.T(backgroundColor)) {
            observableField.f(0);
        } else {
            observableField.f(Integer.valueOf(M0(i2, backgroundColor)));
        }
    }

    public final int M0(int i2, String str) {
        int i3;
        if (this.y != BusinessLine.Dineout) {
            return com.facebook.appevents.internal.e.Q(str, i2);
        }
        if (!in.swiggy.android.dlsutils.e.i(str)) {
            return (str == null || StringsKt.T(str)) ? i2 : com.facebook.appevents.internal.e.Q(str, i2);
        }
        int iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
        ThemeType themeType = this.z;
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i3 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = q.Theme_Swiggy_Dineout_Light;
        }
        return this.f75885f.t(iF, i3);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.R = true;
        if (this.I) {
            this.T.f(Boolean.TRUE);
            this.U.f(LifeCycleVideoViewConstants.ON_APPEARED);
        }
        if (this.J) {
            this.N.f(true);
        }
        if (!this.d2) {
            n();
            for (in.swiggy.android.widget.multisizemxn.view.b bVar : F0().f76002a) {
                if (bVar instanceof s) {
                    ((s) bVar).n();
                }
            }
        }
        for (in.swiggy.android.widget.multisizemxn.view.b bVar2 : F0().f76002a) {
            if (bVar2 instanceof r) {
                r rVar = (r) bVar2;
                rVar.x = false;
                rVar.y.f(rVar.v);
            } else if (bVar2 instanceof in.swiggy.android.widget.multisizemxn.item.h) {
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar = ((in.swiggy.android.widget.multisizemxn.item.h) bVar2).f75948h;
                if (((Boolean) eVar.X1.getF87262a()).booleanValue()) {
                    WeakReference weakReference = eVar.A1;
                    in.swiggy.android.mxn.feature.dynamicwidget.e.T0(weakReference != null ? (View) weakReference.get() : null, new in.swiggy.android.menupage.viewmodel.q(20));
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.R = false;
        if (this.I) {
            ObservableField observableField = this.T;
            if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
                observableField.f(Boolean.FALSE);
                this.U.f(LifeCycleVideoViewConstants.ON_HIDDEN);
            }
        }
        if (this.J) {
            this.N.f(false);
        }
        for (in.swiggy.android.widget.multisizemxn.view.b bVar : F0().f76002a) {
            if (bVar instanceof r) {
                r rVar = (r) bVar;
                rVar.x = true;
                rVar.y.f(false);
            } else if (bVar instanceof in.swiggy.android.widget.multisizemxn.item.h) {
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar = ((in.swiggy.android.widget.multisizemxn.item.h) bVar).f75948h;
                if (((Boolean) eVar.X1.getF87262a()).booleanValue()) {
                    WeakReference weakReference = eVar.A1;
                    in.swiggy.android.mxn.feature.dynamicwidget.e.T0(weakReference != null ? (View) weakReference.get() : null, new in.swiggy.android.menupage.viewmodel.q(21));
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ObservableBoolean observableBoolean = this.c2;
        if (i2 <= 0) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(true);
            observableBoolean.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String requestId;
        Padding padding;
        Iterator it;
        Padding padding2;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar;
        ArrayList arrayList;
        Padding padding3;
        int i2;
        Padding padding4;
        Padding padding5;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar2;
        Map<String, String> extraData;
        String requestId2;
        c6 c6Var;
        Map<String, String> extraData2;
        Map<String, String> extraData3;
        this.d2 = false;
        i iVar = (i) this.Y1.getF87262a();
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar3 = this.f75881a;
        List listE = dVar3.a().e();
        Padding widgetPadding = dVar3.a().f().getWidgetPadding();
        CardListStyle parentStyling = dVar3.getParentStyling();
        Padding padding6 = parentStyling != null ? parentStyling.getPadding() : null;
        StaggeredGridWidgetViewModel$init$items$1 staggeredGridWidgetViewModel$init$items$1 = new StaggeredGridWidgetViewModel$init$items$1(4, this, d.class, "handleItemClick", "handleItemClick(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/ArrayList;)V", 0);
        CardListStyle parentStyling2 = dVar3.getParentStyling();
        int containerWidthPx = parentStyling2 != null ? parentStyling2.getContainerWidthPx() : 0;
        boolean z = this.R;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar4 = iVar.f75949a;
        listE.getClass();
        Padding padding7 = this.T1;
        padding7.getClass();
        widgetPadding.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listE.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.home.model.staggeredgrid.e eVar = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.e) next;
            String strD = dVar4.a().d();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = dVar4.getContextMetadata();
            String str = "null";
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            aVar.getClass();
            HashMap map = this.w;
            LinkedHashMap linkedHashMap = new LinkedHashMap(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, strD, map));
            BusinessLine businessLine = BusinessLine.Instamart;
            BusinessLine businessLine2 = this.y;
            Function0 function0 = this.A;
            Padding padding8 = padding7;
            int i5 = containerWidthPx;
            if (businessLine2 == businessLine) {
                ArrayList arrayList3 = function0 != null ? (ArrayList) function0.invoke() : null;
                if (arrayList3 != null) {
                }
                linkedHashMap.put("bl", "IM");
                linkedHashMap.put("widgetId", strD);
            }
            Object objC = eVar.c();
            boolean z2 = objC instanceof GridImageItem;
            boolean z3 = z;
            int i6 = this.f75882c;
            if (z2) {
                Object objC2 = eVar.c();
                objC2.getClass();
                GridImageItem gridImageItem = (GridImageItem) objC2;
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.b bVarG = eVar.g();
                String strA = bVarG != null ? bVarG.a() : null;
                AnalyticsData analytics = gridImageItem.getAnalytics();
                if (analytics != null && (extraData3 = analytics.getExtraData()) != null) {
                    linkedHashMap.putAll(extraData3);
                }
                AnalyticsData analytics2 = gridImageItem.getAnalytics();
                if (analytics2 != null) {
                    analytics2.setExtraData(linkedHashMap);
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = iVar.b;
                in.swiggy.android.analytics.interfaces.a aVar2 = iVar.f75951d;
                k kVar = iVar.f75950c;
                String str2 = iVar.f75952e;
                String strA2 = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), iVar.f75952e, strD));
                in.swiggy.android.cappingsdk.b bVar = iVar.f75956i;
                Padding padding9 = widgetPadding;
                Padding padding10 = padding6;
                int i7 = i3;
                it = it2;
                padding3 = padding8;
                padding = padding9;
                padding2 = padding10;
                i2 = i5;
                in.swiggy.android.widget.multisizemxn.view.f fVar = new in.swiggy.android.widget.multisizemxn.view.f(in.swiggy.android.commons.utils.c.A(iVar.b, padding8, padding9, padding10, eVar.j(), i5), in.swiggy.android.commons.utils.c.A(iVar.b, padding8, padding9, padding10, eVar.d(), i5), in.swiggy.android.commons.utils.c.A(iVar.b, padding8, padding9, padding10, eVar.h(), i5), in.swiggy.android.commons.utils.c.A(iVar.b, padding8, padding9, padding10, eVar.e(), i5));
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVarI = eVar.i();
                in.swiggy.android.analytics.newrelic.b bVar2 = iVar.f75953f;
                SharedPreferences sharedPreferences = iVar.f75954g;
                in.swiggy.android.repositories.interfaces.b bVar3 = iVar.f75955h;
                in.swiggy.android.listingkit.handlers.c cVar2 = iVar.f75959l;
                h hVar = iVar.f75960m;
                n nVar = iVar.n;
                IFeatureFlags iFeatureFlags = iVar.o;
                v vVar = iVar.p;
                ThemeType themeType = iVar.q;
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.b bVarG2 = eVar.g();
                TextInfoV2 textInfoV2C = bVarG2 != null ? bVarG2.c() : null;
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.b bVarG3 = eVar.g();
                arrayList = arrayList2;
                dVar = dVar4;
                StaggeredGridWidgetViewModel$init$items$1 staggeredGridWidgetViewModel$init$items$2 = staggeredGridWidgetViewModel$init$items$1;
                staggeredGridWidgetViewModel$init$items$1 = staggeredGridWidgetViewModel$init$items$2;
                arrayList.add(new o(gridImageItem, strD, cVar, staggeredGridWidgetViewModel$init$items$2, aVar2, i7, kVar, str2, strA2, i6, linkedHashMap, bVar, fVar, bVar2, sharedPreferences, bVar3, gVarI, cVar2, hVar, nVar, iFeatureFlags, vVar, map, businessLine2, themeType, textInfoV2C, strA, bVarG3 != null ? bVarG3.b() : null, eVar.a(), eVar.f(), eVar.b(), iVar.t, iVar.u));
            } else {
                padding = widgetPadding;
                it = it2;
                padding2 = padding6;
                dVar = dVar4;
                arrayList = arrayList2;
                padding3 = padding8;
                i2 = i5;
                if (objC instanceof DynamicCreativeConfig) {
                    Object objC3 = eVar.c();
                    objC3.getClass();
                    DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) objC3;
                    AnalyticsData analytics3 = dynamicCreativeConfig.getAnalytics();
                    if (analytics3 != null && (extraData2 = analytics3.getExtraData()) != null) {
                        linkedHashMap.putAll(extraData2);
                    }
                    AnalyticsData analytics4 = dynamicCreativeConfig.getAnalytics();
                    if (analytics4 != null) {
                        analytics4.setExtraData(linkedHashMap);
                    }
                    in.swiggy.android.dynamicwidget.common.theme.b bVarB = new in.swiggy.android.dynamicwidget.common.theme.d(iVar.f75950c, iVar.f75953f).b(iVar.q);
                    float fA = in.swiggy.android.commons.utils.c.A(iVar.b, padding3, padding, padding2, eVar.j(), i2);
                    float fA2 = in.swiggy.android.commons.utils.c.A(iVar.b, padding3, padding, padding2, eVar.d(), i2);
                    float fA3 = in.swiggy.android.commons.utils.c.A(iVar.b, padding3, padding, padding2, eVar.h(), i2);
                    float fA4 = in.swiggy.android.commons.utils.c.A(iVar.b, padding3, padding, padding2, eVar.e(), i2);
                    padding = padding;
                    in.swiggy.android.widget.multisizemxn.view.f fVar2 = new in.swiggy.android.widget.multisizemxn.view.f(fA, fA2, fA3, fA4);
                    String str3 = iVar.f75952e;
                    in.swiggy.android.analytics.interfaces.a aVar3 = iVar.f75951d;
                    DynamicWidgetConfig dynamicWidgetConfig = dynamicCreativeConfig.getDynamicWidgetConfig();
                    dynamicWidgetConfig.getClass();
                    m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerEntityType");
                    a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
                    String strM = (a1Var == null || (c6Var = a1Var.f25993d) == null) ? null : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
                    FrequencyCapping frequencyCapping = dynamicCreativeConfig.getFrequencyCapping();
                    boolean cappingEnabled = frequencyCapping != null ? frequencyCapping.getCappingEnabled() : false;
                    DynamicWidgetConfig dynamicWidgetConfig2 = dynamicCreativeConfig.getDynamicWidgetConfig();
                    dynamicWidgetConfig2.getClass();
                    m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
                    a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                    String strM2 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
                    if (strM2 == null) {
                        strM2 = "";
                    }
                    String strA3 = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(strM, cappingEnabled, strM2, iVar.f75952e, strD));
                    RequestContextMetadata contextMetadata2 = dVar.getContextMetadata();
                    if (contextMetadata2 != null && (requestId2 = contextMetadata2.getRequestId()) != null) {
                        str = requestId2;
                    }
                    StaggeredGridWidgetViewModel$init$items$1 staggeredGridWidgetViewModel$init$items$3 = staggeredGridWidgetViewModel$init$items$1;
                    staggeredGridWidgetViewModel$init$items$1 = staggeredGridWidgetViewModel$init$items$3;
                    arrayList.add(new in.swiggy.android.widget.multisizemxn.item.h(dynamicCreativeConfig, bVarB, fVar2, strD, str3, aVar3, staggeredGridWidgetViewModel$init$items$3, strA3, i6, i3, str, businessLine2, map, function0, eVar.f(), eVar.k(), iVar.b, iVar.r));
                } else {
                    if (objC instanceof RemoteLottieItem) {
                        Object objC4 = eVar.c();
                        objC4.getClass();
                        RemoteLottieItem remoteLottieItem = (RemoteLottieItem) objC4;
                        AnalyticsData analytics5 = remoteLottieItem.getAnalytics();
                        if (analytics5 != null && (extraData = analytics5.getExtraData()) != null) {
                            linkedHashMap.putAll(extraData);
                        }
                        if (businessLine2 == businessLine) {
                            ArrayList arrayList4 = function0 != 0 ? (ArrayList) function0.invoke() : null;
                            if (arrayList4 != null) {
                            }
                            linkedHashMap.put("bl", "IM");
                        }
                        AnalyticsData analytics6 = remoteLottieItem.getAnalytics();
                        if (analytics6 != null) {
                            analytics6.setExtraData(new LinkedHashMap(linkedHashMap));
                        }
                        padding4 = padding;
                        padding5 = padding2;
                        containerWidthPx = i2;
                        padding7 = padding3;
                        dVar2 = dVar;
                        arrayList.add(new r(remoteLottieItem, staggeredGridWidgetViewModel$init$items$1, strD, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieItem.getEntityType(), remoteLottieItem.isFrequencyCappingEnabled(), remoteLottieItem.getId(), iVar.f75952e, strD)), i3, iVar.f75952e, iVar.f75951d, iVar.b, iVar.f75950c, iVar.f75953f, iVar.f75954g, iVar.f75955h, linkedHashMap, iVar.f75956i, new in.swiggy.android.widget.multisizemxn.view.f(in.swiggy.android.commons.utils.c.A(iVar.b, padding7, padding4, padding5, eVar.j(), containerWidthPx), in.swiggy.android.commons.utils.c.A(iVar.b, padding7, padding4, padding5, eVar.d(), containerWidthPx), in.swiggy.android.commons.utils.c.A(iVar.b, padding7, padding4, padding5, eVar.h(), containerWidthPx), in.swiggy.android.commons.utils.c.A(iVar.b, padding7, padding4, padding5, eVar.e(), containerWidthPx)), iVar.f75957j, iVar.f75958k, iVar.o, iVar.p, iVar.f75959l, map, businessLine2, iVar.s, z3));
                    }
                    widgetPadding = padding4;
                    padding6 = padding5;
                    arrayList2 = arrayList;
                    dVar4 = dVar2;
                    i3 = i4;
                    z = z3;
                    it2 = it;
                }
            }
            padding4 = padding;
            dVar2 = dVar;
            padding5 = padding2;
            containerWidthPx = i2;
            padding7 = padding3;
            widgetPadding = padding4;
            padding6 = padding5;
            arrayList2 = arrayList;
            dVar4 = dVar2;
            i3 = i4;
            z = z3;
            it2 = it;
        }
        in.swiggy.android.widget.multisizemxn.view.d dVarF0 = F0();
        dVarF0.getClass();
        dVarF0.f76002a = arrayList2;
        dVarF0.f76005e++;
        in.swiggy.android.dochatbot.databinding.b bVar4 = dVarF0.f76004d;
        if (bVar4 != null) {
            ((GridContainer) bVar4.b).requestLayout();
        }
        this.f75891l.b(this.f75890k.k(new in.swiggy.android.tejas.payment.manager.b(new b(this, 0), 28)));
        MutableLiveData mutableLiveData = this.n;
        m mVar = (m) mutableLiveData.getValue();
        if (mVar != null) {
            K0(mVar);
        }
        in.swiggy.android.utils.toolargetool.d.z(mutableLiveData, this, new b(this, 1));
        b bVar5 = new b(this, 2);
        MutableLiveData mutableLiveData2 = this.r;
        mutableLiveData2.getClass();
        WeakReference<LifecycleOwner> lifecycleOwner = getLifecycleOwner();
        LifecycleOwner lifecycleOwner2 = lifecycleOwner != null ? lifecycleOwner.get() : null;
        if (lifecycleOwner2 != null) {
            mutableLiveData2.observe(lifecycleOwner2, new in.swiggy.android.commons.utils.m(new coil3.disk.a(bVar5, 27)));
        } else {
            in.swiggy.android.commons.utils.w.g("Trying to observe lifecycle in non compatible adapter? Please use ThemeableAdapter to observe item lifecycle");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String strD;
        String requestId;
        Integer position;
        String screenName;
        String context;
        Integer position2;
        String value;
        String impressionObjectName;
        String screenName2;
        Map<String, String> extraData;
        this.d2 = true;
        in.swiggy.android.commons.utils.w.e("ImpressionEventDelegate", "onImpression: impression-image-card");
        this.c2.f(true);
        BusinessLine businessLine = BusinessLine.Instamart;
        int iIntValue = 9999;
        in.swiggy.android.analytics.interfaces.a aVar = this.f75883d;
        mapC = null;
        Map mapC = null;
        HashMap map = this.w;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = this.f75881a;
        BusinessLine businessLine2 = this.y;
        if (businessLine2 != businessLine) {
            if (businessLine2 != BusinessLine.Events || map == null || (strD = (String) map.get("eventId")) == null) {
                strD = dVar.a().d();
            }
            String str = strD;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = dVar.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            String strD2 = dVar.a().d();
            aVar2.getClass();
            aVar.a(this.f75883d.s(this.b, "impression-image-card", str, this.f75882c, "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, strD2, map)));
            if (dVar.a().a() != null) {
                AnalyticsData analyticsDataA = dVar.a().a();
                String str2 = (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) ? "-" : screenName;
                String impressionObjectName2 = analyticsDataA != null ? analyticsDataA.getImpressionObjectName() : null;
                String value2 = analyticsDataA != null ? analyticsDataA.getValue() : null;
                if (analyticsDataA != null && (position = analyticsDataA.getPosition()) != null) {
                    iIntValue = position.intValue();
                }
                aVar.a(this.f75883d.f(iIntValue, str2, impressionObjectName2, value2, analyticsDataA != null ? analyticsDataA.getContext() : null));
                return;
            }
            return;
        }
        AnalyticsData analyticsDataA2 = dVar.a().a();
        if (analyticsDataA2 != null && (extraData = analyticsDataA2.getExtraData()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            Function0 function0 = this.A;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            }
            linkedHashMap.put("bl", "IM");
            mapC = linkedHashMap;
        }
        String str3 = (analyticsDataA2 == null || (screenName2 = analyticsDataA2.getScreenName()) == null) ? "-" : screenName2;
        String str4 = (analyticsDataA2 == null || (impressionObjectName = analyticsDataA2.getImpressionObjectName()) == null) ? "-" : impressionObjectName;
        String str5 = (analyticsDataA2 == null || (value = analyticsDataA2.getValue()) == null) ? "-" : value;
        if (analyticsDataA2 != null && (position2 = analyticsDataA2.getPosition()) != null) {
            iIntValue = position2.intValue();
        }
        int i2 = iIntValue;
        String str6 = (analyticsDataA2 == null || (context = analyticsDataA2.getContext()) == null) ? "-" : context;
        if (mapC == null) {
            mapC = p0.c();
        }
        aVar.a(this.f75883d.s(str3, str4, str5, i2, str6, mapC));
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        if (this.I) {
            this.U.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
        }
        F0().f76004d = null;
        super.onRelease();
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final in.swiggy.android.tejas.commons.listing.grid.model.ThemeType r1() {
        ThemeInfo defaultMode;
        in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType;
        if (this.z == ThemeType.DARK) {
            return in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK;
        }
        WidgetTheme widgetTheme = this.f75881a.a().f().getWidgetTheme();
        return (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT : themeType;
    }
}
