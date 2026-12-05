package in.swiggy.android.mvvm.viewmodels;

import androidx.lifecycle.MutableLiveData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f58222j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f58223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.fragments.locationgps.a f58225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.fragments.locationgps.a f58226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f58227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f58228i;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(u.class, "dataHolder", "getDataHolder()Lin/swiggy/android/mndutils/locationhalfcard/LocationGPSFragmentDataHolder;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        f58222j = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    public u(in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.f58223d = aVar;
        this.f58224e = new in.swiggy.android.commonapp.navigator.d(28);
        this.f58227h = new MutableLiveData(Boolean.FALSE);
        this.f58228i = LazyKt.lazy(new t(this, 1));
    }

    public final in.swiggy.android.commons.utils.a R3() {
        return this.f58223d;
    }

    public final MutableLiveData S3() {
        return this.f58227h;
    }

    public final void T3(Function0 function0, Function0 function1) {
        this.f58225f = (in.swiggy.android.fragments.locationgps.a) function0;
        this.f58226g = (in.swiggy.android.fragments.locationgps.a) function1;
    }
}
