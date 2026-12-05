package in.swiggy.android.fragmentservices.impl;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51565a;
    public final /* synthetic */ l b;

    public /* synthetic */ h(l lVar, int i2) {
        this.f51565a = i2;
        this.b = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f51565a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.D.invoke();
                break;
            default:
                lVar.M();
                break;
        }
    }
}
