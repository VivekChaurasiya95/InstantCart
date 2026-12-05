package in.swiggy.android.dovoucher.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.BaseVoucherCardViewModel$handleIncrementClick$1", f = "BaseVoucherCardViewModel.kt", l = {58, SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseVoucherCardViewModel$handleIncrementClick$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47487a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DealInformation f47488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47489d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVoucherCardViewModel$handleIncrementClick$1(b bVar, DealInformation dealInformation, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f47488c = dealInformation;
        this.f47489d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BaseVoucherCardViewModel$handleIncrementClick$1(this.b, this.f47488c, this.f47489d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseVoucherCardViewModel$handleIncrementClick$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        if (r13 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        BaseVoucherCardViewModel$handleIncrementClick$1 baseVoucherCardViewModel$handleIncrementClick$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47487a;
        b bVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.dovoucher.usecase.d dVarK0 = bVar.K0();
            this.f47487a = 1;
            obj = dVarK0.d(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            baseVoucherCardViewModel$handleIncrementClick$1 = this;
        }
        ((Boolean) obj).getClass();
        bVar.f47520k.f(bVar.f47516g.b);
        String str = baseVoucherCardViewModel$handleIncrementClick$1.f47489d;
        if (str != null && str.length() != 0 && bVar.f47521l) {
            bVar.M0(str);
        }
        return Unit.f87273a;
        if (((Number) obj).intValue() == 0) {
            bVar.f47521l = true;
        }
        in.swiggy.android.dovoucher.usecase.d dVarK1 = bVar.K0();
        ObservableInt observableInt = bVar.f47516g;
        SkuData skuData = bVar.f47511a;
        DealInformation dealInformation = this.f47488c;
        a aVar = new a(bVar, dealInformation, 0);
        a aVar2 = new a(bVar, dealInformation, 1);
        this.f47487a = 2;
        baseVoucherCardViewModel$handleIncrementClick$1 = this;
        obj = dVarK1.f(observableInt, skuData, dealInformation, aVar, aVar2, baseVoucherCardViewModel$handleIncrementClick$1);
    }
}
