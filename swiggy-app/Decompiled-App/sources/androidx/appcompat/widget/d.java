package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f645a;
    public final /* synthetic */ ActionBarOverlayLayout b;

    public /* synthetic */ d(ActionBarOverlayLayout actionBarOverlayLayout, int i2) {
        this.f645a = i2;
        this.b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f645a;
        ActionBarOverlayLayout actionBarOverlayLayout = this.b;
        switch (i2) {
            case 0:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.w = actionBarOverlayLayout.f543d.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(actionBarOverlayLayout.x);
                break;
            default:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.w = actionBarOverlayLayout.f543d.animate().translationY(-actionBarOverlayLayout.f543d.getHeight()).setListener(actionBarOverlayLayout.x);
                break;
        }
    }
}
