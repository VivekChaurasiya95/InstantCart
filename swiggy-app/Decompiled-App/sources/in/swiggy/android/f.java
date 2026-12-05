package in.swiggy.android;

import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47606a;
    public final /* synthetic */ RecyclerView b;

    public /* synthetic */ f(RecyclerView recyclerView, int i2) {
        this.f47606a = i2;
        this.b = recyclerView;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f47606a;
        view.getClass();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.f47606a;
        RecyclerView recyclerView = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                WeakHashMap weakHashMap = g.f51602a;
                PopupWindow popupWindow = g.b;
                if (popupWindow != null) {
                    if (popupWindow.isShowing()) {
                        popupWindow.dismiss();
                    }
                    g.b = null;
                }
                recyclerView.removeOnAttachStateChangeListener(this);
                g.f51602a.remove(recyclerView);
                break;
            default:
                in.swiggy.android.instamart_widgets_kit.bindingadapters.f.c(recyclerView);
                break;
        }
    }
}
