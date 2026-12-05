package in.swiggy.android.fragments.scenesOnboarding;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import coil3.network.g;
import com.facebook.appevents.internal.e;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.mxn.grid.helpers.f;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c {
    public boolean A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final f D;
    public final Lazy E;
    public u1 F;
    public boolean G;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dinersone.viewmodel.scenes.a f51525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f51526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f51527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f51528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f51529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.doutils.viewmodels.a f51530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f51531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f51532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f51533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f51534m;
    public in.swiggy.android.repositories.interfaces.a n;
    public dagger.a o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final ObservableArrayList w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public boolean z;

    public d(in.swiggy.android.dinersone.viewmodel.scenes.a aVar, String str) {
        str.getClass();
        this.f51525d = aVar;
        this.f51526e = str;
        this.f51527f = new ArrayList();
        this.f51528g = new HashMap();
        this.f51529h = new ObservableField();
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.p = mutableLiveData;
        this.q = mutableLiveData;
        this.r = new MutableLiveData(bool);
        this.s = new ObservableBoolean(false);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.w = observableArrayList;
        this.x = new ObservableField();
        this.y = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(false);
        this.D = new f(observableArrayList, str, null, null, 28);
        this.E = LazyKt.lazy(new c(this, 0));
    }

    public final void R3(Object obj, String str) {
        str.getClass();
        if (this.A) {
            return;
        }
        HashMap mapE = p0.e(new Pair("status", obj));
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.f(str, (Map) mapE, false));
        this.A = true;
    }

    public final in.swiggy.android.doutils.viewmodels.a S3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.f51530i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final LiveData T3() {
        return this.q;
    }

    public final ObservableBoolean U3() {
        return this.y;
    }

    public final void V3(in.swiggy.android.tejas.h hVar, Map map, Function0 function0) {
        hVar.getClass();
        l lVar = (l) hVar.c();
        boolean zIsEmpty = lVar.i().isEmpty();
        ObservableBoolean observableBoolean = this.s;
        if (!zIsEmpty && !Intrinsics.e(((l) hVar.c()).k(), Boolean.TRUE)) {
            this.t.f(false);
            observableBoolean.f(true);
            function0.invoke();
            return;
        }
        dagger.a aVar = this.f51533l;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        e.P((SharedPreferences) obj, "LAST_SAVED_ONBOARDING_TIMESTAMP", Long.valueOf(System.currentTimeMillis()));
        observableBoolean.f(false);
        map.put("httpStatusCode", String.valueOf(hVar.b()));
        map.put("dataCount", String.valueOf(lVar.i().size()));
        this.p.setValue(Boolean.TRUE);
    }

    public final void W3(ApiSource apiSource) {
        if (this.z) {
            return;
        }
        this.z = true;
        ObservableBoolean observableBoolean = this.u;
        observableBoolean.f(true);
        this.t.f(false);
        this.s.f(false);
        u1 u1Var = this.F;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.f51525d.getClass();
        if (g.f13721a == null) {
            this.F = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ScenesOnboardingDialogViewModel$makeApiCall$$inlined$ioScope$1(null, this, apiSource), 2);
            return;
        }
        this.z = false;
        observableBoolean.f(false);
        in.swiggy.android.tejas.f fVar = g.f13721a;
        fVar.getClass();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            V3((in.swiggy.android.tejas.h) fVar, p0.i(new Pair("screen_name", "scenes_onboarding")), new in.swiggy.android.feature.collection.compose.b(14, this, fVar, apiSource));
        } else {
            this.p.setValue(Boolean.TRUE);
        }
        R3("success", this.f51526e);
    }

    public final void X3() {
        this.r.setValue(Boolean.TRUE);
    }

    public final void Y3(in.swiggy.android.tejas.h hVar) {
        ObservableBoolean observableBoolean;
        hVar.getClass();
        l lVar = (l) hVar.c();
        in.swiggy.android.analytics.interfaces.a aVar = this.f51534m;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        aVar.h(this.f51526e);
        ObservableArrayList observableArrayList = this.w;
        observableArrayList.clear();
        ObservableBoolean observableBoolean2 = this.v;
        observableBoolean2.f(true);
        observableBoolean2.b();
        int i2 = 0;
        for (Object obj : lVar.i()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            dagger.a aVar2 = this.f51531j;
            if (aVar2 == null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            Object objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj2, i2, listingCardEntity, observableArrayList, null, BusinessLine.Events, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            if (objB == null) {
                dagger.a aVar3 = this.f51532k;
                if (aVar3 == null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                objB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj3, i2, listingCardEntity, null, null, null, null, 60);
            }
            if (objB instanceof in.swiggy.android.widget_item_floating_progress_button.b) {
                this.f51529h.f(objB);
                this.B.f(true);
                this.C.f(true);
            } else if (objB != null && !(objB instanceof in.swiggy.android.widget.commons.cardheader.h)) {
                observableArrayList.add(objB);
                observableBoolean2.f(true);
                observableBoolean2.b();
            }
            if (objB instanceof in.swiggy.android.widget.multisizemxn.d) {
                ((in.swiggy.android.widget.multisizemxn.d) objB).F.f(0);
            }
            if (objB instanceof in.swiggy.android.widget.commons.cardheader.h) {
                ((in.swiggy.android.widget.commons.cardheader.h) objB).f69562f = 0;
                ObservableField observableField = this.x;
                observableField.f(objB);
                this.y.f(true);
                Object obj4 = observableField.b;
                in.swiggy.android.widget.commons.cardheader.h hVar2 = (in.swiggy.android.widget.commons.cardheader.h) obj4;
                if (hVar2 != null) {
                    hVar2.f69562f = 0;
                }
                in.swiggy.android.widget.commons.cardheader.h hVar3 = (in.swiggy.android.widget.commons.cardheader.h) obj4;
                if (hVar3 != null && (observableBoolean = hVar3.f69568l) != null) {
                    observableBoolean.f(true);
                }
            }
            i2 = i3;
        }
        this.s.f(true);
        this.u.f(false);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.g("-", this.f51526e));
        W3(null);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void l2(String str, String str2, boolean z) {
        str.getClass();
        Boolean boolValueOf = Boolean.valueOf(z);
        HashMap map = this.f51528g;
        map.put(str, boolValueOf);
        int i2 = 0;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i2++;
                }
            }
        }
        in.swiggy.android.widget_item_floating_progress_button.b bVar = (in.swiggy.android.widget_item_floating_progress_button.b) this.f51529h.b;
        if (bVar != null) {
            bVar.f79378d.f(i2);
        }
        String str3 = "";
        try {
            String queryParameter = Uri.parse(str2).getQueryParameter("interest_tag");
            if (queryParameter != null) {
                str3 = queryParameter;
            }
        } catch (Exception e2) {
            w.h("SCENES_ONBOARDING", e2.getMessage());
        }
        ArrayList arrayList = this.f51527f;
        if (!z || str3.length() == 0) {
            arrayList.remove(str3);
        } else {
            arrayList.add(str3);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.D.l();
        u1 u1Var = this.F;
        if (u1Var != null) {
            p.c(u1Var);
        }
    }
}
