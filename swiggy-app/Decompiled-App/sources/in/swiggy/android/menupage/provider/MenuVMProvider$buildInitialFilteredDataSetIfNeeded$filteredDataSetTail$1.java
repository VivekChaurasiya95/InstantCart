package in.swiggy.android.menupage.provider;

import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.provider.MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1", f = "MenuVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/mvvm/base/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.mvvm.base.a>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f56495a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f56496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f56497d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1(ArrayList arrayList, int i2, LinkedHashSet linkedHashSet, e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56495a = arrayList;
        this.b = i2;
        this.f56496c = linkedHashSet;
        this.f56497d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1(this.f56495a, this.b, this.f56496c, this.f56497d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        int i2 = this.b + 1;
        ArrayList arrayList = this.f56495a;
        List listSubList = arrayList.subList(i2, arrayList.size());
        listSubList.getClass();
        int i3 = in.swiggy.android.menupage.utils.a.f56716a;
        ArrayList arrayListC = in.swiggy.android.menupage.utils.a.c(listSubList, CollectionsKt.E0(this.f56496c));
        e eVar = this.f56497d;
        if (eVar.w == null) {
            Intrinsics.l("menuBrowsabilityUsecase");
            throw null;
        }
        in.swiggy.android.dish.browsability.a.b(eVar.o, arrayListC);
        eVar.e1.clear();
        ArrayList arrayListZ = eVar.z(null, null, arrayListC);
        if (eVar.Y != ImageViewState.IMAGE_VIEW_INVALID) {
            eVar.r(arrayListZ);
        }
        return arrayListZ;
    }
}
