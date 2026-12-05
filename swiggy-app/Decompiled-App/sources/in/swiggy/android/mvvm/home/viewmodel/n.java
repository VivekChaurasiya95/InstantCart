package in.swiggy.android.mvvm.home.viewmodel;

import androidx.lifecycle.ViewModelKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57852a;

    public n(w wVar) {
        this.f57852a = wVar;
    }

    public final void a(in.swiggy.android.feature.logout.a aVar) {
        w wVar = this.f57852a;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar), null, null, new HomeActivityViewModel$subscribeToCredEligibilityCallService$1(wVar, null), 3);
    }
}
