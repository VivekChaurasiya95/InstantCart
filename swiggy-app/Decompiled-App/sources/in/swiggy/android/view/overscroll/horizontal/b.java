package in.swiggy.android.view.overscroll.horizontal;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f68296a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68297c;

    public final boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getHistorySize() != 0) {
            float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
            float x = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
            if (Math.abs(x) >= Math.abs(y)) {
                this.f68296a = view.getTranslationX();
                this.b = x;
                this.f68297c = x > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                return true;
            }
        }
        return false;
    }
}
