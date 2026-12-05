package in.swiggy.android.searchlanding.recents;

import in.swiggy.android.searchlanding.q;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.recents.SearchRecentViewModel$fetchAllRecentSearchItems$2", f = "SearchRecentViewModel.kt", l = {191, 195}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchRecentViewModel$fetchAllRecentSearchItems$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63715a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: in.swiggy.android.searchlanding.recents.SearchRecentViewModel$fetchAllRecentSearchItems$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.recents.SearchRecentViewModel$fetchAllRecentSearchItems$2$1", f = "SearchRecentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f63716a;
        public final /* synthetic */ ArrayList b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f63716a = eVar;
            this.b = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f63716a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            e eVar = this.f63716a;
            ArrayList arrayList = this.b;
            eVar.a(arrayList);
            q qVar = eVar.f63750k;
            if (qVar == null) {
                Intrinsics.l("eventLogger");
                throw null;
            }
            int size = arrayList.size();
            Integer position = eVar.f63752m.getPosition();
            Map mapC = eVar.o;
            if (mapC == null) {
                mapC = p0.c();
            }
            qVar.f(false, size, position, mapC);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchRecentViewModel$fetchAllRecentSearchItems$2(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchRecentViewModel$fetchAllRecentSearchItems$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchRecentViewModel$fetchAllRecentSearchItems$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (kotlinx.coroutines.n.D(r11, r3, r10) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63715a;
        e eVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.android.searchlandingkit.repository.a aVar = eVar.f63746g;
        if (aVar == null) {
            Intrinsics.l("repository");
            throw null;
        }
        String strName = eVar.b.name();
        this.f63715a = 1;
        obj = aVar.b(strName, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        int i3 = 0;
        for (Object obj2 : iterable) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            arrayList.add(eVar.c(new in.swiggy.android.tejas.feature.listing.recentsearch.model.b(((in.swiggy.android.searchlandingkit.model.a) obj2).b, null, 6), i3, null));
            i3 = i4;
        }
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(eVar, arrayList, null);
        this.f63715a = 2;
    }
}
