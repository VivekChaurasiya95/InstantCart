package in.swiggy.android.blpathways.viewmodel;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.gestures.k0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableInt A;
    public String B;
    public final Lazy C;
    public final ObservableField D;
    public final ObservableFloat E;
    public final Lazy F;
    public final Lazy G;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f30762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f30763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f30764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f30765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f30766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f30767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f30768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f30769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IFeatureFlags f30770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.b f30771m;
    public final in.swiggy.android.cappingsdk.b n;
    public final kotlin.jvm.functions.d o;
    public final k p;
    public final in.swiggy.android.blpathways.analytics.a q;
    public final in.swiggy.android.blpathways.b r;
    public String s;
    public int t;
    public int u;
    public final ObservableArrayList v;
    public final ObservableBoolean w;
    public final ObservableInt x;
    public final k0 y;
    public final ObservableInt z;

    public f(in.swiggy.android.commonsui.utils.dls.i iVar, j jVar, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, Function1 function1, Function0 function0, Function0 function2, ArrayList arrayList, IFeatureFlags iFeatureFlags, dagger.b bVar, in.swiggy.android.cappingsdk.b bVar2, kotlin.jvm.functions.d dVar, k kVar, in.swiggy.android.blpathways.analytics.a aVar, in.swiggy.android.blpathways.b bVar3) {
        jVar.getClass();
        businessLine.getClass();
        arrayList.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f30762d = iVar;
        this.f30763e = jVar;
        this.f30764f = businessLine;
        this.f30765g = cVar;
        this.f30766h = function1;
        this.f30767i = function0;
        this.f30768j = function2;
        this.f30769k = arrayList;
        this.f30770l = iFeatureFlags;
        this.f30771m = bVar;
        this.n = bVar2;
        this.o = dVar;
        this.p = kVar;
        this.q = aVar;
        this.r = bVar3;
        this.s = "";
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MIN_VALUE;
        this.v = new ObservableArrayList();
        final int i2 = 0;
        this.w = new ObservableBoolean(false);
        this.x = new ObservableInt(0);
        this.y = new k0(11, false);
        this.z = new ObservableInt(0);
        this.A = new ObservableInt(Color.parseColor("#FF5200"));
        this.B = "";
        this.C = LazyKt.lazy(new in.swiggy.android.blpathways.d(2));
        this.D = new ObservableField(new ColorDrawable(com.facebook.appevents.internal.e.Q("#E5E6E6", 0)));
        this.E = new ObservableFloat(1.0f);
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.blpathways.viewmodel.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(fVar.p.n(in.swiggy.android.blpathways.h.bl_pathways_separator_top_spacing) * 2);
                    default:
                        int iT = (int) ((in.swiggy.android.commons.utils.contextservice.b) fVar.f30765g).t();
                        if (iT < 1) {
                            iT = 1;
                        }
                        return Integer.valueOf(iT);
                }
            }
        });
        final int i3 = 1;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.blpathways.viewmodel.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(fVar.p.n(in.swiggy.android.blpathways.h.bl_pathways_separator_top_spacing) * 2);
                    default:
                        int iT = (int) ((in.swiggy.android.commons.utils.contextservice.b) fVar.f30765g).t();
                        if (iT < 1) {
                            iT = 1;
                        }
                        return Integer.valueOf(iT);
                }
            }
        });
    }

    public static int T3(in.swiggy.android.blpathways.datamodel.c cVar) {
        if (cVar instanceof in.swiggy.android.blpathways.datamodel.a) {
            return ((in.swiggy.android.blpathways.datamodel.a) cVar).f30570d;
        }
        if (cVar instanceof in.swiggy.android.blpathways.datamodel.b) {
            return ((in.swiggy.android.blpathways.datamodel.b) cVar).f30573c;
        }
        p.j();
        return 0;
    }

    public final void R3(c cVar) {
        cVar.getClass();
        this.z.f(cVar.f30751l.f());
        ArrayList<c> arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        for (c cVar2 : arrayList) {
            ObservableBoolean observableBoolean = cVar2.f30752m;
            boolean z = observableBoolean.b;
            observableBoolean.f(cVar2.f30751l.f() == cVar.f30751l.f());
            if (z != cVar2.f30752m.b) {
                in.swiggy.android.blpathways.datamodel.g gVar = (in.swiggy.android.blpathways.datamodel.g) cVar2.w.b;
                String str = gVar != null ? gVar.f30594f : null;
                if (str == null) {
                    str = "";
                }
                cVar2.C3(str, true);
            }
        }
        g4();
        f4();
    }

    public c S3(in.swiggy.android.tejas.feature.blpathways.model.c cVar, ObservableBoolean observableBoolean, in.swiggy.android.tejas.feature.blpathways.model.a aVar) {
        aVar.getClass();
        return new c(aVar.a().c(), this.f30762d, this.f30763e, this.f30765g, this.f30764f, new BlPathwaysViewModel$createTabItem$1(1, this, f.class, "onTabClick", "onTabClick(Lin/swiggy/android/blpathways/viewmodel/BlPathwaysItemViewModel;)V", 0), this.f30771m, this.f30768j, this.n, cVar, observableBoolean, this.o, this.f30767i, this.f30769k, this.f30770l, this.q, aVar.a().e(), aVar.a().a());
    }

    public final int U3() {
        ArrayList<c> arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (c cVar : arrayList) {
            in.swiggy.android.blpathways.datamodel.g gVar = (in.swiggy.android.blpathways.datamodel.g) cVar.w.b;
            Integer numValueOf = gVar == null ? null : Intrinsics.e(cVar.o, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE) ? Integer.valueOf(V3(gVar)) : W3(cVar);
            if (numValueOf != null) {
                arrayList2.add(numValueOf);
            }
        }
        Integer num = (Integer) CollectionsKt.e0(arrayList2);
        return Y3() + (num != null ? num.intValue() : 0);
    }

    public final int V3(in.swiggy.android.blpathways.datamodel.g gVar) {
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_16dp;
        k kVar = this.p;
        int iN = kVar.n(i2);
        in.swiggy.android.blpathways.datamodel.c cVar = gVar.f30591c;
        int iN2 = 0;
        int iT3 = cVar != null ? T3(cVar) : 0;
        in.swiggy.android.blpathways.datamodel.c cVar2 = gVar.f30591c;
        if (cVar2 instanceof in.swiggy.android.blpathways.datamodel.a) {
            iN2 = kVar.n(in.swiggy.android.dls.h.dimen_6dp);
        } else if (cVar2 instanceof in.swiggy.android.blpathways.datamodel.b) {
            iN2 = kVar.n(in.swiggy.android.dls.h.spacing_xx_small);
        } else if (cVar2 != null) {
            p.j();
            return 0;
        }
        return iN + iN2 + iT3;
    }

    public final Integer W3(c cVar) {
        in.swiggy.android.blpathways.datamodel.g gVar = (in.swiggy.android.blpathways.datamodel.g) cVar.w.b;
        if (gVar == null) {
            return null;
        }
        List listV = x.v(new in.swiggy.android.blpathways.datamodel.c[]{gVar.f30590a, gVar.f30591c});
        if (Intrinsics.e(cVar.o, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE)) {
            return Integer.valueOf(b4(gVar));
        }
        Iterator it = listV.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(T3((in.swiggy.android.blpathways.datamodel.c) it.next()));
        while (it.hasNext()) {
            Integer numValueOf2 = Integer.valueOf(T3((in.swiggy.android.blpathways.datamodel.c) it.next()));
            if (numValueOf.compareTo(numValueOf2) < 0) {
                numValueOf = numValueOf2;
            }
        }
        return numValueOf;
    }

    public final int X3() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer numW3 = W3((c) it.next());
            if (numW3 != null) {
                arrayList2.add(numW3);
            }
        }
        Integer num = (Integer) CollectionsKt.e0(arrayList2);
        return this.p.n(in.swiggy.android.blpathways.h.bl_pathways_bottom_spacing) + Y3() + (num != null ? num.intValue() : 0);
    }

    public final int Y3() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        c cVar = (c) CollectionsKt.firstOrNull(arrayList);
        k kVar = this.p;
        if (cVar != null) {
            return kVar.n(Intrinsics.e(cVar.o, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE) ? in.swiggy.android.blpathways.h.bl_pathways_vertical_top_spacing : in.swiggy.android.blpathways.h.bl_pathways_top_spacing);
        }
        return kVar.n(in.swiggy.android.blpathways.h.bl_pathways_top_spacing);
    }

    public final int Z3() {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(this.t);
        if (numValueOf.intValue() == Integer.MAX_VALUE) {
            numValueOf = null;
        }
        if (numValueOf == null || (iIntValue = numValueOf.intValue()) < 0) {
            return 0;
        }
        return iIntValue;
    }

    public final int a4() {
        int iZ3 = Z3();
        if (iZ3 < 0) {
            iZ3 = 0;
        }
        return kotlin.math.c.b(iZ3 / 0.5f);
    }

    public final int b4(in.swiggy.android.blpathways.datamodel.g gVar) {
        in.swiggy.android.blpathways.datamodel.c cVar = gVar.f30590a;
        return V3(gVar) + (cVar != null ? T3(cVar) : 0) + (gVar.f30590a != null ? this.p.n(in.swiggy.android.dls.h.dimen_1dp) : 0);
    }

    public final int c4(in.swiggy.android.blpathways.datamodel.g gVar, int i2) {
        in.swiggy.android.blpathways.datamodel.c cVar = gVar.f30590a;
        return r.d(i2, 0, (cVar != null ? T3(cVar) : 0) + (gVar.f30590a != null ? this.p.n(in.swiggy.android.dls.h.spacing_xxx_small) : 0));
    }

    public final void d4(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        int iB = kotlin.math.c.b(i2 * 0.5f);
        int i3 = this.t;
        if (iB > i3) {
            iB = i3;
        }
        ObservableInt observableInt = this.x;
        if (observableInt.b != iB) {
            observableInt.f(iB);
            this.y.r(iB, false);
            i4(iB);
        }
    }

    public void e4(c cVar) throws JSONException {
        String strI;
        Object next;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar2;
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            strI = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((c) next).f30752m.b);
        c cVar3 = (c) next;
        if (cVar3 != null && (cVar2 = cVar3.f30751l) != null) {
            strI = cVar2.i();
        }
        if (strI == null) {
            strI = "";
        }
        in.swiggy.android.tejas.feature.blpathways.model.c cVar4 = cVar.f30751l;
        String strK = cVar4.k();
        int iF = cVar4.f();
        String strL = cVar4.l();
        in.swiggy.android.blpathways.analytics.a aVar = this.q;
        aVar.getClass();
        strK.getClass();
        strL.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("prev_tab_id", strI);
        jSONObject.put("new_tab", strK);
        String strO = a1.o(jSONObject, jSONObject, "veg_mode_state", aVar.f30521c);
        LinkedHashMap linkedHashMapI = p0.i(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar.b), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strL));
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f30520a;
        if (aVar2 != null) {
            aVar2.d(aVar2.s("food-page", "click-pathways-tab", strK, iF, strO, linkedHashMapI));
        }
        this.f30766h.invoke(cVar);
    }

    public final void f4() {
        String strC;
        Object next;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            strC = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((c) next).f30752m.b);
        c cVar2 = (c) next;
        if (cVar2 != null && (cVar = cVar2.f30751l) != null) {
            strC = cVar.c();
        }
        this.D.f(new ColorDrawable(com.facebook.appevents.internal.e.Q(this.s.length() > 0 ? this.s : in.swiggy.android.nux.loginlimit.h.I(strC) ? "#302F2F" : "#E5E6E6", 0)));
        this.E.f(this.s.length() == 0 ? 1.0f : 0.2f);
    }

    public final void g4() {
        String str;
        Object next;
        ObservableField observableField;
        in.swiggy.android.blpathways.datamodel.g gVar;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.v) {
            if (obj instanceof c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((c) next).f30752m.b);
        c cVar = (c) next;
        if (cVar != null && (observableField = cVar.w) != null && (gVar = (in.swiggy.android.blpathways.datamodel.g) observableField.b) != null) {
            str = gVar.b.f30583d;
        }
        this.A.f(str != null ? com.facebook.appevents.internal.e.Q(str, 0) : Color.parseColor("#FF5200"));
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0169  */
    public final void h4(in.swiggy.android.tejas.feature.blpathways.model.a aVar, String str) {
        int iIntValue;
        int iIntValue2;
        int iD;
        Object next;
        Object obj;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        Integer numValueOf;
        Integer numValueOf2;
        in.swiggy.android.blpathways.datamodel.c cVar2;
        aVar.getClass();
        int i2 = this.t;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MIN_VALUE;
        ObservableArrayList observableArrayList = this.v;
        observableArrayList.clear();
        int size = aVar.a().b().size();
        this.B = aVar.a().f();
        int i3 = 0;
        for (Object obj2 : aVar.a().b()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.blpathways.model.c cVar3 = (in.swiggy.android.tejas.feature.blpathways.model.c) obj2;
            ObservableBoolean observableBoolean = new ObservableBoolean(kotlin.text.x.q(cVar3.i(), str, true));
            c cVarS3 = S3(cVar3, observableBoolean, aVar);
            observableArrayList.add(cVarS3);
            if (observableBoolean.b) {
                this.r.i(cVarS3);
            }
            if (i3 != size - 1) {
                Integer numW3 = W3(cVarS3);
                BlPathwaysWidget.ViewType viewType = cVarS3.o;
                k kVar = this.p;
                int iAbs = Math.abs((numW3 != null ? numW3.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)) - ((Number) this.F.getF87262a()).intValue());
                BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL view_type_vertical = BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE;
                if (Intrinsics.e(viewType, view_type_vertical)) {
                    in.swiggy.android.blpathways.datamodel.g gVar = (in.swiggy.android.blpathways.datamodel.g) cVarS3.w.b;
                    numValueOf2 = Integer.valueOf((gVar == null || (cVar2 = gVar.f30590a) == null) ? 0 : T3(cVar2));
                } else {
                    numValueOf2 = null;
                }
                observableArrayList.add(new d(kVar, iAbs, numValueOf2, kVar.n(Intrinsics.e(viewType, view_type_vertical) ? in.swiggy.android.blpathways.h.bl_pathways_vertical_top_spacing : in.swiggy.android.blpathways.h.bl_pathways_top_spacing)));
            }
            i3 = i4;
        }
        if (Intrinsics.e(aVar.a().e(), BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : observableArrayList) {
                if (obj3 instanceof c) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                in.swiggy.android.blpathways.datamodel.g gVar2 = (in.swiggy.android.blpathways.datamodel.g) ((c) it.next()).w.b;
                if (gVar2 != null) {
                    arrayList2.add(gVar2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(c4((in.swiggy.android.blpathways.datamodel.g) it2.next(), Integer.MAX_VALUE));
                while (it2.hasNext()) {
                    Integer numValueOf3 = Integer.valueOf(c4((in.swiggy.android.blpathways.datamodel.g) it2.next(), Integer.MAX_VALUE));
                    if (numValueOf.compareTo(numValueOf3) < 0) {
                        numValueOf = numValueOf3;
                    }
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        this.t = iIntValue;
        ObservableInt observableInt = this.x;
        int i5 = observableInt.b;
        if (iIntValue < 0) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iD = 0;
        } else {
            Integer numValueOf4 = Integer.valueOf(i2);
            if (i2 == Integer.MAX_VALUE) {
                numValueOf4 = null;
            }
            if (numValueOf4 == null || (iIntValue2 = numValueOf4.intValue()) < 0) {
                iIntValue2 = 0;
            }
            iD = iIntValue2 == 0 ? r.d(i5, 0, iIntValue) : r.d(kotlin.math.c.b((r.d(i5, 0, iIntValue2) / iIntValue2) * iIntValue), 0, iIntValue);
        }
        observableInt.f(iD);
        this.y.r(iD, true);
        this.u = Integer.MIN_VALUE;
        i4(iD);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : observableArrayList) {
            if (obj4 instanceof c) {
                arrayList3.add(obj4);
            }
        }
        Iterator it3 = arrayList3.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!((c) next).f30752m.b);
        c cVar4 = (c) next;
        this.z.f((cVar4 == null || (cVar = cVar4.f30751l) == null) ? 0 : cVar.f());
        g4();
        boolean z = observableArrayList.size() >= aVar.a().d();
        this.w.f(z);
        if (z) {
            String strF = aVar.a().f();
            in.swiggy.android.blpathways.analytics.a aVar2 = this.q;
            aVar2.getClass();
            strF.getClass();
            Map mapG = p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar2.b), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strF));
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f30520a;
            if (aVar3 != null) {
                aVar3.a(aVar3.s("food-page", "impression-pathways-rail", "-", 0, "-", mapG));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : observableArrayList) {
            if (obj5 instanceof c) {
                arrayList4.add(obj5);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj = null;
                break;
            }
            Object next2 = it4.next();
            if (((c) next2).f30752m.b) {
                obj = next2;
                break;
            }
        }
        c cVar5 = (c) obj;
        if (cVar5 != null) {
            R3(cVar5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    public final void i4(int i2) {
        int iIntValue;
        int iC4;
        int iQ;
        ObservableField observableField;
        in.swiggy.android.blpathways.datamodel.g gVar;
        if (i2 <= 0) {
            iIntValue = 0;
        } else {
            iIntValue = this.t;
            if (i2 < iIntValue) {
                Lazy lazy = this.G;
                iIntValue = ((Number) lazy.getF87262a()).intValue() * (i2 / ((Number) lazy.getF87262a()).intValue());
            }
        }
        if (this.u == iIntValue) {
            return;
        }
        this.u = iIntValue;
        in.swiggy.android.mvvm.aarch.a aVar = null;
        for (in.swiggy.android.mvvm.aarch.a aVar2 : this.v) {
            if (aVar2 instanceof c) {
                aVar = aVar2;
            } else if (aVar2 instanceof d) {
                c cVar = (c) aVar;
                if (cVar == null) {
                    iC4 = 0;
                } else {
                    if (!Intrinsics.e(cVar.o, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE)) {
                        cVar = null;
                    }
                    if (cVar == null || (observableField = cVar.w) == null || (gVar = (in.swiggy.android.blpathways.datamodel.g) observableField.b) == null) {
                        iC4 = 0;
                    } else {
                        iC4 = c4(gVar, iIntValue);
                    }
                }
                d dVar = (d) aVar2;
                ObservableInt observableInt = dVar.f30758i;
                int i3 = dVar.f30755f - iC4;
                if (i3 < 0) {
                    i3 = 0;
                }
                observableInt.f(i3);
                Integer num = dVar.f30753d;
                boolean z = true;
                if (num != null && iC4 < num.intValue()) {
                    z = false;
                }
                if (dVar.f30756g != z) {
                    dVar.f30756g = z;
                    ObservableField observableField2 = dVar.f30760k;
                    if (dVar.f30756g) {
                        String str = dVar.f30754e;
                        if (str.length() == 0) {
                            str = "#E5E6E6";
                        }
                        iQ = com.facebook.appevents.internal.e.Q(str, 0);
                    } else {
                        iQ = 0;
                    }
                    observableField2.f(new ColorDrawable(iQ));
                }
            }
        }
    }
}
