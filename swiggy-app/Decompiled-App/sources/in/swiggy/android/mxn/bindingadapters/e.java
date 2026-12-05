package in.swiggy.android.mxn.bindingadapters;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements SensorEventListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f58304a;
    public final SensorManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sensor f58305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f58306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f58307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f58308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f58309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f58310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f58311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.ui.b f58312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.recyclerview.widget.u f58313k;

    public e(View view, SensorManager sensorManager, Sensor sensor) {
        view.getClass();
        this.f58304a = view;
        this.b = sensorManager;
        this.f58305c = sensor;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f58306d = viewGroup != null ? viewGroup.findViewById(in.swiggy.android.mxn.k.gradientOverlay) : null;
        this.f58312j = new in.swiggy.android.imOverlay.ui.b(this, 8);
    }

    public final void a() {
        if (this.f58308f) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) kotlin.sequences.s.h(kotlin.sequences.s.f(kotlin.sequences.q.c(new in.swiggy.android.menupage.viewmodel.q(14), this.f58304a.getParent()), f.f58317a));
        if (recyclerView == null) {
            return;
        }
        if (this.f58313k == null) {
            this.f58313k = new androidx.recyclerview.widget.u(this, 22);
        }
        androidx.recyclerview.widget.u uVar = this.f58313k;
        if (uVar != null) {
            recyclerView.l(uVar);
        }
        this.f58307e = recyclerView;
        this.f58309g = recyclerView.getScrollState() != 0;
        this.f58308f = true;
        RecyclerView recyclerView2 = this.f58307e;
        if (recyclerView2 != null) {
            d.c(recyclerView2, false);
        }
    }

    public final void b() {
        if (this.f58311i) {
            this.f58311i = false;
            this.b.unregisterListener(this);
            in.swiggy.android.imOverlay.ui.b bVar = this.f58312j;
            View view = this.f58304a;
            view.removeCallbacks(bVar);
            this.f58310h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            view.animate().cancel();
            view.setRotationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setRotationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            View view2 = this.f58306d;
            if (view2 != null) {
                view2.setBackground(null);
                view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                androidx.work.impl.utils.a.f(view2, false);
            }
            in.swiggy.android.instamart_widgets.di.b.k(view);
        }
    }

    public final void c() {
        View view = this.f58304a;
        in.swiggy.android.imOverlay.ui.b bVar = this.f58312j;
        view.removeCallbacks(bVar);
        WeakHashMap weakHashMap = x0.f10008a;
        if (view.isAttachedToWindow()) {
            view.post(bVar);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        sensorEvent.getClass();
        if (this.f58311i) {
            this.f58310h = kotlin.ranges.r.c((-sensorEvent.values[0]) * 1.5f, -2.0f, 2.0f);
            if (this.f58309g) {
                return;
            }
            c();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        a();
        RecyclerView recyclerView = this.f58307e;
        if (recyclerView != null) {
            d.c(recyclerView, false);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        RecyclerView recyclerView;
        view.getClass();
        RecyclerView recyclerView2 = this.f58307e;
        b();
        if (recyclerView2 != null) {
            d.a(recyclerView2, this);
            d.c(recyclerView2, false);
        }
        if (this.f58308f) {
            androidx.recyclerview.widget.u uVar = this.f58313k;
            if (uVar != null && (recyclerView = this.f58307e) != null) {
                recyclerView.p0(uVar);
            }
            this.f58313k = null;
            this.f58307e = null;
            this.f58308f = false;
            this.f58309g = false;
        }
    }
}
