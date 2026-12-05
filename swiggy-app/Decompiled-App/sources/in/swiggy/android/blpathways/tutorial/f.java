package in.swiggy.android.blpathways.tutorial;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.blpathways.view.BlPathwaysIndicatorView;
import in.swiggy.android.widget.clustercard.itemwidget.x;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30627a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30628c;

    public f(int i2, g gVar) {
        this.b = i2;
        this.f30628c = gVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        BlPathwaysIndicatorView blPathwaysIndicatorView;
        int i10 = this.f30627a;
        int i11 = this.b;
        Object obj = this.f30628c;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                g gVar = (g) obj;
                g.i(i11, gVar);
                ConstraintLayout constraintLayout = gVar.getBinding().b;
                constraintLayout.getClass();
                if (constraintLayout.isLaidOut() && !constraintLayout.isLayoutRequested()) {
                    in.swiggy.android.blpathways.databinding.a aVar = gVar.f30632e;
                    if (aVar != null && (blPathwaysIndicatorView = aVar.x) != null) {
                        in.swiggy.android.utils.toolargetool.d.A(blPathwaysIndicatorView).c();
                    }
                    g.d(gVar);
                } else {
                    constraintLayout.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(gVar, 3));
                }
                break;
            default:
                view.getClass();
                if (view.getHeight() > 0) {
                    ((x) obj).invoke(Integer.valueOf(i11), Integer.valueOf(view.getHeight()));
                }
                break;
        }
    }

    public f(x xVar, int i2) {
        this.f30628c = xVar;
        this.b = i2;
    }
}
