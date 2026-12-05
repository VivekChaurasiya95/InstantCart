package in.swiggy.dls.im.componentkit.croutons.cart;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83574a;
    public final /* synthetic */ int b;

    public /* synthetic */ p(int i2, int i3) {
        this.f83574a = i3;
        this.b = i2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f83574a;
        int i11 = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i11;
                    view.setLayoutParams(layoutParams);
                    view.requestLayout();
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = i11;
                    view.setLayoutParams(layoutParams2);
                    view.requestLayout();
                }
                break;
        }
    }
}
