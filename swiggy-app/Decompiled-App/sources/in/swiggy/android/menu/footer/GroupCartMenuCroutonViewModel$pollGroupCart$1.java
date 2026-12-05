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
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$pollGroupCart$1", f = "GroupCartMenuCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$pollGroupCart$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55764a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f55765c;

    /* JADX INFO: renamed from: in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$pollGroupCart$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$pollGroupCart$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {215, 221}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55766a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f55767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b f55768d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j2, b bVar, d dVar) {
            super(2, dVar);
            this.f55767c = j2;
            this.f55768d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f55767c, this.f55768d, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (kotlinx.coroutines.flow.i.h(r2, r4, r8) == r1) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f55766a;
            if (i2 == 0) {
                l.b(obj);
                this.b = d0Var;
                this.f55766a = 1;
                if (n.l(this.f55767c, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
            b bVar = this.f55768d;
            String str = bVar.f55792e.f84377f;
            if (str != null) {
                String strT = ((f) bVar.f55800m).t();
                strT.getClass();
                g gVarB = bVar.f55795h.b(new in.swiggy.grouporder.data.models.a(str, strT));
                GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1 groupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1 = new GroupCartMenuCroutonViewModel$pollGroupCart$1$1$1$1(bVar, d0Var, null);
                this.b = null;
                this.f55766a = 2;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$pollGroupCart$1(long j2, b bVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f55765c = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$pollGroupCart$1 groupCartMenuCroutonViewModel$pollGroupCart$1 = new GroupCartMenuCroutonViewModel$pollGroupCart$1(this.f55765c, this.b, dVar);
        groupCartMenuCroutonViewModel$pollGroupCart$1.f55764a = obj;
        return groupCartMenuCroutonViewModel$pollGroupCart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$pollGroupCart$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f55764a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        long j2 = this.f55765c;
        b bVar = this.b;
        bVar.y = n.w(d0Var, null, null, new AnonymousClass1(j2, bVar, null), 3);
        return Unit.f87273a;
    }
}
