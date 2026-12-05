package in.swiggy.android.dodineoutwidgets.viewmodels.events;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.events.TicketPurchaseWidgetViewModel", f = "TicketPurchaseWidgetViewModel.kt", l = {337}, m = "getTicketsSyncedWithLocalCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f46730a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f46731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f46732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketPurchaseWidgetViewModel$getTicketsSyncedWithLocalCart$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f46732d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46731c = obj;
        this.f46733e |= Integer.MIN_VALUE;
        return c.I0(this.f46732d, null, false, this);
    }
}
