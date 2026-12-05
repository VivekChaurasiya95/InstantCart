package androidx.compose.runtime.saveable;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements f, androidx.savedstate.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f6683a;
    public LifecycleRegistry b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.savedstate.g f6684c;

    public i(g gVar) {
        this.f6683a = gVar;
        Object objD = gVar.d("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objD instanceof Bundle ? (Bundle) objD : null;
        if (bundle != null && this.f6684c == null) {
            androidx.savedstate.g gVar2 = new androidx.savedstate.g(new androidx.savedstate.internal.a(this, new androidx.compose.foundation.relocation.b(this, 19)));
            this.f6684c = gVar2;
            gVar2.a(bundle);
        }
        gVar.a("androidx.savedstate.SavedStateRegistry", new androidx.activity.e(this, 20));
    }

    @Override // androidx.compose.runtime.saveable.f
    public final e a(String str, Function0 function0) {
        return this.f6683a.a(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.f
    public final Map c() {
        return this.f6683a.c();
    }

    @Override // androidx.compose.runtime.saveable.f
    public final boolean canBeSaved(Object obj) {
        return this.f6683a.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.f
    public final Object d(String str) {
        return this.f6683a.d(str);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        LifecycleRegistry lifecycleRegistry = this.b;
        if (lifecycleRegistry != null) {
            return lifecycleRegistry;
        }
        LifecycleRegistry lifecycleRegistryCreateUnsafe = LifecycleRegistry.INSTANCE.createUnsafe(this);
        this.b = lifecycleRegistryCreateUnsafe;
        return lifecycleRegistryCreateUnsafe;
    }

    @Override // androidx.savedstate.h
    public final androidx.savedstate.f getSavedStateRegistry() {
        androidx.savedstate.g gVar = this.f6684c;
        if (gVar == null) {
            androidx.savedstate.g gVar2 = new androidx.savedstate.g(new androidx.savedstate.internal.a(this, new androidx.compose.foundation.relocation.b(this, 19)));
            this.f6684c = gVar2;
            gVar2.a(null);
            gVar = gVar2;
        }
        return gVar.b;
    }
}
