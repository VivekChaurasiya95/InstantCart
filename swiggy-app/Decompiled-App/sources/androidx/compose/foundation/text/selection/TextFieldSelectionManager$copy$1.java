package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.HandleState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", f = "TextFieldSelectionManager.kt", l = {891}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class TextFieldSelectionManager$copy$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5100a;
    public final /* synthetic */ p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5101c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$copy$1(p0 p0Var, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = p0Var;
        this.f5101c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TextFieldSelectionManager$copy$1(this.b, this.f5101c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionManager$copy$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5100a;
        androidx.compose.ui.text.h hVarL0 = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            p0 p0Var = this.b;
            if (!androidx.compose.ui.text.a1.c(p0Var.o().b)) {
                hVarL0 = com.google.android.play.core.appupdate.b.l0(p0Var.o());
                if (this.f5101c) {
                    int iE = androidx.compose.ui.text.a1.e(p0Var.o().b);
                    p0Var.f5194c.invoke(p0.e(p0Var.o().f8540a, com.facebook.appevents.j.e(iE, iE)));
                    p0Var.r(HandleState.None);
                }
            }
            if (hVarL0 == null) {
                return Unit.f87273a;
            }
            androidx.compose.ui.platform.b1 b1Var = p0Var.f5198g;
            if (b1Var != null) {
                androidx.compose.ui.platform.a1 a1VarG = in.swiggy.android.menupage.fragment.g.G(hVarL0);
                this.f5100a = 1;
                if (((androidx.compose.ui.platform.i) b1Var).a(a1VarG) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
