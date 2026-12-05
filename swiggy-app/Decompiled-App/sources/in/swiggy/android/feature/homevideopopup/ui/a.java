package in.swiggy.android.feature.homevideopopup.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import coil.request.o;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatingVideoFragment f49167a;

    public /* synthetic */ a(FloatingVideoFragment floatingVideoFragment) {
        this.f49167a = floatingVideoFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th;
        Window window;
        Window window2;
        View decorView;
        Context context;
        final FloatingVideoFragment floatingVideoFragment = this.f49167a;
        o oVar = floatingVideoFragment.e1;
        floatingVideoFragment.g1 = new in.swiggy.android.feature.homevideopopup.d(oVar, floatingVideoFragment.H1());
        final int i2 = 0;
        if (!floatingVideoFragment.L1() && (context = floatingVideoFragment.getF30397e()) != null) {
            List listV3 = floatingVideoFragment.I1().V3();
            LinearLayout linearLayout = ((w1) floatingVideoFragment.t1()).E;
            linearLayout.getClass();
            oVar.getClass();
            List<in.swiggy.android.tejas.feature.home.model.pageconfig.g> list = listV3;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar : list) {
                View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.android.commonapp.i.layout_video_progress_view, (ViewGroup) linearLayout, false);
                viewInflate.getClass();
                RoundCornerProgressBarView roundCornerProgressBarView = (RoundCornerProgressBarView) viewInflate;
                oVar.f13376a.put(gVar.e(), roundCornerProgressBarView);
                arrayList.add(roundCornerProgressBarView);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((w1) floatingVideoFragment.t1()).E.addView((View) it.next());
            }
        }
        in.swiggy.android.feature.homevideopopup.d dVar = floatingVideoFragment.g1;
        if (dVar == null) {
            Intrinsics.l("mediaPlayerWrapper");
            throw null;
        }
        Context context2 = ((w1) floatingVideoFragment.t1()).H.getContext();
        context2.getClass();
        SharedPreferences sharedPreferencesF1 = floatingVideoFragment.F1();
        List listV4 = floatingVideoFragment.I1().V3();
        in.swiggy.android.commons.utils.contextservice.c cVar = floatingVideoFragment.W;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        in.swiggy.android.commons.utils.j jVar = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b;
        if (floatingVideoFragment.X == null) {
            Intrinsics.l("videoScaleDownHelper");
            throw null;
        }
        BusinessLine businessLine = floatingVideoFragment.f2;
        jVar.getClass();
        businessLine.getClass();
        in.swiggy.android.commonsui.exoplayer.f fVar = dVar.f49132d;
        if (fVar != null) {
            fVar.a();
        }
        com.google.android.exoplayer2.k kVar = new com.google.android.exoplayer2.k(context2);
        kVar.f17877c = false;
        dVar.f49131c = new q(context2, kVar).a();
        e0 e0Var = dVar.f49131c;
        if (e0Var == null) {
            Intrinsics.l("player");
            throw null;
        }
        dVar.f49132d = new in.swiggy.android.commonsui.exoplayer.f(e0Var, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(13, context2, sharedPreferencesF1));
        List<in.swiggy.android.tejas.feature.home.model.pageconfig.g> list2 = listV4;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar2 : list2) {
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(VideoPlayerUtil.INSTANCE.providesMediaSource(context2, sharedPreferencesF1, in.swiggy.android.commons.utils.imageutil.g.s(gVar2.h(), context2, jVar.c(), jVar.d(), false, businessLine, false, 80), gVar2.e()));
            arrayList2 = arrayList3;
        }
        j0[] j0VarArr = (j0[]) arrayList2.toArray(new j0[0]);
        e0 e0Var2 = dVar.f49131c;
        if (e0Var2 == null) {
            Intrinsics.l("player");
            throw null;
        }
        e0Var2.P0(x.S(j0VarArr));
        e0 e0Var3 = dVar.f49131c;
        if (e0Var3 == null) {
            Intrinsics.l("player");
            throw null;
        }
        e0Var3.b();
        e0 e0Var4 = dVar.f49131c;
        if (e0Var4 == null) {
            Intrinsics.l("player");
            throw null;
        }
        floatingVideoFragment.P = e0Var4;
        final int i3 = 1;
        if (!floatingVideoFragment.L1()) {
            r rVar = floatingVideoFragment.P;
            if (rVar == null) {
                Intrinsics.l("player");
                throw null;
            }
            rVar.v(true);
            ConstraintLayout constraintLayout = ((w1) floatingVideoFragment.t1()).G;
            constraintLayout.getClass();
            androidx.work.impl.utils.a.q(constraintLayout, false);
            floatingVideoFragment.N1();
        }
        StyledPlayerView styledPlayerView = ((w1) floatingVideoFragment.t1()).L;
        r rVar2 = floatingVideoFragment.P;
        if (rVar2 == null) {
            Intrinsics.l("player");
            throw null;
        }
        styledPlayerView.setPlayer(rVar2);
        g gVar3 = new g(floatingVideoFragment);
        floatingVideoFragment.V1 = gVar3;
        r rVar3 = floatingVideoFragment.P;
        if (rVar3 == null) {
            Intrinsics.l("player");
            throw null;
        }
        rVar3.W(gVar3);
        ((w1) floatingVideoFragment.t1()).A.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.feature.homevideopopup.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                String context3;
                Map<String, String> extraData;
                Window window3;
                Window window4;
                View decorView2;
                String str;
                String str2;
                Map<String, String> extraData2;
                String str3;
                int i4 = i2;
                String str4 = "-";
                FloatingVideoFragment floatingVideoFragment2 = floatingVideoFragment;
                switch (i4) {
                    case 0:
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ1 = floatingVideoFragment2.J1();
                            aVar.getClass();
                            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC = p0.l(mapC, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC1 = floatingVideoFragment2.C1();
                            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                                mapC = p0.k(mapC, extraData);
                            }
                            Map map = mapC;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment2.H1();
                            String strE1 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment2.g1;
                            if (dVar2 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA = dVar2.a();
                            String str5 = strA == null ? "" : strA;
                            boolean zL1 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC2 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC2 != null ? analyticsDataC2.getContext() : null;
                            strE1.getClass();
                            aVarH1.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, strE1.equals("swiggy-story-page") ? "click-cross" : "click-floating-card-close", str5, zL1 ? String.valueOf(context3) : "-", map, 8));
                        }
                        floatingVideoFragment2.z1(true, VideoEndReason.CLICK_CROSS);
                        return;
                    case 1:
                        floatingVideoFragment2.A1();
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH2 = floatingVideoFragment2.H1();
                            in.swiggy.android.feature.homevideopopup.d dVar3 = floatingVideoFragment2.g1;
                            if (dVar3 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA2 = dVar3.a();
                            String str6 = strA2 != null ? strA2 : "";
                            r rVar4 = floatingVideoFragment2.P;
                            if (rVar4 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            int iE0 = rVar4.e0();
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId2 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ2 = floatingVideoFragment2.J1();
                            aVar2.getClass();
                            aVarH2.d(iE0, str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, strJ2));
                            return;
                        }
                        return;
                    case 2:
                        if (floatingVideoFragment2.L1() && (str = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str);
                        }
                        ((w1) floatingVideoFragment2.t1()).f10142e.setKeepScreenOn(false);
                        r rVar5 = floatingVideoFragment2.P;
                        if (rVar5 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        rVar5.v(false);
                        FragmentActivity activity = floatingVideoFragment2.getActivity();
                        if (activity != null && (window4 = activity.getWindow()) != null && (decorView2 = window4.getDecorView()) != null) {
                            decorView2.setSystemUiVisibility(floatingVideoFragment2.p1);
                        }
                        FragmentActivity activity2 = floatingVideoFragment2.getActivity();
                        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
                            window3.setStatusBarColor(floatingVideoFragment2.x1);
                        }
                        LinearLayout linearLayout2 = ((w1) floatingVideoFragment2.t1()).E;
                        linearLayout2.getClass();
                        androidx.work.impl.utils.a.f(linearLayout2, false);
                        floatingVideoFragment2.Q.removeCallbacks(floatingVideoFragment2.p2);
                        floatingVideoFragment2.I1().f49124i.f(false);
                        Object parent = ((w1) floatingVideoFragment2.t1()).G.getParent();
                        if (parent != null && (parent instanceof View)) {
                            floatingVideoFragment2.I1().f49126k.f(false);
                            CardView cardView = ((w1) floatingVideoFragment2.t1()).z;
                            cardView.setRadius(cardView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small));
                            cardView.setCardElevation(cardView.getResources().getDimension(in.swiggy.android.dls.h.elevation_raised));
                            cardView.setUseCompatPadding(true);
                            ConstraintLayout constraintLayout2 = ((w1) floatingVideoFragment2.t1()).G;
                            constraintLayout2.getClass();
                            in.swiggy.android.commonsui.utils.b0 b0Var = new in.swiggy.android.commonsui.utils.b0(constraintLayout2, floatingVideoFragment2.a2);
                            b0Var.setDuration(200L);
                            b0Var.setInterpolator(new AccelerateInterpolator());
                            ((w1) floatingVideoFragment2.t1()).G.setLayoutTransition(null);
                            b0Var.setAnimationListener(new h(floatingVideoFragment2, 0));
                            ((w1) floatingVideoFragment2.t1()).G.startAnimation(b0Var);
                        }
                        in.swiggy.android.feature.homevideopopup.a aVarI1 = floatingVideoFragment2.I1();
                        CappingMode cappingMode = CappingMode.CLICK;
                        in.swiggy.android.feature.homevideopopup.d dVar4 = floatingVideoFragment2.g1;
                        if (dVar4 != null) {
                            aVarI1.m4(cappingMode, dVar4.a());
                            return;
                        } else {
                            Intrinsics.l("mediaPlayerWrapper");
                            throw null;
                        }
                    case 3:
                        if (floatingVideoFragment2.L1()) {
                            r rVar6 = floatingVideoFragment2.P;
                            if (rVar6 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            rVar6.f0(2);
                            String str7 = floatingVideoFragment2.X1;
                            if (str7 != null) {
                                floatingVideoFragment2.I1().f4(str7);
                            }
                        }
                        floatingVideoFragment2.I1().f49125j.f(!floatingVideoFragment2.I1().f49125j.b);
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId3 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ3 = floatingVideoFragment2.J1();
                            aVar3.getClass();
                            Map mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, strJ3);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC2 = p0.l(mapC2, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC3 = floatingVideoFragment2.C1();
                            if (analyticsDataC3 != null && (extraData2 = analyticsDataC3.getExtraData()) != null) {
                                mapC2 = p0.k(mapC2, extraData2);
                            }
                            Map map2 = mapC2;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH3 = floatingVideoFragment2.H1();
                            boolean z = floatingVideoFragment2.I1().f49125j.b;
                            String strE2 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar5 = floatingVideoFragment2.g1;
                            if (dVar5 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA3 = dVar5.a();
                            String str8 = strA3 == null ? "" : strA3;
                            boolean zL2 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC4 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC4 != null ? analyticsDataC4.getContext() : null;
                            strE2.getClass();
                            if (zL2) {
                                if (context3 != null) {
                                    str2 = context3;
                                }
                                aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                                return;
                            }
                            str4 = z ? "0" : "1";
                            str2 = str4;
                            aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                            return;
                        }
                        return;
                    default:
                        if (floatingVideoFragment2.L1() && (str3 = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str3);
                        }
                        r rVar7 = floatingVideoFragment2.P;
                        if (rVar7 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        if (rVar7.H()) {
                            floatingVideoFragment2.m2.removeCallbacksAndMessages(null);
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PLAY_20_DP);
                        } else {
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PAUSE_20_DP);
                            FrameLayout frameLayout = ((w1) floatingVideoFragment2.t1()).J;
                            frameLayout.getClass();
                            androidx.work.impl.utils.a.f(frameLayout, false);
                        }
                        r rVar8 = floatingVideoFragment2.P;
                        if (rVar8 != null) {
                            rVar8.v(!rVar8.H());
                            return;
                        } else {
                            Intrinsics.l("player");
                            throw null;
                        }
                }
            }
        });
        ((w1) floatingVideoFragment.t1()).I.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.feature.homevideopopup.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                String context3;
                Map<String, String> extraData;
                Window window3;
                Window window4;
                View decorView2;
                String str;
                String str2;
                Map<String, String> extraData2;
                String str3;
                int i4 = i3;
                String str4 = "-";
                FloatingVideoFragment floatingVideoFragment2 = floatingVideoFragment;
                switch (i4) {
                    case 0:
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ1 = floatingVideoFragment2.J1();
                            aVar.getClass();
                            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC = p0.l(mapC, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC1 = floatingVideoFragment2.C1();
                            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                                mapC = p0.k(mapC, extraData);
                            }
                            Map map = mapC;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment2.H1();
                            String strE1 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment2.g1;
                            if (dVar2 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA = dVar2.a();
                            String str5 = strA == null ? "" : strA;
                            boolean zL1 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC2 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC2 != null ? analyticsDataC2.getContext() : null;
                            strE1.getClass();
                            aVarH1.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, strE1.equals("swiggy-story-page") ? "click-cross" : "click-floating-card-close", str5, zL1 ? String.valueOf(context3) : "-", map, 8));
                        }
                        floatingVideoFragment2.z1(true, VideoEndReason.CLICK_CROSS);
                        return;
                    case 1:
                        floatingVideoFragment2.A1();
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH2 = floatingVideoFragment2.H1();
                            in.swiggy.android.feature.homevideopopup.d dVar3 = floatingVideoFragment2.g1;
                            if (dVar3 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA2 = dVar3.a();
                            String str6 = strA2 != null ? strA2 : "";
                            r rVar4 = floatingVideoFragment2.P;
                            if (rVar4 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            int iE0 = rVar4.e0();
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId2 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ2 = floatingVideoFragment2.J1();
                            aVar2.getClass();
                            aVarH2.d(iE0, str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, strJ2));
                            return;
                        }
                        return;
                    case 2:
                        if (floatingVideoFragment2.L1() && (str = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str);
                        }
                        ((w1) floatingVideoFragment2.t1()).f10142e.setKeepScreenOn(false);
                        r rVar5 = floatingVideoFragment2.P;
                        if (rVar5 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        rVar5.v(false);
                        FragmentActivity activity = floatingVideoFragment2.getActivity();
                        if (activity != null && (window4 = activity.getWindow()) != null && (decorView2 = window4.getDecorView()) != null) {
                            decorView2.setSystemUiVisibility(floatingVideoFragment2.p1);
                        }
                        FragmentActivity activity2 = floatingVideoFragment2.getActivity();
                        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
                            window3.setStatusBarColor(floatingVideoFragment2.x1);
                        }
                        LinearLayout linearLayout2 = ((w1) floatingVideoFragment2.t1()).E;
                        linearLayout2.getClass();
                        androidx.work.impl.utils.a.f(linearLayout2, false);
                        floatingVideoFragment2.Q.removeCallbacks(floatingVideoFragment2.p2);
                        floatingVideoFragment2.I1().f49124i.f(false);
                        Object parent = ((w1) floatingVideoFragment2.t1()).G.getParent();
                        if (parent != null && (parent instanceof View)) {
                            floatingVideoFragment2.I1().f49126k.f(false);
                            CardView cardView = ((w1) floatingVideoFragment2.t1()).z;
                            cardView.setRadius(cardView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small));
                            cardView.setCardElevation(cardView.getResources().getDimension(in.swiggy.android.dls.h.elevation_raised));
                            cardView.setUseCompatPadding(true);
                            ConstraintLayout constraintLayout2 = ((w1) floatingVideoFragment2.t1()).G;
                            constraintLayout2.getClass();
                            in.swiggy.android.commonsui.utils.b0 b0Var = new in.swiggy.android.commonsui.utils.b0(constraintLayout2, floatingVideoFragment2.a2);
                            b0Var.setDuration(200L);
                            b0Var.setInterpolator(new AccelerateInterpolator());
                            ((w1) floatingVideoFragment2.t1()).G.setLayoutTransition(null);
                            b0Var.setAnimationListener(new h(floatingVideoFragment2, 0));
                            ((w1) floatingVideoFragment2.t1()).G.startAnimation(b0Var);
                        }
                        in.swiggy.android.feature.homevideopopup.a aVarI1 = floatingVideoFragment2.I1();
                        CappingMode cappingMode = CappingMode.CLICK;
                        in.swiggy.android.feature.homevideopopup.d dVar4 = floatingVideoFragment2.g1;
                        if (dVar4 != null) {
                            aVarI1.m4(cappingMode, dVar4.a());
                            return;
                        } else {
                            Intrinsics.l("mediaPlayerWrapper");
                            throw null;
                        }
                    case 3:
                        if (floatingVideoFragment2.L1()) {
                            r rVar6 = floatingVideoFragment2.P;
                            if (rVar6 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            rVar6.f0(2);
                            String str7 = floatingVideoFragment2.X1;
                            if (str7 != null) {
                                floatingVideoFragment2.I1().f4(str7);
                            }
                        }
                        floatingVideoFragment2.I1().f49125j.f(!floatingVideoFragment2.I1().f49125j.b);
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId3 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ3 = floatingVideoFragment2.J1();
                            aVar3.getClass();
                            Map mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, strJ3);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC2 = p0.l(mapC2, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC3 = floatingVideoFragment2.C1();
                            if (analyticsDataC3 != null && (extraData2 = analyticsDataC3.getExtraData()) != null) {
                                mapC2 = p0.k(mapC2, extraData2);
                            }
                            Map map2 = mapC2;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH3 = floatingVideoFragment2.H1();
                            boolean z = floatingVideoFragment2.I1().f49125j.b;
                            String strE2 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar5 = floatingVideoFragment2.g1;
                            if (dVar5 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA3 = dVar5.a();
                            String str8 = strA3 == null ? "" : strA3;
                            boolean zL2 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC4 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC4 != null ? analyticsDataC4.getContext() : null;
                            strE2.getClass();
                            if (zL2) {
                                if (context3 != null) {
                                    str2 = context3;
                                }
                                aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                                return;
                            }
                            str4 = z ? "0" : "1";
                            str2 = str4;
                            aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                            return;
                        }
                        return;
                    default:
                        if (floatingVideoFragment2.L1() && (str3 = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str3);
                        }
                        r rVar7 = floatingVideoFragment2.P;
                        if (rVar7 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        if (rVar7.H()) {
                            floatingVideoFragment2.m2.removeCallbacksAndMessages(null);
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PLAY_20_DP);
                        } else {
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PAUSE_20_DP);
                            FrameLayout frameLayout = ((w1) floatingVideoFragment2.t1()).J;
                            frameLayout.getClass();
                            androidx.work.impl.utils.a.f(frameLayout, false);
                        }
                        r rVar8 = floatingVideoFragment2.P;
                        if (rVar8 != null) {
                            rVar8.v(!rVar8.H());
                            return;
                        } else {
                            Intrinsics.l("player");
                            throw null;
                        }
                }
            }
        });
        final int i4 = 2;
        ((w1) floatingVideoFragment.t1()).C.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.feature.homevideopopup.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                String context3;
                Map<String, String> extraData;
                Window window3;
                Window window4;
                View decorView2;
                String str;
                String str2;
                Map<String, String> extraData2;
                String str3;
                int i5 = i4;
                String str4 = "-";
                FloatingVideoFragment floatingVideoFragment2 = floatingVideoFragment;
                switch (i5) {
                    case 0:
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ1 = floatingVideoFragment2.J1();
                            aVar.getClass();
                            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC = p0.l(mapC, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC1 = floatingVideoFragment2.C1();
                            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                                mapC = p0.k(mapC, extraData);
                            }
                            Map map = mapC;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment2.H1();
                            String strE1 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment2.g1;
                            if (dVar2 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA = dVar2.a();
                            String str5 = strA == null ? "" : strA;
                            boolean zL1 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC2 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC2 != null ? analyticsDataC2.getContext() : null;
                            strE1.getClass();
                            aVarH1.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, strE1.equals("swiggy-story-page") ? "click-cross" : "click-floating-card-close", str5, zL1 ? String.valueOf(context3) : "-", map, 8));
                        }
                        floatingVideoFragment2.z1(true, VideoEndReason.CLICK_CROSS);
                        return;
                    case 1:
                        floatingVideoFragment2.A1();
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH2 = floatingVideoFragment2.H1();
                            in.swiggy.android.feature.homevideopopup.d dVar3 = floatingVideoFragment2.g1;
                            if (dVar3 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA2 = dVar3.a();
                            String str6 = strA2 != null ? strA2 : "";
                            r rVar4 = floatingVideoFragment2.P;
                            if (rVar4 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            int iE0 = rVar4.e0();
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId2 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ2 = floatingVideoFragment2.J1();
                            aVar2.getClass();
                            aVarH2.d(iE0, str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, strJ2));
                            return;
                        }
                        return;
                    case 2:
                        if (floatingVideoFragment2.L1() && (str = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str);
                        }
                        ((w1) floatingVideoFragment2.t1()).f10142e.setKeepScreenOn(false);
                        r rVar5 = floatingVideoFragment2.P;
                        if (rVar5 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        rVar5.v(false);
                        FragmentActivity activity = floatingVideoFragment2.getActivity();
                        if (activity != null && (window4 = activity.getWindow()) != null && (decorView2 = window4.getDecorView()) != null) {
                            decorView2.setSystemUiVisibility(floatingVideoFragment2.p1);
                        }
                        FragmentActivity activity2 = floatingVideoFragment2.getActivity();
                        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
                            window3.setStatusBarColor(floatingVideoFragment2.x1);
                        }
                        LinearLayout linearLayout2 = ((w1) floatingVideoFragment2.t1()).E;
                        linearLayout2.getClass();
                        androidx.work.impl.utils.a.f(linearLayout2, false);
                        floatingVideoFragment2.Q.removeCallbacks(floatingVideoFragment2.p2);
                        floatingVideoFragment2.I1().f49124i.f(false);
                        Object parent = ((w1) floatingVideoFragment2.t1()).G.getParent();
                        if (parent != null && (parent instanceof View)) {
                            floatingVideoFragment2.I1().f49126k.f(false);
                            CardView cardView = ((w1) floatingVideoFragment2.t1()).z;
                            cardView.setRadius(cardView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small));
                            cardView.setCardElevation(cardView.getResources().getDimension(in.swiggy.android.dls.h.elevation_raised));
                            cardView.setUseCompatPadding(true);
                            ConstraintLayout constraintLayout2 = ((w1) floatingVideoFragment2.t1()).G;
                            constraintLayout2.getClass();
                            in.swiggy.android.commonsui.utils.b0 b0Var = new in.swiggy.android.commonsui.utils.b0(constraintLayout2, floatingVideoFragment2.a2);
                            b0Var.setDuration(200L);
                            b0Var.setInterpolator(new AccelerateInterpolator());
                            ((w1) floatingVideoFragment2.t1()).G.setLayoutTransition(null);
                            b0Var.setAnimationListener(new h(floatingVideoFragment2, 0));
                            ((w1) floatingVideoFragment2.t1()).G.startAnimation(b0Var);
                        }
                        in.swiggy.android.feature.homevideopopup.a aVarI1 = floatingVideoFragment2.I1();
                        CappingMode cappingMode = CappingMode.CLICK;
                        in.swiggy.android.feature.homevideopopup.d dVar4 = floatingVideoFragment2.g1;
                        if (dVar4 != null) {
                            aVarI1.m4(cappingMode, dVar4.a());
                            return;
                        } else {
                            Intrinsics.l("mediaPlayerWrapper");
                            throw null;
                        }
                    case 3:
                        if (floatingVideoFragment2.L1()) {
                            r rVar6 = floatingVideoFragment2.P;
                            if (rVar6 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            rVar6.f0(2);
                            String str7 = floatingVideoFragment2.X1;
                            if (str7 != null) {
                                floatingVideoFragment2.I1().f4(str7);
                            }
                        }
                        floatingVideoFragment2.I1().f49125j.f(!floatingVideoFragment2.I1().f49125j.b);
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId3 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ3 = floatingVideoFragment2.J1();
                            aVar3.getClass();
                            Map mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, strJ3);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC2 = p0.l(mapC2, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC3 = floatingVideoFragment2.C1();
                            if (analyticsDataC3 != null && (extraData2 = analyticsDataC3.getExtraData()) != null) {
                                mapC2 = p0.k(mapC2, extraData2);
                            }
                            Map map2 = mapC2;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH3 = floatingVideoFragment2.H1();
                            boolean z = floatingVideoFragment2.I1().f49125j.b;
                            String strE2 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar5 = floatingVideoFragment2.g1;
                            if (dVar5 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA3 = dVar5.a();
                            String str8 = strA3 == null ? "" : strA3;
                            boolean zL2 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC4 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC4 != null ? analyticsDataC4.getContext() : null;
                            strE2.getClass();
                            if (zL2) {
                                if (context3 != null) {
                                    str2 = context3;
                                }
                                aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                                return;
                            }
                            str4 = z ? "0" : "1";
                            str2 = str4;
                            aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                            return;
                        }
                        return;
                    default:
                        if (floatingVideoFragment2.L1() && (str3 = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str3);
                        }
                        r rVar7 = floatingVideoFragment2.P;
                        if (rVar7 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        if (rVar7.H()) {
                            floatingVideoFragment2.m2.removeCallbacksAndMessages(null);
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PLAY_20_DP);
                        } else {
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PAUSE_20_DP);
                            FrameLayout frameLayout = ((w1) floatingVideoFragment2.t1()).J;
                            frameLayout.getClass();
                            androidx.work.impl.utils.a.f(frameLayout, false);
                        }
                        r rVar8 = floatingVideoFragment2.P;
                        if (rVar8 != null) {
                            rVar8.v(!rVar8.H());
                            return;
                        } else {
                            Intrinsics.l("player");
                            throw null;
                        }
                }
            }
        });
        r rVar4 = floatingVideoFragment.P;
        if (rVar4 == null) {
            Intrinsics.l("player");
            throw null;
        }
        rVar4.O();
        r rVar5 = floatingVideoFragment.P;
        if (rVar5 == null) {
            Intrinsics.l("player");
            throw null;
        }
        rVar5.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        final int i5 = 3;
        ((w1) floatingVideoFragment.t1()).w.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.feature.homevideopopup.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                String context3;
                Map<String, String> extraData;
                Window window3;
                Window window4;
                View decorView2;
                String str;
                String str2;
                Map<String, String> extraData2;
                String str3;
                int i6 = i5;
                String str4 = "-";
                FloatingVideoFragment floatingVideoFragment2 = floatingVideoFragment;
                switch (i6) {
                    case 0:
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ1 = floatingVideoFragment2.J1();
                            aVar.getClass();
                            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC = p0.l(mapC, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC1 = floatingVideoFragment2.C1();
                            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                                mapC = p0.k(mapC, extraData);
                            }
                            Map map = mapC;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment2.H1();
                            String strE1 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment2.g1;
                            if (dVar2 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA = dVar2.a();
                            String str5 = strA == null ? "" : strA;
                            boolean zL1 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC2 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC2 != null ? analyticsDataC2.getContext() : null;
                            strE1.getClass();
                            aVarH1.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, strE1.equals("swiggy-story-page") ? "click-cross" : "click-floating-card-close", str5, zL1 ? String.valueOf(context3) : "-", map, 8));
                        }
                        floatingVideoFragment2.z1(true, VideoEndReason.CLICK_CROSS);
                        return;
                    case 1:
                        floatingVideoFragment2.A1();
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH2 = floatingVideoFragment2.H1();
                            in.swiggy.android.feature.homevideopopup.d dVar3 = floatingVideoFragment2.g1;
                            if (dVar3 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA2 = dVar3.a();
                            String str6 = strA2 != null ? strA2 : "";
                            r rVar6 = floatingVideoFragment2.P;
                            if (rVar6 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            int iE0 = rVar6.e0();
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId2 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ2 = floatingVideoFragment2.J1();
                            aVar2.getClass();
                            aVarH2.d(iE0, str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, strJ2));
                            return;
                        }
                        return;
                    case 2:
                        if (floatingVideoFragment2.L1() && (str = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str);
                        }
                        ((w1) floatingVideoFragment2.t1()).f10142e.setKeepScreenOn(false);
                        r rVar7 = floatingVideoFragment2.P;
                        if (rVar7 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        rVar7.v(false);
                        FragmentActivity activity = floatingVideoFragment2.getActivity();
                        if (activity != null && (window4 = activity.getWindow()) != null && (decorView2 = window4.getDecorView()) != null) {
                            decorView2.setSystemUiVisibility(floatingVideoFragment2.p1);
                        }
                        FragmentActivity activity2 = floatingVideoFragment2.getActivity();
                        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
                            window3.setStatusBarColor(floatingVideoFragment2.x1);
                        }
                        LinearLayout linearLayout2 = ((w1) floatingVideoFragment2.t1()).E;
                        linearLayout2.getClass();
                        androidx.work.impl.utils.a.f(linearLayout2, false);
                        floatingVideoFragment2.Q.removeCallbacks(floatingVideoFragment2.p2);
                        floatingVideoFragment2.I1().f49124i.f(false);
                        Object parent = ((w1) floatingVideoFragment2.t1()).G.getParent();
                        if (parent != null && (parent instanceof View)) {
                            floatingVideoFragment2.I1().f49126k.f(false);
                            CardView cardView = ((w1) floatingVideoFragment2.t1()).z;
                            cardView.setRadius(cardView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small));
                            cardView.setCardElevation(cardView.getResources().getDimension(in.swiggy.android.dls.h.elevation_raised));
                            cardView.setUseCompatPadding(true);
                            ConstraintLayout constraintLayout2 = ((w1) floatingVideoFragment2.t1()).G;
                            constraintLayout2.getClass();
                            in.swiggy.android.commonsui.utils.b0 b0Var = new in.swiggy.android.commonsui.utils.b0(constraintLayout2, floatingVideoFragment2.a2);
                            b0Var.setDuration(200L);
                            b0Var.setInterpolator(new AccelerateInterpolator());
                            ((w1) floatingVideoFragment2.t1()).G.setLayoutTransition(null);
                            b0Var.setAnimationListener(new h(floatingVideoFragment2, 0));
                            ((w1) floatingVideoFragment2.t1()).G.startAnimation(b0Var);
                        }
                        in.swiggy.android.feature.homevideopopup.a aVarI1 = floatingVideoFragment2.I1();
                        CappingMode cappingMode = CappingMode.CLICK;
                        in.swiggy.android.feature.homevideopopup.d dVar4 = floatingVideoFragment2.g1;
                        if (dVar4 != null) {
                            aVarI1.m4(cappingMode, dVar4.a());
                            return;
                        } else {
                            Intrinsics.l("mediaPlayerWrapper");
                            throw null;
                        }
                    case 3:
                        if (floatingVideoFragment2.L1()) {
                            r rVar8 = floatingVideoFragment2.P;
                            if (rVar8 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            rVar8.f0(2);
                            String str7 = floatingVideoFragment2.X1;
                            if (str7 != null) {
                                floatingVideoFragment2.I1().f4(str7);
                            }
                        }
                        floatingVideoFragment2.I1().f49125j.f(!floatingVideoFragment2.I1().f49125j.b);
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId3 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ3 = floatingVideoFragment2.J1();
                            aVar3.getClass();
                            Map mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, strJ3);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC2 = p0.l(mapC2, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC3 = floatingVideoFragment2.C1();
                            if (analyticsDataC3 != null && (extraData2 = analyticsDataC3.getExtraData()) != null) {
                                mapC2 = p0.k(mapC2, extraData2);
                            }
                            Map map2 = mapC2;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH3 = floatingVideoFragment2.H1();
                            boolean z = floatingVideoFragment2.I1().f49125j.b;
                            String strE2 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar5 = floatingVideoFragment2.g1;
                            if (dVar5 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA3 = dVar5.a();
                            String str8 = strA3 == null ? "" : strA3;
                            boolean zL2 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC4 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC4 != null ? analyticsDataC4.getContext() : null;
                            strE2.getClass();
                            if (zL2) {
                                if (context3 != null) {
                                    str2 = context3;
                                }
                                aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                                return;
                            }
                            str4 = z ? "0" : "1";
                            str2 = str4;
                            aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                            return;
                        }
                        return;
                    default:
                        if (floatingVideoFragment2.L1() && (str3 = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str3);
                        }
                        r rVar9 = floatingVideoFragment2.P;
                        if (rVar9 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        if (rVar9.H()) {
                            floatingVideoFragment2.m2.removeCallbacksAndMessages(null);
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PLAY_20_DP);
                        } else {
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PAUSE_20_DP);
                            FrameLayout frameLayout = ((w1) floatingVideoFragment2.t1()).J;
                            frameLayout.getClass();
                            androidx.work.impl.utils.a.f(frameLayout, false);
                        }
                        r rVar10 = floatingVideoFragment2.P;
                        if (rVar10 != null) {
                            rVar10.v(!rVar10.H());
                            return;
                        } else {
                            Intrinsics.l("player");
                            throw null;
                        }
                }
            }
        });
        final int i6 = 4;
        ((w1) floatingVideoFragment.t1()).J.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.feature.homevideopopup.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                String context3;
                Map<String, String> extraData;
                Window window3;
                Window window4;
                View decorView2;
                String str;
                String str2;
                Map<String, String> extraData2;
                String str3;
                int i7 = i6;
                String str4 = "-";
                FloatingVideoFragment floatingVideoFragment2 = floatingVideoFragment;
                switch (i7) {
                    case 0:
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ1 = floatingVideoFragment2.J1();
                            aVar.getClass();
                            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC = p0.l(mapC, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC1 = floatingVideoFragment2.C1();
                            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                                mapC = p0.k(mapC, extraData);
                            }
                            Map map = mapC;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment2.H1();
                            String strE1 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment2.g1;
                            if (dVar2 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA = dVar2.a();
                            String str5 = strA == null ? "" : strA;
                            boolean zL1 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC2 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC2 != null ? analyticsDataC2.getContext() : null;
                            strE1.getClass();
                            aVarH1.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH1, strE1, strE1.equals("swiggy-story-page") ? "click-cross" : "click-floating-card-close", str5, zL1 ? String.valueOf(context3) : "-", map, 8));
                        }
                        floatingVideoFragment2.z1(true, VideoEndReason.CLICK_CROSS);
                        return;
                    case 1:
                        floatingVideoFragment2.A1();
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH2 = floatingVideoFragment2.H1();
                            in.swiggy.android.feature.homevideopopup.d dVar3 = floatingVideoFragment2.g1;
                            if (dVar3 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA2 = dVar3.a();
                            String str6 = strA2 != null ? strA2 : "";
                            r rVar6 = floatingVideoFragment2.P;
                            if (rVar6 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            int iE0 = rVar6.e0();
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId2 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ2 = floatingVideoFragment2.J1();
                            aVar2.getClass();
                            aVarH2.d(iE0, str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, strJ2));
                            return;
                        }
                        return;
                    case 2:
                        if (floatingVideoFragment2.L1() && (str = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str);
                        }
                        ((w1) floatingVideoFragment2.t1()).f10142e.setKeepScreenOn(false);
                        r rVar7 = floatingVideoFragment2.P;
                        if (rVar7 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        rVar7.v(false);
                        FragmentActivity activity = floatingVideoFragment2.getActivity();
                        if (activity != null && (window4 = activity.getWindow()) != null && (decorView2 = window4.getDecorView()) != null) {
                            decorView2.setSystemUiVisibility(floatingVideoFragment2.p1);
                        }
                        FragmentActivity activity2 = floatingVideoFragment2.getActivity();
                        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
                            window3.setStatusBarColor(floatingVideoFragment2.x1);
                        }
                        LinearLayout linearLayout2 = ((w1) floatingVideoFragment2.t1()).E;
                        linearLayout2.getClass();
                        androidx.work.impl.utils.a.f(linearLayout2, false);
                        floatingVideoFragment2.Q.removeCallbacks(floatingVideoFragment2.p2);
                        floatingVideoFragment2.I1().f49124i.f(false);
                        Object parent = ((w1) floatingVideoFragment2.t1()).G.getParent();
                        if (parent != null && (parent instanceof View)) {
                            floatingVideoFragment2.I1().f49126k.f(false);
                            CardView cardView = ((w1) floatingVideoFragment2.t1()).z;
                            cardView.setRadius(cardView.getResources().getDimension(in.swiggy.android.dls.h.corner_radius_small));
                            cardView.setCardElevation(cardView.getResources().getDimension(in.swiggy.android.dls.h.elevation_raised));
                            cardView.setUseCompatPadding(true);
                            ConstraintLayout constraintLayout2 = ((w1) floatingVideoFragment2.t1()).G;
                            constraintLayout2.getClass();
                            in.swiggy.android.commonsui.utils.b0 b0Var = new in.swiggy.android.commonsui.utils.b0(constraintLayout2, floatingVideoFragment2.a2);
                            b0Var.setDuration(200L);
                            b0Var.setInterpolator(new AccelerateInterpolator());
                            ((w1) floatingVideoFragment2.t1()).G.setLayoutTransition(null);
                            b0Var.setAnimationListener(new h(floatingVideoFragment2, 0));
                            ((w1) floatingVideoFragment2.t1()).G.startAnimation(b0Var);
                        }
                        in.swiggy.android.feature.homevideopopup.a aVarI1 = floatingVideoFragment2.I1();
                        CappingMode cappingMode = CappingMode.CLICK;
                        in.swiggy.android.feature.homevideopopup.d dVar4 = floatingVideoFragment2.g1;
                        if (dVar4 != null) {
                            aVarI1.m4(cappingMode, dVar4.a());
                            return;
                        } else {
                            Intrinsics.l("mediaPlayerWrapper");
                            throw null;
                        }
                    case 3:
                        if (floatingVideoFragment2.L1()) {
                            r rVar8 = floatingVideoFragment2.P;
                            if (rVar8 == null) {
                                Intrinsics.l("player");
                                throw null;
                            }
                            rVar8.f0(2);
                            String str7 = floatingVideoFragment2.X1;
                            if (str7 != null) {
                                floatingVideoFragment2.I1().f4(str7);
                            }
                        }
                        floatingVideoFragment2.I1().f49125j.f(!floatingVideoFragment2.I1().f49125j.b);
                        if (floatingVideoFragment2.M1()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String requestId3 = floatingVideoFragment2.I1().b4().getRequestId();
                            String strJ3 = floatingVideoFragment2.J1();
                            aVar3.getClass();
                            Map mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, strJ3);
                            if (floatingVideoFragment2.f2 == BusinessLine.Instamart) {
                                mapC2 = p0.l(mapC2, new Pair("bl", "IM"));
                            }
                            AnalyticsData analyticsDataC3 = floatingVideoFragment2.C1();
                            if (analyticsDataC3 != null && (extraData2 = analyticsDataC3.getExtraData()) != null) {
                                mapC2 = p0.k(mapC2, extraData2);
                            }
                            Map map2 = mapC2;
                            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH3 = floatingVideoFragment2.H1();
                            boolean z = floatingVideoFragment2.I1().f49125j.b;
                            String strE2 = floatingVideoFragment2.E1();
                            in.swiggy.android.feature.homevideopopup.d dVar5 = floatingVideoFragment2.g1;
                            if (dVar5 == null) {
                                Intrinsics.l("mediaPlayerWrapper");
                                throw null;
                            }
                            String strA3 = dVar5.a();
                            String str8 = strA3 == null ? "" : strA3;
                            boolean zL2 = floatingVideoFragment2.L1();
                            AnalyticsData analyticsDataC4 = floatingVideoFragment2.C1();
                            context3 = analyticsDataC4 != null ? analyticsDataC4.getContext() : null;
                            strE2.getClass();
                            if (zL2) {
                                if (context3 != null) {
                                    str2 = context3;
                                }
                                aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                                return;
                            }
                            str4 = z ? "0" : "1";
                            str2 = str4;
                            aVarH3.f39206a.d(in.swiggy.android.customisationsheets.analytics.interfaces.a.b(aVarH3, strE2, "click-floating-card-mute", str8, str2, map2, 8));
                            return;
                        }
                        return;
                    default:
                        if (floatingVideoFragment2.L1() && (str3 = floatingVideoFragment2.X1) != null) {
                            floatingVideoFragment2.I1().f4(str3);
                        }
                        r rVar9 = floatingVideoFragment2.P;
                        if (rVar9 == null) {
                            Intrinsics.l("player");
                            throw null;
                        }
                        if (rVar9.H()) {
                            floatingVideoFragment2.m2.removeCallbacksAndMessages(null);
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PLAY_20_DP);
                        } else {
                            ((w1) floatingVideoFragment2.t1()).K.setIcon(Icon.PAUSE_20_DP);
                            FrameLayout frameLayout = ((w1) floatingVideoFragment2.t1()).J;
                            frameLayout.getClass();
                            androidx.work.impl.utils.a.f(frameLayout, false);
                        }
                        r rVar10 = floatingVideoFragment2.P;
                        if (rVar10 != null) {
                            rVar10.v(!rVar10.H());
                            return;
                        } else {
                            Intrinsics.l("player");
                            throw null;
                        }
                }
            }
        });
        ((w1) floatingVideoFragment.t1()).G.post(new d(floatingVideoFragment, i2));
        FragmentActivity activity = floatingVideoFragment.getActivity();
        floatingVideoFragment.p1 = (activity == null || (window2 = activity.getWindow()) == null || (decorView = window2.getDecorView()) == null) ? 0 : decorView.getSystemUiVisibility();
        FragmentActivity activity2 = floatingVideoFragment.getActivity();
        floatingVideoFragment.x1 = (activity2 == null || (window = activity2.getWindow()) == null) ? 0 : window.getStatusBarColor();
        if (floatingVideoFragment.I1().u.b == PopupPosition.FULL_SCREEN) {
            floatingVideoFragment.O1();
            r rVar6 = floatingVideoFragment.P;
            if (rVar6 == null) {
                Intrinsics.l("player");
                throw null;
            }
            rVar6.v(true);
            CardView cardView = ((w1) floatingVideoFragment.t1()).z;
            cardView.setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            cardView.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            cardView.setUseCompatPadding(false);
            floatingVideoFragment.R1(false);
            th = null;
            n.w(LifecycleOwnerKt.getLifecycleScope(floatingVideoFragment), null, null, new FloatingVideoFragment$checkIfVideoHeaderChangesAreEnabled$1(floatingVideoFragment, null), 3);
            floatingVideoFragment.I1().f49127l.f(false);
        } else {
            th = null;
            floatingVideoFragment.Q1();
        }
        Lifecycle lifecycle = floatingVideoFragment.getLifecycle();
        in.swiggy.android.feature.homevideopopup.d dVar2 = floatingVideoFragment.g1;
        if (dVar2 != null) {
            lifecycle.addObserver(dVar2);
            return Unit.f87273a;
        }
        Intrinsics.l("mediaPlayerWrapper");
        throw th;
    }
}
