package in.swiggy.android.dash.orderdetails;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.compose.cartcrouton.f;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements in.swiggy.android.dash.orderdetails.refund.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OrderDetailsFragment f40836a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.navigation.a f40837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f40838d;

    public a(OrderDetailsFragment orderDetailsFragment, IFeatureFlags iFeatureFlags) {
        orderDetailsFragment.getClass();
        iFeatureFlags.getClass();
        this.f40836a = orderDetailsFragment;
        this.b = iFeatureFlags;
        this.f40838d = LazyKt.lazy(new f(this, 20));
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void a(String str) {
        ((b) this.f40838d.getF87262a()).a(str);
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void b(in.swiggy.android.tejas.feature.order.refund.api.a aVar) {
        ((b) this.f40838d.getF87262a()).c(aVar);
    }

    public final void c(String str, String str2) {
        str.getClass();
        str2.getClass();
        FragmentActivity activity = this.f40836a.getActivity();
        if (activity != null) {
            q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.getClass();
            if (activity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.expandedImage.ExpandedImageFragment") == null) {
                ExpandedImageFragment expandedImageFragment = new ExpandedImageFragment();
                Bundle bundle = new Bundle();
                bundle.putString("arg_image_array", str);
                bundle.putString("arg_title", str2);
                expandedImageFragment.setArguments(bundle);
                q1VarBeginTransaction.g(j.container, expandedImageFragment, "in.swiggy.android.dash.expandedImage.ExpandedImageFragment", 1);
                q1VarBeginTransaction.d("in.swiggy.android.dash.expandedImage.ExpandedImageFragment");
            } else {
                activity.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.expandedImage.ExpandedImageFragment", 0);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void d() {
        ((b) this.f40838d.getF87262a()).d();
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void e(String str) {
        ((b) this.f40838d.getF87262a()).b(str);
    }
}
