package in.swiggy.android.dash.timeline;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.animation.AccelerateInterpolator;
import androidx.camera.view.l;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.facebook.internal.x;
import defpackage.w;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dash.timeline.list.viewModel.m;
import in.swiggy.android.dash.timeline.list.viewModel.p;
import in.swiggy.android.dash.timeline.list.viewModel.r;
import in.swiggy.android.dash.timeline.list.viewModel.u;
import in.swiggy.android.dash.tracking.ExpandedMapFragment;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.view.dialogs.DoubleActionDialog;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderExtraEventParams;
import in.swiggy.android.tejas.feature.timeline.model.BulletTextDialogueData;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.tejas.feature.timeline.model.header.HeaderInfo;
import in.swiggy.android.tejas.feature.timeline.model.header.TimelineHeaderInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends c {
    public final boolean A;
    public final in.swiggy.android.analytics.interfaces.a B;
    public dagger.b C;
    public dagger.b D;
    public dagger.b E;
    public dagger.b F;
    public dagger.b G;
    public dagger.b H;
    public dagger.b I;
    public in.swiggy.android.analytics.impl.a J;
    public final in.swiggy.android.dash.timeline.header.a K;
    public final ObservableArrayList L;
    public in.swiggy.android.dash.timeline.list.viewModel.b M;
    public int N;
    public final ObservableInt O;
    public final ObservableInt P;
    public final ObservableInt Q;
    public final in.swiggy.android.commonsui.utils.itemanimators.a R;
    public final ObservableInt S;
    public boolean T;
    public TimelineResponseData U;
    public OrderInfo V;
    public Function0 W;
    public boolean X;
    public BulletTextDialogueData Y;
    public boolean Z;
    public boolean a0;
    public final i b0;
    public final k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str, String str2, String str3, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.tejas.feature.timeline.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.tejas.feature.orderdetails.a aVar2, io.reactivex.disposables.a aVar3, in.swiggy.android.tejas.network.providers.d dVar2, boolean z, in.swiggy.android.analytics.interfaces.a aVar4) {
        super(str, str2, str3, aVar2, kVar2, dVar, aVar3, bVar, sharedPreferences, aVar, dVar2, aVar4);
        kVar.getClass();
        str2.getClass();
        kVar2.getClass();
        dVar.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        aVar3.getClass();
        dVar2.getClass();
        aVar4.getClass();
        this.z = kVar;
        this.A = z;
        this.B = aVar4;
        this.K = new in.swiggy.android.dash.timeline.header.a(dVar, kVar2);
        this.L = new ObservableArrayList();
        this.N = -1;
        this.O = new ObservableInt();
        this.P = new ObservableInt();
        this.Q = new ObservableInt();
        this.R = new in.swiggy.android.commonsui.utils.itemanimators.a(1);
        this.S = new ObservableInt(8);
        this.W = new in.swiggy.android.composer.feature.referral.ui.pop.a(27);
        this.b0 = new i(str, this);
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void b() {
        this.Z = true;
        FragmentActivity activity = this.z.f40971a.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.dash.timeline.c
    public final void d(TimelineResponseData timelineResponseData) {
        String str;
        char c2;
        TimelineState timelineState;
        TimelineResponseData timelineResponseData2 = timelineResponseData;
        super.d(timelineResponseData);
        this.U = timelineResponseData2;
        this.V = timelineResponseData2.getOrderInfo();
        HeaderInfo headerInfo = timelineResponseData2.getHeaderInfo();
        this.n = timelineResponseData2.getOrderJobId();
        this.K.a(timelineResponseData2);
        List timelineState2 = timelineResponseData2.getTimelineState();
        if (timelineState2 != null) {
            List list = timelineState2;
            Iterator it = list.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    boolean z2 = this.T;
                    in.swiggy.android.analytics.interfaces.a aVar = this.B;
                    if (!z2) {
                        this.T = true;
                        OrderInfo orderInfo = this.V;
                        aVar.p(aVar.t(c.c(orderInfo != null ? orderInfo.getOrderType() : null), "-", this.n, 9999));
                    }
                    ObservableArrayList observableArrayList = this.L;
                    int size = observableArrayList.size();
                    ObservableInt observableInt = this.P;
                    String str2 = this.o;
                    if (size > 0) {
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        int size2 = timelineState2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                str = null;
                                break;
                            }
                            boolean z3 = z;
                            TimelineState timelineState3 = (TimelineState) timelineState2.get(i2);
                            str = null;
                            if (Intrinsics.e(timelineState3.getStatus(), "ACTIVE")) {
                                in.swiggy.android.dash.timeline.list.viewModel.b bVarO = o(timelineState3, this.V, headerInfo, str2);
                                ref$ObjectRef.f87429a = bVarO;
                                TimelineState timelineState4 = bVarO.x;
                                String id = timelineState4 != null ? timelineState4.getId() : null;
                                in.swiggy.android.dash.timeline.list.viewModel.b bVar = this.M;
                                if (!Intrinsics.e(id, (bVar == null || (timelineState = bVar.x) == null) ? null : timelineState.getId())) {
                                    int size3 = observableArrayList.size();
                                    int i3 = this.N + 1;
                                    if (size3 > i3) {
                                        ((in.swiggy.android.dash.timeline.list.viewModel.b) observableArrayList.get(i3)).e();
                                    } else {
                                        observableArrayList.add(i3, o(timelineState3, this.V, headerInfo, str2));
                                        in.swiggy.android.dash.timeline.list.viewModel.b bVar2 = (in.swiggy.android.dash.timeline.list.viewModel.b) observableArrayList.get(this.N + 1);
                                        TimelineState timelineState5 = bVar2.x;
                                        if (timelineState5 != null) {
                                            timelineState5.p("FUTURE");
                                        }
                                        bVar2.x = bVar2.x;
                                        bVar2.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                                        bVar2.e();
                                    }
                                    int i4 = this.N + 2;
                                    int size4 = timelineState2.size();
                                    for (int i5 = i2 + 1; i5 < size4; i5++) {
                                        if (observableArrayList.size() > i4) {
                                            in.swiggy.android.dash.timeline.list.viewModel.b bVar3 = (in.swiggy.android.dash.timeline.list.viewModel.b) observableArrayList.get(i4);
                                            bVar3.x = (TimelineState) timelineState2.get(i5);
                                            bVar3.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                                        } else {
                                            observableArrayList.add(i4, o((TimelineState) timelineState2.get(i5), this.V, headerInfo, str2));
                                        }
                                        i4++;
                                    }
                                    observableInt.f(this.N + 1);
                                    s(timelineResponseData);
                                    in.swiggy.android.dash.timeline.list.viewModel.b bVar4 = this.M;
                                    if (bVar4 == null) {
                                        break;
                                    }
                                    t tVar = new t(7, this, ref$ObjectRef, timelineResponseData2);
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                                    valueAnimatorOfFloat.addUpdateListener(new l(bVar4, 6));
                                    valueAnimatorOfFloat.addListener(new in.swiggy.android.dash.timeline.list.viewModel.a(tVar, 0));
                                    valueAnimatorOfFloat.start();
                                    break;
                                }
                                in.swiggy.android.dash.timeline.list.viewModel.b bVar5 = this.M;
                                if (bVar5 != null) {
                                    bVar5.x = timelineState3;
                                }
                                if (bVar5 != null) {
                                    bVar5.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                                }
                                int i6 = this.N + 1;
                                int i7 = i2 + 1;
                                int size5 = timelineState2.size();
                                while (i7 < size5) {
                                    if (observableArrayList.size() > i6) {
                                        in.swiggy.android.dash.timeline.list.viewModel.b bVar6 = (in.swiggy.android.dash.timeline.list.viewModel.b) observableArrayList.get(i6);
                                        bVar6.x = (TimelineState) timelineState2.get(i7);
                                        c2 = 28;
                                        bVar6.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                                    } else {
                                        c2 = 28;
                                        observableArrayList.add(i6, o((TimelineState) timelineState2.get(i7), this.V, headerInfo, str2));
                                    }
                                    i6++;
                                    i7++;
                                    ref$ObjectRef = ref$ObjectRef;
                                }
                            }
                            i2++;
                            timelineResponseData2 = timelineResponseData;
                            z = z3;
                            ref$ObjectRef = ref$ObjectRef;
                        }
                    } else {
                        str = null;
                        int i8 = 0;
                        for (Object obj : list) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                a0.p();
                                throw null;
                            }
                            TimelineState timelineState6 = (TimelineState) obj;
                            in.swiggy.android.dash.timeline.list.viewModel.b bVarO2 = o(timelineState6, this.V, headerInfo, str2);
                            if (Intrinsics.e(timelineState6.getStatus(), "ACTIVE")) {
                                this.M = bVarO2;
                                this.N = i8;
                                observableInt.f(i8);
                            }
                            observableArrayList.add(bVarO2);
                            s(timelineResponseData);
                            i8 = i9;
                        }
                    }
                    OrderInfo orderInfo2 = this.V;
                    aVar.a(aVar.t(c.c(orderInfo2 != null ? orderInfo2.getOrderType() : str), orderInfo2 != null ? orderInfo2.getStatus() : str, this.n, 9999));
                    break;
                }
                TimelineState timelineState7 = (TimelineState) it.next();
                if (Intrinsics.e(timelineState7.getStatus(), "ACTIVE") && (Intrinsics.e(timelineState7.getType(), "TRACKING") || Intrinsics.e(timelineState7.getScreenType(), "TRACKING"))) {
                    k kVar = this.z;
                    kVar.getClass();
                    FragmentActivity activity = kVar.f40971a.getActivity();
                    if (activity == null) {
                        break;
                    }
                    q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.getClass();
                    if (activity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.tracking.TrackingFragment") == null) {
                        TrackingFragment trackingFragment = new TrackingFragment();
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("TIMELINE_STATE", timelineResponseData2);
                        trackingFragment.setArguments(bundle);
                        q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, trackingFragment, "in.swiggy.android.dash.tracking.TrackingFragment", 1);
                    } else {
                        activity.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.tracking.TrackingFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                    Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.timeline.TimeLineFragment");
                    if (fragmentFindFragmentByTag == null) {
                        break;
                    }
                    q1 q1VarBeginTransaction2 = activity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction2.getClass();
                    q1VarBeginTransaction2.i(fragmentFindFragmentByTag);
                    ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                    break;
                }
            }
        }
        this.Y = timelineResponseData.getHelpBulletText();
        ObservableInt observableInt2 = this.f40949d;
        if (observableInt2.b != 0) {
            this.b.f(8);
            this.f40948c.f(8);
            observableInt2.f(0);
        }
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void e(DashOrderDetails dashOrderDetails) {
        dashOrderDetails.getClass();
        super.e(dashOrderDetails);
        if (this.A) {
            k kVar = this.z;
            kVar.getClass();
            x.E(new com.airbnb.lottie.e(5, dashOrderDetails, kVar), io.reactivex.schedulers.f.f86927c);
        }
        SharedPreferences sharedPreferences = this.u;
        if (sharedPreferences.getBoolean("log_dash_order_confirmed", false)) {
            sharedPreferences.edit().remove("log_dash_order_confirmed").apply();
            int type = dashOrderDetails.getType();
            if (type != 1) {
                if (type == 3) {
                    in.swiggy.android.analytics.impl.a aVar = this.J;
                    if (aVar == null) {
                        Intrinsics.l("swiggyEventLogger");
                        throw null;
                    }
                    DashOrderExtraEventParams dashOrderExtraEventParams = dashOrderDetails.getDashOrderExtraEventParams();
                    try {
                        ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
                        ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).m(dashOrderExtraEventParams);
                        return;
                    } catch (Throwable th) {
                        in.swiggy.android.analytics.impl.a.i(th);
                        return;
                    }
                }
                if (type != 4) {
                    return;
                }
            }
            in.swiggy.android.analytics.impl.a aVar2 = this.J;
            if (aVar2 == null) {
                Intrinsics.l("swiggyEventLogger");
                throw null;
            }
            DashOrderExtraEventParams dashOrderExtraEventParams2 = dashOrderDetails.getDashOrderExtraEventParams();
            int type2 = dashOrderDetails.getType();
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVar2.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVar2.b()).i(dashOrderExtraEventParams2, type2);
            } catch (Throwable th2) {
                in.swiggy.android.analytics.impl.a.i(th2);
            }
        }
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void f(String str, String str2, String str3, Function0 function0) {
        super.f(str, str2, str3, function0);
        this.b.f(8);
        this.f40949d.f(8);
        this.f40948c.f(0);
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void g() {
        this.b.f(0);
        this.f40948c.f(8);
        this.f40949d.f(8);
    }

    public final String n() {
        String time;
        List timelineState;
        String title;
        HeaderInfo headerInfo;
        TimelineHeaderInfo timelineHeader;
        TimelineResponseData timelineResponseData = this.U;
        String str = RegionUtil.REGION_STRING_NA;
        if (timelineResponseData == null || (headerInfo = timelineResponseData.getHeaderInfo()) == null || (timelineHeader = headerInfo.getTimelineHeader()) == null || (time = timelineHeader.getTime()) == null) {
            time = RegionUtil.REGION_STRING_NA;
        }
        TimelineResponseData timelineResponseData2 = this.U;
        if (timelineResponseData2 != null && (timelineState = timelineResponseData2.getTimelineState()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : timelineState) {
                if (Intrinsics.e(((TimelineState) obj).getStatus(), "ACTIVE")) {
                    arrayList.add(obj);
                }
            }
            TimelineState timelineState2 = (TimelineState) arrayList.get(0);
            if (timelineState2 != null && (title = timelineState2.getTitle()) != null) {
                str = title;
            }
        }
        return w.m(str, " , ", time);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r3v1, types: [in.swiggy.android.dash.timeline.g] */
    /* JADX WARN: Type inference failed for: r4v12, types: [in.swiggy.android.dash.timeline.g] */
    /* JADX WARN: Type inference failed for: r4v14, types: [in.swiggy.android.dash.timeline.g] */
    public final in.swiggy.android.dash.timeline.list.viewModel.b o(final TimelineState timelineState, OrderInfo orderInfo, HeaderInfo headerInfo, String str) {
        String type = timelineState.getType();
        final int i2 = 0;
        if (type != null) {
            switch (type.hashCode()) {
                case -2008143732:
                    if (type.equals("ITEM_REQUEST_CARD")) {
                        final int i3 = 6;
                        p pVar = new p(timelineState, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i4 = i3;
                                j jVar = this.b;
                                switch (i4) {
                                    case 0:
                                        String str2 = (String) obj;
                                        str2.getClass();
                                        jVar.r(str2);
                                        break;
                                    case 1:
                                        String str3 = (String) obj;
                                        str3.getClass();
                                        jVar.r(str3);
                                        break;
                                    case 2:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar.r(str4);
                                        break;
                                    case 3:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar.r(str5);
                                        break;
                                    case 4:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar.r(str6);
                                        break;
                                    case 5:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar.z.c(str7);
                                        break;
                                    case 6:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar.r(str8);
                                        break;
                                    case 7:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar.r(str9);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar.p(timelineState2);
                                        break;
                                    default:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar.r(str10);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar = this.G;
                        if (bVar == null) {
                            Intrinsics.l("imageTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar.injectMembers(pVar);
                        pVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return pVar;
                    }
                    break;
                case 76092:
                    if (type.equals("MAP")) {
                        final int i4 = 1;
                        u uVar = new u(timelineState, "map_type_store", new Function1(this) { // from class: in.swiggy.android.dash.timeline.h
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i5 = i4;
                                TimelineState timelineState2 = timelineState;
                                j jVar = this.b;
                                TimelineState timelineState3 = (TimelineState) obj;
                                switch (i5) {
                                    case 0:
                                        timelineState3.getClass();
                                        jVar.p(timelineState2);
                                        break;
                                    default:
                                        timelineState3.getClass();
                                        jVar.p(timelineState2);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i5 = i4;
                                j jVar = this.b;
                                switch (i5) {
                                    case 0:
                                        String str2 = (String) obj;
                                        str2.getClass();
                                        jVar.r(str2);
                                        break;
                                    case 1:
                                        String str3 = (String) obj;
                                        str3.getClass();
                                        jVar.r(str3);
                                        break;
                                    case 2:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar.r(str4);
                                        break;
                                    case 3:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar.r(str5);
                                        break;
                                    case 4:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar.r(str6);
                                        break;
                                    case 5:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar.z.c(str7);
                                        break;
                                    case 6:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar.r(str8);
                                        break;
                                    case 7:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar.r(str9);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar.p(timelineState2);
                                        break;
                                    default:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar.r(str10);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar2 = this.C;
                        if (bVar2 == null) {
                            Intrinsics.l("mapTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar2.injectMembers(uVar);
                        uVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return uVar;
                    }
                    break;
                case 148659551:
                    if (type.equals("CONFIRM_CART")) {
                        String str2 = this.n;
                        final int i5 = 4;
                        Function1 function1 = new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i6 = i5;
                                j jVar = this.b;
                                switch (i6) {
                                    case 0:
                                        String str3 = (String) obj;
                                        str3.getClass();
                                        jVar.r(str3);
                                        break;
                                    case 1:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar.r(str4);
                                        break;
                                    case 2:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar.r(str5);
                                        break;
                                    case 3:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar.r(str6);
                                        break;
                                    case 4:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar.r(str7);
                                        break;
                                    case 5:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar.z.c(str8);
                                        break;
                                    case 6:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar.r(str9);
                                        break;
                                    case 7:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar.r(str10);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar.p(timelineState2);
                                        break;
                                    default:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar.r(str11);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        final int i6 = 5;
                        in.swiggy.android.dash.timeline.list.viewModel.j jVar = new in.swiggy.android.dash.timeline.list.viewModel.j(timelineState, str2, 400001, orderInfo, str, function1, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i7 = i6;
                                j jVar2 = this.b;
                                switch (i7) {
                                    case 0:
                                        String str3 = (String) obj;
                                        str3.getClass();
                                        jVar2.r(str3);
                                        break;
                                    case 1:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar2.r(str4);
                                        break;
                                    case 2:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar2.r(str5);
                                        break;
                                    case 3:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar2.r(str6);
                                        break;
                                    case 4:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar2.r(str7);
                                        break;
                                    case 5:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar2.z.c(str8);
                                        break;
                                    case 6:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar2.r(str9);
                                        break;
                                    case 7:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar2.r(str10);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar2.r(str11);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar3 = this.D;
                        if (bVar3 == null) {
                            Intrinsics.l("confirmCartTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar3.injectMembers(jVar);
                        jVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return jVar;
                    }
                    break;
                case 1344027502:
                    if (type.equals("ORDER_CONFIRMED")) {
                        final int i7 = 7;
                        in.swiggy.android.dash.timeline.list.viewModel.w wVar = new in.swiggy.android.dash.timeline.list.viewModel.w(timelineState, this.n, orderInfo, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i8 = i7;
                                j jVar2 = this.b;
                                switch (i8) {
                                    case 0:
                                        String str3 = (String) obj;
                                        str3.getClass();
                                        jVar2.r(str3);
                                        break;
                                    case 1:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar2.r(str4);
                                        break;
                                    case 2:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar2.r(str5);
                                        break;
                                    case 3:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar2.r(str6);
                                        break;
                                    case 4:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar2.r(str7);
                                        break;
                                    case 5:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar2.z.c(str8);
                                        break;
                                    case 6:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar2.r(str9);
                                        break;
                                    case 7:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar2.r(str10);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar2.r(str11);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar4 = this.E;
                        if (bVar4 == null) {
                            Intrinsics.l("orderConfirmTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar4.injectMembers(wVar);
                        wVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return wVar;
                    }
                    break;
                case 1830799732:
                    if (type.equals("ITEM_CONFIRM")) {
                        final int i8 = 3;
                        r rVar = new r(timelineState, this.n, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i9 = i8;
                                j jVar2 = this.b;
                                switch (i9) {
                                    case 0:
                                        String str3 = (String) obj;
                                        str3.getClass();
                                        jVar2.r(str3);
                                        break;
                                    case 1:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar2.r(str4);
                                        break;
                                    case 2:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar2.r(str5);
                                        break;
                                    case 3:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar2.r(str6);
                                        break;
                                    case 4:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar2.r(str7);
                                        break;
                                    case 5:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar2.z.c(str8);
                                        break;
                                    case 6:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar2.r(str9);
                                        break;
                                    case 7:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar2.r(str10);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar2.r(str11);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar5 = this.F;
                        if (bVar5 == null) {
                            Intrinsics.l("itemConfirmationTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar5.injectMembers(rVar);
                        rVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return rVar;
                    }
                    break;
                case 2084152514:
                    if (type.equals("GENERIC_TYPE")) {
                        String str3 = this.n;
                        final int i9 = 8;
                        Function1 function2 = new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i10 = i9;
                                j jVar2 = this.b;
                                switch (i10) {
                                    case 0:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar2.r(str4);
                                        break;
                                    case 1:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar2.r(str5);
                                        break;
                                    case 2:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar2.r(str6);
                                        break;
                                    case 3:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar2.r(str7);
                                        break;
                                    case 4:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar2.r(str8);
                                        break;
                                    case 5:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar2.z.c(str9);
                                        break;
                                    case 6:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar2.r(str10);
                                        break;
                                    case 7:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar2.r(str11);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        String str12 = (String) obj;
                                        str12.getClass();
                                        jVar2.r(str12);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        final int i10 = 9;
                        m mVar = new m(str3, orderInfo, headerInfo, timelineState, str, 400001, function2, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i11 = i10;
                                j jVar2 = this.b;
                                switch (i11) {
                                    case 0:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar2.r(str4);
                                        break;
                                    case 1:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar2.r(str5);
                                        break;
                                    case 2:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar2.r(str6);
                                        break;
                                    case 3:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar2.r(str7);
                                        break;
                                    case 4:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar2.r(str8);
                                        break;
                                    case 5:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar2.z.c(str9);
                                        break;
                                    case 6:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar2.r(str10);
                                        break;
                                    case 7:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar2.r(str11);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        String str12 = (String) obj;
                                        str12.getClass();
                                        jVar2.r(str12);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar6 = this.I;
                        if (bVar6 == null) {
                            Intrinsics.l("genericTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar6.injectMembers(mVar);
                        mVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return mVar;
                    }
                    break;
                case 2136921549:
                    if (type.equals("PUDO_MAP")) {
                        final int i11 = 2;
                        u uVar2 = new u(timelineState, "map_type_pudo", new Function1(this) { // from class: in.swiggy.android.dash.timeline.h
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i12 = i2;
                                TimelineState timelineState2 = timelineState;
                                j jVar2 = this.b;
                                TimelineState timelineState3 = (TimelineState) obj;
                                switch (i12) {
                                    case 0:
                                        timelineState3.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        timelineState3.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
                            public final /* synthetic */ j b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i12 = i11;
                                j jVar2 = this.b;
                                switch (i12) {
                                    case 0:
                                        String str4 = (String) obj;
                                        str4.getClass();
                                        jVar2.r(str4);
                                        break;
                                    case 1:
                                        String str5 = (String) obj;
                                        str5.getClass();
                                        jVar2.r(str5);
                                        break;
                                    case 2:
                                        String str6 = (String) obj;
                                        str6.getClass();
                                        jVar2.r(str6);
                                        break;
                                    case 3:
                                        String str7 = (String) obj;
                                        str7.getClass();
                                        jVar2.r(str7);
                                        break;
                                    case 4:
                                        String str8 = (String) obj;
                                        str8.getClass();
                                        jVar2.r(str8);
                                        break;
                                    case 5:
                                        String str9 = (String) obj;
                                        str9.getClass();
                                        jVar2.z.c(str9);
                                        break;
                                    case 6:
                                        String str10 = (String) obj;
                                        str10.getClass();
                                        jVar2.r(str10);
                                        break;
                                    case 7:
                                        String str11 = (String) obj;
                                        str11.getClass();
                                        jVar2.r(str11);
                                        break;
                                    case 8:
                                        TimelineState timelineState2 = (TimelineState) obj;
                                        timelineState2.getClass();
                                        jVar2.p(timelineState2);
                                        break;
                                    default:
                                        String str12 = (String) obj;
                                        str12.getClass();
                                        jVar2.r(str12);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        dagger.b bVar7 = this.C;
                        if (bVar7 == null) {
                            Intrinsics.l("mapTimelineStateViewModelInjector");
                            throw null;
                        }
                        bVar7.injectMembers(uVar2);
                        uVar2.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
                        return uVar2;
                    }
                    break;
            }
        }
        in.swiggy.android.dash.timeline.list.viewModel.k kVar = new in.swiggy.android.dash.timeline.list.viewModel.k(timelineState, new Function1(this) { // from class: in.swiggy.android.dash.timeline.g
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i12 = i2;
                j jVar2 = this.b;
                switch (i12) {
                    case 0:
                        String str4 = (String) obj;
                        str4.getClass();
                        jVar2.r(str4);
                        break;
                    case 1:
                        String str5 = (String) obj;
                        str5.getClass();
                        jVar2.r(str5);
                        break;
                    case 2:
                        String str6 = (String) obj;
                        str6.getClass();
                        jVar2.r(str6);
                        break;
                    case 3:
                        String str7 = (String) obj;
                        str7.getClass();
                        jVar2.r(str7);
                        break;
                    case 4:
                        String str8 = (String) obj;
                        str8.getClass();
                        jVar2.r(str8);
                        break;
                    case 5:
                        String str9 = (String) obj;
                        str9.getClass();
                        jVar2.z.c(str9);
                        break;
                    case 6:
                        String str10 = (String) obj;
                        str10.getClass();
                        jVar2.r(str10);
                        break;
                    case 7:
                        String str11 = (String) obj;
                        str11.getClass();
                        jVar2.r(str11);
                        break;
                    case 8:
                        TimelineState timelineState2 = (TimelineState) obj;
                        timelineState2.getClass();
                        jVar2.p(timelineState2);
                        break;
                    default:
                        String str12 = (String) obj;
                        str12.getClass();
                        jVar2.r(str12);
                        break;
                }
                return Unit.f87273a;
            }
        });
        dagger.b bVar8 = this.H;
        if (bVar8 == null) {
            Intrinsics.l("generalTimelineStateViewModelInjector");
            throw null;
        }
        bVar8.injectMembers(kVar);
        kVar.d(new in.swiggy.android.composer.feature.referral.ui.pop.a(28));
        return kVar;
    }

    public final void p(TimelineState timelineState) {
        FragmentManager supportFragmentManager;
        String str = this.n;
        if (str != null) {
            a();
            k kVar = this.z;
            kVar.getClass();
            timelineState.getClass();
            Fragment fragment = kVar.f40971a;
            fragment.getClass();
            ExpandedMapFragment expandedMapFragment = new ExpandedMapFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ORDER_ID", str);
            bundle.putParcelable("TIMELINE_STATE", timelineState);
            expandedMapFragment.setArguments(bundle);
            expandedMapFragment.setTargetFragment(fragment, 2);
            FragmentActivity activity = fragment.getActivity();
            q1 q1VarBeginTransaction = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.beginTransaction();
            if (q1VarBeginTransaction != null) {
                q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, expandedMapFragment, null, 1);
            }
            if (q1VarBeginTransaction != null) {
                q1VarBeginTransaction.d("ExpandedMapFragment");
            }
            if (q1VarBeginTransaction != null) {
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            }
        }
    }

    public final boolean q() {
        boolean zE = Intrinsics.e(this.o, "GUEST");
        in.swiggy.android.analytics.interfaces.a aVar = this.B;
        if (!zE || this.Z) {
            OrderInfo orderInfo = this.V;
            aVar.d(aVar.t(c.c(orderInfo != null ? orderInfo.getOrderType() : null), "close", "-", 9999));
            return false;
        }
        if (this.a0) {
            aVar.d(aVar.t("go-guest-timeline", "share_link_closed", this.n, 9999));
            return false;
        }
        this.a0 = true;
        f fVar = new f(this, 0);
        f fVar2 = new f(this, 1);
        k kVar = this.z;
        kVar.getClass();
        Fragment fragment = kVar.f40971a;
        FragmentManager fragmentManager = fragment.getFragmentManager();
        if (fragmentManager != null) {
            String string = fragment.getString(in.swiggy.android.dash.l.guest_leave_dialogue_title);
            string.getClass();
            String string2 = fragment.getString(in.swiggy.android.dash.l.guest_leave_dialogue_message);
            string2.getClass();
            String string3 = fragment.getString(in.swiggy.android.dash.l.guest_leave_action_text_cancel);
            string3.getClass();
            String string4 = fragment.getString(in.swiggy.android.dash.l.guest_leave_action_text_leave);
            string4.getClass();
            Bundle bundle = new Bundle();
            bundle.putString(EntityTileTextContainer.TITLE, string);
            bundle.putString("message", string2);
            bundle.putString("positive_text", string3);
            bundle.putString("negative_text", string4);
            DoubleActionDialog doubleActionDialog = new DoubleActionDialog();
            doubleActionDialog.setArguments(bundle);
            doubleActionDialog.T = new n(21, fVar2, doubleActionDialog);
            doubleActionDialog.S = new n(22, (Object) doubleActionDialog, (Object) fVar);
            in.swiggy.android.dodineoutwidgets.di.a.M(doubleActionDialog, fragmentManager, "GuestUserLeaveDialogue", false);
        }
        aVar.d(aVar.t("go-guest-timeline", "share_link_close_attempt", this.n, 9999));
        return true;
    }

    public final void r(String str) {
        k kVar = this.z;
        kVar.getClass();
        try {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:" + str));
            kVar.f40971a.startActivity(intent);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("TimelineFragmentService", e2);
        }
        boolean zE = Intrinsics.e(this.o, "GUEST");
        in.swiggy.android.analytics.interfaces.a aVar = this.B;
        in.swiggy.android.analytics.interfaces.a aVar2 = this.B;
        if (zE) {
            aVar.d(aVar2.t("go-guest-timeline", "share_de_call_clicked", this.n, 9999));
        } else {
            OrderInfo orderInfo = this.V;
            aVar.d(aVar2.f(9999, c.c(orderInfo != null ? orderInfo.getOrderType() : null), "click-call-de", this.n, n()));
        }
    }

    public final void s(TimelineResponseData timelineResponseData) {
        OrderInfo orderInfo = timelineResponseData.getOrderInfo();
        h(orderInfo != null ? orderInfo.getOrderType() : null, timelineResponseData.getOrderJobId());
        ObservableArrayList observableArrayList = this.L;
        Iterator<T> it = observableArrayList.iterator();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                String shareableUrl = timelineResponseData.getShareableUrl();
                k kVar = this.z;
                if (shareableUrl == null) {
                    kVar.a(false, false);
                    this.W = new in.swiggy.android.composer.feature.referral.ui.pop.a(26);
                    return;
                }
                SharedPreferences sharedPreferences = this.u;
                int i3 = sharedPreferences.getInt("help.tooltip.shown.count", 0);
                if (i3 < 1) {
                    sharedPreferences.edit().putInt("help.tooltip.shown.count", i3 + 1).apply();
                    z = true;
                }
                if (!this.X) {
                    kVar.a(z, true);
                    this.X = true;
                }
                this.W = new i(this, shareableUrl);
                return;
            }
            Object next = it.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ((in.swiggy.android.dash.timeline.list.viewModel.b) next).f40986j.f(i2 != observableArrayList.size() - 1 ? 0 : 8);
            i2 = i4;
        }
    }

    public final void t(boolean z) {
        ObservableInt observableInt = this.S;
        if (z) {
            observableInt.f(0);
        } else {
            observableInt.f(8);
        }
    }
}
