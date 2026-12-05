package in.swiggy.android.compose.screen.host;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionNavEntry", f = "LandingCollectionNavEntry.kt", l = {518}, m = "launchDynamicPopup", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LandingCollectionNavEntry$launchDynamicPopup$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.f f34030a;
    public AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f34032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34033e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionNavEntry$launchDynamicPopup$1(l6 l6Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f34032d = l6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34031c = obj;
        this.f34033e |= Integer.MIN_VALUE;
        return l6.b(this.f34032d, null, null, this);
    }
}
