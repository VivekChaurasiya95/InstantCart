package in.swiggy.matchhours.domain;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.feature.collection.c0;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.matchhours_kit.domain.a f85131a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f85132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c0 f85133d;

    public d(in.swiggy.matchhours.viewmodel.b bVar) {
        bVar.getClass();
        this.f85131a = bVar;
        MutableLiveData mutableLiveData = new MutableLiveData(null);
        this.b = mutableLiveData;
        this.f85132c = mutableLiveData;
    }

    public final MutableLiveData a() {
        return this.f85132c;
    }
}
