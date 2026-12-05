package androidx.datastore.core;

import com.appsflyer.attribution.RequestError;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, RequestError.NO_DEV_KEY}, m = "lock")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SingleProcessCoordinator$lock$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10287a;
    public kotlinx.coroutines.sync.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f10289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10290e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleProcessCoordinator$lock$1(t tVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10289d = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10288c = obj;
        this.f10290e |= Integer.MIN_VALUE;
        return this.f10289d.b(null, this);
    }
}
