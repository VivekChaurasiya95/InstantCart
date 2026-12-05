package in.swiggy.android.orderdetails.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dogallery.ui.a;
import in.swiggy.android.orderdetails.databinding.b;
import in.swiggy.android.orderdetails.f;
import in.swiggy.android.orderdetails.viewmodel.account.g;
import in.swiggy.android.services.h;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.view.SwiggyTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/orderdetails/fragments/OrderDetailsFragment;", "Lin/swiggy/android/base/fragments/arch/NetworkComponentBaseFragment;", "Lin/swiggy/android/orderdetails/viewmodel/account/g;", "Lin/swiggy/android/orderdetails/databinding/b;", "<init>", "()V", "com/payu/otpparser/d", "orderdetails"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailsFragment extends NetworkComponentBaseFragment<g, b> {
    public static final String C0 = "OrderDetailsFragment.order";
    public static final String c1 = "OrderDetailsFragment.order.id";

    public OrderDetailsFragment() {
        super(in.swiggy.android.orderdetails.g.fragment_order_detail, q.a(g.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "OrderDetailsFragment";
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1992 && i3 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("expandRefund") : null;
            if (stringExtra == null) {
                stringExtra = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (Boolean.parseBoolean(stringExtra)) {
                ((g) u1()).T = true;
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((g) u1()).l4(arguments);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        h hVar = new h((Toolbar) viewOnCreateView.findViewById(f.tool_bar));
        hVar.b(new a(this, 25));
        g gVar = (g) u1();
        gVar.A0 = hVar;
        gVar.u4();
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int color;
        view.getClass();
        super.onViewCreated(view, bundle);
        g gVar = (g) u1();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        gVar.getClass();
        gVar.G.getClass();
        int i2 = in.swiggy.android.orderdetails.viewmodel.account.f.f61210a[ThemeType.DEFAULT.ordinal()];
        if (i2 != 1) {
            color = i2 != 2 ? fragmentActivityRequireActivity.getColor(in.swiggy.android.commonsui.ui.f.primary_common_color) : fragmentActivityRequireActivity.getColor(in.swiggy.android.dls.g.darkSpringGreen);
        } else {
            color = fragmentActivityRequireActivity.getColor(in.swiggy.android.commonsui.ui.f.violet_bright);
        }
        SwiggyTextView swiggyTextView = (SwiggyTextView) fragmentActivityRequireActivity.findViewById(f.restaurantNameTextView);
        if (swiggyTextView != null) {
            swiggyTextView.setTextColor(color);
        }
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) fragmentActivityRequireActivity.findViewById(f.ctaButtonTextView);
        if (swiggyTextView2 != null) {
            swiggyTextView2.setTextColor(color);
        }
    }
}
