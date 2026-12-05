package in.swiggy.android.feature.search.facets;

import in.swiggy.android.instamart_tooltip_kit.x0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.facets.SearchFilterTooltipUseCase", f = "SearchFilterTooltipUseCase.kt", l = {73, 76}, m = "tryShowTooltip", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchFilterTooltipUseCase$tryShowTooltip$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x0 f50274a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.facets.model.e f50275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.facets.model.g f50276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f50277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f50278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f50279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f50280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f50281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ v f50282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f50283k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFilterTooltipUseCase$tryShowTooltip$1(v vVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f50282j = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50281i = obj;
        this.f50283k |= Integer.MIN_VALUE;
        return this.f50282j.a(null, 0, null, null, this);
    }
}
