package in.swiggy.android.nux.loginsignup.ui.username;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import com.facebook.appevents.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.ui.username.NameTextFieldV2Kt$NameTextFieldV2$1$1$1", f = "NameTextFieldV2.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NameTextFieldV2Kt$NameTextFieldV2$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f60852a;
    public final /* synthetic */ h1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NameTextFieldV2Kt$NameTextFieldV2$1$1$1(h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f60852a = h1Var;
        this.b = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NameTextFieldV2Kt$NameTextFieldV2$1$1$1(this.f60852a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NameTextFieldV2Kt$NameTextFieldV2$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        String str = (String) this.b.getValue();
        if (str == null) {
            str = "";
        }
        h1 h1Var = this.f60852a;
        y yVar = (y) h1Var.getValue();
        long j2 = yVar.b;
        int i2 = a1.f8308c;
        h1Var.setValue(y.b(yVar, str, j.e(r.d((int) (j2 >> 32), 0, str.length()), r.d((int) (yVar.b & 4294967295L), 0, str.length())), 4));
        return Unit.f87273a;
    }
}
