package in.swiggy.android.repositories.saveablecontexts;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartStorageMigrationConstants;

/* JADX INFO: loaded from: classes.dex */
public final class c extends in.swiggy.android.swiggylocation.persistable.a implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f62830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f62831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f62833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, IFeatureFlags iFeatureFlags, boolean z, boolean z2) {
        super(context);
        context.getClass();
        iFeatureFlags.getClass();
        this.f62830c = j.O(iFeatureFlags.getValue(CartStorageMigrationConstants.CART_STORAGE_MIGRATION_ENABLED), false);
        this.f62831d = z2 ? context.getSharedPreferences("dineout_cart_pref", 0) : z ? context.getSharedPreferences("gifting_cart_pref", 0) : context.getSharedPreferences("cart_prefs", 0);
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final String a() {
        return "PersistanceContextService";
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final Object b() {
        return this.f62833f;
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final String c() {
        String str = this.f62832e;
        return str == null ? "" : str;
    }

    public final Object h(Class cls, String str) {
        this.f62832e = str;
        Object objE = null;
        boolean z = this.f62830c;
        if (z) {
            String str2 = "";
            try {
                SharedPreferences sharedPreferences = this.f62831d;
                sharedPreferences.getClass();
                String string = sharedPreferences.getString(d(), "");
                if (string != null) {
                    str2 = string;
                }
                objE = in.swiggy.android.tejas.commons.utils.a.a().a(str2, cls);
            } catch (Exception | IncompatibleClassChangeError unused) {
            }
        }
        if (objE == null && (objE = e(cls)) != null && z) {
            i(objE, str);
            g();
        }
        return objE;
    }

    public final void i(Object obj, String str) {
        this.f62832e = str;
        this.f62833f = obj;
        if (this.f62830c) {
            x.E(new in.swiggy.android.analytics.appsflyer.j(this, d(), this.f62833f), io.reactivex.schedulers.f.f86927c);
        } else {
            f();
        }
    }

    public final void j(String str) {
        this.f62832e = str;
        x.E(new com.airbnb.lottie.e(11, this, d()), io.reactivex.schedulers.f.f86927c);
        g();
    }
}
