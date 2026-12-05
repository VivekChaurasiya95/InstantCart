package in.swiggy.android.referral;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import dagger.android.support.DaggerAppCompatActivity;
import in.juspay.hypersdk.core.Constants;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.disposables.a f62618a = new io.reactivex.disposables.a();
    public Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f62619c;

    public final void a(DaggerAppCompatActivity daggerAppCompatActivity, SharedPreferences sharedPreferences, in.swiggy.android.permission.b bVar, Function2 function2) {
        sharedPreferences.getClass();
        bVar.getClass();
        this.b = function2;
        this.f62619c = sharedPreferences;
        if (bVar.a()) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new ReferralContactPermissionHandlerImpl$readPhoneContacts$1(daggerAppCompatActivity, this, null), 3);
            return;
        }
        SharedPreferences sharedPreferences2 = this.f62619c;
        if (sharedPreferences2 == null) {
            Intrinsics.l(Constants.KEY_ORIGIN_SHARED_PREF);
            throw null;
        }
        boolean z = sharedPreferences2.getBoolean("contact_denied_once", false);
        Function2 function3 = this.b;
        if (z) {
            if (function3 != null) {
                function3.invoke(ContactPermissionState.DENIED, null);
                return;
            } else {
                Intrinsics.l("phoneNoListenableCallback");
                throw null;
            }
        }
        if (function3 != null) {
            function3.invoke(ContactPermissionState.NOT_REQUESTED, null);
        } else {
            Intrinsics.l("phoneNoListenableCallback");
            throw null;
        }
    }

    public final void b() {
        this.f62618a.e();
    }

    public final void c(AppCompatActivity appCompatActivity, in.swiggy.android.permission.d dVar) {
        dVar.getClass();
        boolean zY = androidx.core.app.d.y(appCompatActivity, "android.permission.READ_CONTACTS");
        k kVar = new k(0, this, appCompatActivity);
        in.swiggy.address.v5.ui.map.j jVar = new in.swiggy.address.v5.ui.map.j(this, appCompatActivity, zY, 9);
        dVar.h();
        MutableLiveData mutableLiveData = dVar.f62156f;
        mutableLiveData.removeObservers(appCompatActivity);
        dVar.f62154d.invoke();
        mutableLiveData.observe(appCompatActivity, new in.swiggy.android.imOverlay.ui.c(8, new n(kVar, jVar)));
    }
}
