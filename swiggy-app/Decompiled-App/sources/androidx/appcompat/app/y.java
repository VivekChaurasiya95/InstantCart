package androidx.appcompat.app;

import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.r1;
import androidx.core.view.f1;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.ads.internal.client.g2;
import com.google.android.gms.ads.internal.client.i2;
import com.google.android.gms.ads.internal.client.j2;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzbmb;
import com.google.android.gms.internal.ads.zzbwx;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Collections;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f336a;
    public final Object b;

    public /* synthetic */ y(Object obj, int i2) {
        this.f336a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i2 = 0;
        switch (this.f336a) {
            case 0:
                n0 n0Var = (n0) this.b;
                n0Var.w.showAtLocation(n0Var.v, 55, 0, 0);
                f1 f1Var = n0Var.y;
                if (f1Var != null) {
                    f1Var.b();
                }
                if (!n0Var.z || (viewGroup = n0Var.A) == null || !viewGroup.isLaidOut()) {
                    n0Var.v.setAlpha(1.0f);
                    n0Var.v.setVisibility(0);
                    return;
                }
                n0Var.v.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                f1 f1VarC = androidx.core.view.x0.c(n0Var.v);
                f1VarC.a(1.0f);
                n0Var.y = f1VarC;
                f1VarC.e(new x(this, i2));
                return;
            case 1:
                u0 u0Var = (u0) this.b;
                Window.Callback callback = u0Var.b;
                Menu menuR = u0Var.r();
                androidx.appcompat.view.menu.n nVar = menuR instanceof androidx.appcompat.view.menu.n ? (androidx.appcompat.view.menu.n) menuR : null;
                if (nVar != null) {
                    nVar.z();
                }
                try {
                    menuR.clear();
                    if (!callback.onCreatePanelMenu(0, menuR) || !callback.onPreparePanel(0, null, menuR)) {
                        menuR.clear();
                    }
                    if (nVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (nVar != null) {
                        nVar.y();
                    }
                }
                break;
            case 2:
                r1 r1Var = (r1) this.b;
                r1Var.f797l = null;
                r1Var.drawableStateChanged();
                return;
            case 3:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.b;
                if (searchView$SearchAutoComplete.f600f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f600f = false;
                    return;
                }
                return;
            case 4:
                ((Toolbar) this.b).v();
                return;
            case 5:
                ((com.google.common.util.concurrent.j) this.b).cancel(true);
                return;
            case 6:
                androidx.camera.core.impl.utils.futures.n nVar2 = (androidx.camera.core.impl.utils.futures.n) this.b;
                nVar2.b = null;
                nVar2.f1595a = null;
                return;
            case 7:
                androidx.core.widget.e eVar = (androidx.core.widget.e) this.b;
                r1 r1Var2 = eVar.f10054c;
                androidx.core.widget.a aVar = eVar.f10053a;
                if (eVar.o) {
                    if (eVar.f10064m) {
                        eVar.f10064m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f10047e = jCurrentAnimationTimeMillis;
                        aVar.f10049g = -1L;
                        aVar.f10048f = jCurrentAnimationTimeMillis;
                        aVar.f10050h = 0.5f;
                    }
                    if ((aVar.f10049g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f10049g + ((long) aVar.f10051i)) || !eVar.e()) {
                        eVar.o = false;
                        return;
                    }
                    if (eVar.n) {
                        eVar.n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                        r1Var2.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f10048f == 0) {
                        kotlinx.io.a.s("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j2 = jCurrentAnimationTimeMillis2 - aVar.f10048f;
                    aVar.f10048f = jCurrentAnimationTimeMillis2;
                    eVar.q.scrollListBy((int) (j2 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.f10046d));
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    r1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                ((androidx.customview.widget.e) this.b).n(0);
                return;
            case 9:
                DialogFragment dialogFragment = (DialogFragment) this.b;
                dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
                return;
            case 10:
                ((Fragment) this.b).callStartTransitionListener(false);
                return;
            case 11:
                ((androidx.fragment.app.k) this.b).d();
                return;
            case 12:
                androidx.recyclerview.widget.x xVar = (androidx.recyclerview.widget.x) this.b;
                ValueAnimator valueAnimator = xVar.z;
                int i3 = xVar.A;
                if (i3 == 1) {
                    valueAnimator.cancel();
                } else if (i3 != 2) {
                    return;
                }
                xVar.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 13:
                ((StaggeredGridLayoutManager) this.b).Q0();
                return;
            case 14:
                ViewPager viewPager = (ViewPager) this.b;
                viewPager.setScrollState(0);
                viewPager.r();
                return;
            case 15:
                androidx.viewpager2.adapter.i iVar = (androidx.viewpager2.adapter.i) this.b;
                iVar.f12274j = false;
                iVar.z();
                return;
            case 16:
                ((com.google.android.exoplayer2.upstream.g0) this.b).f();
                return;
            case 17:
                com.google.android.gms.ads.internal.client.a0 a0Var = ((g2) this.b).f20091a.f20096a;
                if (a0Var != null) {
                    try {
                        a0Var.zze(1);
                        return;
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.e.f("Could not notify onAdFailedToLoad event.", e2);
                        return;
                    }
                }
                return;
            case 18:
                com.google.android.gms.ads.internal.client.a0 a0Var2 = ((i2) this.b).f20101a;
                if (a0Var2 != null) {
                    try {
                        a0Var2.zze(1);
                        return;
                    } catch (RemoteException e3) {
                        com.google.android.gms.ads.internal.util.client.e.f("Could not notify onAdFailedToLoad event.", e3);
                        return;
                    }
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                zzbmb zzbmbVar = ((j2) this.b).f20106a;
                if (zzbmbVar != null) {
                    try {
                        zzbmbVar.zzb(Collections.EMPTY_LIST);
                        return;
                    } catch (RemoteException e4) {
                        com.google.android.gms.ads.internal.util.client.e.f("Could not notify onComplete event.", e4);
                        return;
                    }
                }
                return;
            case 20:
                zzbwx zzbwxVar = (zzbwx) this.b;
                if (zzbwxVar != null) {
                    try {
                        zzbwxVar.zze(1);
                        return;
                    } catch (RemoteException e5) {
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e5);
                        return;
                    }
                }
                return;
            case 21:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.b;
                if (pendingResult != null) {
                    pendingResult.finish();
                    return;
                }
                return;
            case 22:
                if (((com.google.android.gms.tasks.i) this.b).c(new IOException("TIMEOUT"))) {
                    LogInstrumentation.w("Rpc", "No response");
                    return;
                }
                return;
            case 23:
                ((com.google.android.gms.cloudmessaging.j) this.b).a("Service disconnected");
                return;
            case 24:
                ((com.google.android.gms.common.api.internal.c0) this.b).a();
                return;
            case 25:
                com.google.android.gms.common.api.g gVar = ((com.google.android.gms.common.api.internal.c0) ((f.b) this.b).f27420a).b;
                gVar.disconnect(gVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 26:
                ((com.google.android.gms.common.api.internal.o0) this.b).f20659g.e(new ConnectionResult(4, null, null));
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                com.google.android.gms.stats.a aVar2 = (com.google.android.gms.stats.a) this.b;
                synchronized (aVar2.f21788a) {
                    try {
                        if (aVar2.b()) {
                            LogInstrumentation.e("WakeLock", String.valueOf(aVar2.f21796j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            aVar2.d();
                            if (aVar2.b()) {
                                aVar2.f21789c = 1;
                                aVar2.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 28:
                com.google.android.gms.tasks.n nVar3 = (com.google.android.gms.tasks.n) this.b;
                synchronized (nVar3.f21816c) {
                    try {
                        com.google.android.gms.tasks.d dVar = (com.google.android.gms.tasks.d) nVar3.f21817d;
                        if (dVar != null) {
                            dVar.onCanceled();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                EditText editText = (EditText) this.b;
                ((InputMethodManager) editText.getContext().getSystemService("input_method")).showSoftInput(editText, 1);
                return;
        }
    }
}
