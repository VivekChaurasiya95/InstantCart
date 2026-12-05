package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.R;
import android.os.Build;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.activities.PDPLaunchType;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.databinding.b2;
import in.swiggy.android.fragments.quickoverlay.v;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final QuickOverlayActivity f29908a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f29909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f29912f;

    public i(QuickOverlayActivity quickOverlayActivity, v vVar, b2 b2Var, int i2) {
        vVar.getClass();
        b2Var.getClass();
        this.f29908a = quickOverlayActivity;
        this.b = vVar;
        this.f29909c = b2Var;
        this.f29910d = i2;
        this.f29911e = vVar.A1 == PDPLaunchType.FULL_SCREEN;
        this.f29912f = new h(this);
    }

    public final BottomSheetBehavior a() {
        return BottomSheetBehavior.y(this.f29909c.E);
    }

    public final void b() {
        a().I(this.f29910d);
        a().D = true;
        a().H(true);
        QuickOverlayActivity quickOverlayActivity = this.f29908a;
        quickOverlayActivity.getWindow().setNavigationBarColor(quickOverlayActivity.getColor(R.color.white));
        if (this.f29911e) {
            quickOverlayActivity.getWindow().setStatusBarColor(-1);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            quickOverlayActivity.getWindow().setNavigationBarDividerColor(-1);
        }
        if (i2 >= 26) {
            quickOverlayActivity.getWindow().getDecorView().setSystemUiVisibility(8208);
        }
        a().s(this.f29912f);
    }

    public final void c() {
        QuickOverlayActivity quickOverlayActivity = this.f29908a;
        quickOverlayActivity.getWindow().setStatusBarColor(-1);
        if (Build.VERSION.SDK_INT >= 26) {
            quickOverlayActivity.getWindow().getDecorView().setSystemUiVisibility(8208);
        }
        View view = this.f29909c.H.f10142e;
        view.getClass();
        int visibility = view.getVisibility();
        v vVar = this.b;
        if (visibility != 0) {
            vVar.l2.f(true);
            view.setTranslationY(-vVar.f51505g.n(in.swiggy.android.commonsui.ui.g.dimen_74dp));
            view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).start();
        }
        vVar.g3.f(false);
        vVar.f3.f(false);
        if (vVar.X1 || this.f29911e) {
            return;
        }
        vVar.X1 = true;
        vVar.N5(PDPLaunchType.FULL_SCREEN);
    }
}
