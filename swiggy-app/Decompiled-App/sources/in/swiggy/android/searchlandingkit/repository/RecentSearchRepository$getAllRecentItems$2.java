package in.swiggy.android.searchlandingkit.repository;

import com.appsflyer.attribution.RequestError;
import defpackage.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.searchlandingkit.repository.RecentSearchRepository$getAllRecentItems$2", f = "RecentSearchRepository.kt", l = {RequestError.NO_DEV_KEY}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/searchlandingkit/model/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class RecentSearchRepository$getAllRecentItems$2 extends SuspendLambda implements Function2<d0, d<? super List<? extends in.swiggy.android.searchlandingkit.model.a>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63806a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63807c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchRepository$getAllRecentItems$2(a aVar, String str, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f63807c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RecentSearchRepository$getAllRecentItems$2(this.b, this.f63807c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RecentSearchRepository$getAllRecentItems$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63806a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.searchlandingkit.db.a aVar = this.b.f63814a;
            this.f63806a = 1;
            obj = androidx.room.util.a.f(aVar.f63785a, this, new in.swiggy.android.header_widget.c(this.f63807c, aVar), true, false);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        Iterable<in.swiggy.android.searchlandingkit.db.d> iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        for (in.swiggy.android.searchlandingkit.db.d dVar : iterable) {
            dVar.getClass();
            arrayList.add(new in.swiggy.android.searchlandingkit.model.a(dVar.f63788a, dVar.b, dVar.f63789c, dVar.f63790d, dVar.f63791e, dVar.f63792f, null, null, dVar.f63793g, 192));
        }
        return arrayList;
    }
}
