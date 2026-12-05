package in.swiggy.android.dodigitalmenu.curation;

import android.os.Build;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.t;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.TasteProfileUseCase$ensureProfileStarted$1", f = "TasteProfileUseCase.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, 77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TasteProfileUseCase$ensureProfileStarted$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f45856a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f45857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f45858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f45859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f45862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f45863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f45864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t f45865k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileUseCase$ensureProfileStarted$1(r rVar, String str, t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45863i = rVar;
        this.f45864j = str;
        this.f45865k = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TasteProfileUseCase$ensureProfileStarted$1 tasteProfileUseCase$ensureProfileStarted$1 = new TasteProfileUseCase$ensureProfileStarted$1(this.f45863i, this.f45864j, this.f45865k, dVar);
        tasteProfileUseCase$ensureProfileStarted$1.f45862h = obj;
        return tasteProfileUseCase$ensureProfileStarted$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TasteProfileUseCase$ensureProfileStarted$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0108  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        Object failure2;
        Unit unit;
        t tVar;
        Throwable thA;
        Throwable thA2;
        r rVar;
        String str;
        int i2;
        t tVar2;
        r rVar2;
        String str2;
        d0 d0Var = (d0) this.f45862h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f45861g;
        try {
            try {
                try {
                    if (i3 == 0) {
                        kotlin.l.b(obj);
                        in.swiggy.android.ondevicellm.food.g gVarB = this.f45863i.f45889d.b(this.f45864j);
                        rVar = this.f45863i;
                        str = this.f45864j;
                        if (gVarB == null) {
                            t tVar3 = this.f45865k;
                            kotlin.k kVar = Result.b;
                            this.f45862h = d0Var;
                            this.f45856a = rVar;
                            this.b = str;
                            this.f45857c = tVar3;
                            i2 = 0;
                            this.f45860f = 0;
                            this.f45861g = 1;
                            Object objK = kotlinx.coroutines.n.k(new TasteProfileUseCase$fetchCombinedOrderHistory$2(rVar, null), this);
                            if (objK != coroutineSingletons) {
                                tVar2 = tVar3;
                                obj = objK;
                            }
                            return coroutineSingletons;
                        }
                        in.swiggy.android.ondevicellm.food.i iVar = rVar.f45888c;
                        iVar.getClass();
                        iVar.b = str;
                        iVar.f61147a = gVarB;
                        unit = Unit.f87273a;
                        if (kotlinx.coroutines.n.u(d0Var)) {
                            this.f45863i.f45894i = this.f45864j;
                        }
                        tVar = this.f45865k;
                        tVar.W(unit);
                        return unit;
                    }
                    if (i3 == 1) {
                        int i4 = this.f45860f;
                        tVar2 = this.f45857c;
                        str = this.b;
                        r rVar3 = this.f45856a;
                        kotlin.l.b(obj);
                        i2 = i4;
                        rVar = rVar3;
                    } else {
                        if (i3 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        rVar2 = this.f45859e;
                        str2 = this.f45858d;
                        kotlin.l.b(obj);
                    }
                    r.b(rVar2, str2, (in.swiggy.android.ondevicellm.food.g) obj);
                    failure2 = Unit.f87273a;
                    kotlin.k kVar2 = Result.b;
                    thA2 = Result.a(failure2);
                    if (thA2 != null && (thA2 instanceof CancellationException)) {
                        throw thA2;
                    }
                    failure = Unit.f87273a;
                    kotlin.k kVar3 = Result.b;
                    thA = Result.a(failure);
                    if (thA != null && (thA instanceof CancellationException)) {
                        throw thA;
                    }
                    if (kotlinx.coroutines.n.u(d0Var)) {
                        this.f45863i.f45894i = this.f45864j;
                    }
                    tVar = this.f45865k;
                    unit = Unit.f87273a;
                    tVar.W(unit);
                    return unit;
                    List list = (List) obj;
                    if (!list.isEmpty()) {
                        in.swiggy.android.ondevicellm.food.h hVar = in.swiggy.android.ondevicellm.food.h.f61145a;
                        in.swiggy.android.ondevicellm.food.g gVarB2 = in.swiggy.android.ondevicellm.food.h.b(list);
                        r.b(rVar, str, gVarB2);
                        tVar2.W(Unit.f87273a);
                        if (Build.VERSION.SDK_INT >= 26) {
                            kotlin.k kVar4 = Result.b;
                            this.f45862h = d0Var;
                            this.f45856a = null;
                            this.b = null;
                            this.f45857c = null;
                            this.f45858d = str;
                            this.f45859e = rVar;
                            this.f45860f = i2;
                            this.f45861g = 2;
                            obj = r.a(rVar, gVarB2, this);
                            if (obj != coroutineSingletons) {
                                rVar2 = rVar;
                                str2 = str;
                                r.b(rVar2, str2, (in.swiggy.android.ondevicellm.food.g) obj);
                                failure2 = Unit.f87273a;
                                kotlin.k kVar5 = Result.b;
                                thA2 = Result.a(failure2);
                                if (thA2 != null) {
                                    throw thA2;
                                }
                            }
                            return coroutineSingletons;
                        }
                    }
                } catch (Throwable th) {
                    if (kotlinx.coroutines.n.u(d0Var)) {
                        this.f45863i.f45894i = this.f45864j;
                    }
                    this.f45865k.W(Unit.f87273a);
                    throw th;
                }
            } catch (Throwable th2) {
                kotlin.k kVar6 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            failure = Unit.f87273a;
            kotlin.k kVar7 = Result.b;
        } catch (Throwable th3) {
            kotlin.k kVar8 = Result.b;
            failure = new Result.Failure(th3);
        }
        thA = Result.a(failure);
        if (thA != null) {
            throw thA;
        }
        if (kotlinx.coroutines.n.u(d0Var)) {
            this.f45863i.f45894i = this.f45864j;
        }
        tVar = this.f45865k;
        unit = Unit.f87273a;
        tVar.W(unit);
        return unit;
    }
}
