package androidx.navigation.internal;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.navigation.a0;
import androidx.navigation.l;
import androidx.navigation.r;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f11001a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f11002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lifecycle.State f11003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f11004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f11006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.savedstate.g f11007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f11009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LifecycleRegistry f11010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Lifecycle.State f11011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SavedStateViewModelFactory f11012m;
    public final Lazy n;

    public c(l lVar) {
        this.f11001a = lVar;
        this.b = lVar.b;
        this.f11002c = lVar.f11050c;
        this.f11003d = lVar.f11051d;
        this.f11004e = lVar.f11052e;
        this.f11005f = lVar.f11053f;
        this.f11006g = lVar.f11054g;
        this.f11007h = new androidx.savedstate.g(new androidx.savedstate.internal.a(lVar, new androidx.compose.foundation.relocation.b(lVar, 19)));
        Lazy lazy = LazyKt.lazy(new defpackage.h(19));
        this.f11009j = lazy;
        this.f11010k = new LifecycleRegistry(lVar);
        this.f11011l = Lifecycle.State.INITIALIZED;
        this.f11012m = (SavedStateViewModelFactory) lazy.getF87262a();
        this.n = LazyKt.lazy(new defpackage.h(20));
    }

    public final Bundle a() {
        Bundle bundle = this.f11002c;
        if (bundle == null) {
            return null;
        }
        p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        bundleG.putAll(bundle);
        return bundleG;
    }

    public final void b() {
        if (!this.f11008i) {
            androidx.savedstate.g gVar = this.f11007h;
            gVar.f11930a.a();
            this.f11008i = true;
            if (this.f11004e != null) {
                SavedStateHandleSupport.enableSavedStateHandles(this.f11001a);
            }
            gVar.a(this.f11006g);
        }
        int iOrdinal = this.f11003d.ordinal();
        int iOrdinal2 = this.f11011l.ordinal();
        LifecycleRegistry lifecycleRegistry = this.f11010k;
        if (iOrdinal < iOrdinal2) {
            lifecycleRegistry.setCurrentState(this.f11003d);
        } else {
            lifecycleRegistry.setCurrentState(this.f11011l);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(q.a(l.class).f());
        sb.append("(" + this.f11005f + ')');
        sb.append(" destination=");
        sb.append(this.b);
        return sb.toString();
    }
}
