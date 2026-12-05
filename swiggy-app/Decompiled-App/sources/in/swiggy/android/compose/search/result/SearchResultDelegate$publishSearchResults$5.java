package in.swiggy.android.compose.search.result;

import androidx.navigation.p0;
import in.swiggy.android.compose.search.core.f1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.SearchResultDelegate$publishSearchResults$5", f = "SearchResultDelegate.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/compose/search/result/x;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/compose/search/result/x;"}, k = 3, mv = {2, 2, 0})
final class SearchResultDelegate$publishSearchResults$5 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super x>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f36507a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f36508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f36509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f36510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f36511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f36512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f36513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f36514i;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.SearchResultDelegate$publishSearchResults$5$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<in.swiggy.android.compose.search.result.filters.i0, in.swiggy.android.compose.search.result.filters.g0, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            in.swiggy.android.compose.search.result.filters.i0 i0Var = (in.swiggy.android.compose.search.result.filters.i0) obj;
            in.swiggy.android.compose.search.result.filters.g0 g0Var = (in.swiggy.android.compose.search.result.filters.g0) obj2;
            i0Var.getClass();
            g0Var.getClass();
            ((m) this.receiver).w(i0Var, g0Var);
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.SearchResultDelegate$publishSearchResults$5$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<in.swiggy.android.compose.search.result.filters.i0, String, Unit> {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            in.swiggy.android.compose.search.result.filters.i0 i0Var = (in.swiggy.android.compose.search.result.filters.i0) obj;
            String str = (String) obj2;
            i0Var.getClass();
            str.getClass();
            ((m) this.receiver).x(i0Var, str);
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.SearchResultDelegate$publishSearchResults$5$5, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws Throwable {
            m mVar = (m) this.receiver;
            q0 q0Var = mVar.b;
            f1 f1Var = (f1) q0Var.getValue();
            f0 f0Var = f1Var.f36101g;
            if (f0Var != null) {
                b0 b0Var = f0Var.f36592c;
                if (b0Var.p != null) {
                    b0 b0VarA = b0.a(b0Var, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, 2147450879);
                    q0Var.l(null, f1.a(f1Var, null, null, false, null, null, f0.a(f0Var, b0VarA, EmptyList.f87280a, null, true, null, null, 0, 0, false, null, null, 195), null, null, null, 0L, null, null, false, 32703));
                    mVar.K = new Pair(f0Var.f36601l, f0Var.f36602m);
                    m.d(mVar, true, true, false, false, 28);
                    mVar.X(b0VarA);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultDelegate$publishSearchResults$5(m mVar, List list, b0 b0Var, String str, Map map, List list2, List list3, List list4, Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36507a = mVar;
        this.b = list;
        this.f36508c = b0Var;
        this.f36509d = str;
        this.f36510e = map;
        this.f36511f = list2;
        this.f36512g = list3;
        this.f36513h = list4;
        this.f36514i = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultDelegate$publishSearchResults$5(this.f36507a, this.b, this.f36508c, this.f36509d, this.f36510e, this.f36511f, this.f36512g, this.f36513h, this.f36514i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultDelegate$publishSearchResults$5) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        m mVar = this.f36507a;
        in.swiggy.android.commonapp.search.compose.result.d0 d0Var = mVar.f36920f;
        Ref$ObjectRef ref$ObjectRef = this.f36514i;
        p0 p0Var = new p0(29, mVar, ref$ObjectRef);
        in.swiggy.android.commonapp.navigator.a aVar = new in.swiggy.android.commonapp.navigator.a(3);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, this.f36507a, m.class, "onFilterAction", "onFilterAction(Lin/swiggy/android/compose/search/result/filters/SearchResultFilters;Lin/swiggy/android/compose/search/result/filters/SearchResultFilterAction;)V", 0);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(2, this.f36507a, m.class, "onFilterImpression", "onFilterImpression(Lin/swiggy/android/compose/search/result/filters/SearchResultFilters;Ljava/lang/String;)V", 0);
        m mVar2 = this.f36507a;
        return in.swiggy.android.commonapp.search.compose.result.d0.d(d0Var, this.b, this.f36508c, this.f36509d, this.f36510e, this.f36511f, this.f36512g, this.f36513h, p0Var, aVar, anonymousClass3, anonymousClass4, new AnonymousClass5(0, mVar2, m.class, "clearFilterCategory", "clearFilterCategory()V", 0), mVar2.f36916a, new in.swiggy.android.commonapp.search.compose.result.r(13, ref$ObjectRef, mVar2), 8192);
    }
}
