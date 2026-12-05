package in.swiggy.android.ondevicellm.food;

import com.google.mlkit.genai.common.GenAiException;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.food.MenuCurationClient", f = "MenuCurationClient.kt", l = {GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED}, m = "curate-BWLJW6A", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuCurationClient$curate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f61107a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f61109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f61110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61111f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCurationClient$curate$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61110e = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61109d = obj;
        this.f61111f |= Integer.MIN_VALUE;
        Serializable serializableA = this.f61110e.a(null, null, 0, this);
        return serializableA == CoroutineSingletons.COROUTINE_SUSPENDED ? serializableA : new Result(serializableA);
    }
}
