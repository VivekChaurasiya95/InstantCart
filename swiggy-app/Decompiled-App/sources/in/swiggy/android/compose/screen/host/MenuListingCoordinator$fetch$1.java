package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuListingCoordinator", f = "MenuListingDataSource.kt", l = {54, 76}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuListingCoordinator$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34461a;
    public FasterOutletBanner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pd f34463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuListingCoordinator$fetch$1(pd pdVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34463d = pdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34462c = obj;
        this.f34464e |= Integer.MIN_VALUE;
        return this.f34463d.a(null, this);
    }
}
