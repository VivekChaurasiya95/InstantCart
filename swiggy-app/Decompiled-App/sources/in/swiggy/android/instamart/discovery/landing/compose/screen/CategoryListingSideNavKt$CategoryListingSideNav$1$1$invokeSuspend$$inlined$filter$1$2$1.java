package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2", f = "CategoryListingSideNav.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f53539a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.crouton.compose.g f53540c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryListingSideNavKt$CategoryListingSideNav$1$1$invokeSuspend$$inlined$filter$1$2$1(in.swiggy.android.imCart.crouton.compose.g gVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f53540c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f53539a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f53540c.emit(null, this);
    }
}
