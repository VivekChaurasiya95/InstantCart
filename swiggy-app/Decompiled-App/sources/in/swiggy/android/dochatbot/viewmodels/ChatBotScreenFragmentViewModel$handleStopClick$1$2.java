package in.swiggy.android.dochatbot.viewmodels;

import androidx.databinding.ObservableArrayList;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$handleStopClick$1$2", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ChatBotScreenFragmentViewModel$handleStopClick$1$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f45598a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$handleStopClick$1$2(x xVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45598a = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ChatBotScreenFragmentViewModel$handleStopClick$1$2(this.f45598a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$handleStopClick$1$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x xVar = this.f45598a;
        in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
        String strValueOf = String.valueOf(xVar.e1.getValue());
        String str = xVar.f45691m.f47197a;
        ObservableArrayList observableArrayListV3 = xVar.V3();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : observableArrayListV3) {
            if (obj2 instanceof h) {
                arrayList.add(obj2);
            }
        }
        h hVar = (h) CollectionsKt.d0(arrayList);
        String strValueOf2 = String.valueOf(hVar != null ? (String) hVar.f45650c.b : null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = xVar.f45689k;
        String str3 = xVar.t;
        if (str3 == null) {
            str3 = "";
        }
        int i2 = fVarT3.f45521a;
        str2.getClass();
        switch (i2) {
            case 0:
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("message", strValueOf2), new Pair("conversation_id", strValueOf), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str), new Pair("message_timestamp", String.valueOf(jCurrentTimeMillis)))));
                string.getClass();
                fVarT3.b.d(fVarT3.b.s(str2, "message-bar", "stop-click", 9999, string, p0.c()));
                break;
            default:
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("message", strValueOf2), new Pair("conversation_id", strValueOf), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str), new Pair("message_timestamp", String.valueOf(jCurrentTimeMillis)))));
                string2.getClass();
                fVarT3.b.d(fVarT3.b.s(str2, "message-bar", "stop-click", 9999, string2, p0.c()));
                break;
        }
        return Unit.f87273a;
    }
}
