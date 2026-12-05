package in.swiggy.android.dinersone.viewmodel.scenes;

import in.swiggy.android.discovery.viewmodels.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41614a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f41615c;

    public /* synthetic */ e(i iVar, String str, int i2) {
        this.f41614a = i2;
        this.b = iVar;
        this.f41615c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f41614a;
        String str = this.f41615c;
        i iVar = this.b;
        switch (i2) {
            case 0:
                r rVar = (r) iVar.t.b;
                if (rVar != null) {
                    rVar.s2(str);
                }
                break;
            default:
                r rVar2 = (r) iVar.t.b;
                if (rVar2 != null) {
                    rVar2.s2(str);
                }
                break;
        }
    }
}
