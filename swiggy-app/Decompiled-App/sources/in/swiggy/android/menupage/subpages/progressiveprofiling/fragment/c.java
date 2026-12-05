package in.swiggy.android.menupage.subpages.progressiveprofiling.fragment;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.repositories.saveablecontexts.d;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f56669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.menupage.profilingsignal.b f56671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f56672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f56673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f56674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f56675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f56676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f56677m;
    public final e n;
    public final e o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public String x;
    public final a y;
    public final Lazy z;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(c.class, "banner", "getBanner()Lin/swiggy/android/tejas/feature/home/model/progressivebanner/Banner;", 0);
        q.f87457a.getClass();
        A = new k[]{propertyReference1Impl, new PropertyReference1Impl(c.class, "screenName", "getScreenName()Ljava/lang/String;", 0), new PropertyReference1Impl(c.class, "widgetId", "getWidgetId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(c.class, "identifier", "getIdentifier()Ljava/lang/String;", 0)};
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a] */
    public c(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.menupage.profilingsignal.b bVar, in.swiggy.android.cappingsdk.b bVar2, d dVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        bVar2.getClass();
        dVar.getClass();
        this.f56668d = cVar;
        this.f56669e = kVar;
        this.f56670f = aVar;
        this.f56671g = bVar;
        this.f56672h = bVar2;
        this.f56673i = dVar;
        final int i2 = 0;
        final int i3 = 7;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f56674j = j0VarB;
        this.f56675k = i.c(j0VarB);
        int i4 = 28;
        this.f56676l = new e(i4);
        this.f56677m = new e(i4);
        this.n = new e(i4);
        this.o = new e(i4);
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i5 = i2;
                c cVar2 = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        final int i5 = 1;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i6 = i5;
                c cVar2 = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        final int i6 = 2;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i7 = i6;
                c cVar2 = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        final int i7 = 3;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i8 = i7;
                c cVar2 = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        final int i8 = 4;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i9 = i8;
                c cVar2 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        final int i9 = 5;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i10 = i9;
                c cVar2 = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        final int i10 = 6;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i11 = i10;
                c cVar2 = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i11 = i3;
                c cVar2 = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
        this.x = "close";
        final int i11 = 8;
        this.y = new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i12 = i11;
                c cVar2 = this.b;
                switch (i12) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        };
        final int i12 = 9;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String entityId;
                TextMessage title;
                String text;
                String color;
                TextMessage title2;
                TextMessage subtitle;
                String text2;
                String color2;
                TextMessage subtitle2;
                CTA primaryCta;
                String text3;
                CTA secondaryCta;
                String text4;
                String strM;
                AccessibilityData accessibility;
                int i13 = i12;
                c cVar2 = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar2 = cVar2.f56669e;
                        int iN = kVar2.n(g.dimen_70dp);
                        int iN2 = kVar2.n(g.dimen_70dp);
                        MapBuilder mapBuilder = new MapBuilder();
                        Banner bannerS3 = cVar2.S3();
                        if (bannerS3 != null && (entityId = bannerS3.getEntityId()) != null) {
                            mapBuilder.put("id", entityId);
                        }
                        MapBuilder mapBuilderB = mapBuilder.b();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = cVar2.f56668d;
                        Banner bannerS4 = cVar2.S3();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVar3, iN2, iN, bannerS4 != null ? bannerS4.getIconId() : null, null, mapBuilderB, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 1:
                        return cVar2.f56669e.f(com.bumptech.glide.d.Q());
                    case 2:
                        Banner bannerS5 = cVar2.S3();
                        return (bannerS5 == null || (title = bannerS5.getTitle()) == null || (text = title.getText()) == null) ? "" : text;
                    case 3:
                        Banner bannerS6 = cVar2.S3();
                        if (bannerS6 == null || (title2 = bannerS6.getTitle()) == null || (color = title2.getColor()) == null) {
                            color = "color_positive";
                        }
                        return in.swiggy.android.dlsutils.e.c(color, "text_color_high_emphasis");
                    case 4:
                        Banner bannerS7 = cVar2.S3();
                        return (bannerS7 == null || (subtitle = bannerS7.getSubtitle()) == null || (text2 = subtitle.getText()) == null) ? "" : text2;
                    case 5:
                        Banner bannerS8 = cVar2.S3();
                        if (bannerS8 == null || (subtitle2 = bannerS8.getSubtitle()) == null || (color2 = subtitle2.getColor()) == null) {
                            color2 = "text_color_high_emphasis";
                        }
                        return in.swiggy.android.dlsutils.e.c(color2, "text_color_high_emphasis");
                    case 6:
                        Banner bannerS9 = cVar2.S3();
                        return (bannerS9 == null || (primaryCta = bannerS9.getPrimaryCta()) == null || (text3 = primaryCta.getText()) == null) ? "" : text3;
                    case 7:
                        Banner bannerS10 = cVar2.S3();
                        return (bannerS10 == null || (secondaryCta = bannerS10.getSecondaryCta()) == null || (text4 = secondaryCta.getText()) == null) ? "" : text4;
                    case 8:
                        cVar2.x = "close";
                        cVar2.R3();
                        return Unit.f87273a;
                    default:
                        Banner bannerS11 = cVar2.S3();
                        if (bannerS11 == null || (accessibility = bannerS11.getAccessibility()) == null || (strM = accessibility.getAltText()) == null) {
                            strM = w.m((String) cVar2.r.getF87262a(), "\n", (String) cVar2.t.getF87262a());
                        }
                        return new ObservableField(strM);
                }
            }
        });
    }

    public final void R3() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ProgressiveProfilingMenuBottomSheetViewModel$dismiss$1(this, null), 3);
    }

    public final Banner S3() {
        return (Banner) this.f56676l.getValue(this, A[0]);
    }

    public final void T3(CTA cta, String str) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(b1.f87717a, kotlinx.coroutines.scheduling.d.f88225a, null, new ProgressiveProfilingMenuBottomSheetViewModel$callSignalAPI$1(cta, this, null), 2);
        R3();
        this.x = str;
        String link = cta != null ? cta.getLink() : null;
        if (link == null || link.length() == 0) {
            this.x = "skip";
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String entityId;
        String entityType;
        if (S3() == null) {
            R3();
            return;
        }
        Banner bannerS3 = S3();
        if ((bannerS3 != null ? bannerS3.getFrequencyCapping() : null) != null) {
            CappingMode cappingMode = CappingMode.VIEW;
            cappingMode.getClass();
            Banner bannerS4 = S3();
            if ((bannerS4 != null ? bannerS4.getEntityId() : null) != null) {
                Banner bannerS5 = S3();
                String str = "";
                if (bannerS5 == null || (entityId = bannerS5.getEntityId()) == null) {
                    entityId = "";
                }
                Banner bannerS6 = S3();
                if (bannerS6 != null && (entityType = bannerS6.getEntityType()) != null) {
                    str = entityType;
                }
                Banner bannerS7 = S3();
                this.f56672h.c(cappingMode, new in.swiggy.android.cappingsdk.a(entityId, str, bannerS7 != null ? bannerS7.getFrequencyCapping() : null, false));
            }
        }
        k[] kVarArr = A;
        this.f56670f.a(this.f56670f.i((String) this.f56677m.getValue(this, kVarArr[1]), "impression-half-card-filter", (String) this.n.getValue(this, kVarArr[2]), "-", "-", p0.i(new Pair(LogCategory.CONTEXT, (String) this.o.getValue(this, kVarArr[3])))));
        this.f56673i.j(-1);
    }
}
