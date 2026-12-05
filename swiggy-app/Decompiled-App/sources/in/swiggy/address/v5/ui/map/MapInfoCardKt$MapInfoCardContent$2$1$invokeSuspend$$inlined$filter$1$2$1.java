package in.swiggy.address.v5.ui.map;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2", f = "MapInfoCard.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f29121a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.ui.j f29122c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapInfoCardKt$MapInfoCardContent$2$1$invokeSuspend$$inlined$filter$1$2$1(androidx.navigation3.ui.j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f29122c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f29121a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f29122c.emit(null, this);
    }
}
