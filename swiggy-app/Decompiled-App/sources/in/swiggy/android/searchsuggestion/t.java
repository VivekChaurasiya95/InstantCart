package in.swiggy.android.searchsuggestion;

import android.graphics.Color;
import android.os.Handler;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.searchsuggestion.utils.IMAutoSuggestionVariant;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends o {
    public final IMAutoSuggestionVariant B2;
    public in.swiggy.android.commonsui.utils.dls.j C2;
    public dagger.a D2;
    public dagger.a E2;
    public in.swiggy.android.commonsui.utils.dls.a F2;
    public final ObservableField G2;
    public final ObservableField H2;
    public final ObservableInt I2;
    public final ObservableField J2;
    public final ObservableBoolean K2;
    public final ObservableField L2;
    public final ObservableField M2;
    public final ObservableField N2;
    public final ObservableField O2;
    public final ObservableField P2;
    public final ObservableField Q2;
    public final ObservableField R2;
    public final ObservableField S2;
    public final ArrayList T2;
    public final ObservableField U2;
    public final ObservableField V2;
    public in.swiggy.android.listingkit.c W2;
    public in.swiggy.android.listingkit.f X2;
    public final Lazy Y2;
    public final Lazy Z2;
    public final ObservableField a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, int i2, BusinessLine businessLine, String str, Function0 function0, IMAutoSuggestionVariant iMAutoSuggestionVariant) {
        super(fVar, i2, businessLine, str, function0);
        fVar.getClass();
        businessLine.getClass();
        iMAutoSuggestionVariant.getClass();
        this.B2 = iMAutoSuggestionVariant;
        this.G2 = new ObservableField(0);
        this.H2 = new ObservableField("");
        this.I2 = new ObservableInt(0);
        this.J2 = new ObservableField(new in.swiggy.android.dls.span.e(""));
        this.K2 = new ObservableBoolean(false);
        this.L2 = new ObservableField("");
        this.M2 = new ObservableField(0);
        this.N2 = new ObservableField(0);
        this.O2 = new ObservableField();
        this.P2 = new ObservableField("");
        this.Q2 = new ObservableField();
        Boolean bool = Boolean.FALSE;
        this.R2 = new ObservableField(bool);
        this.S2 = new ObservableField();
        this.T2 = new ArrayList();
        this.U2 = new ObservableField(bool);
        this.V2 = new ObservableField(bool);
        this.Y2 = LazyKt.lazy(new in.swiggy.android.searchresults.aisearchloader.b(3));
        this.Z2 = LazyKt.lazy(new q(this, 0));
        this.a3 = new ObservableField(bool);
    }

    @Override // in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i, in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        super.G1(cVar);
        return cVar;
    }

    @Override // in.swiggy.android.searchsuggestion.o, in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        final int i2;
        CtaMetaInfo meta;
        String ctaImage;
        CtaMetaInfo meta2;
        ArrayList arrayList;
        CtaMetaInfo meta3;
        CtaMetaInfo meta4;
        super.init();
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = this.f58703a;
        String strV = fVar.a().v();
        String str = "";
        if (strV == null) {
            strV = "";
        }
        String strU = fVar.a().u();
        if (strU == null) {
            strU = "{{";
        }
        String strT = fVar.a().t();
        if (strT == null) {
            strT = "}}";
        }
        ArrayList arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, strV, strU, strT);
        if (fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_OTHERS) {
            arrayListC.add(new in.swiggy.android.tejas.feature.listing.removefilter.model.a(defpackage.w.k(" ", fVar.a().M())));
        }
        String strL = fVar.a().L();
        if (strL == null) {
            strL = "[[";
        }
        String strK = fVar.a().K();
        if (strK == null) {
            strK = "]]";
        }
        TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(fVar.a().J(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListC.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next;
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                in.swiggy.android.tejas.feature.listing.removefilter.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar;
                if (!StringsKt.T(eVar2.a())) {
                    in.swiggy.android.tejas.utils.g gVar2 = in.swiggy.android.tejas.utils.g.INSTANCE;
                    String strA = eVar2.a();
                    if (strA == null) {
                        strA = "";
                    }
                    Iterator it2 = in.swiggy.android.tejas.utils.g.c(gVar2, strA, strL, strK).iterator();
                    it2.getClass();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        next2.getClass();
                        in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next2;
                        if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                            arrayList2.add(hVar2);
                        } else {
                            String strA2 = hVar2.a();
                            if (strA2 == null) {
                                strA2 = "";
                            }
                            arrayList2.add(new r(strA2));
                        }
                    }
                }
            }
            arrayList2.add(hVar);
        }
        Iterator it3 = arrayList2.iterator();
        while (true) {
            i2 = 1;
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (next3 instanceof r) {
                eVar.i(((r) next3).f64212a);
                eVar.h(TextStyleV2.BODY1_NEUTRAL_MEDIUM);
                eVar.b(textColorG);
            } else if (next3 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                TextStyleV2 textStyleV2 = fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_OTHERS ? TextStyleV2.BODY1_NEUTRAL_REGULAR : TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                String strA3 = ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) next3).a();
                if (strA3 == null) {
                    strA3 = "";
                }
                eVar.i(strA3);
                eVar.h(textStyleV2);
                eVar.b(textColor);
            } else if (next3 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.h) {
                SuggestionsType suggestionsTypeT = fVar.a().T();
                int i3 = suggestionsTypeT == null ? -1 : s.f64213a[suggestionsTypeT.ordinal()];
                TextColor textColorG2 = (i3 == 1 || i3 != 2) ? in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(fVar.a().N(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS) : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                SuggestionsType suggestionsTypeT2 = fVar.a().T();
                int i4 = suggestionsTypeT2 != null ? s.f64213a[suggestionsTypeT2.ordinal()] : -1;
                TextStyleV2 textStyleV3 = (i4 == 1 || i4 == 2) ? TextStyleV2.BODY1_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_REGULAR;
                String strA4 = ((in.swiggy.android.tejas.feature.listing.removefilter.model.h) next3).a();
                if (strA4 == null) {
                    strA4 = "";
                }
                eVar.i(strA4);
                eVar.h(textStyleV3);
                eVar.b(textColorG2);
            }
        }
        String strX = fVar.a().x();
        if (strX != null) {
            eVar.i(" ".concat(strX));
            eVar.h(TextStyleV2.BODY1_NEUTRAL_REGULAR);
            eVar.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        }
        this.J2.f(eVar);
        SuggestionsType suggestionsTypeT3 = fVar.a().T();
        SuggestionsType suggestionsType = SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME;
        final int i5 = 0;
        ObservableBoolean observableBoolean = this.M;
        ObservableField observableField = this.L2;
        if (suggestionsTypeT3 == suggestionsType) {
            String strM = fVar.a().M();
            if (strM == null) {
                strM = "";
            }
            observableField.f(strM);
            observableBoolean.f(true);
        } else {
            observableField.f("");
            observableBoolean.f(false);
        }
        SuggestionsType suggestionsTypeT4 = fVar.a().T();
        ObservableField observableField2 = this.G2;
        if (suggestionsTypeT4 == suggestionsType) {
            observableField2.f(Integer.valueOf((int) U0().s(in.swiggy.android.commonsui.ui.g.dimen_48dp)));
        } else {
            observableField2.f(Integer.valueOf((int) U0().s(in.swiggy.android.commonsui.ui.g.dimen_40dp)));
        }
        HashMap mapE = p0.e(new Pair("widgetId", fVar.getWidgetId()), new Pair("screen_name", this.f58705d), new Pair("tile_name", this.t));
        in.swiggy.android.commonsui.utils.dls.j jVar = this.C2;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
        this.F2 = aVarA;
        String strK2 = fVar.a().k();
        if (strK2 == null) {
            strK2 = "";
        }
        this.H2.f(aVarA.a(strK2, U0().n(in.swiggy.android.commonsui.ui.g.dimen_48dp), U0().n(in.swiggy.android.commonsui.ui.g.dimen_48dp), mapE));
        this.f58708g.f(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        this.y.f(i.bg_im_search_suggestion_v2);
        SuggestionsType suggestionsTypeT5 = fVar.a().T();
        ObservableInt observableInt = this.I2;
        if (suggestionsTypeT5 == suggestionsType || fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_OTHERS) {
            observableInt.f(U0().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
        } else {
            observableInt.f(U0().n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
        }
        SuggestionsType suggestionsTypeT6 = fVar.a().T();
        ObservableField observableField3 = this.M2;
        if (suggestionsTypeT6 == suggestionsType) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(U0(), in.swiggy.android.commonsui.ui.g.dimen_6dp, observableField3);
        } else {
            observableField3.f(0);
        }
        SuggestionsType suggestionsTypeT7 = fVar.a().T();
        ObservableField observableField4 = this.N2;
        if (suggestionsTypeT7 == suggestionsType) {
            observableField4.f(Integer.valueOf((int) U0().s(in.swiggy.android.commonsui.ui.g.dimen_22dp)));
        } else {
            observableField4.f(Integer.valueOf((int) U0().s(in.swiggy.android.commonsui.ui.g.dimen_20dp)));
        }
        SuggestionsType suggestionsTypeT8 = fVar.a().T();
        ObservableField observableField5 = this.O2;
        if (suggestionsTypeT8 == suggestionsType) {
            observableField5.f(U0().f(in.swiggy.dls.im.componentkit.c.im_ck_forward_arrow_search));
        } else {
            CTA ctaP = fVar.a().p();
            String ctaImage2 = (ctaP == null || (meta2 = ctaP.getMeta()) == null) ? null : meta2.getCtaImage();
            if (ctaImage2 == null || ctaImage2.length() == 0) {
                observableField5.f(U0().f(in.swiggy.dls.im.componentkit.c.im_ck_search_icon));
            } else {
                CTA ctaP2 = fVar.a().p();
                if (ctaP2 != null && (meta = ctaP2.getMeta()) != null && (ctaImage = meta.getCtaImage()) != null) {
                    str = ctaImage;
                }
                int iN = U0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                in.swiggy.android.commonsui.utils.dls.a aVar = this.F2;
                if (aVar == null) {
                    Intrinsics.l("itemImageUrlBuilder");
                    throw null;
                }
                this.P2.f(aVar.b(iN, iN, str));
                observableField5.f(U0().f(in.swiggy.dls.im.componentkit.c.im_ck_search_icon));
            }
        }
        ObservableField observableField6 = this.Q2;
        try {
            if (fVar.a().T() == suggestionsType) {
                CTA ctaP3 = fVar.a().p();
                observableField6.f(Integer.valueOf(Color.parseColor((ctaP3 == null || (meta4 = ctaP3.getMeta()) == null) ? null : meta4.getCtaTextColor())));
            } else {
                CTA ctaP4 = fVar.a().p();
                String ctaImage3 = (ctaP4 == null || (meta3 = ctaP4.getMeta()) == null) ? null : meta3.getCtaImage();
                if (ctaImage3 == null || ctaImage3.length() == 0) {
                    observableField6.f(Integer.valueOf(U0().a(h.im_auto_suggest_search_icon_color)));
                } else {
                    observableField6.f(0);
                }
            }
        } catch (Exception unused) {
            observableField6.f(Integer.valueOf(U0().a(h.im_auto_suggest_search_icon_color)));
        }
        this.R2.f(Boolean.valueOf(fVar.a().T() != SuggestionsType.SUGGESTION_TYPE_OTHERS));
        ObservableField observableField7 = this.S2;
        try {
            if (fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME) {
                observableField7.f(Integer.valueOf(Color.parseColor(fVar.a().d())));
            } else {
                observableField7.f(Integer.valueOf(U0().a(in.swiggy.android.commonsui.ui.f.white)));
            }
        } catch (Exception unused2) {
            observableField7.f(Integer.valueOf(U0().a(in.swiggy.android.commonsui.ui.f.white)));
        }
        List listA = fVar.a().A();
        ArrayList arrayList3 = this.T2;
        ObservableField observableField8 = this.U2;
        if (listA == null || !listA.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            HashMap map = new HashMap();
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class), WidgetVariant.VARIANT_INSTAMART_SEARCH);
            BusinessLine businessLine = BusinessLine.Instamart;
            List listA2 = fVar.a().A();
            if (listA2 != null) {
                int i6 = 0;
                for (Object obj : listA2) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = (in.swiggy.android.tejas.feature.search.suggestions.model.f) obj;
                    dagger.a aVar2 = this.D2;
                    if (aVar2 == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    Object obj2 = aVar2.get();
                    obj2.getClass();
                    ArrayList arrayList5 = arrayList3;
                    HashMap map2 = map;
                    in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj2, i6, fVar2, arrayList5, map2, businessLine, this.f58706e, null, 64);
                    if (aVarB != null) {
                        boolean z = aVarB instanceof t;
                        t tVar = z ? (t) aVarB : null;
                        if (tVar != null) {
                            String str2 = this.m2;
                            str2.getClass();
                            tVar.m2 = str2;
                        }
                        t tVar2 = z ? (t) aVarB : null;
                        if (tVar2 != null) {
                            String str3 = this.n2;
                            str3.getClass();
                            tVar2.n2 = str3;
                        }
                        t tVar3 = z ? (t) aVarB : null;
                        if (tVar3 != null) {
                            SearchEntryPoint searchEntryPoint = this.o2;
                            searchEntryPoint.getClass();
                            tVar3.o2 = searchEntryPoint;
                        }
                        t tVar4 = z ? (t) aVarB : null;
                        if (tVar4 != null) {
                            kotlin.jvm.functions.d dVar = this.l2;
                            dVar.getClass();
                            tVar4.l2 = dVar;
                        }
                        arrayList4.add(aVarB);
                    }
                    arrayList3 = arrayList5;
                    i6 = i7;
                    map = map2;
                }
            }
            arrayList = arrayList3;
            arrayList.addAll(arrayList4);
            observableField8.f(Boolean.TRUE);
        } else {
            observableField8.f(Boolean.FALSE);
            arrayList3.clear();
            arrayList = arrayList3;
        }
        List listA3 = fVar.a().A();
        Lazy lazy = this.Y2;
        if (listA3 != null && !listA3.isEmpty() && this.B2 == IMAutoSuggestionVariant.NESTED && Intrinsics.e(this.V2.b, Boolean.FALSE)) {
            ((Handler) lazy.getF87262a()).postDelayed(new Runnable(this) { // from class: in.swiggy.android.searchsuggestion.p
                public final /* synthetic */ t b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i8 = i2;
                    t tVar5 = this.b;
                    switch (i8) {
                        case 0:
                            tVar5.a3.f(Boolean.TRUE);
                            break;
                        default:
                            tVar5.V2.f(Boolean.TRUE);
                            break;
                    }
                }
            }, 200L);
        }
        if (fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME) {
            ((Handler) lazy.getF87262a()).postDelayed(new Runnable(this) { // from class: in.swiggy.android.searchsuggestion.p
                public final /* synthetic */ t b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i8 = i5;
                    t tVar5 = this.b;
                    switch (i8) {
                        case 0:
                            tVar5.a3.f(Boolean.TRUE);
                            break;
                        default:
                            tVar5.V2.f(Boolean.TRUE);
                            break;
                    }
                }
            }, 800L);
        } else {
            this.a3.f(Boolean.FALSE);
        }
        this.X2 = new in.swiggy.android.listingkit.f((List) arrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.W2 = new in.swiggy.android.listingkit.c();
        List listG = fVar.a().g();
        if (listG != null) {
            List list = listG;
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                if (((Badge) it4.next()).getBadgeType() == BadgeType.BADGE_TYPE_AD) {
                    this.K2.f(true);
                    return;
                }
            }
        }
    }
}
