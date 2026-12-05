package in.swiggy.dls.componentkit.vegmode;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VegModeView f82269a;

    public e(VegModeView vegModeView) {
        this.f82269a = vegModeView;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        view.getClass();
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        eVar.D(this.f82269a.getAccessibilityHint());
    }
}
