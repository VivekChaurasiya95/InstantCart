package in.swiggy.android.feature.offers.newsortfilter.viewmodel;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.gson.JsonObject;
import in.swiggy.android.base.g;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.filters.h;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends g {
    public final int A0;
    public final int C0;
    public final in.swiggy.android.tejas.feature.listing.facets.model.e D;
    public final in.swiggy.android.feature.offers.newsortfilter.a E;
    public final String F;
    public final AnalyticsData G;
    public final kotlin.jvm.functions.c H;
    public final ThemeType I;
    public final ArrayList J;
    public String K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableField N;
    public final ObservableArrayList O;
    public String P;
    public String Q;
    public final HashMap R;
    public final HashMap S;
    public final ArrayList T;
    public final ObservableBoolean U;
    public final ObservableBoolean V;
    public final ObservableField W;
    public final ObservableField X;
    public final BusinessLine Y;
    public final in.swiggy.android.tejas.commons.listing.grid.model.ThemeType Z;
    public final ThemeCategories c0;
    public final int c1;
    public final a e1;
    public final a g1;
    public final int p0;
    public final ThemeType p1;
    public final in.swiggy.android.docamerapaybill.fragments.g x1;

    public c(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.feature.offers.newsortfilter.a aVar, HashMap map, String str, AnalyticsData analyticsData, kotlin.jvm.functions.c cVar, ThemeType themeType) {
        eVar.getClass();
        map.getClass();
        cVar.getClass();
        themeType.getClass();
        this.D = eVar;
        this.E = aVar;
        this.F = str;
        this.G = analyticsData;
        this.H = cVar;
        this.I = themeType;
        this.J = new ArrayList();
        this.K = "";
        int i2 = 0;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.L = observableBoolean;
        this.M = new ObservableBoolean(false);
        this.N = new ObservableField("");
        this.O = new ObservableArrayList();
        this.P = "";
        this.Q = "";
        this.R = new HashMap();
        this.S = new HashMap();
        this.T = new ArrayList();
        int i3 = 1;
        this.U = new ObservableBoolean(true);
        this.V = new ObservableBoolean(true);
        this.W = new ObservableField(TextColor.COLOR_PRIMARY);
        this.X = new ObservableField("https://media-assets.swiggy.com/android/static-assets/webp/cuisine_empty_state.webp");
        boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
        this.Y = zF ? BusinessLine.Dineout : null;
        this.Z = in.swiggy.android.foodcartcommons.services.c.E(themeType) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT;
        this.c0 = in.swiggy.android.foodcartcommons.services.c.E(themeType) ? ThemeCategories.THEME_DINEOUT_DARK : ThemeCategories.THEME_DEFAULT;
        this.p0 = zF ? f.canvasSecondary : 0;
        this.A0 = zF ? in.swiggy.android.filters.e.filter_half_card_dineout_bg : in.swiggy.android.filters.e.rounded_corner_bt;
        this.C0 = zF ? in.swiggy.android.filters.e.ic_dineout_filter_close : in.swiggy.android.filters.e.close_black_icon;
        this.c1 = zF ? in.swiggy.android.filters.e.filter_half_card_search_bar_bg : in.swiggy.android.filters.e.border_black_white_search_bar;
        observableBoolean.f(eVar.b());
        for (Map.Entry entry : map.entrySet()) {
            this.R.put((String) entry.getKey(), CollectionsKt.G0((List) entry.getValue()));
        }
        this.e1 = new a(this, i2);
        this.g1 = new a(this, i3);
        this.p1 = this.I;
        this.x1 = new in.swiggy.android.docamerapaybill.fragments.g(this, 4);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.D;
        this.P = eVar.k();
        this.Q = l.o(((m) this.E.f12629a).getF30397e().getResources().getString(h.sort_filter_search_for), eVar.k());
        for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
            this.J.add(dVar.a());
            if (dVar.a().getSelected()) {
                p4(dVar.a(), dVar.a().getSelected());
            }
        }
        v4();
        u4();
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4(Facet facet, boolean z) {
        HashMap map = this.R;
        if (map != null) {
            List arrayList = new ArrayList();
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.D;
            if (map.containsKey(eVar.j()) && (arrayList = (List) map.get(eVar.j())) == null) {
                arrayList = new ArrayList();
            }
            if (z) {
                if (!arrayList.contains(facet) || arrayList.size() == 0) {
                    arrayList.add(facet);
                }
            } else if (arrayList.contains(facet)) {
                arrayList.remove(facet);
                this.T.add(facet);
            }
            map.remove(eVar.j());
            map.put(eVar.j(), arrayList);
        }
    }

    public final void q4(d dVar, boolean z, FacetSelectionType facetSelectionType) {
        ArrayList<Facet> arrayList;
        ObservableArrayList observableArrayList = this.O;
        int i2 = 0;
        for (Object obj : observableArrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            d dVar2 = (d) obj;
            Facet facet = dVar2.f49638a;
            if (Intrinsics.e(facet.getId(), dVar.f49638a.getId())) {
                if (z) {
                    p4(facet, z);
                    t4(i3, "  click-facet-half-card-item-add", facet.getTitle());
                } else {
                    r4(facet);
                    t4(i3, "  click-facet-half-card-item-remove", facet.getTitle());
                }
            } else if (facetSelectionType == FacetSelectionType.SINGLE_SELECT && z && dVar2.f49640d.b) {
                t4(i3, "  click-facet-half-card-item-remove", facet.getTitle());
                dVar2.a(false);
                r4(facet);
            }
            i2 = i3;
        }
        if (facetSelectionType == FacetSelectionType.SINGLE_SELECT && z) {
            List list = (List) this.R.get(this.D.j());
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!((Facet) obj2).getId().equals(dVar.f49638a.getId())) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (Facet facet2 : arrayList) {
                    if (!facet2.getId().equals(dVar.f49638a.getId()) && facet2.getSelected()) {
                        r4(facet2);
                        Iterator<T> it = observableArrayList.iterator();
                        int i4 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                t4(1, "  click-facet-half-card-item-remove", facet2.getTitle());
                                break;
                            }
                            Object next = it.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                a0.p();
                                throw null;
                            }
                            if (((d) next).f49638a.getId().equals(facet2.getId())) {
                                break;
                            } else {
                                i4 = i5;
                            }
                        }
                    }
                }
            }
        }
        v4();
        u4();
    }

    public final void r4(Facet facet) {
        HashMap map = this.R;
        if (map != null) {
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.D;
            if (map.containsKey(eVar.j())) {
                List arrayList = (List) map.get(eVar.j());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.contains(facet)) {
                    arrayList.remove(facet);
                    this.T.add(facet);
                    map.remove(eVar.j());
                    map.put(eVar.j(), arrayList);
                }
            }
        }
    }

    public final void s4(String str) {
        String strD = in.swiggy.android.utils.c.d(14, this.D.k(), null);
        AnalyticsData analyticsData = this.G;
        AnalyticsData analyticsDataCopyWithModifiedValue = analyticsData != null ? analyticsData.copyWithModifiedValue(strD) : null;
        if (analyticsDataCopyWithModifiedValue != null) {
            b4().d(b4().s(analyticsDataCopyWithModifiedValue.getScreenName(), str, analyticsDataCopyWithModifiedValue.getValue(), 0, analyticsDataCopyWithModifiedValue.getContext(), analyticsDataCopyWithModifiedValue.getExtraData()));
        }
    }

    public final void t4(int i2, String str, String str2) {
        String string;
        String strK = this.D.k();
        strK.getClass();
        str2.getClass();
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("facetName", strK);
            jsonObject.addProperty("facetValue", str2);
            string = jsonObject.toString();
            string.getClass();
        } catch (JSONException e2) {
            w.g(e2.getMessage());
            string = "-";
        }
        AnalyticsData analyticsData = this.G;
        AnalyticsData analyticsDataCopyWithModifiedValue = analyticsData != null ? analyticsData.copyWithModifiedValue(string) : null;
        if (analyticsDataCopyWithModifiedValue != null) {
            b4().d(b4().s(analyticsDataCopyWithModifiedValue.getScreenName(), str, analyticsDataCopyWithModifiedValue.getValue(), i2, analyticsDataCopyWithModifiedValue.getContext(), analyticsDataCopyWithModifiedValue.getExtraData()));
        }
    }

    public final void u4() {
        Collection collection = (Collection) this.R.get(this.D.j());
        ObservableBoolean observableBoolean = this.V;
        ObservableField observableField = this.W;
        if (collection == null || collection.isEmpty()) {
            observableField.f(TextColor.TEXT_COLOR_BUTTON_DISABLED);
            observableBoolean.f(false);
        } else {
            observableField.f(TextColor.COLOR_PRIMARY);
            observableBoolean.f(true);
        }
    }

    public final void v4() {
        List<in.swiggy.android.tejas.feature.listing.facets.model.d> listE;
        boolean z;
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.D;
        if (eVar != null && (listE = eVar.e()) != null) {
            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : listE) {
                final int i2 = 1;
                if (StringsKt.T(this.K) || this.K.length() == 0 || StringsKt.K(dVar.a().getTitle(), this.K, true)) {
                    String id = dVar.a().getId();
                    List list = (List) this.R.get(eVar.j());
                    final int i3 = 0;
                    if (list == null) {
                        z = false;
                        break;
                    }
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (x.q(((Facet) it.next()).getId(), id, true)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (eVar.r() == FacetSelectionType.SINGLE_SELECT) {
                        Facet facetA = dVar.a();
                        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                        arrayList.add(new d(facetA, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO, z, this.p0, new Function1(this) { // from class: in.swiggy.android.feature.offers.newsortfilter.viewmodel.b
                            public final /* synthetic */ c b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i4 = i3;
                                c cVar = this.b;
                                d dVar2 = (d) obj;
                                switch (i4) {
                                    case 0:
                                        dVar2.getClass();
                                        cVar.q4(dVar2, !dVar2.f49640d.b, FacetSelectionType.SINGLE_SELECT);
                                        break;
                                    default:
                                        dVar2.getClass();
                                        cVar.q4(dVar2, !dVar2.f49640d.b, FacetSelectionType.MULTI_SELECT);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }));
                    } else if (eVar.r() == FacetSelectionType.MULTI_SELECT) {
                        Facet facetA2 = dVar.a();
                        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                        arrayList.add(new d(facetA2, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX, z, this.p0, new Function1(this) { // from class: in.swiggy.android.feature.offers.newsortfilter.viewmodel.b
                            public final /* synthetic */ c b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i4 = i2;
                                c cVar = this.b;
                                d dVar2 = (d) obj;
                                switch (i4) {
                                    case 0:
                                        dVar2.getClass();
                                        cVar.q4(dVar2, !dVar2.f49640d.b, FacetSelectionType.SINGLE_SELECT);
                                        break;
                                    default:
                                        dVar2.getClass();
                                        cVar.q4(dVar2, !dVar2.f49640d.b, FacetSelectionType.MULTI_SELECT);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }));
                    }
                }
            }
        }
        ObservableArrayList observableArrayList = this.O;
        observableArrayList.clear();
        observableArrayList.addAll(arrayList);
    }
}
