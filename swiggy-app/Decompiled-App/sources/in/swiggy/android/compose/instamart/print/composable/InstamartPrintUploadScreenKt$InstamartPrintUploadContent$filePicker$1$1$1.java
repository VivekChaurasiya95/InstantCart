package in.swiggy.android.compose.instamart.print.composable;

import android.content.Context;
import android.content.Intent;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1", f = "InstamartPrintUploadScreen.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33511a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f33512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f33513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1(y yVar, Context context, Intent intent, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f33512c = context;
        this.f33513d = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1(this.b, this.f33512c, this.f33513d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33511a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
            InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1 instamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1 = new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1(this.f33512c, this.f33513d, null);
            this.f33511a = 1;
            obj = kotlinx.coroutines.n.D(zVarR0, instamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        List list = (List) obj;
        boolean zIsEmpty = list.isEmpty();
        y yVar = this.b;
        if (zIsEmpty) {
            yVar.d4();
        } else {
            yVar.e4(list);
        }
        return Unit.f87273a;
    }
}
