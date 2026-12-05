package in.swiggy.android.dagger;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "MenuComposeEntryDI.kt", l = {219}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f39283a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.ui.j f39284c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeEntryDI$providesMenuExpiredOfferNavigator$1$open$1$invokeSuspend$$inlined$mapNotNull$1$2$1(androidx.navigation3.ui.j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f39284c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f39283a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f39284c.emit(null, this);
    }
}
