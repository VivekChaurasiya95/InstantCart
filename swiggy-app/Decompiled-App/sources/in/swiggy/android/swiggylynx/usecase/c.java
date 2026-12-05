package in.swiggy.android.swiggylynx.usecase;

import androidx.concurrent.futures.q;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.swiggylynx.state.IMCartResponseResult;
import in.swiggy.android.swiggylynx.state.IMCartResponseStatus;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.feature.h;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f66032a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f66033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f66034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f66035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f66036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f66037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f66038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f66039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f66041k;

    public c(y yVar, i iVar, in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags) {
        yVar.getClass();
        iVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f66032a = yVar;
        this.b = iVar;
        this.f66033c = bVar;
        this.f66034d = iFeatureFlags;
        final int i2 = 0;
        this.f66035e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.usecase.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                boolean z = false;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = cVar.f66034d;
                        String value = iFeatureFlags2.getValue("im_native_cart_call_xp_enabled");
                        String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        boolean zO = j.O(value, false);
                        String value2 = iFeatureFlags2.getValue("android_im_native_cart_call_xp_enabled");
                        if (value2 != null) {
                            str = value2;
                        }
                        boolean zO2 = j.O(str, false);
                        if (zO && zO2) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        return j.O(cVar.f66034d.getValue("im_cart_api_base_url_disc"), false) ? "disc" : "dash";
                }
            }
        });
        final int i3 = 1;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.swiggylynx.usecase.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                boolean z = false;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = cVar.f66034d;
                        String value = iFeatureFlags2.getValue("im_native_cart_call_xp_enabled");
                        String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        boolean zO = j.O(value, false);
                        String value2 = iFeatureFlags2.getValue("android_im_native_cart_call_xp_enabled");
                        if (value2 != null) {
                            str = value2;
                        }
                        boolean zO2 = j.O(str, false);
                        if (zO && zO2) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        return j.O(cVar.f66034d.getValue("im_cart_api_base_url_disc"), false) ? "disc" : "dash";
                }
            }
        });
        this.f66036f = lazy;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new IMCartResponseResult(IMCartResponseStatus.WAITING, (l) null, (String) null, (String) lazy.getF87262a(), 6));
        this.f66037g = q0VarA;
        this.f66038h = kotlinx.coroutines.flow.i.d(q0VarA);
        coil.f fVar = new coil.f(a0.f87708a, 23);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f66041k = n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(fVar));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: Exception -> 0x003b, CancellationException -> 0x0147, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0037, B:23:0x0060, B:25:0x006b, B:27:0x0089, B:29:0x0096, B:32:0x00a6, B:34:0x00be, B:35:0x00c5, B:37:0x00cf, B:39:0x00d8, B:38:0x00d4), top: B:47:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0089 A[Catch: Exception -> 0x003b, CancellationException -> 0x0147, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0037, B:23:0x0060, B:25:0x006b, B:27:0x0089, B:29:0x0096, B:32:0x00a6, B:34:0x00be, B:35:0x00c5, B:37:0x00cf, B:39:0x00d8, B:38:0x00d4), top: B:47:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0096 A[Catch: Exception -> 0x003b, CancellationException -> 0x0147, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0037, B:23:0x0060, B:25:0x006b, B:27:0x0089, B:29:0x0096, B:32:0x00a6, B:34:0x00be, B:35:0x00c5, B:37:0x00cf, B:39:0x00d8, B:38:0x00d4), top: B:47:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be A[Catch: Exception -> 0x003b, CancellationException -> 0x0147, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0037, B:23:0x0060, B:25:0x006b, B:27:0x0089, B:29:0x0096, B:32:0x00a6, B:34:0x00be, B:35:0x00c5, B:37:0x00cf, B:39:0x00d8, B:38:0x00d4), top: B:47:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[Catch: Exception -> 0x003b, CancellationException -> 0x0147, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0037, B:23:0x0060, B:25:0x006b, B:27:0x0089, B:29:0x0096, B:32:0x00a6, B:34:0x00be, B:35:0x00c5, B:37:0x00cf, B:39:0x00d8, B:38:0x00d4), top: B:47:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4 A[Catch: Exception -> 0x003b, CancellationException -> 0x0147, TryCatch #0 {Exception -> 0x003b, blocks: (B:12:0x0037, B:23:0x0060, B:25:0x006b, B:27:0x0089, B:29:0x0096, B:32:0x00a6, B:34:0x00be, B:35:0x00c5, B:37:0x00cf, B:39:0x00d8, B:38:0x00d4), top: B:47:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static final Object a(c cVar, ContinuationImpl continuationImpl) {
        IMCartImprovementChangesUseCase$fetchInstamartCartApi$1 iMCartImprovementChangesUseCase$fetchInstamartCartApi$1;
        long j2;
        h hVar;
        long jCurrentTimeMillis;
        s sVarA;
        String string;
        StringBuilder sb;
        Object objA;
        String strB;
        in.swiggy.android.analytics.newrelic.b bVar = cVar.f66033c;
        Lazy lazy = cVar.f66036f;
        if (continuationImpl instanceof IMCartImprovementChangesUseCase$fetchInstamartCartApi$1) {
            iMCartImprovementChangesUseCase$fetchInstamartCartApi$1 = (IMCartImprovementChangesUseCase$fetchInstamartCartApi$1) continuationImpl;
            int i2 = iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.f66027d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.f66027d = i2 - Integer.MIN_VALUE;
            } else {
                iMCartImprovementChangesUseCase$fetchInstamartCartApi$1 = new IMCartImprovementChangesUseCase$fetchInstamartCartApi$1(cVar, continuationImpl);
            }
        } else {
            iMCartImprovementChangesUseCase$fetchInstamartCartApi$1 = new IMCartImprovementChangesUseCase$fetchInstamartCartApi$1(cVar, continuationImpl);
        }
        Object objS = iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.f66027d;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.f66025a;
                try {
                    kotlin.l.b(objS);
                    hVar = (h) objS;
                    jCurrentTimeMillis = System.currentTimeMillis() - j2;
                    if (hVar instanceof in.swiggy.android.tejas.im.feature.j) {
                        return new IMCartResponseResult(IMCartResponseStatus.SUCCESS, (l) ((in.swiggy.android.tejas.im.feature.j) hVar).a(), (String) null, (String) lazy.getF87262a(), 4);
                    }
                    hVar.getClass();
                    sVarA = ((in.swiggy.android.tejas.im.feature.i) hVar).a();
                    if (sVarA instanceof g) {
                        sb = new StringBuilder();
                        objA = ((g) sVarA).a();
                        if (objA == null) {
                            objA = "null";
                        }
                        sb.append("statusCode: " + objA);
                        strB = ((g) sVarA).b();
                        if (strB != null) {
                            sb.append(", errorBody: ".concat(strB));
                        }
                        string = sb.toString();
                        if (string.length() == 0) {
                            string = sVarA.toString();
                        }
                    } else {
                        string = sVarA.toString();
                    }
                    bVar.a("im_cart_portal_api_failure", p0.g(new Pair("im_cart_portal_duration_ms", new Long(jCurrentTimeMillis)), new Pair("error", string)));
                    return new IMCartResponseResult(IMCartResponseStatus.FAILURE, (l) null, string, (String) lazy.getF87262a(), 2);
                } catch (Exception e2) {
                    e = e2;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
                    w.l("IMCartImprovementUseCase", e);
                    bVar.a("im_cart_portal_api_failure", p0.g(new Pair("im_cart_portal_duration_ms", new Long(jCurrentTimeMillis2)), new Pair("error", e.toString())));
                    return new IMCartResponseResult(IMCartResponseStatus.FAILURE, (l) null, e.toString(), (String) lazy.getF87262a(), 2);
                }
            }
            kotlin.l.b(objS);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            try {
                boolean zA = cVar.b.a();
                y yVar = cVar.f66032a;
                iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.f66025a = jCurrentTimeMillis3;
                iMCartImprovementChangesUseCase$fetchInstamartCartApi$1.f66027d = 1;
                objS = yVar.s(zA, iMCartImprovementChangesUseCase$fetchInstamartCartApi$1);
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
                j2 = jCurrentTimeMillis3;
                hVar = (h) objS;
                jCurrentTimeMillis = System.currentTimeMillis() - j2;
                if (hVar instanceof in.swiggy.android.tejas.im.feature.j) {
                    return new IMCartResponseResult(IMCartResponseStatus.SUCCESS, (l) ((in.swiggy.android.tejas.im.feature.j) hVar).a(), (String) null, (String) lazy.getF87262a(), 4);
                }
                hVar.getClass();
                sVarA = ((in.swiggy.android.tejas.im.feature.i) hVar).a();
                if (sVarA instanceof g) {
                    sb = new StringBuilder();
                    objA = ((g) sVarA).a();
                    if (objA == null) {
                        objA = "null";
                    }
                    sb.append("statusCode: " + objA);
                    strB = ((g) sVarA).b();
                    if (strB != null) {
                        sb.append(", errorBody: ".concat(strB));
                    }
                    string = sb.toString();
                    if (string.length() == 0) {
                        string = sVarA.toString();
                    }
                } else {
                    string = sVarA.toString();
                }
                bVar.a("im_cart_portal_api_failure", p0.g(new Pair("im_cart_portal_duration_ms", new Long(jCurrentTimeMillis)), new Pair("error", string)));
                return new IMCartResponseResult(IMCartResponseStatus.FAILURE, (l) null, string, (String) lazy.getF87262a(), 2);
            } catch (Exception e3) {
                e = e3;
                j2 = jCurrentTimeMillis3;
                long jCurrentTimeMillis4 = System.currentTimeMillis() - j2;
                w.l("IMCartImprovementUseCase", e);
                bVar.a("im_cart_portal_api_failure", p0.g(new Pair("im_cart_portal_duration_ms", new Long(jCurrentTimeMillis4)), new Pair("error", e.toString())));
                return new IMCartResponseResult(IMCartResponseStatus.FAILURE, (l) null, e.toString(), (String) lazy.getF87262a(), 2);
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final void b() {
        if (c()) {
            this.f66040j = true;
            u1 u1Var = this.f66039i;
            if (u1Var != null) {
                u1Var.e(null);
            }
            IMCartResponseResult iMCartResponseResult = new IMCartResponseResult(IMCartResponseStatus.WAITING, (l) null, (String) null, (String) this.f66036f.getF87262a(), 6);
            q0 q0Var = this.f66037g;
            q0Var.getClass();
            q0Var.l(null, iMCartResponseResult);
            this.f66039i = n.w(this.f66041k, null, null, new IMCartImprovementChangesUseCase$initialiseCartApiCall$1(this, null), 3);
        }
    }

    public final boolean c() {
        return ((Boolean) this.f66035e.getF87262a()).booleanValue();
    }
}
