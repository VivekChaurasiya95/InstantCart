package coil3.util;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import androidx.compose.animation.core.d2;
import coil3.n;
import coil3.o;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.browser.customtabs.d f13882a;

    public b(androidx.browser.customtabs.d dVar) {
        this.f13882a = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        androidx.browser.customtabs.d dVar = this.f13882a;
        synchronized (dVar) {
            if (((o) ((WeakReference) dVar.f896c).get()) == null) {
                dVar.m();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        coil3.memory.d dVarC;
        long jI;
        androidx.browser.customtabs.d dVar = this.f13882a;
        synchronized (dVar) {
            try {
                o oVar = (o) ((WeakReference) dVar.f896c).get();
                if (oVar != null) {
                    n nVar = oVar.f13767a;
                    if (i2 >= 40) {
                        coil3.memory.d dVarC2 = oVar.c();
                        if (dVarC2 != null) {
                            synchronized (dVarC2.f13686c) {
                                ((d2) dVarC2.f13685a.f1918c).m(-1L);
                                coil.memory.f fVar = dVarC2.b;
                                fVar.b = 0;
                                fVar.f13300a.clear();
                            }
                        }
                    } else if (i2 >= 20) {
                        ((a) dVar.f897d).a(nVar.f13691a);
                    } else if (i2 >= 10 && (dVarC = oVar.c()) != null) {
                        synchronized (dVarC.f13686c) {
                            jI = ((d2) dVarC.f13685a.f1918c).i();
                        }
                        long j2 = jI / 2;
                        synchronized (dVarC.f13686c) {
                            ((d2) dVarC.f13685a.f1918c).m(j2);
                        }
                    }
                } else {
                    dVar.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
