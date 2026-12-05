package in.swiggy.android.utils.croutons;

import in.swiggy.android.overlays.network.h;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.utils.croutons.OverlaysCroutonSnowflakeLogger", f = "OverlaysCroutonSnowflakeLogger.kt", l = {26}, m = "logOverlaysApiResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f68006a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f68007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlaysCroutonSnowflakeLogger$logOverlaysApiResponse$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f68007c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f68008d |= Integer.MIN_VALUE;
        return this.f68007c.a(null, this);
    }
}
