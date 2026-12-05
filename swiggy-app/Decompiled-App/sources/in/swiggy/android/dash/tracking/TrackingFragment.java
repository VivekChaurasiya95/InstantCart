package in.swiggy.android.dash.tracking;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.maps.MapView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.dash.databinding.t;
import in.swiggy.android.dash.fragment.MapDataBindingFragment;
import in.swiggy.android.dash.view.dialogs.DoubleActionDialog;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import io.reactivex.s;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/dash/tracking/TrackingFragment;", "Lin/swiggy/android/dash/fragment/MapDataBindingFragment;", "Lin/swiggy/android/dash/databinding/t;", "Lin/swiggy/android/dash/tracking/n;", "Lin/swiggy/android/commonsui/view/toolbar/a;", "Lin/swiggy/android/dash/fragment/behavior/b;", "", "Lin/swiggy/android/commonsui/ui/fragment/j;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackingFragment extends MapDataBindingFragment<t, n> implements in.swiggy.android.commonsui.view.toolbar.a, in.swiggy.android.dash.fragment.behavior.b, in.swiggy.android.commonsui.ui.fragment.j {
    public int Q;
    public AdvancedToolbar S;
    public MenuItem T;
    public n W;
    public io.reactivex.disposables.a X;
    public final int R = in.swiggy.android.commonsui.ui.f.white100;
    public final g U = new g(this, 0);
    public final g V = new g(this, 1);
    public final in.swiggy.android.permission.e Y = new in.swiggy.android.permission.e(this, z.c("android.permission.CALL_PHONE"));

    @Override // in.swiggy.android.commonsui.view.toolbar.a
    /* JADX INFO: renamed from: U, reason: from getter */
    public final AdvancedToolbar getU() {
        return this.S;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getQ() {
        return this.Q;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    public final void W0(int i2) {
        this.Q = i2;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: i1, reason: from getter */
    public final int getR() {
        return this.R;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        n nVarY1 = y1();
        if (i2 == 289 && i3 == -1) {
            nVarY1.T.f(0);
            in.swiggy.android.dash.timeline.c.k(1, nVarY1, new k(nVarY1, 6));
        }
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        super.onAttach(context);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.j
    public final boolean onBackPress() {
        OrderInfo orderInfo;
        n nVarY1 = y1();
        in.swiggy.android.analytics.interfaces.a aVar = nVarY1.E0;
        int i2 = 0;
        if (!Intrinsics.e(nVarY1.o, "GUEST")) {
            in.swiggy.android.analytics.interfaces.a aVar2 = nVarY1.y;
            TimelineResponseData timelineResponseData = nVarY1.P;
            aVar2.d(aVar2.t(in.swiggy.android.dash.timeline.c.c((timelineResponseData == null || (orderInfo = timelineResponseData.getOrderInfo()) == null) ? null : orderInfo.getOrderType()), "close", "-", 9999));
            return false;
        }
        if (nVarY1.F0) {
            aVar.d(aVar.t("go-guest-timeline", "share_link_closed", nVarY1.n, 9999));
            return false;
        }
        nVarY1.F0 = true;
        TrackingService trackingService = nVarY1.H;
        k kVar = new k(nVarY1, 1);
        k kVar2 = new k(nVarY1, 2);
        trackingService.getClass();
        TrackingFragment trackingFragment = trackingService.f41206a;
        FragmentManager fragmentManager = trackingFragment.getFragmentManager();
        if (fragmentManager != null) {
            String string = trackingFragment.getString(in.swiggy.android.dash.l.guest_leave_dialogue_title);
            string.getClass();
            String string2 = trackingFragment.getString(in.swiggy.android.dash.l.guest_leave_dialogue_message);
            string2.getClass();
            String string3 = trackingFragment.getString(in.swiggy.android.dash.l.guest_leave_action_text_cancel);
            string3.getClass();
            String string4 = trackingFragment.getString(in.swiggy.android.dash.l.guest_leave_action_text_leave);
            string4.getClass();
            Bundle bundle = new Bundle();
            bundle.putString(EntityTileTextContainer.TITLE, string);
            bundle.putString("message", string2);
            bundle.putString("positive_text", string3);
            bundle.putString("negative_text", string4);
            DoubleActionDialog doubleActionDialog = new DoubleActionDialog();
            doubleActionDialog.setArguments(bundle);
            doubleActionDialog.T = new i(i2, kVar2, doubleActionDialog);
            doubleActionDialog.S = new i(doubleActionDialog, kVar);
            in.swiggy.android.dodineoutwidgets.di.a.M(doubleActionDialog, fragmentManager, "GuestUserLeaveDialogue", false);
        }
        aVar.d(aVar.t("go-guest-timeline", "share_link_close_attempt", nVarY1.n, 9999));
        return true;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        y1().x = System.currentTimeMillis();
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.a aVar = this.X;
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

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        y1().l();
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        y1().m();
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Menu menu;
        Menu menu2;
        view.getClass();
        super.onViewCreated(view, bundle);
        this.S = (AdvancedToolbar) view.findViewById(in.swiggy.android.dash.h.toolbar);
        int i2 = in.swiggy.android.commonsui.ui.f.white100;
        AdvancedToolbar s = getU();
        if (s != null) {
            s.setBackgroundColor(s.getContext().getColor(i2));
        }
        O(in.swiggy.android.dash.j.menu_tracking, p0.g(new Pair(Integer.valueOf(in.swiggy.android.dash.h.order_help), this.U), new Pair(Integer.valueOf(in.swiggy.android.dash.h.order_share), this.V)));
        AdvancedToolbar advancedToolbar = this.S;
        this.T = (advancedToolbar == null || (menu2 = advancedToolbar.getMenu()) == null) ? null : menu2.findItem(in.swiggy.android.dash.h.order_share);
        AdvancedToolbar advancedToolbar2 = this.S;
        if (advancedToolbar2 != null && (menu = advancedToolbar2.getMenu()) != null) {
            menu.findItem(in.swiggy.android.dash.h.order_help);
        }
        MenuItem menuItem = this.T;
        int i3 = 0;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        k1(new g(this, 2));
        Context context = getF30397e();
        if (context != null) {
            AdvancedToolbar advancedToolbar3 = this.S;
            if (advancedToolbar3 != null) {
                Font font = Font.SemiBold;
                font.getClass();
                in.swiggy.android.commonsui.ui.databinding.n nVar = advancedToolbar3.U;
                if (nVar == null) {
                    Intrinsics.l("toolbarBinding");
                    throw null;
                }
                nVar.x.setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context, font));
            }
            AdvancedToolbar advancedToolbar4 = this.S;
            if (advancedToolbar4 != null) {
                advancedToolbar4.setSubtitleTextColor(context.getColor(in.swiggy.android.commonsui.ui.f.dark_peach));
            }
        }
        k kVar = y1().B0;
        AdvancedToolbar advancedToolbar5 = this.S;
        if (advancedToolbar5 != null) {
            advancedToolbar5.setTitleClickAction(kVar);
        }
        AdvancedToolbar advancedToolbar6 = this.S;
        if (advancedToolbar6 != null) {
            advancedToolbar6.setSubtitleClickAction(kVar);
        }
        n nVarY1 = y1();
        TimelineResponseData timelineResponseData = nVarY1.P;
        if (timelineResponseData != null) {
            nVarY1.d(timelineResponseData);
            nVarY1.P = null;
        }
        int i4 = 1;
        if (!Intrinsics.e(nVarY1.y0, "DELIVERY_DELIVERED") && !Intrinsics.e(nVarY1.y0, "CANCELLED") && !Intrinsics.e(nVarY1.y0, "FAILED")) {
            TrackingService trackingService = nVarY1.H;
            com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(nVarY1, 27);
            trackingService.getClass();
            if (trackingService.f41207c == null) {
                trackingService.f41207c = BottomSheetBehavior.y(((t) trackingService.f41206a.t1()).A);
            }
            BottomSheetBehavior bottomSheetBehavior = trackingService.f41207c;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.L(3);
            }
            BottomSheetBehavior bottomSheetBehavior2 = trackingService.f41207c;
            if (bottomSheetBehavior2 != null) {
                in.swiggy.android.mvvm.view.bottomsheet.a aVar = new in.swiggy.android.mvvm.view.bottomsheet.a();
                aVar.b = 1.0f;
                aVar.f57961c = true;
                aVar.f57960a = cVar;
                bottomSheetBehavior2.D(aVar);
            }
        }
        io.reactivex.disposables.a aVar2 = nVarY1.q;
        int i5 = io.reactivex.d.f86431a;
        s sVar = io.reactivex.schedulers.f.b;
        aVar2.b(io.reactivex.d.q(1500L, TimeUnit.MILLISECONDS, sVar).p(sVar).i(io.reactivex.android.schedulers.b.a()).l(new e(new j(nVarY1, i3), 9), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(10), 14)));
        this.Y.f62156f.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(4, new h(this, i3)));
        y1().D0.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(4, new h(this, i4)));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return in.swiggy.android.dash.i.fragment_tracking;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        return y1();
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment
    public final MapView w1() {
        MapView mapView = ((t) t1()).y;
        mapView.getClass();
        return mapView;
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment
    public final void x1(com.google.android.gms.maps.g gVar) {
        n nVarY1 = y1();
        nVarY1.R.j(gVar);
        nVarY1.u0 = true;
        nVarY1.p();
    }

    public final n y1() {
        n nVar = this.W;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.l("trackingViewModel");
        throw null;
    }
}
