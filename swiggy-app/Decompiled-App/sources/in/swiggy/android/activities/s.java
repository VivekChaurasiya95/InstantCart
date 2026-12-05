package in.swiggy.android.activities;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29869a;
    public final /* synthetic */ HomeActivity b;

    public /* synthetic */ s(HomeActivity homeActivity, int i2) {
        this.f29869a = i2;
        this.b = homeActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f29869a;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = HomeActivity.r2;
                homeActivity.a1();
                break;
            default:
                int i4 = HomeActivity.r2;
                homeActivity.O1();
                break;
        }
    }
}
