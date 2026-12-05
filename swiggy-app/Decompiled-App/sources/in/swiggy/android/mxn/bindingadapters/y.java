package in.swiggy.android.mxn.bindingadapters;

import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58366a;
    public final /* synthetic */ CardView b;

    public /* synthetic */ y(CardView cardView, int i2) {
        this.f58366a = i2;
        this.b = cardView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f58366a;
        CardView cardView = this.b;
        switch (i2) {
            case 0:
                cardView.setRadius(cardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                break;
            default:
                int height = cardView.getHeight();
                if (height == 0) {
                    height = (int) cardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_60dp);
                }
                cardView.setRadius(height / 2.0f);
                break;
        }
    }
}
