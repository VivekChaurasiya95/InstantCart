package in.swiggy.android.compose.search.result;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.SearchResultDelegate", f = "SearchResultDelegate.kt", l = {1264}, m = "publishSearchResults", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchResultDelegate$publishSearchResults$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b0 f36495a;
    public c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f36496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f36497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.foundation.lazy.staggeredgrid.t f36498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f0 f36499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Pair f36500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.foundation.lazy.staggeredgrid.t f36501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f36502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f36503j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EmptyList f36504k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Ref$ObjectRef f36505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public EmptyList f36506m;
    public Ref$ObjectRef n;
    public Ref$ObjectRef o;
    public /* synthetic */ Object p;
    public final /* synthetic */ m q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultDelegate$publishSearchResults$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.G(null, null, null, this);
    }
}
