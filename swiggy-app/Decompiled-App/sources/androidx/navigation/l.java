package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, androidx.savedstate.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.font.a f11049a;
    public a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f11050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lifecycle.State f11051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f11052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f11054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.navigation.internal.c f11055h = new androidx.navigation.internal.c(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f11056i = LazyKt.lazy(new androidx.compose.foundation.relocation.b(this, 13));

    public l(androidx.compose.ui.text.font.a aVar, a0 a0Var, Bundle bundle, Lifecycle.State state, r rVar, String str, Bundle bundle2) {
        this.f11049a = aVar;
        this.b = a0Var;
        this.f11050c = bundle;
        this.f11051d = state;
        this.f11052e = rVar;
        this.f11053f = str;
        this.f11054g = bundle2;
    }

    public final void a(Lifecycle.State state) {
        state.getClass();
        androidx.navigation.internal.c cVar = this.f11055h;
        cVar.getClass();
        cVar.f11011l = state;
        cVar.b();
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof l)) {
            l lVar = (l) obj;
            Bundle bundle = lVar.f11050c;
            if (Intrinsics.e(this.f11053f, lVar.f11053f) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f11055h.f11010k, lVar.f11055h.f11010k) && Intrinsics.e(getSavedStateRegistry(), lVar.getSavedStateRegistry())) {
                Bundle bundle2 = this.f11050c;
                if (Intrinsics.e(bundle2, bundle)) {
                    return true;
                }
                if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!Intrinsics.e(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        androidx.navigation.internal.c cVar = this.f11055h;
        cVar.getClass();
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(null, 1, null);
        CreationExtras.Key<androidx.savedstate.h> key = SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
        l lVar = cVar.f11001a;
        mutableCreationExtras.set(key, lVar);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, lVar);
        Bundle bundleA = cVar.a();
        if (bundleA != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, bundleA);
        }
        androidx.compose.ui.text.font.a aVar = this.f11049a;
        if (aVar != null) {
            Context applicationContext = aVar.f8412a.getApplicationContext();
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        } else {
            application = null;
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application2);
        }
        return mutableCreationExtras;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return this.f11055h.f11012m;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f11055h.f11010k;
    }

    @Override // androidx.savedstate.h
    public final androidx.savedstate.f getSavedStateRegistry() {
        return this.f11055h.f11007h.b;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: getViewModelStore */
    public final ViewModelStore get$viewModelStore() {
        androidx.navigation.internal.c cVar = this.f11055h;
        if (!cVar.f11008i) {
            defpackage.e.f("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (cVar.f11010k.getState() == Lifecycle.State.DESTROYED) {
            defpackage.e.f("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        r rVar = cVar.f11004e;
        if (rVar == null) {
            defpackage.e.f("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
            return null;
        }
        String str = cVar.f11005f;
        str.getClass();
        LinkedHashMap linkedHashMap = rVar.f11087a;
        ViewModelStore viewModelStore = (ViewModelStore) linkedHashMap.get(str);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        linkedHashMap.put(str, viewModelStore2);
        return viewModelStore2;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.b.hashCode() + (this.f11053f.hashCode() * 31);
        Bundle bundle = this.f11050c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i2 = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i2 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return getSavedStateRegistry().hashCode() + ((this.f11055h.f11010k.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return this.f11055h.toString();
    }
}
