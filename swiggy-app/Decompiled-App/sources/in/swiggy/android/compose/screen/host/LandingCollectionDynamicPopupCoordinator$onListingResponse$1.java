package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionDynamicPopupCoordinator", f = "LandingCollectionDynamicPopupCoordinator.kt", l = {31, 32}, m = "onListingResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LandingCollectionDynamicPopupCoordinator$onListingResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33980a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.f f33981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f33985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u5 f33986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33987i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionDynamicPopupCoordinator$onListingResponse$1(u5 u5Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33986h = u5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33985g = obj;
        this.f33987i |= Integer.MIN_VALUE;
        return this.f33986h.a(null, null, false, null, this);
    }
}
