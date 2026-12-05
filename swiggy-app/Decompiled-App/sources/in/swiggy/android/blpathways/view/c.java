package in.swiggy.android.blpathways.view;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30684a;
    public final /* synthetic */ l b;

    public /* synthetic */ c(FrameLayout frameLayout, l lVar, int i2) {
        this.f30684a = i2;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f30684a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.invoke();
                break;
            default:
                lVar.invoke();
                break;
        }
    }
}
