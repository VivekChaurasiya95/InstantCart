package in.swiggy.android.customisationsheets.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements View.OnFocusChangeListener {
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (!z) {
            ViewParent parent = view.getParent();
            parent.getClass();
            ((ViewGroup) parent).setBackgroundResource(in.swiggy.android.customisationsheets.c.rounded_corner_gray_border);
        } else {
            view.getClass();
            AppCompatEditText appCompatEditText = (AppCompatEditText) view;
            appCompatEditText.post(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 8));
            ViewParent parent2 = appCompatEditText.getParent();
            parent2.getClass();
            ((ViewGroup) parent2).setBackgroundResource(in.swiggy.android.customisationsheets.c.rounded_corner_orange_border);
        }
    }
}
