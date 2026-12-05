package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74328a;
    public final /* synthetic */ d b;

    public /* synthetic */ v(d dVar, int i2) {
        this.f74328a = i2;
        this.b = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f74328a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                ((x) dVar).k1(view);
                break;
            case 1:
                ((c0) dVar).k1(view);
                break;
            case 2:
                ((h1) dVar).k1(view);
                break;
            case 3:
                ((q1) dVar).k1(view);
                break;
            default:
                ((h2) dVar).B2();
                break;
        }
    }
}
