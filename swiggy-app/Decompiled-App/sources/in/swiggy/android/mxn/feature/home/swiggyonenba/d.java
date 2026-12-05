package in.swiggy.android.mxn.feature.home.swiggyonenba;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.a0;
import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.h;
import in.swiggy.android.mxn.i;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {
    public final HashMap A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final String G;
    public final int H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final int M;
    public final String N;
    public final String O;
    public final int P;
    public final String Q;
    public final b R;
    public final b S;
    public final in.swiggy.address.formV2.ui.buildingPhoto.e T;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a f59028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59029l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.basevm.c f59030m;
    public final String n;
    public final String o;
    public final k p;
    public final in.swiggy.android.commons.utils.contextservice.c q;
    public final String r;
    public final in.swiggy.android.cappingsdk.b s;
    public final in.swiggy.android.analytics.newrelic.b t;
    public Application u;
    public final Lazy v;
    public final ObservableField w;
    public final ObservableField x;
    public final RemoteLottieItem y;
    public final String z;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v42, types: [in.swiggy.android.mxn.feature.home.swiggyonenba.b] */
    /* JADX WARN: Type inference failed for: r0v43, types: [in.swiggy.android.mxn.feature.home.swiggyonenba.b] */
    public d(in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a aVar, int i2, in.swiggy.android.mxn.grid.basevm.c cVar, String str, int i3, String str2, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.commonsui.view.fonts.d dVar, String str3, in.swiggy.android.cappingsdk.b bVar, w wVar, p pVar, in.swiggy.android.analytics.newrelic.b bVar2) {
        String strH;
        in.swiggy.android.commons.utils.contextservice.c cVar3;
        RemoteLottieProperties remoteLottieProperties;
        RemoteLottieProperties remoteLottieProperties2;
        String fallbackImage;
        aVar.getClass();
        str.getClass();
        str2.getClass();
        aVar2.getClass();
        kVar.getClass();
        cVar2.getClass();
        dVar.getClass();
        bVar.getClass();
        wVar.getClass();
        pVar.getClass();
        bVar2.getClass();
        String strF = aVar.a().f();
        String strD = aVar.a().d();
        String str4 = strD == null ? "" : strD;
        String strF2 = aVar.a().f();
        String strD2 = aVar.a().d();
        super(aVar2, "impression-nba-widget", strF, str4, "click-nba-widget", strF2, strD2 == null ? "" : strD2, i3);
        this.f59028k = aVar;
        this.f59029l = i2;
        this.f59030m = cVar;
        this.n = str;
        this.o = str2;
        this.p = kVar;
        this.q = cVar2;
        this.r = str3;
        this.s = bVar;
        this.t = bVar2;
        final int i4 = 0;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar2 = this.b;
                switch (i5) {
                    case 0:
                        return dVar2.p.f(dVar2.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar2.q;
                        int i6 = dVar2.C;
                        int i7 = dVar2.B;
                        String strH2 = dVar2.f59028k.a().h();
                        if (strH2 == null) {
                            strH2 = "";
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(i6, i7, strH2, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, dVar2.A, false, false);
                    case 2:
                        return dVar2.p.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = dVar2.q;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(dVar2.E, dVar2.D, dVar2.f59028k.a().g(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, dVar2.A, false, false);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = dVar2.q;
                        k kVar2 = dVar2.p;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar6).z(kVar2.n(i.dimen_460dp), kVar2.n(i.dimen_460dp), dVar2.f59028k.a().a(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar6).r() : null, dVar2.A, false, false);
                }
            }
        });
        this.w = new ObservableField();
        this.x = new ObservableField();
        RemoteLottieItem remoteLottieItemI = aVar.a().i();
        this.y = remoteLottieItemI;
        RemoteLottieRepeatMode repeatMode = null;
        String lottieUrl = remoteLottieItemI != null ? remoteLottieItemI.getLottieUrl() : null;
        this.z = lottieUrl;
        HashMap mapE = p0.e(new Pair("id", aVar.a().f()));
        this.A = mapE;
        if (((lottieUrl != null && !StringsKt.T(lottieUrl)) || (strH = aVar.a().h()) == null || StringsKt.T(strH)) && (lottieUrl == null || StringsKt.T(lottieUrl))) {
            kVar.n(g.dimen_0dp);
        } else {
            kVar.n(g.dimen_8dp);
        }
        int iN = kVar.n(g.dimen_36dp);
        int iN2 = kVar.n(g.dimen_14dp);
        wVar.a();
        if (remoteLottieItemI == null || (fallbackImage = remoteLottieItemI.getFallbackImage()) == null) {
            cVar3 = cVar2;
        } else {
            mapE.put("bannerId", remoteLottieItemI.getId());
            if (fallbackImage.length() > 0) {
                cVar3 = cVar2;
                ((in.swiggy.android.commons.utils.contextservice.b) cVar3).z(iN2, iN, fallbackImage, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar3).r() : null, mapE, false, false);
            } else {
                cVar3 = cVar2;
            }
        }
        p.b(pVar, remoteLottieItemI != 0 ? remoteLottieItemI.getThumbnail() : null, iN2, iN, false, 120);
        if (remoteLottieItemI != 0 && (remoteLottieProperties2 = remoteLottieItemI.getRemoteLottieProperties()) != null) {
            repeatMode = remoteLottieProperties2.getRepeatMode();
        }
        if (repeatMode != null) {
            int i5 = c.f59027a[repeatMode.ordinal()];
        }
        if (remoteLottieItemI != 0 && (remoteLottieProperties = remoteLottieItemI.getRemoteLottieProperties()) != null) {
            remoteLottieProperties.getRepeatCount();
        }
        this.B = kVar.n(g.dimen_36dp);
        this.C = kVar.n(g.dimen_14dp);
        this.D = kVar.n(g.dimen_70dp);
        this.E = kVar.n(g.dimen_30dp);
        Pattern pattern = a0.f32549a;
        String strD3 = aVar.a().d();
        strD3 = strD3 == null ? "" : strD3;
        Font font = Font.DLSGilroyBold;
        a0.b(strD3, dVar, font);
        this.F = com.facebook.appevents.internal.e.Q(aVar.a().e(), h.color_676A6D);
        this.G = in.swiggy.android.commons.utils.contextservice.c.a(cVar3, aVar.a().h(), mapE);
        String strJ = aVar.a().j();
        a0.b(strJ == null ? "" : strJ, dVar, font);
        this.H = com.facebook.appevents.internal.e.Q(aVar.a().k(), h.color_676A6D);
        final int i6 = 1;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                d dVar2 = this.b;
                switch (i7) {
                    case 0:
                        return dVar2.p.f(dVar2.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar2.q;
                        int i8 = dVar2.C;
                        int i9 = dVar2.B;
                        String strH2 = dVar2.f59028k.a().h();
                        if (strH2 == null) {
                            strH2 = "";
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(i8, i9, strH2, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, dVar2.A, false, false);
                    case 2:
                        return dVar2.p.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = dVar2.q;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(dVar2.E, dVar2.D, dVar2.f59028k.a().g(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, dVar2.A, false, false);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = dVar2.q;
                        k kVar2 = dVar2.p;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar6).z(kVar2.n(i.dimen_460dp), kVar2.n(i.dimen_460dp), dVar2.f59028k.a().a(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar6).r() : null, dVar2.A, false, false);
                }
            }
        });
        final int i7 = 2;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                d dVar2 = this.b;
                switch (i8) {
                    case 0:
                        return dVar2.p.f(dVar2.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar2.q;
                        int i9 = dVar2.C;
                        int i10 = dVar2.B;
                        String strH2 = dVar2.f59028k.a().h();
                        if (strH2 == null) {
                            strH2 = "";
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(i9, i10, strH2, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, dVar2.A, false, false);
                    case 2:
                        return dVar2.p.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = dVar2.q;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(dVar2.E, dVar2.D, dVar2.f59028k.a().g(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, dVar2.A, false, false);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = dVar2.q;
                        k kVar2 = dVar2.p;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar6).z(kVar2.n(i.dimen_460dp), kVar2.n(i.dimen_460dp), dVar2.f59028k.a().a(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar6).r() : null, dVar2.A, false, false);
                }
            }
        });
        final int i8 = 3;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                d dVar2 = this.b;
                switch (i9) {
                    case 0:
                        return dVar2.p.f(dVar2.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar2.q;
                        int i10 = dVar2.C;
                        int i11 = dVar2.B;
                        String strH2 = dVar2.f59028k.a().h();
                        if (strH2 == null) {
                            strH2 = "";
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(i10, i11, strH2, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, dVar2.A, false, false);
                    case 2:
                        return dVar2.p.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = dVar2.q;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(dVar2.E, dVar2.D, dVar2.f59028k.a().g(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, dVar2.A, false, false);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = dVar2.q;
                        k kVar2 = dVar2.p;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar6).z(kVar2.n(i.dimen_460dp), kVar2.n(i.dimen_460dp), dVar2.f59028k.a().a(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar6).r() : null, dVar2.A, false, false);
                }
            }
        });
        final int i9 = 4;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                d dVar2 = this.b;
                switch (i10) {
                    case 0:
                        return dVar2.p.f(dVar2.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar2.q;
                        int i11 = dVar2.C;
                        int i12 = dVar2.B;
                        String strH2 = dVar2.f59028k.a().h();
                        if (strH2 == null) {
                            strH2 = "";
                        }
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(i11, i12, strH2, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, dVar2.A, false, false);
                    case 2:
                        return dVar2.p.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = dVar2.q;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(dVar2.E, dVar2.D, dVar2.f59028k.a().g(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, dVar2.A, false, false);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = dVar2.q;
                        k kVar2 = dVar2.p;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar6).z(kVar2.n(i.dimen_460dp), kVar2.n(i.dimen_460dp), dVar2.f59028k.a().a(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar6).r() : null, dVar2.A, false, false);
                }
            }
        });
        String strG = aVar.a().g();
        this.M = (strG == null || StringsKt.T(strG)) ? 8 : 0;
        this.N = "";
        this.O = "";
        this.P = i3;
        this.Q = "collection";
        this.R = new Function1(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i4;
                d dVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i10) {
                    case 0:
                        drawable.getClass();
                        in.swiggy.address.formV2.ui.buildingPhoto.e eVar = dVar2.T;
                        Boolean bool = Boolean.TRUE;
                        Integer numValueOf = Integer.valueOf(g.dimen_11dp);
                        String strD4 = dVar2.f59028k.a().d();
                        eVar.invoke(drawable, bool, numValueOf, strD4 != null ? strD4 : "");
                        break;
                    default:
                        drawable.getClass();
                        in.swiggy.address.formV2.ui.buildingPhoto.e eVar2 = dVar2.T;
                        Boolean bool2 = Boolean.FALSE;
                        Integer numValueOf2 = Integer.valueOf(g.dimen_10dp);
                        String strJ2 = dVar2.f59028k.a().j();
                        eVar2.invoke(drawable, bool2, numValueOf2, strJ2 != null ? strJ2 : "");
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.S = new Function1(this) { // from class: in.swiggy.android.mxn.feature.home.swiggyonenba.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i6;
                d dVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i10) {
                    case 0:
                        drawable.getClass();
                        in.swiggy.address.formV2.ui.buildingPhoto.e eVar = dVar2.T;
                        Boolean bool = Boolean.TRUE;
                        Integer numValueOf = Integer.valueOf(g.dimen_11dp);
                        String strD4 = dVar2.f59028k.a().d();
                        eVar.invoke(drawable, bool, numValueOf, strD4 != null ? strD4 : "");
                        break;
                    default:
                        drawable.getClass();
                        in.swiggy.address.formV2.ui.buildingPhoto.e eVar2 = dVar2.T;
                        Boolean bool2 = Boolean.FALSE;
                        Integer numValueOf2 = Integer.valueOf(g.dimen_10dp);
                        String strJ2 = dVar2.f59028k.a().j();
                        eVar2.invoke(drawable, bool2, numValueOf2, strJ2 != null ? strJ2 : "");
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.T = new in.swiggy.address.formV2.ui.buildingPhoto.e(this, 11);
    }

    public static void M0(String str, in.swiggy.android.dls.span.e eVar, boolean z) {
        str.getClass();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, "[[", "]]")) {
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                if (z) {
                    eVar.g(TextStyle.BUTTON4);
                } else {
                    eVar.g(TextStyle.BODY2_MEDIUM);
                }
            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                if (z) {
                    eVar.g(TextStyle.BUTTON4_BOLD);
                } else {
                    eVar.g(TextStyle.BODY2_BOLD);
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.N;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    public final void P0(String str, ObservableField observableField, in.swiggy.android.dls.span.e eVar, String str2, Function1 function1, boolean z) {
        if (str == null || !StringsKt.K(str, "<<", false)) {
            if (str == null) {
                str = "";
            }
            M0(str, eVar, z);
            observableField.f(eVar);
            return;
        }
        M0(new Regex("\\s*<<.*?>>").replace(str, ""), eVar, z);
        observableField.f(eVar);
        Application application = this.u;
        if (application != null) {
            com.facebook.appevents.ml.g.z(str2, application, function1);
        } else {
            Intrinsics.l("applicationContext");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.P);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a aVar = this.f59028k;
        P0(aVar.a().d(), this.w, eVar, this.G, this.R, true);
        P0(aVar.a().j(), this.x, eVar2, this.G, this.S, false);
        String str = this.z;
        if (str == null || StringsKt.T(str)) {
            return;
        }
        RemoteLottieItem remoteLottieItem = this.y;
        String fallbackImage = remoteLottieItem != null ? remoteLottieItem.getFallbackImage() : null;
        if (fallbackImage == null || StringsKt.T(fallbackImage)) {
            in.swiggy.android.analytics.newrelic.d.b(this.t, "swiggy_one_nba_lottie", this.z, this.n, this.o, null, remoteLottieItem != null ? remoteLottieItem.getId() : null);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    public final void onClick() {
        String type;
        String strN;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        String str = this.r;
        String str2 = this.n;
        super.Z0(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str2));
        in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a aVar = this.f59028k;
        CTA ctaB = aVar.a().b();
        if (ctaB != null && (type = ctaB.getType()) != null) {
            CTA ctaB2 = aVar.a().b();
            if (ctaB2 == null || (strN = ctaB2.getLink()) == null) {
                strN = "";
            }
            if (StringsKt.K(strN, "SWIGGY_ONE", false)) {
                strN = com.airbnb.lottie.compose.a.n(strN.concat(StringsKt.K(strN, "?", false) ? "&" : "?"), "source_widget_type=", str2, "&source_banner_id=", aVar.a().f());
            }
            this.f59030m.invoke(type, strN, null);
        }
        this.s.c(CappingMode.CLICK, x());
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.O;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        String entityId;
        String entityType;
        in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a aVar = this.f59028k;
        FrequencyCappingInfo frequencyCappingInfoC = aVar.a().c();
        String str = "";
        if (frequencyCappingInfoC == null || (entityId = frequencyCappingInfoC.getEntityId()) == null) {
            entityId = "";
        }
        FrequencyCappingInfo frequencyCappingInfoC2 = aVar.a().c();
        if (frequencyCappingInfoC2 != null && (entityType = frequencyCappingInfoC2.getEntityType()) != null) {
            str = entityType;
        }
        FrequencyCappingInfo frequencyCappingInfoC3 = aVar.a().c();
        return new in.swiggy.android.cappingsdk.a(entityId, str, frequencyCappingInfoC3 != null ? frequencyCappingInfoC3.getFrequencyCapping() : null, false);
    }
}
