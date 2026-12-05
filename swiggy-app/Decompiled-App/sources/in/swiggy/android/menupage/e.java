package in.swiggy.android.menupage;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IFeatureFlags f56232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f56233e = new MutableLiveData(Boolean.FALSE);

    public final MutableLiveData R3() {
        return this.f56233e;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
    }
}
