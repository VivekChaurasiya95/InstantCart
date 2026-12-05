package androidx.appcompat.view.menu;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.commonsui.view.confetti.ConfettiView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f436a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f436a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f436a;
        Object obj = this.b;
        switch (i2) {
            case 0:
            case 1:
            case 2:
                break;
            case 3:
                view.getClass();
                break;
            case 4:
                view.getClass();
                in.swiggy.android.foodcart.partialcart.c cVar = (in.swiggy.android.foodcart.partialcart.c) obj;
                cVar.e();
                ViewTreeObserver viewTreeObserver = cVar.f51168a.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(cVar.f51178l);
                    cVar.f51174h = viewTreeObserver;
                    break;
                }
                break;
            case 5:
                view.getClass();
                break;
            case 6:
                view.getClass();
                break;
            case 7:
                view.getClass();
                break;
            case 8:
                view.getClass();
                break;
            case 9:
                view.getClass();
                ObjectAnimator objectAnimator = (ObjectAnimator) obj;
                if (objectAnimator.isPaused()) {
                    objectAnimator.resume();
                } else if (!objectAnimator.isRunning()) {
                    objectAnimator.start();
                }
                break;
            default:
                view.getClass();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int iB1;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        switch (this.f436a) {
            case 0:
                h hVar = (h) this.b;
                ViewTreeObserver viewTreeObserver = hVar.x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        hVar.x = view.getViewTreeObserver();
                    }
                    hVar.x.removeGlobalOnLayoutListener(hVar.f460i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ViewTreeObserver viewTreeObserver2 = e0Var.o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        e0Var.o = view.getViewTreeObserver();
                    }
                    e0Var.o.removeGlobalOnLayoutListener(e0Var.f443i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                in.swiggy.android.commonsui.view.confetti.b bVar = (in.swiggy.android.commonsui.view.confetti.b) this.b;
                ValueAnimator valueAnimator = bVar.f32775h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ConfettiView confettiView = bVar.f32772e;
                if (!confettiView.b) {
                    confettiView.b = true;
                    confettiView.getParent().requestLayout();
                }
                break;
            case 3:
                view.getClass();
                in.swiggy.android.mndutils.litemode.e eVar = (in.swiggy.android.mndutils.litemode.e) this.b;
                if (in.swiggy.android.mndutils.litemode.a.f57159f == eVar) {
                    in.swiggy.android.mndutils.litemode.a.f57160g = Math.max(in.swiggy.android.mndutils.litemode.a.f57160g, eVar.f57168f.b);
                    eVar.S3();
                    eVar.X3(false);
                    in.swiggy.android.mndutils.litemode.a.f57159f = null;
                    if (in.swiggy.android.mndutils.litemode.a.b && !in.swiggy.android.mndutils.litemode.a.f57157d) {
                        in.swiggy.android.mndutils.litemode.a.f57156c = false;
                    }
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 4:
                view.getClass();
                in.swiggy.android.foodcart.partialcart.c cVar = (in.swiggy.android.foodcart.partialcart.c) this.b;
                cVar.f51168a.removeCallbacks(cVar.f51177k);
                cVar.e();
                break;
            case 5:
                view.getClass();
                RecyclerView recyclerView3 = view instanceof RecyclerView ? (RecyclerView) view : null;
                d1 layoutManager = recyclerView3 != null ? recyclerView3.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null && (iB1 = linearLayoutManager.b1()) != -1) {
                    ((in.swiggy.android.instamart_widgets.featuredproducts.l) this.b).z.f(iB1);
                }
                break;
            case 6:
                view.getClass();
                in.swiggy.android.listingkit.rv.b bVar2 = (in.swiggy.android.listingkit.rv.b) this.b;
                WeakReference weakReference = bVar2.f55447f;
                if (weakReference != null && (recyclerView = (RecyclerView) weakReference.get()) != null) {
                    recyclerView.removeOnAttachStateChangeListener(this);
                }
                WeakReference weakReference2 = bVar2.f55447f;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                break;
            case 7:
                view.getClass();
                in.swiggy.android.listingkit.rv.c cVar2 = (in.swiggy.android.listingkit.rv.c) this.b;
                WeakReference weakReference3 = cVar2.f55447f;
                if (weakReference3 != null && (recyclerView2 = (RecyclerView) weakReference3.get()) != null) {
                    recyclerView2.removeOnAttachStateChangeListener(this);
                }
                WeakReference weakReference4 = cVar2.f55447f;
                if (weakReference4 != null) {
                    weakReference4.clear();
                }
                if (cVar2.f55448g == this) {
                    cVar2.f55448g = null;
                }
                break;
            case 8:
                view.getClass();
                in.swiggy.android.mxn.bindingadapters.c0.b((AppCompatImageView) this.b);
                break;
            case 9:
                view.getClass();
                ((ObjectAnimator) this.b).cancel();
                break;
            default:
                view.getClass();
                in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b bVar3 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b) this.b;
                CountDownTimer countDownTimer = bVar3.v;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                bVar3.v = null;
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
