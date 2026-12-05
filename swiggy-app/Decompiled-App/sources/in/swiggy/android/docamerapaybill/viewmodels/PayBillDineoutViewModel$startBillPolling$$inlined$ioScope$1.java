package in.swiggy.android.docamerapaybill.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillPollingConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.viewmodels.PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1", f = "PayBillDineoutViewModel.kt", l = {159, 161, 167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45425a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f45426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f45427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f45428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f45429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ GenerateBillPollingConfig f45430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d0 f45431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f45433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f45434k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1(kotlin.coroutines.d dVar, long j2, int i2, e eVar, String str, GenerateBillPollingConfig generateBillPollingConfig) {
        super(2, dVar);
        this.f45426c = j2;
        this.f45427d = i2;
        this.f45428e = eVar;
        this.f45429f = str;
        this.f45430g = generateBillPollingConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1 payBillDineoutViewModel$startBillPolling$$inlined$ioScope$1 = new PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1(dVar, this.f45426c, this.f45427d, this.f45428e, this.f45429f, this.f45430g);
        payBillDineoutViewModel$startBillPolling$$inlined$ioScope$1.b = obj;
        return payBillDineoutViewModel$startBillPolling$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PayBillDineoutViewModel$startBillPolling$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
    
        if (r0 == r6) goto L30;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00bf -> B:8:0x0026). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i2;
        long exponentialBackoffFactor;
        int i3;
        int i4;
        d0 d0Var;
        int i5;
        long j2;
        Object objA;
        Object objD;
        int i6;
        long j3;
        d0 d0Var2;
        u1 u1Var;
        d0 d0Var3 = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = this.f45425a;
        e eVar = this.f45428e;
        if (i7 == 0) {
            l.b(obj);
            i2 = 0;
            exponentialBackoffFactor = this.f45426c;
            i3 = 0;
            if (!n.u(d0Var3) && i2 < this.f45427d) {
                this.b = null;
                this.f45431h = d0Var3;
                this.f45432i = i3;
                this.f45434k = exponentialBackoffFactor;
                this.f45433j = i2;
                this.f45425a = 1;
                if (n.l(exponentialBackoffFactor, this) != coroutineSingletons) {
                    i4 = i2;
                    j3 = exponentialBackoffFactor;
                    i6 = i3;
                    if (n.u(d0Var3)) {
                        in.swiggy.android.docamerapaybill.repository.d dVar = eVar.f45447e;
                        String str = eVar.F;
                        String str2 = eVar.G;
                        this.b = null;
                        this.f45431h = d0Var3;
                        this.f45432i = i6;
                        this.f45434k = j3;
                        this.f45433j = i4;
                        this.f45425a = 2;
                        d0Var2 = d0Var3;
                        objA = dVar.a(this.f45429f, str, str2, false, this);
                        if (objA != coroutineSingletons) {
                            j2 = j3;
                            i5 = i6;
                            d0Var = d0Var2;
                            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                            kotlinx.coroutines.android.d dVar2 = m.f88127a;
                            PayBillDineoutViewModel$startBillPolling$1$terminal$1 payBillDineoutViewModel$startBillPolling$1$terminal$1 = new PayBillDineoutViewModel$startBillPolling$1$terminal$1((in.swiggy.android.docamerapaybill.repository.c) objA, eVar, null);
                            this.b = null;
                            this.f45431h = d0Var;
                            this.f45432i = i5;
                            this.f45434k = j2;
                            this.f45433j = i4;
                            this.f45425a = 3;
                            objD = n.D(dVar2, payBillDineoutViewModel$startBillPolling$1$terminal$1, this);
                        }
                    }
                }
                return coroutineSingletons;
            }
            u1Var = eVar.x1;
            if (u1Var != null) {
                p.c(u1Var);
            }
            n.w(ViewModelKt.getViewModelScope(eVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1(null, eVar), 2);
            return Unit.f87273a;
        }
        if (i7 == 1) {
            int i8 = this.f45433j;
            long j4 = this.f45434k;
            int i9 = this.f45432i;
            d0 d0Var4 = this.f45431h;
            l.b(obj);
            i4 = i8;
            j3 = j4;
            i6 = i9;
            d0Var3 = d0Var4;
            if (n.u(d0Var3)) {
                in.swiggy.android.docamerapaybill.repository.d dVar3 = eVar.f45447e;
                String str3 = eVar.F;
                String str4 = eVar.G;
                this.b = null;
                this.f45431h = d0Var3;
                this.f45432i = i6;
                this.f45434k = j3;
                this.f45433j = i4;
                this.f45425a = 2;
                d0Var2 = d0Var3;
                objA = dVar3.a(this.f45429f, str3, str4, false, this);
                if (objA != coroutineSingletons) {
                    j2 = j3;
                    i5 = i6;
                    d0Var = d0Var2;
                    kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar4 = m.f88127a;
                    PayBillDineoutViewModel$startBillPolling$1$terminal$1 payBillDineoutViewModel$startBillPolling$1$terminal$2 = new PayBillDineoutViewModel$startBillPolling$1$terminal$1((in.swiggy.android.docamerapaybill.repository.c) objA, eVar, null);
                    this.b = null;
                    this.f45431h = d0Var;
                    this.f45432i = i5;
                    this.f45434k = j2;
                    this.f45433j = i4;
                    this.f45425a = 3;
                    objD = n.D(dVar4, payBillDineoutViewModel$startBillPolling$1$terminal$2, this);
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i7 == 2) {
            int i10 = this.f45433j;
            j2 = this.f45434k;
            i5 = this.f45432i;
            d0Var = this.f45431h;
            l.b(obj);
            i4 = i10;
            objA = obj;
            kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
            kotlinx.coroutines.android.d dVar5 = m.f88127a;
            PayBillDineoutViewModel$startBillPolling$1$terminal$1 payBillDineoutViewModel$startBillPolling$1$terminal$3 = new PayBillDineoutViewModel$startBillPolling$1$terminal$1((in.swiggy.android.docamerapaybill.repository.c) objA, eVar, null);
            this.b = null;
            this.f45431h = d0Var;
            this.f45432i = i5;
            this.f45434k = j2;
            this.f45433j = i4;
            this.f45425a = 3;
            objD = n.D(dVar5, payBillDineoutViewModel$startBillPolling$1$terminal$3, this);
        } else {
            if (i7 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i11 = this.f45433j;
            j2 = this.f45434k;
            i5 = this.f45432i;
            d0Var = this.f45431h;
            l.b(obj);
            i4 = i11;
            objD = obj;
        }
        long j5 = j2;
        int i12 = i5;
        exponentialBackoffFactor = j5;
        if (((Boolean) objD).booleanValue()) {
            u1 u1Var2 = eVar.x1;
            if (u1Var2 != null) {
                p.c(u1Var2);
            }
        } else {
            int i13 = i4 + 1;
            GenerateBillPollingConfig generateBillPollingConfig = this.f45430g;
            if (generateBillPollingConfig != null && generateBillPollingConfig.getExponentialBackoff() && generateBillPollingConfig.getExponentialBackoffFactor() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                exponentialBackoffFactor = (long) (generateBillPollingConfig.getExponentialBackoffFactor() * exponentialBackoffFactor);
            }
            i2 = i13;
            d0Var3 = d0Var;
            i3 = i12;
            if (!n.u(d0Var3)) {
            }
            u1Var = eVar.x1;
            if (u1Var != null) {
                p.c(u1Var);
            }
            n.w(ViewModelKt.getViewModelScope(eVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PayBillDineoutViewModel$startBillPolling$lambda$2$$inlined$uiScope$1(null, eVar), 2);
        }
        return Unit.f87273a;
    }
}
