package in.swiggy.android.mxn.utils;

import android.view.View;
import in.swiggy.android.mvvm.p;
import in.swiggy.dls.im.componentkit.croutons.cart.MultiSegmentProgressBar;
import in.swiggy.dls.im.componentkit.croutons.cart.q;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements androidx.dynamicanimation.animation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60103a = 0;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(View view, p pVar) {
        this.b = view;
    }

    @Override // androidx.dynamicanimation.animation.e
    public final void a(boolean z) {
        int i2 = this.f60103a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((View) obj).setTag(f.f60106a, null);
                break;
            default:
                MultiSegmentProgressBar multiSegmentProgressBar = ((q) obj).b.f83625i;
                multiSegmentProgressBar.setLayoutTransition(multiSegmentProgressBar.t);
                break;
        }
    }

    public /* synthetic */ e(q qVar) {
        this.b = qVar;
    }
}
