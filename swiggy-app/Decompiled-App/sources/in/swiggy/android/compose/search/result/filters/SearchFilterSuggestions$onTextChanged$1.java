package in.swiggy.android.compose.search.result.filters;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchFilterSuggestions$onTextChanged$1", f = "SearchFilterSuggestions.kt", l = {134, 135}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFilterSuggestions$onTextChanged$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36607a;
    public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.filters.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f36608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f36609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFilterSuggestions$onTextChanged$1(in.swiggy.android.commonapp.search.compose.result.filters.h hVar, String str, c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
        this.f36608c = str;
        this.f36609d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchFilterSuggestions$onTextChanged$1(this.b, this.f36608c, this.f36609d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFilterSuggestions$onTextChanged$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r6 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36607a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f36607a = 1;
            if (kotlinx.coroutines.n.l(500L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        List list = (List) obj;
        kotlinx.coroutines.n.n(getContext());
        c cVar = this.f36609d;
        if (cVar.a()) {
            cVar.r(list);
        }
        return Unit.f87273a;
        this.f36607a = 2;
        obj = this.b.a(this.f36608c, this);
    }
}
