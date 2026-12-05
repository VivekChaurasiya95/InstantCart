package in.swiggy.android.compose.instamart.print.composable;

import android.content.Context;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1", f = "InstamartPrintUploadScreen.kt", l = {82}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33506a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f33507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.compose.r f33508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f33509e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1(List list, y yVar, androidx.activity.compose.r rVar, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f33507c = yVar;
        this.f33508d = rVar;
        this.f33509e = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1(this.b, this.f33507c, this.f33508d, this.f33509e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33506a;
        y yVar = this.f33507c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            List list = this.b;
            if (list.isEmpty()) {
                this.f33508d.a(in.swiggy.android.compose.instamart.print.composable.common.l.e(yVar));
            } else {
                z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
                InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1$selectedFiles$1 instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1$selectedFiles$1 = new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1$selectedFiles$1(this.f33509e, list, null);
                this.f33506a = 1;
                obj = kotlinx.coroutines.n.D(zVarR0, instamartPrintUploadScreenKt$InstamartPrintUploadContent$1$1$selectedFiles$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        List list2 = (List) obj;
        if (list2.isEmpty()) {
            yVar.d4();
        } else {
            yVar.e4(list2);
        }
        return Unit.f87273a;
    }
}
