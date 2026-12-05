package in.swiggy.android.discovery.usecases;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.collection.HeaderAppearance;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.RenderType;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.feature.listing.sharecta.model.ShareCTA;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.view.SwiggyToolbar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends in.swiggy.android.mvvm.aarch.a {
    public String A;
    public final HeaderAppearance A0;
    public final l A1;
    public boolean B;
    public boolean C;
    public String C0;
    public boolean D;
    public boolean E;
    public final Lazy F;
    public final ObservableFloat G;
    public final ObservableInt H;
    public final ObservableBoolean I;
    public final boolean J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public final boolean T;
    public final ObservableField U;
    public in.swiggy.android.services.h V;
    public ThemeType W;
    public in.swiggy.android.feature.home.viewmodel.a X;
    public in.swiggy.android.lottieloader.l Y;
    public final ObservableBoolean Z;
    public final ObservableBoolean c0;
    public final ObservableBoolean c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f42898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f42899e;
    public final ObservableField e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.lottieloader.k f42901g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f42902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f42904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.services.f f42905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.discovery.helpers.c f42906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f42907m;
    public final in.swiggy.android.commons.utils.a n;
    public final in.swiggy.android.apputils.d0 o;
    public final MediatorLiveData p;
    public final ObservableBoolean p0;
    public final k p1;
    public final MediatorLiveData q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public final ObservableField x;
    public final l x1;
    public String y;
    public final l y1;
    public String z;

    public o(q qVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.lottieloader.k kVar2, in.swiggy.android.listingkit.interfaces.k kVar3, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.k kVar4, in.swiggy.android.services.f fVar, in.swiggy.android.discovery.helpers.c cVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.apputils.d0 d0Var) {
        boolean zE;
        qVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        kVar3.getClass();
        kVar4.getClass();
        fVar.getClass();
        cVar2.getClass();
        this.f42898d = qVar;
        this.f42899e = cVar;
        this.f42900f = kVar;
        this.f42901g = kVar2;
        this.f42902h = kVar3;
        this.f42903i = aVar;
        this.f42904j = kVar4;
        this.f42905k = fVar;
        this.f42906l = cVar2;
        this.f42907m = bVar;
        this.n = aVar2;
        this.o = d0Var;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.p = mediatorLiveData;
        this.q = mediatorLiveData;
        this.s = "";
        this.t = "";
        this.x = new ObservableField();
        this.z = "";
        this.A = "";
        this.D = true;
        this.F = LazyKt.lazy(new l(this, 3));
        this.G = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.H = new ObservableInt(8);
        this.I = new ObservableBoolean(false);
        if (qVar.A() || qVar.B() || qVar.D()) {
            zE = Intrinsics.e(qVar.r("excludeTab"), in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        } else {
            zE = qVar.F() || qVar.f42943j;
        }
        this.J = zE;
        Boolean bool = Boolean.FALSE;
        this.K = new ObservableField(bool);
        this.L = new ObservableField(bool);
        this.M = new ObservableField(bool);
        this.N = new ObservableField(bool);
        this.O = new ObservableField(EmptyList.f87280a);
        this.P = new ObservableField(bool);
        this.Q = new ObservableField(bool);
        this.R = new ObservableField(Integer.valueOf(in.swiggy.android.commonsui.ui.h.ic_search_button_with_bg));
        this.S = new ObservableField(Integer.valueOf(in.swiggy.android.viewutils.e.ic_share_instamart));
        boolean z = qVar.o() == LayoutType.INSTAMART && qVar.u().equals("instamart/item-pass-selection-page");
        this.T = z;
        this.U = new ObservableField(Integer.valueOf(z ? in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg : in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg));
        this.W = ThemeType.LIGHT;
        this.Z = new ObservableBoolean(false);
        this.c0 = new ObservableBoolean(false);
        this.p0 = new ObservableBoolean(false);
        String strR = qVar.r("headerAppearance");
        HeaderAppearance headerAppearance = HeaderAppearance.HEADERLESS_DARK_ICONS;
        this.A0 = Intrinsics.e(strR, headerAppearance.getValue()) ? headerAppearance : HeaderAppearance.DEFAULT;
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableField();
        this.g1 = LazyKt.lazy(new l(this, 4));
        this.p1 = new k(this, 0);
        this.x1 = new l(this, 5);
        this.y1 = new l(this, 0);
        this.A1 = new l(this, 6);
    }

    public static boolean t4(String str) {
        try {
            String lastPathSegment = Uri.parse(StringsKt.u0(str).toString()).getLastPathSegment();
            if (lastPathSegment != null) {
                str = lastPathSegment;
            }
        } catch (Exception unused) {
        }
        String strK0 = StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, str, "");
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = strK0.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase.equals("json") || lowerCase.equals("lottie");
    }

    public final void A4(ThemeType themeType) {
        int i2;
        if (this.f42898d.c() == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
            i2 = in.swiggy.android.commonapp.g.ic_dineout_collection_back;
        } else {
            i2 = this.T ? in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg : in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg;
        }
        this.U.f(Integer.valueOf(i2));
    }

    public final void B4(String str, String str2) {
        String strQ;
        q qVar = this.f42898d;
        if (qVar.z()) {
            in.swiggy.android.services.h hVar = this.V;
            if (hVar != null) {
                hVar.j();
            }
            in.swiggy.android.services.h hVar2 = this.V;
            if (hVar2 != null) {
                hVar2.g(TextStyleV2.BODY1_NEUTRAL_BOLD);
            }
            in.swiggy.android.services.h hVar3 = this.V;
            if (hVar3 != null) {
                hVar3.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            in.swiggy.android.services.h hVar4 = this.V;
            if (hVar4 != null) {
                hVar4.j();
            }
            in.swiggy.android.services.h hVar5 = this.V;
            if (hVar5 != null) {
                hVar5.g(TextStyleV2.SUBHEADING1_NEUTRAL_BOLD);
            }
            in.swiggy.android.services.h hVar6 = this.V;
            if (hVar6 != null) {
                hVar6.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
            IFeatureFlags iFeatureFlagsE = this.f42901g.e();
            boolean zR = ((in.swiggy.android.discovery.datamanager.c) this.f42907m).r();
            if (com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) this.n).a()) || (com.facebook.appevents.j.O(iFeatureFlagsE.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && zR)) {
                in.swiggy.android.services.h hVar7 = this.V;
                if (hVar7 != null) {
                    Toolbar toolbar = hVar7.f64394a;
                    if (toolbar instanceof SwiggyToolbar) {
                        ((SwiggyToolbar) toolbar).W.G.setAllCaps(true);
                    }
                }
                in.swiggy.android.services.h hVar8 = this.V;
                if (hVar8 != null) {
                    hVar8.j();
                }
                in.swiggy.android.services.h hVar9 = this.V;
                if (hVar9 != null) {
                    hVar9.l(ThemeType.DARK);
                }
                in.swiggy.android.services.h hVar10 = this.V;
                if (hVar10 != null) {
                    hVar10.g(TextStyleV2.HEADER_H4_BIGGER);
                }
                in.swiggy.android.services.h hVar11 = this.V;
                if (hVar11 != null) {
                    hVar11.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                }
                in.swiggy.android.services.h hVar12 = this.V;
                if (hVar12 != null) {
                    Toolbar toolbar2 = hVar12.f64394a;
                    if (toolbar2 instanceof SwiggyToolbar) {
                        ((SwiggyToolbar) toolbar2).C(false, false);
                    }
                }
                in.swiggy.android.services.h hVar13 = this.V;
                if (hVar13 != null) {
                    Toolbar toolbar3 = hVar13.f64394a;
                    if (toolbar3 instanceof SwiggyToolbar) {
                        ((SwiggyToolbar) toolbar3).setNavigationUpButtonIconAppearance(in.swiggy.android.commonsui.ui.o.DefaultBackButtonIconAppearanceWhite);
                    }
                }
                in.swiggy.android.services.h hVar14 = this.V;
                if (hVar14 != null) {
                    hVar14.a();
                }
            }
        }
        if (this.B) {
            in.swiggy.android.services.h hVar15 = this.V;
            if (hVar15 != null) {
                Toolbar toolbar4 = hVar15.f64394a;
                if (toolbar4 instanceof SwiggyToolbar) {
                    ((SwiggyToolbar) toolbar4).setTitleAllCaps(false);
                }
            }
            in.swiggy.android.services.h hVar16 = this.V;
            if (hVar16 != null) {
                hVar16.h(str);
            }
        } else if (qVar.z() || qVar.A()) {
            in.swiggy.android.services.h hVar17 = this.V;
            if (hVar17 != null) {
                hVar17.h(str);
            }
        } else {
            in.swiggy.android.services.h hVar18 = this.V;
            if (hVar18 != null) {
                if (str != null) {
                    Locale locale = Locale.ROOT;
                    strQ = o6.q(locale, str, locale);
                } else {
                    strQ = null;
                }
                hVar18.h(strQ);
            }
        }
        in.swiggy.android.services.h hVar19 = this.V;
        if (hVar19 != null) {
            hVar19.f64394a.setSubtitle(str2);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void M3() {
        in.swiggy.android.lottieloader.l lVar = this.Y;
        if (lVar != null) {
            lVar.M3();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        if (this.B && this.H.b == 0) {
            y4(this.D);
        }
    }

    public final ObservableField R3() {
        return this.U;
    }

    public final ObservableField S3() {
        return this.x;
    }

    public final in.swiggy.android.analytics.gtm.c T3(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        q qVar = this.f42898d;
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            String str2 = this.C0;
            if (str2 == null) {
                str2 = "-";
            }
            linkedHashMap.put("requestId", str2);
            String strF = this.f42904j.f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            linkedHashMap.put("storeId", strF);
            linkedHashMap.put("bl", "IM");
            String strN = qVar.n();
            linkedHashMap.put("layoutId", strN != null ? strN : "-");
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f42903i.s(qVar.s(), str, "-", 9999, "-", linkedHashMap);
        cVarS.getClass();
        return cVarS;
    }

    public final boolean U3() {
        return this.J;
    }

    public final String V3() {
        return this.y;
    }

    public final ObservableBoolean W3() {
        return this.c1;
    }

    public final in.swiggy.android.lottieloader.l X3() {
        return this.Y;
    }

    public final ObservableBoolean Y3() {
        return this.c0;
    }

    public final ObservableInt Z3() {
        return this.H;
    }

    public final l a4() {
        return this.A1;
    }

    public final ObservableField b4() {
        return this.R;
    }

    public final Function0 c4() {
        return this.x1;
    }

    public final ObservableField d4() {
        return this.K;
    }

    public final ObservableField e4() {
        return this.S;
    }

    public final l f4() {
        return this.y1;
    }

    public final in.swiggy.android.feature.home.viewmodel.a g4() {
        return this.X;
    }

    public final ObservableBoolean h4() {
        return this.Z;
    }

    public final ObservableField i4() {
        return this.Q;
    }

    public final ObservableBoolean j4() {
        return this.I;
    }

    public final ObservableFloat k4() {
        return this.G;
    }

    public final ObservableField l4() {
        return this.M;
    }

    public final ObservableField m4() {
        return this.N;
    }

    public final ObservableField n4() {
        return this.O;
    }

    public final boolean o4() {
        return this.T;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        this.V = null;
        in.swiggy.android.lottieloader.l lVar = this.Y;
        if (lVar != null) {
            lVar.onCleared();
        }
    }

    /* JADX WARN: Code duplicated, block: B:213:0x0424  */
    /* JADX WARN: Code duplicated, block: B:219:0x043f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0441  */
    /* JADX WARN: Code duplicated, block: B:222:0x0447  */
    /* JADX WARN: Code duplicated, block: B:245:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:246:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:248:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:274:0x04b8 A[SYNTHETIC] */
    public final boolean p4(ThemeType themeType, ListingCardEntity listingCardEntity) {
        String ctaImage;
        in.swiggy.android.mvvm.services.k kVar;
        String strX;
        CTA ctaC;
        String text;
        boolean z;
        Object nVar;
        int i2;
        int iT;
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        in.swiggy.android.services.h hVar;
        GridHeaderData data;
        GridHeaderData data2;
        GridHeaderData data3;
        String queryParameter;
        in.swiggy.android.services.h hVar2;
        String placeholder;
        SearchBarItem data4;
        SearchBarItem data5;
        CTA cta;
        themeType.getClass();
        listingCardEntity.getClass();
        this.W = themeType;
        A4(themeType);
        boolean z2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.b;
        ObservableFloat observableFloat = this.G;
        ObservableInt observableInt = this.H;
        String subtitle = null;
        boolean z3 = true;
        boolean z4 = false;
        if (z2) {
            this.B = true;
            observableInt.f(0);
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            B4(((in.swiggy.android.tejas.feature.restaurant.model.b) listingCardEntity).a().f(), null);
            return true;
        }
        boolean z5 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a;
        ObservableField observableField = this.K;
        q qVar = this.f42898d;
        if (z5) {
            this.B = true;
            observableInt.f(0);
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            if (!this.J) {
                y4(true);
            }
            y4(true);
            in.swiggy.android.services.h hVar3 = this.V;
            if (hVar3 != null) {
                hVar3.e(new h(this, 1));
            }
            Bundle bundle = qVar.f42935a;
            B4(bundle != null ? bundle.getString("header_title") : null, null);
            in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity;
            if (aVar.a().getData() instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) {
                Object data6 = aVar.a().getData();
                data6.getClass();
                SearchBarEntity searchBarEntityB = ((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data6).b();
                if (searchBarEntityB != null && (data5 = searchBarEntityB.getData()) != null && (cta = data5.getCta()) != null) {
                    subtitle = cta.getLink();
                }
                this.r = subtitle;
                if (searchBarEntityB == null || (data4 = searchBarEntityB.getData()) == null || (placeholder = data4.getPlaceholder()) == null) {
                    placeholder = "";
                }
                this.A = placeholder;
                String str = this.r;
                if (str != null && str.length() != 0) {
                    observableField.f(Boolean.TRUE);
                    in.swiggy.android.services.h hVar4 = this.V;
                    if (hVar4 != null) {
                        hVar4.k(in.swiggy.android.commonsui.ui.h.ic_scrolled_search);
                        return true;
                    }
                }
            }
        } else {
            if (!(listingCardEntity instanceof SearchBarEntity)) {
                boolean z6 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.sharebutton.model.a;
                in.swiggy.android.commons.utils.contextservice.c cVar = this.f42899e;
                if (z6) {
                    in.swiggy.android.tejas.feature.listing.sharebutton.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.sharebutton.model.a) listingCardEntity;
                    this.v = aVar2.a().a();
                    CTA ctaB = aVar2.a().b();
                    String text2 = ctaB != null ? ctaB.getText() : null;
                    CTA ctaB2 = aVar2.a().b();
                    this.s = androidx.camera.camera2.internal.l.o(text2, ctaB2 != null ? ctaB2.getLink() : null);
                    CTA ctaB3 = aVar2.a().b();
                    this.t = ctaB3 != null ? ctaB3.getText() : null;
                    qVar.getClass();
                    try {
                        Uri uri = Uri.parse(qVar.i());
                        uri.getClass();
                        queryParameter = uri.getQueryParameter("pageType");
                    } catch (Exception unused) {
                        queryParameter = null;
                    }
                    this.z = queryParameter;
                    Boolean bool = (Boolean) observableField.b;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.e(bool, bool2) && (hVar2 = this.V) != null) {
                        hVar2.d(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    }
                    this.L.f(bool2);
                    in.swiggy.android.services.h hVar5 = this.V;
                    if (hVar5 != null) {
                        Toolbar toolbar = hVar5.f64394a;
                        if (toolbar instanceof SwiggyToolbar) {
                            ((SwiggyToolbar) toolbar).W.B.setVisibility(0);
                        }
                    }
                    in.swiggy.android.services.h hVar6 = this.V;
                    if (hVar6 != null) {
                        h hVar7 = new h(this, 0);
                        Toolbar toolbar2 = hVar6.f64394a;
                        if (toolbar2 instanceof SwiggyToolbar) {
                            ((SwiggyToolbar) toolbar2).setShareClickListener(hVar7);
                        }
                    }
                    this.f42903i.a(T3("impression-share-button"));
                    String str2 = this.v;
                    if (str2 != null && !StringsKt.T(str2) && !t4(str2)) {
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryCollectionUseCase$renderShareButton$1$1(this, ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(BusinessLine.Instamart, str2), null), 3);
                    }
                } else if (listingCardEntity instanceof GridEntity) {
                    GridWidgetItem widgetItem = ((GridEntity) listingCardEntity).getData().getWidgetItem();
                    if (widgetItem instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a) {
                        this.B = true;
                        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a aVar3 = (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a) widgetItem;
                        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f fVar = (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f) CollectionsKt.W(0, aVar3.getInfo());
                        String title = (fVar == null || (data3 = fVar.getData()) == null) ? null : data3.getTitle();
                        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f fVar2 = (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f) CollectionsKt.W(0, aVar3.getInfo());
                        if (fVar2 != null && (data2 = fVar2.getData()) != null) {
                            subtitle = data2.getSubtitle();
                        }
                        B4(title, subtitle);
                        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f fVar3 = (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f) CollectionsKt.W(0, aVar3.getInfo());
                        this.D = (fVar3 == null || (data = fVar3.getData()) == null) ? false : data.getShouldRender();
                        if (r4(themeType)) {
                            y4(false);
                        } else {
                            y4(this.D);
                        }
                        return this.D;
                    }
                } else {
                    boolean z7 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.toolbaritem.model.b;
                    ObservableField observableField2 = this.M;
                    ObservableField observableField3 = this.O;
                    ObservableField observableField4 = this.N;
                    ObservableField observableField5 = this.x;
                    if (z7) {
                        in.swiggy.android.tejas.feature.listing.toolbaritem.model.b bVar = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.b) listingCardEntity;
                        observableField4.f(Boolean.FALSE);
                        observableField3.f(EmptyList.f87280a);
                        this.w = bVar.a().b();
                        this.y = bVar.a().d();
                        CTA ctaC2 = bVar.a().c();
                        final String link = ctaC2 != null ? ctaC2.getLink() : null;
                        final AnalyticsData analyticsDataA = bVar.a().a();
                        if (analyticsDataA == null) {
                            analyticsDataA = null;
                        }
                        in.swiggy.android.services.h hVar8 = this.V;
                        if (hVar8 != null) {
                            io.reactivex.functions.a aVar4 = new io.reactivex.functions.a() { // from class: in.swiggy.android.discovery.usecases.i
                                @Override // io.reactivex.functions.a
                                public final void run() {
                                    o oVar = this.f42842a;
                                    in.swiggy.android.listingkit.interfaces.k.v(oVar.f42902h, "deeplink", link, null, 4);
                                    oVar.z4(analyticsDataA, true);
                                }
                            };
                            Toolbar toolbar3 = hVar8.f64394a;
                            if (toolbar3 instanceof SwiggyToolbar) {
                                ((SwiggyToolbar) toolbar3).setToolbarItemClickListener(aVar4);
                            }
                        }
                        z4(analyticsDataA, false);
                        String str3 = this.w;
                        if (str3 != null && !StringsKt.T(str3) && !t4(str3)) {
                            observableField5.f(((in.swiggy.android.commons.utils.contextservice.b) cVar).A(BusinessLine.Dineout, str3));
                            observableField2.f(Boolean.TRUE);
                            String str4 = (String) observableField5.b;
                            if (str4 != null && (hVar = this.V) != null) {
                                Toolbar toolbar4 = hVar.f64394a;
                                if (toolbar4 instanceof SwiggyToolbar) {
                                    SwiggyToolbar swiggyToolbar = (SwiggyToolbar) toolbar4;
                                    swiggyToolbar.W.F.setVisibility(8);
                                    swiggyToolbar.W.F.removeAllViews();
                                    com.bumptech.glide.c.e(swiggyToolbar.W.E).t(str4).P(swiggyToolbar.W.E);
                                    swiggyToolbar.W.E.setVisibility(0);
                                }
                            }
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryCollectionUseCase$renderToolbarItem$2$2(this, null), 3);
                            return false;
                        }
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.toolbaritem.model.d) {
                        observableField2.f(Boolean.FALSE);
                        observableField5.f(null);
                        List<in.swiggy.android.tejas.feature.listing.toolbaritem.model.a> listA = ((in.swiggy.android.tejas.feature.listing.toolbaritem.model.d) listingCardEntity).a().a();
                        ArrayList arrayList = new ArrayList();
                        for (in.swiggy.android.tejas.feature.listing.toolbaritem.model.a aVar5 : listA) {
                            j jVar = new j(this, aVar5);
                            BusinessLine businessLineC = qVar.c();
                            boolean zH = this.o.h();
                            ThemeType themeType2 = (qVar.c() == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(this.W)) ? this.W : ThemeType.LIGHT;
                            aVar5.getClass();
                            cVar.getClass();
                            in.swiggy.android.mvvm.services.k kVar2 = this.f42900f;
                            kVar2.getClass();
                            businessLineC.getClass();
                            themeType2.getClass();
                            String strB = aVar5.b();
                            if (StringsKt.T(strB)) {
                                strB = null;
                            }
                            CTA ctaC3 = aVar5.c();
                            if (ctaC3 == null || (meta2 = ctaC3.getMeta()) == null || (ctaImage = meta2.getCtaImage()) == null || StringsKt.T(ctaImage)) {
                                ctaImage = null;
                            }
                            if (strB == null) {
                                if (ctaImage == null) {
                                    strX = null;
                                    kVar = kVar2;
                                }
                                ctaC = aVar5.c();
                                if (ctaC != null || (text = ctaC.getText()) == null || StringsKt.T(text)) {
                                    text = null;
                                }
                                if (strX == null && !StringsKt.T(strX)) {
                                    nVar = new in.swiggy.android.view.m(strX, in.swiggy.android.dodineoutwidgets.di.a.H(aVar5, kVar, themeType2), aVar5.d(), jVar);
                                    z = z3;
                                } else if (text != null || StringsKt.T(text)) {
                                    z = z3;
                                    nVar = null;
                                } else {
                                    Integer numH = in.swiggy.android.dodineoutwidgets.di.a.H(aVar5, kVar, themeType2);
                                    if (numH != null) {
                                        iT = numH.intValue();
                                        z = z3;
                                    } else {
                                        int iF = in.swiggy.android.dlsutils.e.f(null, "button_background_primary");
                                        int i3 = in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                                        if (i3 != z3) {
                                            z = z3;
                                            i2 = i3 != 2 ? i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                                        } else {
                                            z = z3;
                                            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                                        }
                                        iT = kVar.t(iF, i2);
                                    }
                                    CTA ctaC4 = aVar5.c();
                                    nVar = new in.swiggy.android.view.n(text, iT, in.swiggy.android.dlsutils.e.c((ctaC4 == null || (meta = ctaC4.getMeta()) == null) ? null : meta.getCtaTextColor(), "text_color_high_emphasis"), aVar5.d(), jVar);
                                }
                                if (nVar != null) {
                                    z4(aVar5.a(), false);
                                } else {
                                    nVar = null;
                                }
                                if (nVar != null) {
                                    arrayList.add(nVar);
                                }
                                z3 = z;
                                z4 = false;
                            } else {
                                ctaImage = strB;
                            }
                            boolean z8 = (strB == null && in.swiggy.android.menu.header.s.w(themeType2)) ? z3 : z4;
                            boolean z9 = (z8 && zH) ? z3 : z4;
                            kVar = kVar2;
                            strX = ((in.swiggy.android.commons.utils.contextservice.b) cVar).x(-1, -1, ctaImage, businessLineC, z8, z9);
                            ctaC = aVar5.c();
                            if (ctaC != null) {
                                text = null;
                            } else {
                                text = null;
                            }
                            if (strX == null) {
                                if (text != null) {
                                    z = z3;
                                    nVar = null;
                                } else {
                                    z = z3;
                                    nVar = null;
                                }
                            } else if (text != null) {
                                z = z3;
                                nVar = null;
                            } else {
                                z = z3;
                                nVar = null;
                            }
                            if (nVar != null) {
                                z4(aVar5.a(), false);
                            } else {
                                nVar = null;
                            }
                            if (nVar != null) {
                                arrayList.add(nVar);
                            }
                            z3 = z;
                            z4 = false;
                        }
                        if (!arrayList.isEmpty()) {
                            observableField4.f(Boolean.TRUE);
                            observableField3.f(arrayList);
                            in.swiggy.android.services.h hVar9 = this.V;
                            if (hVar9 != null) {
                                Toolbar toolbar5 = hVar9.f64394a;
                                if (toolbar5 instanceof SwiggyToolbar) {
                                    SwiggyToolbar swiggyToolbar2 = (SwiggyToolbar) toolbar5;
                                    swiggyToolbar2.W.E.setVisibility(8);
                                    in.swiggy.android.nux.loginlimit.h.m(swiggyToolbar2.W.F, arrayList, swiggyToolbar2.getContext());
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : arrayList) {
                                if (obj instanceof in.swiggy.android.view.m) {
                                    arrayList2.add(obj);
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryCollectionUseCase$renderToolbarItems$1$1(this, (in.swiggy.android.view.m) it.next(), null), 3);
                            }
                        }
                        return false;
                    }
                }
                return false;
            }
            SearchBarEntity searchBarEntity = (SearchBarEntity) listingCardEntity;
            if (searchBarEntity.getData().getRenderType() == RenderType.SEARCH_ICON) {
                CTA cta2 = searchBarEntity.getData().getCta();
                this.r = cta2 != null ? cta2.getLink() : null;
                this.A = searchBarEntity.getData().getPlaceholder();
                String str5 = this.r;
                if (str5 != null && str5.length() != 0) {
                    Boolean bool3 = Boolean.TRUE;
                    observableField.f(bool3);
                    if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                        this.P.f(bool3);
                        this.R.f(Integer.valueOf(in.swiggy.android.viewutils.e.ic_search_instamart));
                        in.swiggy.android.services.h hVar10 = this.V;
                        if (hVar10 != null) {
                            hVar10.d(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        }
                        in.swiggy.android.services.h hVar11 = this.V;
                        if (hVar11 != null) {
                            hVar11.k(in.swiggy.android.viewutils.e.ic_search_instamart);
                        }
                    } else {
                        in.swiggy.android.services.h hVar12 = this.V;
                        if (hVar12 != null) {
                            hVar12.k(in.swiggy.android.commonsui.ui.h.ic_scrolled_search);
                        }
                    }
                    in.swiggy.android.services.h hVar13 = this.V;
                    if (hVar13 != null) {
                        hVar13.e(new h(this, 1));
                        return false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final void q4(in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar) {
        String queryParameter;
        in.swiggy.android.services.h hVar;
        B4(aVar.getTitle(), aVar.e());
        this.D = true;
        this.B = true;
        ShareCTA shareCTAD = aVar.d();
        this.v = shareCTAD != null ? shareCTAD.getCreativeId() : null;
        ShareCTA shareCTAD2 = aVar.d();
        String text = shareCTAD2 != null ? shareCTAD2.getText() : null;
        ShareCTA shareCTAD3 = aVar.d();
        this.s = androidx.camera.camera2.internal.l.o(text, shareCTAD3 != null ? shareCTAD3.getLink() : null);
        ShareCTA shareCTAD4 = aVar.d();
        this.t = shareCTAD4 != null ? shareCTAD4.getText() : null;
        q qVar = this.f42898d;
        qVar.getClass();
        try {
            Uri uri = Uri.parse(qVar.i());
            uri.getClass();
            queryParameter = uri.getQueryParameter("pageType");
        } catch (Exception unused) {
            queryParameter = null;
        }
        this.z = queryParameter;
        ObservableField observableField = this.K;
        Boolean bool = (Boolean) observableField.b;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2) && (hVar = this.V) != null) {
            hVar.d(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        }
        this.L.f(bool2);
        in.swiggy.android.services.h hVar2 = this.V;
        if (hVar2 != null) {
            Toolbar toolbar = hVar2.f64394a;
            if (toolbar instanceof SwiggyToolbar) {
                ((SwiggyToolbar) toolbar).W.B.setVisibility(0);
            }
        }
        in.swiggy.android.services.h hVar3 = this.V;
        if (hVar3 != null) {
            h hVar4 = new h(this, 0);
            Toolbar toolbar2 = hVar3.f64394a;
            if (toolbar2 instanceof SwiggyToolbar) {
                ((SwiggyToolbar) toolbar2).setShareClickListener(hVar4);
            }
        }
        this.Q.f(bool2);
        this.f42903i.a(T3("impression-share-button"));
        String str = this.v;
        if (str != null && !StringsKt.T(str) && !t4(str)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryCollectionUseCase$renderShareForCollectionL2$1$1(this, ((in.swiggy.android.commons.utils.contextservice.b) this.f42899e).A(BusinessLine.Instamart, str), null), 3);
        }
        CTA cta = aVar.getCta();
        String link = cta != null ? cta.getLink() : null;
        this.r = link;
        this.A = "Search Bar";
        if (link != null && link.length() != 0) {
            observableField.f(bool2);
            if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                this.P.f(bool2);
                this.R.f(Integer.valueOf(in.swiggy.android.viewutils.e.ic_search_instamart));
                in.swiggy.android.services.h hVar5 = this.V;
                if (hVar5 != null) {
                    hVar5.d(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                }
                in.swiggy.android.services.h hVar6 = this.V;
                if (hVar6 != null) {
                    hVar6.k(in.swiggy.android.viewutils.e.ic_search_instamart);
                }
            }
            in.swiggy.android.services.h hVar7 = this.V;
            if (hVar7 != null) {
                hVar7.e(new h(this, 1));
            }
        }
        in.swiggy.android.services.h hVar8 = this.V;
        if (hVar8 != null) {
            hVar8.c(0);
        }
        in.swiggy.android.services.h hVar9 = this.V;
        if (hVar9 != null) {
            hVar9.b(new View.OnClickListener() { // from class: in.swiggy.android.discovery.usecases.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f42887a.w4();
                }
            });
        }
    }

    public final boolean r4(ThemeType themeType) {
        if (themeType != ThemeType.DARK) {
            return this.f42898d.c() == BusinessLine.Dineout && themeType == ThemeType.DINEOUT_DARK;
        }
        return true;
    }

    public final ObservableField s4() {
        return this.P;
    }

    public final ObservableBoolean u4() {
        return this.p0;
    }

    public final boolean v4() {
        return ((Boolean) this.g1.getF87262a()).booleanValue();
    }

    public final void w4() {
        this.p.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.y1.f57429a));
        q qVar = this.f42898d;
        this.f42903i.d(this.f42903i.v(9999, qVar.s(), "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.g(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, this.C0, qVar.e(), qVar.e(), 8)));
    }

    public final void x4(ApiSource apiSource, in.swiggy.android.tejas.feature.listing.l lVar) {
        in.swiggy.android.services.h hVar;
        lVar.getClass();
        apiSource.getClass();
        this.Z.f(false);
        ObservableBoolean observableBoolean = this.p0;
        if (!observableBoolean.b) {
            this.c0.f(false);
        }
        in.swiggy.android.discovery.helpers.c cVar = this.f42906l;
        cVar.getClass();
        boolean zG = cVar.g(apiSource);
        q qVar = this.f42898d;
        if (zG) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryCollectionUseCase$onApiCallSuccess$1(this, null), 3);
        } else if (!observableBoolean.b && !qVar.z()) {
            this.H.f(0);
        }
        int i2 = this.J ? 8 : 0;
        in.swiggy.android.services.h hVar2 = this.V;
        if (hVar2 != null) {
            hVar2.c(i2);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && !in.swiggy.android.dish.dishviewmodels.s.O(qVar) && (hVar = this.V) != null) {
            hVar.a();
        }
        this.C0 = lVar.h();
    }

    public final void y4(boolean z) {
        if (this.A0 == HeaderAppearance.HEADERLESS_DARK_ICONS) {
            z = true;
        }
        this.p.setValue(new in.swiggy.android.commons.utils.l(new w2(z)));
    }

    public final void z4(AnalyticsData analyticsData, boolean z) {
        String context;
        String value;
        String screenName;
        String str = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "-" : screenName;
        String impressionObjectName = null;
        if (z) {
            if (analyticsData != null) {
                impressionObjectName = analyticsData.getClickObjectName();
            }
        } else if (analyticsData != null) {
            impressionObjectName = analyticsData.getImpressionObjectName();
        }
        in.swiggy.android.analytics.gtm.c cVarF = this.f42903i.f(9999, str, impressionObjectName, (analyticsData == null || (value = analyticsData.getValue()) == null) ? "-" : value, (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context);
        in.swiggy.android.analytics.interfaces.a aVar = this.f42903i;
        if (z) {
            aVar.d(cVarF);
        } else {
            aVar.a(cVarF);
        }
    }
}
