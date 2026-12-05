package in.swiggy.android.dagger;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import in.swiggy.android.compose.screen.host.qd;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuListingDataSource$1", f = "MenuComposeEntryDI.kt", l = {1468, 1487, 1496}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qd f39285a;
    public PostableMenuRequest b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f39286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f39287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f39289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f39290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f39291h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1(y8 y8Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f39290g = y8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f39289f = obj;
        this.f39291h |= Integer.MIN_VALUE;
        return this.f39290g.a(null, this);
    }
}
