package coil.intercept;

import coil.request.k;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {ModuleDescriptor.MODULE_VERSION, 126, 144}, m = "execute")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptor$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f13226a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$ObjectRef f13229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ref$ObjectRef f13230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ref$ObjectRef f13231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ref$ObjectRef f13232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f13233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f13234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13235k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f13234j = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13233i = obj;
        this.f13235k |= Integer.MIN_VALUE;
        return b.b(this.f13234j, null, null, null, null, this);
    }
}
