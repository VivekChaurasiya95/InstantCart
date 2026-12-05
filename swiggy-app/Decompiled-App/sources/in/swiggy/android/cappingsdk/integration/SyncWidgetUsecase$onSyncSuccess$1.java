package in.swiggy.android.cappingsdk.integration;

import com.swiggy.sand.frequency.frequencyservice.v1.EntityCap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.integration.SyncWidgetUsecase", f = "SyncWidgetUsecase.kt", l = {75, 83}, m = "onSyncSuccess", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SyncWidgetUsecase$onSyncSuccess$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f30929a;
    public EntityCap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f30931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f30932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30933f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWidgetUsecase$onSyncSuccess$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f30932e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30931d = obj;
        this.f30933f |= Integer.MIN_VALUE;
        return this.f30932e.b(null, this);
    }
}
