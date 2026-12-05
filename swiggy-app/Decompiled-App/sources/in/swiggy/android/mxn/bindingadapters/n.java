package in.swiggy.android.mxn.bindingadapters;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.ui.StyledPlayerView;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StyledPlayerView f58338a;
    public final /* synthetic */ ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58339c;

    public n(StyledPlayerView styledPlayerView, ViewGroup viewGroup, int i2) {
        this.f58338a = styledPlayerView;
        this.b = viewGroup;
        this.f58339c = i2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        this.f58338a.setPlayer(null);
        ViewGroup viewGroup = this.b;
        viewGroup.removeOnAttachStateChangeListener(this);
        viewGroup.setTag(this.f58339c, null);
    }
}
