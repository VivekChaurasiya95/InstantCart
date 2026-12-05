package in.swiggy.android.menupage.provider;

import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.menu.category.h;
import in.swiggy.android.menu.category.k;
import in.swiggy.android.menu.category.m;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.provider.MenuVMProvider$setItemCategory$3", f = "MenuVMProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuVMProvider$setItemCategory$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f56508a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f56509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f56510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuVMProvider$setItemCategory$3(ArrayList arrayList, k kVar, Ref$ObjectRef ref$ObjectRef, e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f56508a = arrayList;
        this.b = kVar;
        this.f56509c = ref$ObjectRef;
        this.f56510d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuVMProvider$setItemCategory$3(this.f56508a, this.b, this.f56509c, this.f56510d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuVMProvider$setItemCategory$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x012b A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        int i3;
        in.swiggy.android.mvvm.base.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ArrayList arrayList = this.f56508a;
        int size = arrayList.size();
        k kVar = this.b;
        arrayList.addAll(kVar.a());
        for (in.swiggy.android.mvvm.base.a aVar2 : kVar.a()) {
            boolean z = aVar2 instanceof h;
            Ref$ObjectRef ref$ObjectRef = this.f56509c;
            e eVar = this.f56510d;
            if (z) {
                h hVar = (h) aVar2;
                ArrayList arrayList2 = hVar.f55691f;
                ref$ObjectRef.f87429a = hVar.u;
                if (hVar.f55696k != null) {
                    in.swiggy.android.menucommons.intefaces.c cVar = eVar.x;
                    if (cVar == null) {
                        Intrinsics.l("dishGridUsecase");
                        throw null;
                    }
                    cVar.a(hVar);
                    if (arrayList2.isEmpty()) {
                        arrayList.remove(aVar2);
                    }
                } else {
                    eVar.x((in.swiggy.android.mvvm.aarch.a) aVar2, hVar.f55690e, size);
                    int i4 = 0;
                    for (Object obj2 : arrayList2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj2;
                        if (aVar3 instanceof c0) {
                            c0 c0Var = (c0) aVar3;
                            c0Var.k2 = (String) ref$ObjectRef.f87429a;
                            c0Var.Z3(hVar.f55689d.j());
                            c0Var.p4(i4);
                            eVar.q(c0Var);
                        }
                        i4 = i5;
                    }
                }
            }
            if (aVar2 instanceof m) {
                m mVar = (m) aVar2;
                ArrayList arrayList3 = mVar.f55714f;
                mVar.w = (String) ref$ObjectRef.f87429a;
                if (mVar.f55713e.b().c() == null) {
                    i2 = 0;
                    for (Object obj3 : arrayList3) {
                        i3 = i2 + 1;
                        if (i2 >= 0) {
                            a0.p();
                            throw null;
                        }
                        aVar = (in.swiggy.android.mvvm.base.a) obj3;
                        if (aVar instanceof c0) {
                            c0 c0Var2 = (c0) aVar;
                            c0Var2.k2 = (String) ref$ObjectRef.f87429a;
                            c0Var2.Z3(mVar.f55712d.f());
                            c0Var2.p4(i2);
                            eVar.q(c0Var2);
                        }
                        i2 = i3;
                    }
                } else {
                    in.swiggy.android.commons.utils.a aVar4 = eVar.C;
                    if (aVar4 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a()) ? true : j.O(eVar.j().getValue("android_grid_support_for_nested_category"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                        in.swiggy.android.menucommons.intefaces.c cVar2 = eVar.x;
                        if (cVar2 == null) {
                            Intrinsics.l("dishGridUsecase");
                            throw null;
                        }
                        ((in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a) cVar2).e((m) aVar2, "", BusinessLine.Food);
                        if (arrayList3.isEmpty()) {
                            arrayList.remove(aVar2);
                        }
                    } else {
                        i2 = 0;
                        while (r4.hasNext()) {
                            i3 = i2 + 1;
                            if (i2 >= 0) {
                                a0.p();
                                throw null;
                            }
                            aVar = (in.swiggy.android.mvvm.base.a) obj3;
                            if (aVar instanceof c0) {
                                c0 c0Var3 = (c0) aVar;
                                c0Var3.k2 = (String) ref$ObjectRef.f87429a;
                                c0Var3.Z3(mVar.f55712d.f());
                                c0Var3.p4(i2);
                                eVar.q(c0Var3);
                            }
                            i2 = i3;
                        }
                    }
                }
            }
            eVar.e().a(aVar2, false);
        }
        return Unit.f87273a;
    }
}
