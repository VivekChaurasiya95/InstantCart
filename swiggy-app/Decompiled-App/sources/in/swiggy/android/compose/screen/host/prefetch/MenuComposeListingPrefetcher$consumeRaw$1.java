package in.swiggy.android.compose.screen.host.prefetch;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.prefetch.MenuComposeListingPrefetcher", f = "MenuComposeListingPrefetcher.kt", l = {128}, m = "consumeRaw", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeListingPrefetcher$consumeRaw$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35405a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f35406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeListingPrefetcher$consumeRaw$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f35406c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f35407d |= Integer.MIN_VALUE;
        return this.f35406c.a(null, this);
    }
}
