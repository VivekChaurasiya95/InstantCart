package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f10008a = null;
    public static Field b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f10009c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f10010d = {androidx.core.e.accessibility_custom_action_0, androidx.core.e.accessibility_custom_action_1, androidx.core.e.accessibility_custom_action_2, androidx.core.e.accessibility_custom_action_3, androidx.core.e.accessibility_custom_action_4, androidx.core.e.accessibility_custom_action_5, androidx.core.e.accessibility_custom_action_6, androidx.core.e.accessibility_custom_action_7, androidx.core.e.accessibility_custom_action_8, androidx.core.e.accessibility_custom_action_9, androidx.core.e.accessibility_custom_action_10, androidx.core.e.accessibility_custom_action_11, androidx.core.e.accessibility_custom_action_12, androidx.core.e.accessibility_custom_action_13, androidx.core.e.accessibility_custom_action_14, androidx.core.e.accessibility_custom_action_15, androidx.core.e.accessibility_custom_action_16, androidx.core.e.accessibility_custom_action_17, androidx.core.e.accessibility_custom_action_18, androidx.core.e.accessibility_custom_action_19, androidx.core.e.accessibility_custom_action_20, androidx.core.e.accessibility_custom_action_21, androidx.core.e.accessibility_custom_action_22, androidx.core.e.accessibility_custom_action_23, androidx.core.e.accessibility_custom_action_24, androidx.core.e.accessibility_custom_action_25, androidx.core.e.accessibility_custom_action_26, androidx.core.e.accessibility_custom_action_27, androidx.core.e.accessibility_custom_action_28, androidx.core.e.accessibility_custom_action_29, androidx.core.e.accessibility_custom_action_30, androidx.core.e.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j0 f10011e = new j0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0 f10012f = new l0();

    public static int a(View view, String str, androidx.core.view.accessibility.p pVar) {
        int iA;
        ArrayList arrayListF = f(view);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayListF.size()) {
                int i3 = -1;
                for (int i4 = 0; i4 < 32 && i3 == -1; i4++) {
                    int i5 = f10010d[i4];
                    boolean z = true;
                    for (int i6 = 0; i6 < arrayListF.size(); i6++) {
                        z &= ((androidx.core.view.accessibility.b) arrayListF.get(i6)).a() != i5;
                    }
                    if (z) {
                        i3 = i5;
                    }
                }
                iA = i3;
                break;
            }
            if (TextUtils.equals(str, ((AccessibilityNodeInfo.AccessibilityAction) ((androidx.core.view.accessibility.b) arrayListF.get(i2)).f9878a).getLabel())) {
                iA = ((androidx.core.view.accessibility.b) arrayListF.get(i2)).a();
                break;
            }
            i2++;
        }
        if (iA != -1) {
            androidx.core.view.accessibility.b bVar = new androidx.core.view.accessibility.b(null, iA, str, pVar, null);
            View.AccessibilityDelegate accessibilityDelegateE = e(view);
            b bVar2 = accessibilityDelegateE == null ? null : accessibilityDelegateE instanceof a ? ((a) accessibilityDelegateE).f9864a : new b(accessibilityDelegateE);
            if (bVar2 == null) {
                bVar2 = new b();
            }
            o(view, bVar2);
            l(view, bVar.a());
            f(view).add(bVar);
            i(view, 0);
        }
        return iA;
    }

    public static void b(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        View view2 = (View) view.getParent();
        view2.getClass();
        view2.setTag(androidx.core.viewtree.a.view_tree_disjoint_parent, viewGroup);
    }

    public static f1 c(View view) {
        if (f10008a == null) {
            f10008a = new WeakHashMap();
        }
        f1 f1Var = (f1) f10008a.get(view);
        if (f1Var != null) {
            return f1Var;
        }
        f1 f1Var2 = new f1(view);
        f10008a.put(view, f1Var2);
        return f1Var2;
    }

    public static k2 d(View view, k2 k2Var) {
        WindowInsets windowInsetsG = k2Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? u0.a(view, windowInsetsG) : m0.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return k2.h(view, windowInsetsA);
            }
        }
        return k2Var;
    }

    public static View.AccessibilityDelegate e(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return t0.a(view);
        }
        if (f10009c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f10009c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f10009c = true;
            return null;
        }
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(androidx.core.e.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(androidx.core.e.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(AppCompatEditText appCompatEditText) {
        return Build.VERSION.SDK_INT >= 31 ? v0.a(appCompatEditText) : (String[]) appCompatEditText.getTag(androidx.core.e.tag_on_receive_content_mime_types);
    }

    public static p2 h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return u0.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new p2(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void i(View view, int i2) {
        Object tag;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i3 = androidx.core.e.tag_accessibility_pane_title;
            int i4 = Build.VERSION.SDK_INT;
            Object objA = null;
            if (i4 >= 28) {
                tag = s0.a(view);
            } else {
                tag = view.getTag(i3);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            boolean z = ((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : Barcode.FORMAT_PDF417);
                accessibilityEventObtain.setContentChangeTypes(i2);
                if (z) {
                    List<CharSequence> text = accessibilityEventObtain.getText();
                    int i5 = androidx.core.e.tag_accessibility_pane_title;
                    if (i4 >= 28) {
                        objA = s0.a(view);
                    } else {
                        Object tag2 = view.getTag(i5);
                        if (CharSequence.class.isInstance(tag2)) {
                            objA = tag2;
                        }
                    }
                    text.add((CharSequence) objA);
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i2 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i2);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            List<CharSequence> text2 = accessibilityEventObtain2.getText();
            int i6 = androidx.core.e.tag_accessibility_pane_title;
            if (i4 >= 28) {
                objA = s0.a(view);
            } else {
                Object tag3 = view.getTag(i6);
                if (CharSequence.class.isInstance(tag3)) {
                    objA = tag3;
                }
            }
            text2.add((CharSequence) objA);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static k2 j(View view, k2 k2Var) {
        WindowInsets windowInsetsG = k2Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsB = m0.b(view, windowInsetsG);
            if (!windowInsetsB.equals(windowInsetsG)) {
                return k2.h(view, windowInsetsB);
            }
        }
        return k2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g k(View view, g gVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + gVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return v0.b(view, gVar);
        }
        androidx.core.widget.k kVar = (androidx.core.widget.k) view.getTag(androidx.core.e.tag_on_receive_content_listener);
        y yVar = f10011e;
        if (kVar == null) {
            if (view instanceof y) {
                yVar = (y) view;
            }
            return yVar.a(gVar);
        }
        g gVarA = androidx.core.widget.k.a(view, gVar);
        if (gVarA == null) {
            return null;
        }
        if (view instanceof y) {
            yVar = (y) view;
        }
        return yVar.a(gVarA);
    }

    public static void l(View view, int i2) {
        ArrayList arrayListF = f(view);
        for (int i3 = 0; i3 < arrayListF.size(); i3++) {
            if (((androidx.core.view.accessibility.b) arrayListF.get(i3)).a() == i2) {
                arrayListF.remove(i3);
                return;
            }
        }
    }

    public static void m(View view, androidx.core.view.accessibility.b bVar, String str, androidx.core.view.accessibility.p pVar) {
        b bVar2;
        androidx.core.view.accessibility.b bVar3 = new androidx.core.view.accessibility.b(null, bVar.b, str, pVar, bVar.f9879c);
        View.AccessibilityDelegate accessibilityDelegateE = e(view);
        if (accessibilityDelegateE == null) {
            bVar2 = null;
        } else {
            bVar2 = accessibilityDelegateE instanceof a ? ((a) accessibilityDelegateE).f9864a : new b(accessibilityDelegateE);
        }
        if (bVar2 == null) {
            bVar2 = new b();
        }
        o(view, bVar2);
        l(view, bVar3.a());
        f(view).add(bVar3);
        i(view, 0);
    }

    public static void n(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            t0.b(view, context, iArr, attributeSet, typedArray, i2, 0);
        }
    }

    public static void o(View view, b bVar) {
        if (bVar == null && (e(view) instanceof a)) {
            bVar = new b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(bVar == null ? null : bVar.getBridge());
    }

    public static void p(View view, CharSequence charSequence) {
        new k0(androidx.core.e.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).a(view, charSequence);
        l0 l0Var = f10012f;
        if (charSequence == null) {
            l0Var.f9965a.remove(view);
            view.removeOnAttachStateChangeListener(l0Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(l0Var);
        } else {
            l0Var.f9965a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(l0Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(l0Var);
            }
        }
    }

    public static void q(View view, j1 j1Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            q1.h(view, j1Var);
        } else {
            m1.l(view, j1Var);
        }
    }
}
