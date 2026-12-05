package in.swiggy.android.dochatbot.viewmodels;

import androidx.lifecycle.MutableLiveData;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$handleApiError$3", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$handleApiError$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45593a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$handleApiError$3(x xVar, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45593a = xVar;
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$handleApiError$3(this.f45593a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$handleApiError$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x xVar = this.f45593a;
        in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
        MutableLiveData mutableLiveData = xVar.e1;
        String strValueOf = String.valueOf(mutableLiveData.getValue());
        in.swiggy.android.donetwork.repositories.b bVar = xVar.f45691m;
        String str = bVar.f47197a;
        h hVar = this.b;
        String strValueOf2 = String.valueOf(hVar != null ? (String) hVar.f45650c.b : null);
        long j2 = xVar.X1;
        String str2 = xVar.f45689k;
        String str3 = xVar.t;
        if (str3 == null) {
            str3 = "";
        }
        int size = xVar.V3().size() - 1;
        switch (fVarT3.f45521a) {
            case 0:
                str.getClass();
                str2.getClass();
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("error_message", "A network error occurred. Please check your connection."), new Pair("conversation_id", strValueOf), new Pair("parent_message_id", str), new Pair("parent_message", strValueOf2), new Pair("parent_message_timestamp", String.valueOf(j2)))));
                string.getClass();
                obj2 = "parent_message_timestamp";
                fVarT3.b.a(fVarT3.b.s(str2, "message", "error-screen", size + 1, string, p0.c()));
                break;
            default:
                str.getClass();
                str2.getClass();
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("error_message", "A network error occurred. Please check your connection."), new Pair("conversation_id", strValueOf), new Pair("parent_message_id", str), new Pair("parent_message", strValueOf2), new Pair("parent_message_timestamp", String.valueOf(j2)))));
                string2.getClass();
                obj2 = "parent_message_timestamp";
                fVarT3.b.a(fVarT3.b.s(str2, "message", "error-screen", size + 1, string2, p0.c()));
                break;
        }
        in.swiggy.android.dochatbot.events.f fVarT4 = xVar.T3();
        String strValueOf3 = String.valueOf(mutableLiveData.getValue());
        String str4 = bVar.f47197a;
        String strValueOf4 = String.valueOf(hVar != null ? (String) hVar.f45650c.b : null);
        long j3 = xVar.X1;
        String str5 = xVar.f45689k;
        String str6 = xVar.t;
        if (str6 == null) {
            str6 = "";
        }
        int size2 = xVar.V3().size() - 1;
        switch (fVarT4.f45521a) {
            case 0:
                str5.getClass();
                String string3 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str6), new Pair("error_message", "A network error occurred. Please check your connection."), new Pair("conversation_id", strValueOf3), new Pair("parent_message_id", str4), new Pair("parent_message", strValueOf4), new Pair(obj2, String.valueOf(j3)))));
                string3.getClass();
                fVarT4.b.a(fVarT4.b.s(str5, "message", "error-retry-cta", size2 + 1, string3, p0.c()));
                break;
            default:
                str5.getClass();
                String string4 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str6), new Pair("error_message", "A network error occurred. Please check your connection."), new Pair("conversation_id", strValueOf3), new Pair("parent_message_id", str4), new Pair("parent_message", strValueOf4), new Pair(obj2, String.valueOf(j3)))));
                string4.getClass();
                fVarT4.b.a(fVarT4.b.s(str5, "message", "error-retry-cta", size2 + 1, string4, p0.c()));
                break;
        }
        return Unit.f87273a;
    }
}
