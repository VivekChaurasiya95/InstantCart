package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.curation.TasteProfileOutcome;
import in.swiggy.android.ondevicellm.food.DietaryPreference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$runOnDeviceCuration$1", f = "DoDigitalMenuViewModel.kt", l = {2142, 2143, 2157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$runOnDeviceCuration$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46356a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f46357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f46358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f46359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f46360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DietaryPreference f46361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map f46362h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$runOnDeviceCuration$1(e0 e0Var, boolean z, String str, List list, DietaryPreference dietaryPreference, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46357c = e0Var;
        this.f46358d = z;
        this.f46359e = str;
        this.f46360f = list;
        this.f46361g = dietaryPreference;
        this.f46362h = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DoDigitalMenuViewModel$runOnDeviceCuration$1 doDigitalMenuViewModel$runOnDeviceCuration$1 = new DoDigitalMenuViewModel$runOnDeviceCuration$1(this.f46357c, this.f46358d, this.f46359e, this.f46360f, this.f46361g, this.f46362h, dVar);
        doDigitalMenuViewModel$runOnDeviceCuration$1.b = obj;
        return doDigitalMenuViewModel$runOnDeviceCuration$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$runOnDeviceCuration$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: all -> 0x0089, CancellationException -> 0x00ed, TRY_ENTER, TryCatch #2 {CancellationException -> 0x00ed, all -> 0x0089, blocks: (B:7:0x0021, B:31:0x0086, B:28:0x0070), top: B:55:0x0019 }] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r0 == r4) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objU3;
        TasteProfileOutcome tasteProfileOutcome;
        Object objH;
        e0 e0Var = this.f46357c;
        DoDigitalMenuViewModel$curationCache$1 doDigitalMenuViewModel$curationCache$1 = e0Var.T;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46356a;
        boolean z = this.f46358d;
        List list = null;
        List list2 = this.f46360f;
        String str = this.f46359e;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.b = d0Var;
                this.f46356a = 1;
                if (kotlinx.coroutines.n.l(250L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else if (i2 == 2) {
                kotlin.l.b(obj);
                objU3 = obj;
                tasteProfileOutcome = (TasteProfileOutcome) objU3;
                if (tasteProfileOutcome != TasteProfileOutcome.USABLE) {
                    if (z) {
                        doDigitalMenuViewModel$curationCache$1.put(str, list2);
                        e0Var.e5(list2, false);
                    } else {
                        e0Var.e5(EmptyList.f87280a, false);
                        if (tasteProfileOutcome == TasteProfileOutcome.PENDING) {
                            e0.R3(e0Var, str);
                        }
                    }
                    return Unit.f87273a;
                }
                DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1 doDigitalMenuViewModel$runOnDeviceCuration$1$picks$1 = new DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1(e0Var, this.f46361g, this.f46362h, null);
                this.b = d0Var;
                this.f46356a = 3;
                objH = kotlinx.coroutines.f0.h(20000L, doDigitalMenuViewModel$runOnDeviceCuration$1$picks$1, this);
            } else {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                objH = obj;
            }
            list = (List) objH;
            if (!kotlinx.coroutines.n.u(d0Var)) {
                return Unit.f87273a;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
            List list3 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((in.swiggy.android.ondevicellm.food.a) it.next()).f61119a.f61130a);
            }
            List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
            if (!listE0.isEmpty()) {
                doDigitalMenuViewModel$curationCache$1.put(str, listE0);
                e0Var.P.remove(str);
                e0Var.e5(listE0, false);
                return Unit.f87273a;
            }
            if (z) {
                doDigitalMenuViewModel$curationCache$1.put(str, list2);
                e0Var.e5(list2, false);
                return Unit.f87273a;
            }
            e0Var.e5(EmptyList.f87280a, false);
            e0.R3(e0Var, str);
            return Unit.f87273a;
            this.b = d0Var;
            this.f46356a = 2;
            objU3 = e0.U3(e0Var, this);
            if (objU3 != coroutineSingletons) {
                tasteProfileOutcome = (TasteProfileOutcome) objU3;
                if (tasteProfileOutcome != TasteProfileOutcome.USABLE) {
                    if (z) {
                        e0Var.e5(EmptyList.f87280a, false);
                        if (tasteProfileOutcome == TasteProfileOutcome.PENDING) {
                            e0.R3(e0Var, str);
                        }
                    } else {
                        doDigitalMenuViewModel$curationCache$1.put(str, list2);
                        e0Var.e5(list2, false);
                    }
                    return Unit.f87273a;
                }
                DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1 doDigitalMenuViewModel$runOnDeviceCuration$1$picks$2 = new DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1(e0Var, this.f46361g, this.f46362h, null);
                this.b = d0Var;
                this.f46356a = 3;
                objH = kotlinx.coroutines.f0.h(20000L, doDigitalMenuViewModel$runOnDeviceCuration$1$picks$2, this);
            }
            return coroutineSingletons;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable unused) {
        }
    }
}
