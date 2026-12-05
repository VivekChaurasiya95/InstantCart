package in.swiggy.android.discovery.shortcuts;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.discovery.shortcuts.InstamartAppShortcutUseCase", f = "InstamartAppShortcutUseCase.kt", l = {29}, m = "addInstamartShortcut", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartAppShortcutUseCase$addInstamartShortcut$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42463a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42464c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartAppShortcutUseCase$addInstamartShortcut$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f42463a = obj;
        this.f42464c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
