package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$rebuildLocalSearchSession$1", f = "MenuComposeViewModel.kt", l = {2970}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$rebuildLocalSearchSession$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34386a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f34387c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$rebuildLocalSearchSession$1(pb pbVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pbVar;
        this.f34387c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$rebuildLocalSearchSession$1(this.b, this.f34387c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$rebuildLocalSearchSession$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34386a;
        pb pbVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
            MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1 menuComposeViewModel$rebuildLocalSearchSession$1$replacement$1 = new MenuComposeViewModel$rebuildLocalSearchSession$1$replacement$1(pbVar, this.f34387c, null);
            this.f34386a = 1;
            obj = kotlinx.coroutines.n.D(zVarR0, menuComposeViewModel$rebuildLocalSearchSession$1$replacement$1, this);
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
        in.swiggy.localsearch.text.d dVar = (in.swiggy.localsearch.text.d) obj;
        in.swiggy.localsearch.text.d dVar2 = pbVar.c3;
        if (dVar2 != null) {
            dVar2.b();
        }
        pbVar.c3 = dVar;
        return Unit.f87273a;
    }
}
