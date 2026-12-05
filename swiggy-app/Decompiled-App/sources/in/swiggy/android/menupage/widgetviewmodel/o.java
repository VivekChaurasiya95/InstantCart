package in.swiggy.android.menupage.widgetviewmodel;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57065a;
    public final /* synthetic */ q b;

    public /* synthetic */ o(q qVar, int i2) {
        this.f57065a = i2;
        this.b = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f57065a;
        q qVar = this.b;
        switch (i2) {
            case 0:
                ((MenuFilterBadgeViewModelV5$createVegToggleViewModel$1) qVar.b).invoke(0, qVar.f57068c);
                break;
            default:
                ((MenuFilterBadgeViewModelV5$createVegToggleViewModel$1) qVar.b).invoke(0, qVar.f57068c);
                break;
        }
    }
}
