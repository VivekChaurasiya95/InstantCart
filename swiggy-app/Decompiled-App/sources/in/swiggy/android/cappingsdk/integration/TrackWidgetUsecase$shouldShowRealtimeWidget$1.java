package in.swiggy.android.cappingsdk.integration;

import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.integration.TrackWidgetUsecase", f = "TrackWidgetUsecase.kt", l = {21}, m = "shouldShowRealtimeWidget", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackWidgetUsecase$shouldShowRealtimeWidget$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30938a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f30939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30940d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackWidgetUsecase$shouldShowRealtimeWidget$1(b bVar, d dVar) {
        super(dVar);
        this.f30939c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f30940d |= Integer.MIN_VALUE;
        return this.f30939c.b(null, null, null, this);
    }
}
