package in.swiggy.android.overlay.handler;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCaseHandler", f = "OverlayUseCaseHandler.kt", l = {ModuleDescriptor.MODULE_VERSION, 127}, m = "initFetchOverlay", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayUseCaseHandler$initFetchOverlay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.overlay.data.e f61283a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f61285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCaseHandler$initFetchOverlay$1(e eVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61285d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61284c = obj;
        this.f61286e |= Integer.MIN_VALUE;
        return this.f61285d.d(null, this);
    }
}
