package in.swiggy.android.dochatbot.viewmodels;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$onTryAgain$2", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$onTryAgain$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45611a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$onTryAgain$2(x xVar, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45611a = xVar;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$onTryAgain$2(this.f45611a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$onTryAgain$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x xVar = this.f45611a;
        in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
        String strValueOf = String.valueOf(xVar.e1.getValue());
        String str = xVar.f45691m.f47197a;
        String strValueOf2 = String.valueOf(this.b.f45650c.b);
        long j2 = xVar.X1;
        String str2 = xVar.f45689k;
        String str3 = xVar.t;
        if (str3 == null) {
            str3 = "";
        }
        int size = xVar.V3().size() - 1;
        switch (fVarT3.f45521a) {
            case 0:
                str2.getClass();
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("error_message", "A network error occurred. Please check your connection."), new Pair("conversation_id", strValueOf), new Pair("parent_message_id", str), new Pair("parent_message", strValueOf2), new Pair("parent_message_timestamp", String.valueOf(j2)))));
                string.getClass();
                fVarT3.b.d(fVarT3.b.s(str2, "message", "error-retry-cta", size + 1, string, p0.c()));
                break;
            default:
                str2.getClass();
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("error_message", "A network error occurred. Please check your connection."), new Pair("conversation_id", strValueOf), new Pair("parent_message_id", str), new Pair("parent_message", strValueOf2), new Pair("parent_message_timestamp", String.valueOf(j2)))));
                string2.getClass();
                fVarT3.b.d(fVarT3.b.s(str2, "message", "error-retry-cta", size + 1, string2, p0.c()));
                break;
        }
        return Unit.f87273a;
    }
}
