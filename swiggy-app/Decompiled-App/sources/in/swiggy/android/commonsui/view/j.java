package in.swiggy.android.commonsui.view;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public interface j {
    default void m1(l lVar) {
        ViewGroup.LayoutParams layoutParams = lVar.d().getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
        lVar.d().getLayoutParams().width = -1;
        lVar.d().setLayoutParams(marginLayoutParams);
        lVar.d().setBackgroundResource(in.swiggy.android.commonsui.ui.h.snackbar_drawable);
    }
}
