package in.swiggy.android.widget.commons.bindingadapters;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import com.payu.threedsui.constants.UIConstant;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69525a;
    public final /* synthetic */ View b;

    public /* synthetic */ d(View view, int i2) {
        this.f69525a = i2;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i2 = this.f69525a;
        View view = this.b;
        switch (i2) {
            case 0:
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(UIConstant.DOUBLE_CLICK_TIME_INTERVAL).setInterpolator(new DecelerateInterpolator(2.0f)).start();
                break;
            default:
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(4000L).setInterpolator(new DecelerateInterpolator(2.0f)).start();
                break;
        }
        return true;
    }
}
