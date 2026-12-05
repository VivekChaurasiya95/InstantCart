package in.swiggy.android.compose.search.result;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.SearchResultDelegate$populateFilters$1$2", f = "SearchResultDelegate.kt", l = {983}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Lin/swiggy/android/compose/search/result/filters/b;", "existing", "<anonymous>", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class SearchResultDelegate$populateFilters$1$2 extends SuspendLambda implements Function2<List<? extends in.swiggy.android.compose.search.result.filters.b>, kotlin.coroutines.d<? super List<? extends in.swiggy.android.compose.search.result.filters.b>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36492a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f36493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.imagecapture.k f36494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultDelegate$populateFilters$1$2(m mVar, androidx.camera.core.imagecapture.k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36493c = mVar;
        this.f36494d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchResultDelegate$populateFilters$1$2 searchResultDelegate$populateFilters$1$2 = new SearchResultDelegate$populateFilters$1$2(this.f36493c, this.f36494d, dVar);
        searchResultDelegate$populateFilters$1$2.b = obj;
        return searchResultDelegate$populateFilters$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultDelegate$populateFilters$1$2) create((List) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36492a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        m mVar = this.f36493c;
        b0 b0Var = mVar.N;
        if (b0Var == null) {
            return null;
        }
        in.swiggy.android.commonapp.search.compose.result.filters.e eVar = (in.swiggy.android.commonapp.search.compose.result.filters.e) this.f36494d.f1368f;
        String str = mVar.O;
        Map map = mVar.W;
        this.b = null;
        this.f36492a = 1;
        Object objA = eVar.a(b0Var, str, map, list, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
