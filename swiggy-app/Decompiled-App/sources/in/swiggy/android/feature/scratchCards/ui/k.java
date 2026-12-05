package in.swiggy.android.feature.scratchCards.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f50111a;
    public final /* synthetic */ androidx.camera.core.imagecapture.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f50113d;

    public k(View view, androidx.camera.core.imagecapture.k kVar, boolean z, boolean z2) {
        this.f50111a = view;
        this.b = kVar;
        this.f50112c = z;
        this.f50113d = z2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) this.b.f1365c;
        View view = this.f50111a;
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        FrameLayout frameLayout = hVar.E;
        frameLayout.getClass();
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar == null) {
            return;
        }
        if (!this.f50112c) {
            frameLayout.setLayoutParams(eVar);
            return;
        }
        eVar.f9453i = -1;
        eVar.f9454j = hVar.z.getId();
        eVar.f9456l = -1;
        if (this.f50113d) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = hVar.f10142e.getResources().getDimensionPixelSize(in.swiggy.android.commonapp.f.dimen_75dp);
        } else {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = hVar.f10142e.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_54dp);
        }
        frameLayout.setLayoutParams(eVar);
    }
}
