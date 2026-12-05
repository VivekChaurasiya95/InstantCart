package in.swiggy.android.dinersone.ui.scenes;

import android.widget.FrameLayout;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.databinding.e0;
import in.swiggy.android.dinersone.viewmodel.scenes.i;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41578a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ d(BaseFragment baseFragment, int i2) {
        this.f41578a = i2;
        this.b = baseFragment;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = this.f41578a;
        BaseFragment baseFragment = this.b;
        switch (i2) {
            case 0:
                DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) baseFragment;
                ((i) dineoutScenesFragment.u1()).u2.f(true);
                FrameLayout frameLayout = ((e0) dineoutScenesFragment.t1()).x;
                frameLayout.getClass();
                androidx.work.impl.utils.a.f(frameLayout, false);
                break;
            default:
                FrameLayout frameLayout2 = ((in.swiggy.android.doeventdetail.databinding.b) ((EventsDetailFragment) baseFragment).t1()).x;
                frameLayout2.getClass();
                androidx.work.impl.utils.a.f(frameLayout2, false);
                break;
        }
    }
}
