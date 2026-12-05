package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import in.swiggy.android.compose.search.core.l0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchResultContentKt$SearchResultBackToTop$1$1$1", f = "SearchResultContent.kt", l = {670, 676, 682}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultContentKt$SearchResultBackToTop$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37238a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f37239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.b0 f37240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f37241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f37242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultContentKt$SearchResultBackToTop$1$1$1(Function0 function0, androidx.compose.foundation.lazy.d0 d0Var, in.swiggy.android.compose.search.result.b0 b0Var, f fVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = function0;
        this.f37239c = d0Var;
        this.f37240d = b0Var;
        this.f37241e = fVar;
        this.f37242f = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultContentKt$SearchResultBackToTop$1$1$1(this.b, this.f37239c, this.f37240d, this.f37241e, this.f37242f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultContentKt$SearchResultBackToTop$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c1, code lost:
    
        if (r17.f37241e.b(r17) == r1) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37238a;
        androidx.compose.foundation.lazy.d0 d0Var = this.f37239c;
        in.swiggy.android.compose.search.result.b0 b0Var = this.f37240d;
        h1 h1Var = this.f37242f;
        Function0 function0 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f37238a = 1;
            if (androidx.compose.foundation.gestures.d0.k(d0Var, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else if (i2 == 2) {
            kotlin.l.b(obj);
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            androidx.compose.runtime.x xVar = v.f37435a;
            ((Function1) h1Var.getValue()).invoke(new in.swiggy.android.compose.search.core.e0(this.f37240d, 0, 0, null, 0, true));
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f37238a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        androidx.compose.runtime.x xVar2 = v.f37435a;
        ((Function1) h1Var.getValue()).invoke(new l0(b0Var));
        return Unit.f87273a;
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        androidx.compose.runtime.x xVar3 = v.f37435a;
        ((Function1) h1Var.getValue()).invoke(new in.swiggy.android.compose.search.core.h(b0Var));
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        this.f37238a = 2;
        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
        if (d0Var.k(0, 0, this) != coroutineSingletons) {
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            androidx.compose.runtime.x xVar4 = v.f37435a;
            ((Function1) h1Var.getValue()).invoke(new in.swiggy.android.compose.search.core.e0(this.f37240d, 0, 0, null, 0, true));
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f37238a = 3;
        }
        return coroutineSingletons;
    }
}
