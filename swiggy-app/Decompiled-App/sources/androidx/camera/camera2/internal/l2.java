package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import in.swiggy.android.bottombar.DynamicBottomBar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l2 implements androidx.concurrent.futures.k, androidx.camera.core.impl.utils.futures.a, androidx.core.os.e, OnCompleteListener, androidx.asynclayoutinflater.view.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1129a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1131d;

    public /* synthetic */ l2(m2 m2Var, CameraDevice cameraDevice, androidx.camera.camera2.internal.compat.params.t tVar, List list) {
        this.f1129a = m2Var;
        this.f1131d = cameraDevice;
        this.b = tVar;
        this.f1130c = list;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        m2 m2Var = (m2) this.f1129a;
        CameraDevice cameraDevice = (CameraDevice) this.f1131d;
        androidx.camera.camera2.internal.compat.params.t tVar = (androidx.camera.camera2.internal.compat.params.t) this.b;
        List list = (List) this.f1130c;
        if (m2Var.v.f1037a) {
            Iterator it = m2Var.b.M().iterator();
            while (it.hasNext()) {
                ((m2) it.next()).j();
            }
        }
        m2Var.l("start openCaptureSession");
        synchronized (m2Var.f1135a) {
            try {
                if (m2Var.f1146m) {
                    return new androidx.camera.core.impl.utils.futures.m(new CancellationException("Opener is disabled"), 1);
                }
                f2 f2Var = m2Var.b;
                synchronized (f2Var.b) {
                    ((LinkedHashSet) f2Var.f1070e).add(m2Var);
                }
                androidx.concurrent.futures.m mVarP = in.swiggy.android.network.interceptors.v.p(new l2(m2Var, list, new i.c(cameraDevice, m2Var.f1136c), tVar));
                m2Var.f1141h = mVarP;
                p1 p1Var = new p1(m2Var, 2);
                mVarP.addListener(new androidx.camera.core.impl.utils.futures.j(0, mVarP, p1Var), in.swiggy.android.dodineoutwidgets.di.a.m());
                return androidx.camera.core.impl.utils.futures.k.d(m2Var.f1141h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        String str;
        m2 m2Var = (m2) this.f1129a;
        List list = (List) this.f1130c;
        i.c cVar = (i.c) this.f1131d;
        androidx.camera.camera2.internal.compat.params.t tVar = (androidx.camera.camera2.internal.compat.params.t) this.b;
        synchronized (m2Var.f1135a) {
            synchronized (m2Var.f1135a) {
                synchronized (m2Var.f1135a) {
                    try {
                        List list2 = m2Var.f1144k;
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                ((androidx.camera.core.impl.h0) it.next()).b();
                            }
                            m2Var.f1144k = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!list.isEmpty()) {
                    int i2 = 0;
                    do {
                        try {
                            ((androidx.camera.core.impl.h0) list.get(i2)).d();
                            i2++;
                        } catch (DeferrableSurface$SurfaceClosedException e2) {
                            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                                ((androidx.camera.core.impl.h0) list.get(i3)).b();
                            }
                            throw e2;
                        }
                    } while (i2 < list.size());
                }
                m2Var.f1144k = list;
            }
            in.swiggy.android.feature.logout.a.o(m2Var.f1142i == null, "The openCaptureSessionCompleter can only set once!");
            m2Var.f1142i = jVar;
            ((in.swiggy.android.mndutils.m) cVar.b).n(tVar);
            str = "openCaptureSession[session=" + m2Var + "]";
        }
        return str;
    }

    @Override // androidx.asynclayoutinflater.view.e
    public void b(int i2, View view, ViewGroup viewGroup) throws JSONException {
        in.swiggy.android.discovery.dynamicbottombar.a aVar = (in.swiggy.android.discovery.dynamicbottombar.a) this.f1129a;
        in.swiggy.android.bottombar.e eVar = (in.swiggy.android.bottombar.e) this.f1130c;
        in.swiggy.android.feature.bottombar.a aVar2 = (in.swiggy.android.feature.bottombar.a) this.f1131d;
        in.swiggy.android.compose.search.result.filters.v vVar = (in.swiggy.android.compose.search.result.filters.v) this.b;
        view.getClass();
        aVar.c(view, eVar, aVar2);
        Boolean bool = aVar.f41801f;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            DynamicBottomBar dynamicBottomBarB = aVar.b();
            if (dynamicBottomBarB != null) {
                dynamicBottomBarB.setForcedDarkMode(zBooleanValue);
            }
        }
        vVar.invoke();
    }

    @Override // androidx.core.os.e
    public void onCancel() {
        View view = (View) this.f1129a;
        androidx.fragment.app.k kVar = (androidx.fragment.app.k) this.f1130c;
        androidx.fragment.app.f fVar = (androidx.fragment.app.f) this.f1131d;
        androidx.fragment.app.c2 c2Var = (androidx.fragment.app.c2) this.b;
        view.clearAnimation();
        kVar.f10740a.endViewTransition(view);
        fVar.a();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animation from operation " + c2Var + " has been cancelled.");
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        in.swiggy.android.accounts.toing.a aVar = (in.swiggy.android.accounts.toing.a) this.f1129a;
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f1130c;
        com.google.android.play.core.review.b bVar = (com.google.android.play.core.review.b) this.f1131d;
        in.swiggy.android.accounts.toing.g gVar = (in.swiggy.android.accounts.toing.g) this.b;
        task.getClass();
        if (!task.r()) {
            in.swiggy.android.accounts.toing.a.a("requestReviewFlow", task.m());
        } else {
            if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
                return;
            }
            bVar.a(appCompatActivity, (ReviewInfo) task.n()).addOnCompleteListener(new com.google.firebase.crashlytics.internal.concurrency.b(gVar, aVar));
        }
    }

    public /* synthetic */ l2(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1129a = obj;
        this.f1130c = obj2;
        this.f1131d = obj3;
        this.b = obj4;
    }
}
