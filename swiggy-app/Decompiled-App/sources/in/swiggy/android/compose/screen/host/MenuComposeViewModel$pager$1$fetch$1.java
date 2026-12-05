package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$pager$1", f = "MenuComposeViewModel.kt", l = {350, 411}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeViewModel$pager$1$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34381a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ob f34384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$pager$1$fetch$1(ob obVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34384e = obVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34383d = obj;
        this.f34385f |= Integer.MIN_VALUE;
        return this.f34384e.a(null, this);
    }
}
