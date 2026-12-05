package in.swiggy.android.clusterwidget;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31128a;
    public final /* synthetic */ Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClusterWidget f31130d;

    public /* synthetic */ a(Integer num, int i2, ClusterWidget clusterWidget, int i3) {
        this.f31128a = i3;
        this.b = num;
        this.f31129c = i2;
        this.f31130d = clusterWidget;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f31128a;
        ClusterWidget clusterWidget = this.f31130d;
        int i3 = this.f31129c;
        Integer num = this.b;
        Object objF = com.appsflyer.internal.k.f(valueAnimator);
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) objF).intValue();
                clusterWidget.setAlpha((iIntValue - num.intValue()) / (i3 - num.intValue()));
                ViewGroup.LayoutParams layoutParams = clusterWidget.getLayoutParams();
                if (layoutParams.height != iIntValue) {
                    layoutParams.height = iIntValue;
                    clusterWidget.setLayoutParams(layoutParams);
                }
                break;
            default:
                int iIntValue2 = ((Integer) objF).intValue();
                clusterWidget.setAlpha(((iIntValue2 - num.intValue()) / (i3 - num.intValue())) / 2.0f);
                ViewGroup.LayoutParams layoutParams2 = clusterWidget.getLayoutParams();
                if (layoutParams2.height != iIntValue2) {
                    layoutParams2.height = iIntValue2;
                    clusterWidget.setLayoutParams(layoutParams2);
                }
                break;
        }
    }
}
