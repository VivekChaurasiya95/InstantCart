package in.swiggy.android.dls.compose.inputfield.core;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.input.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.inputfield.core.DlsCoreContentFieldKt$DlsCoreContentField$2$2$1$1", f = "DlsCoreContentField.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class DlsCoreContentFieldKt$DlsCoreContentField$2$2$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f44326a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f44327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f44328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCoreContentFieldKt$DlsCoreContentField$2$2$1$1(Function1 function1, y yVar, androidx.compose.ui.focus.r rVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f44326a = function1;
        this.b = yVar;
        this.f44327c = rVar;
        this.f44328d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DlsCoreContentFieldKt$DlsCoreContentField$2$2$1$1(this.f44326a, this.b, this.f44327c, this.f44328d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DlsCoreContentFieldKt$DlsCoreContentField$2$2$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        String str = this.b.f8540a.b;
        int length = str.length();
        this.f44326a.invoke(new y(4, str, com.facebook.appevents.j.e(length, length)));
        if (!((Boolean) this.f44328d.getValue()).booleanValue()) {
            androidx.compose.ui.focus.r.a(this.f44327c);
        }
        return Unit.f87273a;
    }
}
