package in.swiggy.android.print;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f62347a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f62348c;

    public x() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f62347a = mutableLiveData;
        this.b = mutableLiveData;
    }

    public final void J3() {
        u1 u1Var = this.f62348c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new UploadProgressTracker$reset$1(this, null), 3);
    }

    public final void K3() {
        u1 u1Var = this.f62348c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new UploadProgressTracker$setComplete$1(this, null), 3);
    }

    public final void L3() {
        u1 u1Var = this.f62348c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new UploadProgressTracker$setFailed$1(this, null), 3);
    }

    public final void M3(int i2) {
        u1 u1Var = this.f62348c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f62348c = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new UploadProgressTracker$updateProgress$1(this, i2, null), 3);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        u1 u1Var = this.f62348c;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }
}
