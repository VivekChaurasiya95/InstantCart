package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.collection.a1;
import androidx.collection.b1;
import androidx.core.view.accessibility.h;
import androidx.core.view.x0;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends androidx.core.view.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Rect f10074k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.moengage.core.internal.utils.a f10075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final in.swiggy.android.commonsui.ui.fragment.e f10076m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AccessibilityManager f10080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f10081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f10082g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10077a = new Rect();
    public final Rect b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10078c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f10079d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10083h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10084i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10085j = Integer.MIN_VALUE;

    static {
        int i2 = 9;
        f10075l = new com.moengage.core.internal.utils.a(i2);
        f10076m = new in.swiggy.android.commonsui.ui.fragment.e(i2);
    }

    public b(View view) {
        this.f10081f = view;
        this.f10080e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = x0.f10008a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    private void p(int i2) {
        int i3 = this.f10085j;
        if (i3 == i2) {
            return;
        }
        this.f10085j = i2;
        o(i2, 128);
        o(i3, 256);
    }

    public final boolean a(int i2) {
        if (this.f10084i != i2) {
            return false;
        }
        this.f10084i = Integer.MIN_VALUE;
        m(i2, false);
        o(i2, 8);
        return true;
    }

    public final AccessibilityEvent b(int i2, int i3) {
        View view = this.f10081f;
        if (i2 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i3);
        androidx.core.view.accessibility.e eVarI = i(i2);
        accessibilityEventObtain2.getText().add(eVarI.h());
        AccessibilityNodeInfo accessibilityNodeInfo = eVarI.f9883a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            kotlinx.io.a.s("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            return null;
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        accessibilityEventObtain2.setSource(view, i2);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final androidx.core.view.accessibility.e c(int i2) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        androidx.core.view.accessibility.e eVar = new androidx.core.view.accessibility.e(accessibilityNodeInfoObtain);
        eVar.s(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        eVar.n("android.view.View");
        Rect rect = f10074k;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        eVar.b = -1;
        View view = this.f10081f;
        accessibilityNodeInfoObtain.setParent(view);
        l(i2, eVar);
        if (eVar.h() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            kotlinx.io.a.s("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        Rect rect2 = this.b;
        eVar.g(rect2);
        if (rect2.equals(rect)) {
            kotlinx.io.a.s("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            kotlinx.io.a.s("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((actions & 128) != 0) {
            kotlinx.io.a.s("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        eVar.f9884c = i2;
        accessibilityNodeInfoObtain.setSource(view, i2);
        if (this.f10083h == i2) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            eVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            eVar.a(64);
        }
        boolean z = this.f10084i == i2;
        if (z) {
            eVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            eVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z);
        int[] iArr = this.f10079d;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f10077a;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            eVar.g(rect3);
            if (eVar.b != -1) {
                androidx.core.view.accessibility.e eVar2 = new androidx.core.view.accessibility.e(AccessibilityNodeInfo.obtain());
                for (int i3 = eVar.b; i3 != -1; i3 = eVar2.b) {
                    eVar2.b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = eVar2.f9883a;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    l(i3, eVar2);
                    eVar2.g(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f10078c;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = eVar.f9883a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo2.setVisibleToUser(true);
                    }
                }
            }
        }
        return eVar;
    }

    public final boolean d(MotionEvent motionEvent) {
        AccessibilityManager accessibilityManager = this.f10080e;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iE = e(motionEvent.getX(), motionEvent.getY());
            p(iE);
            return iE != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f10085j == Integer.MIN_VALUE) {
            return false;
        }
        p(Integer.MIN_VALUE);
        return true;
    }

    public abstract int e(float f2, float f3);

    public abstract void f(ArrayList arrayList);

    public final void g(int i2) {
        View view;
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.f10080e.isEnabled() || (parent = (view = this.f10081f).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventB = b(i2, Barcode.FORMAT_PDF417);
        accessibilityEventB.setContentChangeTypes(0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventB);
    }

    @Override // androidx.core.view.b
    public final h getAccessibilityNodeProvider(View view) {
        if (this.f10082g == null) {
            this.f10082g = new a(this);
        }
        return this.f10082g;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    public final boolean h(int i2, Rect rect) {
        int i3;
        Object obj;
        androidx.core.view.accessibility.e eVar;
        ArrayList arrayList = new ArrayList();
        f(arrayList);
        a1 a1Var = new a1(0);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            a1Var.d(((Integer) arrayList.get(i4)).intValue(), c(((Integer) arrayList.get(i4)).intValue()));
        }
        int i5 = this.f10084i;
        int iC = Integer.MIN_VALUE;
        androidx.core.view.accessibility.e eVar2 = i5 == Integer.MIN_VALUE ? null : (androidx.core.view.accessibility.e) a1Var.b(i5);
        com.moengage.core.internal.utils.a aVar = f10075l;
        in.swiggy.android.commonsui.ui.fragment.e eVar3 = f10076m;
        View view = this.f10081f;
        int i6 = -1;
        if (i2 == 1 || i2 == 2) {
            WeakHashMap weakHashMap = x0.f10008a;
            boolean z = view.getLayoutDirection() == 1;
            eVar3.getClass();
            int iE = a1Var.e();
            ArrayList arrayList2 = new ArrayList(iE);
            for (int i7 = 0; i7 < iE; i7++) {
                arrayList2.add((androidx.core.view.accessibility.e) a1Var.f(i7));
            }
            Collections.sort(arrayList2, new c(z, aVar));
            if (i2 == 1) {
                i3 = 0;
                int size = arrayList2.size();
                if (eVar2 != null) {
                    size = arrayList2.indexOf(eVar2);
                }
                int i8 = size - 1;
                obj = i8 >= 0 ? arrayList2.get(i8) : null;
            } else {
                if (i2 != 2) {
                    com.google.gson.internal.c.t("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                    return false;
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (eVar2 == null ? -1 : arrayList2.lastIndexOf(eVar2)) + 1;
                obj = iLastIndexOf < size2 ? arrayList2.get(iLastIndexOf) : null;
                i3 = 0;
            }
            eVar = (androidx.core.view.accessibility.e) obj;
        } else {
            if (i2 != 17 && i2 != 33 && i2 != 66 && i2 != 130) {
                com.google.gson.internal.c.t("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            Rect rect2 = new Rect();
            int i9 = this.f10084i;
            if (i9 != Integer.MIN_VALUE) {
                i(i9).g(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i2 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i2 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i2 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i2 != 130) {
                        com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i2 == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i2 == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i2 == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i2 != 130) {
                    com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    return false;
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            eVar3.getClass();
            int iE2 = a1Var.e();
            Rect rect4 = new Rect();
            eVar = null;
            for (int i10 = 0; i10 < iE2; i10++) {
                androidx.core.view.accessibility.e eVar4 = (androidx.core.view.accessibility.e) a1Var.f(i10);
                if (eVar4 != eVar2) {
                    aVar.getClass();
                    eVar4.g(rect4);
                    if (in.swiggy.android.restaurantlistingpage.repeatitems.e.u(i2, rect2, rect4)) {
                        if (!in.swiggy.android.restaurantlistingpage.repeatitems.e.u(i2, rect2, rect3) || in.swiggy.android.restaurantlistingpage.repeatitems.e.g(i2, rect2, rect4, rect3)) {
                            rect3.set(rect4);
                            eVar = eVar4;
                        } else if (!in.swiggy.android.restaurantlistingpage.repeatitems.e.g(i2, rect2, rect3, rect4)) {
                            int iX = in.swiggy.android.restaurantlistingpage.repeatitems.e.x(i2, rect2, rect4);
                            int iZ = in.swiggy.android.restaurantlistingpage.repeatitems.e.z(i2, rect2, rect4);
                            int i11 = (iZ * iZ) + (iX * 13 * iX);
                            int iX2 = in.swiggy.android.restaurantlistingpage.repeatitems.e.x(i2, rect2, rect3);
                            int iZ2 = in.swiggy.android.restaurantlistingpage.repeatitems.e.z(i2, rect2, rect3);
                            if (i11 < (iZ2 * iZ2) + (iX2 * 13 * iX2)) {
                                rect3.set(rect4);
                                eVar = eVar4;
                            }
                        }
                    }
                }
            }
            i3 = 0;
        }
        androidx.core.view.accessibility.e eVar5 = eVar;
        if (eVar5 != null) {
            if (a1Var.f2099a) {
                b1.a(a1Var);
            }
            int i12 = a1Var.f2101d;
            for (int i13 = i3; i13 < i12; i13++) {
                if (a1Var.f2100c[i13] == eVar5) {
                    i6 = i13;
                    break;
                }
            }
            iC = a1Var.c(i6);
        }
        return n(iC);
    }

    public final androidx.core.view.accessibility.e i(int i2) {
        if (i2 != -1) {
            return c(i2);
        }
        View view = this.f10081f;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        androidx.core.view.accessibility.e eVar = new androidx.core.view.accessibility.e(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = x0.f10008a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        f(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            kotlinx.io.a.s("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            eVar.f9883a.addChild(view, ((Integer) arrayList.get(i3)).intValue());
        }
        return eVar;
    }

    public abstract boolean j(int i2, int i3, Bundle bundle);

    public void k(androidx.core.view.accessibility.e eVar) {
    }

    public abstract void l(int i2, androidx.core.view.accessibility.e eVar);

    public void m(int i2, boolean z) {
    }

    public final boolean n(int i2) {
        int i3;
        View view = this.f10081f;
        if ((!view.isFocused() && !view.requestFocus()) || (i3 = this.f10084i) == i2) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            a(i3);
        }
        if (i2 == Integer.MIN_VALUE) {
            return false;
        }
        this.f10084i = i2;
        m(i2, true);
        o(i2, 8);
        return true;
    }

    public final void o(int i2, int i3) {
        View view;
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.f10080e.isEnabled() || (parent = (view = this.f10081f).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, b(i2, i3));
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        k(eVar);
    }
}
