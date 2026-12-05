package in.swiggy.android.mxn.feature.habitforming;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationType;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestonesWidget;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestoneState;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestonesWidgetType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.g, s, in.swiggy.android.mvvm.base.a {
    public final ObservableInt A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final ObservableFloat D;
    public final Lazy E;
    public final ObservableInt F;
    public m G;
    public final a H;
    public in.swiggy.android.track.v4.viewmodels.l I;
    public j J;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f58880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.habitforming.models.a f58881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f58882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f58883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f58884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f58886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f58887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f58888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f58889m;
    public in.swiggy.android.listingkit.interfaces.k n;
    public in.swiggy.android.commons.utils.contextservice.c o;
    public in.swiggy.android.mvvm.services.k p;
    public in.swiggy.android.analytics.interfaces.a q;
    public SharedPreferences r;
    public u1 s;
    public final q t;
    public final ObservableBoolean u;
    public final ObservableInt v;
    public final ObservableInt w;
    public final ObservableInt x;
    public final ObservableInt y;
    public final ObservableArrayList z;

    public b(in.swiggy.android.tejas.feature.listing.habitforming.models.a aVar, AnalyticsData analyticsData, BusinessLine businessLine, Function0 function0) {
        aVar.getClass();
        businessLine.getClass();
        this.f58880d = in.swiggy.android.commons.utils.f.b();
        this.f58881e = aVar;
        this.f58882f = analyticsData;
        this.f58883g = businessLine;
        this.f58884h = function0;
        this.f58886j = new ArrayList();
        this.f58887k = aVar.a().getNumberOfMilestones();
        this.f58888l = aVar.a().getCurrentStateIndex();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.t = kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a.plus(kotlinx.coroutines.n.d()));
        this.u = new ObservableBoolean(false);
        this.v = new ObservableInt(0);
        this.w = new ObservableInt(0);
        this.x = new ObservableInt(0);
        this.y = new ObservableInt(0);
        this.z = new ObservableArrayList();
        this.A = new ObservableInt(0);
        this.B = new ObservableBoolean(true);
        this.C = new ObservableBoolean(false);
        this.D = new ObservableFloat(1.0f);
        this.E = LazyKt.lazy(new a(this, 0));
        this.F = new ObservableInt(0);
        this.H = new a(this, 1);
        this.J = new j(null, null);
    }

    public static void Z3(b bVar) {
        SharedPreferences sharedPreferences = bVar.r;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        if (sharedPreferences.getBoolean("milestone_animation_shown", false)) {
            return;
        }
        u1 u1Var = bVar.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        bVar.s = kotlinx.coroutines.n.w(bVar.t, null, null, new FoodDiscoverMilestonesViewModel$startSequentialAnimation$1(bVar, null), 3);
    }

    @Override // in.swiggy.android.commons.utils.s
    public final b0 L1() {
        return this.f58880d.L1();
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z R0() {
        return this.f58880d.R0();
    }

    public final String R3(int i2, DiscoverMilestone discoverMilestone) {
        String strC;
        String strB;
        Map<String, String> extraData;
        Callout calloutC;
        Callout calloutC2;
        try {
            Pair pair = new Pair("milestone", String.valueOf(i2));
            if (discoverMilestone == null || (calloutC2 = discoverMilestone.getCalloutInfo()) == null || (strC = calloutC2.getHeading()) == null) {
                strC = "";
            }
            Pair pair2 = new Pair("benifit_header", strC);
            if (discoverMilestone == null || (calloutC = discoverMilestone.getCalloutInfo()) == null || (strB = calloutC.getDescription()) == null) {
                strB = "";
            }
            HashMap mapE = p0.e(pair, pair2, new Pair("benifit_footer", strB), new Pair("benifit_used", String.valueOf((discoverMilestone != null ? discoverMilestone.getStatus() : null) == MilestoneState.MILESTONE_STATE_USED)), new Pair("benifit_unlocked", String.valueOf((discoverMilestone != null ? discoverMilestone.getStatus() : null) != MilestoneState.MILESTONE_STATE_LOCKED)));
            AnalyticsData analyticsData = this.f58882f;
            if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                mapE.putAll(extraData);
            }
            String strC2 = kotlin.jvm.internal.m.t().c(mapE);
            strC2.getClass();
            return strC2;
        } catch (Exception e2) {
            w.g(e2.toString());
            return "";
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c S3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.o;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a T3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k U3() {
        in.swiggy.android.mvvm.services.k kVar = this.p;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void V3(p pVar) {
        String screenName;
        Map<String, String> mapC;
        Integer position;
        in.swiggy.android.tejas.feature.listing.habitforming.models.a aVar = this.f58881e;
        AnimationType animationTypeA = aVar.a().getAnimationType();
        AnimationType animationType = AnimationType.ANIMATION_TYPE_MILESTONE_UNLOCKED;
        ArrayList arrayList = this.f58886j;
        if (animationTypeA == animationType && !this.f58889m) {
            this.f58889m = true;
            p pVar2 = (p) com.facebook.appevents.j.L(this.f58888l, arrayList);
            if (pVar2 != null) {
                pVar2.f58931i = false;
                pVar2.f58927e = false;
                pVar2.f58932j.f(false);
                ObservableField observableField = pVar2.f58935m;
                Boolean bool = Boolean.FALSE;
                observableField.f(new Pair(bool, bool));
            }
            this.C.f(false);
            this.D.f(1.0f);
        }
        p pVar3 = (p) com.facebook.appevents.j.L(this.f58888l, arrayList);
        if (pVar3 != null) {
            ObservableField observableField2 = pVar3.f58935m;
            Boolean bool2 = Boolean.TRUE;
            observableField2.f(new Pair(bool2, bool2));
        }
        int iIndexOf = arrayList.indexOf(pVar);
        this.f58888l = iIndexOf;
        p pVar4 = (p) com.facebook.appevents.j.L(iIndexOf, arrayList);
        if (pVar4 != null) {
            pVar4.f58935m.f(new Pair(Boolean.TRUE, Boolean.FALSE));
        }
        m mVar = this.G;
        if (mVar == null) {
            Intrinsics.l("milestoneInfoItemViewModel");
            throw null;
        }
        DiscoverMilestone discoverMilestone = pVar.f58924a;
        discoverMilestone.getClass();
        mVar.f58907a = discoverMilestone;
        MilestoneState milestoneStateE = discoverMilestone.getStatus();
        MilestoneState milestoneState = MilestoneState.MILESTONE_STATE_LOCKED;
        ObservableBoolean observableBoolean = mVar.f58914i;
        if (milestoneStateE == milestoneState) {
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
        }
        mVar.f(discoverMilestone);
        mVar.d(discoverMilestone);
        mVar.g(discoverMilestone);
        mVar.b(discoverMilestone);
        a4();
        in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
        AnalyticsData analyticsData = this.f58882f;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "food-page";
        }
        String str = screenName;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        String strR3 = R3(this.f58888l, (DiscoverMilestone) com.facebook.appevents.j.L(this.f58888l, aVar.a().getDiscoverMilestones()));
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = p0.c();
        }
        T3().d(aVarT3.s(str, "habit_formation_widget_benifit_click", "", iIntValue, strR3, mapC));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02b1  */
    public final void W3() {
        Float f2;
        int iD;
        List listE;
        List listE2;
        List listE3;
        this.f58889m = false;
        in.swiggy.android.tejas.feature.listing.habitforming.models.a aVar = this.f58881e;
        boolean z = aVar.a().getViewType() == MilestonesWidgetType.VIEW_TYPE_IM_HORIZONTAL;
        ObservableBoolean observableBoolean = this.u;
        observableBoolean.f(z);
        this.f58888l = aVar.a().getCurrentStateIndex();
        int iF = aVar.a().getNumberOfMilestones();
        this.f58887k = iF;
        Float f3 = in.swiggy.android.mxn.utils.b.f60092a;
        if (iF == 2) {
            f2 = in.swiggy.android.mxn.utils.b.f60095e;
        } else if (iF == 3) {
            f2 = in.swiggy.android.mxn.utils.b.f60097g;
        } else if (iF != 4) {
            f2 = iF != 5 ? null : in.swiggy.android.mxn.utils.b.f60093c;
        } else {
            f2 = in.swiggy.android.mxn.utils.b.f60092a;
        }
        if (f2 != null) {
            iD = (int) f2.floatValue();
        } else {
            float fQ = (U3().q() - (in.swiggy.android.utils.k.d(60.0f, S3()) * iF)) - in.swiggy.android.utils.k.d(32.0f, S3());
            int i2 = iF - 1;
            iD = (int) (((in.swiggy.android.utils.k.d(6.0f, S3()) * (i2 * 2)) + fQ) / i2);
        }
        this.f58885i = iD;
        DiscoverMilestone discoverMilestone = (DiscoverMilestone) com.facebook.appevents.j.L(this.f58888l, aVar.a().getDiscoverMilestones());
        Callout calloutB = aVar.a().getCallout();
        in.swiggy.android.commons.utils.contextservice.c cVarS3 = S3();
        in.swiggy.android.mvvm.services.k kVarU3 = U3();
        boolean z2 = observableBoolean.b;
        m mVar = new m(discoverMilestone, calloutB, this, cVarS3, kVarU3, z2, X3());
        DiscoverMilestone discoverMilestone2 = mVar.f58907a;
        MilestoneState milestoneStateE = discoverMilestone2 != null ? discoverMilestone2.getStatus() : null;
        MilestoneState milestoneState = MilestoneState.MILESTONE_STATE_LOCKED;
        ObservableBoolean observableBoolean2 = mVar.f58914i;
        if (milestoneStateE == milestoneState) {
            observableBoolean2.f(true);
        } else {
            observableBoolean2.f(false);
        }
        mVar.f(mVar.f58907a);
        mVar.d(mVar.f58907a);
        mVar.g(mVar.f58907a);
        mVar.b(mVar.f58907a);
        if (z2) {
            mVar.n.f(TextStyleV2.BODY1_NEUTRAL_BOLD);
            mVar.o.f(TextStyleV2.BODY3_NEUTRAL_REGULAR);
            mVar.p.f(TextStyleV2.OVERLINE_NEUTRAL_BOLD);
        }
        this.G = mVar;
        ArrayList arrayList = this.f58886j;
        arrayList.clear();
        for (DiscoverMilestone discoverMilestone3 : aVar.a().getDiscoverMilestones()) {
            in.swiggy.android.commons.utils.contextservice.c cVarS4 = S3();
            p pVar = new p(discoverMilestone3, this, cVarS4, U3());
            pVar.f58933k = in.swiggy.android.commons.utils.contextservice.c.j(cVarS4, discoverMilestone3.getAnimationInfo().getLottie());
            pVar.f58934l = in.swiggy.android.commons.utils.contextservice.c.j(cVarS4, discoverMilestone3.getAnimationInfo().getUnlockedLottie());
            ObservableBoolean observableBoolean3 = pVar.f58932j;
            observableBoolean3.f(false);
            DiscoverMilestonesWidget discoverMilestonesWidget = pVar.f58928f;
            if ((discoverMilestonesWidget != null ? discoverMilestonesWidget.getAnimationType() : null) != AnimationType.ANIMATION_TYPE_MILESTONE_UNLOCKED || discoverMilestonesWidget == null || (listE2 = discoverMilestonesWidget.getDiscoverMilestones()) == null || this.f58888l != listE2.indexOf(discoverMilestone3) || StringsKt.T(discoverMilestone3.getAnimationInfo().getUnlockedLottie()) || discoverMilestonesWidget == null || (listE3 = discoverMilestonesWidget.getDiscoverMilestones()) == null || this.f58888l != listE3.indexOf(discoverMilestone3)) {
                boolean z3 = (discoverMilestonesWidget == null || (listE = discoverMilestonesWidget.getDiscoverMilestones()) == null || this.f58888l != listE.indexOf(discoverMilestone3)) ? false : true;
                ObservableField observableField = pVar.f58935m;
                if (z3) {
                    Boolean bool = Boolean.FALSE;
                    observableField.f(new Pair(bool, bool));
                } else {
                    observableField.f(new Pair(Boolean.FALSE, Boolean.TRUE));
                }
            } else {
                pVar.f58931i = true;
                observableBoolean3.f(true);
            }
            arrayList.add(pVar);
        }
        ObservableArrayList observableArrayList = this.z;
        observableArrayList.clear();
        int iN = observableBoolean.b ? U3().n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : U3().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            observableArrayList.add(arrayList.get(i3));
            int i4 = i3 + 1;
            if (i4 != arrayList.size()) {
                int i5 = this.f58885i;
                boolean z4 = i3 < this.f58888l;
                boolean z5 = observableBoolean.b;
                m mVar2 = this.G;
                if (mVar2 == null) {
                    Intrinsics.l("milestoneInfoItemViewModel");
                    throw null;
                }
                observableArrayList.add(new n(i5, iN, z4, z5, mVar2.f58912g));
            }
            i3 = i4;
        }
        a4();
        if (aVar.a().getAnimationType() == AnimationType.ANIMATION_TYPE_MILESTONE_UNLOCKED && !this.f58889m) {
            this.D.f(0.5f);
        }
        boolean z6 = observableBoolean.b;
        ObservableInt observableInt = this.F;
        if (z6) {
            this.v.f(U3().n(in.swiggy.android.commonsui.ui.g.dimen_1dp));
            observableInt.f(in.swiggy.android.mxn.j.discovery_milestone_items_im_gradient);
        } else {
            observableInt.f(0);
        }
        int size2 = aVar.a().getDiscoverMilestones().size();
        ObservableInt observableInt2 = this.w;
        if (size2 == 3) {
            observableInt2.f(U3().n(in.swiggy.android.commonsui.ui.g.dimen_48dp));
        } else if (aVar.a().getDiscoverMilestones().size() == 2) {
            observableInt2.f(U3().n(in.swiggy.android.commonsui.ui.g.dimen_72dp));
        }
        boolean z7 = observableBoolean.b;
        ObservableInt observableInt3 = this.x;
        if (z7) {
            AnalyticsData analyticsData = this.f58882f;
            if (Intrinsics.e(analyticsData != null ? analyticsData.getScreenName() : null, "im_track_v4")) {
                observableInt3.f(U3().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            } else {
                observableInt3.f(U3().n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
            }
        } else {
            observableInt3.f(U3().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        }
        boolean zX3 = X3();
        ObservableInt observableInt4 = this.y;
        if (zX3) {
            observableInt4.f(U3().a(in.swiggy.android.mxn.h.im_habit_forming_widget_stroke_color));
        } else {
            observableInt4.f(U3().a(in.swiggy.android.mxn.h.habit_forming_widget_stroke_color));
        }
    }

    public final boolean X3() {
        if (this.f58883g == BusinessLine.Instamart) {
            return true;
        }
        AnalyticsData analyticsData = this.f58882f;
        return Intrinsics.e(analyticsData != null ? analyticsData.getScreenName() : null, "im_track_v4");
    }

    public final void Y3() {
        HashMap map = new HashMap();
        map.put("bl", "IM");
        AnalyticsData analyticsData = this.f58882f;
        if (analyticsData != null) {
            in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
            String screenName = analyticsData.getScreenName();
            Integer position = analyticsData.getPosition();
            T3().a(aVarT3.v(position != null ? position.intValue() : 9999, screenName, "impression-habit-formation-onboarding", "", map));
        }
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z Z2() {
        return this.f58880d.Z2();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    public final void a4() {
        int iD;
        Float f2;
        Float f3 = in.swiggy.android.mxn.utils.b.f60092a;
        int i2 = this.f58888l;
        int i3 = this.f58887k;
        ArrayList arrayList = in.swiggy.android.mxn.utils.b.f60096f;
        ArrayList arrayList2 = in.swiggy.android.mxn.utils.b.f60098h;
        ArrayList arrayList3 = in.swiggy.android.mxn.utils.b.b;
        ArrayList arrayList4 = in.swiggy.android.mxn.utils.b.f60094d;
        Float f4 = null;
        try {
            if (i3 == 2) {
                if (i2 == 0) {
                    f2 = (Float) arrayList.get(0);
                } else if (i2 == 1) {
                    f2 = (Float) arrayList.get(1);
                }
                f4 = f2;
            } else if (i3 == 3) {
                if (i2 == 0) {
                    f2 = (Float) arrayList2.get(0);
                } else if (i2 == 1) {
                    f2 = (Float) arrayList2.get(1);
                } else if (i2 == 2) {
                    f2 = (Float) arrayList2.get(2);
                }
                f4 = f2;
            } else if (i3 == 4) {
                if (i2 == 0) {
                    f2 = (Float) arrayList3.get(0);
                } else if (i2 == 1) {
                    f2 = (Float) arrayList3.get(1);
                } else if (i2 == 2) {
                    f2 = (Float) arrayList3.get(2);
                } else if (i2 == 3) {
                    f2 = (Float) arrayList3.get(3);
                }
                f4 = f2;
            } else if (i3 == 5) {
                if (i2 == 0) {
                    f2 = (Float) arrayList4.get(0);
                } else if (i2 == 1) {
                    f2 = (Float) arrayList4.get(1);
                } else if (i2 == 2) {
                    f2 = (Float) arrayList4.get(2);
                } else if (i2 == 3) {
                    f2 = (Float) arrayList4.get(3);
                } else if (i2 == 4) {
                    f2 = (Float) arrayList4.get(4);
                }
                f4 = f2;
            }
        } catch (Exception unused) {
        }
        if (f4 != null) {
            iD = (int) f4.floatValue();
        } else {
            int i4 = this.f58888l;
            iD = (int) ((in.swiggy.android.utils.k.d(21.0f, S3()) + ((this.f58885i + in.swiggy.android.utils.k.d(60.0f, S3())) * i4)) - (in.swiggy.android.utils.k.d(6.0f, S3()) * (i4 * 2)));
        }
        this.A.f(iD);
        this.B.f(true);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        AnalyticsData analyticsData = this.f58882f;
        if (i2 > (Intrinsics.e(analyticsData != null ? analyticsData.getScreenName() : null, "food-page") ? 90 : 10)) {
            ObservableFloat observableFloat = this.D;
            if (observableFloat.b == 1.0f) {
                return;
            }
            observableFloat.f(1.0f);
            p pVar = (p) com.facebook.appevents.j.L(this.f58888l, this.f58886j);
            if (pVar == null || !pVar.f58931i) {
                return;
            }
            pVar.f58931i = false;
            pVar.f58935m.f(new Pair(Boolean.TRUE, Boolean.FALSE));
            pVar.f58927e = true;
        }
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z getDefault() {
        return this.f58880d.getDefault();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        Map<String, String> mapC;
        Integer position;
        this.B.f(true);
        in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
        AnalyticsData analyticsData = this.f58882f;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "food-page";
        }
        String str = screenName;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        String strR3 = R3(this.f58888l, (DiscoverMilestone) com.facebook.appevents.j.L(this.f58888l, this.f58881e.a().getDiscoverMilestones()));
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = p0.c();
        }
        T3().a(aVarT3.s(str, "habit_formation_widget_impression", "", iIntValue, strR3, mapC));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        u1 u1Var = this.s;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.s = null;
        kotlinx.coroutines.n.h(this.t, null);
        this.I = null;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z w2() {
        return this.f58880d.w2();
    }
}
