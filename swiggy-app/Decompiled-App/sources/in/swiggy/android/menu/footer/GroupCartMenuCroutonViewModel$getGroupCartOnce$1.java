package in.swiggy.android.menu.footer;

import defpackage.e;
import in.swiggy.android.repositories.saveablecontexts.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$getGroupCartOnce$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$getGroupCartOnce$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55758a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {168}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55759a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, d dVar) {
            super(2, dVar);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f55759a;
            if (i2 == 0) {
                l.b(obj);
                b bVar = this.b;
                String str = bVar.f55792e.f84377f;
                if (str != null) {
                    String strT = ((f) bVar.f55800m).t();
                    strT.getClass();
                    g gVarB = bVar.f55795h.b(new in.swiggy.grouporder.data.models.a(str, strT));
                    GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1 groupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1 = new GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1(bVar, null);
                    this.f55759a = 1;
                    if (i.h(gVarB, groupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$getGroupCartOnce$1(b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$getGroupCartOnce$1 groupCartMenuCroutonViewModel$getGroupCartOnce$1 = new GroupCartMenuCroutonViewModel$getGroupCartOnce$1(this.b, dVar);
        groupCartMenuCroutonViewModel$getGroupCartOnce$1.f55758a = obj;
        return groupCartMenuCroutonViewModel$getGroupCartOnce$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$getGroupCartOnce$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f55758a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        b bVar = this.b;
        bVar.w = n.w(d0Var, null, null, new AnonymousClass1(bVar, null), 3);
        return Unit.f87273a;
    }
}
