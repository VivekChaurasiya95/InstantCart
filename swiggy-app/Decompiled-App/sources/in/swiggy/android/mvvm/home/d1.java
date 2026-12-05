package in.swiggy.android.mvvm.home;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f57564a;
    public final kotlinx.coroutines.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.z f57565c;

    public d1(MutableLiveData mutableLiveData, kotlinx.coroutines.d0 d0Var) {
        kotlinx.coroutines.z zVarZ2 = in.swiggy.android.commons.utils.f.b().Z2();
        mutableLiveData.getClass();
        d0Var.getClass();
        zVarZ2.getClass();
        this.f57564a = mutableLiveData;
        this.b = d0Var;
        this.f57565c = zVarZ2;
    }

    public final void a(c1 c1Var) {
        c1Var.getClass();
        kotlinx.coroutines.n.w(this.b, this.f57565c, null, new HomeActivityEventHandler$emit$1(this, c1Var, null), 2);
    }
}
