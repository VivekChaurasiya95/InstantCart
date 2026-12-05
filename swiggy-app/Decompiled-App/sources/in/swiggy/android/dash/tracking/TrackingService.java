package in.swiggy.android.dash.tracking;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/dash/tracking/TrackingService;", "", "peekHeight", "", "setNewPeekHeight", "(I)V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackingService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackingFragment f41206a;
    public in.swiggy.android.navigation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BottomSheetBehavior f41207c;

    public TrackingService(TrackingFragment trackingFragment) {
        trackingFragment.getClass();
        this.f41206a = trackingFragment;
    }

    @Keep
    private final void setNewPeekHeight(int peekHeight) {
        BottomSheetBehavior bottomSheetBehavior = this.f41207c;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.I(peekHeight);
        }
    }

    public final void a(boolean z, boolean z2) {
        View actionView;
        ImageView imageView;
        View actionView2;
        View actionView3;
        ImageView imageView2;
        TrackingFragment trackingFragment = this.f41206a;
        MenuItem menuItem = trackingFragment.T;
        if (!z2) {
            if (menuItem != null) {
                menuItem.setVisible(false);
                return;
            }
            return;
        }
        if (menuItem != null) {
            menuItem.setVisible(true);
        }
        MenuItem menuItem2 = trackingFragment.T;
        if (!z) {
            if (menuItem2 == null || (actionView = menuItem2.getActionView()) == null || (imageView = (ImageView) actionView.findViewById(in.swiggy.android.dash.h.image)) == null) {
                return;
            }
            imageView.setImageResource(in.swiggy.android.dash.g.ic_share_icon);
            return;
        }
        if (menuItem2 != null && (actionView3 = menuItem2.getActionView()) != null && (imageView2 = (ImageView) actionView3.findViewById(in.swiggy.android.dash.h.image)) != null) {
            imageView2.setImageResource(in.swiggy.android.dash.g.ic_share_icon_onboarding);
        }
        MenuItem menuItem3 = trackingFragment.T;
        if (menuItem3 == null || (actionView2 = menuItem3.getActionView()) == null) {
            return;
        }
        actionView2.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.commonsui.bindingadapters.f(2, actionView2, trackingFragment));
    }

    public final void b(String str) {
        str.getClass();
        FragmentActivity activity = this.f41206a.getActivity();
        if (activity != null) {
            q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.getClass();
            if (activity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.expandedImage.ExpandedImageFragment") == null) {
                ExpandedImageFragment expandedImageFragment = new ExpandedImageFragment();
                Bundle bundle = new Bundle();
                bundle.putString("arg_image_array", str);
                bundle.putString("arg_title", null);
                expandedImageFragment.setArguments(bundle);
                q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, expandedImageFragment, "in.swiggy.android.dash.expandedImage.ExpandedImageFragment", 1);
                q1VarBeginTransaction.d("in.swiggy.android.dash.expandedImage.ExpandedImageFragment");
            } else {
                activity.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.expandedImage.ExpandedImageFragment", 0);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }
}
