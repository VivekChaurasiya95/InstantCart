package in.swiggy.dls.componentkit.snackbar.helpers;

import android.graphics.PointF;
import android.view.ViewGroup;
import in.swiggy.dls.componentkit.snackbar.datamodels.SnackbarItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82066a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f82066a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f82066a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                SnackbarItem snackbarItem = eVar.b;
                snackbarItem.setVisibility(0);
                snackbarItem.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                snackbarItem.setTag("CustomSnackbar");
                eVar.f82069a.addView(snackbarItem);
                ViewGroup.LayoutParams layoutParams = snackbarItem.getLayoutParams();
                layoutParams.getClass();
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = eVar.a(eVar.f82070c);
                snackbarItem.animate().alpha(1.0f).setDuration(120L).setInterpolator(new a(new PointF(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new PointF(0.2f, 1.0f))).translationY(-(eVar.f82071d + snackbarItem.getHeight())).setListener(new d(eVar, 0)).start();
                break;
            case 1:
                eVar.b();
                break;
            default:
                eVar.b();
                break;
        }
        return Unit.f87273a;
    }
}
