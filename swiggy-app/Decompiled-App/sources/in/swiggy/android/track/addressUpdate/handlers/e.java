package in.swiggy.android.track.addressUpdate.handlers;

import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.track.n;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] r = {new MutablePropertyReference1Impl(e.class, "orderId", "getOrderId()Ljava/lang/String;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, e.class, "declineReason", "getDeclineReason()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(e.class, "apiFailureCase", "getApiFailureCase()Lin/swiggy/android/track/addressUpdate/handlers/APIFailureCase;", 0), new MutablePropertyReference1Impl(e.class, "currentAddressId", "getCurrentAddressId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(e.class, "screenName", "getScreenName()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f66194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f66195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f66196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f66197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f66198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f66199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f66200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f66201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f66202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f66203m;
    public final MutableLiveData n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    public e(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2) {
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.f66194d = aVar;
        this.f66195e = kVar;
        this.f66196f = cVar;
        this.f66197g = aVar2;
        this.f66198h = new in.swiggy.android.commonapp.navigator.e(28);
        this.f66199i = new in.swiggy.android.commonapp.navigator.e(28);
        this.f66200j = new in.swiggy.android.commonapp.navigator.e(28);
        this.f66201k = new in.swiggy.android.commonapp.navigator.e(28);
        this.f66202l = new in.swiggy.android.commonapp.navigator.e(28);
        this.f66203m = kVar.getString(n.address_change_generic_subtitle);
        this.n = new MutableLiveData();
        this.o = LazyKt.lazy(new c(this, 0));
        this.p = LazyKt.lazy(new c(this, 1));
        this.q = LazyKt.lazy(new c(this, 2));
    }

    public final String R3() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_address_id", (String) this.f66201k.getValue(this, r[3]));
            failure = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = "{}";
        }
        return (String) failure;
    }

    public final APIFailureCase S3() {
        return (APIFailureCase) this.f66200j.getValue(this, r[2]);
    }

    public final void T3(String str, String str2) {
        k[] kVarArr = r;
        String str3 = (String) this.f66202l.getValue(this, kVarArr[4]);
        if (str3 == null) {
            str3 = "track_v4";
        }
        String str4 = str3;
        String str5 = (String) this.f66198h.getValue(this, kVarArr[0]);
        if (str5 == null) {
            str5 = "-";
        }
        this.f66194d.d(this.f66194d.f(9999, str4, str, str5, str2));
    }
}
