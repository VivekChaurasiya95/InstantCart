package in.swiggy.android.instamart_widgets_kit.crossitems;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.instamart_widgets_kit.crossitems.IMCrossSellPositionUseCase", f = "IMCrossSellPositionUseCase.kt", l = {Argon2Parameters.ARGON2_VERSION_13}, m = "showCrossSellAtPosition", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMCrossSellPositionUseCase$showCrossSellAtPosition$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55019a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f55020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellPositionUseCase$showCrossSellAtPosition$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f55020c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f55021d |= Integer.MIN_VALUE;
        return this.f55020c.b(0, null, this);
    }
}
