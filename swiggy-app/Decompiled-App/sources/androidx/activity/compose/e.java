package androidx.activity.compose;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.core.v1;
import androidx.compose.foundation.lazy.layout.c1;
import androidx.compose.foundation.lazy.layout.m0;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.foundation.lazy.layout.x0;
import androidx.compose.runtime.c0;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import app.rive.runtime.kotlin.RiveAnimationView;
import com.airbnb.lottie.d0;
import in.swiggy.android.compose.mrocart.x;
import in.swiggy.android.compose.search.navigation.j0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.e1;
import in.swiggy.android.instamart.discovery.landing.compose.screen.z;
import in.swiggy.android.repositories.cart.services.ICartService;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f132a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f132a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        ViewTreeObserver viewTreeObserver;
        in.swiggy.android.feature.collection.usecase.b bVar;
        switch (this.f132a) {
            case 0:
                androidx.activity.result.f fVar = ((a) this.b).f124a;
                if (fVar != null) {
                    fVar.b();
                    return;
                } else {
                    defpackage.e.f("Launcher has not been initialized");
                    return;
                }
            case 1:
                ((u0) ((v1) this.b)).H(null);
                return;
            case 2:
                ((m0) this.b).f4028d = null;
                return;
            case 3:
                c1 c1Var = (c1) this.b;
                r1 r1Var = c1Var.f3950c;
                if (r1Var != null) {
                    r1Var.b = false;
                }
                c1Var.f3950c = null;
                return;
            case 4:
                ((x0) this.b).f4090f = true;
                return;
            case 5:
                ((androidx.compose.runtime.p) this.b).dispose();
                return;
            case 6:
                androidx.compose.ui.window.o oVar = (androidx.compose.ui.window.o) this.b;
                oVar.dismiss();
                oVar.f8852h.e();
                return;
            case 7:
                androidx.compose.ui.window.q qVar = (androidx.compose.ui.window.q) this.b;
                qVar.e();
                ViewTreeLifecycleOwner.set(qVar, null);
                qVar.p.removeViewImmediate(qVar);
                return;
            case 8:
                Function0 function0 = (Function0) this.b;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 9:
                ((in.swiggy.android.commonapp.search.compose.result.r) this.b).invoke();
                return;
            case 10:
                in.swiggy.android.compose.search.cart.h hVar = (in.swiggy.android.compose.search.cart.h) this.b;
                LinkedHashSet linkedHashSet = hVar.f36040l;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    ((ICartService) it.next()).removeOnCartChangedListener(hVar);
                }
                linkedHashSet.clear();
                hVar.f36039k.e();
                return;
            case 11:
                x xVar = (x) this.b;
                u1 u1Var = xVar.f33826k;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                xVar.f33826k = null;
                xVar.f33824i.e(null);
                return;
            case 12:
                ((j0) this.b).f36394j.close();
                return;
            case 13:
                in.swiggy.android.floatingcta.ui.i iVar = (in.swiggy.android.floatingcta.ui.i) this.b;
                d0 d0Var = iVar.f50767a;
                in.swiggy.android.floatingcta.ui.f fVar2 = iVar.b;
                if (fVar2 != null && d0Var != null) {
                    synchronized (d0Var) {
                        d0Var.f14278a.remove(fVar2);
                    }
                }
                com.swiggy.android.dw.renderer.view.ui.view.d dVar = iVar.f50768c;
                if (dVar != null && d0Var != null) {
                    synchronized (d0Var) {
                        d0Var.b.remove(dVar);
                    }
                }
                iVar.f50767a = null;
                iVar.b = null;
                iVar.f50768c = null;
                return;
            case 14:
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) this.b;
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar2 = (in.swiggy.dls.componentkit.snackbar.helpers.e) eVar.f29600e;
                if (eVar2 != null) {
                    eVar2.b();
                }
                eVar.f29600e = null;
                return;
            case 15:
                ((e1) this.b).f53671f.b = null;
                return;
            case 16:
                z zVar = (z) this.b;
                if (zVar != null) {
                    zVar.f53931j = true;
                    ImageView imageView = zVar.f53925d;
                    if (imageView != null && (viewTreeObserver = imageView.getViewTreeObserver()) != null && (bVar = zVar.f53927f) != null && viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(bVar);
                    }
                    zVar.f53927f = null;
                    FrameLayout frameLayout = zVar.f53924c;
                    if (frameLayout != null) {
                        ViewParent parent = frameLayout.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(frameLayout);
                        }
                    }
                    zVar.f53924c = null;
                    View view = zVar.f53926e;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    zVar.b.invoke(Boolean.FALSE);
                    return;
                }
                return;
            case 17:
                ((boolean[]) this.b)[0] = false;
                return;
            case 18:
                RiveAnimationView riveAnimationView = (RiveAnimationView) this.b;
                riveAnimationView.getController().pause();
                in.swiggy.android.rive.o.g(riveAnimationView);
                return;
            default:
                in.swiggy.android.widget.meals.compose.factory.g gVar = (in.swiggy.android.widget.meals.compose.factory.g) this.b;
                LambdaSubscriber lambdaSubscriber = gVar.n;
                if (lambdaSubscriber != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber);
                }
                gVar.n = null;
                gVar.f74881m = false;
                return;
        }
    }
}
