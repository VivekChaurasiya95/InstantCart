package in.swiggy.android.accounts.components.ui.screen;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.components.ui.screen.AccountScreenKt$AccountScreen$4$1$1", f = "AccountScreen.kt", l = {195}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AccountScreenKt$AccountScreen$4$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f29486a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29487c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountScreenKt$AccountScreen$4$1$1$emit$1(p pVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.b = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f29486a = obj;
        this.f29487c |= Integer.MIN_VALUE;
        return this.b.b(false, this);
    }
}
