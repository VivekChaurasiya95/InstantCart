package in.swiggy.android.mvvm.viewmodels.account;

import in.swiggy.android.commons.utils.e0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58008a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f58008a = i2;
        this.b = iVar;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        int i2 = this.f58008a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.v4();
                break;
            default:
                iVar.D.G();
                break;
        }
    }
}
