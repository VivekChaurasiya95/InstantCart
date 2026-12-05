package in.swiggy.android.dodineoutwidgets.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import in.swiggy.android.commonsui.swipeslider.e;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f47033a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f47034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AccelerateInterpolator f47035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f47036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f47037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f47039h;

    public b(Context context) {
        super(context);
        this.f47033a = EmptyList.f87280a;
        this.f47034c = new Handler(Looper.getMainLooper());
        this.f47035d = new AccelerateInterpolator();
        this.f47036e = 80L;
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void a(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        addView(view, new FrameLayout.LayoutParams(-2, -2));
    }

    public final void b() {
        this.f47039h = false;
        for (View view : this.f47033a) {
            view.animate().cancel();
            view.animate().setStartDelay(0L);
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setAlpha(1.0f);
        }
        View view2 = (View) CollectionsKt.W(this.b, this.f47033a);
        if (view2 == null) {
            return;
        }
        removeAllViews();
        a(view2);
    }

    public final void c() {
        e eVar = new e(this, 15);
        this.f47037f = eVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime() % 3000;
        this.f47034c.postDelayed(eVar, jElapsedRealtime != 0 ? 3000 - jElapsedRealtime : 3000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f47033a.size() <= 1 || this.f47037f != null || this.f47039h) {
            return;
        }
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f47038g++;
        e eVar = this.f47037f;
        if (eVar != null) {
            this.f47034c.removeCallbacks(eVar);
        }
        this.f47037f = null;
        b();
    }
}
