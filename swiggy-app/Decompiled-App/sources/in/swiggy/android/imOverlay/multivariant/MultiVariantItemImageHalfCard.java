package in.swiggy.android.imOverlay.multivariant;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.imOverlay.databinding.i;
import in.swiggy.android.imOverlay.f;
import in.swiggy.android.imOverlay.multivariant.viewmodel.h;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/imOverlay/multivariant/MultiVariantItemImageHalfCard;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imOverlay/multivariant/viewmodel/h;", "Lin/swiggy/android/imOverlay/databinding/i;", "Lin/swiggy/android/listingkit/interfaces/h;", "<init>", "()V", "in/swiggy/android/widgetlist/menufooter/di/a", "instamart-overlay"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiVariantItemImageHalfCard extends BaseBottomSheetDialogFragment<h, i> implements in.swiggy.android.listingkit.interfaces.h {
    public static final /* synthetic */ int Z1 = 0;

    public MultiVariantItemImageHalfCard() {
        super(f.multivariant_halfcard, q.a(h.class));
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        List<Fragment> fragments = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.getFragments();
        if ((fragments != null ? fragments.size() : 0) <= 1) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        } else {
            dismissAllowingStateLoss();
        }
        return true;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("imageId") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(EntityTileTextContainer.TITLE) : null;
        if (string != null) {
            ((h) E1()).S3(string);
        }
        if (string2 != null) {
            ((h) E1()).R3().f(string2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        super.onDestroy();
        FragmentActivity activity2 = getActivity();
        List<Fragment> fragments = null;
        List<Fragment> fragments2 = (activity2 == null || (supportFragmentManager2 = activity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager2.getFragments();
        boolean z = false;
        if ((fragments2 != null ? fragments2.size() : 0) <= 0) {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.finish();
                return;
            }
            return;
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (supportFragmentManager = activity4.getSupportFragmentManager()) != null) {
            fragments = supportFragmentManager.getFragments();
        }
        if ((fragments != null ? fragments.size() : 0) <= 1) {
            if (fragments2 != null && fragments2.contains(this)) {
                z = true;
            }
            if (!z || (activity = getActivity()) == null) {
                return;
            }
            activity.finish();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((i) D1()).Z((h) E1());
    }
}
