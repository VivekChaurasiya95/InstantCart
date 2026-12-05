package in.swiggy.android.dovoucher.viewmodels;

import androidx.camera.camera2.internal.f2;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1", f = "VoucherDetailCardViewModel.kt", l = {159, 163}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47494a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f47495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f47496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f47497e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1(kotlin.coroutines.d dVar, String str, p pVar, String str2) {
        super(2, dVar);
        this.f47495c = str;
        this.f47496d = pVar;
        this.f47497e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1 voucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1 = new VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1(dVar, this.f47495c, this.f47496d, this.f47497e);
        voucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1.b = obj;
        return voucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherDetailCardViewModel$fetchVoucherDetail$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
    
        if (r15 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ca, code lost:
    
        if (r15 == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47494a;
        p pVar = this.f47496d;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = this.f47495c;
            boolean zE = Intrinsics.e(str, "DINECASH_DEAL_DETAIL");
            String str2 = this.f47497e;
            if (zE) {
                f2 f2Var = pVar.f47550e;
                f2Var.getClass();
                str2.getClass();
                boolean zG = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f2Var.b)).g();
                in.swiggy.android.dovoucher.api.a aVar = (in.swiggy.android.dovoucher.api.a) f2Var.f1067a;
                kotlinx.coroutines.flow.n nVarD = r.d(r.INSTANCE, zG ? aVar.b(str2) : aVar.a(str2), (in.swiggy.android.tejas.api.c) f2Var.f1069d, (in.swiggy.android.donetwork.transformers.c) f2Var.f1068c, (in.swiggy.android.donetwork.transformers.a) f2Var.f1070e, (in.swiggy.android.dodigitalmenu.transformers.c) f2Var.f1071f, null, 66);
                this.b = null;
                this.f47494a = 1;
                obj = kotlinx.coroutines.flow.i.k(nVarD, this);
            } else {
                f2 f2Var2 = pVar.f47549d;
                f2Var2.getClass();
                str2.getClass();
                str.getClass();
                boolean zG2 = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f2Var2.b)).g();
                in.swiggy.android.dovoucher.api.b bVar = (in.swiggy.android.dovoucher.api.b) f2Var2.f1067a;
                kotlinx.coroutines.flow.n nVarD2 = r.d(r.INSTANCE, zG2 ? bVar.a(str2, str2, str) : bVar.b(str2, str2, str), (in.swiggy.android.tejas.api.c) f2Var2.f1069d, (in.swiggy.android.donetwork.transformers.c) f2Var2.f1068c, (in.swiggy.android.donetwork.transformers.a) f2Var2.f1070e, (in.swiggy.android.dodigitalmenu.transformers.c) f2Var2.f1071f, null, 66);
                this.b = null;
                this.f47494a = 2;
                obj = kotlinx.coroutines.flow.i.k(nVarD2, this);
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            fVar = (in.swiggy.android.tejas.f) obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            fVar = (in.swiggy.android.tejas.f) obj;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new VoucherDetailCardViewModel$fetchVoucherDetail$lambda$0$$inlined$uiScope$1(null, pVar, fVar), 2);
        return Unit.f87273a;
    }
}
