package in.swiggy.android.compose.search.suggestion;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.suggestion.SearchSuggestionDelegate", f = "SearchSuggestionDelegate.kt", l = {376}, m = "requestSuggestions", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchSuggestionDelegate$requestSuggestions$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37543a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37544c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionDelegate$requestSuggestions$1(u uVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f37543a = obj;
        this.f37544c |= Integer.MIN_VALUE;
        return u.a(this.b, null, this);
    }
}
