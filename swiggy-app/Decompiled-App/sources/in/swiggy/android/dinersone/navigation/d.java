package in.swiggy.android.dinersone.navigation;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import defpackage.e;
import in.swiggy.android.commons.utils.m;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.services.a f41566a;
    public final in.swiggy.android.navigation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LifecycleOwner f41567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FragmentActivity f41568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.discovery.services.d f41569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f41570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f41571g;

    public d(in.swiggy.android.analytics.gtm.b bVar, in.swiggy.android.discovery.services.a aVar, in.swiggy.android.deeplink.c cVar, in.swiggy.android.navigation.a aVar2) {
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.f41566a = aVar;
        this.b = aVar2;
    }

    public final void a(LiveData liveData) {
        liveData.getClass();
        LifecycleOwner lifecycleOwner = this.f41567c;
        if (lifecycleOwner != null) {
            liveData.observe(lifecycleOwner, new m(new c(this, 1)));
        } else {
            e.f("setup() must be called before listenToClickActionNavigator()");
        }
    }

    public final void b() {
        MutableLiveData mutableLiveData;
        in.swiggy.android.discovery.services.d dVar = this.f41569e;
        if (dVar == null || (mutableLiveData = dVar.b) == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.f41567c;
        if (lifecycleOwner != null) {
            mutableLiveData.observe(lifecycleOwner, new m(new c(this, 0)));
        } else {
            e.f("setup() must be called before listenToDineoutEventHandler()");
        }
    }
}
