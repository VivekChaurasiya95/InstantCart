package in.swiggy.android.fragmentservices.impl;

import android.location.LocationManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f51554a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f51555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f51556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f51557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f51558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f51559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f51560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference f51561i;

    public e(Fragment fragment, in.swiggy.koordinates.compass.core.b bVar, LocationManager locationManager, in.swiggy.android.analytics.interfaces.a aVar) {
        fragment.getClass();
        bVar.getClass();
        locationManager.getClass();
        aVar.getClass();
        this.f51554a = bVar;
        this.b = aVar;
        this.f51555c = new WeakReference(fragment);
        this.f51557e = new in.swiggy.android.feature.featureFlags.v2.constants.d(4);
        this.f51559g = "LocationComponentService";
    }

    public final void a(boolean z) {
        if (!z) {
            this.f51557e.invoke();
            return;
        }
        u1 u1Var = this.f51556d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        Fragment fragment = (Fragment) this.f51555c.get();
        if (fragment == null) {
            return;
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f51556d = n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new LocationComponentService$continueWithGpsRequest$1(this, null), 2);
    }

    public final void b(in.swiggy.android.permission.e eVar, in.swiggy.android.permission.gps.d dVar, BusinessLine businessLine) {
        WeakReference weakReference;
        in.swiggy.android.permission.e eVar2;
        MutableLiveData mutableLiveDataD;
        eVar.getClass();
        dVar.getClass();
        businessLine.getClass();
        this.f51560h = new WeakReference(eVar);
        this.f51561i = new WeakReference(dVar);
        Fragment fragment = (Fragment) this.f51555c.get();
        if (fragment == null || (weakReference = this.f51560h) == null || (eVar2 = (in.swiggy.android.permission.e) weakReference.get()) == null || (mutableLiveDataD = eVar2.d()) == null) {
            return;
        }
        mutableLiveDataD.observe(fragment, new in.swiggy.android.activities.l(29, new in.swiggy.android.dls.span.d(17, this, businessLine)));
    }
}
