package in.swiggy.android.discovery.viewmodels;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.compose.screen.host.d4;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetViewType;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.restaurant.model.VisibilityType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class e extends in.swiggy.android.feature.landing.facets.a implements in.swiggy.android.searchresultskit.interfaces.c, in.swiggy.android.viewtypeinfo.a, in.swiggy.android.searchresults.interfaces.a, in.swiggy.android.listingkit.interfaces.j {
    public static final Set W2 = x0.b(BusinessLine.Instamart);
    public int A2;
    public int B2;
    public int C2;
    public final HashMap D2;
    public int E2;
    public int F2;
    public String G2;
    public String H2;
    public final String I2;
    public final String J2;
    public final Lazy K2;
    public final boolean L2;
    public final Lazy M2;
    public final ObservableField N2;
    public final ObservableBoolean O2;
    public in.swiggy.android.viewmodels.a P2;
    public final Lazy Q2;
    public final ObservableBoolean R2;
    public final ObservableField S2;
    public final ObservableField T2;
    public final c U2;
    public final Lazy V2;
    public in.swiggy.android.tejas.feature.listing.facets.model.b l2;
    public AnalyticsData m2;
    public final WidgetVariant n2;
    public final BusinessLine o2;
    public final FilterUiType p2;
    public final String q2;
    public in.swiggy.android.listingkit.handlers.a r2;
    public final Function0 s2;
    public final ThemeCategories t2;
    public MutableLiveData u2;
    public dagger.b v2;
    public in.swiggy.android.repositories.listing.d w2;
    public IFeatureFlags x2;
    public in.swiggy.android.commons.utils.a y2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    public e(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, AnalyticsData analyticsData, WidgetVariant widgetVariant, BusinessLine businessLine, FilterUiType filterUiType, String str, in.swiggy.android.listingkit.handlers.a aVar, Function0 function0, ThemeCategories themeCategories) {
        boolean z;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        super(analyticsData);
        widgetVariant.getClass();
        businessLine.getClass();
        filterUiType.getClass();
        str.getClass();
        themeCategories.getClass();
        this.l2 = bVar;
        this.m2 = analyticsData;
        this.n2 = widgetVariant;
        this.o2 = businessLine;
        this.p2 = filterUiType;
        this.q2 = str;
        this.r2 = aVar;
        this.s2 = function0;
        this.t2 = themeCategories;
        int i2 = 1;
        this.A2 = 1;
        this.B2 = 1;
        this.C2 = 1;
        this.D2 = new HashMap();
        this.G2 = "";
        this.H2 = "";
        this.I2 = "";
        this.J2 = "";
        this.K2 = LazyKt.lazy(new c(this, 0));
        if (businessLine == BusinessLine.Dineout && widgetVariant == WidgetVariant.VARIANT_SEARCH) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.l2;
            if (((bVar2 == null || (aVarA = bVar2.a()) == null) ? null : aVarA.o()) == UIType.SWIGGY_AI) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.L2 = z;
        this.M2 = LazyKt.lazy(new c(this, i2));
        this.N2 = new ObservableField(Integer.valueOf(widgetVariant == WidgetVariant.EVENTS ? in.swiggy.android.commonsui.ui.f.transparent : in.swiggy.android.commonsui.ui.f.white));
        this.O2 = new ObservableBoolean(false);
        this.Q2 = LazyKt.lazy(new in.swiggy.android.discovery.utils.cache.c(i2));
        this.R2 = new ObservableBoolean(false);
        this.S2 = new ObservableField();
        this.T2 = new ObservableField();
        this.U2 = new c(this, 2);
        this.V2 = LazyKt.lazy(new c(this, 3));
    }

    public static boolean h2(in.swiggy.android.tejas.feature.listing.facets.model.b bVar) {
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.restaurant.model.i iVarM;
        VisibilityType visibilityTypeA = (bVar == null || (aVarA = bVar.a()) == null || (iVarM = aVarA.m()) == null) ? null : iVarM.a();
        return visibilityTypeA == VisibilityType.VISIBILITY_TYPE_INLINE || visibilityTypeA == VisibilityType.VISIBILITY_TYPE_INLINE_AND_ALL_HALF_CARD || visibilityTypeA == VisibilityType.VISIBILITY_TYPE_INVALID || visibilityTypeA == null;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final void A1(boolean z) {
        ObservableBoolean observableBoolean = this.P;
        boolean z2 = observableBoolean.b;
        super.A1(z);
        boolean z3 = observableBoolean.b;
        if (!this.L.b || z2 == z3) {
            return;
        }
        new Handler().postDelayed(new androidx.camera.camera2.interop.a(this, z2, 5), 50L);
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final void B1(boolean z) {
        if (e2() && this.U.isEmpty()) {
            super.B1(true);
        } else {
            super.B1(z);
        }
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void C(String str) {
        this.G2 = str;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String H1() {
        return this.I2;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final void J1() {
        boolean z = this.P.b;
        ObservableField observableField = this.N2;
        if (z) {
            observableField.f(Integer.valueOf(in.swiggy.android.commonsui.ui.f.white));
        } else if (this.K.isEmpty()) {
            observableField.f(Integer.valueOf(in.swiggy.android.foodcommons.b.background_secondary_light));
        } else {
            observableField.f(Integer.valueOf(in.swiggy.android.foodcommons.d.bg_white_border_24dp));
        }
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final boolean K1() {
        String string = i1().getString("show_swiggy_one_benefits_filter_v4", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        return com.facebook.appevents.j.O(string, false);
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String L0() {
        return this.J2;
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
    public final void L1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2, Map map) {
        String str;
        List list;
        AnalyticsData analyticsDataCopyWithModifiedValue;
        String string;
        String string2;
        List listC;
        Object obj;
        in.swiggy.android.tejas.feature.listing.facets.model.l lVarN = eVar.n();
        boolean z = true;
        boolean z2 = eVar.r() == FacetSelectionType.RANGE;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if (!z2 || lVarN == null) {
            str = "";
        } else {
            String string3 = h1().getString(in.swiggy.android.foodcommons.i.currency);
            ref$BooleanRef.f87424a = in.swiggy.android.feature.search.facets.f.x1(eVar);
            Long selectedMin = lVarN.getSelectedMin();
            Long lValueOf = selectedMin != null ? Long.valueOf(Math.abs(selectedMin.longValue())) : null;
            Long selectedMax = lVarN.getSelectedMax();
            str = string3 + lValueOf + " - " + string3 + (selectedMax != null ? Long.valueOf(Math.abs(selectedMax.longValue())) : null);
            Long min = lVarN.getMin();
            if (min != null) {
                long jLongValue = min.longValue();
                Long max = lVarN.getMax();
                if (max != null) {
                    long jLongValue2 = max.longValue();
                    this.A0 = Long.valueOf(jLongValue);
                    this.C0 = Long.valueOf(jLongValue2);
                }
            }
            if (ref$BooleanRef.f87424a) {
                String strJ = eVar.j();
                strJ.getClass();
                Pair pair = this.p0;
                if (pair != null && (obj = pair.b) != null) {
                    lVarN = (in.swiggy.android.tejas.feature.listing.facets.model.l) obj;
                }
                this.p0 = new Pair(strJ, lVarN);
            }
        }
        String strK = str;
        FacetViewType facetViewTypeW = eVar.w();
        FacetViewType facetViewType = FacetViewType.VIEW_TYPE_OVERLAY;
        ObservableArrayList observableArrayList = this.U;
        BusinessLine businessLine = this.o2;
        if (facetViewTypeW == facetViewType) {
            if (K1()) {
                AnalyticsData analyticsDataL = l();
                if (analyticsDataL != null) {
                    int i3 = this.A2;
                    this.A2 = i3 + 1;
                    analyticsDataL.setPosition(Integer.valueOf(i3));
                }
                for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
                    if (dVar.a().getSelected()) {
                        I0(eVar, dVar.a());
                    }
                }
                String strQ = in.swiggy.android.commonapp.navigator.a.q(14, h1().getString(in.swiggy.android.filters.h.sort), null, null);
                AnalyticsData analyticsDataL2 = l();
                in.swiggy.android.feature.search.facets.k kVar = new in.swiggy.android.feature.search.facets.k(eVar, analyticsDataL2 != null ? analyticsDataL2.copyWithModifiedValue(strQ) : null, businessLine, new androidx.compose.foundation.contextmenu.i(18, this, eVar));
                dagger.b bVar = this.f50296f;
                if (bVar == null) {
                    Intrinsics.l("itemFacetGroupViewModelMembersInjector");
                    throw null;
                }
                bVar.injectMembers(kVar);
                kVar.init();
                observableArrayList.add(kVar);
                return;
            }
            return;
        }
        if (d.b[eVar.r().ordinal()] == 1) {
            in.swiggy.android.tejas.feature.listing.facets.model.l lVarN2 = eVar.n();
            if (lVarN2 != null) {
                listC = (Intrinsics.e(lVarN2.getSelectedMin(), lVarN2.getMin()) && Intrinsics.e(lVarN2.getSelectedMax(), lVarN2.getMax())) ? EmptyList.f87280a : kotlin.collections.z.c(new Facet(eVar.j(), null, 2010, eVar.k() + " (" + lVarN2.getSelectedMin() + " - " + lVarN2.getSelectedMax() + ")", true));
                if (listC == null) {
                }
                list = listC;
            } else {
                z = true;
            }
            listC = EmptyList.f87280a;
            list = listC;
        } else {
            z = true;
            List listA = arrow.core.extensions.list.functorFilter.a.a(eVar.e(), new in.swiggy.android.discovery.pageviewmodels.z(23));
            ArrayList arrayList = new ArrayList(b0.q(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a());
            }
            list = arrayList;
        }
        this.c0.put(eVar.j(), CollectionsKt.G0(list));
        AnalyticsData analyticsDataL3 = l();
        if (analyticsDataL3 != null) {
            int i4 = this.A2;
            this.A2 = i4 + 1;
            analyticsDataL3.setPosition(Integer.valueOf(i4));
        }
        boolean z3 = eVar.d() == MultiLevelFacetType.FACET_TYPE_FIXED ? z : false;
        BusinessLine businessLine2 = BusinessLine.Instamart;
        if (businessLine == businessLine2) {
            Pair pairZ1 = Z1(eVar.k(), z3);
            String strK2 = eVar.k();
            int iIntValue = ((Number) pairZ1.f87263a).intValue();
            int iIntValue2 = ((Number) pairZ1.b).intValue();
            String strJ2 = eVar.j();
            strJ2.getClass();
            analyticsDataCopyWithModifiedValue = S1(strK2, "open filter", iIntValue, iIntValue2, StringsKt.K(strJ2, "#RTB", false) ? "T" : "F");
        } else {
            String strQ2 = in.swiggy.android.commonapp.navigator.a.q(14, eVar.k(), null, null);
            AnalyticsData analyticsDataL4 = l();
            analyticsDataCopyWithModifiedValue = analyticsDataL4 != null ? analyticsDataL4.copyWithModifiedValue(strQ2) : null;
        }
        AnalyticsData analyticsData = analyticsDataCopyWithModifiedValue;
        if (!ref$BooleanRef.f87424a) {
            strK = eVar.k();
        }
        String str2 = strK;
        boolean z4 = !list.isEmpty();
        in.swiggy.android.dls.filterchip.a aVar = ref$BooleanRef.f87424a ? new in.swiggy.android.dls.filterchip.a(h1().f(in.swiggy.android.dls.i.dls_generic_close_12dp)) : new in.swiggy.android.dls.filterchip.a(h1().f(in.swiggy.android.dls.i.dls_ic_chevron_down_12dp));
        String strValueOf = ref$BooleanRef.f87424a ? null : String.valueOf(list.size());
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        String strK3 = eVar.k();
        if (d.f43249a[businessLine.ordinal()] == z) {
            string = h1().getString(in.swiggy.android.foodcommons.i.open_filter_options);
            string2 = h1().d(in.swiggy.android.foodcommons.i.options_applied, strK3);
        } else {
            strK3 = h1().getString(in.swiggy.android.foodcommons.i.cuisine_rx_list);
            string = h1().getString(in.swiggy.android.foodcommons.i.open_cuisine_options);
            string2 = h1().getString(in.swiggy.android.foodcommons.i.cuisine_applied_on_rx_list);
        }
        boolean z5 = z3;
        in.swiggy.android.viewmodels.a aVar2 = new in.swiggy.android.viewmodels.a(str2, z4, aVar, strValueOf, analyticsData, aVarK, list.isEmpty() ? new in.swiggy.android.dls.a(strK3, string) : new in.swiggy.android.dls.a(list.size() + " " + string2, string), z5, this.p2, null, this.o2, this.t2, eVar.l(), null, null, eVar.j(), Integer.valueOf(eVar.o()), new d4(this, eVar, map, i2, ref$BooleanRef), 25088);
        if (z5) {
            ObservableArrayList observableArrayList2 = this.K;
            if (businessLine != businessLine2 || list.isEmpty()) {
                observableArrayList2.add(aVar2);
            } else {
                observableArrayList2.add(Math.min(this.F2, observableArrayList2.size()), aVar2);
            }
        } else if (businessLine != businessLine2 || list.isEmpty()) {
            observableArrayList.add(aVar2);
        } else {
            observableArrayList.add(Math.min(this.E2, observableArrayList.size()), aVar2);
        }
        if (list.isEmpty()) {
            return;
        }
        n2(z5);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083 A[EDGE_INSN: B:35:0x0083->B:36:0x008a BREAK  A[LOOP:0: B:30:0x0064->B:119:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void M1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar) throws Throwable {
        CharSequence charSequence;
        Throwable th;
        Object objCopyWithModifiedValue;
        e eVar2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA3;
        boolean z = this.n2 == WidgetVariant.VARIANT_LANDING;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
        if (((bVar == null || (aVarA3 = bVar.a()) == null) ? null : aVarA3.o()) == UIType.SWIGGY_AI || dVar.a().getOpenFilter() || (z && eVar.r() == FacetSelectionType.SINGLE_SELECT)) {
            boolean selected = dVar.a().getSelected();
            if (selected) {
                List list = (List) this.c0.get(eVar.j());
                if (list == null) {
                    I0(eVar, dVar.a());
                    break;
                }
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            I0(eVar, dVar.a());
                            break;
                        }
                    } while (!Intrinsics.e(((Facet) it.next()).getId(), dVar.a().getId()));
                } else {
                    I0(eVar, dVar.a());
                    break;
                }
            }
            AnalyticsData analyticsDataL = l();
            if (analyticsDataL != null) {
                int i2 = this.A2;
                this.A2 = i2 + 1;
                analyticsDataL.setPosition(Integer.valueOf(i2));
            }
            boolean z2 = dVar.a().getFacetType() == MultiLevelFacetType.FACET_TYPE_FIXED;
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.l2;
            UIType uITypeO = (bVar2 == null || (aVarA2 = bVar2.a()) == null) ? null : aVarA2.o();
            UIType uIType = UIType.SWIGGY_AI;
            BusinessLine businessLine = this.o2;
            boolean z3 = uITypeO == uIType && (businessLine == BusinessLine.Food || this.L2);
            Object analyticsData = dVar.getAnalyticsData();
            BusinessLine businessLine2 = BusinessLine.Instamart;
            if (businessLine == businessLine2) {
                Pair pairZ1 = Z1(dVar.a().getTitle(), z2);
                String title = dVar.a().getTitle();
                int iIntValue = ((Number) pairZ1.f87263a).intValue();
                int iIntValue2 = ((Number) pairZ1.b).intValue();
                String strJ = eVar.j();
                strJ.getClass();
                charSequence = "#RTB";
                th = null;
                objCopyWithModifiedValue = S1(title, "filter button", iIntValue, iIntValue2, StringsKt.K(strJ, "#RTB", false) ? "T" : "F");
            } else {
                charSequence = "#RTB";
                th = null;
                if (z3) {
                    objCopyWithModifiedValue = analyticsData;
                } else {
                    AnalyticsData analyticsDataL2 = l();
                    if (analyticsDataL2 != null) {
                        String title2 = dVar.a().getTitle();
                        String strValueOf = String.valueOf(true ^ dVar.a().getSelected());
                        String strValueOf2 = String.valueOf(dVar.a().getSelected());
                        String id = dVar.a().getId();
                        title2.getClass();
                        LinkedHashMap linkedHashMapI = p0.i(new Pair("facetName", title2));
                        if (strValueOf != null) {
                            linkedHashMapI.put("facetValue", strValueOf);
                        }
                        if (strValueOf2 != null) {
                            linkedHashMapI.put("facetValuePrevious", strValueOf2);
                        }
                        if (id != null) {
                            linkedHashMapI.put("facet_id", id);
                        }
                        String strC = kotlin.jvm.internal.m.t().c(linkedHashMapI);
                        strC.getClass();
                        objCopyWithModifiedValue = analyticsDataL2.copyWithModifiedValue(strC);
                    } else {
                        objCopyWithModifiedValue = null;
                    }
                }
            }
            if (businessLine == businessLine2) {
                Pair pairZ2 = Z1(dVar.a().getTitle(), z2);
                String title3 = dVar.a().getTitle();
                int iIntValue3 = ((Number) pairZ2.f87263a).intValue();
                int iIntValue4 = ((Number) pairZ2.b).intValue();
                String strJ2 = eVar.j();
                strJ2.getClass();
                analyticsData = S1(title3, "filter button", iIntValue3, iIntValue4, StringsKt.K(strJ2, charSequence, false) ? "T" : "F");
            } else if (!z3) {
                AnalyticsData analyticsDataL3 = l();
                analyticsData = analyticsDataL3 != null ? analyticsDataL3.copyWithModifiedValue(in.swiggy.android.commonapp.navigator.a.q(4, dVar.a().getTitle(), String.valueOf(dVar.a().getSelected()), dVar.a().getId())) : th;
            }
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            in.swiggy.android.commonsui.utils.dls.i iVar = this.n;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw th;
            }
            in.swiggy.android.commonsui.utils.dls.j jVarQ0 = Q0();
            in.swiggy.android.mvvm.services.k kVarH1 = h1();
            boolean zBooleanValue = ((Boolean) this.i2.getF87262a()).booleanValue();
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = this.l2;
            int i3 = 10;
            in.swiggy.android.viewmodels.e eVar3 = new in.swiggy.android.viewmodels.e(eVar, dVar, selected, new in.swiggy.android.dataencryption.c(objCopyWithModifiedValue, i3), aVarK, iVar, jVarQ0, this.o2, new in.swiggy.android.dataencryption.c(analyticsData, i3), z2, kVarH1, zBooleanValue, this.p2, null, (bVar3 == null || (aVarA = bVar3.a()) == null) ? th : aVarA.o(), new in.swiggy.android.composer.feature.referral.ui.t(23, this, dVar, eVar), 8192);
            if (z2) {
                eVar2 = this;
                ObservableArrayList observableArrayList = eVar2.K;
                if (businessLine == businessLine2 && selected) {
                    observableArrayList.add(Math.min(eVar2.F2, observableArrayList.size()), eVar3);
                } else {
                    observableArrayList.add(eVar3);
                }
            } else {
                eVar2 = this;
                ObservableArrayList observableArrayList2 = eVar2.U;
                if (businessLine == businessLine2 && selected) {
                    observableArrayList2.add(Math.min(eVar2.E2, observableArrayList2.size()), eVar3);
                } else {
                    observableArrayList2.add(eVar3);
                }
            }
            if (selected) {
                eVar2.n2(z2);
            }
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
    public final void N1(List list, boolean z, boolean z2) {
        Object next;
        AnalyticsData analyticsDataCopyWithModifiedValue;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((in.swiggy.android.tejas.feature.listing.facets.model.n) next).h());
        in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next;
        this.e1 = nVar != null ? nVar.e() : null;
        Iterator it2 = arrow.core.extensions.list.functorFilter.a.a(list, new in.swiggy.android.discovery.pageviewmodels.z(22)).iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            ObservableArrayList observableArrayList = this.U;
            if (!zHasNext) {
                AnalyticsData analyticsDataL = l();
                if (analyticsDataL != null) {
                    int i2 = this.A2;
                    this.A2 = i2 + 1;
                    analyticsDataL.setPosition(Integer.valueOf(i2));
                }
                BusinessLine businessLine = BusinessLine.Instamart;
                BusinessLine businessLine2 = this.o2;
                int i3 = 1;
                if (businessLine2 == businessLine) {
                    String string = h1().getString(in.swiggy.android.filters.h.sort);
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
                    Pair pairZ1 = Z1(string, (bVar == null || (aVarA = bVar.a()) == null || !aVarA.q()) ? false : true);
                    analyticsDataCopyWithModifiedValue = S1(h1().getString(in.swiggy.android.filters.h.sort), "dropdown", ((Number) pairZ1.f87263a).intValue(), ((Number) pairZ1.b).intValue(), "F");
                } else {
                    String strQ = in.swiggy.android.commonapp.navigator.a.q(14, h1().getString(in.swiggy.android.filters.h.sort), null, null);
                    AnalyticsData analyticsDataL2 = l();
                    analyticsDataCopyWithModifiedValue = analyticsDataL2 != null ? analyticsDataL2.copyWithModifiedValue(strQ) : null;
                }
                AnalyticsData analyticsData = analyticsDataCopyWithModifiedValue;
                AnalyticsData analyticsDataL3 = l();
                in.swiggy.android.viewmodels.l lVar = new in.swiggy.android.viewmodels.l(list, analyticsData, analyticsDataL3 != null ? analyticsDataL3.getExtraData() : null, z, this.p2, this.o2, e2(), new a(this, i3), false, 256);
                dagger.b bVar2 = this.f50299i;
                if (bVar2 == null) {
                    Intrinsics.l("itemSortViewModelV2MembersInjector");
                    throw null;
                }
                bVar2.injectMembers(lVar);
                lVar.init();
                if (z) {
                    ObservableArrayList observableArrayList2 = this.K;
                    if (businessLine2 == businessLine && z2) {
                        observableArrayList2.add(Math.min(observableArrayList2.size(), this.F2), lVar);
                    } else {
                        observableArrayList2.add(lVar);
                    }
                } else if (businessLine2 == businessLine && z2) {
                    observableArrayList.add(Math.min(observableArrayList.size(), this.E2), lVar);
                } else {
                    observableArrayList.add(lVar);
                }
                if (z2) {
                    n2(false);
                    return;
                }
                return;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.n nVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.n) it2.next();
            AnalyticsData analyticsDataL4 = l();
            if (analyticsDataL4 != null) {
                int i4 = this.A2;
                this.A2 = i4 + 1;
                analyticsDataL4.setPosition(Integer.valueOf(i4));
            }
            boolean zH = nVar2.h();
            AnalyticsData analyticsDataB = nVar2.b();
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            in.swiggy.android.commonsui.utils.dls.i iVar = this.n;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            in.swiggy.android.commonsui.utils.dls.j jVarQ0 = Q0();
            AnalyticsData analyticsDataL5 = l();
            AnalyticsData analyticsDataCopyWithModifiedValue2 = analyticsDataL5 != null ? analyticsDataL5.copyWithModifiedValue(in.swiggy.android.commonapp.navigator.a.q(12, nVar2.i(), String.valueOf(nVar2.h()), null)) : null;
            in.swiggy.android.dash.tracking.cards.viewmodels.l lVar2 = new in.swiggy.android.dash.tracking.cards.viewmodels.l(18, this, nVar2);
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = this.l2;
            observableArrayList.add(new in.swiggy.android.viewmodels.f(nVar2, zH, analyticsDataB, aVarK, iVar, jVarQ0, this.o2, analyticsDataCopyWithModifiedValue2, lVar2, (bVar3 == null || (aVarA2 = bVar3.a()) == null) ? null : aVarA2.o()));
        }
    }

    @Override // in.swiggy.android.feature.search.facets.f, in.swiggy.android.interfaces.c
    public final void O(in.swiggy.android.interfaces.c cVar) {
        cVar.getClass();
        String str = ((in.swiggy.android.feature.search.facets.f) cVar).D;
        ObservableInt observableInt = this.V1;
        ObservableInt observableInt2 = this.U1;
        if (str == null) {
            this.F = false;
            observableInt2.f(0);
            observableInt.f(0);
            return;
        }
        this.F = false;
        in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) cVar;
        this.D = fVar.D;
        if (e2()) {
            return;
        }
        observableInt2.f(fVar.U1.b);
        observableInt.f(fVar.V1.b);
    }

    public final void P1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar) {
        if (com.google.android.play.core.appupdate.b.v0(eVar.l()) && !dVar.a().getSelected() && ((Boolean) this.i2.getF87262a()).booleanValue()) {
            this.O2.f(true);
            a1().f(h1().n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
        }
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String Q() {
        return this.H2;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final IFeatureFlags R0() {
        IFeatureFlags iFeatureFlags = this.x2;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void R1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar) throws Throwable {
        for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
            if (e2() && !dVar.b() && dVar.a().getFacetType() == MultiLevelFacetType.FACET_TYPE_FIXED) {
                ((Set) this.Q2.getF87262a()).add(dVar);
            } else {
                M1(eVar, dVar);
            }
            P1(eVar, dVar);
        }
    }

    public final AnalyticsData S1(String str, String str2, int i2, int i3, String str3) {
        String screenName;
        String value;
        Map<String, String> extraData;
        String str4;
        String strX;
        Map<String, String> extraData2;
        str.getClass();
        String strB = in.swiggy.android.searchutils.c.b(in.swiggy.android.searchutils.c.c(i3, in.swiggy.android.searchutils.c.c(i2, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "filterName", str), "filterType", str2), "vPosPill"), "hPosPill"), "smartFilter", str3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null && (extraData2 = analyticsDataL.getExtraData()) != null) {
            linkedHashMap.putAll(extraData2);
        }
        AnalyticsData analyticsDataL2 = l();
        if (analyticsDataL2 != null && (extraData = analyticsDataL2.getExtraData()) != null && (str4 = extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strX = org.slf4j.helpers.g.x(str4)) != null) {
        }
        if (this.o2 == BusinessLine.Instamart) {
            linkedHashMap.put("bl", "IM");
        }
        AnalyticsData analyticsDataL3 = l();
        if (analyticsDataL3 == null || (screenName = analyticsDataL3.getScreenName()) == null) {
            screenName = "store-menu-search-instamart";
        }
        String str5 = screenName;
        AnalyticsData analyticsDataL4 = l();
        if (analyticsDataL4 == null || (value = analyticsDataL4.getValue()) == null) {
            value = "";
        }
        return new AnalyticsData(str5, value, strB, "impression-filters-pill", "click-filter-pill", null, null, linkedHashMap, 96, null);
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final FilterUiType T0() {
        return this.p2;
    }

    public final int T1() {
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.h hVarE;
        in.swiggy.android.tejas.feature.listing.facets.model.o oVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
        int iA = (bVar == null || (aVarA = bVar.a()) == null || (hVarE = aVarA.e()) == null || (oVarA = hVarE.a()) == null) ? 0 : oVarA.a();
        if (iA == 0) {
            return 3;
        }
        return iA;
    }

    public final String U1() {
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.h hVarE;
        in.swiggy.android.tejas.feature.listing.facets.model.o oVarA;
        String strB;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        in.swiggy.android.tejas.feature.listing.facets.model.h hVarE2;
        in.swiggy.android.tejas.feature.listing.facets.model.o oVarA2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
        String strB2 = (bVar == null || (aVarA2 = bVar.a()) == null || (hVarE2 = aVarA2.e()) == null || (oVarA2 = hVarE2.a()) == null) ? null : oVarA2.b();
        if (strB2 == null || StringsKt.T(strB2)) {
            return h1().getString(in.swiggy.android.foodcommons.i.filter_facet_tooltip_text);
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.l2;
        return (bVar2 == null || (aVarA = bVar2.a()) == null || (hVarE = aVarA.e()) == null || (oVarA = hVarE.a()) == null || (strB = oVarA.b()) == null) ? "" : strB;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final Function0 Y0() {
        return this.U2;
    }

    public final Pair Z1(String str, boolean z) {
        Pair pair;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        HashMap map = this.D2;
        Pair pair2 = (Pair) map.getOrDefault(str, null);
        if (pair2 != null) {
            return pair2;
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
        if (bVar == null || (aVarA = bVar.a()) == null || !aVarA.q()) {
            int i2 = this.B2;
            this.B2 = i2 + 1;
            pair = new Pair(1, Integer.valueOf(i2));
        } else if (z) {
            int i3 = this.B2;
            this.B2 = i3 + 1;
            pair = new Pair(1, Integer.valueOf(i3));
        } else {
            int i4 = this.C2;
            this.C2 = i4 + 1;
            pair = new Pair(2, Integer.valueOf(i4));
        }
        map.put(str, pair);
        return pair;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final ObservableInt a1() {
        return (ObservableInt) this.M2.getF87262a();
    }

    public final void a2() {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
        if (bVar != null && bVar.a().o() == UIType.SWIGGY_AI) {
            in.swiggy.android.smart_filters.j jVar = this.o;
            if (jVar != null) {
                jVar.h(bVar.a().j(), new a(this, 0));
            }
            p2();
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x031d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0320  */
    /* JADX WARN: Code duplicated, block: B:169:0x0326  */
    /* JADX WARN: Code duplicated, block: B:179:0x034e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0358  */
    /* JADX WARN: Code duplicated, block: B:183:0x0362  */
    /* JADX WARN: Code duplicated, block: B:185:0x0368  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:229:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:230:0x0503  */
    /* JADX WARN: Code duplicated, block: B:232:0x050f  */
    /* JADX WARN: Code duplicated, block: B:237:0x051e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0524  */
    /* JADX WARN: Code duplicated, block: B:243:0x0536  */
    /* JADX WARN: Code duplicated, block: B:251:0x0555  */
    /* JADX WARN: Code duplicated, block: B:254:0x0562  */
    /* JADX WARN: Code duplicated, block: B:259:0x0579  */
    /* JADX WARN: Code duplicated, block: B:262:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:264:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:269:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:273:0x060d  */
    /* JADX WARN: Code duplicated, block: B:279:0x0639  */
    /* JADX WARN: Code duplicated, block: B:283:0x0650  */
    /* JADX WARN: Code duplicated, block: B:297:0x0689  */
    /* JADX WARN: Code duplicated, block: B:302:0x0698  */
    /* JADX WARN: Code duplicated, block: B:303:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:305:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:306:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:309:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:315:0x0703  */
    /* JADX WARN: Code duplicated, block: B:317:0x0734  */
    /* JADX WARN: Code duplicated, block: B:319:0x073a  */
    /* JADX WARN: Code duplicated, block: B:322:0x0758  */
    /* JADX WARN: Code duplicated, block: B:326:0x0770  */
    /* JADX WARN: Code duplicated, block: B:333:0x077e  */
    /* JADX WARN: Code duplicated, block: B:338:0x078f  */
    /* JADX WARN: Code duplicated, block: B:339:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:341:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:359:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:367:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:370:0x080a  */
    /* JADX WARN: Code duplicated, block: B:375:0x0823  */
    /* JADX WARN: Code duplicated, block: B:382:0x083e  */
    /* JADX WARN: Code duplicated, block: B:383:0x0848  */
    /* JADX WARN: Code duplicated, block: B:385:0x084f  */
    /* JADX WARN: Code duplicated, block: B:393:0x086d  */
    /* JADX WARN: Code duplicated, block: B:399:0x087f  */
    /* JADX WARN: Code duplicated, block: B:400:0x088f  */
    /* JADX WARN: Code duplicated, block: B:403:0x0899  */
    /* JADX WARN: Code duplicated, block: B:409:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:435:0x062a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x068d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x064a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0816 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x0804 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x0879 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x08a5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r0v1, types: [in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v3, types: [in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r0v5, types: [in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r0v6, types: [in.swiggy.android.discovery.viewmodels.e] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r3v116 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54, types: [in.swiggy.android.tejas.feature.listing.facets.model.UIType] */
    /* JADX WARN: Type inference failed for: r5v11, types: [in.swiggy.android.tejas.feature.listing.facets.model.UIType] */
    /* JADX WARN: Type inference failed for: r5v9, types: [in.swiggy.android.tejas.feature.listing.facets.model.UIType] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [in.swiggy.android.tejas.feature.listing.facets.model.e] */
    /* JADX WARN: Type inference failed for: r6v27 */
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
    public final void b2() throws Throwable {
        Map<String, String> mapC;
        RequestContextMetadata contextMetadata;
        RequestContextMetadata contextMetadata2;
        Map<String, String> map;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVarG;
        int iD;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Throwable th;
        String str;
        boolean z;
        ArrayList arrayList3;
        int iN;
        ObservableInt observableInt;
        WidgetVariant widgetVariant;
        WidgetVariant widgetVariant2;
        WidgetVariant widgetVariant3;
        WidgetVariant widgetVariant4;
        WidgetVariant widgetVariant5;
        WidgetVariant widgetVariant6;
        WidgetVariant widgetVariant7;
        WidgetVariant widgetVariant8;
        ObservableInt observableInt2;
        in.swiggy.android.viewmodels.a aVar;
        String value;
        Iterator it;
        Object next;
        in.swiggy.android.mvvm.base.a aVar2;
        Iterator it2;
        Object next2;
        in.swiggy.android.mvvm.base.a aVar3;
        boolean zContains;
        in.swiggy.android.viewmodels.a aVar4;
        String strU1;
        int iT1;
        int i2;
        boolean z2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar3;
        boolean zH;
        boolean z3;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar4;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List<in.swiggy.android.tejas.feature.listing.facets.model.n> listL;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        List<in.swiggy.android.tejas.feature.listing.facets.model.n> listL2;
        in.swiggy.android.repositories.listing.d dVar;
        in.swiggy.android.repositories.listing.d dVar2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar5;
        ?? r6;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA3;
        List listD;
        Object next3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA4;
        List listD2;
        int i3;
        int i4;
        boolean z4;
        Map<String, String> map2;
        int i5;
        Throwable th2;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        int i6;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str2;
        boolean z5;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVar;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVar2;
        ArrayList arrayList6;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar6;
        Object objO;
        int i7;
        Map<String, String> map3;
        final Map<String, String> map4;
        final in.swiggy.android.tejas.feature.listing.facets.model.e eVar2;
        ArrayList arrayList7;
        int i8;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar7;
        Object objO2;
        ArrayList arrayList8;
        ?? r0;
        ArrayList arrayList9;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA5;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar8;
        Object objO3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA6;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar9;
        ?? O;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA7;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA8;
        ArrayList arrayList10;
        ArrayList arrayList11;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVar3;
        ?? r1;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA9;
        Map<String, String> extraData;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar10;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA10;
        List listL3;
        int i9;
        boolean z6;
        int i10;
        AnalyticsData analyticsDataCopyWithModifiedValue;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA11;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA12;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA13;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA14;
        List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA15;
        List<in.swiggy.android.tejas.feature.listing.facets.model.n> listL4;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA16;
        ?? r2 = this;
        List listJ = a0.j(WidgetVariant.VARIANT_LANDING, WidgetVariant.VARIANT_COLLECTION_AF_MEALS, WidgetVariant.VARIANT_COLLECTION_QUICKS, WidgetVariant.VARIANT_ITEM_COLLECTION, WidgetVariant.VARIANT_DO_DIGITAL_MENU);
        WidgetVariant widgetVariant9 = r2.n2;
        boolean zContains2 = listJ.contains(widgetVariant9);
        String str3 = "sortFilterContext";
        ObservableArrayList observableArrayList = r2.K;
        BusinessLine businessLine = r2.o2;
        ObservableArrayList observableArrayList2 = r2.U;
        boolean z7 = true;
        Throwable th3 = null;
        if (!zContains2) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar11 = r2.l2;
            if (((bVar11 == null || (aVarA16 = bVar11.a()) == null) ? null : aVarA16.o()) != UIType.SWIGGY_AI) {
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar12 = r2.l2;
                if (bVar12 == null || (aVarA15 = bVar12.a()) == null || (listL4 = aVarA15.l()) == null) {
                    i9 = 0;
                    z6 = false;
                } else {
                    i9 = 0;
                    z6 = false;
                    for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar : listL4) {
                        if (nVar.h() && !nVar.c()) {
                            i9++;
                            z6 = true;
                        }
                    }
                }
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar13 = r2.l2;
                if (bVar13 != null && (aVarA14 = bVar13.a()) != null && (listD3 = aVarA14.d()) != null) {
                    for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar3 : listD3) {
                        Iterator it3 = eVar3.e().iterator();
                        while (it3.hasNext()) {
                            if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it3.next()).a().getSelected()) {
                                if (!z6) {
                                    z6 = true;
                                }
                                i9++;
                            }
                        }
                        if (in.swiggy.android.feature.search.facets.f.x1(eVar3)) {
                            if (!z6) {
                                z6 = true;
                            }
                            i9++;
                        }
                    }
                }
                int i11 = i9;
                boolean z8 = z6;
                String strU2 = r2.U1();
                AnalyticsData analyticsDataL = r2.l();
                if (analyticsDataL != null) {
                    int i12 = r2.A2;
                    r2.A2 = i12 + 1;
                    analyticsDataL.setPosition(Integer.valueOf(i12));
                }
                String string = d.f43249a[businessLine.ordinal()] == 1 ? "" : r2.h1().getString(in.swiggy.android.foodcommons.i.f51345rx);
                String strD = r2.h1().d(in.swiggy.android.foodcommons.i.filter_rx_list, string);
                String string2 = r2.h1().getString(in.swiggy.android.foodcommons.i.open_filter_options);
                in.swiggy.android.dls.a aVar5 = i11 == 0 ? new in.swiggy.android.dls.a(strD, string2) : new in.swiggy.android.dls.a(StringsKt.u0(i11 + " " + r2.h1().d(in.swiggy.android.foodcommons.i.filter_applied_on_rx_list, string)).toString(), string2);
                BusinessLine businessLine2 = BusinessLine.Instamart;
                if (businessLine == businessLine2) {
                    String string3 = r2.h1().getString(in.swiggy.android.mxn.n.filter);
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar14 = r2.l2;
                    Pair pairZ1 = r2.Z1(string3, (bVar14 == null || (aVarA13 = bVar14.a()) == null || !aVarA13.q()) ? false : true);
                    i10 = i11;
                    analyticsDataCopyWithModifiedValue = r2.S1(r2.h1().getString(in.swiggy.android.mxn.n.filter), "open filter", ((Number) pairZ1.f87263a).intValue(), ((Number) pairZ1.b).intValue(), "F");
                } else {
                    i10 = i11;
                    String strQ = in.swiggy.android.commonapp.navigator.a.q(14, r2.h1().getString(in.swiggy.android.mxn.n.filter), null, null);
                    AnalyticsData analyticsDataL2 = r2.l();
                    analyticsDataCopyWithModifiedValue = analyticsDataL2 != null ? analyticsDataL2.copyWithModifiedValue(strQ) : null;
                }
                AnalyticsData analyticsData3 = analyticsDataCopyWithModifiedValue;
                String string4 = r2.h1().getString(in.swiggy.android.mxn.n.filter);
                if (businessLine == businessLine2) {
                    int iT2 = r2.T1();
                    int i13 = r2.i1().getInt("filter_tooltip_show_count", -1);
                    boolean z9 = i13 >= iT2 && i13 != -1;
                    in.swiggy.android.repositories.listing.d dVar3 = r2.w2;
                    if (dVar3 == null) {
                        Intrinsics.l("sortFilterContext");
                        throw null;
                    }
                    string4 = (dVar3.f62810k || z9) ? "" : r2.h1().getString(in.swiggy.android.mxn.n.filter);
                }
                String str4 = ((Boolean) r2.K2.getF87262a()).booleanValue() ? "" : string4;
                in.swiggy.android.dls.filterchip.a aVar6 = new in.swiggy.android.dls.filterchip.a(r2.h1().f(in.swiggy.android.dls.i.dls_ic_filter_16dp));
                String strValueOf = String.valueOf(i10);
                in.swiggy.android.analytics.interfaces.a aVarK = r2.k();
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar15 = r2.l2;
                in.swiggy.android.viewmodels.a aVar7 = new in.swiggy.android.viewmodels.a(str4, z8, aVar6, strValueOf, analyticsData3, aVarK, aVar5, (bVar15 == null || (aVarA12 = bVar15.a()) == null || !aVarA12.q()) ? false : true, r2.p2, strU2, r2.o2, r2.t2, null, null, null, null, null, new c(r2, 4), 126976);
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar16 = r2.l2;
                if (bVar16 == null || (aVarA11 = bVar16.a()) == null || !aVarA11.q()) {
                    observableArrayList2.add(aVar7);
                } else {
                    observableArrayList.add(aVar7);
                }
                r2.P2 = aVar7;
            }
        }
        boolean zH2 = h2(r2.l2);
        if (businessLine != BusinessLine.Instamart && zH2 && (bVar10 = r2.l2) != null && (aVarA10 = bVar10.a()) != null && (listL3 = aVarA10.l()) != null && !listL3.isEmpty()) {
            r2.N1(listL3, false, false);
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar17 = r2.l2;
        Map<String, String> extraData2 = (bVar17 == null || (analyticsData2 = bVar17.getAnalyticsData()) == null) ? null : analyticsData2.getExtraData();
        if (extraData2 != null && !extraData2.isEmpty()) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar18 = r2.l2;
            if (bVar18 == null || (analyticsData = bVar18.getAnalyticsData()) == null) {
                map = null;
            } else {
                extraData = analyticsData.getExtraData();
            }
            r2.E2 = 0;
            r2.F2 = 0;
            bVar = r2.l2;
            if (bVar != null || (aVarA9 = bVar.a()) == null) {
                kVarG = null;
            } else {
                kVarG = aVarA9.g();
            }
            if (kVarG != null) {
                iD = (int) kVarG.d();
            } else {
                iD = Integer.MAX_VALUE;
            }
            bVar2 = r2.l2;
            arrayList = r2.v;
            arrayList2 = r2.u;
            if (bVar2 != null && (aVarA4 = bVar2.a()) != null && (listD2 = aVarA4.d()) != null) {
                i3 = 0;
                i4 = 0;
                z4 = false;
                r2 = r2;
                map2 = map;
                for (Object obj : listD2) {
                    i5 = i3 + 1;
                    th2 = th3;
                    if (i3 >= 0) {
                        a0.p();
                        throw th2;
                    }
                    eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
                    if (eVar.m()) {
                        z5 = z7;
                        if (businessLine == BusinessLine.Instamart) {
                            r2.R1(eVar);
                            if (eVar.e().size() < 5 || eVar.r() == FacetSelectionType.RANGE) {
                                i6 = iD;
                                arrayList11 = arrayList;
                                arrayList10 = arrayList2;
                                str2 = str3;
                                kVar3 = kVarG;
                                r2.L1(eVar, i3, map2);
                                r1 = r2;
                            } else {
                                ArrayList arrayList12 = new ArrayList();
                                AnalyticsData analyticsDataL3 = r2.l();
                                if (analyticsDataL3 != null) {
                                    int i14 = r2.A2;
                                    r2.A2 = i14 + 1;
                                    analyticsDataL3.setPosition(Integer.valueOf(i14));
                                }
                                for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar4 : eVar.e()) {
                                    arrayList12.add(new in.swiggy.android.tejas.feature.listing.facets.model.n(eVar.j(), dVar4.a().getTitle(), dVar4.a().getSelected(), null, false, false, "", ""));
                                }
                                List listA = arrow.core.extensions.list.functorFilter.a.a(eVar.e(), new in.swiggy.android.discovery.pageviewmodels.z(21));
                                ArrayList arrayList13 = new ArrayList(b0.q(listA, 10));
                                Iterator it4 = listA.iterator();
                                while (it4.hasNext()) {
                                    arrayList13.add(((in.swiggy.android.tejas.feature.listing.facets.model.d) it4.next()).a());
                                }
                                r2.c0.put(eVar.j(), new ArrayList(arrayList13));
                                boolean z10 = eVar.d() == MultiLevelFacetType.FACET_TYPE_FIXED ? z5 : false;
                                Pair pairZ2 = r2.Z1(eVar.k(), z10);
                                arrayList11 = arrayList;
                                str2 = str3;
                                kVar3 = kVarG;
                                arrayList10 = arrayList2;
                                i6 = iD;
                                e eVar4 = this;
                                boolean z11 = z10;
                                in.swiggy.android.viewmodels.c cVar = new in.swiggy.android.viewmodels.c(eVar.k(), eVar.e(), eVar4.S1(eVar.k(), "dropdown", ((Number) pairZ2.f87263a).intValue(), ((Number) pairZ2.b).intValue(), "F"), z11, eVar4.p2, eVar4.o2, Integer.valueOf(eVar.o()), new l0(26, eVar4, eVar));
                                dagger.b bVar19 = eVar4.v2;
                                if (bVar19 == null) {
                                    Intrinsics.l("discoveryDropDownViewModelInjector");
                                    throw th2;
                                }
                                bVar19.injectMembers(cVar);
                                cVar.init();
                                if (z11) {
                                    if (businessLine != BusinessLine.Instamart || arrayList13.isEmpty()) {
                                        observableArrayList.add(cVar);
                                    } else {
                                        observableArrayList.add(Math.min(eVar4.F2, observableArrayList.size()), cVar);
                                    }
                                } else if (businessLine != BusinessLine.Instamart || arrayList13.isEmpty()) {
                                    observableArrayList2.add(cVar);
                                } else {
                                    observableArrayList2.add(Math.min(eVar4.E2, observableArrayList2.size()), cVar);
                                }
                                r1 = eVar4;
                                if (!arrayList13.isEmpty()) {
                                    eVar4.n2(z11);
                                    r1 = eVar4;
                                }
                            }
                            kVar2 = kVar3;
                            arrayList = arrayList11;
                            r2 = r1;
                        } else {
                            i6 = iD;
                            arrayList10 = arrayList2;
                            str2 = str3;
                            r2.L1(eVar, i3, map2);
                            kVar2 = kVarG;
                            r2 = r2;
                        }
                        arrayList6 = arrayList10;
                    } else {
                        i6 = iD;
                        arrayList4 = arrayList;
                        arrayList5 = arrayList2;
                        str2 = str3;
                        z5 = z7;
                        kVar = kVarG;
                        if (kVar == null) {
                            kVar2 = kVar;
                            map2 = map2;
                            arrayList = arrayList4;
                            arrayList6 = arrayList5;
                            r2.R1(eVar);
                        } else {
                            bVar6 = r2.l2;
                            if (bVar6 != null || (aVarA8 = bVar6.a()) == null) {
                                objO = th2;
                            } else {
                                objO = aVarA8.o();
                            }
                            if (objO == UIType.SWIGGY_AI) {
                                i7 = i4;
                                r2 = r2;
                                map3 = map2;
                                for (final in.swiggy.android.tejas.feature.listing.facets.model.d dVar5 : eVar.e()) {
                                    if (i7 == i6 && !z4) {
                                        r2.f2 = observableArrayList2.size();
                                        bVar9 = r2.l2;
                                        if (bVar9 != null || (aVarA7 = bVar9.a()) == null) {
                                            O = th2;
                                        } else {
                                            O = aVarA7.o();
                                        }
                                        observableArrayList2.add(r2.V0(kVar, O));
                                        z4 = z5;
                                    }
                                    if (i7 >= i6) {
                                        int size = arrayList5.size() + 1;
                                        bVar8 = r2.l2;
                                        if (bVar8 != null || (aVarA6 = bVar8.a()) == null) {
                                            objO3 = th2;
                                        } else {
                                            objO3 = aVarA6.o();
                                        }
                                        final int i15 = 0;
                                        final in.swiggy.android.tejas.feature.listing.facets.model.e eVar5 = eVar;
                                        final Map<String, String> map5 = map3;
                                        i8 = i7;
                                        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.b
                                            public final /* synthetic */ e b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                int i16 = i15;
                                                Map map6 = map5;
                                                in.swiggy.android.tejas.feature.listing.facets.model.d dVar6 = dVar5;
                                                in.swiggy.android.tejas.feature.listing.facets.model.e eVar6 = eVar5;
                                                e eVar7 = this.b;
                                                switch (i16) {
                                                    case 0:
                                                        eVar7.z1(eVar6, dVar6.a(), map6);
                                                        break;
                                                    default:
                                                        eVar7.z1(eVar6, dVar6.a(), map6);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        eVar2 = eVar5;
                                        dVar5 = dVar5;
                                        map4 = map5;
                                        ?? r3 = this;
                                        arrayList7 = arrayList5;
                                        arrayList7.add(r3.M0(eVar2, dVar5, size, null, objO3, function0));
                                        r0 = r3;
                                    } else {
                                        map4 = map3;
                                        int i16 = i7;
                                        eVar2 = eVar;
                                        arrayList7 = arrayList5;
                                        r2.M1(eVar2, dVar5);
                                        i8 = i16 + 1;
                                        r0 = r2;
                                        map4 = map4;
                                        if (!dVar5.a().getSelected()) {
                                            int size2 = arrayList4.size() + 1;
                                            bVar7 = r2.l2;
                                            if (bVar7 != null || (aVarA5 = bVar7.a()) == null) {
                                                objO2 = th2;
                                            } else {
                                                objO2 = aVarA5.o();
                                            }
                                            final int i17 = 1;
                                            Function0 function1 = new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.b
                                                public final /* synthetic */ e b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    int i18 = i17;
                                                    Map map6 = map4;
                                                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar6 = dVar5;
                                                    in.swiggy.android.tejas.feature.listing.facets.model.e eVar6 = eVar2;
                                                    e eVar7 = this.b;
                                                    switch (i18) {
                                                        case 0:
                                                            eVar7.z1(eVar6, dVar6.a(), map6);
                                                            break;
                                                        default:
                                                            eVar7.z1(eVar6, dVar6.a(), map6);
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            eVar2 = eVar2;
                                            dVar5 = dVar5;
                                            arrayList8 = arrayList7;
                                            r0 = this;
                                            arrayList9 = arrayList4;
                                            arrayList9.add(r0.M0(eVar2, dVar5, size2, null, objO2, function1));
                                        }
                                        r0.P1(eVar2, dVar5);
                                        eVar = eVar2;
                                        arrayList4 = arrayList9;
                                        arrayList5 = arrayList8;
                                        i7 = i8;
                                        map3 = map4;
                                        kVar = kVar;
                                        r2 = r0;
                                    }
                                    arrayList9 = arrayList4;
                                    arrayList8 = arrayList7;
                                    r0.P1(eVar2, dVar5);
                                    eVar = eVar2;
                                    arrayList4 = arrayList9;
                                    arrayList5 = arrayList8;
                                    i7 = i8;
                                    map3 = map4;
                                    kVar = kVar;
                                    r2 = r0;
                                }
                                kVar2 = kVar;
                                map2 = map3;
                                arrayList = arrayList4;
                                arrayList6 = arrayList5;
                                i4 = i7;
                            } else {
                                kVar2 = kVar;
                                map2 = map2;
                                arrayList = arrayList4;
                                arrayList6 = arrayList5;
                                r2.R1(eVar);
                            }
                        }
                    }
                    arrayList2 = arrayList6;
                    iD = i6;
                    z7 = z5;
                    i3 = i5;
                    th3 = th2;
                    map2 = map2;
                    kVarG = kVar2;
                    str3 = str2;
                    r2 = r2;
                }
            }
            th = th3;
            str = str3;
            z = z7;
            arrayList3 = arrayList2;
            if (kVarG != null) {
                arrayList3.addAll(arrayList);
            }
            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar6 : (Set) r2.Q2.getF87262a()) {
                bVar5 = r2.l2;
                if (bVar5 != null || (aVarA3 = bVar5.a()) == null || (listD = aVarA3.d()) == null) {
                    r6 = th;
                } else {
                    Iterator it5 = listD.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next3 = th;
                            break;
                        }
                        next3 = it5.next();
                    } while (!((in.swiggy.android.tejas.feature.listing.facets.model.e) next3).e().contains(dVar6));
                    r6 = (in.swiggy.android.tejas.feature.listing.facets.model.e) next3;
                }
                if (r6 != 0) {
                    r2.M1(r6, dVar6);
                    r2.P1(r6, dVar6);
                }
            }
            if (widgetVariant9 == WidgetVariant.VARIANT_FOOD) {
                iN = r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else if (r2.L2) {
                iN = r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
            } else {
                iN = r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
            }
            observableInt = r2.E;
            observableInt.f(iN);
            widgetVariant = WidgetVariant.VARIANT_COLLECTION_AF_MEALS;
            widgetVariant2 = WidgetVariant.VARIANT_SEARCH;
            widgetVariant3 = WidgetVariant.VARIANT_COLLECTION_QUICKS;
            widgetVariant4 = WidgetVariant.EVENTS;
            widgetVariant5 = WidgetVariant.VARIANT_ITEM_COLLECTION;
            widgetVariant6 = WidgetVariant.VARIANT_COLLECTION;
            widgetVariant7 = WidgetVariant.VARIANT_DISCOVERY_COLLECTION;
            widgetVariant8 = WidgetVariant.VARIANT_SPLIT_CARD_ITEM;
            if (a0.j(widgetVariant, widgetVariant2, widgetVariant3, widgetVariant4, widgetVariant5, widgetVariant6, widgetVariant7, widgetVariant8).contains(widgetVariant9)) {
                r2.N2.f(Integer.valueOf(in.swiggy.android.commonsui.ui.f.transparent));
            }
            observableInt2 = r2.G;
            if (widgetVariant9 != widgetVariant8 || widgetVariant9 == widgetVariant7) {
                observableInt.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                r2.a1().f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                observableInt2.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                if (r2.e2() || !observableArrayList2.isEmpty()) {
                    ((ObservableInt) r2.I.getF87262a()).f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                }
            } else {
                observableInt2.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            }
            h2(r2.l2);
            if (businessLine == BusinessLine.Instamart) {
                strU1 = r2.U1();
                iT1 = r2.T1();
                i2 = r2.i1().getInt("filter_tooltip_show_count", -1);
                if (i2 >= iT1 || i2 == -1) {
                    z2 = false;
                } else {
                    z2 = z ? 1 : 0;
                }
                if (strU1 != null && !StringsKt.T(strU1)) {
                    dVar = r2.w2;
                    if (dVar != null) {
                        Intrinsics.l(str);
                        throw th;
                    }
                    if (!dVar.f62810k && !z2) {
                        r2.L.f(z);
                        dVar2 = r2.w2;
                        if (dVar2 != null) {
                            Intrinsics.l(str);
                            throw th;
                        }
                        dVar2.f62810k = z;
                        SharedPreferences sharedPreferencesI1 = r2.i1();
                        sharedPreferencesI1.edit().putInt("filter_tooltip_show_count", sharedPreferencesI1.getInt("filter_tooltip_show_count", 0) + (z ? 1 : 0)).apply();
                    }
                }
                bVar3 = r2.l2;
                if (bVar3 != null || (aVarA2 = bVar3.a()) == null || (listL2 = aVarA2.l()) == null) {
                    zH = false;
                    z3 = false;
                } else {
                    zH = false;
                    z3 = false;
                    for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar2 : listL2) {
                        zH |= nVar2.h();
                        z3 |= nVar2.h() && !nVar2.c();
                    }
                }
                bVar4 = r2.l2;
                if (bVar4 != null && (aVarA = bVar4.a()) != null && (listL = aVarA.l()) != null) {
                    if (!zH) {
                        for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar3 : listL) {
                            if (nVar3.c()) {
                                nVar3.k();
                            }
                        }
                    }
                    if (!listL.isEmpty()) {
                        r2.N1(listL, !observableArrayList.isEmpty(), z3);
                    }
                }
            }
            aVar = r2.P2;
            if (aVar != null && businessLine == BusinessLine.Instamart) {
                zContains = observableArrayList.contains(aVar);
                aVar4 = r2.P2;
                if (zContains) {
                    observableArrayList.remove(aVar4);
                    observableArrayList.add(0, r2.P2);
                } else if (observableArrayList2.contains(aVar4)) {
                    observableArrayList2.remove(r2.P2);
                    observableArrayList2.add(0, r2.P2);
                }
            }
            if (r2.e2() && businessLine == BusinessLine.Instamart) {
                it = observableArrayList.iterator();
                do {
                    if (it.hasNext()) {
                        next = th;
                        break;
                    }
                    next = it.next();
                } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.viewmodels.l));
                aVar2 = (in.swiggy.android.mvvm.base.a) next;
                if (aVar2 != null) {
                    observableArrayList.remove(aVar2);
                    observableArrayList.add(Math.min(1, observableArrayList.size()), aVar2);
                } else {
                    it2 = observableArrayList2.iterator();
                    do {
                        if (it2.hasNext()) {
                            next2 = th;
                            break;
                        }
                        next2 = it2.next();
                    } while (!(((in.swiggy.android.mvvm.base.a) next2) instanceof in.swiggy.android.viewmodels.l));
                    aVar3 = (in.swiggy.android.mvvm.base.a) next2;
                    if (aVar3 != null) {
                        observableArrayList2.remove(aVar3);
                        observableArrayList2.add(Math.min(1, observableArrayList2.size()), aVar3);
                    }
                }
            }
            value = r2.R0().getValue("enable_im_discovery_sort_by_ranking");
            if (value != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false))) {
                Set set = W2;
                r2.l2(observableArrayList, set);
                r2.l2(observableArrayList2, set);
            }
            r2.a2();
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar20 = r2.l2;
        String requestId = (bVar20 == null || (contextMetadata2 = bVar20.getContextMetadata()) == null) ? null : contextMetadata2.getRequestId();
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar21 = r2.l2;
        String widgetId = bVar21 != null ? bVar21.getWidgetId() : null;
        aVar8.getClass();
        HashMap mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar22 = r2.l2;
        if (bVar22 == null || (contextMetadata = bVar22.getContextMetadata()) == null || (mapC = contextMetadata.getMetaData()) == null) {
            mapC = p0.c();
        }
        mapC2.putAll(mapC);
        extraData = mapC2;
        map = extraData;
        r2.E2 = 0;
        r2.F2 = 0;
        bVar = r2.l2;
        if (bVar != null) {
            kVarG = null;
        } else {
            kVarG = null;
        }
        if (kVarG != null) {
            iD = (int) kVarG.d();
        } else {
            iD = Integer.MAX_VALUE;
        }
        bVar2 = r2.l2;
        arrayList = r2.v;
        arrayList2 = r2.u;
        if (bVar2 != null) {
            i3 = 0;
            i4 = 0;
            z4 = false;
            r2 = r2;
            map2 = map;
            while (r16.hasNext()) {
                i5 = i3 + 1;
                th2 = th3;
                if (i3 >= 0) {
                    a0.p();
                    throw th2;
                }
                eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
                if (eVar.m()) {
                    z5 = z7;
                    if (businessLine == BusinessLine.Instamart) {
                        r2.R1(eVar);
                        if (eVar.e().size() < 5) {
                            i6 = iD;
                            arrayList11 = arrayList;
                            arrayList10 = arrayList2;
                            str2 = str3;
                            kVar3 = kVarG;
                            r2.L1(eVar, i3, map2);
                            r1 = r2;
                        } else {
                            i6 = iD;
                            arrayList11 = arrayList;
                            arrayList10 = arrayList2;
                            str2 = str3;
                            kVar3 = kVarG;
                            r2.L1(eVar, i3, map2);
                            r1 = r2;
                        }
                        kVar2 = kVar3;
                        arrayList = arrayList11;
                        r2 = r1;
                    } else {
                        i6 = iD;
                        arrayList10 = arrayList2;
                        str2 = str3;
                        r2.L1(eVar, i3, map2);
                        kVar2 = kVarG;
                        r2 = r2;
                    }
                    arrayList6 = arrayList10;
                } else {
                    i6 = iD;
                    arrayList4 = arrayList;
                    arrayList5 = arrayList2;
                    str2 = str3;
                    z5 = z7;
                    kVar = kVarG;
                    if (kVar == null) {
                        kVar2 = kVar;
                        map2 = map2;
                        arrayList = arrayList4;
                        arrayList6 = arrayList5;
                        r2.R1(eVar);
                    } else {
                        bVar6 = r2.l2;
                        if (bVar6 != null) {
                            objO = th2;
                        } else {
                            objO = th2;
                        }
                        if (objO == UIType.SWIGGY_AI) {
                            i7 = i4;
                            r2 = r2;
                            map3 = map2;
                            while (r14.hasNext()) {
                                if (i7 == i6) {
                                    r2.f2 = observableArrayList2.size();
                                    bVar9 = r2.l2;
                                    if (bVar9 != null) {
                                        O = th2;
                                    } else {
                                        O = th2;
                                    }
                                    observableArrayList2.add(r2.V0(kVar, O));
                                    z4 = z5;
                                }
                                if (i7 >= i6) {
                                    int size3 = arrayList5.size() + 1;
                                    bVar8 = r2.l2;
                                    if (bVar8 != null) {
                                        objO3 = th2;
                                    } else {
                                        objO3 = th2;
                                    }
                                    final int i18 = 0;
                                    final in.swiggy.android.tejas.feature.listing.facets.model.e eVar6 = eVar;
                                    final Map map6 = map3;
                                    i8 = i7;
                                    Function0 function2 = new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.b
                                        public final /* synthetic */ e b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i19 = i18;
                                            Map map7 = map6;
                                            in.swiggy.android.tejas.feature.listing.facets.model.d dVar7 = dVar5;
                                            in.swiggy.android.tejas.feature.listing.facets.model.e eVar7 = eVar6;
                                            e eVar8 = this.b;
                                            switch (i19) {
                                                case 0:
                                                    eVar8.z1(eVar7, dVar7.a(), map7);
                                                    break;
                                                default:
                                                    eVar8.z1(eVar7, dVar7.a(), map7);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    eVar2 = eVar6;
                                    dVar5 = dVar5;
                                    map4 = map6;
                                    ?? r4 = this;
                                    arrayList7 = arrayList5;
                                    arrayList7.add(r4.M0(eVar2, dVar5, size3, null, objO3, function2));
                                    r0 = r4;
                                } else {
                                    map4 = map3;
                                    int i19 = i7;
                                    eVar2 = eVar;
                                    arrayList7 = arrayList5;
                                    r2.M1(eVar2, dVar5);
                                    i8 = i19 + 1;
                                    r0 = r2;
                                    map4 = map4;
                                    if (!dVar5.a().getSelected()) {
                                        int size4 = arrayList4.size() + 1;
                                        bVar7 = r2.l2;
                                        if (bVar7 != null) {
                                            objO2 = th2;
                                        } else {
                                            objO2 = th2;
                                        }
                                        final int i110 = 1;
                                        Function0 function3 = new Function0(this) { // from class: in.swiggy.android.discovery.viewmodels.b
                                            public final /* synthetic */ e b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                int i111 = i110;
                                                Map map7 = map4;
                                                in.swiggy.android.tejas.feature.listing.facets.model.d dVar7 = dVar5;
                                                in.swiggy.android.tejas.feature.listing.facets.model.e eVar7 = eVar2;
                                                e eVar8 = this.b;
                                                switch (i111) {
                                                    case 0:
                                                        eVar8.z1(eVar7, dVar7.a(), map7);
                                                        break;
                                                    default:
                                                        eVar8.z1(eVar7, dVar7.a(), map7);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        eVar2 = eVar2;
                                        dVar5 = dVar5;
                                        arrayList8 = arrayList7;
                                        r0 = this;
                                        arrayList9 = arrayList4;
                                        arrayList9.add(r0.M0(eVar2, dVar5, size4, null, objO2, function3));
                                    }
                                    r0.P1(eVar2, dVar5);
                                    eVar = eVar2;
                                    arrayList4 = arrayList9;
                                    arrayList5 = arrayList8;
                                    i7 = i8;
                                    map3 = map4;
                                    kVar = kVar;
                                    r2 = r0;
                                }
                                arrayList9 = arrayList4;
                                arrayList8 = arrayList7;
                                r0.P1(eVar2, dVar5);
                                eVar = eVar2;
                                arrayList4 = arrayList9;
                                arrayList5 = arrayList8;
                                i7 = i8;
                                map3 = map4;
                                kVar = kVar;
                                r2 = r0;
                            }
                            kVar2 = kVar;
                            map2 = map3;
                            arrayList = arrayList4;
                            arrayList6 = arrayList5;
                            i4 = i7;
                        } else {
                            kVar2 = kVar;
                            map2 = map2;
                            arrayList = arrayList4;
                            arrayList6 = arrayList5;
                            r2.R1(eVar);
                        }
                    }
                }
                arrayList2 = arrayList6;
                iD = i6;
                z7 = z5;
                i3 = i5;
                th3 = th2;
                map2 = map2;
                kVarG = kVar2;
                str3 = str2;
                r2 = r2;
            }
        }
        th = th3;
        str = str3;
        z = z7;
        arrayList3 = arrayList2;
        if (kVarG != null) {
            arrayList3.addAll(arrayList);
        }
        while (r1.hasNext()) {
            bVar5 = r2.l2;
            if (bVar5 != null) {
                r6 = th;
            } else {
                r6 = th;
            }
            if (r6 != 0) {
                r2.M1(r6, dVar6);
                r2.P1(r6, dVar6);
            }
        }
        if (widgetVariant9 == WidgetVariant.VARIANT_FOOD) {
            iN = r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        } else if (r2.L2) {
            iN = r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        } else {
            iN = r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        }
        observableInt = r2.E;
        observableInt.f(iN);
        widgetVariant = WidgetVariant.VARIANT_COLLECTION_AF_MEALS;
        widgetVariant2 = WidgetVariant.VARIANT_SEARCH;
        widgetVariant3 = WidgetVariant.VARIANT_COLLECTION_QUICKS;
        widgetVariant4 = WidgetVariant.EVENTS;
        widgetVariant5 = WidgetVariant.VARIANT_ITEM_COLLECTION;
        widgetVariant6 = WidgetVariant.VARIANT_COLLECTION;
        widgetVariant7 = WidgetVariant.VARIANT_DISCOVERY_COLLECTION;
        widgetVariant8 = WidgetVariant.VARIANT_SPLIT_CARD_ITEM;
        if (a0.j(widgetVariant, widgetVariant2, widgetVariant3, widgetVariant4, widgetVariant5, widgetVariant6, widgetVariant7, widgetVariant8).contains(widgetVariant9)) {
            r2.N2.f(Integer.valueOf(in.swiggy.android.commonsui.ui.f.transparent));
        }
        observableInt2 = r2.G;
        if (widgetVariant9 != widgetVariant8) {
            observableInt.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
            r2.a1().f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
            observableInt2.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            if (r2.e2()) {
                ((ObservableInt) r2.I.getF87262a()).f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            } else {
                ((ObservableInt) r2.I.getF87262a()).f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            }
        } else {
            observableInt.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
            r2.a1().f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
            observableInt2.f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            if (r2.e2()) {
                ((ObservableInt) r2.I.getF87262a()).f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            } else {
                ((ObservableInt) r2.I.getF87262a()).f(r2.h1().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            }
        }
        h2(r2.l2);
        if (businessLine == BusinessLine.Instamart) {
            strU1 = r2.U1();
            iT1 = r2.T1();
            i2 = r2.i1().getInt("filter_tooltip_show_count", -1);
            if (i2 >= iT1) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (strU1 != null) {
                dVar = r2.w2;
                if (dVar != null) {
                    Intrinsics.l(str);
                    throw th;
                }
                if (!dVar.f62810k) {
                    r2.L.f(z);
                    dVar2 = r2.w2;
                    if (dVar2 != null) {
                        Intrinsics.l(str);
                        throw th;
                    }
                    dVar2.f62810k = z;
                    SharedPreferences sharedPreferencesI2 = r2.i1();
                    sharedPreferencesI2.edit().putInt("filter_tooltip_show_count", sharedPreferencesI2.getInt("filter_tooltip_show_count", 0) + (z ? 1 : 0)).apply();
                }
            }
            bVar3 = r2.l2;
            if (bVar3 != null) {
                zH = false;
                z3 = false;
            } else {
                zH = false;
                z3 = false;
            }
            bVar4 = r2.l2;
            if (bVar4 != null) {
                if (!zH) {
                    while (r2.hasNext()) {
                        if (nVar3.c()) {
                            nVar3.k();
                        }
                    }
                }
                if (!listL.isEmpty()) {
                    r2.N1(listL, !observableArrayList.isEmpty(), z3);
                }
            }
        }
        aVar = r2.P2;
        if (aVar != null) {
            zContains = observableArrayList.contains(aVar);
            aVar4 = r2.P2;
            if (zContains) {
                observableArrayList.remove(aVar4);
                observableArrayList.add(0, r2.P2);
            } else if (observableArrayList2.contains(aVar4)) {
                observableArrayList2.remove(r2.P2);
                observableArrayList2.add(0, r2.P2);
            }
        }
        if (r2.e2()) {
            it = observableArrayList.iterator();
            do {
                if (it.hasNext()) {
                    next = th;
                    break;
                }
                next = it.next();
            } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.viewmodels.l));
            aVar2 = (in.swiggy.android.mvvm.base.a) next;
            if (aVar2 != null) {
                observableArrayList.remove(aVar2);
                observableArrayList.add(Math.min(1, observableArrayList.size()), aVar2);
            } else {
                it2 = observableArrayList2.iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = th;
                        break;
                    }
                    next2 = it2.next();
                } while (!(((in.swiggy.android.mvvm.base.a) next2) instanceof in.swiggy.android.viewmodels.l));
                aVar3 = (in.swiggy.android.mvvm.base.a) next2;
                if (aVar3 != null) {
                    observableArrayList2.remove(aVar3);
                    observableArrayList2.add(Math.min(1, observableArrayList2.size()), aVar3);
                }
            }
        }
        value = r2.R0().getValue("enable_im_discovery_sort_by_ranking");
        if (value != null) {
            Set set2 = W2;
            r2.l2(observableArrayList, set2);
            r2.l2(observableArrayList2, set2);
        }
        r2.a2();
    }

    public final boolean d2(String str) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.U) {
            if (obj instanceof in.swiggy.android.viewmodels.l) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.viewmodels.l lVar = (in.swiggy.android.viewmodels.l) CollectionsKt.firstOrNull(arrayList);
        if (lVar == null || str == null) {
            return false;
        }
        for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar : lVar.f68506a) {
            if (nVar.c() && Intrinsics.e(nVar.e(), str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e2() {
        return ((Boolean) this.V2.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String i2() {
        return this.G2;
    }

    @Override // in.swiggy.android.feature.search.facets.f, in.swiggy.android.mvvm.base.a
    public void init() {
        Map<String, String> mapC;
        String value;
        String impressionObjectName;
        String screenName;
        MutableLiveData mutableLiveData = this.u2;
        if (mutableLiveData == null) {
            Intrinsics.l("themeDropActivation");
            throw null;
        }
        in.swiggy.android.utils.toolargetool.d.z(mutableLiveData, this, new a(this, 2));
        if (this.z2 || this.o2 != BusinessLine.Instamart) {
            return;
        }
        AnalyticsData analyticsDataL = l();
        String str = (analyticsDataL == null || (screenName = analyticsDataL.getScreenName()) == null) ? "" : screenName;
        AnalyticsData analyticsDataL2 = l();
        String str2 = (analyticsDataL2 == null || (impressionObjectName = analyticsDataL2.getImpressionObjectName()) == null) ? "" : impressionObjectName;
        AnalyticsData analyticsDataL3 = l();
        String str3 = (analyticsDataL3 == null || (value = analyticsDataL3.getValue()) == null) ? "" : value;
        AnalyticsData analyticsDataL4 = l();
        if (analyticsDataL4 == null || (mapC = analyticsDataL4.getExtraData()) == null) {
            mapC = p0.c();
        }
        k().a(k().l(str, str2, str3, "-", mapC));
        this.z2 = true;
    }

    public String j() {
        return this.q2;
    }

    @Override // in.swiggy.android.viewtypeinfo.a
    public final in.swiggy.android.commonsui.rv.i k0() {
        return new t(this.p2 == FilterUiType.New ? androidx.camera.camera2.internal.l.o(j(), "_filters") : "filters");
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final ObservableBoolean k1() {
        return this.R2;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public AnalyticsData l() {
        return this.m2;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final ObservableField l1() {
        return this.S2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0191  */
    /* JADX WARN: Code duplicated, block: B:113:0x00b8 A[EDGE_INSN: B:113:0x00b8->B:59:0x00b8 BREAK  A[LOOP:0: B:22:0x003e->B:61:0x00bc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc A[LOOP:0: B:22:0x003e->B:61:0x00bc, LOOP_END] */
    public final void l2(ObservableArrayList observableArrayList, Set set) {
        Integer numValueOf;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List listD;
        Object next;
        int iIntValue;
        boolean z;
        if (set.contains(this.o2)) {
            int i2 = this.P2 != null ? 1 : 0;
            if (observableArrayList == null || !observableArrayList.isEmpty()) {
                Iterator it = observableArrayList.iterator();
                while (it.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.viewmodels.l) {
                        i2++;
                        break;
                    }
                }
            }
            int size = observableArrayList.size();
            if (i2 <= size) {
                int i3 = i2;
                while (true) {
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, observableArrayList);
                    if (aVar != null) {
                        if (aVar instanceof in.swiggy.android.viewmodels.e) {
                            z = ((in.swiggy.android.viewmodels.e) aVar).f68467c;
                        } else if (aVar instanceof in.swiggy.android.viewmodels.f) {
                            z = ((in.swiggy.android.viewmodels.f) aVar).b;
                        } else if (aVar instanceof in.swiggy.android.viewmodels.c) {
                            List list = ((in.swiggy.android.viewmodels.c) aVar).b;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it2.next()).a().getSelected()) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                            z = false;
                        } else {
                            if (aVar instanceof in.swiggy.android.viewmodels.a) {
                                in.swiggy.android.viewmodels.a aVar2 = (in.swiggy.android.viewmodels.a) aVar;
                                String str = aVar2.f68448g;
                                if (aVar2.f68446e || (str != null && str.length() != 0 && !str.equals("0"))) {
                                    z = true;
                                }
                            } else if (aVar instanceof in.swiggy.android.viewmodels.l) {
                                z = ((in.swiggy.android.viewmodels.l) aVar).f68517m;
                            }
                            z = false;
                        }
                        if (!z) {
                            break;
                        }
                        i3++;
                        if (i2 != size) {
                            break;
                            break;
                        }
                        i2++;
                    } else if (i2 != size) {
                        break;
                    } else {
                        i2++;
                    }
                }
                i2 = i3;
            }
            if (observableArrayList.size() <= i2) {
                return;
            }
            Collection arrayList = new ArrayList(observableArrayList.subList(0, i2));
            ArrayList<Object> arrayList2 = new ArrayList(observableArrayList.subList(i2, observableArrayList.size()));
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            for (Object obj : arrayList2) {
                int iIndexOf = observableArrayList.indexOf(obj);
                obj.getClass();
                if (obj instanceof in.swiggy.android.viewmodels.e) {
                    in.swiggy.android.viewmodels.e eVar = (in.swiggy.android.viewmodels.e) obj;
                    Integer num = eVar.n;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        Integer ranking = eVar.b.a().getRanking();
                        iIntValue = ranking != null ? ranking.intValue() : eVar.f68466a.o();
                    }
                    numValueOf = Integer.valueOf(iIntValue);
                } else {
                    if (obj instanceof in.swiggy.android.viewmodels.c) {
                        numValueOf = ((in.swiggy.android.viewmodels.c) obj).f68461g;
                    } else if (obj instanceof in.swiggy.android.viewmodels.a) {
                        in.swiggy.android.viewmodels.a aVar3 = (in.swiggy.android.viewmodels.a) obj;
                        Integer num2 = aVar3.t;
                        if (num2 == null) {
                            in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
                            if (bVar != null && (aVarA = bVar.a()) != null && (listD = aVarA.d()) != null) {
                                Iterator it3 = listD.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.e) next).k(), aVar3.f68445d));
                                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.e) next;
                                if (eVar2 != null) {
                                    numValueOf = Integer.valueOf(eVar2.o());
                                }
                            }
                            numValueOf = null;
                        } else {
                            numValueOf = num2;
                        }
                    } else {
                        numValueOf = null;
                    }
                    arrayList3.add(new in.swiggy.android.tejas.feature.listing.facets.model.i(iIndexOf, numValueOf, obj));
                }
                arrayList3.add(new in.swiggy.android.tejas.feature.listing.facets.model.i(iIndexOf, numValueOf, obj));
            }
            List listS0 = CollectionsKt.s0(kotlin.comparisons.a.a(new in.swiggy.android.discovery.pageviewmodels.z(18), new in.swiggy.android.discovery.pageviewmodels.z(19), new in.swiggy.android.discovery.pageviewmodels.z(20)), arrayList3);
            ArrayList arrayList4 = new ArrayList(b0.q(listS0, 10));
            Iterator it4 = listS0.iterator();
            while (it4.hasNext()) {
                arrayList4.add((in.swiggy.android.mvvm.base.a) ((in.swiggy.android.tejas.feature.listing.facets.model.i) it4.next()).c());
            }
            observableArrayList.clear();
            observableArrayList.addAll(arrayList);
            observableArrayList.addAll(arrayList4);
        }
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final ObservableField m1() {
        return this.T2;
    }

    public final void n2(boolean z) {
        if (z) {
            this.F2++;
        } else {
            this.E2++;
        }
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void o1(String str) {
        this.H2 = str;
    }

    public final void p2() {
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.smart_filters.j jVar = this.o;
        boolean z = false;
        if (jVar != null && (observableBoolean = jVar.f64473j) != null && observableBoolean.b) {
            z = true;
        }
        this.R2.f(z);
        Drawable drawable = null;
        this.S2.f((jVar == null || (observableField2 = jVar.f64474k) == null) ? null : (String) observableField2.b);
        if (jVar != null && (observableField = jVar.f64475l) != null) {
            drawable = (Drawable) observableField.b;
        }
        this.T2.f(drawable);
    }

    public final void q2() {
        this.x.f(this.U.size() > 1);
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.l2;
        if (Intrinsics.e((bVar == null || (aVarA = bVar.a()) == null) ? null : aVarA.n(), Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
            return ThemeType.THEME_TYPE_DARK;
        }
        return this.t2 == ThemeCategories.THEME_GOURMET ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
    }

    @Override // in.swiggy.android.searchresults.interfaces.a
    public void u0(AnalyticsData analyticsData) {
        this.m2 = analyticsData;
    }

    @Override // in.swiggy.android.feature.search.facets.f
    public final boolean u1() {
        return !this.K.isEmpty();
    }

    public /* synthetic */ e(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, BusinessLine businessLine, FilterUiType filterUiType, String str, in.swiggy.android.listingkit.handlers.a aVar, int i2) {
        this(bVar, null, WidgetVariant.DEFAULT, businessLine, filterUiType, str, (i2 & 64) != 0 ? null : aVar, null, ThemeCategories.THEME_DEFAULT);
    }
}
