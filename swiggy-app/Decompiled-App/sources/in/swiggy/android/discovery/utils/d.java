package in.swiggy.android.discovery.utils;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        view.removeOnAttachStateChangeListener(this);
        if (in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a == view) {
            ((ComposeView) view).e();
            in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a = null;
        }
    }
}
