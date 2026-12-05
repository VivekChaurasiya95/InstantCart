package in.swiggy.android.feature.dynamicAppIcon;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dynamicAppIcon.AppIconController", f = "AppIconController.kt", l = {647}, m = "recoverIfToggleInterrupted", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppIconController$recoverIfToggleInterrupted$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f48599a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f48600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconController$recoverIfToggleInterrupted$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48600c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f48601d |= Integer.MIN_VALUE;
        return this.f48600c.q(this);
    }
}
