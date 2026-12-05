package in.swiggy.android.dagger;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1", f = "MenuComposeEntryDI.kt", l = {1747}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39292a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c9 f39293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1(c9 c9Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f39293c = c9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f39294d |= Integer.MIN_VALUE;
        return this.f39293c.a(null, null, this);
    }
}
