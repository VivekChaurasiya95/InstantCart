package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$transformResponse$viewModels$1", f = "MenuFragmentViewModel.kt", l = {2949}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/mvvm/base/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class MenuFragmentViewModel$transformResponse$viewModels$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.mvvm.base.a>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56881a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f56882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f56883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f56884e;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$transformResponse$viewModels$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$transformResponse$viewModels$1$1", f = "MenuFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/mvvm/base/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.mvvm.base.a>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f56885a;
        public final /* synthetic */ ArrayList b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f56886c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s sVar, ArrayList arrayList, Map map, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f56885a = sVar;
            this.b = arrayList;
            this.f56886c = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f56885a, this.b, this.f56886c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            s sVar = this.f56885a;
            return sVar.c5().z(sVar.l4, this.f56886c, this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$transformResponse$viewModels$1(ArrayList arrayList, s sVar, in.swiggy.android.tejas.f fVar, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = arrayList;
        this.f56882c = sVar;
        this.f56883d = fVar;
        this.f56884e = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFragmentViewModel$transformResponse$viewModels$1(this.b, this.f56882c, this.f56883d, this.f56884e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$transformResponse$viewModels$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineContext coroutineContext;
        List listSplit$default;
        boolean zContains;
        GridEntity gridEntityA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56881a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        s sVar = this.f56882c;
        in.swiggy.android.dish.browsability.a aVar = sVar.c1;
        if (aVar == null) {
            Intrinsics.l("menuBrowsabilityUsecase");
            throw null;
        }
        String str = sVar.l4;
        List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) this.f56883d).c()).i();
        boolean zBooleanValue = ((Boolean) sVar.b3.getF87262a()).booleanValue();
        listI.getClass();
        if (zBooleanValue) {
            int i3 = 0;
            if (str == null) {
                zContains = false;
            } else {
                String value = aVar.f43352a.getValue("xp_browsability_rids");
                if (Intrinsics.e(value, "-1") || value == null || (listSplit$default = StringsKt__StringsKt.split$default(value, new String[]{","}, false, 0, 6, null)) == null) {
                    zContains = false;
                } else {
                    List list = listSplit$default;
                    ArrayList arrayList = new ArrayList(b0.q(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.u0((String) it.next()).toString());
                    }
                    zContains = arrayList.contains(str);
                }
            }
            if (zContains) {
                Iterator it2 = listI.iterator();
                int i4 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) it2.next();
                    if ((listingCardEntity instanceof GridEntity) && Intrinsics.e(((GridEntity) listingCardEntity).getWidgetId(), "widget_menu_browsability")) {
                        break;
                    }
                    i4++;
                }
                if (i4 == -1) {
                    Iterator it3 = listI.iterator();
                    int i5 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        if (((ListingCardEntity) it3.next()) instanceof in.swiggy.android.tejas.feature.menu.freebieItem.model.b) {
                            break;
                        }
                        i5++;
                    }
                    if (i5 == -1) {
                        Iterator it4 = listI.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                i5 = -1;
                                break;
                            }
                            if (((ListingCardEntity) it4.next()) instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.c) {
                                i5 = i3;
                                break;
                            }
                            i3++;
                        }
                    }
                    if (i5 != -1 && (gridEntityA = in.swiggy.android.dish.browsability.a.a(str, listI)) != null) {
                        ArrayList arrayList2 = new ArrayList(listI);
                        arrayList2.add(i5 + 1, gridEntityA);
                        listI = arrayList2;
                    }
                }
            }
        }
        ArrayList arrayList3 = this.b;
        arrayList3.addAll(listI);
        if (((Boolean) sVar.s2.getF87262a()).booleanValue()) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            coroutineContext = kotlinx.coroutines.internal.m.f88127a;
        } else {
            coroutineContext = o0.f88175a;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(sVar, arrayList3, this.f56884e, null);
        this.f56881a = 1;
        Object objD = kotlinx.coroutines.n.D(coroutineContext, anonymousClass1, this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }
}
