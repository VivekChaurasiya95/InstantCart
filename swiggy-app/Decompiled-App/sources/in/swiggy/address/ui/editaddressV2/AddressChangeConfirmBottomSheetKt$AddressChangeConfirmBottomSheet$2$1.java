package in.swiggy.address.ui.editaddressV2;

import androidx.compose.runtime.q2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.ui.editaddressV2.AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1", f = "AddressChangeConfirmBottomSheet.kt", l = {117}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28867a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f28868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f28869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1(Function0 function0, q2 q2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f28868c = function0;
        this.f28869d = q2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1(this.f28868c, this.f28869d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0039 -> B:14:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.b
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Lf
            int r1 = r5.f28867a
            kotlin.l.b(r6)
            goto L3c
        Lf:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L16:
            kotlin.l.b(r6)
            r1 = r2
        L1a:
            r6 = 101(0x65, float:1.42E-43)
            if (r1 >= r6) goto L3e
            float r6 = (float) r1
            r3 = 1120403456(0x42c80000, float:100.0)
            float r6 = r6 / r3
            androidx.compose.runtime.q2 r3 = r5.f28869d
            r3.j(r6)
            kotlin.time.e r6 = kotlin.time.f.b
            r6 = 15
            kotlin.time.DurationUnit r3 = kotlin.time.DurationUnit.MILLISECONDS
            long r3 = com.google.android.play.core.appupdate.b.J0(r6, r3)
            r5.f28867a = r1
            r5.b = r2
            java.lang.Object r6 = kotlinx.coroutines.n.m(r3, r5)
            if (r6 != r0) goto L3c
            return r0
        L3c:
            int r1 = r1 + r2
            goto L1a
        L3e:
            kotlin.jvm.functions.Function0 r5 = r5.f28868c
            r5.invoke()
            kotlin.Unit r5 = kotlin.Unit.f87273a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.address.ui.editaddressV2.AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
