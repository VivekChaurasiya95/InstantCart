package in.swiggy.android.dash.orderdetails;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.FragmentActivity;
import defpackage.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dash.c;
import in.swiggy.android.dash.databinding.q;
import in.swiggy.android.dash.h;
import in.swiggy.android.dash.i;
import in.swiggy.android.dash.j;
import in.swiggy.android.dash.orderdetails.refund.e;
import in.swiggy.android.dash.orderdetails.viewmodels.t;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/dash/orderdetails/OrderDetailsFragment;", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/dash/databinding/q;", "Lin/swiggy/android/dash/orderdetails/viewmodels/t;", "Lin/swiggy/android/commonsui/view/toolbar/a;", "Lin/swiggy/android/dash/fragment/behavior/b;", "", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailsFragment extends DataBindingFragment<q, t> implements in.swiggy.android.commonsui.view.toolbar.a, in.swiggy.android.dash.fragment.behavior.b {
    public t P;
    public io.reactivex.disposables.a Q;
    public int S;
    public AdvancedToolbar U;
    public final OrderDetailsFragment R = this;
    public final int T = f.white100;

    /* JADX INFO: renamed from: in.swiggy.android.dash.orderdetails.OrderDetailsFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String strY;
            t tVar = (t) this.receiver;
            DashOrderDetails dashOrderDetails = tVar.f40919g;
            if (dashOrderDetails != null && (strY = dashOrderDetails.getOrderId()) != null) {
                a aVar = tVar.f40920h;
                DashOrderDetails dashOrderDetails2 = tVar.f40919g;
                String strP = dashOrderDetails2 != null ? dashOrderDetails2.getMainOrderType() : null;
                OrderDetailsFragment orderDetailsFragment = aVar.f40836a;
                boolean zEquals = "HANDPICKED".equals(strP);
                in.swiggy.android.navigation.a aVar2 = aVar.f40837c;
                if (zEquals) {
                    if (aVar2 == null) {
                        Intrinsics.l("navigationContext");
                        throw null;
                    }
                    FragmentActivity fragmentActivityRequireActivity = orderDetailsFragment.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    LynxData lynxData = new LynxData(w.m(aVar2.f60181a.F, strY, "&fromOrderDetails=true"), false, 1992, null, null, null, false, null, 218, null);
                    int requestCode = lynxData.getRequestCode();
                    Intent intent = new Intent(fragmentActivityRequireActivity, (Class<?>) LynxActivity.class);
                    intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
                    if (requestCode == -9) {
                        fragmentActivityRequireActivity.startActivity(intent, null);
                    } else {
                        fragmentActivityRequireActivity.startActivityForResult(intent, requestCode, null);
                    }
                } else {
                    if (aVar2 == null) {
                        Intrinsics.l("navigationContext");
                        throw null;
                    }
                    FragmentActivity fragmentActivityRequireActivity2 = orderDetailsFragment.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    aVar2.h(fragmentActivityRequireActivity2, strY, Boolean.FALSE);
                }
            }
            return Unit.f87273a;
        }
    }

    @Override // in.swiggy.android.commonsui.view.toolbar.a
    /* JADX INFO: renamed from: U, reason: from getter */
    public final AdvancedToolbar getS() {
        return this.U;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getQ() {
        return this.S;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    public final void W0(int i2) {
        this.S = i2;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: i1, reason: from getter */
    public final int getR() {
        return this.T;
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.a aVar = this.Q;
        if (aVar != null) {
            aVar.e();
        } else {
            Intrinsics.l("subscriptions");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments != null ? arguments.getBoolean("REFUNDS", false) : false) {
            t tVar = this.P;
            if (tVar == null) {
                Intrinsics.l("orderDetailsViewModel");
                throw null;
            }
            ObservableArrayList observableArrayList = tVar.f40917e;
            if (observableArrayList == null || !observableArrayList.isEmpty()) {
                Iterator<T> it = observableArrayList.iterator();
                while (it.hasNext()) {
                    if (((c) it.next()) instanceof e) {
                        return;
                    }
                }
            }
            tVar.r.b.f(true);
            tVar.d();
            in.swiggy.android.analytics.interfaces.a aVar = tVar.t;
            aVar.d(aVar.t("order-details", "click-open-refund-box", tVar.f40924l, 9999));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.U = (AdvancedToolbar) view.findViewById(h.toolbar);
        int i2 = f.white100;
        AdvancedToolbar u = getS();
        if (u != null) {
            u.setBackgroundColor(u.getContext().getColor(i2));
        }
        int i3 = j.menu_order_details;
        Integer numValueOf = Integer.valueOf(h.order_help);
        t tVar = this.P;
        if (tVar == null) {
            Intrinsics.l("orderDetailsViewModel");
            throw null;
        }
        O(i3, o0.b(new Pair(numValueOf, new AnonymousClass1(0, tVar, t.class, "onHelpSelected", "onHelpSelected()V", 0))));
        k1(new in.swiggy.android.compose.cartcrouton.f(this, 19));
        AdvancedToolbar advancedToolbar = this.U;
        if (advancedToolbar != null) {
            advancedToolbar.setTitleCopyable(true);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return i.fragment_order_details;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        t tVar = this.P;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.l("orderDetailsViewModel");
        throw null;
    }
}
