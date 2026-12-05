package in.swiggy.android.discovery.services;

import androidx.lifecycle.MutableLiveData;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f42381a;
    public final MutableLiveData b;

    public b() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f42381a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public final void a(String str, HashMap map) {
        this.f42381a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.interfaces.b(str, map)));
    }
}
