package in.swiggy.android.doeventdetail.ui;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.d1;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;
import in.swiggy.android.imPdp.PdpState;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47048a;
    public final /* synthetic */ DaggerAppCompatActivity b;

    public /* synthetic */ b(DaggerAppCompatActivity daggerAppCompatActivity, int i2) {
        this.f47048a = i2;
        this.b = daggerAppCompatActivity;
    }

    @Override // androidx.fragment.app.d1
    public final void onBackStackChanged() {
        in.swiggy.android.doeventdetail.viewmodels.b bVar;
        String str;
        in.swiggy.android.dorestaurantdetail.viewmodels.c cVar;
        String str2;
        Fragment fragmentPrevious;
        int i2 = this.f47048a;
        String str3 = "";
        DaggerAppCompatActivity daggerAppCompatActivity = this.b;
        switch (i2) {
            case 0:
                EventsDetailActivity eventsDetailActivity = (EventsDetailActivity) daggerAppCompatActivity;
                int i3 = EventsDetailActivity.f47043m;
                in.swiggy.android.doeventdetail.databinding.a aVar = eventsDetailActivity.f47045l;
                if (aVar == null) {
                    Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                    throw null;
                }
                FrameLayout frameLayout = aVar.w;
                Integer numValueOf = frameLayout != null ? Integer.valueOf(frameLayout.getId()) : null;
                if (numValueOf != null) {
                    Fragment fragmentFindFragmentById = eventsDetailActivity.getSupportFragmentManager().findFragmentById(numValueOf.intValue());
                    EventsDetailFragment eventsDetailFragment = fragmentFindFragmentById instanceof EventsDetailFragment ? (EventsDetailFragment) fragmentFindFragmentById : null;
                    if (eventsDetailFragment != null && (bVar = (in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()) != null && (str = bVar.C0) != null) {
                        str3 = str;
                    }
                    eventsDetailActivity.f47044k = str3;
                    return;
                }
                return;
            case 1:
                DineoutRestaurantDetailActivity dineoutRestaurantDetailActivity = (DineoutRestaurantDetailActivity) daggerAppCompatActivity;
                int i4 = DineoutRestaurantDetailActivity.n;
                FrameLayout frameLayout2 = dineoutRestaurantDetailActivity.C0().w;
                Integer numValueOf2 = frameLayout2 != null ? Integer.valueOf(frameLayout2.getId()) : null;
                if (numValueOf2 != null) {
                    Fragment fragmentFindFragmentById2 = dineoutRestaurantDetailActivity.getSupportFragmentManager().findFragmentById(numValueOf2.intValue());
                    DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = fragmentFindFragmentById2 instanceof DineoutRestaurantDetailFragment ? (DineoutRestaurantDetailFragment) fragmentFindFragmentById2 : null;
                    if (dineoutRestaurantDetailFragment != null && (cVar = (in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment.u1()) != null && (str2 = cVar.c0) != null) {
                        str3 = str2;
                    }
                    dineoutRestaurantDetailActivity.f47234k = str3;
                    return;
                }
                return;
            default:
                IMPdpActivity iMPdpActivity = (IMPdpActivity) daggerAppCompatActivity;
                int i5 = IMPdpActivity.C;
                List<Fragment> fragments = iMPdpActivity.getSupportFragmentManager().getFragments();
                fragments.getClass();
                ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        fragmentPrevious = listIterator.previous();
                        Fragment fragment = fragmentPrevious;
                        if (!(fragment instanceof IMPdpFragment) || !((IMPdpFragment) fragment).isAdded()) {
                        }
                    } else {
                        fragmentPrevious = null;
                    }
                }
                IMPdpFragment iMPdpFragment = fragmentPrevious instanceof IMPdpFragment ? (IMPdpFragment) fragmentPrevious : null;
                if (iMPdpFragment != null) {
                    iMPdpActivity.Y0(iMPdpFragment.p0 ? PdpState.POPUP : PdpState.FULL_SCREEN);
                    return;
                }
                return;
        }
    }
}
