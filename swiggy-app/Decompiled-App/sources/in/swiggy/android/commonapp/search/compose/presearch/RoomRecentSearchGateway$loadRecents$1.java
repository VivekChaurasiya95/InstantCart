package in.swiggy.android.commonapp.search.compose.presearch;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.presearch.RoomRecentSearchGateway", f = "RoomRecentSearchGateway.kt", l = {34}, m = "loadRecents", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RoomRecentSearchGateway$loadRecents$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31390a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31391c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomRecentSearchGateway$loadRecents$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31390a = obj;
        this.f31391c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
