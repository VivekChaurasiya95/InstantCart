package in.swiggy.android.dodigitalmenu.lda;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dodigitalmenu.usecase.l;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.usecase.d f45918a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f45919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f45920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f45921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f45922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f45923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f45924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f45925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f45926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f45927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f45928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f45929m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final j0 q;
    public final j0 r;
    public Boolean s;
    public RestaurantMenuConfig t;
    public String u;
    public String v;
    public int w;
    public boolean x;

    public d(in.swiggy.android.dodigitalmenu.usecase.d dVar, l lVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f45918a = dVar;
        this.b = lVar;
        this.f45919c = aVar;
        this.f45920d = aVar2;
        this.f45921e = new ObservableField("");
        this.f45922f = new ObservableField("");
        this.f45923g = new ObservableField("");
        this.f45924h = new ObservableField("");
        this.f45925i = new ObservableField();
        this.f45926j = new ObservableField();
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.f45927k = mutableLiveData;
        this.f45928l = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.f45929m = mutableLiveData2;
        this.n = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.o = mutableLiveData3;
        this.p = mutableLiveData3;
        j0 j0VarB = k.b(0, 1, null, 5);
        this.q = j0VarB;
        this.r = j0VarB;
        this.u = "";
        this.v = "";
    }

    public final boolean a(boolean z) {
        MutableLiveData mutableLiveData = this.f45927k;
        if (!Intrinsics.e(mutableLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        this.x = true;
        this.s = Boolean.valueOf(z);
        this.q.a(Boolean.valueOf(z));
        mutableLiveData.setValue(Boolean.FALSE);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        LegalDrinkingAgeConsentViewModel$claimSession$1 legalDrinkingAgeConsentViewModel$claimSession$1;
        if (continuationImpl instanceof LegalDrinkingAgeConsentViewModel$claimSession$1) {
            legalDrinkingAgeConsentViewModel$claimSession$1 = (LegalDrinkingAgeConsentViewModel$claimSession$1) continuationImpl;
            int i2 = legalDrinkingAgeConsentViewModel$claimSession$1.f45911c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                legalDrinkingAgeConsentViewModel$claimSession$1.f45911c = i2 - Integer.MIN_VALUE;
            } else {
                legalDrinkingAgeConsentViewModel$claimSession$1 = new LegalDrinkingAgeConsentViewModel$claimSession$1(this, continuationImpl);
            }
        } else {
            legalDrinkingAgeConsentViewModel$claimSession$1 = new LegalDrinkingAgeConsentViewModel$claimSession$1(this, continuationImpl);
        }
        Object objM = legalDrinkingAgeConsentViewModel$claimSession$1.f45910a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = legalDrinkingAgeConsentViewModel$claimSession$1.f45911c;
        if (i3 == 0) {
            kotlin.l.b(objM);
            f fVar = (f) this.f45919c;
            if (!fVar.T()) {
                return null;
            }
            String strT = fVar.t();
            if (strT == null) {
                strT = "";
            }
            g gVarN = i.n(this.f45918a.a(str, strT), in.swiggy.android.commons.utils.f.b().R0());
            legalDrinkingAgeConsentViewModel$claimSession$1.f45911c = 1;
            objM = i.m(gVarN, legalDrinkingAgeConsentViewModel$claimSession$1);
            if (objM == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objM);
        }
        Result result = (Result) objM;
        if (result == null) {
            return null;
        }
        Object obj = result.f87264a;
        Throwable thA = Result.a(obj);
        if (thA != null) {
            w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, thA);
        }
        return (in.swiggy.android.dodigitalmenu.model.response.i) (obj instanceof Result.Failure ? null : obj);
    }

    public final MutableLiveData c() {
        return this.n;
    }

    public final MutableLiveData d() {
        return this.f45928l;
    }

    public final in.swiggy.android.analytics.gtm.c e(String str) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("table_id", this.v);
            jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.u);
            jSONObject.put("is_v2_config", "true");
            jSONObject.put("lda_age_threshold", this.w);
            string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
        } catch (Exception e2) {
            w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, e2);
            string = "";
        }
        return this.f45920d.q("DO-QR-AgeConsent", str, "-", "0", string);
    }
}
