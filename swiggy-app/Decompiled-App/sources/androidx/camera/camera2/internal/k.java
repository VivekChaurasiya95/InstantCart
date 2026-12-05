package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import android.view.Surface;
import androidx.camera.core.impl.SessionConfig$SessionError;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1123a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1124c;

    public /* synthetic */ k(int i2, Object obj, Object obj2) {
        this.f1123a = i2;
        this.b = obj;
        this.f1124c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1123a;
        Object obj = this.f1124c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.camera.core.impl.j jVar = (androidx.camera.core.impl.j) obj;
                n nVar = ((q) obj2).z;
                ((HashSet) nVar.b).remove(jVar);
                ((ArrayMap) nVar.f1148c).remove(jVar);
                break;
            case 1:
                q qVar = (q) obj2;
                androidx.concurrent.futures.j jVar2 = (androidx.concurrent.futures.j) obj;
                final long jX = qVar.x();
                final androidx.concurrent.futures.j jVar3 = new androidx.concurrent.futures.j();
                jVar3.f8881c = new androidx.concurrent.futures.o();
                androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar3);
                jVar3.b = mVar;
                jVar3.f8880a = l.class;
                try {
                    qVar.m(new p() { // from class: androidx.camera.camera2.internal.f
                        @Override // androidx.camera.camera2.internal.p
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            if (!q.u(totalCaptureResult, jX)) {
                                return false;
                            }
                            jVar3.b(null);
                            return true;
                        }
                    });
                    jVar3.f8880a = "waitForSessionUpdateId:" + jX;
                } catch (Exception e2) {
                    mVar.a(e2);
                }
                androidx.camera.core.impl.utils.futures.k.e(true, mVar, jVar2, in.swiggy.android.dodineoutwidgets.di.a.m());
                break;
            case 2:
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj;
                HashSet hashSet = new HashSet();
                HashSet<p> hashSet2 = (HashSet) ((o) obj2).b;
                for (p pVar : hashSet2) {
                    if (pVar.a(totalCaptureResult)) {
                        hashSet.add(pVar);
                    }
                }
                if (!hashSet.isEmpty()) {
                    hashSet2.removeAll(hashSet);
                }
                break;
            case 3:
                ((androidx.camera.core.impl.m1) obj2).a((androidx.camera.core.impl.o1) obj, SessionConfig$SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
                break;
            case 4:
                ((Surface) obj2).release();
                ((SurfaceTexture) obj).release();
                break;
            case 5:
                g0 g0Var = (g0) obj2;
                androidx.concurrent.futures.j jVar4 = (androidx.concurrent.futures.j) obj;
                f2 f2Var = g0Var.x;
                if (f2Var == null) {
                    jVar4.b(Boolean.FALSE);
                } else {
                    jVar4.b(Boolean.valueOf(g0Var.f1076a.C(g0.x(f2Var))));
                }
                break;
            case 6:
                g0 g0Var2 = (g0) obj2;
                String str = (String) obj;
                g0Var2.u("Use case " + str + " INACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) g0Var2.f1076a.b;
                if (linkedHashMap.containsKey(str)) {
                    androidx.camera.core.impl.u1 u1Var = (androidx.camera.core.impl.u1) linkedHashMap.get(str);
                    u1Var.f1544f = false;
                    if (!u1Var.f1543e) {
                        linkedHashMap.remove(str);
                    }
                }
                g0Var2.L();
                break;
            case 7:
                ((HashSet) ((q) obj2).b.b).remove((x0) obj);
                break;
            default:
                ((a2) obj2).f((androidx.concurrent.futures.j) obj);
                break;
        }
    }
}
