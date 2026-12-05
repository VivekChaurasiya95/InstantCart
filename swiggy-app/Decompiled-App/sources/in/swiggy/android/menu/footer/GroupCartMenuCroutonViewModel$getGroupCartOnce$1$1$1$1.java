package in.swiggy.android.menu.footer;

import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1", f = "GroupCartMenuCroutonViewModel.kt", l = {171, 174}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55760a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f55761c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1(b bVar, d dVar) {
        super(2, dVar);
        this.f55761c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1 groupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1 = new GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1(this.f55761c, dVar);
        groupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1.b = obj;
        return groupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartMenuCroutonViewModel$getGroupCartOnce$1$1$1$1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (in.swiggy.android.menu.footer.b.R3(r7, r9, r8) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r7.W3(r9, false, r8) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        f fVar = (f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55760a;
        b bVar = this.f55761c;
        if (i2 == 0) {
            l.b(obj);
            if (fVar instanceof g) {
                s sVarA = ((g) fVar).a();
                this.b = null;
                this.f55760a = 1;
            } else if (fVar instanceof h) {
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c();
                this.b = null;
                this.f55760a = 2;
            }
        } else if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            b.S3(bVar, ((Number) bVar.E.getF87262a()).longValue());
            in.swiggy.grouporder.data.models.b bVar2 = bVar.s;
            if ((bVar2 != null ? Intrinsics.e(bVar2.getLockedStatus(), Boolean.TRUE) : false) && bVar.f55792e.f84373a.b) {
                u1 u1Var = bVar.v;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                n.w(ViewModelKt.getViewModelScope(bVar), null, null, new GroupCartMenuCroutonViewModel$checkForCartLockStatusAndUnlock$1(bVar, null), 3);
            }
            q0 q0Var = bVar.C;
            Boolean bool = Boolean.TRUE;
            q0Var.getClass();
            q0Var.l(null, bool);
            b.T3(bVar);
        }
        return Unit.f87273a;
    }
}
