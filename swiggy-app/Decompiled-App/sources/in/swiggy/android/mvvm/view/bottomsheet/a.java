package in.swiggy.android.mvvm.view.bottomsheet;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import com.google.android.exoplayer2.text.pgs.c;
import in.swiggy.android.dash.tracking.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f57960a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f57961c;

    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
        float f3 = this.b;
        boolean z = this.f57961c;
        if (f3 > f2) {
            if (z) {
                return;
            }
            this.f57961c = true;
        } else if (z) {
            this.f57961c = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        n nVar = (n) this.f57960a.b;
        ObservableBoolean observableBoolean = nVar.j0;
        if (i2 == 1) {
            nVar.k0.f(true);
            observableBoolean.f(false);
        } else if (i2 == 4) {
            observableBoolean.f(nVar.i0);
        }
        in.swiggy.android.dash.tracking.header.a aVar = nVar.I0;
        if (Intrinsics.e(nVar.y0, "DELIVERY_DELIVERED") || Intrinsics.e(nVar.y0, "CANCELLED") || Intrinsics.e(nVar.y0, "FAILED") || i2 != 4) {
            aVar.f41275d.f(false);
        } else {
            aVar.f41275d.f(true);
        }
        if (i2 == 3) {
            this.b = 1.0f;
            this.f57961c = false;
        } else if (i2 == 4) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            this.f57961c = true;
        }
    }
}
