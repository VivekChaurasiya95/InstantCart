package in.swiggy.android.dorestaurantdetail.viewmodels;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dorestaurantdetail.viewmodels.DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1", f = "DineoutRestaurantDetailViewModel.kt", l = {668, 676}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f47261a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f47264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1(c cVar, d dVar) {
        super(2, dVar);
        this.f47264e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1(this.f47264e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:34:0x00bd->B:50:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r9 == r0) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        Iterator it;
        kotlinx.coroutines.android.d dVar;
        DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1 dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f47263d;
        c cVar = this.f47264e;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(obj);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.f47262c;
                it = this.b;
                cVar = this.f47261a;
                l.b(obj);
            }
            while (it.hasNext()) {
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                dVar = m.f88127a;
                dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1 = new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1(cVar, null);
                this.f47261a = cVar;
                this.b = it;
                this.f47262c = i2;
                this.f47263d = 2;
                if (n.D(dVar, dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.android.dobookinglist.usecases.a aVar = cVar.E;
        if (aVar == null) {
            Intrinsics.l("bookingListApi");
            throw null;
        }
        kotlinx.coroutines.flow.n nVarS3 = aVar.S3(cVar.X);
        this.f47263d = 1;
        obj = i.k(nVarS3, this);
        f fVar = (f) obj;
        if (fVar instanceof h) {
            List listI = ((in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c()).i();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listI) {
                if (obj2 instanceof BookingDataEntity) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                f0.u(((BookingDataEntity) it2.next()).getData().getBookedDeals(), arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (Intrinsics.e(((Deal) obj3).getRestaurantInfo().getRestaurantId(), cVar.c0)) {
                    arrayList3.add(obj3);
                }
            }
            Iterator it3 = arrayList3.iterator();
            i2 = 0;
            it = it3;
            while (it.hasNext()) {
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                dVar = m.f88127a;
                dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1 = new DineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1(cVar, null);
                this.f47261a = cVar;
                this.b = it;
                this.f47262c = i2;
                this.f47263d = 2;
                if (n.D(dVar, dineoutRestaurantDetailViewModel$pollUpcomingBookings$1$jobWithTimeout$1$1$1$1$3$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (!(fVar instanceof g)) {
            p.j();
            return null;
        }
        return Unit.f87273a;
    }
}
