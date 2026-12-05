package in.swiggy.android.overlays;

import android.view.View;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.NewOverlayCroutonUIService", f = "NewOverlayCroutonUIService.kt", l = {69}, m = "animateAndHide", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NewOverlayCroutonUIService$animateAndHide$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f61337a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f61338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewOverlayCroutonUIService$animateAndHide$1(b bVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61338c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f61339d |= Integer.MIN_VALUE;
        return this.f61338c.a(this);
    }
}
