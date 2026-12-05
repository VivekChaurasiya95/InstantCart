package in.swiggy.android.feature.search.facets;

import androidx.databinding.ObservableBoolean;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f50353a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.customisationsheets.sheets.viewmodels.h f50354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f50355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f50357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f50358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f50360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f50361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f50362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f50363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f50364m;
    public final Lazy n;
    public final Font o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    public s(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2, boolean z, String str, AnalyticsData analyticsData, AnalyticsData analyticsData2, in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar) {
        str.getClass();
        this.f50353a = eVar;
        this.b = analyticsData;
        this.f50354c = hVar;
        this.f50355d = analyticsData2;
        String strJ = eVar.j();
        this.f50359h = str;
        this.f50360i = z;
        this.f50361j = new ObservableBoolean();
        final int i3 = 0;
        this.f50362k = new ObservableBoolean(false);
        this.f50363l = p0.e(new Pair("id", strJ));
        this.f50364m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.r
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i4 = i3;
                s sVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f50358g;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.i(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = sVar.f50358g;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.p(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : sVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 3:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.dark_peach) : sVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (sVar.f50360i) {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        final int i4 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.r
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i5 = i4;
                s sVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f50358g;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.i(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = sVar.f50358g;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.p(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : sVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 3:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.dark_peach) : sVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (sVar.f50360i) {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        this.o = z ? Font.Bold : Font.Medium;
        final int i5 = 2;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.r
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i6 = i5;
                s sVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f50358g;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.i(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = sVar.f50358g;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.p(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : sVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 3:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.dark_peach) : sVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (sVar.f50360i) {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        final int i6 = 3;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.r
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i7 = i6;
                s sVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f50358g;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.i(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = sVar.f50358g;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.p(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : sVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 3:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.dark_peach) : sVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (sVar.f50360i) {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        final int i7 = 4;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.facets.r
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iA;
                int iA2;
                int i8 = i7;
                s sVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f50358g;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.i(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = sVar.f50358g;
                        if (cVar2 != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_24dp), sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_69dp), sVar.f50353a.p(), null, sVar.f50363l, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 2:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border) : sVar.a().a(in.swiggy.android.filters.c.blackGrape100_90));
                    case 3:
                        return Integer.valueOf(sVar.f50360i ? sVar.a().a(in.swiggy.android.filters.c.dark_peach) : sVar.a().a(in.swiggy.android.commonsui.ui.f.blackGrape100_70));
                    default:
                        int iN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
                        float fN = sVar.a().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                        if (sVar.f50360i) {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_selected_border);
                        } else {
                            iA = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_bg);
                            iA2 = sVar.a().a(in.swiggy.android.filters.c.search_facet_unselected_border);
                        }
                        return new in.swiggy.android.listingkit.model.a(fN, iA, iA2, iN);
                }
            }
        });
        if (analyticsData2 != null) {
            analyticsData2.setPosition(Integer.valueOf(i2));
        }
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.f50357f;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            in.swiggy.android.analytics.interfaces.a aVarK2 = k();
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            String impressionObjectName = analyticsData.getImpressionObjectName();
            String value = analyticsData.getValue();
            Integer position = analyticsData.getPosition();
            aVarK.a(aVarK2.f(position != null ? position.intValue() : 9999, screenName, impressionObjectName, value, analyticsData.getContext()));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50356e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50355d;
    }
}
