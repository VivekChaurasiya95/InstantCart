package in.swiggy.android.dochatbot.viewmodels;

import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenBindingAdapterKt", f = "ChatBotScreenBindingAdapter.kt", l = {227}, m = "animateToNextPhrase", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ChatBotScreenBindingAdapterKt$animateToNextPhrase$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f45579a;
    public DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$IntRef f45580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f45581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f45582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45583f;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f45582e = obj;
        this.f45583f |= Integer.MIN_VALUE;
        return q.a(null, null, null, this);
    }
}
