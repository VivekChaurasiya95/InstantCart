package in.swiggy.android.dish.impl;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dishkit.x;
import in.swiggy.android.dishkit.y;
import in.swiggy.android.dishkit.z;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43728a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f43729c;

    public c() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.b = mutableLiveData;
        this.f43729c = mutableLiveData;
    }

    public final void a() {
        this.b.setValue(new l(x.f43899a));
    }

    public final void b() {
        this.b.setValue(new l(y.f43900a));
    }

    public final void c() {
        this.b.setValue(new l(z.f43901a));
    }
}
