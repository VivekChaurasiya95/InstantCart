package in.swiggy.android.tejas.print.repository;

import defpackage.e;
import defpackage.w;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.print.repository.PrintRepositoryImpl$validateDocument$1", f = "PrintRepositoryImpl.kt", l = {53}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/print/data/e;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class PrintRepositoryImpl$validateDocument$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ Exception $e;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintRepositoryImpl$validateDocument$1(Exception exc, d dVar) {
        super(2, dVar);
        this.$e = exc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        PrintRepositoryImpl$validateDocument$1 printRepositoryImpl$validateDocument$1 = new PrintRepositoryImpl$validateDocument$1(this.$e, dVar);
        printRepositoryImpl$validateDocument$1.L$0 = obj;
        return printRepositoryImpl$validateDocument$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintRepositoryImpl$validateDocument$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            g gVarA = f.a.a(f.Companion, new r(1, w.k("Validation failed: ", this.$e.getMessage()), null), null, null, 30);
            this.L$0 = null;
            this.label = 1;
            if (hVar.emit(gVarA, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
