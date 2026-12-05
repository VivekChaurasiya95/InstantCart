package in.swiggy.android.feature.filters.viewmodel;

import android.os.Bundle;
import androidx.compose.foundation.g2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import in.swiggy.android.tejas.feature.restaurant.model.VisibilityType;
import in.swiggy.android.tejas.feature.restaurant.model.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.base.g {
    public ArrayList A0;
    public final ObservableField A1;
    public ArrayList C0;
    public final ObservableField C1;
    public final ThemeType D;
    public final BusinessLine E;
    public final String F;
    public final int G;
    public in.swiggy.android.repositories.listing.d H;
    public dagger.a I;
    public dagger.b J;
    public d K;
    public int L;
    public final ObservableArrayList M;
    public final ObservableArrayList N;
    public final HashMap O;
    public final in.swiggy.android.activityservices.impl.d P;
    public final ObservableBoolean Q;
    public final ObservableInt R;
    public final ObservableInt S;
    public final int T;
    public final ObservableBoolean T1;
    public Map U;
    public final ObservableBoolean U1;
    public final ObservableField V;
    public final ObservableField V1;
    public boolean W;
    public final ObservableField W1;
    public boolean X;
    public final ObservableBoolean X1;
    public final ObservableInt Y;
    public final in.swiggy.dls.componentkit.tabs.b Y1;
    public final ObservableInt Z;
    public final ObservableField Z1;
    public final in.swiggy.android.docamerapaybill.fragments.g a2;
    public final in.swiggy.android.dls.compose.filterchip.c b2;
    public final ObservableInt c0;
    public ArrayList c1;
    public ArrayList e1;
    public final g g1;
    public final f p0;
    public final g p1;
    public final ObservableBoolean x1;
    public final f y1;

    public h(in.swiggy.android.activityservices.impl.d dVar, ThemeType themeType, BusinessLine businessLine, String str) {
        themeType.getClass();
        businessLine.getClass();
        this.D = themeType;
        this.E = businessLine;
        this.F = str;
        BusinessLine businessLine2 = BusinessLine.Dineout;
        this.G = businessLine == businessLine2 ? in.swiggy.android.dls.f.canvasSecondary : in.swiggy.android.dls.f.colorBackgroundPrimary;
        this.M = new ObservableArrayList();
        this.N = new ObservableArrayList();
        this.O = new HashMap();
        this.P = dVar;
        this.Q = new ObservableBoolean(false);
        this.R = new ObservableInt(0);
        this.S = new ObservableInt(8);
        this.T = (businessLine == businessLine2 && in.swiggy.android.foodcartcommons.services.c.F(themeType)) ? in.swiggy.android.commonapp.g.border_black_white_search_bar_secondary : in.swiggy.android.commonapp.g.border_black_white_search_bar;
        this.V = new ObservableField("");
        this.Y = new ObservableInt(0);
        this.Z = new ObservableInt(0);
        this.c0 = new ObservableInt(-1);
        this.p0 = new f(this);
        this.A0 = new ArrayList();
        this.C0 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new ArrayList();
        this.g1 = new g(dVar, this);
        this.p1 = new g(this, dVar);
        this.x1 = new ObservableBoolean(false);
        this.y1 = new f(this, dVar);
        this.A1 = new ObservableField("");
        this.C1 = new ObservableField("");
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableBoolean(false);
        this.V1 = new ObservableField("");
        this.W1 = new ObservableField("");
        this.X1 = new ObservableBoolean(false);
        this.Y1 = new in.swiggy.dls.componentkit.tabs.b(1000L);
        this.Z1 = new ObservableField("");
        this.a2 = new in.swiggy.android.docamerapaybill.fragments.g(this, 3);
        this.b2 = new in.swiggy.android.dls.compose.filterchip.c(this, 10);
    }

    public static boolean v4(in.swiggy.android.tejas.oldapi.models.listing.b bVar) {
        String type = bVar.getType();
        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
        if (!Intrinsics.e(type, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE) || bVar.getRange() == null) {
            return false;
        }
        l range = bVar.getRange();
        range.getClass();
        if (range.getSelectedMin() == null || range.getSelectedMax() == null) {
            return false;
        }
        return (Intrinsics.e(range.getSelectedMin(), range.getMin()) && Intrinsics.e(range.getSelectedMax(), range.getMax())) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01d2  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        Throwable th;
        int i2;
        boolean z;
        d dVar;
        Iterator it;
        String str;
        int i3 = 1;
        int i4 = 0;
        this.X = s4().f62809j == BusinessLine.Instamart;
        boolean z2 = this.E == BusinessLine.Gifting;
        this.U = s4().f62811l;
        ArrayList arrayList = s4().f62806g;
        arrayList.getClass();
        this.A0 = arrayList;
        ArrayList arrayList2 = s4().f62805f;
        arrayList2.getClass();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            th = null;
            if (!it2.hasNext()) {
                break;
            } else {
                arrayList3.add(in.swiggy.android.tejas.oldapi.models.listing.b.e((in.swiggy.android.tejas.oldapi.models.listing.b) it2.next(), null, 511));
            }
        }
        this.C0 = arrayList3;
        ArrayList arrayList4 = s4().f62807h;
        arrayList4.getClass();
        this.c1 = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(in.swiggy.android.tejas.oldapi.models.listing.e.d((in.swiggy.android.tejas.oldapi.models.listing.e) it3.next()));
        }
        this.e1 = arrayList5;
        this.v.b(s4().f62801a.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.collection.compose.d(new e(this, i4), 4), new in.swiggy.android.feature.collection.compose.d(new e(this, 3), 5)));
        boolean z3 = this.X;
        ObservableField observableField = this.V;
        if (z3) {
            observableField.f(f4().getString(m.filter_applied_im_no_results));
            i2 = s4().f62808i;
        } else {
            if (z2) {
                observableField.f(f4().getString(m.gifting_filters_applied_no_results));
            } else {
                observableField.f(f4().getString(m.filters_applied_no_results));
            }
            i2 = 0;
        }
        ArrayList arrayList6 = new ArrayList();
        u4();
        d dVar2 = new d(Y3().getString(in.swiggy.android.filters.h.sort), f4().getString(in.swiggy.android.filters.h.sort_by_search), f4().getString(in.swiggy.android.filters.h.sort_by_search), new e(this, i3));
        int i5 = this.G;
        dVar2.B = i5;
        ObservableArrayList observableArrayList = this.M;
        observableArrayList.clear();
        HashMap map = this.O;
        map.clear();
        int i6 = 0;
        for (Object obj : this.e1) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.oldapi.models.listing.e eVar = (in.swiggy.android.tejas.oldapi.models.listing.e) obj;
            if (eVar.i()) {
                String strG = eVar.getTitle();
                String strF = eVar.getKey();
                boolean zH = eVar.h();
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                a aVar = new a(strG, strF, zH, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO, new e(this, 2), null, this.D, null, null, 832);
                aVar.G = i5;
                arrayList6.add(aVar);
            }
            i6 = i7;
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        i iVar = s4().f62812m;
        VisibilityType visibilityTypeA = iVar != null ? iVar.a() : null;
        boolean z4 = visibilityTypeA == VisibilityType.VISIBILITY_TYPE_ALL_HALF_CARD || visibilityTypeA == VisibilityType.VISIBILITY_TYPE_INLINE_AND_ALL_HALF_CARD || visibilityTypeA == VisibilityType.VISIBILITY_TYPE_INVALID || visibilityTypeA == null;
        String str2 = "sortTabMemberInjector";
        if (arrayList6.isEmpty() || !z4) {
            z = false;
        } else {
            this.W = true;
            ref$IntRef.f87427a = 1;
            dagger.b bVar = this.J;
            if (bVar == null) {
                Intrinsics.l("sortTabMemberInjector");
                throw null;
            }
            bVar.injectMembers(dVar2);
            observableArrayList.add(dVar2);
            map.put(dVar2, arrayList6);
            if (in.swiggy.android.mxn.feature.filters.a.h(this.e1)) {
                z = false;
            } else {
                dVar2.C.f(0);
                z = true;
            }
        }
        Iterator it4 = this.C0.iterator();
        int i8 = 0;
        while (it4.hasNext()) {
            Object next = it4.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                Throwable th2 = th;
                a0.p();
                throw th2;
            }
            in.swiggy.android.tejas.oldapi.models.listing.b bVar2 = (in.swiggy.android.tejas.oldapi.models.listing.b) next;
            int visibility = bVar2.getVisibility();
            in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
            Throwable th3 = th;
            if (visibility == in.swiggy.android.tejas.oldapi.models.listing.b.VISIBLE) {
                ArrayList arrayList7 = new ArrayList();
                int i10 = 7;
                if (!Intrinsics.e(bVar2.getType(), in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE) || bVar2.getRange() == null) {
                    ArrayList arrayList8 = new ArrayList();
                    int size = bVar2.getOptionList().size();
                    int i11 = 0;
                    while (i11 < size) {
                        int i12 = size;
                        in.swiggy.android.tejas.oldapi.models.listing.c cVar = (in.swiggy.android.tejas.oldapi.models.listing.c) bVar2.getOptionList().get(i11);
                        Iterator it5 = it4;
                        Boolean boolValueOf = Boolean.valueOf(cVar.h());
                        String str3 = str2;
                        Boolean bool = Boolean.TRUE;
                        if (boolValueOf.equals(bool)) {
                            arrayList8.add(cVar);
                            String option = cVar.getOption();
                            a aVar2 = new a(option == null ? "" : option, null, Boolean.valueOf(cVar.g()).equals(bool), bVar2.getType(), new g2(this, bVar2, i11, 7), bVar2.getKey(), this.D, null, null, 770);
                            aVar2.G = i5;
                            arrayList7.add(aVar2);
                        }
                        i11++;
                        size = i12;
                        str2 = str3;
                        it4 = it5;
                    }
                } else {
                    a aVar3 = new a("", null, false, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE, new in.swiggy.android.dosplitbill.presentation.ui.b(17), bVar2.getKey(), this.D, bVar2.getRange(), new in.swiggy.android.dls.span.d(i10, this, bVar2), 2);
                    aVar3.G = i5;
                    arrayList7.add(aVar3);
                }
                it = it4;
                str = str2;
                String title = bVar2.getTitle();
                if (title == null && (title = bVar2.getHeading()) == null) {
                    title = "";
                }
                d dVar3 = new d(title, bVar2.getHeading(), bVar2.getKey(), new g2(this, i8, ref$IntRef, 8));
                dVar3.B = i5;
                dagger.b bVar3 = this.J;
                if (bVar3 == null) {
                    Intrinsics.l(str);
                    throw th3;
                }
                bVar3.injectMembers(dVar3);
                observableArrayList.add(dVar3);
                map.put(dVar3, arrayList7);
                if (in.swiggy.android.mxn.feature.filters.a.c(bVar2).length() > 0 || v4(bVar2)) {
                    dVar3.C.f(0);
                    z = true;
                }
            } else {
                it = it4;
                str = str2;
            }
            i8 = i9;
            th = th3;
            str2 = str;
            it4 = it;
        }
        if (i2 >= 0 && (dVar = (d) CollectionsKt.W(i2, observableArrayList)) != null) {
            dVar.w.invoke(dVar);
            dVar.D.f(0);
            dVar.A.f(TextColor.COLOR_PRIMARY);
            ObservableInt observableInt = this.Y;
            observableInt.f(-1);
            observableInt.f(i2);
            ObservableBoolean observableBoolean = this.X1;
            observableBoolean.f(true);
            observableBoolean.b();
        }
        this.Q.f(z);
    }

    @Override // in.swiggy.android.base.g
    public final void m4(Bundle bundle) {
        this.B = this.E == BusinessLine.Instamart ? this.F : "filter";
        super.m4(bundle);
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        String str;
        if (!this.X) {
            b4().h("filter");
            return;
        }
        ObservableArrayList observableArrayList = this.M;
        ArrayList arrayList = new ArrayList(b0.q(observableArrayList, 10));
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(((d) it.next()).v);
        }
        String string = CollectionsKt.E0(arrayList).toString();
        string.getClass();
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("attributeName", string);
            String string2 = JSONObjectInstrumentation.toString(jSONObject);
            string2.getClass();
            str = string2;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            str = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        String str2 = this.B;
        if (str2 == null) {
            str2 = "store-menu-search-instamart";
        }
        b4().a(aVarB4.i(str2, "impression-filter-halfcard", r4(), "", str, this.U));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        s4().c(BusinessLine.Food);
        s4().f62808i = 0;
        super.onCleared();
    }

    public final void p4() {
        String str = (String) this.V1.b;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = f4().getString(m.cuisine_empty_state_text) + '\"' + string + '\"';
        this.N.add(new b(str2));
        this.Z1.f(str2);
    }

    public final void q4(a aVar, in.swiggy.android.tejas.oldapi.models.listing.b bVar, int i2) {
        l range;
        List<in.swiggy.android.tejas.oldapi.models.listing.c> optionList;
        ObservableField observableField = aVar.B;
        ObservableField observableField2 = aVar.M;
        int i3 = !Intrinsics.e((Boolean) observableField.b, Boolean.TRUE) ? 1 : 0;
        ArrayList<in.swiggy.android.tejas.oldapi.models.listing.b> arrayList = this.C0;
        String key = bVar.getKey();
        String str = aVar.v;
        arrayList.getClass();
        for (in.swiggy.android.tejas.oldapi.models.listing.b bVar2 : arrayList) {
            if (Intrinsics.e(bVar2.getKey(), key) && (optionList = bVar2.getOptionList()) != null) {
                for (in.swiggy.android.tejas.oldapi.models.listing.c cVar : optionList) {
                    if (Intrinsics.e(cVar.getOption(), str)) {
                        cVar.i(i3);
                    }
                }
            }
        }
        String type = bVar.getType();
        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
        if (Intrinsics.e(type, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX)) {
            aVar.i4(!Intrinsics.e((Boolean) observableField.b, Boolean.TRUE));
        } else if (Intrinsics.e(bVar.getType(), in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO)) {
            for (in.swiggy.android.mvvm.base.a aVar2 : this.N) {
                if (aVar2 instanceof a) {
                    ((a) aVar2).i4(false);
                }
            }
            aVar.i4(!Intrinsics.e((Boolean) observableField.b, Boolean.TRUE));
            for (in.swiggy.android.tejas.oldapi.models.listing.b bVar3 : this.C0) {
                if (Intrinsics.e(bVar3.getKey(), aVar.y)) {
                    for (in.swiggy.android.tejas.oldapi.models.listing.c cVar2 : bVar3.getOptionList()) {
                        if (!Intrinsics.e(cVar2.getOption(), str)) {
                            in.swiggy.android.tejas.oldapi.models.listing.c.INSTANCE.getClass();
                            cVar2.i(in.swiggy.android.tejas.oldapi.models.listing.c.UNSELECTED);
                        }
                    }
                }
            }
        } else if (Intrinsics.e(bVar.getType(), in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
            ArrayList<in.swiggy.android.tejas.oldapi.models.listing.b> arrayList2 = this.C0;
            String key2 = bVar.getKey();
            ObservableField observableField3 = aVar.N;
            Float f2 = (Float) observableField2.b;
            Long lValueOf = f2 != null ? Long.valueOf((long) f2.floatValue()) : null;
            Float f3 = (Float) observableField3.b;
            Long lValueOf2 = f3 != null ? Long.valueOf((long) f3.floatValue()) : null;
            arrayList2.getClass();
            for (in.swiggy.android.tejas.oldapi.models.listing.b bVar4 : arrayList2) {
                if (Intrinsics.e(bVar4.getKey(), key2)) {
                    String type2 = bVar4.getType();
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    if (Intrinsics.e(type2, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE) && (range = bVar4.getRange()) != null) {
                        l lVar = new l(range.getMin(), range.getMax(), lValueOf, lValueOf2);
                        int iIndexOf = arrayList2.indexOf(bVar4);
                        in.swiggy.android.tejas.oldapi.models.listing.b bVarE = in.swiggy.android.tejas.oldapi.models.listing.b.e(bVar4, lVar, 255);
                        List list = u.J(arrayList2) ? arrayList2 : null;
                        if (list != null) {
                        }
                    }
                }
            }
            aVar.j4((Float) observableField2.b, (Float) observableField3.b, null, null);
            x4();
            t4(aVar, bVar, -1);
        }
        x4();
        t4(aVar, bVar, i2);
    }

    public final String r4() {
        dagger.a aVar = this.I;
        if (aVar != null) {
            String str = ((in.swiggy.android.instamart.repository.g) aVar.get()).a().f53999a;
            return str == null ? "" : str;
        }
        Intrinsics.l("instamartSearchDataRepository");
        throw null;
    }

    public final in.swiggy.android.repositories.listing.d s4() {
        in.swiggy.android.repositories.listing.d dVar = this.H;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("sortFilterContext");
        throw null;
    }

    public final void t4(a aVar, in.swiggy.android.tejas.oldapi.models.listing.b bVar, int i2) {
        l range;
        if (this.X) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String title = bVar.getTitle();
            if (title == null) {
                title = "";
            }
            linkedHashMap.put("attributeName", title);
            linkedHashMap.put("attributePos", String.valueOf(i2 + 1));
            linkedHashMap.put("elementArrayName", aVar.v);
            String key = bVar.getKey();
            if (key != null) {
                linkedHashMap.put("smartFilter", StringsKt.K(key, "#RTB", false) ? "T" : "F");
            }
            String type = bVar.getType();
            in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
            boolean zE = Intrinsics.e(type, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE);
            if (zE && (range = bVar.getRange()) != null) {
                Long min = range.getMin();
                linkedHashMap.put("defaultMin", String.valueOf(min != null ? min.longValue() : 0L));
                Long max = range.getMax();
                linkedHashMap.put("defaultMax", String.valueOf(max != null ? max.longValue() : 0L));
                Long selectedMin = range.getSelectedMin();
                linkedHashMap.put("appliedMin", String.valueOf(selectedMin != null ? selectedMin.longValue() : 0L));
                Long selectedMax = range.getSelectedMax();
                linkedHashMap.put("appliedMax", String.valueOf(selectedMax != null ? selectedMax.longValue() : 0L));
            }
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            aVar2.getClass();
            z1 z1Var = z1.f88597a;
            String strD = aVar2.d(new r0(z1Var, z1Var), linkedHashMap);
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            String str = this.B;
            if (str == null) {
                str = "store-menu-search-instamart";
            }
            in.swiggy.android.analytics.gtm.c cVarI = aVarB4.i(str, "click-filter-halfcard-element", r4(), "", strD, this.U);
            if (!zE) {
                b4().d(cVarI);
            } else {
                if (this.Y1.a()) {
                    return;
                }
                b4().d(cVarI);
            }
        }
    }

    public final void u4() {
        Boolean canSearch;
        boolean z = this.W;
        int i2 = this.L;
        if (z) {
            i2--;
        }
        in.swiggy.android.tejas.oldapi.models.listing.b bVar = (in.swiggy.android.tejas.oldapi.models.listing.b) CollectionsKt.W(i2, this.C0);
        String key = bVar != null ? bVar.getKey() : null;
        int i3 = this.L;
        ObservableBoolean observableBoolean = this.U1;
        boolean zBooleanValue = false;
        if (i3 == -1 || !(Boolean.valueOf(x.q(key, f4().getString(m.key_catalog_cuisines), false)).equals(Boolean.TRUE) || this.X)) {
            observableBoolean.f(false);
            in.swiggy.android.activityservices.impl.d dVar = this.P;
            if (dVar != null) {
                dVar.B();
                return;
            }
            return;
        }
        in.swiggy.android.tejas.oldapi.models.listing.b bVar2 = (in.swiggy.android.tejas.oldapi.models.listing.b) CollectionsKt.W(i2, this.C0);
        if (bVar2 != null && (canSearch = bVar2.getCanSearch()) != null) {
            zBooleanValue = canSearch.booleanValue();
        }
        observableBoolean.f(zBooleanValue);
        this.W1.f(f4().getString(m.search_for) + (bVar2 != null ? bVar2.getTitle() : null));
    }

    public final void w4(CharSequence charSequence) {
        charSequence.getClass();
        this.V1.f(charSequence.toString());
        d dVar = this.K;
        if (x.q(dVar != null ? dVar.z : null, f4().getString(m.key_catalog_cuisines), false) || this.X) {
            n.w((d0) this.u.getF87262a(), null, null, new FiltersActivityViewModelV3$applySearchFilter$1(this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0312  */
    /* JADX WARN: Code duplicated, block: B:172:0x0314  */
    public final void x4() {
        boolean z;
        boolean z2;
        boolean z3;
        Object next;
        boolean z4;
        Object next2;
        in.swiggy.android.tejas.oldapi.models.listing.e eVar;
        l range;
        in.swiggy.android.tejas.oldapi.models.listing.c cVar;
        Object next3;
        ArrayList arrayList = this.A0;
        ArrayList arrayList2 = this.C0;
        arrayList.getClass();
        arrayList2.getClass();
        List listR0 = CollectionsKt.r0(in.swiggy.android.mxn.feature.filters.a.d(arrayList));
        List listR1 = CollectionsKt.r0(in.swiggy.android.mxn.feature.filters.a.d(arrayList2));
        if (listR0.size() == listR1.size()) {
            Iterator it = listR0.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    Iterator it2 = arrayList.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            z = true;
                            break;
                        }
                        Object next4 = it2.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.tejas.oldapi.models.listing.b bVar = (in.swiggy.android.tejas.oldapi.models.listing.b) next4;
                        String type = bVar.getType();
                        in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                        if (Intrinsics.e(type, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
                            in.swiggy.android.tejas.oldapi.models.listing.b bVar2 = (in.swiggy.android.tejas.oldapi.models.listing.b) CollectionsKt.W(i3, arrayList2);
                            if (Intrinsics.e(bVar2 != null ? bVar2.getType() : null, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
                                l range2 = bVar.getRange();
                                l range3 = bVar2.getRange();
                                if (Intrinsics.e(range3 != null ? range3.getSelectedMin() : null, range2 != null ? range2.getSelectedMin() : null)) {
                                    if (!Intrinsics.e(range3 != null ? range3.getSelectedMax() : null, range2 != null ? range2.getSelectedMax() : null)) {
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        i3 = i4;
                    }
                } else {
                    Object next5 = it.next();
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    if (Intrinsics.e((String) next5, listR1.get(i2))) {
                        i2 = i5;
                    }
                }
                z = false;
                break;
            }
        }
        z = false;
        break;
        ArrayList arrayList3 = this.c1;
        ArrayList arrayList4 = this.e1;
        arrayList3.getClass();
        arrayList4.getClass();
        if (arrayList3.size() != arrayList4.size()) {
            z2 = false;
            break;
        }
        Iterator it3 = arrayList3.iterator();
        int i6 = 0;
        while (true) {
            if (!it3.hasNext()) {
                z2 = true;
                break;
            }
            Object next6 = it3.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            if (((in.swiggy.android.tejas.oldapi.models.listing.e) next6).h() != ((in.swiggy.android.tejas.oldapi.models.listing.e) arrayList4.get(i6)).h()) {
                z2 = false;
                break;
            }
            i6 = i7;
        }
        ObservableBoolean observableBoolean = this.T1;
        if (z && z2) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(true);
        }
        y4(false);
        String string = Y3().getString(in.swiggy.android.filters.h.sort);
        for (Map.Entry entry : this.O.entrySet()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) entry.getKey();
            List list = (List) entry.getValue();
            d dVar = aVar instanceof d ? (d) aVar : null;
            if (dVar != null) {
                if (Intrinsics.e(dVar.x.b, string)) {
                    list.getClass();
                    ArrayList<a> arrayList5 = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof a) {
                            arrayList5.add(obj);
                        }
                    }
                    for (a aVar2 : arrayList5) {
                        Iterator it4 = this.e1.iterator();
                        do {
                            if (!it4.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it4.next();
                            eVar = (in.swiggy.android.tejas.oldapi.models.listing.e) next2;
                            if (Intrinsics.e(eVar.getKey(), aVar2.w)) {
                                break;
                            }
                        } while (!Intrinsics.e(eVar.getTitle(), aVar2.v));
                        in.swiggy.android.tejas.oldapi.models.listing.e eVar2 = (in.swiggy.android.tejas.oldapi.models.listing.e) next2;
                        aVar2.i4(Intrinsics.e(eVar2 != null ? Boolean.valueOf(eVar2.h()) : null, Boolean.TRUE));
                    }
                } else {
                    List listA = arrow.core.extensions.list.functorFilter.a.a(this.C0, new in.swiggy.android.dodigitalmenu.navigator.b(dVar, 20));
                    if (!listA.isEmpty()) {
                        list.getClass();
                        ArrayList<a> arrayList6 = new ArrayList();
                        for (Object obj2 : list) {
                            if (obj2 instanceof a) {
                                arrayList6.add(obj2);
                            }
                        }
                        for (a aVar3 : arrayList6) {
                            String str = aVar3.x;
                            in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                            if (Intrinsics.e(str, in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE)) {
                                in.swiggy.android.tejas.oldapi.models.listing.b bVar3 = (in.swiggy.android.tejas.oldapi.models.listing.b) CollectionsKt.firstOrNull(listA);
                                if (bVar3 != null && (range = bVar3.getRange()) != null) {
                                    Long selectedMin = range.getSelectedMin();
                                    Float fValueOf = (selectedMin == null && (selectedMin = range.getMin()) == null) ? null : Float.valueOf(selectedMin.longValue());
                                    Long selectedMax = range.getSelectedMax();
                                    Float fValueOf2 = (selectedMax == null && (selectedMax = range.getMax()) == null) ? null : Float.valueOf(selectedMax.longValue());
                                    Long min = range.getMin();
                                    Float fValueOf3 = min != null ? Float.valueOf(min.longValue()) : null;
                                    Long max = range.getMax();
                                    aVar3.j4(fValueOf, fValueOf2, fValueOf3, max != null ? Float.valueOf(max.longValue()) : null);
                                }
                            } else {
                                Iterator it5 = listA.iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        cVar = null;
                                        break;
                                    }
                                    Iterator it6 = ((in.swiggy.android.tejas.oldapi.models.listing.b) it5.next()).getOptionList().iterator();
                                    do {
                                        if (!it6.hasNext()) {
                                            next3 = null;
                                            break;
                                        }
                                        next3 = it6.next();
                                    } while (!Intrinsics.e(((in.swiggy.android.tejas.oldapi.models.listing.c) next3).getOption(), aVar3.v));
                                    cVar = (in.swiggy.android.tejas.oldapi.models.listing.c) next3;
                                } while (cVar == null);
                                aVar3.i4(Intrinsics.e(cVar != null ? Boolean.valueOf(cVar.g()) : null, Boolean.TRUE));
                            }
                        }
                    }
                }
            }
        }
        String string2 = Y3().getString(in.swiggy.android.filters.h.sort);
        ObservableArrayList observableArrayList = this.M;
        Iterator<T> it7 = observableArrayList.iterator();
        loop8: while (true) {
            while (true) {
                if (!it7.hasNext()) {
                    break loop8;
                }
                d dVar2 = (d) it7.next();
                if (!Intrinsics.e(dVar2.x.b, string2)) {
                    Iterator it8 = this.C0.iterator();
                    do {
                        if (!it8.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it8.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.oldapi.models.listing.b) next).getKey(), dVar2.z));
                    in.swiggy.android.tejas.oldapi.models.listing.b bVar4 = (in.swiggy.android.tejas.oldapi.models.listing.b) next;
                    if (bVar4 == null || (in.swiggy.android.mxn.feature.filters.a.c(bVar4).length() <= 0 && !v4(bVar4))) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else if (in.swiggy.android.mxn.feature.filters.a.h(this.e1)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ObservableInt observableInt = dVar2.C;
                if (z4) {
                    observableInt.f(0);
                } else {
                    observableInt.f(8);
                }
                z3 = z3 || z4;
            }
        }
        this.Q.f(z3);
        d dVar3 = (d) CollectionsKt.W(this.L, observableArrayList);
        if (dVar3 != null) {
            dVar3.D.f(0);
            dVar3.A.f(TextColor.COLOR_PRIMARY);
        }
    }

    public final void y4(boolean z) {
        ObservableInt observableInt = this.R;
        ObservableInt observableInt2 = this.S;
        if (z) {
            observableInt2.f(0);
            observableInt.f(4);
        } else {
            observableInt2.f(8);
            observableInt.f(0);
        }
    }
}
