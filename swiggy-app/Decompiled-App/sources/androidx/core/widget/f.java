package androidx.core.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10065a;

    public /* synthetic */ f(int i2) {
        this.f10065a = i2;
    }

    @Override // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f10065a) {
            case 0:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        int scrollRange;
        switch (this.f10065a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                eVar.n(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    eVar.y(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                        eVar.b(androidx.core.view.accessibility.b.n);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                        eVar.b(androidx.core.view.accessibility.b.p);
                    }
                    break;
                }
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.p(null);
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.p(null);
                break;
            case 3:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.j(androidx.core.view.accessibility.b.f9870f);
                eVar.o(false);
                break;
            case 4:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.j(androidx.core.view.accessibility.b.f9869e);
                eVar.f9883a.setFocusable(false);
                break;
            case 5:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.w("Link");
                eVar.o(true);
                break;
            case 6:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.p(null);
                eVar.y(false);
                break;
            default:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.p(null);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    @Override // androidx.core.view.b
    public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        int iMin;
        switch (this.f10065a) {
            case 0:
                if (super.performAccessibilityAction(view, i2, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    int height = nestedScrollView.getHeight();
                    Rect rect = new Rect();
                    if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                        height = rect.height();
                    }
                    if (i2 == 4096) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.u(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i2 == 8192 || i2 == 16908344) {
                        int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                        if (iMax != nestedScrollView.getScrollY()) {
                            nestedScrollView.u(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i2 == 16908346) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.u(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.performAccessibilityAction(view, i2, bundle);
        }
    }
}
