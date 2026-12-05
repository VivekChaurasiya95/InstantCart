package in.swiggy.android.dagger;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2", f = "LandingCollectionEntryDIModule.kt", l = {225}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f39278a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.ui.j f39279c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionEntryDIModule$providesLandingCollectionOfferPopupCtaSource$lambda$0$$inlined$mapNotNull$1$2$1(androidx.navigation3.ui.j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f39279c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f39278a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f39279c.emit(null, this);
    }
}
