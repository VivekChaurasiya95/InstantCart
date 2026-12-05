package in.swiggy.android.services.devicedetails;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f64374a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f64375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f64376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64378f;

    public b(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2, String str) {
        sharedPreferences.getClass();
        aVar.getClass();
        bVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.f64374a = sharedPreferences;
        this.b = aVar;
        this.f64375c = bVar;
        this.f64376d = cVar;
        this.f64377e = aVar2;
        this.f64378f = str;
    }

    public final void a(Context context, LifecycleCoroutineScope lifecycleCoroutineScope) {
        lifecycleCoroutineScope.getClass();
        n.w(lifecycleCoroutineScope, o0.f88175a, null, new DeviceDetailsCreator$createDeviceDetailsEvent$1(this, context, null), 2);
    }
}
