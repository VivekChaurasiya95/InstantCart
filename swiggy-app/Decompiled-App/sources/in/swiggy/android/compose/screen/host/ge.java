package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ge implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ javax.inject.a f34983a;

    public ge(javax.inject.a aVar) {
        this.f34983a = aVar;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class cls) {
        cls.getClass();
        Object obj = this.f34983a.get();
        obj.getClass();
        return (ViewModel) obj;
    }
}
