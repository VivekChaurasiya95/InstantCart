package in.swiggy.android.menupage.viewmodel;

import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$fetchSearchData$1", f = "MenuSearchViewModel.kt", l = {511}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuSearchViewModel$fetchSearchData$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56887a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PostableSearchRequest f56888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f56889d;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$fetchSearchData$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$fetchSearchData$1$1", f = "MenuSearchViewModel.kt", l = {527, 531}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f56890a;
        public final /* synthetic */ v b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PostableSearchRequest f56891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f56892d;

        /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$fetchSearchData$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$fetchSearchData$1$1$1", f = "MenuSearchViewModel.kt", l = {533}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00971 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f56893a;
            public final /* synthetic */ v b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f56894c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ in.swiggy.android.tejas.f f56895d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00971(v vVar, String str, in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = vVar;
                this.f56894c = str;
                this.f56895d = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00971(this.b, this.f56894c, this.f56895d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00971) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f56893a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    v vVar = this.b;
                    vVar.z.clear();
                    this.f56893a = 1;
                    if (vVar.Y3(this.f56894c, this.f56895d, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(v vVar, PostableSearchRequest postableSearchRequest, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = vVar;
            this.f56891c = postableSearchRequest;
            this.f56892d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f56891c, this.f56892d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x006e  */
        /* JADX WARN: Code duplicated, block: B:56:0x009d  */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00e5, code lost:
        
            if (kotlinx.coroutines.n.D(r1, r2, r14) == r8) goto L75;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            Double d2;
            Double d3;
            Object objD;
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.e hostLocation;
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.e hostLocation2;
            Integer statusCode;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f56890a;
            v vVar = this.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                    objD = obj;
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
            h1 h1Var = vVar.f56935g;
            if (h1Var == null) {
                Intrinsics.l("menuItemRestData");
                throw null;
            }
            RestaurantEntity restaurantEntity = h1Var.f56064a;
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.c groupCartData = restaurantEntity != null ? restaurantEntity.getGroupCartData() : null;
            if (groupCartData == null || (statusCode = groupCartData.getStatusCode()) == null || statusCode.intValue() != 0) {
                str = null;
            } else {
                in.swiggy.grouporder.a aVar = vVar.q;
                if (aVar == null) {
                    Intrinsics.l("groupCartMenuSessionHandler");
                    throw null;
                }
                str = aVar.f84377f;
            }
            if (str != null) {
                h1 h1Var2 = vVar.f56935g;
                if (h1Var2 == null) {
                    Intrinsics.l("menuItemRestData");
                    throw null;
                }
                RestaurantEntity restaurantEntity2 = h1Var2.f56064a;
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.c groupCartData2 = restaurantEntity2 != null ? restaurantEntity2.getGroupCartData() : null;
                if (groupCartData2 == null || (hostLocation2 = groupCartData2.getHostLocation()) == null) {
                    d2 = null;
                } else {
                    d2 = hostLocation2.getLatitude();
                }
            } else {
                LatLng latLng = vVar.S;
                if (latLng != null) {
                    d2 = new Double(latLng.f21233a);
                } else {
                    d2 = null;
                }
            }
            if (str != null) {
                h1 h1Var3 = vVar.f56935g;
                if (h1Var3 == null) {
                    Intrinsics.l("menuItemRestData");
                    throw null;
                }
                RestaurantEntity restaurantEntity3 = h1Var3.f56064a;
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.c groupCartData3 = restaurantEntity3 != null ? restaurantEntity3.getGroupCartData() : null;
                if (groupCartData3 == null || (hostLocation = groupCartData3.getHostLocation()) == null) {
                    d3 = null;
                } else {
                    d3 = hostLocation.getLongitude();
                }
            } else {
                LatLng latLng2 = vVar.S;
                if (latLng2 != null) {
                    d3 = new Double(latLng2.b);
                } else {
                    d3 = null;
                }
            }
            in.swiggy.android.tejas.feature.menu.f fVar = vVar.f56936h;
            if (fVar == null) {
                Intrinsics.l("manager");
                throw null;
            }
            double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double dDoubleValue2 = d2 != 0 ? d2.doubleValue() : 0.0d;
            if (d3 != null) {
                dDoubleValue = d3.doubleValue();
            }
            this.f56890a = 1;
            objD = fVar.d(this.f56891c, dDoubleValue2, dDoubleValue, str, this);
            if (objD != coroutineSingletons) {
            }
            return coroutineSingletons;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            C00971 c00971 = new C00971(vVar, this.f56892d, (in.swiggy.android.tejas.f) objD, null);
            this.f56890a = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSearchViewModel$fetchSearchData$1(v vVar, PostableSearchRequest postableSearchRequest, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
        this.f56888c = postableSearchRequest;
        this.f56889d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuSearchViewModel$fetchSearchData$1(this.b, this.f56888c, this.f56889d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuSearchViewModel$fetchSearchData$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56887a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f56888c, this.f56889d, null);
            this.f56887a = 1;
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
