package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$performQuickActionSubmission$1", f = "DoDigitalMenuViewModel.kt", l = {1162, 1169}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$performQuickActionSubmission$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46349a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f46351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f46352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f46353f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$performQuickActionSubmission$1(e0 e0Var, int i2, String str, String str2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f46350c = i2;
        this.f46351d = str;
        this.f46352e = str2;
        this.f46353f = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$performQuickActionSubmission$1(this.b, this.f46350c, this.f46351d, this.f46352e, this.f46353f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$performQuickActionSubmission$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r15.collect(r2, r14) == r5) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str = this.f46353f;
        String str2 = this.f46352e;
        int i2 = this.f46350c;
        e0 e0Var = this.b;
        MutableLiveData mutableLiveData = e0Var.Q2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f46349a;
        in.swiggy.android.dodigitalmenu.model.k kVar = in.swiggy.android.dodigitalmenu.model.k.f45982a;
        int i4 = 1;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                mutableLiveData.postValue(new in.swiggy.android.dodigitalmenu.model.j(i2, this.f46351d));
                this.f46349a = 1;
                if (kotlinx.coroutines.n.l(((long) i2) * 1000, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            mutableLiveData.postValue(kVar);
            return Unit.f87273a;
            in.swiggy.android.dodigitalmenu.usecase.c cVarA = e0Var.f46396f.a(e0Var.n2, e0Var.o2, str2, str);
            c0 c0Var = new c0(e0Var, str2, str, i4);
            this.f46349a = 2;
        } catch (CancellationException e2) {
            mutableLiveData.postValue(kVar);
            throw e2;
        }
    }
}
