package in.swiggy.android.food.pageviewmodels;

import android.os.SystemClock;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {171, 175, 183}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50863a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f50864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f50865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f50866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d0 f50867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f50868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f50869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f50870i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1(kotlin.coroutines.d dVar, y yVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.f50864c = yVar;
        this.f50865d = eVar;
        this.f50866e = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1 foodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1 = new FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1(dVar, this.f50864c, this.f50865d, this.f50866e);
        foodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1.b = obj;
        return foodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01be  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093 A[Catch: all -> 0x002a, Exception -> 0x008a, CancellationException -> 0x008e, TryCatch #4 {Exception -> 0x008a, blocks: (B:37:0x0084, B:46:0x0093, B:48:0x009d, B:53:0x00b3, B:55:0x00b9, B:57:0x00c9, B:58:0x00d6), top: B:117:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d A[Catch: all -> 0x002a, Exception -> 0x008a, CancellationException -> 0x008e, TRY_LEAVE, TryCatch #4 {Exception -> 0x008a, blocks: (B:37:0x0084, B:46:0x0093, B:48:0x009d, B:53:0x00b3, B:55:0x00b9, B:57:0x00c9, B:58:0x00d6), top: B:117:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:80:0x014e  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x019c, code lost:
    
        if (kotlinx.coroutines.n.D(r7, r8, r20) == r13) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Long, java.lang.Object, kotlin.coroutines.d] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.coroutines.h] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i2;
        Long l2;
        Object objG4;
        Long l3;
        int i3;
        in.swiggy.android.tejas.feature.listing.b bVar;
        int i4;
        Long lA;
        d0 d0Var;
        Object obj2;
        kotlinx.coroutines.z zVarW2;
        FoodDiscoveryFragmentViewModel$makeAPICall$1$1 foodDiscoveryFragmentViewModel$makeAPICall$1$1;
        kotlinx.coroutines.a0 a0Var;
        d0 d0Var2;
        kotlinx.coroutines.a0 a0Var2 = kotlinx.coroutines.a0.b;
        y yVar = this.f50864c;
        in.swiggy.android.commons.utils.s sVar = yVar.t;
        d0 d0Var3 = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.f50863a;
        ?? r5 = 1;
        int i6 = 0;
        boolean z = false;
        ?? r7 = 0;
        try {
            try {
                if (i5 == 0) {
                    kotlin.l.b(obj);
                    try {
                        try {
                            int i7 = y.B6;
                            if (!yVar.L4()) {
                                i2 = 0;
                                if (i2 != 0) {
                                    in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                                    lA = in.swiggy.android.perfmetrics.h.a("food-page");
                                    if (lA != null) {
                                        l2 = new Long(SystemClock.uptimeMillis() - lA.longValue());
                                    } else {
                                        l2 = null;
                                    }
                                } else {
                                    l2 = null;
                                }
                                if (yVar.L4()) {
                                }
                                in.swiggy.koordinates.core.e eVar = this.f50865d;
                                this.b = null;
                                this.f50867f = d0Var3;
                                this.f50868g = l2;
                                this.f50869h = 0;
                                this.f50870i = i2;
                                this.f50863a = 1;
                                objG4 = yVar.g4(eVar, this);
                                if (objG4 != coroutineSingletons) {
                                    l3 = l2;
                                    i3 = 0;
                                    bVar = (in.swiggy.android.tejas.feature.listing.b) objG4;
                                    i4 = i3;
                                    d0Var = d0Var3;
                                    RequestMode requestModeB = bVar.b();
                                    zVarW2 = sVar.w2();
                                    in.swiggy.android.tejas.feature.listing.b bVar3 = bVar;
                                    if (i2 != 0) {
                                        z = true;
                                    }
                                    a0Var = a0Var2;
                                    obj2 = null;
                                    foodDiscoveryFragmentViewModel$makeAPICall$1$1 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$1(yVar, bVar3, z, this.f50865d, this.f50866e, requestModeB, l3, null);
                                    this.b = null;
                                    this.f50867f = d0Var;
                                    this.f50868g = null;
                                    this.f50869h = i4;
                                    this.f50870i = i2;
                                    this.f50863a = 2;
                                    if (kotlinx.coroutines.n.D(zVarW2, foodDiscoveryFragmentViewModel$makeAPICall$1$1, this) != coroutineSingletons) {
                                        d0Var2 = d0Var;
                                        if (yVar.c4 == d0Var2.getCoroutineContext().get(a0Var)) {
                                            yVar.Y3 = false;
                                        }
                                    }
                                }
                                return coroutineSingletons;
                            }
                            try {
                                if (yVar.H3) {
                                    i2 = 0;
                                } else {
                                    i2 = 1;
                                }
                                if (i2 != 0) {
                                    in.swiggy.android.perfmetrics.b bVar4 = in.swiggy.android.perfmetrics.h.f62120a;
                                    lA = in.swiggy.android.perfmetrics.h.a("food-page");
                                    if (lA != null) {
                                        l2 = new Long(SystemClock.uptimeMillis() - lA.longValue());
                                    } else {
                                        l2 = null;
                                    }
                                } else {
                                    l2 = null;
                                }
                                if (yVar.L4() || !yVar.H5()) {
                                    in.swiggy.koordinates.core.e eVar2 = this.f50865d;
                                    this.b = null;
                                    this.f50867f = d0Var3;
                                    this.f50868g = l2;
                                    this.f50869h = 0;
                                    this.f50870i = i2;
                                    this.f50863a = 1;
                                    objG4 = yVar.g4(eVar2, this);
                                    if (objG4 != coroutineSingletons) {
                                        l3 = l2;
                                        i3 = 0;
                                        bVar = (in.swiggy.android.tejas.feature.listing.b) objG4;
                                        i4 = i3;
                                        d0Var = d0Var3;
                                        RequestMode requestModeB2 = bVar.b();
                                        zVarW2 = sVar.w2();
                                        in.swiggy.android.tejas.feature.listing.b bVar5 = bVar;
                                        if (i2 != 0) {
                                            z = true;
                                        }
                                        a0Var = a0Var2;
                                        obj2 = null;
                                        foodDiscoveryFragmentViewModel$makeAPICall$1$1 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$1(yVar, bVar5, z, this.f50865d, this.f50866e, requestModeB2, l3, null);
                                        this.b = null;
                                        this.f50867f = d0Var;
                                        this.f50868g = null;
                                        this.f50869h = i4;
                                        this.f50870i = i2;
                                        this.f50863a = 2;
                                        if (kotlinx.coroutines.n.D(zVarW2, foodDiscoveryFragmentViewModel$makeAPICall$1$1, this) != coroutineSingletons) {
                                            d0Var2 = d0Var;
                                            if (yVar.c4 == d0Var2.getCoroutineContext().get(a0Var)) {
                                                yVar.Y3 = false;
                                            }
                                        }
                                    }
                                } else {
                                    in.swiggy.android.tejas.f fVarA = in.swiggy.android.apputils.discovery.a.b;
                                    in.swiggy.android.apputils.discovery.a.b = null;
                                    in.swiggy.android.apputils.discovery.a.f30318a = false;
                                    if (fVarA == null) {
                                        fVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.g(3, 500, null, null), null, 500, 22);
                                    }
                                    bVar = new in.swiggy.android.tejas.feature.listing.b(fVarA, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE);
                                    i4 = 0;
                                    l3 = l2;
                                    d0Var = d0Var3;
                                    RequestMode requestModeB3 = bVar.b();
                                    zVarW2 = sVar.w2();
                                    in.swiggy.android.tejas.feature.listing.b bVar6 = bVar;
                                    if (i2 != 0) {
                                        z = true;
                                    }
                                    a0Var = a0Var2;
                                    obj2 = null;
                                    foodDiscoveryFragmentViewModel$makeAPICall$1$1 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$1(yVar, bVar6, z, this.f50865d, this.f50866e, requestModeB3, l3, null);
                                    this.b = null;
                                    this.f50867f = d0Var;
                                    this.f50868g = null;
                                    this.f50869h = i4;
                                    this.f50870i = i2;
                                    this.f50863a = 2;
                                    if (kotlinx.coroutines.n.D(zVarW2, foodDiscoveryFragmentViewModel$makeAPICall$1$1, this) != coroutineSingletons) {
                                        d0Var2 = d0Var;
                                        if (yVar.c4 == d0Var2.getCoroutineContext().get(a0Var)) {
                                            yVar.Y3 = false;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sVar = sVar;
                                kotlinx.coroutines.z zVarW3 = sVar.w2();
                                FoodDiscoveryFragmentViewModel$makeAPICall$1$2 foodDiscoveryFragmentViewModel$makeAPICall$1$2 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$2(yVar, e, r7);
                                this.b = r7;
                                this.f50867f = d0Var3;
                                this.f50868g = r7;
                                this.f50869h = i6;
                                this.f50863a = 3;
                            }
                            return coroutineSingletons;
                        } catch (Exception e3) {
                            e = e3;
                            a0Var2 = a0Var2;
                            r7 = 0;
                            sVar = sVar;
                            i6 = 0;
                            kotlinx.coroutines.z zVarW4 = sVar.w2();
                            FoodDiscoveryFragmentViewModel$makeAPICall$1$2 foodDiscoveryFragmentViewModel$makeAPICall$1$3 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$2(yVar, e, r7);
                            this.b = r7;
                            this.f50867f = d0Var3;
                            this.f50868g = r7;
                            this.f50869h = i6;
                            this.f50863a = 3;
                        }
                    } catch (CancellationException e4) {
                        e = e4;
                        throw e;
                    }
                } else {
                    if (i5 == 1) {
                        i2 = this.f50870i;
                        int i8 = this.f50869h;
                        Long l4 = this.f50868g;
                        d0 d0Var4 = this.f50867f;
                        try {
                            kotlin.l.b(obj);
                            l3 = l4;
                            i3 = i8;
                            d0Var3 = d0Var4;
                            objG4 = obj;
                            try {
                                bVar = (in.swiggy.android.tejas.feature.listing.b) objG4;
                                i4 = i3;
                                d0Var = d0Var3;
                                try {
                                    try {
                                        RequestMode requestModeB4 = bVar.b();
                                        zVarW2 = sVar.w2();
                                        in.swiggy.android.tejas.feature.listing.b bVar7 = bVar;
                                        if (i2 != 0) {
                                            z = true;
                                        }
                                        try {
                                            a0Var = a0Var2;
                                            obj2 = null;
                                            try {
                                                foodDiscoveryFragmentViewModel$makeAPICall$1$1 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$1(yVar, bVar7, z, this.f50865d, this.f50866e, requestModeB4, l3, null);
                                                this.b = null;
                                                this.f50867f = d0Var;
                                                this.f50868g = null;
                                                this.f50869h = i4;
                                                this.f50870i = i2;
                                                this.f50863a = 2;
                                                if (kotlinx.coroutines.n.D(zVarW2, foodDiscoveryFragmentViewModel$makeAPICall$1$1, this) != coroutineSingletons) {
                                                    d0Var2 = d0Var;
                                                    if (yVar.c4 == d0Var2.getCoroutineContext().get(a0Var)) {
                                                        yVar.Y3 = false;
                                                    }
                                                }
                                            } catch (CancellationException e5) {
                                                e = e5;
                                                throw e;
                                            } catch (Exception e6) {
                                                e = e6;
                                                a0Var2 = a0Var;
                                                d0Var3 = d0Var;
                                                i6 = i4;
                                                r7 = obj2;
                                                kotlinx.coroutines.z zVarW5 = sVar.w2();
                                                FoodDiscoveryFragmentViewModel$makeAPICall$1$2 foodDiscoveryFragmentViewModel$makeAPICall$1$4 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$2(yVar, e, r7);
                                                this.b = r7;
                                                this.f50867f = d0Var3;
                                                this.f50868g = r7;
                                                this.f50869h = i6;
                                                this.f50863a = 3;
                                            } catch (Throwable th) {
                                                th = th;
                                                r5 = a0Var;
                                                d0Var3 = d0Var;
                                                if (yVar.c4 == d0Var3.getCoroutineContext().get(r5)) {
                                                    yVar.Y3 = false;
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            a0Var2 = a0Var2;
                                            obj2 = null;
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        a0Var2 = a0Var2;
                                        obj2 = null;
                                    }
                                } catch (CancellationException e9) {
                                    e = e9;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r5 = a0Var2;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                a0Var2 = a0Var2;
                                r7 = 0;
                                sVar = sVar;
                                i6 = i3;
                                kotlinx.coroutines.z zVarW6 = sVar.w2();
                                FoodDiscoveryFragmentViewModel$makeAPICall$1$2 foodDiscoveryFragmentViewModel$makeAPICall$1$5 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$2(yVar, e, r7);
                                this.b = r7;
                                this.f50867f = d0Var3;
                                this.f50868g = r7;
                                this.f50869h = i6;
                                this.f50863a = 3;
                            }
                        } catch (CancellationException e11) {
                            throw e11;
                        } catch (Exception e12) {
                            e = e12;
                            i6 = i8;
                            d0Var3 = d0Var4;
                            sVar = sVar;
                            kotlinx.coroutines.z zVarW7 = sVar.w2();
                            FoodDiscoveryFragmentViewModel$makeAPICall$1$2 foodDiscoveryFragmentViewModel$makeAPICall$1$6 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$2(yVar, e, r7);
                            this.b = r7;
                            this.f50867f = d0Var3;
                            this.f50868g = r7;
                            this.f50869h = i6;
                            this.f50863a = 3;
                        } catch (Throwable th3) {
                            th = th3;
                            r5 = a0Var2;
                            d0Var3 = d0Var4;
                            if (yVar.c4 == d0Var3.getCoroutineContext().get(r5)) {
                                yVar.Y3 = false;
                            }
                            throw th;
                        }
                        return coroutineSingletons;
                    }
                    if (i5 == 2) {
                        int i9 = this.f50869h;
                        d0Var2 = this.f50867f;
                        try {
                            kotlin.l.b(obj);
                            a0Var = a0Var2;
                            if (yVar.c4 == d0Var2.getCoroutineContext().get(a0Var)) {
                                yVar.Y3 = false;
                            }
                        } catch (CancellationException e13) {
                            e = e13;
                            throw e;
                        } catch (Exception e14) {
                            e = e14;
                            i6 = i9;
                            d0Var3 = d0Var2;
                            sVar = sVar;
                            a0Var2 = a0Var2;
                            r7 = 0;
                            kotlinx.coroutines.z zVarW8 = sVar.w2();
                            FoodDiscoveryFragmentViewModel$makeAPICall$1$2 foodDiscoveryFragmentViewModel$makeAPICall$1$7 = new FoodDiscoveryFragmentViewModel$makeAPICall$1$2(yVar, e, r7);
                            this.b = r7;
                            this.f50867f = d0Var3;
                            this.f50868g = r7;
                            this.f50869h = i6;
                            this.f50863a = 3;
                        } catch (Throwable th4) {
                            th = th4;
                            d0Var3 = d0Var2;
                            r5 = a0Var2;
                            if (yVar.c4 == d0Var3.getCoroutineContext().get(r5)) {
                                yVar.Y3 = false;
                            }
                            throw th;
                        }
                    } else {
                        if (i5 != 3) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d0Var3 = this.f50867f;
                        kotlin.l.b(obj);
                        a0Var2 = a0Var2;
                        if (yVar.c4 == d0Var3.getCoroutineContext().get(a0Var2)) {
                            yVar.Y3 = false;
                        }
                    }
                }
                return Unit.f87273a;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
