package in.swiggy.android.compose.search.result.overlays;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.animation.core.p1;
import androidx.compose.runtime.h1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37160a;
    public final /* synthetic */ AccessibilityManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37161c;

    public /* synthetic */ y(AccessibilityManager accessibilityManager, h1 h1Var, int i2) {
        this.f37160a = i2;
        this.b = accessibilityManager;
        this.f37161c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37160a;
        final int i3 = 1;
        final h1 h1Var = this.f37161c;
        final AccessibilityManager accessibilityManager = this.b;
        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
        switch (i2) {
            case 0:
                d0Var.getClass();
                final int i4 = 0;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: in.swiggy.android.compose.search.result.overlays.z
                    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                    public final void onTouchExplorationStateChanged(boolean z) {
                        int i5 = i4;
                        h1 h1Var2 = h1Var;
                        switch (i5) {
                            case 0:
                                h1Var2.setValue(Boolean.valueOf(z));
                                break;
                            default:
                                h1Var2.setValue(Boolean.valueOf(z));
                                break;
                        }
                    }
                };
                if (accessibilityManager != null) {
                    accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                }
                return new androidx.activity.compose.l(12, accessibilityManager, touchExplorationStateChangeListener);
            case 1:
                d0Var.getClass();
                if (accessibilityManager == null) {
                    return new p1(1);
                }
                AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: in.swiggy.android.search.query.compose.k
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        h1Var.setValue(Boolean.valueOf(z && accessibilityManager.isTouchExplorationEnabled()));
                    }
                };
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener2 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: in.swiggy.android.search.query.compose.l
                    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                    public final void onTouchExplorationStateChanged(boolean z) {
                        h1Var.setValue(Boolean.valueOf(accessibilityManager.isEnabled() && z));
                    }
                };
                accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener2);
                return new androidx.compose.animation.e(3, accessibilityManager, accessibilityStateChangeListener, touchExplorationStateChangeListener2);
            case 2:
                d0Var.getClass();
                AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener2 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: in.swiggy.android.widget.animated.carousel.compose.l
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        h1Var.setValue(Boolean.valueOf(z));
                    }
                };
                if (accessibilityManager != null) {
                    accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener2);
                }
                return new androidx.activity.compose.l(18, accessibilityManager, accessibilityStateChangeListener2);
            default:
                d0Var.getClass();
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener3 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: in.swiggy.android.compose.search.result.overlays.z
                    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
                    public final void onTouchExplorationStateChanged(boolean z) {
                        int i5 = i3;
                        h1 h1Var2 = h1Var;
                        switch (i5) {
                            case 0:
                                h1Var2.setValue(Boolean.valueOf(z));
                                break;
                            default:
                                h1Var2.setValue(Boolean.valueOf(z));
                                break;
                        }
                    }
                };
                if (accessibilityManager != null) {
                    accessibilityManager.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener3);
                }
                return new androidx.activity.compose.l(23, accessibilityManager, touchExplorationStateChangeListener3);
        }
    }
}
