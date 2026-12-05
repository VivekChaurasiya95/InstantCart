package in.swiggy.android.dash.timeline;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.itemdetail.ItemDetailFragment;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fragment f40971a;
    public in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.navigation.a f40972c;

    public final void a(boolean z, boolean z2) {
        View actionView;
        ImageView imageView;
        View actionView2;
        View actionView3;
        ImageView imageView2;
        Fragment fragment = this.f40971a;
        if (fragment instanceof TimeLineFragment) {
            TimeLineFragment timeLineFragment = (TimeLineFragment) fragment;
            MenuItem menuItem = timeLineFragment.U;
            if (!z2) {
                if (menuItem != null) {
                    menuItem.setVisible(false);
                    return;
                }
                return;
            }
            int i2 = 1;
            if (menuItem != null) {
                menuItem.setVisible(true);
            }
            MenuItem menuItem2 = timeLineFragment.U;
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
            MenuItem menuItem3 = timeLineFragment.U;
            if (menuItem3 == null || (actionView2 = menuItem3.getActionView()) == null) {
                return;
            }
            actionView2.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.commonsui.bindingadapters.f(i2, actionView2, timeLineFragment));
        }
    }

    public final void b(String str, ArrayList arrayList, DashItem dashItem, String str2) {
        FragmentManager supportFragmentManager;
        Fragment fragment = this.f40971a;
        if (fragment.getActivity() != null) {
            AlternativeSelectionFragment alternativeSelectionFragment = new AlternativeSelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("arg_dash_item_list", arrayList);
            if (str2 != null) {
                bundle.putString("arg_de_contact", str2);
            }
            bundle.putParcelable("arg_dash_item", dashItem);
            bundle.putString("arg_order_job_id", str);
            alternativeSelectionFragment.setArguments(bundle);
            alternativeSelectionFragment.setTargetFragment(fragment, 1);
            FragmentActivity activity = fragment.getActivity();
            q1 q1VarBeginTransaction = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.beginTransaction();
            if (q1VarBeginTransaction != null) {
                q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, alternativeSelectionFragment, null, 1);
            }
            if (q1VarBeginTransaction != null) {
                q1VarBeginTransaction.d("in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment");
            }
            if (q1VarBeginTransaction != null) {
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            }
        }
    }

    public final void c(String str) {
        str.getClass();
        FragmentActivity activity = this.f40971a.getActivity();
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

    public final void d(ArrayList arrayList, ItemInfo itemInfo) {
        FragmentActivity activity = this.f40971a.getActivity();
        if (activity != null) {
            q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.getClass();
            if (activity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.itemdetail.ItemDetailFragment") == null) {
                ItemDetailFragment itemDetailFragment = new ItemDetailFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("arg_item_array", arrayList);
                if (itemInfo != null) {
                    bundle.putParcelable("arg_item_detail_info", itemInfo);
                }
                itemDetailFragment.setArguments(bundle);
                q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, itemDetailFragment, "in.swiggy.android.dash.itemdetail.ItemDetailFragment", 1);
                q1VarBeginTransaction.d("in.swiggy.android.dash.itemdetail.ItemDetailFragment");
            } else {
                activity.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.itemdetail.ItemDetailFragment", 0);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }
}
