package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import androidx.work.impl.model.p;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListViewModel$onSubmit$2$1", f = "SaveShoppingListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SaveShoppingListViewModel$onSubmit$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f53156a;
    public final /* synthetic */ in.swiggy.android.tejas.im.userPrefrence.h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveShoppingListViewModel$onSubmit$2$1(j jVar, in.swiggy.android.tejas.im.userPrefrence.h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53156a = jVar;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SaveShoppingListViewModel$onSubmit$2$1(this.f53156a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveShoppingListViewModel$onSubmit$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        j jVar = this.f53156a;
        q0 q0Var = jVar.u;
        in.swiggy.android.tejas.im.userPrefrence.h hVar = this.b;
        if (hVar instanceof in.swiggy.android.tejas.im.userPrefrence.f) {
            in.swiggy.android.tejas.im.userPrefrence.f fVar = (in.swiggy.android.tejas.im.userPrefrence.f) hVar;
            HashMap mapE = p0.e(new Pair("listId", String.valueOf(fVar.a())), new Pair("bl", "IM"));
            dagger.a aVar = jVar.f53174k;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
            String str = jVar.f53173j;
            if (str == null) {
                Intrinsics.l("screenName");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(str, "click-save-list-cta", "-", 9999, "-", mapE);
            dagger.a aVar3 = jVar.f53174k;
            if (aVar3 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).d(cVarS);
            jVar.S3(new b(fVar.a()));
            jVar.S3(a.f53159a);
        } else {
            boolean z = hVar instanceof in.swiggy.android.tejas.im.userPrefrence.e;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            w wVar = w.f44519a;
            if (z) {
                jVar.S3(new c(((in.swiggy.android.tejas.im.userPrefrence.e) hVar).a()));
                do {
                    value2 = q0Var.getValue();
                } while (!q0Var.j(value2, y.a((y) value2, null, eVar, wVar, null, null, 4071)));
            } else {
                if (!(hVar instanceof in.swiggy.android.tejas.im.userPrefrence.g)) {
                    p.j();
                    return null;
                }
                jVar.x.f(((in.swiggy.android.tejas.im.userPrefrence.g) hVar).a());
                jVar.w.f(true);
                do {
                    value = q0Var.getValue();
                } while (!q0Var.j(value, y.a((y) value, null, eVar, wVar, null, null, 4071)));
            }
        }
        return Unit.f87273a;
    }
}
