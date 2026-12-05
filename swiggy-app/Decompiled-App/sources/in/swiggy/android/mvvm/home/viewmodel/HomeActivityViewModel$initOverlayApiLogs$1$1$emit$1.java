package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$initOverlayApiLogs$1$1", f = "HomeActivityViewModel.kt", l = {3139}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.overlays.network.h f57756a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f57757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$initOverlayApiLogs$1$1$emit$1(m mVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f57757c = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f57758d |= Integer.MIN_VALUE;
        return this.f57757c.b(null, this);
    }
}
