package in.swiggy.android.mxn.bindingadapters;

import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.dls.im.componentkit.BottomCropLottieView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements com.airbnb.lottie.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58367a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z(Object obj, int i2) {
        this.f58367a = i2;
        this.b = obj;
    }

    @Override // com.airbnb.lottie.a0
    public final void a(com.airbnb.lottie.j jVar) {
        int i2 = this.f58367a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((x) obj).invoke();
                break;
            case 1:
                ((in.swiggy.android.payment.utility.placeorder.e) obj).invoke();
                break;
            case 2:
                ContextualTriggerView contextualTriggerView = (ContextualTriggerView) obj;
                int i3 = ContextualTriggerView.f68150k;
                int iWidth = jVar.f14299k.width();
                int iHeight = jVar.f14299k.height();
                contextualTriggerView.f68156g.A.getLayoutParams().width = (int) ((((double) iWidth) / (((double) iHeight) * 1.0d)) * ((double) contextualTriggerView.f68156g.A.getHeight()));
                break;
            default:
                int i4 = BottomCropLottieView.o;
                jVar.getClass();
                ((BottomCropLottieView) obj).q(jVar);
                break;
        }
    }
}
