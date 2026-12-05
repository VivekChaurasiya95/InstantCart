package androidx.navigation;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import java.util.Arrays;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.navigation.internal.d f11057a;

    public m(Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(m.class.getClassLoader());
        this.f11057a = new androidx.navigation.internal.d(bundle);
    }

    public final int a() {
        return this.f11057a.b;
    }

    public final String b() {
        return this.f11057a.f11013a;
    }

    public final l c(androidx.compose.ui.text.font.a aVar, a0 a0Var, Lifecycle.State state, r rVar) {
        aVar.getClass();
        state.getClass();
        androidx.navigation.internal.d dVar = this.f11057a;
        Bundle bundle = dVar.f11014c;
        if (bundle != null) {
            bundle.setClassLoader(aVar.f8412a.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String str = dVar.f11013a;
        Bundle bundle3 = dVar.f11015d;
        str.getClass();
        return new l(aVar, a0Var, bundle2, state, rVar, str, bundle3);
    }

    public final Bundle d() {
        androidx.navigation.internal.d dVar = this.f11057a;
        dVar.getClass();
        kotlin.collections.p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        String str = dVar.f11013a;
        str.getClass();
        bundleG.putString("nav-entry-state:id", str);
        bundleG.putInt("nav-entry-state:destination-id", dVar.b);
        Bundle bundleG2 = dVar.f11014c;
        if (bundleG2 == null) {
            kotlin.collections.p0.c();
            bundleG2 = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        bundleG.putBundle("nav-entry-state:args", bundleG2);
        com.facebook.internal.x.v0(bundleG, "nav-entry-state:saved-state", dVar.f11015d);
        return bundleG;
    }

    public m(l lVar) {
        lVar.getClass();
        this.f11057a = new androidx.navigation.internal.d(lVar, lVar.b.b.f11041e);
    }
}
