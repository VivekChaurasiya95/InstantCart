package in.swiggy.android.dochatbot.viewmodels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel", f = "ChatBotScreenFragmentViewModel.kt", l = {776}, m = "handleInitialSuggestionsResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f45595a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f45596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$handleInitialSuggestionsResponse$1(x xVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f45596c = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f45597d |= Integer.MIN_VALUE;
        return this.f45596c.X3(null, false, this);
    }
}
