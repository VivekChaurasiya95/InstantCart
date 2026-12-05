package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements HasDefaultViewModelProviderFactory, androidx.savedstate.h, ViewModelStoreOwner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f10828a;
    public final ViewModelStore b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f10829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewModelProvider.Factory f10830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LifecycleRegistry f10831e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.savedstate.g f10832f = null;

    public y1(Fragment fragment, ViewModelStore viewModelStore, p pVar) {
        this.f10828a = fragment;
        this.b = viewModelStore;
        this.f10829c = pVar;
    }

    public final void a(Lifecycle.Event event) {
        this.f10831e.handleLifecycleEvent(event);
    }

    public final void b() {
        if (this.f10831e == null) {
            this.f10831e = new LifecycleRegistry(this);
            androidx.savedstate.internal.a aVar = new androidx.savedstate.internal.a(this, new androidx.compose.foundation.relocation.b(this, 19));
            this.f10832f = new androidx.savedstate.g(aVar);
            aVar.a();
            this.f10829c.run();
        }
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f10828a;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, fragment);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        if (fragment.getArguments() != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, fragment.getArguments());
        }
        return mutableCreationExtras;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.f10828a;
        ViewModelProvider.Factory defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.f10830d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f10830d == null) {
            Context applicationContext = fragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f10830d = new SavedStateViewModelFactory(application, fragment, fragment.getArguments());
        }
        return this.f10830d;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        b();
        return this.f10831e;
    }

    @Override // androidx.savedstate.h
    public final androidx.savedstate.f getSavedStateRegistry() {
        b();
        return this.f10832f.b;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: getViewModelStore */
    public final ViewModelStore get$viewModelStore() {
        b();
        return this.b;
    }
}
