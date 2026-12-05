package in.swiggy.android.commonsui.utils.coil;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.utils.coil.GlideSourceFetcher", f = "GlideSourceFetcher.kt", l = {89}, m = RemoteConfigComponent.FETCH_FILE_NAME, v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GlideSourceFetcher$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f32554a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32555c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlideSourceFetcher$fetch$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f32554a = obj;
        this.f32555c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
