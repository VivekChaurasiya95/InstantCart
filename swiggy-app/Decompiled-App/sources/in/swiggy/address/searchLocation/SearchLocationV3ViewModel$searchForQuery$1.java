package in.swiggy.address.searchLocation;

import in.swiggy.address.searchLocation.sources.data.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.searchLocation.SearchLocationV3ViewModel", f = "SearchLocationV3ViewModel.kt", l = {526}, m = "searchForQuery", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchLocationV3ViewModel$searchForQuery$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f28458a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$ObjectRef f28459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f28460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f28461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f28462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ref$ObjectRef f28463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f28464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f28465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28466j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLocationV3ViewModel$searchForQuery$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f28465i = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f28464h = obj;
        this.f28466j |= Integer.MIN_VALUE;
        return c.J3(this.f28465i, null, this);
    }
}
