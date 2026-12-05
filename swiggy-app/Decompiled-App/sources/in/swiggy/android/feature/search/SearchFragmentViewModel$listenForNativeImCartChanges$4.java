package in.swiggy.android.feature.search;

import androidx.compose.foundation.lazy.layout.r1;
import in.swiggy.android.searchresults.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$listenForNativeImCartChanges$4", f = "SearchFragmentViewModel.kt", l = {1010}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFragmentViewModel$listenForNativeImCartChanges$4 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50145a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.search.SearchFragmentViewModel$listenForNativeImCartChanges$4$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.SearchFragmentViewModel$listenForNativeImCartChanges$4$1", f = "SearchFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "unlocked", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f50146a;
        public final /* synthetic */ v b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(v vVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f50146a = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f50146a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            v vVar = this.b;
            if (vVar.Q != null) {
                e0 e0VarC5 = vVar.c5();
                r1 r1Var = e0VarC5.q2;
                if (e0VarC5.f50240h) {
                    o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(r1Var);
                    if (o0VarY != null) {
                        if (o0VarY.E.a()) {
                            ((in.swiggy.android.searchcommons.g) o0VarY.K.b).c(new androidx.activity.compose.h(o0VarY, z, 4));
                        }
                        dagger.a aVar = o0VarY.l2;
                        if (aVar == null) {
                            Intrinsics.l("maxSaverStateUpdateHandler");
                            throw null;
                        }
                        in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar.get();
                        ArrayList arrayList = o0VarY.f63529j;
                        lVar.getClass();
                        in.swiggy.android.imCart.listeners.l.a(arrayList, z);
                    }
                    in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
                    if (g0VarU != null) {
                        dagger.a aVar2 = g0VarU.C0;
                        if (aVar2 == null) {
                            Intrinsics.l("maxSaverStateUpdateHandler");
                            throw null;
                        }
                        in.swiggy.android.imCart.listeners.l lVar2 = (in.swiggy.android.imCart.listeners.l) aVar2.get();
                        ArrayList arrayList2 = g0VarU.f63529j;
                        lVar2.getClass();
                        in.swiggy.android.imCart.listeners.l.a(arrayList2, z);
                    }
                    in.swiggy.android.searchlanding.y yVarX = in.swiggy.android.widget.list.label.di.a.x(r1Var);
                    if (yVarX != null) {
                        dagger.a aVar3 = yVarX.L;
                        if (aVar3 == null) {
                            Intrinsics.l("maxSaverStateUpdateHandler");
                            throw null;
                        }
                        in.swiggy.android.imCart.listeners.l lVar3 = (in.swiggy.android.imCart.listeners.l) aVar3.get();
                        List listE0 = CollectionsKt.E0(yVarX.f63529j);
                        lVar3.getClass();
                        in.swiggy.android.imCart.listeners.l.a(listE0, z);
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentViewModel$listenForNativeImCartChanges$4(v vVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchFragmentViewModel$listenForNativeImCartChanges$4(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFragmentViewModel$listenForNativeImCartChanges$4) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50145a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v vVar = this.b;
            q0 q0VarH = ((in.swiggy.android.imCart.y) vVar.E.get()).h();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(vVar, null);
            this.f50145a = 1;
            if (kotlinx.coroutines.flow.i.h(q0VarH, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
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
