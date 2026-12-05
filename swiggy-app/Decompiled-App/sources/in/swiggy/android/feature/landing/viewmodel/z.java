package in.swiggy.android.feature.landing.viewmodel;

import android.text.SpannableStringBuilder;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.removefilter.model.HighlightedTextType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z implements in.swiggy.android.mvvm.base.a {
    public final ObservableInt A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableArrayList G;
    public final ObservableField H;
    public HashMap I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f49463a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f49465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f49467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f49468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.b f49469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f49470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.gtm.d f49471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f49472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f49473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f49474m;
    public boolean n;
    public boolean o;
    public boolean p;
    public in.swiggy.android.tejas.feature.restaurant.model.o q;
    public String r;
    public String s;
    public String t;
    public in.swiggy.android.tejas.superV2.collection.g u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public z(Function1 function1, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.impl.a aVar, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.f49463a = function1;
        this.b = str;
        this.f49464c = kVar;
        this.f49465d = aVar;
        this.f49466e = str3;
        this.f49467f = z;
        this.f49473l = new ObservableField();
        this.f49474m = new ObservableField("");
        this.r = "";
        this.s = "";
        this.t = "";
        this.v = new ObservableField("");
        this.w = new ObservableField("");
        this.x = new ObservableField("");
        this.y = new ObservableField(8);
        this.z = new ObservableField(8);
        this.A = new ObservableInt();
        this.B = new ObservableField(8);
        this.C = new ObservableField(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
        this.D = new ObservableField(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp)));
        this.E = new ObservableField(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp)));
        this.F = new ObservableField(Integer.valueOf(in.swiggy.android.dls.q.TextAppearance_Swiggy_Button4));
        this.G = new ObservableArrayList();
        this.H = new ObservableField(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp)));
    }

    public static SpannableStringBuilder m(String str) {
        str.getClass();
        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
        HighlightedTextType highlightedTextType = HighlightedTextType.Strikethrough;
        gVar.getClass();
        ArrayList arrayListB = in.swiggy.android.tejas.utils.g.b(str, "<del>", "</del>", highlightedTextType);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = arrayListB.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next;
            int length = spannableStringBuilder.length();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.g) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.g) hVar).a());
                spannableStringBuilder.setSpan(new StrikethroughSpan(), length, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) hVar.a());
            }
        }
        return spannableStringBuilder;
    }

    public final void a() {
        ArrayList arrayListI;
        ArrayList arrayListI2;
        ArrayList arrayListI3;
        in.swiggy.android.tejas.superV2.collection.g gVar = null;
        gVar = null;
        boolean z = false;
        if (!this.n) {
            in.swiggy.android.tejas.feature.restaurant.model.o oVar = this.q;
            if (oVar != null && (arrayListI = oVar.i()) != null && (!arrayListI.isEmpty())) {
                in.swiggy.android.tejas.feature.restaurant.model.o oVar2 = this.q;
                if (((oVar2 == null || (arrayListI3 = oVar2.i()) == null) ? 0 : arrayListI3.size()) == 1) {
                    in.swiggy.android.tejas.feature.restaurant.model.o oVar3 = this.q;
                    if (oVar3 != null && (arrayListI2 = oVar3.i()) != null) {
                        gVar = (in.swiggy.android.tejas.superV2.collection.g) arrayListI2.get(0);
                    }
                    this.u = gVar;
                    f();
                }
            }
            this.p = false;
            c();
            z = true;
        } else if (this.o) {
            f();
            z = true;
        } else {
            ((LandingCollectionFragmentViewModel$init$4) this.f49463a).invoke(in.swiggy.android.feature.landing.navigation.e.f49270a);
            this.f49474m.f(this.r);
            this.y.f(8);
            in.swiggy.android.tejas.feature.restaurant.model.o oVar4 = this.q;
            String strG = oVar4 != null ? oVar4.g() : null;
            in.swiggy.android.tejas.feature.restaurant.model.o oVar5 = this.q;
            k(strG, oVar5 != null ? oVar5.h() : null);
            this.F.f(Integer.valueOf(in.swiggy.android.dls.q.TextAppearance_Swiggy_Button4));
        }
        this.n = z;
        e();
    }

    public final void b() {
        if (this.n) {
            this.C.f(Integer.valueOf(this.f49464c.n(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
            in.swiggy.android.feature.landing.navigation.f fVar = new in.swiggy.android.feature.landing.navigation.f();
            LandingCollectionFragmentViewModel$init$4 landingCollectionFragmentViewModel$init$4 = (LandingCollectionFragmentViewModel$init$4) this.f49463a;
            landingCollectionFragmentViewModel$init$4.invoke(fVar);
            landingCollectionFragmentViewModel$init$4.invoke(in.swiggy.android.feature.landing.navigation.e.f49270a);
            this.n = false;
            this.o = false;
            this.f49474m.f(this.r);
            this.f49473l.f(m(this.t));
            in.swiggy.android.tejas.feature.restaurant.model.o oVar = this.q;
            String strG = oVar != null ? oVar.g() : null;
            in.swiggy.android.tejas.feature.restaurant.model.o oVar2 = this.q;
            k(strG, oVar2 != null ? oVar2.h() : null);
            this.F.f(Integer.valueOf(in.swiggy.android.dls.q.TextAppearance_Swiggy_Button4));
            this.y.f(8);
            e();
        }
    }

    public final void c() {
        String str;
        int i2;
        ArrayList<in.swiggy.android.tejas.superV2.collection.g> arrayListI;
        Integer num;
        in.swiggy.android.analytics.impl.a aVar = this.f49465d;
        try {
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).b();
        } catch (Throwable th) {
            in.swiggy.android.analytics.impl.a.i(th);
        }
        ObservableField observableField = this.f49473l;
        h("click-join-one-collapsed", observableField.b + " " + this.f49474m.b);
        in.swiggy.android.tejas.feature.restaurant.model.o oVar = this.q;
        ArrayList<in.swiggy.android.tejas.superV2.collection.g> arrayListI2 = oVar != null ? oVar.i() : null;
        in.swiggy.android.mvvm.services.k kVar = this.f49464c;
        if (arrayListI2 != null && !arrayListI2.isEmpty()) {
            ObservableArrayList observableArrayList = this.G;
            observableArrayList.clear();
            int i3 = 0;
            for (in.swiggy.android.tejas.superV2.collection.g gVar : arrayListI2) {
                int i4 = i3 + 1;
                n0 n0Var = new n0(gVar, kVar, new y(this, gVar, i3));
                dagger.b bVar = this.f49469h;
                if (bVar == null) {
                    Intrinsics.l("verticalItemSwiggyOnePlansViewModelMembersInjector");
                    throw null;
                }
                bVar.injectMembers(n0Var);
                n0Var.init();
                observableArrayList.add(n0Var);
                i3 = i4;
            }
        }
        boolean zV0 = com.google.android.play.core.appupdate.b.v0((String) this.x.b);
        ObservableField observableField2 = this.y;
        if (zV0) {
            observableField2.f(0);
            str = "with_offer_callout";
        } else {
            str = "without_offer_callout";
        }
        j("impression-offer-callout", str);
        in.swiggy.android.tejas.feature.restaurant.model.o oVar2 = this.q;
        String strK = oVar2 != null ? oVar2.k() : null;
        in.swiggy.android.tejas.feature.restaurant.model.o oVar3 = this.q;
        k(strK, oVar3 != null ? oVar3.l() : null);
        Integer num2 = (Integer) observableField2.b;
        ObservableField observableField3 = this.z;
        if (num2 != null && num2.intValue() == 0 && (num = (Integer) observableField3.b) != null && num.intValue() == 8) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
        } else {
            Integer num3 = (Integer) observableField3.b;
            i2 = (num3 != null && num3.intValue() == 0) ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_20dp;
        }
        com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, i2, this.H);
        this.F.f(Integer.valueOf(in.swiggy.android.dls.q.TextAppearance_Swiggy_Body2_Medium));
        ((LandingCollectionFragmentViewModel$init$4) this.f49463a).invoke(in.swiggy.android.feature.landing.navigation.h.f49275a);
        observableField.f(m(this.s));
        j("impression-swiggy-one-plan-half-card", "-");
        in.swiggy.android.tejas.feature.restaurant.model.o oVar4 = this.q;
        ArrayList arrayList = new ArrayList();
        if (oVar4 != null && (arrayListI = oVar4.i()) != null) {
            for (in.swiggy.android.tejas.superV2.collection.g gVar2 : arrayListI) {
                arrayList.add(p0.g(new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, gVar2.getId()), new Pair("isRecommended", Boolean.valueOf(gVar2.getIsRecommended())), new Pair("planPricePerMonth", gVar2.getPriceComPerMonth()), new Pair("planTotalPrice", gVar2.getPriceCommSubtitle())));
            }
        }
        String strC = kotlin.jvm.internal.m.t().c(o0.b(new Pair("plans", arrayList)));
        strC.getClass();
        j("impression-swiggy-one-plan-half-card-item", strC);
    }

    public final in.swiggy.android.analytics.interfaces.a d() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f49468g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final void e() {
        int i2;
        String str = (String) this.f49474m.b;
        ObservableField observableField = this.E;
        ObservableField observableField2 = this.D;
        in.swiggy.android.mvvm.services.k kVar = this.f49464c;
        if (str == null || str.length() != 0) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, in.swiggy.android.commonsui.ui.g.dimen_10dp, observableField2);
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, in.swiggy.android.commonsui.ui.g.dimen_7dp, observableField);
            i2 = 0;
        } else {
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, in.swiggy.android.commonsui.ui.g.dimen_20dp, observableField2);
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, in.swiggy.android.commonsui.ui.g.dimen_20dp, observableField);
            i2 = 8;
        }
        this.B.f(Integer.valueOf(i2));
    }

    public final void f() {
        in.swiggy.android.tejas.feature.restaurant.model.o oVar;
        CTA ctaC;
        String str = (String) this.v.b;
        if (str == null) {
            str = "";
        }
        h("click-join-one-expanded", str);
        in.swiggy.android.analytics.impl.a aVar = this.f49465d;
        try {
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).a();
        } catch (Throwable th) {
            in.swiggy.android.analytics.impl.a.i(th);
        }
        in.swiggy.android.repositories.interfaces.a aVar2 = this.f49470i;
        if (aVar2 == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar2).T() || (oVar = this.q) == null || (ctaC = oVar.c()) == null) {
            return;
        }
        in.swiggy.android.tejas.superV2.collection.g gVar = this.u;
        in.swiggy.android.tejas.feature.restaurant.model.o oVar2 = this.q;
        String strB = oVar2 != null ? oVar2.b() : null;
        in.swiggy.android.repositories.interfaces.a aVar3 = this.f49470i;
        if (aVar3 != null) {
            ((LandingCollectionFragmentViewModel$init$4) this.f49463a).invoke(new in.swiggy.android.feature.landing.navigation.r(gVar, ctaC, strB, this.f49466e, aVar3, aVar));
        } else {
            Intrinsics.l("mUser");
            throw null;
        }
    }

    public final boolean g() {
        if (!this.n) {
            return true;
        }
        b();
        return false;
    }

    public final void h(String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarQ;
        HashMap map = this.I;
        if (map == null || map.isEmpty()) {
            str3 = str;
            cVarQ = d().q(this.b, str3, "-", "-", str2);
        } else {
            cVarQ = d().i(this.b, str, "-", "-", str2, this.I);
            str3 = str;
        }
        d().d(cVarQ);
        i(str3, cVarQ);
    }

    public final void i(String str, in.swiggy.android.analytics.gtm.c cVar) {
        if (cVar != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -794835790) {
                if (iHashCode != 1417247170) {
                    if (iHashCode != 1463938110 || !str.equals("impression-swiggy-one-plan-half-card-item")) {
                        return;
                    }
                } else if (!str.equals("impression-swiggy-one-plan-half-card")) {
                    return;
                }
            } else if (!str.equals("click-join-one-collapsed")) {
                return;
            }
            HashMap map = new HashMap();
            in.swiggy.android.analytics.gtm.d dVar = this.f49471j;
            if (dVar == null) {
                Intrinsics.l("gtmEventDataMapper");
                throw null;
            }
            Map mapA = dVar.a(cVar);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapA.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(entry2.getKey(), String.valueOf(entry2.getValue())));
            }
            map.putAll(p0.n(arrayList));
            in.swiggy.android.analytics.newrelic.b bVar = this.f49472k;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            bVar.a(str, map);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final void j(String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarQ;
        HashMap map = this.I;
        if (map == null || map.isEmpty()) {
            str3 = str;
            cVarQ = d().q(this.b, str3, "-", "-", str2);
        } else {
            cVarQ = d().i(this.b, str, "-", "-", str2, this.I);
            str3 = str;
        }
        d().a(cVarQ);
        i(str3, cVarQ);
    }

    public final void k(String str, String str2) {
        ObservableField observableField = this.z;
        if (str != null && str.length() == 0) {
            observableField.f(8);
            return;
        }
        this.w.f(str);
        observableField.f(0);
        this.A.f(com.facebook.appevents.internal.e.Q(str2, this.f49464c.a(in.swiggy.android.commonsui.ui.f.swiggy_one)));
    }
}
