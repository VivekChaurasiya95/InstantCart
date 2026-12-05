package in.swiggy.address.v5.ui;

import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.f2;
import androidx.compose.material.g2;
import androidx.compose.material.p1;
import androidx.compose.material.q;
import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.AddressFlowKt$AddressFlow$2$1", f = "AddressFlow.kt", l = {64, 66}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFlowKt$AddressFlow$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28994a;
    public final /* synthetic */ in.swiggy.address.v5.ui.permissionCard.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2 f28995c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFlowKt$AddressFlow$2$1(in.swiggy.address.v5.ui.permissionCard.d dVar, g2 g2Var, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f28995c = g2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressFlowKt$AddressFlow$2$1(this.b, this.f28995c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFlowKt$AddressFlow$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r7 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r1.b(r7) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28994a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            boolean z = this.b instanceof in.swiggy.address.v5.ui.permissionCard.e;
            g2 g2Var = this.f28995c;
            if (z) {
                this.f28994a = 1;
                q qVar = g2Var.f5608a;
                q qVar2 = g2Var.f5608a;
                p1 p1VarD = qVar.d();
                ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Expanded;
                boolean zContainsKey = p1VarD.f5809a.containsKey(modalBottomSheetValue);
                if (f2.f5575a[((ModalBottomSheetValue) ((w2) qVar2.f5861g).getValue()).ordinal()] == 1) {
                    p1 p1VarD2 = qVar2.d();
                    ModalBottomSheetValue modalBottomSheetValue2 = ModalBottomSheetValue.HalfExpanded;
                    if (p1VarD2.f5809a.containsKey(modalBottomSheetValue2)) {
                        modalBottomSheetValue = modalBottomSheetValue2;
                    }
                } else if (!zContainsKey) {
                    modalBottomSheetValue = ModalBottomSheetValue.Hidden;
                }
                Object objA = g2.a(g2Var, modalBottomSheetValue, this);
                if (objA != obj2) {
                    objA = Unit.f87273a;
                }
            } else {
                this.f28994a = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
