package in.swiggy.dls.componentkit.transitioningsearchbar.views;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import in.swiggy.dls.componentkit.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f82227a;
    public final /* synthetic */ BusinessLineIndicator b;

    public a(float f2, BusinessLineIndicator businessLineIndicator) {
        this.f82227a = f2;
        this.b = businessLineIndicator;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        view.getClass();
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        float f2 = this.f82227a;
        BusinessLineIndicator businessLineIndicator = this.b;
        accessibilityNodeInfo.setText(f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? businessLineIndicator.getContext().getString(l.dls_ck_search_in, businessLineIndicator.getText()) : businessLineIndicator.getContext().getString(l.dls_ck_searching_in, businessLineIndicator.getText()));
    }
}
