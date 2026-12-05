package in.swiggy.dls.componentkit.snackbar.helpers;

import android.graphics.PointF;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.dls.componentkit.snackbar.datamodels.SnackbarItem;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f82069a;
    public final SnackbarItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f82070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f82071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82072e;

    public e(ViewGroup viewGroup, SnackbarItem snackbarItem, View view, float f2, long j2) {
        this.f82069a = viewGroup;
        this.b = snackbarItem;
        this.f82070c = view;
        this.f82071d = f2;
        this.f82072e = j2;
        snackbarItem.setActionCallback(new b(this, 2));
    }

    public final int a(View view) {
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i2 = iArr[1];
        int[] iArr2 = new int[2];
        ViewGroup viewGroup = this.f82069a;
        viewGroup.getLocationOnScreen(iArr2);
        return (viewGroup.getHeight() + iArr2[1]) - i2;
    }

    public final void b() {
        SnackbarItem snackbarItem = this.b;
        if (snackbarItem.getVisibility() == 0) {
            snackbarItem.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setInterpolator(new a(new PointF(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new PointF(1.0f, 1.0f))).setDuration(100L).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new d(this, 1));
        }
    }

    public final void c() {
        ViewGroup viewGroup = this.f82069a;
        SnackbarItem snackbarItem = (SnackbarItem) viewGroup.findViewWithTag("CustomSnackbar");
        if (snackbarItem != null) {
            viewGroup.removeView(snackbarItem);
        }
        Handler handler = f.f82073a;
        b bVar = new b(this, 0);
        b bVar2 = new b(this, 1);
        Handler handler2 = f.f82073a;
        handler2.removeCallbacksAndMessages(null);
        bVar.invoke();
        long j2 = this.f82072e;
        if (j2 != -1) {
            handler2.postDelayed(new in.swiggy.android.widget.multisizemxn.item.e(bVar2, 14), j2);
        }
    }

    public final void d(View view) {
        view.getClass();
        SnackbarItem snackbarItem = this.b;
        if (snackbarItem.getVisibility() == 0) {
            snackbarItem.animate().setDuration(120L).translationY(a(view) - this.f82071d).start();
        }
    }
}
