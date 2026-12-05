package in.swiggy.android.discovery.viewmodels;

import android.content.SharedPreferences;
import android.os.Handler;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.JsonObject;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.discovery.usecases.b2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends in.swiggy.android.mvvm.aarch.a {
    public dagger.a A;
    public dagger.a B;
    public dagger.a C;
    public c0 D;
    public String E;
    public final ObservableBoolean F;
    public final ObservableInt G;
    public final ObservableBoolean H;
    public final ObservableField I;
    public final ObservableField J;
    public SearchBarItem K;
    public final ObservableField L;
    public final Lazy M;
    public final Lazy N;
    public Integer O;
    public final HashMap P;
    public final j Q;
    public in.swiggy.android.tejas.feature.listing.searchbar.model.a R;
    public final Lazy S;
    public final Lazy T;
    public final in.swiggy.android.dinersone.ui.scenes.a U;
    public final j V;
    public final j W;
    public final Lazy X;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f43269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f43270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f43272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f43273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f43275j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f43276k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f43277l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f43278m;
    public final in.swiggy.android.discovery.usecases.e n;
    public final BusinessLine o;
    public final Function1 p;
    public final Function0 q;
    public final b2 r;
    public final boolean s;
    public final boolean t;
    public in.swiggy.android.commons.utils.a u;
    public in.swiggy.android.analytics.interfaces.a v;
    public in.swiggy.android.repositories.interfaces.b w;
    public in.swiggy.android.mvvm.services.k x;
    public IFeatureFlags y;
    public in.swiggy.android.instamart.repository.k z;

    public n(MutableLiveData mutableLiveData, ObservableField observableField, String str, Function0 function0, String str2, in.swiggy.android.commons.utils.contextservice.c cVar, Map map, boolean z, String str3, Function0 function1, in.swiggy.android.discovery.usecases.e eVar, BusinessLine businessLine, in.swiggy.android.discovery.pageviewmodels.e eVar2, Function0 function2, b2 b2Var, boolean z2, boolean z3, int i2) {
        Map map2 = (i2 & 64) != 0 ? null : map;
        boolean z4 = (i2 & 128) != 0 ? true : z;
        String str4 = (i2 & 256) != 0 ? null : str3;
        Function0 function3 = (i2 & 512) != 0 ? null : function1;
        in.swiggy.android.discovery.usecases.e eVar3 = (i2 & 1024) != 0 ? null : eVar;
        BusinessLine businessLine2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? BusinessLine.Food : businessLine;
        in.swiggy.android.discovery.pageviewmodels.e eVar4 = (i2 & 4096) != 0 ? null : eVar2;
        Function0 function4 = (i2 & 8192) != 0 ? null : function2;
        b2 b2Var2 = (i2 & 16384) == 0 ? b2Var : null;
        int i3 = 0;
        boolean z5 = (32768 & i2) != 0 ? false : z2;
        boolean z6 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z3;
        mutableLiveData.getClass();
        observableField.getClass();
        str2.getClass();
        businessLine2.getClass();
        this.f43269d = mutableLiveData;
        this.f43270e = observableField;
        this.f43271f = str;
        this.f43272g = function0;
        this.f43273h = str2;
        this.f43274i = cVar;
        this.f43275j = map2;
        this.f43276k = z4;
        this.f43277l = str4;
        this.f43278m = function3;
        this.n = eVar3;
        this.o = businessLine2;
        this.p = eVar4;
        this.q = function4;
        this.r = b2Var2;
        this.s = z5;
        this.t = z6;
        this.E = "";
        this.F = new ObservableBoolean(false);
        this.G = new ObservableInt(in.swiggy.android.commonsui.ui.f.transparent);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableField();
        this.J = new ObservableField();
        this.L = new ObservableField();
        this.M = LazyKt.lazy(new j(this, i3));
        this.N = LazyKt.lazy(new j(this, 2));
        this.O = -1;
        this.P = new HashMap();
        this.Q = new j(this, 3);
        this.S = LazyKt.lazy(new j(this, 4));
        this.T = LazyKt.lazy(new j(this, 5));
        this.U = new in.swiggy.android.dinersone.ui.scenes.a(this, 10);
        this.V = new j(this, 6);
        this.W = new j(this, 7);
        this.X = LazyKt.lazy(new j(this, 8));
    }

    public final void R3(Function0 function0) {
        String name;
        boolean z;
        final in.swiggy.android.discovery.usecases.e eVar = this.n;
        if (eVar != null) {
            Lazy lazy = eVar.f42810i;
            final l0 l0Var = new l0(27, function0, this);
            final j jVar = new j(this, 1);
            Handler handler = eVar.f42809h;
            String str = eVar.f42808g;
            if (Intrinsics.e(str, "ux4-home-page") && eVar.f42812k) {
                return;
            }
            if (Intrinsics.e(str, "food-page") && eVar.f42813l) {
                return;
            }
            in.swiggy.android.mndutils.n nVar = eVar.b;
            in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) nVar.b;
            str.getClass();
            String strConcat = "shake_animation".concat(str);
            SharedPreferences sharedPreferences = (SharedPreferences) nVar.f57224c;
            String string = sharedPreferences.getString(strConcat, "");
            String str2 = string != null ? string : "";
            if (in.swiggy.android.mndutils.n.class.isAnonymousClass()) {
                name = in.swiggy.android.mndutils.n.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.mndutils.n.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
            in.swiggy.android.commons.utils.w.e(name, "Session changed from " + str2 + " to " + fVar.G());
            if (str2.equals(fVar.G())) {
                z = false;
            } else {
                com.facebook.appevents.internal.e.P(sharedPreferences, strConcat, fVar.G());
                z = true;
            }
            boolean z2 = ((Number) lazy.getF87262a()).intValue() != 0;
            boolean z3 = !eVar.f42803a.f57131c || str.equals("food-page");
            if (!z2 || !z3 || !z) {
                handler.removeCallbacksAndMessages(null);
                return;
            }
            if (str.equals("ux4-home-page")) {
                eVar.f42812k = true;
            } else if (str.equals("food-page")) {
                eVar.f42813l = true;
            }
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(new Runnable() { // from class: in.swiggy.android.discovery.usecases.c
                @Override // java.lang.Runnable
                public final void run() {
                    e eVar2 = eVar;
                    eVar2.getClass();
                    Lazy lazy2 = eVar2.f42811j;
                    in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g((String) lazy2.getF87262a(), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(eVar2.f42806e.f(in.swiggy.android.commonsui.ui.h.ic_close_icon_explicit_signal), new d(0, eVar2, jVar)), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 82);
                    String str3 = (String) lazy2.getF87262a();
                    str3.getClass();
                    eVar2.f42807f.a(eVar2.f42807f.i(eVar2.f42808g, "impression-snack-bar", "-", "-", str3, new LinkedHashMap()));
                    l0Var.invoke(gVar);
                }
            }, ((long) ((Number) lazy.getF87262a()).intValue()) * 1000);
        }
    }

    public final void S3() {
        this.V.invoke();
    }

    public final in.swiggy.android.tejas.feature.listing.searchbar.model.b T3() {
        try {
            in.swiggy.android.tejas.feature.listing.searchbar.model.b bVar = (in.swiggy.android.tejas.feature.listing.searchbar.model.b) in.swiggy.android.tejas.commons.utils.a.a().a(U3().getValue("android_food_ai_search_placeholder"), in.swiggy.android.tejas.feature.listing.searchbar.model.b.class);
            if (bVar == null || bVar.getTokens().isEmpty()) {
                return null;
            }
            return bVar;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DiscoverySearchViewModel", e2);
            return null;
        }
    }

    public final IFeatureFlags U3() {
        IFeatureFlags iFeatureFlags = this.y;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.analytics.gtm.c V3(String str, String str2) {
        if (this.o != BusinessLine.Instamart) {
            in.swiggy.android.analytics.gtm.c cVarT = W3().t(this.E, str, str2, 9999);
            cVarT.getClass();
            return cVarT;
        }
        in.swiggy.android.analytics.interfaces.a aVarW3 = W3();
        String str3 = this.E;
        in.swiggy.android.instamart.repository.k kVar = this.z;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        String strF = kVar.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        in.swiggy.android.analytics.gtm.c cVarV = aVarW3.v(9999, str3, str, str2, p0.g(new Pair("storeId", strF), new Pair("bl", "IM")));
        cVarV.getClass();
        return cVarV;
    }

    public final in.swiggy.android.analytics.interfaces.a W3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.v;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k X3() {
        in.swiggy.android.mvvm.services.k kVar = this.x;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final in.swiggy.dls.componentkit.searchbar.a Y3() {
        return (in.swiggy.dls.componentkit.searchbar.a) this.S.getF87262a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final in.swiggy.dls.componentkit.searchbar.hint.b Z3(String str, String str2, List list) {
        ?? C;
        in.swiggy.android.tejas.feature.listing.searchbar.model.b bVarT3;
        in.swiggy.android.tejas.feature.listing.searchbar.model.b bVar = new in.swiggy.android.tejas.feature.listing.searchbar.model.b(str, list, str2 == null ? "" : str2);
        if (this.t) {
            String value = U3().getValue("xp_food_ai_search");
            if ((value != null ? Boolean.parseBoolean(value) : false) && (bVarT3 = T3()) != null) {
                bVar = bVarT3;
            }
        }
        boolean zO = com.facebook.appevents.j.O(U3().getValue("android_dynamic_placeholder_enable"), com.facebook.appevents.j.O("true", true));
        String str3 = this.f43271f;
        String str4 = str3 == null ? "" : str3;
        String strA = bVar.getInitialPlaceHolder();
        if (this.o == BusinessLine.Instamart) {
            List listC = bVar.getTokens();
            C = new ArrayList(b0.q(listC, 10));
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                C.add("'" + ((String) it.next()) + "'");
            }
        } else {
            C = bVar.getTokens();
        }
        ?? r12 = C;
        in.swiggy.android.repositories.interfaces.b bVar2 = this.w;
        if (bVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        in.swiggy.dls.componentkit.searchbar.hint.a aVar = new in.swiggy.dls.componentkit.searchbar.hint.a(false, str4, strA, r12, com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("search_fliptext", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false), bVar.getStaticPlaceholder(), 1);
        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
        in.swiggy.android.repositories.interfaces.b bVar3 = this.w;
        if (bVar3 != null) {
            return new in.swiggy.dls.componentkit.searchbar.hint.b(zO, aVar, com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("search_fliptext", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false) ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor, 0L, 0L, 224);
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    public final void a4(int i2, int i3, int i4) {
        String str = Y3().f81990d.b.f82014f;
        boolean z = str == null || StringsKt.T(str);
        if (i2 < i3 + i4 || z) {
            f4();
        } else {
            e4(true);
        }
    }

    public final void b4(String str, ArrayList arrayList) {
        String str2;
        str.getClass();
        boolean z = this.s;
        BusinessLine businessLine = this.o;
        String str3 = this.f43273h;
        if (z && businessLine == BusinessLine.Instamart) {
            in.swiggy.android.discovery.perf.a.f42284a.set(true);
            dagger.a aVar = this.C;
            if (aVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) aVar.get();
            String str4 = this.E;
            if (str4.length() == 0) {
                str4 = str3;
            }
            bVar.k("im_home_search_bar_to_presearch_rendered", p0.i(new Pair("screen_name", str4)));
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = str;
        int i2 = 0;
        if (!StringsKt.K(str, "screenSource", false)) {
            if (Intrinsics.e(str3, "ux4-home-page")) {
                str2 = "home";
            } else if (businessLine == BusinessLine.Instamart) {
                str2 = "instamart";
            } else {
                str2 = "irctc_food_screen";
                if (!Intrinsics.e(str3, "irctc_food_screen")) {
                    str2 = Intrinsics.e(str3, "gifting-hp") ? "gifting" : "food";
                }
            }
            ref$ObjectRef.f87429a = in.swiggy.android.searchutils.c.h((String) ref$ObjectRef.f87429a, "screenSource=".concat(str2));
            boolean z2 = in.swiggy.android.searchutils.c.l(U3()) && businessLine != BusinessLine.Instamart;
            if (c4()) {
                Integer num = this.O;
                int iIntValue = num != null ? num.intValue() : -1;
                ref$ObjectRef.f87429a = in.swiggy.android.searchutils.c.h((String) ref$ObjectRef.f87429a, "yPosition=" + iIntValue);
            }
            if (z2) {
                ref$ObjectRef.f87429a = in.swiggy.android.searchutils.c.h((String) ref$ObjectRef.f87429a, "is_pre_search_xp_enabled=" + z2);
                Function0 function0 = this.f43278m;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
        this.P.forEach(new k(i2, new in.swiggy.android.commonsui.ui.view.quickfilter.d(ref$ObjectRef, 29)));
        this.f43269d.setValue(new in.swiggy.android.commons.utils.l(new r0((String) ref$ObjectRef.f87429a, arrayList, null)));
    }

    public final boolean c4() {
        try {
            String value = U3().getValue("im_auto_suggest_v2_enabled");
            return (value != null ? Boolean.parseBoolean(value) : false) && this.o == BusinessLine.Instamart;
        } catch (Exception unused) {
        }
    }

    public final void d4() {
        String name;
        in.swiggy.android.discovery.usecases.e eVar = this.n;
        if (eVar != null) {
            if (in.swiggy.android.discovery.usecases.e.class.isAnonymousClass()) {
                name = in.swiggy.android.discovery.usecases.e.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = in.swiggy.android.discovery.usecases.e.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name, "Auto Transition To search cancelled");
            eVar.f42803a.f57131c = true;
            eVar.f42809h.removeCallbacksAndMessages(null);
        }
        this.H.f(false);
        this.f43269d.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.u.f57388a));
    }

    public final void e4(boolean z) {
        Function2 function2 = Y3().f81990d.f82021h;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, Boolean.valueOf(z));
        }
    }

    public final void f4() {
        Function2 function2 = Y3().f81990d.f82021h;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, Boolean.FALSE);
        }
    }

    public final void g4() {
        in.swiggy.android.tejas.feature.listing.searchbar.model.b bVarT3;
        in.swiggy.android.analytics.gtm.b.d(this.E);
        String str = this.f43271f;
        if (str == null) {
            str = "-";
        }
        if (this.t) {
            String value = U3().getValue("xp_food_ai_search");
            if ((value != null ? Boolean.parseBoolean(value) : false) && (bVarT3 = T3()) != null) {
                String string = StringsKt.u0(bVarT3.getInitialPlaceHolder()).toString();
                List listC = bVarT3.getTokens();
                ArrayList arrayList = new ArrayList(b0.q(listC, 10));
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.u0(string + " " + StringsKt.u0((String) it.next()).toString()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!StringsKt.T((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    try {
                        JsonObject jsonObject = (JsonObject) in.swiggy.android.tejas.commons.utils.a.a().a(str, JsonObject.class);
                        if (jsonObject != null) {
                            jsonObject.add("fliptext_query", in.swiggy.android.tejas.commons.utils.a.a().f31976a.toJsonTree(arrayList2));
                            String string2 = jsonObject.toString();
                            string2.getClass();
                            str = string2;
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("DiscoverySearchViewModel", e2);
                    }
                }
            }
        }
        W3().a(V3("impression-search-bar", str));
        if (this.f43276k) {
            W3().a(V3("impression-voice-search-mic", "-"));
        }
        String value2 = U3().getValue("android_shopping_list_enabled");
        if (value2 != null ? Boolean.parseBoolean(value2) : false) {
            W3().a(V3("impression-easy-cart", "-"));
        }
    }

    public final void h4(int i2) {
        this.I.f(Integer.valueOf(i2));
    }

    public final void i4(Float f2) {
        int iQ;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (Intrinsics.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            iQ = X3().n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
        } else {
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            }
            iQ = com.google.android.play.core.appupdate.b.Q(fFloatValue, ((in.swiggy.android.commons.utils.contextservice.b) this.f43274i).f31949a);
        }
        this.L.f(Integer.valueOf(iQ));
    }
}
