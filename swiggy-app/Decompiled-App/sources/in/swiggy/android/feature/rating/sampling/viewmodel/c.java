package in.swiggy.android.feature.rating.sampling.viewmodel;

import android.os.Bundle;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import coil.f;
import defpackage.e;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.compose.superbutton.d;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.rating.sampling.data.RefreshPageType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.g;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public String A;
    public final LinkedHashMap B;
    public final LinkedHashMap C;
    public u1 D;
    public u1 E;
    public final LinkedHashMap F;
    public boolean G;
    public final f H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.rating.sampling.repository.b f49962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a f49963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f49964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f49965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f49966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.feature.home.viewmodel.delegates.a f49968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f49969k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f49970l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f49971m;
    public final ObservableBoolean n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableArrayList r;
    public final q0 s;
    public final ObservableField t;
    public final ObservableField u;
    public final ObservableField v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public in.swiggy.android.feature.rating.sampling.data.c y;
    public String z;

    public c(in.swiggy.android.feature.rating.sampling.repository.b bVar, in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar, j jVar, i iVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.feature.home.viewmodel.delegates.a aVar3) {
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f49962d = bVar;
        this.f49963e = aVar;
        this.f49964f = jVar;
        this.f49965g = iVar;
        this.f49966h = kVar;
        this.f49967i = aVar2;
        this.f49968j = aVar3;
        this.f49969k = new ObservableField();
        this.f49970l = new ObservableField();
        this.f49971m = new ObservableBoolean(false);
        this.n = new ObservableBoolean(false);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableBoolean(false);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableArrayList();
        this.s = kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a("Submit Rating", "Submit Rating", new RatingSampleHalfCardViewModel$submitButtonState$1(0, this, c.class, "onSubmitClicked", "onSubmitClicked()V", 0), new o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, d.f44487a, null, null, null, ThemeColorMode.InstamartLight, AppType.Instamart, null, 106240));
        this.t = new ObservableField("https://media-assets.swiggy.com/android/static-assets/images/sampling_error_illus.png");
        this.u = new ObservableField("Looks like something's gone wrong.\nPlease try again later");
        this.v = new ObservableField("Come back later");
        this.w = new MutableLiveData();
        this.x = new MutableLiveData();
        this.z = "technical_error";
        this.A = "-";
        this.B = new LinkedHashMap();
        this.C = new LinkedHashMap();
        this.F = new LinkedHashMap();
        this.H = new f(a0.f87708a, 16);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object R3(c cVar, ContinuationImpl continuationImpl) {
        RatingSampleHalfCardViewModel$onSubmitSuccess$1 ratingSampleHalfCardViewModel$onSubmitSuccess$1;
        cVar.getClass();
        if (continuationImpl instanceof RatingSampleHalfCardViewModel$onSubmitSuccess$1) {
            ratingSampleHalfCardViewModel$onSubmitSuccess$1 = (RatingSampleHalfCardViewModel$onSubmitSuccess$1) continuationImpl;
            int i2 = ratingSampleHalfCardViewModel$onSubmitSuccess$1.f49958c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ratingSampleHalfCardViewModel$onSubmitSuccess$1.f49958c = i2 - Integer.MIN_VALUE;
            } else {
                ratingSampleHalfCardViewModel$onSubmitSuccess$1 = new RatingSampleHalfCardViewModel$onSubmitSuccess$1(cVar, continuationImpl);
            }
        } else {
            ratingSampleHalfCardViewModel$onSubmitSuccess$1 = new RatingSampleHalfCardViewModel$onSubmitSuccess$1(cVar, continuationImpl);
        }
        Object obj = ratingSampleHalfCardViewModel$onSubmitSuccess$1.f49957a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ratingSampleHalfCardViewModel$onSubmitSuccess$1.f49958c;
        if (i3 == 0) {
            l.b(obj);
            ratingSampleHalfCardViewModel$onSubmitSuccess$1.f49958c = 1;
            if (cVar.T3(ratingSampleHalfCardViewModel$onSubmitSuccess$1) == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        cVar.w.postValue(new in.swiggy.android.commons.utils.l(Boolean.TRUE));
        return Unit.f87273a;
    }

    public static String U3(g gVar) {
        String strA;
        String strB = gVar.b();
        if (strB != null) {
            if (StringsKt.T(strB)) {
                strB = null;
            }
            if (strB != null) {
                return strB;
            }
        }
        s sVarA = gVar.a();
        q qVar = sVarA instanceof q ? (q) sVarA : null;
        if (qVar == null || (strA = qVar.a()) == null) {
            return "-";
        }
        String str = StringsKt.T(strA) ? null : strA;
        return str != null ? str : "-";
    }

    public static void Y3(c cVar, g gVar) {
        cVar.q.f(true);
        cVar.z = "technical_error";
        cVar.A = U3(gVar);
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = cVar.f49963e;
        String str = cVar.z;
        String str2 = (String) cVar.u.b;
        if (str2 == null) {
            str2 = "";
        }
        aVar.getClass();
        str.getClass();
        if (StringsKt.T(str2)) {
            str2 = "-";
        }
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.c(aVar, "sample-rating-error-state-how-were-samples", o0.b(new Pair("error_msg", str2)));
    }

    public static void a4(c cVar, boolean z, int i2) {
        boolean z2 = cVar.o.b;
        if ((i2 & 2) != 0) {
            z = false;
        }
        q0 q0Var = cVar.s;
        q0Var.l(null, in.swiggy.android.dlsutils.state.a.a((in.swiggy.android.dlsutils.state.a) q0Var.getValue(), null, null, z ? v.f44518a : w.f44519a, null, z2 ? in.swiggy.android.dls.compose.superbutton.e.f44492a : d.f44487a, 130939));
    }

    public final void S3() {
        u1 u1Var = this.D;
        if (u1Var != null) {
            p.c(u1Var);
        }
        u1 u1Var2 = this.E;
        if (u1Var2 != null) {
            p.c(u1Var2);
        }
        LinkedHashMap linkedHashMap = this.F;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            p.c((g1) it.next());
        }
        linkedHashMap.clear();
    }

    public final Object T3(ContinuationImpl continuationImpl) {
        RefreshPageType refreshPageType;
        in.swiggy.android.feature.rating.sampling.data.c cVar = this.y;
        if (cVar == null) {
            return Unit.f87273a;
        }
        String str = cVar.f49910a;
        if (str.equals("home")) {
            refreshPageType = RefreshPageType.HOME;
        } else {
            refreshPageType = str.equals("mxn") ? RefreshPageType.MXN : RefreshPageType.NONE;
        }
        Object objEmit = in.swiggy.android.commons.rxjava.e.f31918a.emit(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.rating.sampling.data.a(refreshPageType, cVar.b)), continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objEmit != coroutineSingletons) {
            objEmit = Unit.f87273a;
        }
        return objEmit == coroutineSingletons ? objEmit : Unit.f87273a;
    }

    public final MutableLiveData V3() {
        return this.w;
    }

    public final ObservableBoolean W3() {
        return this.q;
    }

    public final MutableLiveData X3() {
        return this.x;
    }

    public final void Z3() {
        in.swiggy.android.feature.rating.sampling.data.c cVar = this.y;
        String str = cVar != null ? cVar.f49910a : null;
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = this.f49963e;
        aVar.getClass();
        JSONObject jSONObject = new JSONObject();
        if (str == null || StringsKt.T(str)) {
            str = "-";
        }
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.b(aVar, "click-close", a1.o(jSONObject, jSONObject, "source", str), 10);
        S3();
        if (this.G) {
            n.w(ViewModelKt.getViewModelScope(this), this.H, null, new RatingSampleHalfCardViewModel$onCloseClicked$1(this, null), 2);
        } else {
            this.w.setValue(new in.swiggy.android.commons.utils.l(Boolean.TRUE));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Bundle bundle = this.f57508a;
        String string = bundle != null ? bundle.getString("source") : null;
        if (string == null) {
            string = "";
        }
        this.y = new in.swiggy.android.feature.rating.sampling.data.c(string, bundle != null ? bundle.getString("refresh_type") : null);
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar = this.f49963e;
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f39125a;
        JSONObject jSONObject = new JSONObject();
        if (StringsKt.T(string)) {
            string = "-";
        }
        aVar2.p(in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a.a(aVar, "screen-view", a1.o(jSONObject, jSONObject, "source", string), null, 26));
        this.p.f(true);
        this.q.f(false);
        u1 u1Var = this.D;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.D = n.w(ViewModelKt.getViewModelScope(this), this.H, null, new RatingSampleHalfCardViewModel$fetchSamples$1(this, null), 2);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        S3();
    }
}
