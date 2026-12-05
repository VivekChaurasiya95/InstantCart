package in.swiggy.android.widget.clustercard.itemwidget;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69371a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f69371a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f69371a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = ItemWidgetListItemComponent.f69320e;
                ((ItemWidgetReXStoreViewModel$setActionButton$button$2) ((c) obj).f69357a).invoke();
                break;
            default:
                int i4 = ItemPassClusterCardComponent.f69316e;
                ((in.swiggy.android.instamart_widgets.userpasswidget.f) ((in.swiggy.android.instamart_widgets_kit.userpasswidget.a) obj)).U3();
                break;
        }
    }
}
