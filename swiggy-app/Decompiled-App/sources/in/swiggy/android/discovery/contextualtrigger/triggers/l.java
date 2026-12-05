package in.swiggy.android.discovery.contextualtrigger.triggers;

import androidx.lifecycle.MutableLiveData;
import java.util.HashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f41755a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f41756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f41757d;

    public l() {
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.f41755a = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(new HashSet());
        this.b = mutableLiveData2;
        this.f41756c = mutableLiveData2;
        this.f41757d = mutableLiveData;
    }

    public final MutableLiveData a() {
        return this.f41757d;
    }

    public final MutableLiveData b() {
        return this.f41756c;
    }

    public final void c(boolean z) {
        this.f41755a.postValue(Boolean.valueOf(z));
    }

    public final void d(HashSet hashSet) {
        this.b.postValue(hashSet);
    }
}
