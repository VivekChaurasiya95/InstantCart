package in.swiggy.android.feature.scratchCards;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.work.impl.model.e;
import com.facebook.appevents.j;
import com.swiggy.discountgateway.reward.v1.RewardOffer;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.scratchcards.model.y;
import in.swiggy.android.tejas.feature.scratchcards.model.z;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.u;
import kotlin.l;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.scratchcards.repository.b f50066a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f50067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r0 f50068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f50069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f50070f;

    public b(Application application, in.swiggy.android.tejas.feature.scratchcards.repository.b bVar, IFeatureFlags iFeatureFlags) {
        application.getClass();
        iFeatureFlags.getClass();
        this.f50066a = bVar;
        this.b = iFeatureFlags;
        this.f50067c = new e(application);
        j.V(t.f87459a);
        z1 z1Var = z1.f88597a;
        this.f50068d = j.d(z1Var, z1Var);
        final int i2 = 0;
        this.f50069e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.scratchCards.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objK;
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        String value = bVar2.b.getValue("coupon_state_sync_enabled");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(j.C(Boolean.valueOf(j.O(value, false))));
                    default:
                        e eVar = bVar2.f50067c;
                        eVar.getClass();
                        Object f87262a = ((Lazy) eVar.f12623c).getF87262a();
                        f87262a.getClass();
                        String string = ((SharedPreferences) f87262a).getString("coupon_state_sync", null);
                        if (string != null) {
                            try {
                                if (string.length() == 0) {
                                    objK = new LinkedHashMap();
                                } else {
                                    Object objB = kotlinx.serialization.json.b.f88604d.b(string, bVar2.f50068d);
                                    objB.getClass();
                                    objK = u.k(objB);
                                }
                            } catch (Exception e2) {
                                w.l("CouponStateSyncService", e2);
                                return new LinkedHashMap();
                            }
                        } else {
                            objK = new LinkedHashMap();
                        }
                        return objK;
                }
            }
        });
        final int i3 = 1;
        this.f50070f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.scratchCards.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objK;
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        String value = bVar2.b.getValue("coupon_state_sync_enabled");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(j.C(Boolean.valueOf(j.O(value, false))));
                    default:
                        e eVar = bVar2.f50067c;
                        eVar.getClass();
                        Object f87262a = ((Lazy) eVar.f12623c).getF87262a();
                        f87262a.getClass();
                        String string = ((SharedPreferences) f87262a).getString("coupon_state_sync", null);
                        if (string != null) {
                            try {
                                if (string.length() == 0) {
                                    objK = new LinkedHashMap();
                                } else {
                                    Object objB = kotlinx.serialization.json.b.f88604d.b(string, bVar2.f50068d);
                                    objB.getClass();
                                    objK = u.k(objB);
                                }
                            } catch (Exception e2) {
                                w.l("CouponStateSyncService", e2);
                                return new LinkedHashMap();
                            }
                        } else {
                            objK = new LinkedHashMap();
                        }
                        return objK;
                }
            }
        });
    }

    public final void a(String str, RewardOffer.State state) {
        str.getClass();
        state.getClass();
        if (!((Boolean) this.f50069e.getF87262a()).booleanValue() && state.equals(RewardOffer.State.STATE_UNLOCKED.INSTANCE)) {
            ((Map) this.f50070f.getF87262a()).remove(str);
            c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        CouponStateSyncService$syncCouponStates$1 couponStateSyncService$syncCouponStates$1;
        int i2;
        Iterator it;
        if (continuationImpl instanceof CouponStateSyncService$syncCouponStates$1) {
            couponStateSyncService$syncCouponStates$1 = (CouponStateSyncService$syncCouponStates$1) continuationImpl;
            int i3 = couponStateSyncService$syncCouponStates$1.f50061e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                couponStateSyncService$syncCouponStates$1.f50061e = i3 - Integer.MIN_VALUE;
            } else {
                couponStateSyncService$syncCouponStates$1 = new CouponStateSyncService$syncCouponStates$1(this, continuationImpl);
            }
        } else {
            couponStateSyncService$syncCouponStates$1 = new CouponStateSyncService$syncCouponStates$1(this, continuationImpl);
        }
        Object obj = couponStateSyncService$syncCouponStates$1.f50059c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = couponStateSyncService$syncCouponStates$1.f50061e;
        if (i4 == 0) {
            l.b(obj);
            if (((Boolean) this.f50069e.getF87262a()).booleanValue()) {
                return Unit.f87273a;
            }
            Map map = (Map) this.f50070f.getF87262a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.e(entry.getValue(), in.swiggy.android.feature.scratchCards.ui.a.a(RewardOffer.State.STATE_ASSIGNED.INSTANCE))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                return Unit.f87273a;
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            i2 = 0;
            it = it2;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = couponStateSyncService$syncCouponStates$1.b;
            it = couponStateSyncService$syncCouponStates$1.f50058a;
            l.b(obj);
        }
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            couponStateSyncService$syncCouponStates$1.f50058a = it;
            couponStateSyncService$syncCouponStates$1.b = i2;
            couponStateSyncService$syncCouponStates$1.f50061e = 1;
            if (d(str, couponStateSyncService$syncCouponStates$1) == obj2) {
                return obj2;
            }
        }
        return Unit.f87273a;
    }

    public final void c() {
        try {
            e eVar = this.f50067c;
            String strD = kotlinx.serialization.json.b.f88604d.d(this.f50068d, (Map) this.f50070f.getF87262a());
            eVar.getClass();
            Object f87262a = ((Lazy) eVar.f12623c).getF87262a();
            f87262a.getClass();
            com.facebook.appevents.internal.e.P((SharedPreferences) f87262a, "coupon_state_sync", strD);
        } catch (Exception e2) {
            w.l("CouponStateSyncService", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(String str, ContinuationImpl continuationImpl) {
        CouponStateSyncService$updateCouponState$1 couponStateSyncService$updateCouponState$1;
        if (continuationImpl instanceof CouponStateSyncService$updateCouponState$1) {
            couponStateSyncService$updateCouponState$1 = (CouponStateSyncService$updateCouponState$1) continuationImpl;
            int i2 = couponStateSyncService$updateCouponState$1.f50064d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                couponStateSyncService$updateCouponState$1.f50064d = i2 - Integer.MIN_VALUE;
            } else {
                couponStateSyncService$updateCouponState$1 = new CouponStateSyncService$updateCouponState$1(this, continuationImpl);
            }
        } else {
            couponStateSyncService$updateCouponState$1 = new CouponStateSyncService$updateCouponState$1(this, continuationImpl);
        }
        Object objB = couponStateSyncService$updateCouponState$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = couponStateSyncService$updateCouponState$1.f50064d;
        try {
            if (i3 == 0) {
                l.b(objB);
                in.swiggy.android.tejas.feature.scratchcards.repository.b bVar = this.f50066a;
                couponStateSyncService$updateCouponState$1.f50062a = str;
                couponStateSyncService$updateCouponState$1.f50064d = 1;
                objB = bVar.b(str, couponStateSyncService$updateCouponState$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = couponStateSyncService$updateCouponState$1.f50062a;
                l.b(objB);
            }
            f fVar = (f) objB;
            if (fVar instanceof g) {
                w.h("CouponStateSyncService", "Failed to sync coupon state for couponId: " + str);
            } else {
                if (!(fVar instanceof h)) {
                    throw new NoWhenBranchMatchedException();
                }
                y yVarA = ((z) ((h) fVar).c()).a();
                if (yVarA != null) {
                    a(yVarA.k(), yVarA.l());
                }
            }
        } catch (Exception e2) {
            w.l("CouponStateSyncService", e2);
        }
        return Unit.f87273a;
    }
}
