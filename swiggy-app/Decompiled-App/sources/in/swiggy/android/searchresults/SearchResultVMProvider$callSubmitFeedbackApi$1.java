package in.swiggy.android.searchresults;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$callSubmitFeedbackApi$1", f = "SearchResultVMProvider.kt", l = {4496, 4497}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$callSubmitFeedbackApi$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63891a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f63892c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$callSubmitFeedbackApi$1(o0 o0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63892c = o0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchResultVMProvider$callSubmitFeedbackApi$1 searchResultVMProvider$callSubmitFeedbackApi$1 = new SearchResultVMProvider$callSubmitFeedbackApi$1(this.f63892c, dVar);
        searchResultVMProvider$callSubmitFeedbackApi$1.b = obj;
        return searchResultVMProvider$callSubmitFeedbackApi$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$callSubmitFeedbackApi$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (r13 == r1) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63891a;
        o0 o0Var = this.f63892c;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        kotlinx.coroutines.j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new SearchResultVMProvider$callSubmitFeedbackApi$1$responseAsync$1(o0Var, null), 3);
        this.b = null;
        this.f63891a = 1;
        obj = j0VarE.w(this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        this.b = null;
        this.f63891a = 2;
        ArrayList arrayList = new ArrayList();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            Triple tripleD5 = o0Var.d5((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c(), o0Var.C4(), arrayList, o0Var.F2, null, false);
            objD = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new SearchResultVMProvider$handleSubmitFeedbackResponse$2(o0Var, new in.swiggy.android.searchkit.h(arrayList, (in.swiggy.android.tejas.feature.listing.facets.model.b) tripleD5.f87271a, (in.swiggy.android.tejas.feature.listing.facets.model.b) tripleD5.f87272c, (in.swiggy.android.tejas.feature.listing.navigation.model.d) tripleD5.b), null), this);
            if (objD != coroutineSingletons) {
                objD = Unit.f87273a;
            }
        } else {
            if (fVar instanceof in.swiggy.android.tejas.g) {
                in.swiggy.android.viewmodelfactoryutils.f fVarF = in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.e) o0Var.Q3.getF87262a(), ((in.swiggy.android.tejas.g) fVar).a(), null, null, false, 14);
                fVarF.getClass();
                arrayList.add((in.swiggy.android.searchcommons.error.c) fVarF);
            }
            objD = Unit.f87273a;
        }
    }
}
