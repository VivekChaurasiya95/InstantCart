package in.swiggy.android.mvvm.utils;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ javax.inject.a f57959a;

    public i(javax.inject.a aVar) {
        this.f57959a = aVar;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class cls) {
        cls.getClass();
        ViewModel viewModel = (ViewModel) this.f57959a.get();
        viewModel.getClass();
        return viewModel;
    }
}
