package in.swiggy.android.dash.timeline;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.l;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40969a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f40970c;

    public /* synthetic */ i(j jVar, String str) {
        this.f40970c = jVar;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f40969a;
        j jVar = this.f40970c;
        String str = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.analytics.interfaces.a aVar = jVar.B;
                aVar.d(aVar.t("go-guest-timeline", "share_link_timeline", jVar.n, 9999));
                k kVar = jVar.z;
                kVar.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str);
                Fragment fragment = kVar.f40971a;
                fragment.startActivity(Intent.createChooser(intent, fragment.getString(l.share_track_title)));
                break;
            default:
                in.swiggy.android.analytics.interfaces.a aVar2 = jVar.B;
                if (str != null) {
                    k kVar2 = jVar.z;
                    kVar2.getClass();
                    FragmentActivity activity = kVar2.f40971a.getActivity();
                    activity.getClass();
                    DashActivity dashActivity = (DashActivity) activity;
                    q1 q1VarBeginTransaction = dashActivity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.getClass();
                    if (dashActivity.getSupportFragmentManager().findFragmentByTag("OrderDetailsFragment") == null) {
                        OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("ORDER_ID", str);
                        orderDetailsFragment.setArguments(bundle);
                        q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, orderDetailsFragment, "OrderDetailsFragment", 1);
                        q1VarBeginTransaction.d("OrderDetailsFragment");
                    } else {
                        dashActivity.getSupportFragmentManager().popBackStack("OrderDetailsFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                aVar2.d(aVar2.t("go-guest-timeline", "view-details", str, 9999));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(String str, j jVar) {
        this.b = str;
        this.f40970c = jVar;
    }
}
