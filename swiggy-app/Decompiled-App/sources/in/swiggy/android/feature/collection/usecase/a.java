package in.swiggy.android.feature.collection.usecase;

import android.widget.FrameLayout;
import in.swiggy.android.feature.collection.CollectionActivity;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48242a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f48242a = i2;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        int i2 = this.f48242a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                FrameLayout frameLayoutB = cVar.b();
                CollectionActivity collectionActivity = cVar.f48246a;
                if (frameLayoutB != null) {
                    frameLayoutB.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                FrameLayout frameLayoutB2 = cVar.b();
                if (frameLayoutB2 != null) {
                    frameLayoutB2.setVisibility(8);
                }
                in.swiggy.android.commonapp.databinding.b bVar = collectionActivity.C;
                if (bVar != null && (frameLayout = bVar.z) != null) {
                    frameLayout.setVisibility(0);
                }
                com.facebook.appevents.c.b0(collectionActivity.getWindow(), true);
                in.swiggy.android.swiggylynx.utils.e.f66058a.remove("brand_of_the_day");
                break;
            default:
                cVar.f48246a.startPostponedEnterTransition();
                break;
        }
    }
}
