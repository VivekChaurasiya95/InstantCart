package in.swiggy.android.feature.progressivebanner;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.Params;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.QuizProgressUpdatePayload;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.listingkit.widgets.d implements s, in.swiggy.android.listingkit.interfaces.b {
    public final ObservableBoolean A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final Lazy E;
    public final Lazy F;
    public final ColorDrawable G;
    public final Padding H;
    public final Padding I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final Lazy R;
    public String S;
    public final ObservableField T;
    public final ObservableField U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.progressivebanner.e f49888a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f49890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f49891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f49892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.progressivebanner.d f49893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f49895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f49896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.processors.a f49897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f49898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Banner f49899m;
    public final HashMap n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;
    public final Lazy v;
    public final Lazy w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableBoolean z;

    public g(in.swiggy.android.tejas.feature.home.model.progressivebanner.e eVar, String str, int i2, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.cappingsdk.b bVar, io.reactivex.internal.disposables.a aVar2, io.reactivex.processors.a aVar3, MutableLiveData mutableLiveData) {
        String altText;
        String altTextCta;
        String text;
        String color;
        String text2;
        String color2;
        String text3;
        final int i3 = 0;
        str.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        mutableLiveData.getClass();
        this.f49888a = eVar;
        this.b = str;
        this.f49889c = i2;
        this.f49890d = kVar;
        this.f49891e = cVar;
        this.f49892f = kVar2;
        this.f49893g = dVar;
        this.f49894h = aVar;
        this.f49895i = bVar;
        this.f49896j = aVar2;
        this.f49897k = aVar3;
        this.f49898l = mutableLiveData;
        Banner bannerA = eVar.a().a();
        this.f49899m = bannerA;
        HashMap map = new HashMap();
        String entityId = bannerA.getEntityId();
        if (entityId != null) {
        }
        String strC = eVar.a().c();
        if (strC != null) {
            map.put("widgetId", strC);
        }
        this.n = map;
        TextMessage title = bannerA.getTitle();
        String str2 = "";
        ObservableField observableField = new ObservableField((title == null || (text3 = title.getText()) == null) ? "" : text3);
        this.o = observableField;
        TextMessage title2 = bannerA.getTitle();
        this.p = new ObservableField(in.swiggy.android.dlsutils.e.c((title2 == null || (color2 = title2.getColor()) == null) ? "text_color_high_emphasis" : color2, "text_color_high_emphasis"));
        this.q = new ObservableField(TextStyle.HEADER5_BLACK);
        TextMessage subtitle = bannerA.getSubtitle();
        ObservableField observableField2 = new ObservableField((subtitle == null || (text2 = subtitle.getText()) == null) ? "" : text2);
        this.r = observableField2;
        TextMessage subtitle2 = bannerA.getSubtitle();
        this.s = new ObservableField(in.swiggy.android.dlsutils.e.c((subtitle2 == null || (color = subtitle2.getColor()) == null) ? "text_color_high_emphasis" : color, "text_color_high_emphasis"));
        this.t = new ObservableField(TextStyle.BODY2_REGULAR);
        CTA primaryCta = bannerA.getPrimaryCta();
        if (primaryCta != null && (text = primaryCta.getText()) != null) {
            str2 = text;
        }
        ObservableField observableField3 = new ObservableField(str2);
        this.u = observableField3;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i4 = i3;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i4) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        final int i4 = 1;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i5 = i4;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i5) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        this.x = new ObservableField(0);
        this.y = new ObservableField(0);
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.B = new ObservableField(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(108.0f, context)));
        this.C = new ObservableField(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(122.0f, context)));
        this.D = new ObservableField();
        final int i5 = 2;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i6 = i5;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i6) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        final int i6 = 3;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i7 = i6;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i7) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        this.G = new ColorDrawable(-1);
        this.H = eVar.a().d();
        ContainerStyle containerStyleB = eVar.a().b();
        Padding containerPadding = containerStyleB != null ? containerStyleB.getContainerPadding() : null;
        this.I = containerPadding;
        final int i7 = 4;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i8 = i7;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        final int i8 = 5;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i9 = i8;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i9) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        final int i9 = 6;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i10 = i9;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i10) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        final int i10 = 7;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i11 = i10;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i11) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        final int i11 = 8;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.progressivebanner.e
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CtaMetaInfo meta;
                String ctaTextColor;
                CtaMetaInfo meta2;
                String ctaTextColor2;
                int i12 = i11;
                String str3 = "color_primary";
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                g gVar = this.b;
                switch (i12) {
                    case 0:
                        CTA primaryCta2 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta2 != null && (meta = primaryCta2.getMeta()) != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                            str3 = ctaTextColor;
                        }
                        return in.swiggy.android.dlsutils.e.c(str3, "text_color_high_emphasis");
                    case 1:
                        CTA primaryCta3 = gVar.f49899m.getPrimaryCta();
                        if (primaryCta3 != null && (meta2 = primaryCta3.getMeta()) != null && (ctaTextColor2 = meta2.getCtaTextColor()) != null) {
                            str3 = ctaTextColor2;
                        }
                        return Integer.valueOf(in.swiggy.android.dlsutils.e.f(str3, "button_background_primary"));
                    case 2:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) gVar.f49891e).b.d());
                    case 3:
                        return in.swiggy.android.commons.utils.contextservice.c.a(gVar.f49891e, gVar.f49899m.getBackgroundImageId(), gVar.n);
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f49891e;
                        Padding padding = gVar.H;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f49891e;
                        Padding padding2 = gVar.H;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar.f49891e;
                        Padding padding3 = gVar.H;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = gVar.f49891e;
                        Padding padding4 = gVar.H;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = gVar.f49891e;
                        Padding padding5 = gVar.I;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                }
            }
        });
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.O = new ObservableField(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(containerPadding != null ? containerPadding.getBottom() : 0.0f, context)));
        this.P = new ObservableField(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(containerPadding != null ? containerPadding.getLeft() : f2, context)));
        this.Q = new ObservableField(0);
        this.R = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(29));
        this.S = CLConstants.MODE_INITIAL;
        AccessibilityData accessibility = bannerA.getAccessibility();
        if (accessibility == null || (altText = accessibility.getAltText()) == null) {
            altText = observableField.b + "\n" + observableField2.b;
        }
        this.T = new ObservableField(altText);
        AccessibilityData accessibility2 = bannerA.getAccessibility();
        this.U = new ObservableField((accessibility2 == null || (altTextCta = accessibility2.getAltTextCta()) == null) ? (String) observableField3.b : altTextCta);
    }

    public static String I0(String str, LinkedHashMap linkedHashMap) {
        String name;
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("webview_url");
        if (queryParameter != null) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                String strDecode = URLDecoder.decode(queryParameter, charset.toString());
                Uri.Builder builderClearQuery = Uri.parse(strDecode).buildUpon().clearQuery();
                strDecode.getClass();
                String strEncode = URLEncoder.encode((String) StringsKt.d0(in.swiggy.android.widget.grid.rxcards.view.di.b.y(strDecode, linkedHashMap), new char[]{'?'}).get(1), charset.toString());
                return (uri.getScheme() + "://" + uri.getHost() + "?isQuiz=true&").concat("webview_url=" + builderClearQuery + "?" + strEncode);
            } catch (UnsupportedEncodingException e2) {
                w.g("Error in processing quiz start url : " + e2);
            } catch (IllegalCharsetNameException e3) {
                if (g.class.isAnonymousClass()) {
                    name = g.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = g.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, e3);
            }
        }
        return str;
    }

    public final void F0(int i2, Params params) {
        String str;
        boolean z;
        boolean z2;
        String strT;
        String subtitle;
        Integer intOrNull;
        Integer intOrNull2;
        String title;
        in.swiggy.android.tejas.feature.home.model.progressivebanner.a inProgressState;
        String text;
        String text2;
        String text3;
        String altText;
        String altTextCta;
        in.swiggy.android.tejas.feature.home.model.progressivebanner.a endState;
        Banner banner = this.f49899m;
        String str2 = "";
        ObservableField observableField = this.s;
        ObservableField observableField2 = this.p;
        in.swiggy.android.tejas.feature.home.model.progressivebanner.d dVar = this.f49893g;
        ObservableField observableField3 = this.Q;
        ObservableBoolean observableBoolean = this.z;
        ObservableBoolean observableBoolean2 = this.A;
        ObservableField observableField4 = this.t;
        ObservableField observableField5 = this.q;
        ObservableField observableField6 = this.u;
        ObservableField observableField7 = this.r;
        ObservableField observableField8 = this.o;
        String str3 = "continue";
        if (i2 >= 100) {
            this.S = "completed";
            K0((dVar == null || (endState = dVar.getEndState()) == null) ? null : endState.getIconId(), 108.0f, 122.0f);
            if (dVar != null) {
                in.swiggy.android.tejas.feature.home.model.progressivebanner.a endState2 = dVar.getEndState();
                observableField8.f(endState2 != null ? endState2.getTitle() : null);
                observableField2.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
                observableField5.f(TextStyle.BODY2_REGULAR);
                observableField7.f(endState2 != null ? endState2.getSubtitle() : null);
                observableField4.f(TextStyle.HEADER5_BLACK);
                observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                String iconId = endState2 != null ? endState2.getIconId() : null;
                observableBoolean2.f(!(iconId == null || iconId.length() == 0));
            }
            observableField6.f("");
            observableBoolean.f(false);
            observableField3.f(0);
            str = CLConstants.MODE_INITIAL;
        } else if (i2 == 0) {
            str = CLConstants.MODE_INITIAL;
            this.S = str;
            K0(banner.getIconId(), 108.0f, 122.0f);
            TextMessage title2 = banner.getTitle();
            if (title2 == null || (text = title2.getText()) == null) {
                text = "";
            }
            observableField8.f(text);
            observableField5.f(TextStyle.HEADER5);
            TextMessage subtitle2 = banner.getSubtitle();
            if (subtitle2 == null || (text2 = subtitle2.getText()) == null) {
                text2 = "";
            }
            observableField7.f(text2);
            observableField4.f(TextStyle.BODY2_REGULAR);
            CTA primaryCta = banner.getPrimaryCta();
            if (primaryCta != null && (text3 = primaryCta.getText()) != null) {
                str2 = text3;
            }
            observableField6.f(str2);
            String iconId2 = banner.getIconId();
            observableBoolean2.f(!(iconId2 == null || iconId2.length() == 0));
            observableBoolean.f(false);
            observableField3.f(0);
        } else {
            str = CLConstants.MODE_INITIAL;
            str3 = str3;
            this.S = str3;
            if (params != null) {
                K0((dVar == null || (inProgressState = dVar.getInProgressState()) == null) ? null : inProgressState.getIconId(), 38.0f, 50.0f);
                if (dVar != null) {
                    in.swiggy.android.tejas.feature.home.model.progressivebanner.a inProgressState2 = dVar.getInProgressState();
                    observableField8.f((inProgressState2 == null || (title = inProgressState2.getTitle()) == null) ? null : x.t(title, "%d", String.valueOf(this.y.b), false));
                    observableField2.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
                    observableField5.f(TextStyle.BODY2_REGULAR);
                    String str4 = params.b;
                    int iIntValue = (str4 == null || (intOrNull2 = StringsKt.toIntOrNull(str4)) == null) ? 0 : intOrNull2.intValue();
                    String str5 = params.f65805a;
                    int iIntValue2 = iIntValue - ((str5 == null || (intOrNull = StringsKt.toIntOrNull(str5)) == null) ? 0 : intOrNull.intValue());
                    if (inProgressState2 == 0 || (subtitle = inProgressState2.getSubtitle()) == null) {
                        z2 = false;
                        strT = null;
                    } else {
                        z2 = false;
                        strT = x.t(subtitle, "%d", String.valueOf(iIntValue2), false);
                    }
                    observableField7.f(strT != null ? x.t(strT, "questions", iIntValue2 > 0 ? "questions" : "question", true) : null);
                    observableField4.f(TextStyle.HEADER5_BLACK);
                    observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                    String iconId3 = inProgressState2 != 0 ? inProgressState2.getIconId() : null;
                    z = true;
                    observableBoolean2.f(!((iconId3 == null || iconId3.length() == 0) ? true : z2));
                } else {
                    str3 = str3;
                    z = true;
                }
                observableField6.f(this.f49890d.getString(in.swiggy.android.nux_kit.c.continue_text));
                observableBoolean.f(z);
                Padding padding = this.I;
                observableField3.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((in.swiggy.android.commons.utils.contextservice.b) this.f49891e).f31949a)));
            } else {
                str3 = str3;
            }
        }
        String str6 = this.S;
        boolean zE = Intrinsics.e(str6, str);
        ObservableField observableField9 = this.T;
        ObservableField observableField10 = this.U;
        if (zE) {
            AccessibilityData accessibility = banner.getAccessibility();
            if (accessibility == null || (altText = accessibility.getAltText()) == null) {
                altText = observableField8.b + "\n" + observableField7.b;
            }
            observableField9.f(altText);
            AccessibilityData accessibility2 = banner.getAccessibility();
            if (accessibility2 == null || (altTextCta = accessibility2.getAltTextCta()) == null) {
                altTextCta = (String) observableField6.b;
            }
            observableField10.f(altTextCta);
            return;
        }
        if (Intrinsics.e(str6, str3)) {
            observableField9.f(observableField8.b + "\n" + observableField7.b);
            observableField10.f(observableField6.b);
            return;
        }
        observableField9.f(observableField8.b + "\n" + observableField7.b);
        observableField10.f(null);
    }

    public final void K0(String str, float f2, float f3) {
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f49891e;
        Integer numValueOf = Integer.valueOf(com.google.android.play.core.appupdate.b.Q(f2, bVar.f31949a));
        ObservableField observableField = this.B;
        observableField.f(numValueOf);
        Integer numValueOf2 = Integer.valueOf(com.google.android.play.core.appupdate.b.Q(f3, bVar.f31949a));
        ObservableField observableField2 = this.C;
        observableField2.f(numValueOf2);
        Integer num = (Integer) observableField2.b;
        int iIntValue = num != null ? num.intValue() : -1;
        Integer num2 = (Integer) observableField.b;
        int iIntValue2 = num2 != null ? num2.intValue() : -1;
        this.D.f(in.swiggy.android.commons.utils.contextservice.c.f(this.f49891e, iIntValue, iIntValue2, str, null, this.n, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        io.reactivex.processors.a aVar = this.f49897k;
        aVar.getClass();
        this.f49896j.b(new io.reactivex.internal.operators.flowable.k(aVar).k(new in.swiggy.android.feature.collection.compose.d(new f(this, 0), 14)));
        in.swiggy.android.utils.toolargetool.d.z(this.f49898l, this, new f(this, 1));
        Integer num = (Integer) this.y.b;
        int iIntValue = num != null ? num.intValue() : 0;
        QuizProgressUpdatePayload quizProgressUpdatePayload = (QuizProgressUpdatePayload) aVar.s();
        F0(iIntValue, quizProgressUpdatePayload != null ? quizProgressUpdatePayload.f65810a : null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String requestId;
        this.f49895i.c(CappingMode.VIEW, x());
        in.swiggy.android.tejas.feature.home.model.progressivebanner.e eVar = this.f49888a;
        String strC = eVar.a().c();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = eVar.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String strC2 = eVar.a().c();
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strC2);
        mapC.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, this.S);
        this.f49894h.a(this.f49894h.s(this.b, "impression-quiz-widget", strC, this.f49889c, "-", mapC));
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final boolean v() {
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        Banner banner = this.f49899m;
        String entityId = banner.getEntityId();
        if (entityId == null) {
            entityId = "";
        }
        String entityType = banner.getEntityType();
        return new in.swiggy.android.cappingsdk.a(entityId, entityType != null ? entityType : "", banner.getFrequencyCapping(), false);
    }
}
