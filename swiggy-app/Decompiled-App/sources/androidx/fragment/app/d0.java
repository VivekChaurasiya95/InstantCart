package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends j0 implements androidx.core.content.c, androidx.core.content.d, androidx.core.app.b1, androidx.core.app.d1, ViewModelStoreOwner, androidx.activity.k0, androidx.activity.result.h, androidx.savedstate.h, k1, androidx.core.view.m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f10695e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f10695e = fragmentActivity;
    }

    @Override // androidx.fragment.app.k1
    public final void a(FragmentManager fragmentManager, Fragment fragment) {
        this.f10695e.onAttachFragment(fragment);
    }

    @Override // androidx.core.view.m
    public final void addMenuProvider(androidx.core.view.s sVar) {
        this.f10695e.addMenuProvider(sVar);
    }

    @Override // androidx.core.content.c
    public final void addOnConfigurationChangedListener(androidx.core.util.a aVar) {
        this.f10695e.addOnConfigurationChangedListener(aVar);
    }

    @Override // androidx.core.app.b1
    public final void addOnMultiWindowModeChangedListener(androidx.core.util.a aVar) {
        this.f10695e.addOnMultiWindowModeChangedListener(aVar);
    }

    @Override // androidx.core.app.d1
    public final void addOnPictureInPictureModeChangedListener(androidx.core.util.a aVar) {
        this.f10695e.addOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // androidx.core.content.d
    public final void addOnTrimMemoryListener(androidx.core.util.a aVar) {
        this.f10695e.addOnTrimMemoryListener(aVar);
    }

    @Override // androidx.fragment.app.g0
    public final View b(int i2) {
        return this.f10695e.findViewById(i2);
    }

    @Override // androidx.fragment.app.g0
    public final boolean c() {
        Window window = this.f10695e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // androidx.activity.result.h
    public final androidx.activity.result.g getActivityResultRegistry() {
        return this.f10695e.getActivityResultRegistry();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f10695e.mFragmentLifecycleRegistry;
    }

    @Override // androidx.activity.k0
    public final androidx.activity.i0 getOnBackPressedDispatcher() {
        return this.f10695e.getOnBackPressedDispatcher();
    }

    @Override // androidx.savedstate.h
    public final androidx.savedstate.f getSavedStateRegistry() {
        return this.f10695e.getSavedStateRegistry();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: getViewModelStore */
    public final ViewModelStore get$viewModelStore() {
        return this.f10695e.get$viewModelStore();
    }

    @Override // androidx.core.view.m
    public final void removeMenuProvider(androidx.core.view.s sVar) {
        this.f10695e.removeMenuProvider(sVar);
    }

    @Override // androidx.core.content.c
    public final void removeOnConfigurationChangedListener(androidx.core.util.a aVar) {
        this.f10695e.removeOnConfigurationChangedListener(aVar);
    }

    @Override // androidx.core.app.b1
    public final void removeOnMultiWindowModeChangedListener(androidx.core.util.a aVar) {
        this.f10695e.removeOnMultiWindowModeChangedListener(aVar);
    }

    @Override // androidx.core.app.d1
    public final void removeOnPictureInPictureModeChangedListener(androidx.core.util.a aVar) {
        this.f10695e.removeOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // androidx.core.content.d
    public final void removeOnTrimMemoryListener(androidx.core.util.a aVar) {
        this.f10695e.removeOnTrimMemoryListener(aVar);
    }
}
