package in.swiggy.android.dagger;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1", f = "MenuComposeEntryDI.kt", l = {1747}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f39295a;
    public final /* synthetic */ d9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeEntryDI$providesMenuProgressiveProfilingDataSource$1$fetch$1(d9 d9Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = d9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f39295a = obj;
        this.f39296c |= Integer.MIN_VALUE;
        return this.b.a(null, null, this);
    }
}
