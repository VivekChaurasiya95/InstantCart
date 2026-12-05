package in.swiggy.android.activities;

import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29844a;
    public final /* synthetic */ DeepLinkActivity b;

    public /* synthetic */ h(DeepLinkActivity deepLinkActivity, int i2) {
        this.f29844a = i2;
        this.b = deepLinkActivity;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.f29844a;
        DeepLinkActivity deepLinkActivity = this.b;
        obj.getClass();
        switch (i2) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    int i3 = DeepLinkActivity.P;
                    deepLinkActivity.r1();
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    int i4 = DeepLinkActivity.P;
                    deepLinkActivity.r1();
                }
                break;
        }
    }
}
