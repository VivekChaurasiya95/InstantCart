package in.swiggy.swiggylytics.core.eventHandler;

import in.swiggy.swiggylytics.core.impl.DefaultLogger;
import in.swiggy.swiggylytics.core.models.Batch;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/EventHandlerDispatcher;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EventHandlerDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.subjects.c f85431a;
    public final DefaultLogger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.subjects.c f85432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Batch f85433d;

    public EventHandlerDispatcher(io.reactivex.subjects.c cVar) {
        cVar.getClass();
        this.f85431a = cVar;
        this.b = new DefaultLogger();
        this.f85432c = new io.reactivex.subjects.c();
    }
}
