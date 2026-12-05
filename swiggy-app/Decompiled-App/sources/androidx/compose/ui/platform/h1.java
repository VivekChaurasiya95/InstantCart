package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.runtime.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class h1 {
    public static final int a(View view, int i2) {
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i2);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i4 = i3;
            }
            i3++;
            Object objI0 = com.google.android.play.core.appupdate.b.i0(view);
            view = objI0 instanceof View ? (View) objI0 : null;
        }
        return i4;
    }

    public static final View b(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(a(view, R.id.view_tree_lifecycle_owner), a(view, androidx.savedstate.a.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i2 = 0;
        View view3 = view2;
        while (view != null) {
            if (i2 == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (c(view) == null) {
                i2++;
                Object objI0 = com.google.android.play.core.appupdate.b.i0(view);
                View view4 = view2;
                view2 = view;
                view = objI0 instanceof View ? (View) objI0 : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static final g1 c(View view) {
        Object tag = view.getTag(androidx.compose.ui.s.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (g1) weakReference.get();
        }
        return null;
    }
}
