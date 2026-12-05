package in.swiggy.android.blpathways.view;

import androidx.core.view.z;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30682a;
    public final /* synthetic */ AdaptiveBlPathwaysTabRow b;

    public /* synthetic */ a(AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow, int i2) {
        this.f30682a = i2;
        this.b = adaptiveBlPathwaysTabRow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f30682a;
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = this.b;
        switch (i2) {
            case 0:
                if (adaptiveBlPathwaysTabRow.f30655g == adaptiveBlPathwaysTabRow.f30654f) {
                    adaptiveBlPathwaysTabRow.q();
                    n nVar = adaptiveBlPathwaysTabRow.f30656h;
                    if (nVar != null) {
                        nVar.c();
                    }
                }
                break;
            default:
                adaptiveBlPathwaysTabRow.n = false;
                if (adaptiveBlPathwaysTabRow.getVisibility() == 0) {
                    z.a(adaptiveBlPathwaysTabRow, new androidx.camera.core.impl.utils.futures.j(27, adaptiveBlPathwaysTabRow, adaptiveBlPathwaysTabRow));
                    break;
                }
                break;
        }
    }
}
