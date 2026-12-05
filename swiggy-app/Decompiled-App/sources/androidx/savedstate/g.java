package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.facebook.internal.x;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.savedstate.internal.a f11930a;
    public final f b;

    public g(androidx.savedstate.internal.a aVar) {
        this.f11930a = aVar;
        this.b = new f(aVar);
    }

    public final void a(Bundle bundle) {
        androidx.savedstate.internal.a aVar = this.f11930a;
        h hVar = aVar.f11931a;
        if (!aVar.f11934e) {
            aVar.a();
        }
        if (hVar.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            kotlinx.io.a.g(hVar.getLifecycle().getState(), "performRestore cannot be called when owner is ");
            return;
        }
        if (aVar.f11936g) {
            defpackage.e.f("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleK0 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleK0 = com.google.android.play.core.appupdate.b.k0(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        aVar.f11935f = bundleK0;
        aVar.f11936g = true;
    }

    public final void b(Bundle bundle) {
        bundle.getClass();
        androidx.savedstate.internal.a aVar = this.f11930a;
        p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = aVar.f11935f;
        if (bundle2 != null) {
            bundleG.putAll(bundle2);
        }
        synchronized (aVar.f11932c) {
            for (Map.Entry entry : aVar.f11933d.entrySet()) {
                x.v0(bundleG, (String) entry.getKey(), ((e) entry.getValue()).saveState());
            }
        }
        if (bundleG.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleG);
    }
}
