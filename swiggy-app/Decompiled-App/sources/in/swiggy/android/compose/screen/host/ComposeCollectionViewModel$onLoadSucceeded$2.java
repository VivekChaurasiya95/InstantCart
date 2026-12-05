package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.list.paging.WidgetListLoadSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.ComposeCollectionViewModel$onLoadSucceeded$2", f = "ComposeCollectionViewModel.kt", l = {1688}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ComposeCollectionViewModel$onLoadSucceeded$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33874a;
    public final /* synthetic */ j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.l f33875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WidgetListLoadSource f33876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeCollectionViewModel$onLoadSucceeded$2(j1 j1Var, in.swiggy.android.tejas.feature.listing.l lVar, WidgetListLoadSource widgetListLoadSource, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j1Var;
        this.f33875c = lVar;
        this.f33876d = widgetListLoadSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ComposeCollectionViewModel$onLoadSucceeded$2(this.b, this.f33875c, this.f33876d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposeCollectionViewModel$onLoadSucceeded$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33874a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j1 j1Var = this.b;
            u5 u5Var = j1Var.B;
            in.swiggy.android.tejas.feature.listing.l lVar = this.f33875c;
            List listF = lVar.f();
            boolean zE = lVar.e();
            String str = j1Var.U;
            this.f33874a = 1;
            if (u5Var.a(listF, this.f33876d, zE, str, this) == coroutineSingletons) {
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
