package in.swiggy.android.mvvm.home.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.services.HomeActivityUIComponentService", f = "HomeActivityUIComponentService.kt", l = {1130, 1132}, m = "addLoggedInShortcuts", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeActivityUIComponentService$addLoggedInShortcuts$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57628a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57629c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityUIComponentService$addLoggedInShortcuts$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f57628a = obj;
        this.f57629c |= Integer.MIN_VALUE;
        return this.b.c(this);
    }
}
