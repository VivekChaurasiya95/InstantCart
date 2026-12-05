package in.swiggy.android.splashcommon.navigator;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.nux.login.b;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.fragmentservices.a f64537a;

    public a(in.swiggy.android.splashcommon.service.a aVar) {
        this.f64537a = aVar;
    }

    public final void a(LifecycleOwner lifecycleOwner, MutableLiveData mutableLiveData) {
        lifecycleOwner.getClass();
        mutableLiveData.getClass();
        mutableLiveData.observe(lifecycleOwner, new m(new b(this, 23)));
    }
}
