package in.swiggy.android.imCart;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imCart.data.CartSyncSource;
import in.swiggy.android.imCart.data.network.PostCartSource;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements y {
    public static boolean c1 = true;
    public final kotlinx.coroutines.flow.j0 A;
    public boolean A0;
    public final kotlinx.coroutines.flow.j0 B;
    public final kotlinx.coroutines.flow.j0 C;
    public long C0;
    public final kotlinx.coroutines.flow.j0 D;
    public final kotlinx.coroutines.flow.j0 E;
    public final kotlinx.coroutines.flow.j0 F;
    public final kotlinx.coroutines.flow.j0 G;
    public final kotlinx.coroutines.flow.q0 H;
    public final kotlinx.coroutines.flow.j0 I;
    public u1 J;
    public u1 K;
    public String L;
    public final kotlinx.coroutines.flow.q0 M;
    public final kotlinx.coroutines.flow.q0 N;
    public final kotlinx.coroutines.channels.b O;
    public final kotlinx.coroutines.channels.b P;
    public final androidx.work.impl.model.z Q;
    public final kotlinx.coroutines.flow.j0 R;
    public final kotlinx.coroutines.flow.j0 S;
    public final kotlinx.coroutines.flow.q0 T;
    public final kotlinx.coroutines.flow.q0 U;
    public final kotlinx.coroutines.flow.q0 V;
    public final kotlinx.coroutines.flow.q0 W;
    public final kotlinx.coroutines.flow.q0 X;
    public final kotlinx.coroutines.flow.q0 Y;
    public LinkedHashSet Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.data.a f52004a;
    public final in.swiggy.android.imCart.validator.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.font.n f52005c;
    public final Lazy c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f52006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imCart.logger.a f52007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.z f52008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.z f52009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.imCart.utils.c f52010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.i f52011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f52012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f52013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SharedPreferences f52014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.imCart.models.b f52015m;
    public in.swiggy.android.instamart_base.store.p n;
    public LinkedHashMap o;
    public String p;
    public final Lazy p0;
    public String q;
    public String r;
    public Integer s;
    public int t;
    public final kotlinx.coroutines.flow.q0 u;
    public final kotlinx.coroutines.flow.q0 v;
    public final kotlinx.coroutines.flow.j0 w;
    public final kotlinx.coroutines.flow.j0 x;
    public final kotlinx.coroutines.flow.j0 y;
    public final kotlinx.coroutines.flow.j0 z;

    public b0(in.swiggy.android.imCart.data.a aVar, in.swiggy.android.imCart.validator.c cVar, androidx.compose.ui.text.font.n nVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.imCart.logger.a aVar2, in.swiggy.android.imCart.utils.c cVar2, in.swiggy.android.instamart.repository.i iVar, in.swiggy.android.instamart.repository.k kVar2, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences) {
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        eVar.getClass();
        dVar.getClass();
        this.f52004a = aVar;
        this.b = cVar;
        this.f52005c = nVar;
        this.f52006d = kVar;
        this.f52007e = aVar2;
        this.f52008f = eVar;
        this.f52009g = dVar;
        this.f52010h = cVar2;
        this.f52011i = iVar;
        this.f52012j = kVar2;
        this.f52013k = iFeatureFlags;
        this.f52014l = sharedPreferences;
        this.o = new LinkedHashMap();
        this.p = "INSTANT";
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(d0.f52209a);
        this.u = q0VarA;
        this.v = q0VarA;
        final int i2 = 0;
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.w = j0VarB;
        this.x = j0VarB;
        kotlinx.coroutines.flow.j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.y = j0VarB2;
        this.z = j0VarB2;
        kotlinx.coroutines.flow.j0 j0VarB3 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.A = j0VarB3;
        this.B = j0VarB3;
        final int i3 = 1;
        kotlinx.coroutines.flow.j0 j0VarB4 = kotlinx.coroutines.flow.k.b(1, 16, null, 4);
        this.C = j0VarB4;
        this.D = j0VarB4;
        this.E = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        kotlinx.coroutines.flow.j0 j0VarB5 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.F = j0VarB5;
        this.G = j0VarB5;
        this.H = aVar.f52240e;
        this.I = aVar.f52243h;
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.M = q0VarA2;
        this.N = q0VarA2;
        this.O = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
        this.P = kotlinx.coroutines.channels.l.a(-1, 6, null);
        this.Q = new androidx.work.impl.model.z((byte) 0, 18);
        kotlinx.coroutines.flow.j0 j0VarB6 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.R = j0VarB6;
        this.S = j0VarB6;
        kotlinx.coroutines.flow.q0 q0VarA3 = kotlinx.coroutines.flow.i.a(null);
        this.T = q0VarA3;
        this.U = q0VarA3;
        kotlinx.coroutines.flow.q0 q0VarA4 = kotlinx.coroutines.flow.i.a(null);
        this.V = q0VarA4;
        this.W = q0VarA4;
        kotlinx.coroutines.flow.q0 q0VarA5 = kotlinx.coroutines.flow.i.a(EmptySet.f87282a);
        this.X = q0VarA5;
        this.Y = q0VarA5;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.z
            public final /* synthetic */ b0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f0 f0Var;
                int i4 = i2;
                boolean z = false;
                b0 b0Var = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = b0Var.f52013k;
                        String value = iFeatureFlags2.getValue("android_im_cart_sync_config");
                        if (value == null) {
                            value = "{\"enabled\":true,\"ttl_ms\":240000}";
                        }
                        boolean zO = com.facebook.appevents.j.O(iFeatureFlags2.getValue("im_cart_sync_gate"), com.facebook.appevents.j.O("true", false));
                        try {
                            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                            f0Var = (f0) rVar.b(value, okio.b0.c(rVar.b, kotlin.jvm.internal.q.a(f0.class)));
                            break;
                        } catch (Exception unused) {
                            f0Var = new f0(0);
                        }
                        if (f0Var.getEnabled() && zO) {
                            z = true;
                        }
                        return new Pair(Boolean.valueOf(z), Long.valueOf(f0Var.getTtlMs()));
                    default:
                        return com.airbnb.lottie.compose.a.i("true", b0Var.f52013k.getValue("enable_im_cart_sync_on_location_change"), false);
                }
            }
        });
        this.p0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.z
            public final /* synthetic */ b0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f0 f0Var;
                int i4 = i3;
                boolean z = false;
                b0 b0Var = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = b0Var.f52013k;
                        String value = iFeatureFlags2.getValue("android_im_cart_sync_config");
                        if (value == null) {
                            value = "{\"enabled\":true,\"ttl_ms\":240000}";
                        }
                        boolean zO = com.facebook.appevents.j.O(iFeatureFlags2.getValue("im_cart_sync_gate"), com.facebook.appevents.j.O("true", false));
                        try {
                            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                            f0Var = (f0) rVar.b(value, okio.b0.c(rVar.b, kotlin.jvm.internal.q.a(f0.class)));
                            break;
                        } catch (Exception unused) {
                            f0Var = new f0(0);
                        }
                        if (f0Var.getEnabled() && zO) {
                            z = true;
                        }
                        return new Pair(Boolean.valueOf(z), Long.valueOf(f0Var.getTtlMs()));
                    default:
                        return com.airbnb.lottie.compose.a.i("true", b0Var.f52013k.getValue("enable_im_cart_sync_on_location_change"), false);
                }
            }
        });
    }

    public static /* synthetic */ Object M(b0 b0Var, List list, boolean z, String str, ContinuationImpl continuationImpl, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        return b0Var.n(list, z, str, (i2 & 8) == 0, continuationImpl);
    }

    public static void U(b0 b0Var, in.swiggy.android.imCart.models.b bVar, PostCartSource postCartSource, boolean z) {
        HashMap map = new HashMap();
        b0Var.Q.f12686d = null;
        u1 u1Var = b0Var.J;
        if (u1Var != null) {
            u1Var.e(null);
        }
        b0Var.J = kotlinx.coroutines.n.w(b0Var.m(), null, null, new InstamartCartImpl$syncCart$1(b0Var, bVar, postCartSource, map, z, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(b0 b0Var, in.swiggy.android.imCart.data.l lVar, int i2, String str, String str2, ContinuationImpl continuationImpl) {
        InstamartCartImpl$checkForBulkCartConstraints$1 instamartCartImpl$checkForBulkCartConstraints$1;
        in.swiggy.android.instamart_base.store.c cVarA;
        in.swiggy.android.instamart_base.store.m mVarB;
        in.swiggy.android.instamart_base.store.l lVarA;
        if (continuationImpl instanceof InstamartCartImpl$checkForBulkCartConstraints$1) {
            instamartCartImpl$checkForBulkCartConstraints$1 = (InstamartCartImpl$checkForBulkCartConstraints$1) continuationImpl;
            int i3 = instamartCartImpl$checkForBulkCartConstraints$1.f51939c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                instamartCartImpl$checkForBulkCartConstraints$1.f51939c = i3 - Integer.MIN_VALUE;
            } else {
                instamartCartImpl$checkForBulkCartConstraints$1 = new InstamartCartImpl$checkForBulkCartConstraints$1(b0Var, continuationImpl);
            }
        } else {
            instamartCartImpl$checkForBulkCartConstraints$1 = new InstamartCartImpl$checkForBulkCartConstraints$1(b0Var, continuationImpl);
        }
        Object obj = instamartCartImpl$checkForBulkCartConstraints$1.f51938a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = instamartCartImpl$checkForBulkCartConstraints$1.f51939c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            if (b0Var.t < 2) {
                in.swiggy.android.imCart.models.b bVar = b0Var.f52015m;
                if (bVar == null || (mVarB = bVar.b()) == null || (lVarA = mVarB.a(lVar.h())) == null || (cVarA = lVarA.a()) == null) {
                    in.swiggy.android.instamart_base.store.p pVar = b0Var.n;
                    if (pVar == null) {
                        return Unit.f87273a;
                    }
                    cVarA = pVar.a();
                }
                double dF = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                double dF2 = 0.0d;
                for (in.swiggy.android.imCart.data.l lVar2 : b0Var.o.values()) {
                    dF2 += (double) (lVar2.f() * lVar2.i().getWeightInfo().getWeight());
                    dF += (double) lVar2.f();
                }
                if (dF > cVarA.a() || dF2 > cVarA.b()) {
                    kotlinx.coroutines.flow.j0 j0Var = b0Var.A;
                    m mVar = new m(b0Var.f52006d.getString(p0.bulk_cart_message), str, str2);
                    instamartCartImpl$checkForBulkCartConstraints$1.f51939c = 1;
                    if (j0Var.emit(mVar, instamartCartImpl$checkForBulkCartConstraints$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        b0Var.t++;
        return Unit.f87273a;
    }

    public static final Object g(b0 b0Var, in.swiggy.android.imCart.operations.c cVar, kotlin.coroutines.d dVar) {
        Object next;
        Iterator it = b0Var.o.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) next;
            if (lVar.b() && Intrinsics.e(lVar.i().getSpinId(), cVar.c())) {
                break;
            }
        }
        in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) next;
        if (lVar2 == null) {
            return Unit.f87273a;
        }
        Object objEmit = b0Var.w.emit(new in.swiggy.android.imCart.operations.f(lVar2.e(), lVar2, lVar2.f(), cVar.b(), false, false, null, true, false, null, 1824), dVar);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.channels.b A() {
        return this.O;
    }

    @Override // in.swiggy.android.imCart.y
    public final void B() {
        if (com.facebook.appevents.j.O(this.f52013k.getValue("android_im_clear_local_cart_on_foreground"), com.facebook.appevents.j.O("true", false))) {
            kotlinx.coroutines.n.w(m(), this.f52009g, null, new InstamartCartImpl$clearCartIfExpiredOnForeground$1(this, null), 2);
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final void C(in.swiggy.koordinates.compass.core.dataModels.j jVar) {
        jVar.getClass();
        kotlinx.coroutines.n.w(m(), null, null, new InstamartCartImpl$syncLocalCart$1(this, null), 3);
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.q0 D() {
        return this.H;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.j0 E() {
        return this.E;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.q0 F() {
        return this.v;
    }

    @Override // in.swiggy.android.imCart.y
    public final in.swiggy.android.instamart_base.store.m G() {
        in.swiggy.android.imCart.models.b bVar = this.f52015m;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    @Override // in.swiggy.android.imCart.y
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.o H(String str, Variation variation, ArrayList arrayList, int i2) {
        str.getClass();
        in.swiggy.android.imCart.models.b bVar = this.f52015m;
        in.swiggy.android.instamart_base.store.m mVarB = bVar != null ? bVar.b() : null;
        in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variation, str, false, i2, null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT);
        LinkedHashMap linkedHashMap = this.o;
        in.swiggy.android.instamart_base.store.p pVar = this.n;
        in.swiggy.android.imCart.validator.c cVar = this.b;
        in.swiggy.android.mvvm.services.k kVar = cVar.f52502a;
        linkedHashMap.getClass();
        in.swiggy.android.instamart_base.store.l lVarA = mVarB != null ? mVarB.a(lVarF.h()) : null;
        int iD = lVarA != null ? lVarA.d() : pVar != null ? pVar.d() : 200;
        double dC = lVarA != null ? lVarA.c() : pVar != null ? pVar.c() : 38000.0d;
        double dB = lVarA != null ? lVarA.b() : pVar != null ? pVar.b() : 100000.0d;
        if (lVarA == null && pVar == null) {
            return new in.swiggy.android.imCart.listeners.c("Oops, something went wrong. Try again later", true);
        }
        if (!lVarF.i().isPrintItem()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (Intrinsics.e(((in.swiggy.android.imCart.data.l) entry.getValue()).h(), lVarF.h())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayListJ0 = CollectionsKt.j0(arrayList, linkedHashMap2.values());
            if (cVar.f(lVarF, 1, lVarF, null)) {
                return new in.swiggy.android.imCart.listeners.c(lVarF.i().getCartConstraintsInfo().getQuantityBreachMessage());
            }
            int i3 = i2 + 1;
            if (cVar.b(arrayListJ0, i3, null, iD)) {
                return new in.swiggy.android.imCart.listeners.c(kVar.d(p0.cart_level_quantity_failure_message, String.valueOf(iD)));
            }
            if (cVar.d(arrayListJ0, i3, lVarF, null, dC)) {
                return new in.swiggy.android.imCart.listeners.c(kVar.d(p0.cart_level_weight_failure_message, String.valueOf(dC / 1000.0d)));
            }
            if (cVar.c(arrayListJ0, i3, lVarF, null, dB)) {
                return new in.swiggy.android.imCart.listeners.c(kVar.getString(p0.cart_level_volume_failure_message));
            }
            if (cVar.e(kotlin.collections.z.c(lVarF), 1, lVarF, null)) {
                return in.swiggy.android.imCart.listeners.d.f52376c;
            }
            in.swiggy.android.imCart.listeners.h hVarH = cVar.h(1, lVarF, null);
            if (hVarH != null) {
                return hVarH;
            }
        }
        return in.swiggy.android.imCart.listeners.i.f52387c;
    }

    @Override // in.swiggy.android.imCart.y
    public final void I(in.swiggy.android.instamart_base.store.l lVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, String str) {
        in.swiggy.koordinates.compass.core.dataModels.j jVarA;
        jVar.getClass();
        in.swiggy.android.imCart.models.b bVar = new in.swiggy.android.imCart.models.b(in.swiggy.android.discovery.viewmodels.l.K(lVar), jVar);
        in.swiggy.android.imCart.models.b bVar2 = this.f52015m;
        boolean z = (!Intrinsics.e((bVar2 == null || (jVarA = bVar2.a()) == null) ? null : jVarA.f84864a, jVar.f84864a) && ((Boolean) this.p0.getF87262a()).booleanValue()) || !this.f52012j.f54094d;
        if (this.f52015m == null) {
            this.f52015m = bVar;
            U(this, bVar, PostCartSource.INIT, false);
        } else if (z && j(bVar.b())) {
            in.swiggy.android.imCart.models.b bVar3 = this.f52015m;
            this.f52010h.a(str, bVar3 != null ? bVar3.b() : null, bVar.b());
            U(this, bVar, PostCartSource.INIT, false);
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final void J(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, String str) {
        in.swiggy.koordinates.compass.core.dataModels.j jVarA;
        mVar.getClass();
        jVar.getClass();
        str.getClass();
        in.swiggy.android.imCart.models.b bVar = this.f52015m;
        boolean z = (!Intrinsics.e((bVar == null || (jVarA = bVar.a()) == null) ? null : jVarA.f84864a, jVar.f84864a) && ((Boolean) this.p0.getF87262a()).booleanValue()) || !this.f52012j.f54094d;
        if (this.f52015m == null || (z && j(mVar))) {
            in.swiggy.android.imCart.models.b bVar2 = this.f52015m;
            this.f52010h.a(str, bVar2 != null ? bVar2.b() : null, mVar);
            in.swiggy.android.imCart.models.b bVar3 = new in.swiggy.android.imCart.models.b(mVar, jVar);
            this.f52015m = bVar3;
            U(this, bVar3, PostCartSource.INIT, false);
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final void K() {
        u1 u1Var = this.K;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.J;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.j0 L() {
        return this.I;
    }

    @Override // in.swiggy.android.imCart.y
    public final boolean N() {
        Pair pair = (Pair) this.c0.getF87262a();
        boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
        long jLongValue = ((Number) pair.b).longValue();
        if (!zBooleanValue) {
            return true;
        }
        if (this.A0) {
            this.A0 = false;
            this.C0 = SystemClock.elapsedRealtime();
            return true;
        }
        if (jLongValue <= 0 || SystemClock.elapsedRealtime() - this.C0 <= jLongValue) {
            return false;
        }
        this.C0 = SystemClock.elapsedRealtime();
        return true;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.channels.b O() {
        return (kotlinx.coroutines.channels.b) this.Q.b;
    }

    @Override // in.swiggy.android.imCart.y
    public final void P(in.swiggy.koordinates.compass.core.dataModels.j jVar) {
        jVar.getClass();
        in.swiggy.android.imCart.models.b bVar = this.f52015m;
        if (bVar != null) {
            bVar.c(jVar);
            U(this, bVar, PostCartSource.USER_INITIATED, true);
        }
    }

    public final void Q() {
        e0 cart = getCart();
        kotlinx.coroutines.flow.q0 q0Var = this.u;
        q0Var.getClass();
        q0Var.l(null, cart);
    }

    public final void R(in.swiggy.android.imCart.data.e eVar) {
        in.swiggy.dls.im.componentkit.croutons.cart.d0 d0VarA;
        boolean zC = eVar.c();
        in.swiggy.android.instamart.repository.i iVar = this.f52011i;
        if (!zC) {
            iVar.e("MAX_SAVER_MOV_LOTTIE_SEEN_PREVIOUS_SESSION", false);
        }
        if (eVar.h() == null) {
            iVar.e("STEAL_DEAL_UNLOCKED_TOAST_PREVIOUS_SESSION", false);
        }
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar = (in.swiggy.dls.im.componentkit.croutons.cart.a) this.H.getValue();
        if (aVar == null || (d0VarA = aVar.a()) == null || !d0VarA.a()) {
            iVar.e("CONFETTI_SHOWN_PREVIOUS_SESSION", false);
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.g S() {
        return this.D;
    }

    public final void T(in.swiggy.android.imCart.operations.i iVar) {
        String strC;
        Object obj = null;
        in.swiggy.android.imCart.operations.c cVar = iVar instanceof in.swiggy.android.imCart.operations.c ? (in.swiggy.android.imCart.operations.c) iVar : null;
        if (cVar == null || (strC = cVar.c()) == null) {
            return;
        }
        if (Intrinsics.e(this.L, strC)) {
            this.L = null;
        }
        for (Object obj2 : this.o.values()) {
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) obj2;
            if (lVar.b() && Intrinsics.e(lVar.i().getSpinId(), strC)) {
                obj = obj2;
                break;
            }
        }
        in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) obj;
        if (lVar2 == null) {
            return;
        }
        this.o.remove(lVar2.i().getItemId());
        Q();
    }

    @Override // in.swiggy.android.imCart.q0
    public final kotlinx.coroutines.flow.j0 a() {
        return this.S;
    }

    @Override // in.swiggy.android.imCart.g
    public final kotlinx.coroutines.flow.q0 b() {
        return this.W;
    }

    @Override // in.swiggy.android.imCart.q0
    public final kotlinx.coroutines.flow.q0 c() {
        return this.Y;
    }

    @Override // in.swiggy.android.imCart.y
    public final Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda) {
        Object objEmit = this.R.emit(offerToastInfo, suspendLambda);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.q0
    public final kotlinx.coroutines.flow.q0 e() {
        return this.U;
    }

    @Override // in.swiggy.android.imCart.y
    public final e0 getCart() {
        List listE0;
        in.swiggy.android.imCart.models.b bVar = this.f52015m;
        if (bVar == null || bVar.b().d()) {
            return d0.f52209a;
        }
        ArrayList arrayListB = bVar.b().b();
        List listE1 = CollectionsKt.E0(this.o.values());
        String str = this.r;
        Integer num = this.s;
        String str2 = this.q;
        String str3 = this.p;
        LinkedHashSet linkedHashSet = this.Z;
        if (linkedHashSet == null || (listE0 = CollectionsKt.E0(linkedHashSet)) == null) {
            listE0 = EmptyList.f87280a;
        }
        c0 c0Var = new c0(new in.swiggy.android.imCart.data.i(arrayListB, listE1, str, str2, (Boolean) null, (String) null, str3, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, num, listE0, 4016));
        this.Z = null;
        return c0Var;
    }

    @Override // in.swiggy.android.imCart.g0
    public final kotlinx.coroutines.flow.q0 h() {
        return this.N;
    }

    public final void i(in.swiggy.android.imCart.data.l lVar) {
        this.o.put(lVar.i().getItemId(), lVar);
    }

    public final boolean j(in.swiggy.android.instamart_base.store.m mVar) {
        mVar.getClass();
        in.swiggy.android.imCart.models.b bVar = this.f52015m;
        if (!in.swiggy.android.feature.egregiouscart.d.v(bVar != null ? bVar.b() : null, mVar)) {
            return true;
        }
        in.swiggy.android.imCart.models.b bVar2 = this.f52015m;
        return in.swiggy.android.feature.egregiouscart.d.X(bVar2 != null ? bVar2.b() : null, mVar);
    }

    public final void k(in.swiggy.android.imCart.operations.i iVar, in.swiggy.android.widget.rxcards.viewmodels.rig.o oVar) {
        kotlinx.coroutines.n.w(m(), null, null, new InstamartCartImpl$emitUpdateCartOperationResult$1(iVar, oVar, this, null), 3);
    }

    public final in.swiggy.android.imCart.data.l l(String str, String str2) {
        in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) this.o.get(str);
        Object obj = null;
        if (lVar != null) {
            if (kotlin.text.x.x(lVar.i().getSpinId(), "BXGY_", false) != kotlin.text.x.x(str2, "BXGY_", false)) {
                lVar = null;
            }
            if (lVar != null) {
                return lVar;
            }
        }
        for (Object obj2 : this.o.values()) {
            if (Intrinsics.e(((in.swiggy.android.imCart.data.l) obj2).i().getSpinId(), str2)) {
                obj = obj2;
                break;
            }
        }
        return (in.swiggy.android.imCart.data.l) obj;
    }

    public final androidx.concurrent.futures.q m() {
        return kotlinx.coroutines.n.a(this.f52008f.plus(this.f52005c));
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[LOOP:0: B:90:0x02ab->B:100:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d1 A[SYNTHETIC] */
    public final Object n(List list, boolean z, String str, boolean z2, ContinuationImpl continuationImpl) {
        InstamartCartImpl$merge$1 instamartCartImpl$merge$1;
        boolean z3;
        List list2;
        Object next;
        QuantityThresholdHalfCard quantityThresholdHalfCardG;
        Integer quantityThreshold;
        int iIntValue;
        Object next2;
        QuantityThresholdHalfCard quantityThresholdHalfCardG2;
        boolean z4;
        boolean z5;
        boolean z6;
        Iterator it;
        int i2;
        in.swiggy.android.imCart.operations.f fVarA;
        boolean z7 = z;
        boolean z8 = z2;
        if (continuationImpl instanceof InstamartCartImpl$merge$1) {
            instamartCartImpl$merge$1 = (InstamartCartImpl$merge$1) continuationImpl;
            int i3 = instamartCartImpl$merge$1.f51958i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                instamartCartImpl$merge$1.f51958i = i3 - Integer.MIN_VALUE;
            } else {
                instamartCartImpl$merge$1 = new InstamartCartImpl$merge$1(this, continuationImpl);
            }
        } else {
            instamartCartImpl$merge$1 = new InstamartCartImpl$merge$1(this, continuationImpl);
        }
        Object obj = instamartCartImpl$merge$1.f51956g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = instamartCartImpl$merge$1.f51958i;
        kotlinx.coroutines.flow.j0 j0Var = this.w;
        if (i4 != 0) {
            if (i4 == 1) {
                boolean z9 = instamartCartImpl$merge$1.f51954e;
                z8 = instamartCartImpl$merge$1.f51953d;
                boolean z10 = instamartCartImpl$merge$1.f51952c;
                list2 = instamartCartImpl$merge$1.f51951a;
                kotlin.l.b(obj);
                z3 = z9;
                z7 = z10;
            } else {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = instamartCartImpl$merge$1.f51955f;
                z5 = instamartCartImpl$merge$1.f51954e;
                z4 = instamartCartImpl$merge$1.f51953d;
                z6 = instamartCartImpl$merge$1.f51952c;
                it = instamartCartImpl$merge$1.b;
                List list3 = instamartCartImpl$merge$1.f51951a;
                kotlin.l.b(obj);
            }
            while (it.hasNext()) {
                fVarA = in.swiggy.android.imCart.operations.f.a((in.swiggy.android.imCart.operations.f) it.next());
                instamartCartImpl$merge$1.f51951a = null;
                instamartCartImpl$merge$1.b = it;
                instamartCartImpl$merge$1.f51952c = z6;
                instamartCartImpl$merge$1.f51953d = z4;
                instamartCartImpl$merge$1.f51954e = z5;
                instamartCartImpl$merge$1.f51955f = i2;
                instamartCartImpl$merge$1.f51958i = 2;
                if (j0Var.emit(fVarA, instamartCartImpl$merge$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            Q();
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) it2.next();
            in.swiggy.android.imCart.data.l lVarA = in.swiggy.android.imCart.data.l.a(fVar.b(), fVar.c(), null, null, null, 0, null, null, null, null, null, 65533);
            linkedHashMap.put(lVarA.i().getItemId(), lVarA);
        }
        if (z8) {
            LinkedHashMap linkedHashMap2 = this.o;
            androidx.work.impl.model.z zVar = this.Q;
            LinkedHashSet linkedHashSet = (LinkedHashSet) zVar.f12685c;
            linkedHashMap2.getClass();
            String str2 = (String) zVar.f12686d;
            zVar.f12686d = null;
            if (str2 != null && !linkedHashSet.contains(str2)) {
                Iterator it3 = linkedHashMap.values().iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) next).i().getSpinId(), str2));
                in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) next;
                if (lVar != null && (quantityThresholdHalfCardG = lVar.g()) != null && (quantityThreshold = quantityThresholdHalfCardG.getQuantityThreshold()) != null && (iIntValue = quantityThreshold.intValue()) > 0) {
                    Iterator it4 = linkedHashMap2.values().iterator();
                    do {
                        if (!it4.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it4.next();
                    } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) next2).i().getSpinId(), str2));
                    in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) next2;
                    int iF = lVar2 != null ? lVar2.f() : 0;
                    Integer quantityThreshold2 = (lVar2 == null || (quantityThresholdHalfCardG2 = lVar2.g()) == null) ? null : quantityThresholdHalfCardG2.getQuantityThreshold();
                    if (lVar.f() > iIntValue && (quantityThreshold2 == null || iF < iIntValue)) {
                        linkedHashSet.add(str2);
                        ((kotlinx.coroutines.channels.b) zVar.b).g(new in.swiggy.android.imCart.halfcard.flashSale.f(lVar, str));
                    }
                }
            }
        }
        if (!Intrinsics.e(this.o, linkedHashMap)) {
            LinkedHashMap linkedHashMap3 = this.o;
            if (Intrinsics.e(linkedHashMap3.keySet(), linkedHashMap.keySet())) {
                if (!linkedHashMap3.isEmpty()) {
                    Iterator it5 = linkedHashMap3.entrySet().iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Map.Entry entry = (Map.Entry) it5.next();
                            String str3 = (String) entry.getKey();
                            in.swiggy.android.imCart.data.l lVar3 = (in.swiggy.android.imCart.data.l) entry.getValue();
                            in.swiggy.android.imCart.data.l lVar4 = (in.swiggy.android.imCart.data.l) linkedHashMap.get(str3);
                            if (lVar4 != null) {
                                Variation variationI = lVar3.i();
                                in.swiggy.android.imCart.data.l lVarA2 = in.swiggy.android.imCart.data.l.a(lVar3, 0, variationI.copy(((-9) & 1) != 0 ? variationI.itemId : null, ((-9) & 2) != 0 ? variationI.spinId : null, ((-9) & 4) != 0 ? variationI.storeId : null, ((-9) & 8) != 0 ? variationI.name : null, ((-9) & 16) != 0 ? variationI.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationI.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationI.subCategoryType : null, ((-9) & 128) != 0 ? variationI.brandName : null, ((-9) & 256) != 0 ? variationI.images : null, ((-9) & 512) != 0 ? variationI.mediaItems : null, ((-9) & 1024) != 0 ? variationI.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationI.isSuperSaver : false, ((-9) & 4096) != 0 ? variationI.price : null, ((-9) & 8192) != 0 ? variationI.category : null, ((-9) & 16384) != 0 ? variationI.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationI.weightInfo : null, ((-9) & 262144) != 0 ? variationI.inStock : false, ((-9) & 524288) != 0 ? variationI.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationI.isStockLimited : false, ((-9) & 2097152) != 0 ? variationI.shipmentId : null, ((-9) & 4194304) != 0 ? variationI.shortDescription : null, ((-9) & 8388608) != 0 ? variationI.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationI.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationI.isRxRequired : false, ((-9) & 67108864) != 0 ? variationI.isKycRequired : false, ((-9) & 134217728) != 0 ? variationI.rxTag : null, ((-9) & 268435456) != 0 ? variationI.healthTag : null, ((-9) & 536870912) != 0 ? variationI.defaultTag : null, ((-9) & 1073741824) != 0 ? variationI.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationI.attributeTags : null, (131071 & 1) != 0 ? variationI.isPrintItem : false, (131071 & 2) != 0 ? variationI.printAttributes : null, (131071 & 4) != 0 ? variationI.sla : null, (131071 & 8) != 0 ? variationI.instamartProductRating : null, (131071 & 16) != 0 ? variationI.isWishListed : false, (131071 & 32) != 0 ? variationI.aiAttributeTags : null, (131071 & 64) != 0 ? variationI.emiInfo : null, (131071 & 128) != 0 ? variationI.offerPanels : null, (131071 & 256) != 0 ? variationI.offerCallout : null, (131071 & 512) != 0 ? variationI.stealDealInfo : null, (131071 & 1024) != 0 ? variationI.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationI.obdCallOut : null, (131071 & 4096) != 0 ? variationI.prebookInfo : null, (131071 & 8192) != 0 ? variationI.quantityLeftText : null, (131071 & 16384) != 0 ? variationI.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI.styleAttributes : null), null, null, 0, null, null, null, null, null, 65531);
                                Variation variationI2 = lVar4.i();
                                if (lVarA2.equals(in.swiggy.android.imCart.data.l.a(lVar4, 0, variationI2.copy(((-9) & 1) != 0 ? variationI2.itemId : null, ((-9) & 2) != 0 ? variationI2.spinId : null, ((-9) & 4) != 0 ? variationI2.storeId : null, ((-9) & 8) != 0 ? variationI2.name : null, ((-9) & 16) != 0 ? variationI2.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationI2.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationI2.subCategoryType : null, ((-9) & 128) != 0 ? variationI2.brandName : null, ((-9) & 256) != 0 ? variationI2.images : null, ((-9) & 512) != 0 ? variationI2.mediaItems : null, ((-9) & 1024) != 0 ? variationI2.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationI2.isSuperSaver : false, ((-9) & 4096) != 0 ? variationI2.price : null, ((-9) & 8192) != 0 ? variationI2.category : null, ((-9) & 16384) != 0 ? variationI2.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI2.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI2.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationI2.weightInfo : null, ((-9) & 262144) != 0 ? variationI2.inStock : false, ((-9) & 524288) != 0 ? variationI2.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationI2.isStockLimited : false, ((-9) & 2097152) != 0 ? variationI2.shipmentId : null, ((-9) & 4194304) != 0 ? variationI2.shortDescription : null, ((-9) & 8388608) != 0 ? variationI2.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationI2.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationI2.isRxRequired : false, ((-9) & 67108864) != 0 ? variationI2.isKycRequired : false, ((-9) & 134217728) != 0 ? variationI2.rxTag : null, ((-9) & 268435456) != 0 ? variationI2.healthTag : null, ((-9) & 536870912) != 0 ? variationI2.defaultTag : null, ((-9) & 1073741824) != 0 ? variationI2.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationI2.attributeTags : null, (131071 & 1) != 0 ? variationI2.isPrintItem : false, (131071 & 2) != 0 ? variationI2.printAttributes : null, (131071 & 4) != 0 ? variationI2.sla : null, (131071 & 8) != 0 ? variationI2.instamartProductRating : null, (131071 & 16) != 0 ? variationI2.isWishListed : false, (131071 & 32) != 0 ? variationI2.aiAttributeTags : null, (131071 & 64) != 0 ? variationI2.emiInfo : null, (131071 & 128) != 0 ? variationI2.offerPanels : null, (131071 & 256) != 0 ? variationI2.offerCallout : null, (131071 & 512) != 0 ? variationI2.stealDealInfo : null, (131071 & 1024) != 0 ? variationI2.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationI2.obdCallOut : null, (131071 & 4096) != 0 ? variationI2.prebookInfo : null, (131071 & 8192) != 0 ? variationI2.quantityLeftText : null, (131071 & 16384) != 0 ? variationI2.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI2.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI2.styleAttributes : null), null, null, 0, null, null, null, null, null, 65531))) {
                                }
                            }
                            z3 = false;
                        }
                    }
                }
                z3 = true;
            } else {
                z3 = false;
            }
            this.o = linkedHashMap;
            if (z7 && !z3) {
                in.swiggy.android.imCart.operations.d dVar = new in.swiggy.android.imCart.operations.d(true);
                instamartCartImpl$merge$1.f51951a = list;
                instamartCartImpl$merge$1.f51952c = z7;
                instamartCartImpl$merge$1.f51953d = z8;
                instamartCartImpl$merge$1.f51954e = z3;
                instamartCartImpl$merge$1.f51958i = 1;
                if (j0Var.emit(dVar, instamartCartImpl$merge$1) != coroutineSingletons) {
                    list2 = list;
                }
                return coroutineSingletons;
            }
        }
        Q();
        return Unit.f87273a;
        boolean z11 = z3;
        z4 = z8;
        z5 = z11;
        z6 = z7;
        it = list2.iterator();
        i2 = 0;
        while (it.hasNext()) {
            fVarA = in.swiggy.android.imCart.operations.f.a((in.swiggy.android.imCart.operations.f) it.next());
            instamartCartImpl$merge$1.f51951a = null;
            instamartCartImpl$merge$1.b = it;
            instamartCartImpl$merge$1.f51952c = z6;
            instamartCartImpl$merge$1.f51953d = z4;
            instamartCartImpl$merge$1.f51954e = z5;
            instamartCartImpl$merge$1.f51955f = i2;
            instamartCartImpl$merge$1.f51958i = 2;
            if (j0Var.emit(fVarA, instamartCartImpl$merge$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Q();
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x02f7  */
    @Override // in.swiggy.android.imCart.y
    public final void o(in.swiggy.android.imCart.operations.i iVar) {
        HashMap map = new HashMap();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        androidx.work.impl.model.z zVar = this.Q;
        in.swiggy.android.widget.rxcards.viewmodels.rig.o oVarA = in.swiggy.android.imCart.listeners.i.f52387c;
        if (z) {
            this.o.clear();
            this.s = null;
            zVar.f12686d = null;
            ((LinkedHashSet) zVar.f12685c).clear();
        } else {
            boolean z2 = iVar instanceof in.swiggy.android.imCart.operations.e;
            in.swiggy.android.imCart.logger.a aVar = this.f52007e;
            if (z2) {
                Integer num = this.s;
                this.s = num != null ? Integer.valueOf(num.intValue() - 1) : null;
                in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
                in.swiggy.android.imCart.data.l lVarL = l(eVar.b(), eVar.c());
                if (lVarL != null) {
                    int iF = lVarL.f();
                    if (iF > eVar.a()) {
                        in.swiggy.android.imCart.data.l lVarA = in.swiggy.android.imCart.utils.a.a(in.swiggy.android.imCart.data.l.a(lVarL, iF - eVar.a(), null, null, null, 0, null, null, null, null, null, 65533));
                        aVar.a(lVarA, iVar, this.o);
                        i(lVarA);
                    } else {
                        if (lVarL.b()) {
                            map.put("removedFreebieSpins", lVarL.i().getSpinId());
                        }
                        aVar.a(in.swiggy.android.imCart.data.l.a(lVarL, 0, null, null, null, 0, null, null, null, null, null, 65533), iVar, this.o);
                        this.o.remove(lVarL.i().getItemId());
                        String spinId = lVarL.i().getSpinId();
                        zVar.getClass();
                        spinId.getClass();
                        ((LinkedHashSet) zVar.f12685c).remove(spinId);
                        String spinId2 = lVarL.i().getSpinId();
                        if (((Set) this.X.getValue()).contains(spinId2)) {
                            LinkedHashSet linkedHashSet = this.Z;
                            if (linkedHashSet == null) {
                                linkedHashSet = new LinkedHashSet();
                                this.Z = linkedHashSet;
                            }
                            linkedHashSet.add(spinId2);
                        }
                    }
                }
            } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                Integer num2 = this.s;
                this.s = num2 != null ? Integer.valueOf(num2.intValue() + 1) : null;
                in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
                in.swiggy.android.imCart.data.l lVarL2 = l(fVar.b().i().getItemId(), fVar.b().i().getSpinId());
                in.swiggy.android.imCart.data.l lVarB = fVar.b();
                int iC = fVar.c();
                String strD = fVar.d();
                in.swiggy.android.imCart.models.b bVar = this.f52015m;
                oVarA = this.b.a(lVarB, iC, strD, bVar != null ? bVar.b() : null, this.o, this.n, lVarL2);
                if ((oVarA instanceof in.swiggy.android.imCart.listeners.i) || (oVarA instanceof in.swiggy.android.imCart.listeners.d) || (oVarA instanceof in.swiggy.android.imCart.listeners.h)) {
                    in.swiggy.android.imCart.data.l lVarA2 = in.swiggy.android.imCart.utils.a.a(lVarL2 != null ? in.swiggy.android.imCart.data.l.a(lVarL2, fVar.c() + lVarL2.f(), null, null, null, 0, null, null, null, null, null, 65533) : in.swiggy.android.imCart.data.l.a(fVar.b(), fVar.c(), null, null, null, 0, null, null, null, null, null, 65533));
                    aVar.a(lVarA2, iVar, this.o);
                    i(lVarA2);
                }
            } else if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                Integer num3 = this.s;
                this.s = num3 != null ? Integer.valueOf(num3.intValue() + 1) : null;
                in.swiggy.android.imCart.operations.c cVar = (in.swiggy.android.imCart.operations.c) iVar;
                map.put("claimedFreebieSpin", cVar.c());
                in.swiggy.android.imCart.data.l lVarA3 = cVar.a();
                if (l(lVarA3.i().getItemId(), lVarA3.i().getSpinId()) == null) {
                    i(lVarA3);
                    this.L = cVar.c();
                }
            } else if (iVar instanceof in.swiggy.android.imCart.operations.g) {
                LinkedHashMap linkedHashMap = this.o;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.e(((in.swiggy.android.imCart.data.l) entry.getValue()).d(), "PRINT")) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = CollectionsKt.E0(linkedHashMap2.values()).iterator();
                while (it.hasNext()) {
                    this.o.remove(((in.swiggy.android.imCart.data.l) it.next()).i().getItemId());
                }
                Iterator it2 = ((in.swiggy.android.imCart.operations.g) iVar).a().iterator();
                while (it2.hasNext()) {
                    i((in.swiggy.android.imCart.data.l) it2.next());
                }
            } else if (iVar instanceof in.swiggy.android.imCart.operations.b) {
                androidx.concurrent.futures.q qVarM = m();
                kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.n.w(qVarM, kotlinx.coroutines.scheduling.d.f88225a, null, new InstamartCartImpl$handleBulkAddition$1(this, (in.swiggy.android.imCart.operations.b) iVar, map, null), 2);
                return;
            } else if (!(iVar instanceof in.swiggy.android.imCart.operations.h)) {
                androidx.concurrent.futures.q qVarM2 = m();
                kotlinx.coroutines.scheduling.e eVar3 = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.n.w(qVarM2, kotlinx.coroutines.scheduling.d.f88225a, null, new InstamartCartImpl$updateCart$updateResult$6(this, iVar, null), 2);
                return;
            } else {
                in.swiggy.android.imCart.operations.h hVar = (in.swiggy.android.imCart.operations.h) iVar;
                in.swiggy.android.imCart.data.l lVarL3 = l(hVar.b(), hVar.c());
                if (lVarL3 != null) {
                    i(in.swiggy.android.imCart.data.l.a(lVarL3, 0, null, null, null, 0, null, null, null, null, kotlin.collections.z.c(hVar.a()), 32767));
                }
            }
        }
        Collection collectionValues = this.o.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it3 = collectionValues.iterator();
            while (true) {
                if (it3.hasNext()) {
                    in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) it3.next();
                    if (lVar.b() || lVar.c() != null) {
                    }
                } else if (this.L == null) {
                    this.o.clear();
                    zVar.f12686d = null;
                    k(new in.swiggy.android.imCart.operations.d(), oVarA);
                }
                k(iVar, oVarA);
            }
        } else if (this.L == null) {
            this.o.clear();
            zVar.f12686d = null;
            k(new in.swiggy.android.imCart.operations.d(), oVarA);
        } else {
            k(iVar, oVarA);
        }
        e0 cart = getCart();
        in.swiggy.android.imCart.models.b bVar2 = this.f52015m;
        in.swiggy.koordinates.compass.core.dataModels.j jVarA = bVar2 != null ? bVar2.a() : null;
        if (((oVarA instanceof in.swiggy.android.imCart.listeners.i) || (oVarA instanceof in.swiggy.android.imCart.listeners.d) || (oVarA instanceof in.swiggy.android.imCart.listeners.h)) && (cart instanceof c0) && jVarA != null) {
            if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                String spinId3 = ((in.swiggy.android.imCart.operations.f) iVar).b().i().getSpinId();
                zVar.getClass();
                spinId3.getClass();
                zVar.f12686d = spinId3;
            }
            u1 u1Var = this.J;
            if (u1Var != null) {
                u1Var.e(null);
            }
            u1 u1Var2 = this.K;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.K = kotlinx.coroutines.n.w(m(), this.f52009g, null, new InstamartCartImpl$syncUpdateCartOps$1(this, (c0) cart, jVarA, map, iVar, null), 2);
        } else {
            T(iVar);
            kotlinx.coroutines.n.w(m(), null, null, new InstamartCartImpl$syncUpdateCartOps$2(this, iVar, null), 3);
        }
        Q();
    }

    @Override // in.swiggy.android.imCart.y
    public final void p(q qVar) {
        kotlinx.coroutines.n.w(m(), this.f52009g, null, new InstamartCartImpl$triggerCrossSell$1(this, qVar, null), 2);
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.j0 q() {
        return this.B;
    }

    @Override // in.swiggy.android.imCart.y
    public final void r(in.swiggy.android.instamart_base.store.p pVar) {
        if (pVar != null) {
            this.n = pVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // in.swiggy.android.imCart.y
    public final Object s(boolean z, kotlin.coroutines.d dVar) {
        InstamartCartImpl$getInstamartCartWithLayoutDetails$1 instamartCartImpl$getInstamartCartWithLayoutDetails$1;
        in.swiggy.android.imCart.models.b bVar;
        if (dVar instanceof InstamartCartImpl$getInstamartCartWithLayoutDetails$1) {
            instamartCartImpl$getInstamartCartWithLayoutDetails$1 = (InstamartCartImpl$getInstamartCartWithLayoutDetails$1) dVar;
            int i2 = instamartCartImpl$getInstamartCartWithLayoutDetails$1.f51947e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartCartImpl$getInstamartCartWithLayoutDetails$1.f51947e = i2 - Integer.MIN_VALUE;
            } else {
                instamartCartImpl$getInstamartCartWithLayoutDetails$1 = new InstamartCartImpl$getInstamartCartWithLayoutDetails$1(this, (ContinuationImpl) dVar);
            }
        } else {
            instamartCartImpl$getInstamartCartWithLayoutDetails$1 = new InstamartCartImpl$getInstamartCartWithLayoutDetails$1(this, (ContinuationImpl) dVar);
        }
        InstamartCartImpl$getInstamartCartWithLayoutDetails$1 instamartCartImpl$getInstamartCartWithLayoutDetails$2 = instamartCartImpl$getInstamartCartWithLayoutDetails$1;
        Object objB = instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51945c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51947e;
        in.swiggy.android.imCart.data.a aVar = this.f52004a;
        if (i3 == 0) {
            kotlin.l.b(objB);
            bVar = this.f52015m;
            instamartCartImpl$getInstamartCartWithLayoutDetails$2.b = bVar;
            instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51944a = z;
            instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51947e = 1;
            objB = aVar.b(instamartCartImpl$getInstamartCartWithLayoutDetails$2);
            if (objB != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(objB);
                return objB;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51944a;
        bVar = instamartCartImpl$getInstamartCartWithLayoutDetails$2.b;
        kotlin.l.b(objB);
        boolean z2 = z;
        in.swiggy.android.imCart.data.i iVar = (in.swiggy.android.imCart.data.i) objB;
        if (bVar == null || iVar == null) {
            in.swiggy.android.tejas.im.feature.h.a aVar2 = in.swiggy.android.tejas.im.feature.h.Companion;
            in.swiggy.android.tejas.commons.error.g gVar = new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
            aVar2.getClass();
            return in.swiggy.android.tejas.im.feature.h.a.a(gVar);
        }
        in.swiggy.android.instamart_base.store.m mVarB = bVar.b();
        in.swiggy.koordinates.compass.core.dataModels.j jVarA = bVar.a();
        instamartCartImpl$getInstamartCartWithLayoutDetails$2.b = null;
        instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51944a = z2;
        instamartCartImpl$getInstamartCartWithLayoutDetails$2.f51947e = 2;
        Object objB2 = aVar.f52237a.b(PostCartSource.INIT, jVarA, mVarB, iVar, z2, instamartCartImpl$getInstamartCartWithLayoutDetails$2);
        return objB2 == coroutineSingletons ? coroutineSingletons : objB2;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.channels.b t() {
        return this.P;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.j0 u() {
        return this.z;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00df A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:52:0x011a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:56:0x012b A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, PHI: r2 r4
  0x012b: PHI (r2v15 in.swiggy.android.imCart.data.f) = (r2v13 in.swiggy.android.imCart.data.f), (r2v16 in.swiggy.android.imCart.data.f) binds: [B:54:0x0127, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x012b: PHI (r4v5 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1) = 
  (r4v4 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
 binds: [B:54:0x0127, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, PHI: r2 r4
  0x014f: PHI (r2v17 in.swiggy.android.imCart.data.f) = (r2v15 in.swiggy.android.imCart.data.f), (r2v18 in.swiggy.android.imCart.data.f) binds: [B:57:0x014b, B:23:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x014f: PHI (r4v6 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1) = 
  (r4v5 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
 binds: [B:57:0x014b, B:23:0x0047] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0164  */
    /* JADX WARN: Code duplicated, block: B:62:0x0165 A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, PHI: r2 r4
  0x0165: PHI (r2v19 in.swiggy.android.imCart.data.f) = (r2v17 in.swiggy.android.imCart.data.f), (r2v20 in.swiggy.android.imCart.data.f) binds: [B:60:0x0162, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0165: PHI (r4v7 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1) = 
  (r4v6 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
 binds: [B:60:0x0162, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0170 A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x017b A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0183 A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:72:0x0192 A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, PHI: r2 r4
  0x0192: PHI (r2v21 in.swiggy.android.imCart.data.f) = 
  (r2v19 in.swiggy.android.imCart.data.f)
  (r2v19 in.swiggy.android.imCart.data.f)
  (r2v22 in.swiggy.android.imCart.data.f)
 binds: [B:63:0x016e, B:70:0x018f, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x0192: PHI (r4v8 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1) = 
  (r4v7 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
  (r4v7 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$updateRecipientDetails$1)
 binds: [B:63:0x016e, B:70:0x018f, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019b A[Catch: Exception -> 0x01c9, CancellationException -> 0x01d4, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x01d4, Exception -> 0x01c9, blocks: (B:14:0x0033, B:17:0x0039, B:72:0x0192, B:74:0x019b, B:20:0x0040, B:62:0x0165, B:64:0x0170, B:66:0x017b, B:69:0x0185, B:68:0x0183, B:23:0x0047, B:59:0x014f, B:26:0x004e, B:56:0x012b, B:29:0x0055, B:53:0x011b, B:30:0x005a, B:47:0x00d8, B:49:0x00df, B:44:0x00bd), top: B:86:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // in.swiggy.android.imCart.y
    public final Object v(String str, String str2, in.swiggy.android.imCart.data.o oVar, kotlin.coroutines.d dVar) {
        InstamartCartImpl$updateRecipientDetails$1 instamartCartImpl$updateRecipientDetails$1;
        in.swiggy.android.imCart.data.f fVar;
        List listE;
        in.swiggy.android.imCart.data.f fVar2;
        kotlinx.coroutines.flow.j0 j0Var;
        in.swiggy.android.imCart.operations.a aVar;
        List listF;
        Object objI0;
        OfferToastInfo offerToastInfoD;
        kotlinx.coroutines.flow.j0 j0Var2;
        OfferToastInfo offerToastInfoCopy$default;
        if (dVar instanceof InstamartCartImpl$updateRecipientDetails$1) {
            instamartCartImpl$updateRecipientDetails$1 = (InstamartCartImpl$updateRecipientDetails$1) dVar;
            int i2 = instamartCartImpl$updateRecipientDetails$1.f51989d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartCartImpl$updateRecipientDetails$1.f51989d = i2 - Integer.MIN_VALUE;
            } else {
                instamartCartImpl$updateRecipientDetails$1 = new InstamartCartImpl$updateRecipientDetails$1(this, (ContinuationImpl) dVar);
            }
        } else {
            instamartCartImpl$updateRecipientDetails$1 = new InstamartCartImpl$updateRecipientDetails$1(this, (ContinuationImpl) dVar);
        }
        InstamartCartImpl$updateRecipientDetails$1 instamartCartImpl$updateRecipientDetails$2 = instamartCartImpl$updateRecipientDetails$1;
        Object objE = instamartCartImpl$updateRecipientDetails$2.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (instamartCartImpl$updateRecipientDetails$2.f51989d) {
                case 0:
                    kotlin.l.b(objE);
                    in.swiggy.android.imCart.data.l lVarL = l(str, str2);
                    if (lVarL == null) {
                        return new in.swiggy.android.imCart.data.c("Item not in cart");
                    }
                    i(in.swiggy.android.imCart.data.l.a(lVarL, 0, null, null, null, 0, null, null, null, null, kotlin.collections.z.c(oVar), 32767));
                    Q();
                    in.swiggy.android.imCart.operations.h hVar = new in.swiggy.android.imCart.operations.h(str, str2, oVar);
                    kotlinx.coroutines.n.w(m(), null, null, new InstamartCartImpl$updateRecipientDetails$2(this, hVar, null), 3);
                    e0 cart = getCart();
                    in.swiggy.android.imCart.models.b bVar = this.f52015m;
                    in.swiggy.koordinates.compass.core.dataModels.j jVarA = bVar != null ? bVar.a() : null;
                    if (!(cart instanceof c0) || jVarA == null) {
                        return new in.swiggy.android.imCart.data.c("Cart not initialized");
                    }
                    in.swiggy.android.imCart.data.a aVar2 = this.f52004a;
                    in.swiggy.android.imCart.data.i iVarA = ((c0) cart).a();
                    HashMap map = new HashMap();
                    instamartCartImpl$updateRecipientDetails$2.f51989d = 1;
                    objE = aVar2.e(iVarA, jVarA, map, hVar, instamartCartImpl$updateRecipientDetails$2);
                    instamartCartImpl$updateRecipientDetails$2 = instamartCartImpl$updateRecipientDetails$2;
                    if (objE != coroutineSingletons) {
                        fVar = (in.swiggy.android.imCart.data.f) objE;
                        if (fVar instanceof in.swiggy.android.imCart.data.e) {
                            return fVar;
                        }
                        this.p = ((in.swiggy.android.imCart.data.e) fVar).b();
                        this.q = ((in.swiggy.android.imCart.data.e) fVar).i();
                        this.r = ((in.swiggy.android.imCart.data.e) fVar).a();
                        this.s = ((in.swiggy.android.imCart.data.e) fVar).j();
                        listE = ((in.swiggy.android.imCart.data.e) fVar).e();
                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar;
                        instamartCartImpl$updateRecipientDetails$2.f51989d = 2;
                        if (M(this, listE, false, null, instamartCartImpl$updateRecipientDetails$2, 4) == coroutineSingletons) {
                            fVar2 = fVar;
                            j0Var = this.F;
                            aVar = in.swiggy.android.imCart.operations.a.f52409a;
                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                            instamartCartImpl$updateRecipientDetails$2.f51989d = 3;
                            if (j0Var.emit(aVar, instamartCartImpl$updateRecipientDetails$2) != coroutineSingletons) {
                                R((in.swiggy.android.imCart.data.e) fVar2);
                                kotlinx.coroutines.flow.q0 q0Var = this.M;
                                Boolean boolValueOf = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar2).c());
                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                instamartCartImpl$updateRecipientDetails$2.f51989d = 4;
                                q0Var.getClass();
                                q0Var.l(null, boolValueOf);
                                if (Unit.f87273a == coroutineSingletons) {
                                    kotlinx.coroutines.flow.q0 q0Var2 = this.T;
                                    in.swiggy.android.imCart.models.discount.e eVarH = ((in.swiggy.android.imCart.data.e) fVar2).h();
                                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                    instamartCartImpl$updateRecipientDetails$2.f51989d = 5;
                                    q0Var2.k(eVarH);
                                    if (Unit.f87273a != coroutineSingletons) {
                                        if (((in.swiggy.android.imCart.data.e) fVar2).g() != CartSyncSource.ClearCart) {
                                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                            if (offerToastInfoD != null) {
                                                j0Var2 = this.R;
                                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                                instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                                }
                                            }
                                            return fVar2;
                                        }
                                        kotlinx.coroutines.flow.q0 q0Var3 = this.X;
                                        listF = ((in.swiggy.android.imCart.data.e) fVar2).f();
                                        if (listF != null || (objI0 = CollectionsKt.I0(listF)) == null) {
                                            objI0 = EmptySet.f87282a;
                                        }
                                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                        instamartCartImpl$updateRecipientDetails$2.f51989d = 6;
                                        q0Var3.k(objI0);
                                        if (Unit.f87273a == coroutineSingletons) {
                                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                            if (offerToastInfoD != null) {
                                                j0Var2 = this.R;
                                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                                instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                                }
                                            }
                                            return fVar2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 1:
                    kotlin.l.b(objE);
                    fVar = (in.swiggy.android.imCart.data.f) objE;
                    if (fVar instanceof in.swiggy.android.imCart.data.e) {
                        return fVar;
                    }
                    this.p = ((in.swiggy.android.imCart.data.e) fVar).b();
                    this.q = ((in.swiggy.android.imCart.data.e) fVar).i();
                    this.r = ((in.swiggy.android.imCart.data.e) fVar).a();
                    this.s = ((in.swiggy.android.imCart.data.e) fVar).j();
                    listE = ((in.swiggy.android.imCart.data.e) fVar).e();
                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar;
                    instamartCartImpl$updateRecipientDetails$2.f51989d = 2;
                    if (M(this, listE, false, null, instamartCartImpl$updateRecipientDetails$2, 4) == coroutineSingletons) {
                        fVar2 = fVar;
                        j0Var = this.F;
                        aVar = in.swiggy.android.imCart.operations.a.f52409a;
                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                        instamartCartImpl$updateRecipientDetails$2.f51989d = 3;
                        if (j0Var.emit(aVar, instamartCartImpl$updateRecipientDetails$2) != coroutineSingletons) {
                            R((in.swiggy.android.imCart.data.e) fVar2);
                            kotlinx.coroutines.flow.q0 q0Var4 = this.M;
                            Boolean boolValueOf2 = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar2).c());
                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                            instamartCartImpl$updateRecipientDetails$2.f51989d = 4;
                            q0Var4.getClass();
                            q0Var4.l(null, boolValueOf2);
                            if (Unit.f87273a == coroutineSingletons) {
                                kotlinx.coroutines.flow.q0 q0Var5 = this.T;
                                in.swiggy.android.imCart.models.discount.e eVarH2 = ((in.swiggy.android.imCart.data.e) fVar2).h();
                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                instamartCartImpl$updateRecipientDetails$2.f51989d = 5;
                                q0Var5.k(eVarH2);
                                if (Unit.f87273a != coroutineSingletons) {
                                    if (((in.swiggy.android.imCart.data.e) fVar2).g() != CartSyncSource.ClearCart) {
                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                        if (offerToastInfoD != null) {
                                            j0Var2 = this.R;
                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                            instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                            }
                                        }
                                        return fVar2;
                                    }
                                    kotlinx.coroutines.flow.q0 q0Var6 = this.X;
                                    listF = ((in.swiggy.android.imCart.data.e) fVar2).f();
                                    if (listF != null) {
                                        objI0 = EmptySet.f87282a;
                                    } else {
                                        objI0 = EmptySet.f87282a;
                                    }
                                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                    instamartCartImpl$updateRecipientDetails$2.f51989d = 6;
                                    q0Var6.k(objI0);
                                    if (Unit.f87273a == coroutineSingletons) {
                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                        if (offerToastInfoD != null) {
                                            j0Var2 = this.R;
                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                            instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                            }
                                        }
                                        return fVar2;
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 2:
                    fVar2 = instamartCartImpl$updateRecipientDetails$2.f51987a;
                    kotlin.l.b(objE);
                    j0Var = this.F;
                    aVar = in.swiggy.android.imCart.operations.a.f52409a;
                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                    instamartCartImpl$updateRecipientDetails$2.f51989d = 3;
                    if (j0Var.emit(aVar, instamartCartImpl$updateRecipientDetails$2) != coroutineSingletons) {
                        R((in.swiggy.android.imCart.data.e) fVar2);
                        kotlinx.coroutines.flow.q0 q0Var7 = this.M;
                        Boolean boolValueOf3 = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar2).c());
                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                        instamartCartImpl$updateRecipientDetails$2.f51989d = 4;
                        q0Var7.getClass();
                        q0Var7.l(null, boolValueOf3);
                        if (Unit.f87273a == coroutineSingletons) {
                            kotlinx.coroutines.flow.q0 q0Var8 = this.T;
                            in.swiggy.android.imCart.models.discount.e eVarH3 = ((in.swiggy.android.imCart.data.e) fVar2).h();
                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                            instamartCartImpl$updateRecipientDetails$2.f51989d = 5;
                            q0Var8.k(eVarH3);
                            if (Unit.f87273a != coroutineSingletons) {
                                if (((in.swiggy.android.imCart.data.e) fVar2).g() != CartSyncSource.ClearCart) {
                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                    if (offerToastInfoD != null) {
                                        j0Var2 = this.R;
                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                        instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                        }
                                    }
                                    return fVar2;
                                }
                                kotlinx.coroutines.flow.q0 q0Var9 = this.X;
                                listF = ((in.swiggy.android.imCart.data.e) fVar2).f();
                                if (listF != null) {
                                    objI0 = EmptySet.f87282a;
                                } else {
                                    objI0 = EmptySet.f87282a;
                                }
                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                instamartCartImpl$updateRecipientDetails$2.f51989d = 6;
                                q0Var9.k(objI0);
                                if (Unit.f87273a == coroutineSingletons) {
                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                    if (offerToastInfoD != null) {
                                        j0Var2 = this.R;
                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                        instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                        }
                                    }
                                    return fVar2;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 3:
                    fVar2 = instamartCartImpl$updateRecipientDetails$2.f51987a;
                    kotlin.l.b(objE);
                    R((in.swiggy.android.imCart.data.e) fVar2);
                    kotlinx.coroutines.flow.q0 q0Var10 = this.M;
                    Boolean boolValueOf4 = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar2).c());
                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                    instamartCartImpl$updateRecipientDetails$2.f51989d = 4;
                    q0Var10.getClass();
                    q0Var10.l(null, boolValueOf4);
                    if (Unit.f87273a == coroutineSingletons) {
                        kotlinx.coroutines.flow.q0 q0Var11 = this.T;
                        in.swiggy.android.imCart.models.discount.e eVarH4 = ((in.swiggy.android.imCart.data.e) fVar2).h();
                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                        instamartCartImpl$updateRecipientDetails$2.f51989d = 5;
                        q0Var11.k(eVarH4);
                        if (Unit.f87273a != coroutineSingletons) {
                            if (((in.swiggy.android.imCart.data.e) fVar2).g() != CartSyncSource.ClearCart) {
                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                if (offerToastInfoD != null) {
                                    j0Var2 = this.R;
                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                    instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                    }
                                }
                                return fVar2;
                            }
                            kotlinx.coroutines.flow.q0 q0Var12 = this.X;
                            listF = ((in.swiggy.android.imCart.data.e) fVar2).f();
                            if (listF != null) {
                                objI0 = EmptySet.f87282a;
                            } else {
                                objI0 = EmptySet.f87282a;
                            }
                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                            instamartCartImpl$updateRecipientDetails$2.f51989d = 6;
                            q0Var12.k(objI0);
                            if (Unit.f87273a == coroutineSingletons) {
                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                                if (offerToastInfoD != null) {
                                    j0Var2 = this.R;
                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                    instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                    }
                                }
                                return fVar2;
                            }
                        }
                    }
                    return coroutineSingletons;
                case 4:
                    fVar2 = instamartCartImpl$updateRecipientDetails$2.f51987a;
                    kotlin.l.b(objE);
                    kotlinx.coroutines.flow.q0 q0Var13 = this.T;
                    in.swiggy.android.imCart.models.discount.e eVarH5 = ((in.swiggy.android.imCart.data.e) fVar2).h();
                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                    instamartCartImpl$updateRecipientDetails$2.f51989d = 5;
                    q0Var13.k(eVarH5);
                    if (Unit.f87273a != coroutineSingletons) {
                        if (((in.swiggy.android.imCart.data.e) fVar2).g() != CartSyncSource.ClearCart) {
                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                            if (offerToastInfoD != null) {
                                j0Var2 = this.R;
                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                }
                            }
                            return fVar2;
                        }
                        kotlinx.coroutines.flow.q0 q0Var14 = this.X;
                        listF = ((in.swiggy.android.imCart.data.e) fVar2).f();
                        if (listF != null) {
                            objI0 = EmptySet.f87282a;
                        } else {
                            objI0 = EmptySet.f87282a;
                        }
                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                        instamartCartImpl$updateRecipientDetails$2.f51989d = 6;
                        q0Var14.k(objI0);
                        if (Unit.f87273a == coroutineSingletons) {
                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                            if (offerToastInfoD != null) {
                                j0Var2 = this.R;
                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                                instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                                instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                                }
                            }
                            return fVar2;
                        }
                    }
                    return coroutineSingletons;
                case 5:
                    fVar2 = instamartCartImpl$updateRecipientDetails$2.f51987a;
                    kotlin.l.b(objE);
                    if (((in.swiggy.android.imCart.data.e) fVar2).g() != CartSyncSource.ClearCart) {
                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                        if (offerToastInfoD != null) {
                            j0Var2 = this.R;
                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                            instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                            }
                        }
                        return fVar2;
                    }
                    kotlinx.coroutines.flow.q0 q0Var15 = this.X;
                    listF = ((in.swiggy.android.imCart.data.e) fVar2).f();
                    if (listF != null) {
                        objI0 = EmptySet.f87282a;
                    } else {
                        objI0 = EmptySet.f87282a;
                    }
                    instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                    instamartCartImpl$updateRecipientDetails$2.f51989d = 6;
                    q0Var15.k(objI0);
                    if (Unit.f87273a == coroutineSingletons) {
                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                        if (offerToastInfoD != null) {
                            j0Var2 = this.R;
                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                            instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                            instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                            }
                        }
                        return fVar2;
                    }
                    return coroutineSingletons;
                case 6:
                    fVar2 = instamartCartImpl$updateRecipientDetails$2.f51987a;
                    kotlin.l.b(objE);
                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) fVar2).d();
                    if (offerToastInfoD != null) {
                        j0Var2 = this.R;
                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) fVar2).c(), null, null, null, 0, 1983, null);
                        instamartCartImpl$updateRecipientDetails$2.f51987a = fVar2;
                        instamartCartImpl$updateRecipientDetails$2.f51989d = 7;
                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$updateRecipientDetails$2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return fVar2;
                case 7:
                    in.swiggy.android.imCart.data.f fVar3 = instamartCartImpl$updateRecipientDetails$2.f51987a;
                    kotlin.l.b(objE);
                    return fVar3;
                default:
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            return new in.swiggy.android.imCart.data.c(e3.getMessage());
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final void w() {
        this.A0 = true;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.j0 x() {
        return this.x;
    }

    @Override // in.swiggy.android.imCart.y
    public final Unit y(Set set) {
        this.X.k(set);
        Unit unit = Unit.f87273a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return unit;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.flow.j0 z() {
        return this.G;
    }
}
