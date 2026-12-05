package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.core.s;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.m;
import in.swiggy.android.network.interceptors.v;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static androidx.camera.core.impl.utils.futures.b a(Context context) {
        m mVarP;
        context.getClass();
        final h hVar = h.f1969g;
        synchronized (hVar.f1970a) {
            mVarP = hVar.b;
            if (mVarP == null) {
                final s sVar = new s(context);
                mVarP = v.p(new k() { // from class: androidx.camera.lifecycle.e
                    @Override // androidx.concurrent.futures.k
                    public final Object attachCompleter(j jVar) {
                        h hVar2 = hVar;
                        s sVar2 = sVar;
                        h hVar3 = h.f1969g;
                        hVar2.getClass();
                        synchronized (hVar2.f1970a) {
                            androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(androidx.camera.core.impl.utils.futures.m.f1593c), new f(new ProcessCameraProvider$getOrCreateCameraXInstance$1$1$1$future$1(sVar2)), in.swiggy.android.dodineoutwidgets.di.a.m());
                            in.swiggy.android.web.intentChooser.a aVar = new in.swiggy.android.web.intentChooser.a(2, jVar, sVar2);
                            bVarF.addListener(new androidx.camera.core.impl.utils.futures.j(0, bVarF, aVar), in.swiggy.android.dodineoutwidgets.di.a.m());
                        }
                        return "ProcessCameraProvider-initializeCameraX";
                    }
                });
                hVar.b = mVarP;
            }
        }
        f fVar = new f(new ProcessCameraProvider$Companion$getInstance$1(context));
        return androidx.camera.core.impl.utils.futures.k.f(mVarP, new i.c(fVar, 8), in.swiggy.android.dodineoutwidgets.di.a.m());
    }
}
