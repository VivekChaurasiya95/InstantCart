package in.swiggy.android.menupage.provider;

import in.swiggy.android.menucommons.datamodel.m0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.provider.MenuVMProvider$setBrandPageLayout$1$1", f = "MenuVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuVMProvider$setBrandPageLayout$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f56504a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f56505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f56506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f56507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuVMProvider$setBrandPageLayout$1$1(e eVar, ArrayList arrayList, long j2, long j3, ArrayList arrayList2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56504a = eVar;
        this.b = arrayList;
        this.f56505c = j2;
        this.f56506d = j3;
        this.f56507e = arrayList2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuVMProvider$setBrandPageLayout$1$1(this.f56504a, this.b, this.f56505c, this.f56506d, this.f56507e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuVMProvider$setBrandPageLayout$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        this.f56504a.f56525j.f56022a.setValue(new in.swiggy.android.commons.utils.l(new m0(this.b, this.f56505c, this.f56506d, this.f56507e)));
        return Unit.f87273a;
    }
}
