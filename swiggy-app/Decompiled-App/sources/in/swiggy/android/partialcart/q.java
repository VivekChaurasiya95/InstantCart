package in.swiggy.android.partialcart;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f61699a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f61700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f61701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f61702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f61703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f61704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f61705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f61706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f61707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f61708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f61709l;

    public q(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, d0 d0Var, Function0 function0, Function0 function1) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        d0Var.getClass();
        this.f61699a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f61700c = d0Var;
        this.f61701d = function0;
        this.f61702e = function1;
        this.f61703f = new ObservableBoolean(false);
        this.f61704g = new ObservableField("");
        this.f61705h = new ObservableBoolean(false);
        this.f61706i = new ObservableField("");
    }

    public final void a() {
        if (((Boolean) this.f61702e.invoke()).booleanValue() && ((Boolean) this.f61701d.invoke()).booleanValue()) {
            this.f61707j = true;
            this.f61708k = false;
        }
    }

    public final int b() {
        Integer num = 0;
        return Integer.valueOf(this.f61699a.getInt("aip_discount_lottie_shown_count", num.intValue())).intValue();
    }

    public final void c() {
        u1 u1Var = this.f61709l;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f61709l = null;
        this.f61703f.f(false);
        this.f61704g.f("");
        this.f61705h.f(false);
        this.f61706i.f("");
    }
}
