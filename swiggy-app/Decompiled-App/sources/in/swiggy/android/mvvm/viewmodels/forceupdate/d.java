package in.swiggy.android.mvvm.viewmodels.forceupdate;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.appUpdate.e;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f58120a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f58121c;

    public d(dagger.a aVar) {
        aVar.getClass();
        this.f58120a = aVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.b = mutableLiveData;
        this.f58121c = mutableLiveData;
    }

    public final void J3() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ForceUpdateViewModel$checkForUpdate$1(this, null), 3);
        ((e) this.f58120a.get()).b();
    }

    public final MutableLiveData K3() {
        return this.f58121c;
    }
}
