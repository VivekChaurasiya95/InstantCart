package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", l = {571}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class TextFieldSelectionManager$maybeSuggestSelection$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5103a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.a1 f5106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f5107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.r f5108g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$maybeSuggestSelection$1(m mVar, String str, long j2, androidx.compose.ui.text.a1 a1Var, p0 p0Var, androidx.compose.ui.text.input.r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mVar;
        this.f5104c = str;
        this.f5105d = j2;
        this.f5106e = a1Var;
        this.f5107f = p0Var;
        this.f5108g = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TextFieldSelectionManager$maybeSuggestSelection$1(this.b, this.f5104c, this.f5105d, this.f5106e, this.f5107f, this.f5108g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionManager$maybeSuggestSelection$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5103a;
        String str = this.f5104c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f5103a = 1;
            p pVar = (p) this.b;
            pVar.getClass();
            if (str.length() == 0) {
                obj = null;
            } else {
                long j2 = this.f5105d;
                if (androidx.compose.ui.text.a1.c(j2)) {
                    obj = null;
                } else {
                    obj = kotlinx.coroutines.n.D(pVar.f5186a, new PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2(pVar, new PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(j2, pVar, str, null), null), this);
                }
            }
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
        androidx.compose.ui.text.a1 a1Var = (androidx.compose.ui.text.a1) obj;
        if (a1Var == null) {
            return Unit.f87273a;
        }
        long j3 = a1Var.f8309a;
        androidx.compose.ui.text.input.r rVar = this.f5108g;
        long jE = com.facebook.appevents.j.e(rVar.a((int) (j3 >> 32)), rVar.a((int) (j3 & 4294967295L)));
        if (!androidx.compose.ui.text.a1.a(jE, this.f5106e)) {
            p0 p0Var = this.f5107f;
            if (Intrinsics.e(p0Var.o().f8540a.b, str) && rVar == p0Var.b) {
                p0Var.f5194c.invoke(p0.e(p0Var.o().f8540a, jE));
                p0Var.v = new androidx.compose.ui.text.a1(jE);
            }
        }
        return Unit.f87273a;
    }
}
