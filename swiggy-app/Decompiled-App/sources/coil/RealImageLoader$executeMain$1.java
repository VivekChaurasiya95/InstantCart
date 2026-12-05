package coil;

import android.graphics.Bitmap;
import coil.request.k;
import coil.request.r;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.RealImageLoader", f = "RealImageLoader.kt", l = {157, 168, 172}, m = "executeMain")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RealImageLoader$executeMain$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f12969a;
    public r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f12970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f12971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f12972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f12973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f12974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12975h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealImageLoader$executeMain$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f12974g = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12973f = obj;
        this.f12975h |= Integer.MIN_VALUE;
        return g.a(this.f12974g, null, 0, this);
    }
}
