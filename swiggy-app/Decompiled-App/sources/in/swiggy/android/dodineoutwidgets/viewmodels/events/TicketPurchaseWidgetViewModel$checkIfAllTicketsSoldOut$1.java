package in.swiggy.android.dodineoutwidgets.viewmodels.events;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodineoutwidgets.viewmodels.events.TicketPurchaseWidgetViewModel", f = "TicketPurchaseWidgetViewModel.kt", l = {294}, m = "checkIfAllTicketsSoldOut", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46728a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46729c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketPurchaseWidgetViewModel$checkIfAllTicketsSoldOut$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46728a = obj;
        this.f46729c |= Integer.MIN_VALUE;
        return c.F0(this.b, null, this);
    }
}
