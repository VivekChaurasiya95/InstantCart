package in.swiggy.android.widget.instamart.item.kit.helpers;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.kit.helpers.PreSelectService$togglePreSelect$1$success$1", f = "PreSelectService.kt", l = {52}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class PreSelectService$togglePreSelect$1$success$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74382a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Set f74383c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreSelectService$togglePreSelect$1$success$1(l lVar, Set set, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f74383c = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PreSelectService$togglePreSelect$1$success$1(this.b, this.f74383c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreSelectService$togglePreSelect$1$success$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74382a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        l lVar = this.b;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) lVar.b.get())).f85010f.getValue()).f84864a;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        in.swiggy.android.instamart.usecase.c cVar = lVar.f74427a;
        List listE0 = CollectionsKt.E0(this.f74383c);
        this.f74382a = 1;
        Object objB = cVar.b(listE0, d2, d3, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
