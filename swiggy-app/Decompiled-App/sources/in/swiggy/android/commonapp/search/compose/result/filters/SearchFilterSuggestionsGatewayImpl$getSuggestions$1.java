package in.swiggy.android.commonapp.search.compose.result.filters;

import com.google.mlkit.vision.common.InputImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.filters.SearchFilterSuggestionsGatewayImpl", f = "SearchFilterSuggestionsGatewayImpl.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "getSuggestions", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchFilterSuggestionsGatewayImpl$getSuggestions$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f31505a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f31506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFilterSuggestionsGatewayImpl$getSuggestions$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31506c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f31507d |= Integer.MIN_VALUE;
        return this.f31506c.a(null, null, null, null, this);
    }
}
