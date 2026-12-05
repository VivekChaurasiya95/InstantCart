package in.swiggy.android.dash.databinding;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40784a;
    public in.swiggy.android.dash.orderdetails.viewmodels.t b;

    public /* synthetic */ p(int i2) {
        this.f40784a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DashOrderDetails dashOrderDetails;
        DashOrderDetails dashOrderDetails2;
        switch (this.f40784a) {
            case 0:
                this.b.e();
                return null;
            default:
                in.swiggy.android.dash.orderdetails.viewmodels.t tVar = this.b;
                DashOrderDetails dashOrderDetails3 = tVar.f40919g;
                if ((dashOrderDetails3 == null || dashOrderDetails3.getStatus() != 15) && (((dashOrderDetails = tVar.f40919g) == null || dashOrderDetails.getStatus() != 14) && (dashOrderDetails2 = tVar.f40919g) != null)) {
                    in.swiggy.android.dash.orderdetails.a aVar = tVar.f40920h;
                    OrderDetailsFragment orderDetailsFragment = aVar.f40836a;
                    if (dashOrderDetails2.getType() == 4) {
                        in.swiggy.android.navigation.a aVar2 = aVar.f40837c;
                        if (aVar2 == null) {
                            Intrinsics.l("navigationContext");
                            throw null;
                        }
                        FragmentActivity fragmentActivityRequireActivity = orderDetailsFragment.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        aVar2.d(fragmentActivityRequireActivity, dashOrderDetails2.getOrderId());
                    } else if (dashOrderDetails2.getType() == 3) {
                        in.swiggy.android.navigation.a aVar3 = aVar.f40837c;
                        if (aVar3 == null) {
                            Intrinsics.l("navigationContext");
                            throw null;
                        }
                        FragmentActivity fragmentActivityRequireActivity2 = orderDetailsFragment.requireActivity();
                        fragmentActivityRequireActivity2.getClass();
                        String orderId = dashOrderDetails2.getOrderId();
                        orderId.getClass();
                        LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(aVar3.f60181a.z, orderId), false, 0, null, null, null, false, null, 254, null);
                        int requestCode = lynxData.getRequestCode();
                        Intent intent = new Intent(fragmentActivityRequireActivity2, (Class<?>) LynxActivity.class);
                        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                        if (requestCode == -9) {
                            fragmentActivityRequireActivity2.startActivity(intent, null);
                        } else {
                            fragmentActivityRequireActivity2.startActivityForResult(intent, requestCode, null);
                        }
                    } else {
                        FragmentActivity activity = orderDetailsFragment.getActivity();
                        activity.getClass();
                        DashActivity dashActivity = (DashActivity) activity;
                        androidx.fragment.app.q1 q1VarBeginTransaction = dashActivity.getSupportFragmentManager().beginTransaction();
                        q1VarBeginTransaction.getClass();
                        if (dashActivity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.timeline.TimeLineFragment") == null) {
                            String orderId2 = dashOrderDetails2.getOrderId();
                            orderId2.getClass();
                            TimeLineFragment timeLineFragment = new TimeLineFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("arg_order_id", orderId2);
                            bundle.putBoolean("arg_push_appsflyer_event", false);
                            timeLineFragment.setArguments(bundle);
                            q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, timeLineFragment, "in.swiggy.android.dash.timeline.TimeLineFragment", 1);
                            q1VarBeginTransaction.d("in.swiggy.android.dash.timeline.TimeLineFragment");
                        } else {
                            dashActivity.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.timeline.TimeLineFragment", 0);
                        }
                        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    }
                }
                return null;
        }
    }
}
