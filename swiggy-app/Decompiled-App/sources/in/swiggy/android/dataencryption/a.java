package in.swiggy.android.dataencryption;

import com.payu.threedsbase.constants.APIConstants;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f41377a;

    public a(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f41377a = bVar;
    }

    public final void a(Action action, Exception exc) {
        action.getClass();
        this.f41377a.a("user_data_encryption", p0.i(new Pair("error_message", exc.toString()), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, action.getKey()), new Pair("error_type", "data_corruption")));
    }

    public final void b(Action action, Exception exc) {
        action.getClass();
        this.f41377a.a("user_data_encryption", p0.i(new Pair("error_message", exc.toString()), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, action.getKey())));
    }

    public final void c(Action action, Exception exc) {
        action.getClass();
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, action.getKey());
        Pair pair2 = new Pair("success", Boolean.FALSE);
        String strF = q.a(exc.getClass()).f();
        if (strF == null) {
            strF = "Unknown";
        }
        this.f41377a.a("user_data_key_recovery", p0.i(pair, pair2, new Pair("result_exception", strF), new Pair("phase", APIConstants.PAYMENT_API_RESULT)));
    }

    public final void d(Action action) {
        action.getClass();
        this.f41377a.a("user_data_key_recovery", p0.i(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, action.getKey()), new Pair("success", Boolean.TRUE), new Pair("phase", APIConstants.PAYMENT_API_RESULT)));
    }
}
