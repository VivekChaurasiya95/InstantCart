package in.swiggy.android.locationhalfcard;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.mndutils.interfaces.u;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f55516e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f55517a;
    public final in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LifecycleOwner f55518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.utils.f f55519d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(k.class, "callback", "getCallback()Lin/swiggy/android/mndutils/interfaces/ILocationHalfCardCallback;", 0);
        q.f87457a.getClass();
        f55516e = new kotlin.reflect.k[]{propertyReference1Impl};
    }

    public k(a aVar, in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a aVar2, LifecycleOwner lifecycleOwner, LocationAddressHalfFragment locationAddressHalfFragment) {
        aVar.getClass();
        aVar2.getClass();
        lifecycleOwner.getClass();
        this.f55517a = aVar;
        this.b = aVar2;
        this.f55518c = lifecycleOwner;
        this.f55519d = new in.swiggy.android.mvvm.utils.f(locationAddressHalfFragment, u.class);
    }

    public final void a(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe(this.f55518c, new m(new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 26)));
    }
}
