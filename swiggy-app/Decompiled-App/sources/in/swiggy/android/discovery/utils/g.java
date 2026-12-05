package in.swiggy.android.discovery.utils;

import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f43187a = new androidx.compose.runtime.internal.f(new androidx.compose.animation.graphics.res.e(5), false, 2111412780);
    public static int b;

    public static boolean a(FragmentManager fragmentManager) {
        Fragment fragmentPrevious;
        fragmentManager.getClass();
        if (!fragmentManager.isDestroyed()) {
            List<Fragment> fragments = fragmentManager.getFragments();
            fragments.getClass();
            ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
            do {
                if (!listIterator.hasPrevious()) {
                    fragmentPrevious = null;
                    break;
                }
                fragmentPrevious = listIterator.previous();
            } while (Intrinsics.e(fragmentPrevious.getTag(), "JuspayServiceFragment"));
            Fragment fragment = fragmentPrevious;
            if (fragment != null) {
                if (fragment instanceof MenuItemDetailsBottomSheetV4Fragment) {
                    u.f54445e = false;
                    return false;
                }
                if (fragment instanceof V2CustomizationHalfFragment) {
                    u.f54445e = false;
                    return false;
                }
                if ((fragment instanceof DiscoveryWrapperFragment) || (fragment instanceof SearchFragment) || (fragment instanceof CollectionFragment) || (fragment instanceof MenuFragmentV4)) {
                    List<Fragment> fragments2 = ((BaseFragment) fragment).getChildFragmentManager().getFragments();
                    fragments2.getClass();
                    for (Fragment fragment2 : fragments2) {
                        if ((fragment2 instanceof MenuItemDetailsBottomSheetV4Fragment) && ((MenuItemDetailsBottomSheetV4Fragment) fragment2).isAdded()) {
                            u.f54445e = false;
                            return false;
                        }
                        if ((fragment2 instanceof V2CustomizationHalfFragment) && ((V2CustomizationHalfFragment) fragment2).isAdded()) {
                            u.f54445e = false;
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean b(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        String string = sharedPreferences.getString("pathway_onboarding_sharef", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("pathways_onboarding_xp1"), false) && string.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
    }
}
