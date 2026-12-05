package in.swiggy.android.orderdetails.activities;

import android.os.Bundle;
import androidx.databinding.z;
import androidx.fragment.app.q1;
import androidx.work.impl.model.j;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonsui.ui.b;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.constants.h;
import in.swiggy.android.mvvm.base.a;
import in.swiggy.android.orderdetails.f;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
import in.swiggy.android.orderdetails.g;
import in.swiggy.android.orderdetails.viewmodel.k;
import in.swiggy.android.payment.d;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/orderdetails/activities/OrderDetailsActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "com/payu/crashlogger/e", "orderdetails"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailsActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int G = 0;
    public k A;
    public Order B;
    public String C;
    public boolean D;
    public boolean E;
    public boolean F;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final a C0() {
        if (this.A == null) {
            if (this.w == null) {
                this.w = new j(this);
            }
            this.A = new k();
        }
        k kVar = this.A;
        kVar.getClass();
        return kVar;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return g.activity_order_details;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return h.a("OrderDetailsActivity");
    }

    @Override // androidx.core.app.ComponentActivity, in.swiggy.android.mvvm.services.m
    public final void l1() {
        onBackPressed();
        overridePendingTransition(d.activity_slide_in_from_left_previous_activity, d.activity_slide_out_from_left_current_activity);
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        OrderDetailsFragment orderDetailsFragmentS;
        super.onCreate(bundle);
        overridePendingTransition(b.activity_slide_in_from_right_new_activity, b.activity_slide_out_from_left_previous_activity);
        z zVar = this.f57526l;
        zVar.getClass();
        if (getIntent().hasExtra("orderJson")) {
            String stringExtra = getIntent().getStringExtra("orderJson");
            this.D = getIntent().getBooleanExtra("is_from_track", false);
            this.B = (Order) m.t().a(stringExtra, Order.class);
        }
        if (getIntent().hasExtra("issueType")) {
            this.C = getIntent().getStringExtra("issueType");
            this.D = getIntent().getBooleanExtra("is_from_track", false);
            this.E = getIntent().getBooleanExtra("is_by_order_id", false);
            this.F = getIntent().getBooleanExtra("is_for_refunds", false);
        }
        if (!this.E) {
            Order order = this.B;
            if (order == null) {
                orderDetailsFragmentS = null;
            } else if (this.D) {
                String str = OrderDetailsFragment.C0;
                orderDetailsFragmentS = com.payu.otpparser.d.h0(order);
            } else {
                String str2 = OrderDetailsFragment.C0;
                orderDetailsFragmentS = com.payu.otpparser.d.S(order);
            }
        } else if (this.D) {
            String str3 = OrderDetailsFragment.C0;
            orderDetailsFragmentS = com.payu.otpparser.d.i0(this.C);
        } else if (this.F) {
            String str4 = OrderDetailsFragment.C0;
            orderDetailsFragmentS = com.payu.otpparser.d.U(this.C);
        } else {
            String str5 = OrderDetailsFragment.C0;
            orderDetailsFragmentS = com.payu.otpparser.d.T(this.C);
        }
        if (orderDetailsFragmentS == null) {
            finish();
            return;
        }
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(f.order_details_frame, orderDetailsFragmentS, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }
}
