package in.swiggy.android.mxn.grid.nativemxn;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59449a;
    public final /* synthetic */ GridScrollBarView b;

    public /* synthetic */ d(GridScrollBarView gridScrollBarView, int i2) {
        this.f59449a = i2;
        this.b = gridScrollBarView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f59449a;
        GridScrollBarView gridScrollBarView = this.b;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                gridScrollBarView.setLayoutPerformed(true);
                gridScrollBarView.a();
                gridScrollBarView.b(gridScrollBarView.getScrollPercentage());
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                gridScrollBarView.setLayoutPerformed(true);
                gridScrollBarView.a();
                break;
        }
    }
}
