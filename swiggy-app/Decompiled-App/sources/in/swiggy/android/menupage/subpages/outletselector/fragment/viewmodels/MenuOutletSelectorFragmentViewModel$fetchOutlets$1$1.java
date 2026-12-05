package in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels;

import androidx.work.impl.model.p;
import in.swiggy.android.menupage.k;
import in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.b;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantOutlets;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1", f = "MenuOutletSelectorFragmentViewModel.kt", l = {135}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56614a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OutletSelectorBundle f56615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f56616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f56617e;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1$1", f = "MenuOutletSelectorFragmentViewModel.kt", l = {138, 146, 151, 155}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56618a;
        public final /* synthetic */ a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ OutletSelectorBundle f56619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ double f56620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ double f56621e;

        /* JADX INFO: renamed from: in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @c(c = "in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1$1$1", f = "MenuOutletSelectorFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00951 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a f56622a;
            public final /* synthetic */ in.swiggy.android.tejas.commons.api.models.a b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ HashMap f56623c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00951(a aVar, in.swiggy.android.tejas.commons.api.models.a aVar2, HashMap map, d dVar) {
                super(2, dVar);
                this.f56622a = aVar;
                this.b = aVar2;
                this.f56623c = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                return new C00951(this.f56622a, this.b, this.f56623c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00951) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                List restaurantChains;
                RestaurantOutlets restaurantOutlets;
                RestaurantOutlets restaurantOutlets2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                a aVar = this.f56622a;
                aVar.f56631i.f(false);
                in.swiggy.android.tejas.commons.api.models.a aVar2 = this.b;
                if (aVar2 == null || (restaurantOutlets2 = (RestaurantOutlets) aVar2.getData()) == null || (restaurantChains = restaurantOutlets2.getRestaurantChains()) == null) {
                    restaurantChains = EmptyList.f87280a;
                }
                if (restaurantChains.isEmpty()) {
                    aVar.W3();
                    aVar.t.setValue(new in.swiggy.android.commons.utils.l(b.f56610a));
                } else {
                    String string = aVar.U3().getString(k.see_more_outlet);
                    aVar.V3((aVar2 == null || (restaurantOutlets = (RestaurantOutlets) aVar2.getData()) == null) ? null : restaurantOutlets.getRestaurantChains(), aVar.U3().getString(k.other_outlets_around), 5, string, this.f56623c);
                }
                return Unit.f87273a;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1$1$2, reason: invalid class name */
        @c(c = "in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1$1$2", f = "MenuOutletSelectorFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ a f56624a;
            public final /* synthetic */ f b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ OutletSelectorBundle f56625c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(a aVar, f fVar, OutletSelectorBundle outletSelectorBundle, d dVar) {
                super(2, dVar);
                this.f56624a = aVar;
                this.b = fVar;
                this.f56625c = outletSelectorBundle;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                return new AnonymousClass2(this.f56624a, this.b, this.f56625c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                f fVar = this.b;
                fVar.getClass();
                a aVar = this.f56624a;
                aVar.f56631i.f(false);
                if (fVar instanceof h) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    h hVar = (h) fVar;
                    String strB = ((in.swiggy.android.tejas.feature.menu.outletselector.model.a) hVar.c()).b();
                    String strF = ((in.swiggy.android.tejas.feature.menu.outletselector.model.a) hVar.c()).f();
                    aVar2.getClass();
                    aVar.V3(((in.swiggy.android.tejas.feature.menu.outletselector.model.a) hVar.c()).a(), ((in.swiggy.android.tejas.feature.menu.outletselector.model.a) hVar.c()).e(), ((in.swiggy.android.tejas.feature.menu.outletselector.model.a) hVar.c()).c(), ((in.swiggy.android.tejas.feature.menu.outletselector.model.a) hVar.c()).d(), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(strB, strF));
                } else {
                    if (!(fVar instanceof g)) {
                        p.j();
                        return null;
                    }
                    aVar.W3();
                    aVar.t.setValue(new in.swiggy.android.commons.utils.l(b.f56610a));
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, OutletSelectorBundle outletSelectorBundle, double d2, double d3, d dVar) {
            super(2, dVar);
            this.b = aVar;
            this.f56619c = outletSelectorBundle;
            this.f56620d = d2;
            this.f56621e = d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, this.f56619c, this.f56620d, this.f56621e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005c  */
        /* JADX WARN: Code duplicated, block: B:24:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x0071  */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
        
            if (kotlinx.coroutines.n.D(r2, r3, r6) == r8) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
        
            if (kotlinx.coroutines.n.D(r1, r2, r6) == r8) goto L41;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objA;
            in.swiggy.android.tejas.commons.api.models.a aVar;
            String requestId;
            Map extras;
            String str;
            AnonymousClass1 anonymousClass1 = this;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = anonymousClass1.f56618a;
            OutletSelectorBundle outletSelectorBundle = anonymousClass1.f56619c;
            a aVar2 = anonymousClass1.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            l.b(obj);
                            objB = obj;
                            e eVar = o0.f88175a;
                            kotlinx.coroutines.android.d dVar = m.f88127a;
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(aVar2, (f) objB, outletSelectorBundle, null);
                            anonymousClass1.f56618a = 4;
                        } else if (i2 != 4) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    l.b(obj);
                } else {
                    l.b(obj);
                    objA = obj;
                    aVar = (in.swiggy.android.tejas.commons.api.models.a) objA;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    if (aVar != null) {
                        requestId = aVar.getRequestId();
                    } else {
                        requestId = null;
                    }
                    extras = outletSelectorBundle.getExtras();
                    if (extras != null) {
                        str = (String) extras.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                    } else {
                        str = null;
                    }
                    aVar3.getClass();
                    HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str);
                    e eVar2 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar2 = m.f88127a;
                    C00951 c00951 = new C00951(aVar2, aVar, mapC, null);
                    anonymousClass1.f56618a = 2;
                }
                return Unit.f87273a;
            }
            l.b(obj);
            if (aVar2.f56634l) {
                in.swiggy.android.tejas.feature.menu.outletselector.a aVar4 = aVar2.f56635m;
                if (aVar4 == null) {
                    Intrinsics.l("outletSelectorManager");
                    throw null;
                }
                String str2 = outletSelectorBundle.getRestaurant().mId;
                str2.getClass();
                anonymousClass1.f56618a = 1;
                objA = aVar4.a(str2, anonymousClass1.f56620d, anonymousClass1.f56621e, anonymousClass1);
                if (objA != coroutineSingletons) {
                    aVar = (in.swiggy.android.tejas.commons.api.models.a) objA;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    if (aVar != null) {
                        requestId = aVar.getRequestId();
                    } else {
                        requestId = null;
                    }
                    extras = outletSelectorBundle.getExtras();
                    if (extras != null) {
                        str = (String) extras.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                    } else {
                        str = null;
                    }
                    aVar5.getClass();
                    HashMap mapC2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str);
                    e eVar3 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar3 = m.f88127a;
                    C00951 c00952 = new C00951(aVar2, aVar, mapC2, null);
                    anonymousClass1.f56618a = 2;
                }
            } else {
                String str3 = outletSelectorBundle.getRestaurant().mId;
                str3.getClass();
                in.swiggy.android.tejas.feature.relevance.model.k kVar = new in.swiggy.android.tejas.feature.relevance.model.k(str3, null, null, null, null, null, null, 254);
                in.swiggy.android.tejas.feature.menu.outletselector.a aVar6 = aVar2.f56635m;
                if (aVar6 == null) {
                    Intrinsics.l("outletSelectorManager");
                    throw null;
                }
                anonymousClass1.f56618a = 3;
                objB = aVar6.b("MENU_MULTI_OUTLET", anonymousClass1.f56620d, anonymousClass1.f56621e, kVar, anonymousClass1);
                anonymousClass1 = anonymousClass1;
                if (objB != coroutineSingletons) {
                    e eVar4 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar4 = m.f88127a;
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(aVar2, (f) objB, outletSelectorBundle, null);
                    anonymousClass1.f56618a = 4;
                }
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1(a aVar, OutletSelectorBundle outletSelectorBundle, double d2, double d3, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f56615c = outletSelectorBundle;
        this.f56616d = d2;
        this.f56617e = d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1(this.b, this.f56615c, this.f56616d, this.f56617e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56614a;
        if (i2 == 0) {
            l.b(obj);
            e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f56615c, this.f56616d, this.f56617e, null);
            this.f56614a = 1;
            if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
