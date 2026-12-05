package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$13$1", f = "MenuComposeScreen.kt", l = {1254}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuWidgetList$13$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34286a;
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f34287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f34289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pb f34290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34291g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$13$1(in.swiggy.android.widget.list.paging.j jVar, List list, int i2, androidx.compose.ui.unit.d dVar, pb pbVar, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = jVar;
        this.f34287c = list;
        this.f34288d = i2;
        this.f34289e = dVar;
        this.f34290f = pbVar;
        this.f34291g = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuWidgetList$13$1(this.b, this.f34287c, this.f34288d, this.f34289e, this.f34290f, this.f34291g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuWidgetList$13$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34286a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(androidx.compose.runtime.t.y(new com.moengage.richnotification.internal.b(this.b, this.f34287c, this.f34288d, this.f34289e, 2)));
            de deVar = new de(this.f34290f, this.f34291g, 4);
            this.f34286a = 1;
            if (gVarI.collect(deVar, this) == coroutineSingletons) {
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
