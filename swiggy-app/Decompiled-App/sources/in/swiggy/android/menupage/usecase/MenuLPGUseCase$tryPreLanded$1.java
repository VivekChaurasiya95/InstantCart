package in.swiggy.android.menupage.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.usecase.MenuLPGUseCase", f = "MenuLPGUseCase.kt", l = {146}, m = "tryPreLanded", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuLPGUseCase$tryPreLanded$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56692a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.menupage.lpg.d f56693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.repositories.cart.interfaces.cart.a f56694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f56695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f56696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56697g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuLPGUseCase$tryPreLanded$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56696f = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56695e = obj;
        this.f56697g |= Integer.MIN_VALUE;
        return this.f56696f.f(null, null, null, this);
    }
}
