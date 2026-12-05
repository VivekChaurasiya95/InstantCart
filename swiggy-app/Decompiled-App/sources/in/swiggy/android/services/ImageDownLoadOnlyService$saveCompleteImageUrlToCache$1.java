package in.swiggy.android.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.ImageDownLoadOnlyService", f = "ImageDownLoadOnlyService.kt", l = {26}, m = "saveCompleteImageUrlToCache", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64287a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64288c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDownLoadOnlyService$saveCompleteImageUrlToCache$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64287a = obj;
        this.f64288c |= Integer.MIN_VALUE;
        return this.b.a(null, null, this);
    }
}
