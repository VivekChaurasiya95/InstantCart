package androidx.coordinatorlayout.widget;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.timepicker.ClockFaceView;
import com.google.android.material.timepicker.ClockHandView;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9579a;
    public final Object b;

    public f(com.bumptech.glide.request.target.c cVar) {
        this.f9579a = 1;
        this.b = new WeakReference(cVar);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i2 = this.f9579a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((CoordinatorLayout) obj).q(0);
                break;
            case 1:
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    LogInstrumentation.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                com.bumptech.glide.request.target.c cVar = (com.bumptech.glide.request.target.c) ((WeakReference) obj).get();
                if (cVar != null) {
                    ArrayList arrayList = cVar.b;
                    View view = cVar.f15584a;
                    if (!arrayList.isEmpty()) {
                        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        int iA = cVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        int iA2 = cVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
                            Iterator it = new ArrayList(arrayList).iterator();
                            while (it.hasNext()) {
                                ((com.bumptech.glide.request.h) it.next()).l(iA, iA2);
                            }
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(cVar.f15585c);
                            }
                            cVar.f15585c = null;
                            arrayList.clear();
                        }
                    }
                }
                break;
            default:
                ClockFaceView clockFaceView = (ClockFaceView) obj;
                ClockHandView clockHandView = clockFaceView.f22538d;
                if (clockFaceView.isShown()) {
                    clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
                    int height = ((clockFaceView.getHeight() / 2) - clockHandView.b) - clockFaceView.f22545k;
                    if (height != clockFaceView.b) {
                        clockFaceView.b = height;
                        clockFaceView.m();
                        clockHandView.f22556j = clockFaceView.b;
                        clockHandView.invalidate();
                    }
                }
                break;
        }
        return true;
    }

    public /* synthetic */ f(int i2, ViewGroup viewGroup) {
        this.f9579a = i2;
        this.b = viewGroup;
    }
}
