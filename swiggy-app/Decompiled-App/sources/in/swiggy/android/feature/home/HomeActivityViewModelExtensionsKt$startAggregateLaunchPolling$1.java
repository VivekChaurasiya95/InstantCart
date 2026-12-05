package in.swiggy.android.feature.home;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.tejas.oldapi.network.requests.e;
import in.swiggy.android.tejas.oldapi.network.responses.handlers.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeActivityViewModelExtensionsKt", f = "HomeActivityViewModelExtensions.kt", l = {33, 67, 72, 78}, m = "startAggregateLaunchPolling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeActivityViewModelExtensionsKt$startAggregateLaunchPolling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f48936a;
    public in.swiggy.android.tejas.oldapi.network.responses.handlers.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f48937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f48938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f48939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.nudgeFramework.d f48940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f48941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f48942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f48943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f48944j;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48943i = obj;
        this.f48944j |= Integer.MIN_VALUE;
        return a.b(null, null, null, null, false, null, null, this);
    }
}
