package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandleSupport;

/* JADX INFO: loaded from: classes.dex */
public final class s extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f10785a;

    public s(Fragment fragment) {
        this.f10785a = fragment;
    }

    @Override // androidx.fragment.app.y
    public final void a() {
        Fragment fragment = this.f10785a;
        fragment.mSavedStateRegistryController.f11930a.a();
        SavedStateHandleSupport.enableSavedStateHandles(fragment);
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.mSavedStateRegistryController.a(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
