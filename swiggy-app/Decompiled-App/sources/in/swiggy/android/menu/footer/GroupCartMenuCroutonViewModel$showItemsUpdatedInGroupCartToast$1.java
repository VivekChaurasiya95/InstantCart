package in.swiggy.android.menu.footer;

import defpackage.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.repositories.saveablecontexts.f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55772a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.grouporder.data.models.b f55773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.grouporder.data.models.b f55774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f55775e;

    /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Pair f55776a;
        public final /* synthetic */ boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f55777c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Pair pair, boolean z, b bVar, d dVar) {
            super(2, dVar);
            this.f55776a = pair;
            this.b = z;
            this.f55777c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f55776a, this.b, this.f55777c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            Pair pair = this.f55776a;
            Object obj2 = pair.b;
            if (com.google.android.play.core.appupdate.b.v0((String) obj2) && this.b) {
                String strJ = ((Boolean) pair.f87263a).booleanValue() ? w.j(obj2, "+ ") : w.j(obj2, "- ");
                b bVar = this.f55777c;
                in.swiggy.grouporder.analytics.a aVar = bVar.f55793f;
                String str = bVar.f55792e.f84376e;
                if (str == null) {
                    str = "";
                }
                aVar.f(str, (String) obj2);
                bVar.f55794g.n(strJ, bVar.f55799l.s(g.dimen_140dp), null, ((Number) bVar.F.getF87262a()).longValue(), true);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1(b bVar, in.swiggy.grouporder.data.models.b bVar2, in.swiggy.grouporder.data.models.b bVar3, boolean z, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f55773c = bVar2;
        this.f55774d = bVar3;
        this.f55775e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1 groupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1 = new GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1(this.b, this.f55773c, this.f55774d, this.f55775e, dVar);
        groupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1.f55772a = obj;
        return groupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f55772a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.b;
        String strT = ((f) bVar.f55800m).t();
        strT.getClass();
        Pair pairH = _COROUTINE.a.h(strT, this.f55773c, this.f55774d);
        e eVar = o0.f88175a;
        n.w(d0Var, m.f88127a, null, new AnonymousClass1(pairH, this.f55775e, bVar, null), 2);
        return Unit.f87273a;
    }
}
