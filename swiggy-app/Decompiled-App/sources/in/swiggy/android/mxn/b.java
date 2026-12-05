package in.swiggy.android.mxn;

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f58288a;

    public b(e eVar) {
        this.f58288a = eVar;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view == null || outline == null) {
            return;
        }
        float height = view.getHeight();
        float width = view.getWidth();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        e eVar = this.f58288a;
        float f3 = eVar != null ? eVar.f58430a : 0.0f;
        float f4 = eVar != null ? eVar.b : 0.0f;
        float f5 = eVar != null ? eVar.f58431c : 0.0f;
        if (eVar != null) {
            f2 = eVar.f58432d;
        }
        Path pathU = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.u(height, width, f3, f4, f5, f2);
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(pathU);
        } else {
            outline.setConvexPath(pathU);
        }
    }
}
