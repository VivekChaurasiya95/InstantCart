package androidx.savedstate.internal;

import android.os.Bundle;
import androidx.compose.foundation.relocation.b;
import androidx.compose.ui.platform.p2;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.h;
import com.google.android.material.shape.e;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f11931a;
    public final b b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f11935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11936g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f11932c = new e(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11933d = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11937h = true;

    public a(h hVar, b bVar) {
        this.f11931a = hVar;
        this.b = bVar;
    }

    public final void a() {
        h hVar = this.f11931a;
        if (hVar.getLifecycle().getState() != Lifecycle.State.INITIALIZED) {
            defpackage.e.f("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.f11934e) {
                defpackage.e.f("SavedStateRegistry was already attached.");
                return;
            }
            this.b.invoke();
            hVar.getLifecycle().addObserver(new p2(this, 3));
            this.f11934e = true;
        }
    }
}
