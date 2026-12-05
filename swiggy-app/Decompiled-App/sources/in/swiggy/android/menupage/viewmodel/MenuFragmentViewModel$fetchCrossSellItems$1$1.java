package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.repositories.cart.services.ICartService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchCrossSellItems$1$1", f = "MenuFragmentViewModel.kt", l = {2336}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$fetchCrossSellItems$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56816a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.relevance.model.k f56817c;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchCrossSellItems$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchCrossSellItems$1$1$1", f = "MenuFragmentViewModel.kt", l = {2340, 2343}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f56818a;
        public double b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ s f56820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.feature.relevance.model.k f56821e;

        /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchCrossSellItems$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$fetchCrossSellItems$1$1$1$1", f = "MenuFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00961 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ s f56822a;
            public final /* synthetic */ in.swiggy.android.tejas.f b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00961(s sVar, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.f56822a = sVar;
                this.b = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00961(this.f56822a, this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00961) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                s sVar = this.f56822a;
                LinkedHashMap linkedHashMap = sVar.u2;
                ArrayList arrayList = new ArrayList();
                in.swiggy.android.tejas.f fVar = this.b;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    arrayList.addAll(((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i());
                    ArrayList arrayListA = in.swiggy.android.menupage.provider.e.A(sVar.c5(), arrayList, sVar.l4, 4);
                    if (!arrayListA.isEmpty()) {
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) arrayListA.get(0);
                        if (aVar instanceof in.swiggy.android.dish.crosssell.d) {
                            in.swiggy.android.dish.crosssell.d dVar = (in.swiggy.android.dish.crosssell.d) aVar;
                            in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = dVar.f43356d;
                            if (aVar2.b().b().c().isEmpty() && !linkedHashMap.isEmpty()) {
                                in.swiggy.android.dish.crosssell.d dVar2 = new in.swiggy.android.dish.crosssell.d(in.swiggy.android.tejas.feature.menu.crossSell.model.a.a(aVar2, in.swiggy.android.tejas.feature.menu.crossSell.model.c.a(aVar2.b(), in.swiggy.android.tejas.feature.menu.crossSell.model.b.a(aVar2.b().b(), linkedHashMap))), dVar.f43357e, dVar.f43358f, dVar.f43359g, dVar.f43360h, dVar.f43361i, dVar.f43362j, dVar.f43363k, dVar.f43364l, dVar.f43365m, dVar.n, dVar.o, dVar.t, null, 24576);
                                dagger.b bVar = sVar.c5().M;
                                if (bVar == null) {
                                    Intrinsics.l("menuCrossSellViewModelInjector");
                                    throw null;
                                }
                                bVar.injectMembers(dVar2);
                                ICartService iCartServiceD4 = sVar.D4();
                                iCartServiceD4.getClass();
                                dVar2.D = iCartServiceD4;
                                aVar = dVar2;
                            }
                            in.swiggy.android.menupage.provider.e eVarC5 = sVar.c5();
                            eVarC5.getClass();
                            eVarC5.A0 = (in.swiggy.android.dish.crosssell.d) aVar;
                        }
                    }
                } else if (fVar instanceof in.swiggy.android.tejas.g) {
                    sVar.z3.b(false, ((in.swiggy.android.tejas.g) fVar).a(), p0.c());
                    sVar.N2 = true;
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s sVar, in.swiggy.android.tejas.feature.relevance.model.k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f56820d = sVar;
            this.f56821e = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f56820d, this.f56821e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
        
            if (kotlinx.coroutines.n.D(r5, r6, r14) == r8) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            double d2;
            double d3;
            Object objA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f56819c;
            s sVar = this.f56820d;
            if (i2 != 0) {
                if (i2 == 1) {
                    double d4 = this.b;
                    double d5 = this.f56818a;
                    kotlin.l.b(obj);
                    d3 = d4;
                    d2 = d5;
                    objA = obj;
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            in.swiggy.koordinates.compass.core.b bVar = sVar.Y;
            if (bVar == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
            double d6 = eVar.f85061a;
            double d7 = eVar.b;
            in.swiggy.android.tejas.feature.menu.usecase.impl.a aVar = sVar.A1;
            if (aVar == null) {
                Intrinsics.l("getCrossSellItemsUseCase");
                throw null;
            }
            String str = sVar.M.f84377f;
            this.f56818a = d6;
            this.b = d7;
            this.f56819c = 1;
            d2 = d6;
            d3 = d7;
            objA = aVar.a(d2, d3, this.f56821e, str, this);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            C00961 c00961 = new C00961(sVar, (in.swiggy.android.tejas.f) objA, null);
            this.f56818a = d2;
            this.b = d3;
            this.f56819c = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$fetchCrossSellItems$1$1(s sVar, in.swiggy.android.tejas.feature.relevance.model.k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
        this.f56817c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$fetchCrossSellItems$1$1(this.b, this.f56817c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$fetchCrossSellItems$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56816a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f56817c, null);
            this.f56816a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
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
