package in.swiggy.android.commonapp.search.compose.result.filters;

import in.swiggy.android.compose.search.result.b0;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.repository.a f31526a;
    public final com.google.android.exoplayer2.text.cea.i b;

    public e(in.swiggy.android.smart_filters.repository.a aVar, com.google.android.exoplayer2.text.cea.i iVar) {
        this.f31526a = aVar;
        this.b = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(b0 b0Var, String str, Map map, List list, ContinuationImpl continuationImpl) {
        SearchFilterSuggestionsGatewayImpl$getSuggestions$1 searchFilterSuggestionsGatewayImpl$getSuggestions$1;
        List list2;
        if (continuationImpl instanceof SearchFilterSuggestionsGatewayImpl$getSuggestions$1) {
            searchFilterSuggestionsGatewayImpl$getSuggestions$1 = (SearchFilterSuggestionsGatewayImpl$getSuggestions$1) continuationImpl;
            int i2 = searchFilterSuggestionsGatewayImpl$getSuggestions$1.f31507d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchFilterSuggestionsGatewayImpl$getSuggestions$1.f31507d = i2 - Integer.MIN_VALUE;
            } else {
                searchFilterSuggestionsGatewayImpl$getSuggestions$1 = new SearchFilterSuggestionsGatewayImpl$getSuggestions$1(this, continuationImpl);
            }
        } else {
            searchFilterSuggestionsGatewayImpl$getSuggestions$1 = new SearchFilterSuggestionsGatewayImpl$getSuggestions$1(this, continuationImpl);
        }
        Object objB = searchFilterSuggestionsGatewayImpl$getSuggestions$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchFilterSuggestionsGatewayImpl$getSuggestions$1.f31507d;
        try {
            if (i3 == 0) {
                kotlin.l.b(objB);
                n.n(searchFilterSuggestionsGatewayImpl$getSuggestions$1.getContext());
                Map map2 = !map.isEmpty() ? map : null;
                in.swiggy.android.tejas.feature.search.request.srp.g gVarG0 = coil3.network.g.g0(b0.a(b0Var, str, null, false, null, null, null, map2 != null ? p0.o(map2) : null, null, null, null, null, null, false, null, null, null, null, false, 2147352573));
                in.swiggy.android.smart_filters.repository.a aVar = this.f31526a;
                searchFilterSuggestionsGatewayImpl$getSuggestions$1.f31505a = list;
                searchFilterSuggestionsGatewayImpl$getSuggestions$1.f31507d = 1;
                objB = aVar.b(gVarG0, "SMART_FILTERS", searchFilterSuggestionsGatewayImpl$getSuggestions$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                list2 = list;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list2 = searchFilterSuggestionsGatewayImpl$getSuggestions$1.f31505a;
                kotlin.l.b(objB);
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objB;
            n.n(searchFilterSuggestionsGatewayImpl$getSuggestions$1.getContext());
            if (fVar instanceof in.swiggy.android.tejas.h) {
                return this.b.x((in.swiggy.android.tejas.feature.listing.facets.model.b) ((in.swiggy.android.tejas.h) fVar).c(), list2);
            }
            if (fVar instanceof in.swiggy.android.tejas.g) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }
}
