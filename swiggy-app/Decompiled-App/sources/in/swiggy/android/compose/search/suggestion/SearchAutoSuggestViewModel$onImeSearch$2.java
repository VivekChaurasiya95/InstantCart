package in.swiggy.android.compose.search.suggestion;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.compose.search.core.z0;
import in.swiggy.android.dagger.v9;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.SearchAutoSuggestViewModel$onImeSearch$2", f = "SearchAutoSuggestViewModel.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchAutoSuggestViewModel$onImeSearch$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37529a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f37530c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAutoSuggestViewModel$onImeSearch$2(k kVar, j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f37530c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchAutoSuggestViewModel$onImeSearch$2(this.b, this.f37530c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchAutoSuggestViewModel$onImeSearch$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z0 z0Var;
        Object failure;
        j jVar = this.f37530c;
        String str = jVar.f37577a;
        long j2 = jVar.b;
        String str2 = jVar.f37578c;
        k kVar = this.b;
        u uVar = kVar.u;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37529a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            SearchAutoSuggestViewModel$onImeSearch$2$completed$1 searchAutoSuggestViewModel$onImeSearch$2$completed$1 = new SearchAutoSuggestViewModel$onImeSearch$2$completed$1(kVar, jVar, null);
            this.f37529a = 1;
            obj = f0.h(5000L, searchAutoSuggestViewModel$onImeSearch$2$completed$1, this);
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
        r rVar = (r) obj;
        if (kVar.p != jVar) {
            return Unit.f87273a;
        }
        kVar.p = null;
        q0 q0Var = kVar.q;
        Boolean bool = Boolean.FALSE;
        q0Var.getClass();
        q0Var.l(null, bool);
        kVar.U3(jVar, false);
        p0 p0Var = kVar.f37585h;
        if (rVar != null) {
            if (Intrinsics.e(p0Var != null ? p0Var.f36132h : null, str2)) {
                z0 z0Var2 = p0Var.f36126a;
                if (z0Var2.f36161g == j2 && Intrinsics.e(z0Var2.b, str) && kVar.W3()) {
                    v9 v9Var = kVar.f37583f;
                    try {
                        kotlin.k kVar2 = Result.b;
                        failure = v9Var.a();
                    } catch (Throwable th) {
                        kotlin.k kVar3 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object zVar = new z(false, false, false);
                    if (failure instanceof Result.Failure) {
                        failure = zVar;
                    }
                    z zVar2 = (z) failure;
                    if (zVar2.f37618c && uVar.y) {
                        kVar.V3(p0Var, true);
                    } else if (!zVar2.b || !uVar.q()) {
                        kVar.V3(p0Var, false);
                    }
                } else if (kVar.W3()) {
                    if (Intrinsics.e(p0Var != null ? p0Var.f36132h : null, str2)) {
                        z0Var = p0Var.f36126a;
                        if (z0Var.f36161g == j2) {
                            kVar.V3(p0Var, false);
                        }
                    }
                }
            } else if (kVar.W3()) {
                if (Intrinsics.e(p0Var != null ? p0Var.f36132h : null, str2)) {
                    z0Var = p0Var.f36126a;
                    if (z0Var.f36161g == j2) {
                        kVar.V3(p0Var, false);
                    }
                }
            }
        } else if (kVar.W3()) {
            if (Intrinsics.e(p0Var != null ? p0Var.f36132h : null, str2)) {
                z0Var = p0Var.f36126a;
                if (z0Var.f36161g == j2 && Intrinsics.e(z0Var.b, str)) {
                    kVar.V3(p0Var, false);
                }
            }
        }
        return Unit.f87273a;
    }
}
