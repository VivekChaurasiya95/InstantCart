package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.savedstate.internal.a f11929a;
    public b b;

    public f(androidx.savedstate.internal.a aVar) {
        this.f11929a = aVar;
    }

    public final Bundle a(String str) {
        androidx.savedstate.internal.a aVar = this.f11929a;
        if (!aVar.f11936g) {
            defpackage.e.f("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = aVar.f11935f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleK0 = bundle.containsKey(str) ? com.google.android.play.core.appupdate.b.k0(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            aVar.f11935f = null;
        }
        return bundleK0;
    }

    public final e b(String str) {
        e eVar;
        androidx.savedstate.internal.a aVar = this.f11929a;
        synchronized (aVar.f11932c) {
            Iterator it = aVar.f11933d.entrySet().iterator();
            do {
                eVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                e eVar2 = (e) entry.getValue();
                if (Intrinsics.e(str2, str)) {
                    eVar = eVar2;
                }
            } while (eVar == null);
        }
        return eVar;
    }

    public final void c(String str, e eVar) {
        str.getClass();
        eVar.getClass();
        androidx.savedstate.internal.a aVar = this.f11929a;
        synchronized (aVar.f11932c) {
            if (aVar.f11933d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            aVar.f11933d.put(str, eVar);
        }
    }

    public final void d() {
        if (!this.f11929a.f11937h) {
            defpackage.e.f("Can not perform this action after onSaveInstanceState");
            return;
        }
        b bVar = this.b;
        if (bVar == null) {
            bVar = new b(this);
        }
        this.b = bVar;
        try {
            LegacySavedStateHandleController.OnRecreation.class.getDeclaredConstructor(null);
            b bVar2 = this.b;
            if (bVar2 != null) {
                bVar2.a(LegacySavedStateHandleController.OnRecreation.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + LegacySavedStateHandleController.OnRecreation.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
