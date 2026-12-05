package in.swiggy.android.widget.background.layout.compose.factory;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutAssetPreloader", f = "BackgroundLayoutAssetPreloader.kt", l = {186}, m = "preloadImage", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class BackgroundLayoutAssetPreloader$preloadImage$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f68963a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68964c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundLayoutAssetPreloader$preloadImage$1(c cVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f68963a = obj;
        this.f68964c |= Integer.MIN_VALUE;
        return c.a(this.b, null, this);
    }
}
