package in.swiggy.android.bottombar;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import in.swiggy.android.dls.haptics.Haptic;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30785a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f30786c;

    public /* synthetic */ c(View view, boolean z) {
        this.f30785a = 1;
        this.b = view;
        this.f30786c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        int i2 = this.f30785a;
        View view = this.b;
        boolean z = this.f30786c;
        switch (i2) {
            case 0:
                if (z) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Neutral);
                }
                break;
            case 1:
                view.setVisibility(z ? 0 : 8);
                break;
            default:
                char c2 = z ? 'g' : 'h';
                Activity activityE = in.swiggy.android.widget.grid.rxcards.view.di.b.E(view.getContext());
                View decorView = (activityE == null || (window = activityE.getWindow()) == null) ? null : window.getDecorView();
                if (decorView != null) {
                    if (c2 != 'g') {
                        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
                    } else {
                        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                    }
                }
                break;
        }
    }

    public /* synthetic */ c(View view, int i2, boolean z) {
        this.f30785a = i2;
        this.f30786c = z;
        this.b = view;
    }
}
