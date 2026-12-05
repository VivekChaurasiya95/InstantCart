package in.swiggy.android.dochatbot.events;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.fragments.j;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45521a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public f(in.swiggy.android.analytics.interfaces.a aVar, int i2) {
        this.f45521a = i2;
        switch (i2) {
            case 1:
                aVar.getClass();
                this.b = aVar;
                break;
            default:
                aVar.getClass();
                this.b = aVar;
                break;
        }
    }

    public final void a(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        int i4 = this.f45521a;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        str.getClass();
        str4.getClass();
        switch (i4) {
            case 0:
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("suggested_prompt", str), new Pair("conversation_id", str2), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str3), new Pair("widget_position", String.valueOf(i3)))));
                string.getClass();
                Map mapC = p0.c();
                aVar.d(this.b.s(str4, "suggestion-pill", "L2-click", i2 + 1, string, mapC));
                break;
            default:
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("suggested_prompt", str), new Pair("conversation_id", str2), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str3), new Pair("widget_position", String.valueOf(i3)))));
                string2.getClass();
                Map mapC2 = p0.c();
                aVar.d(this.b.s(str4, "suggestion-pill", "L2-click", i2 + 1, string2, mapC2));
                break;
        }
    }

    public final void b(String str, String str2, String str3, String str4, long j2, int i2, String str5, String str6, int i3) {
        int i4 = this.f45521a;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        switch (i4) {
            case 0:
                str3.getClass();
                str5.getClass();
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str6), new Pair("message", str4), new Pair("conversation_id", str), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str2), new Pair("parent_message_id", str3), new Pair("message_timestamp", String.valueOf(j2)), new Pair("sender", "BOT"), new Pair("response_time", String.valueOf(i2)))));
                string.getClass();
                Map mapC = p0.c();
                aVar.a(this.b.s(str5, "message", "L1-imp", i3 + 1, string, mapC));
                break;
            default:
                str3.getClass();
                str5.getClass();
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str6), new Pair("message", str4), new Pair("conversation_id", str), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str2), new Pair("parent_message_id", str3), new Pair("message_timestamp", String.valueOf(j2)), new Pair("sender", "BOT"), new Pair("response_time", String.valueOf(i2)))));
                string2.getClass();
                Map mapC2 = p0.c();
                aVar.a(this.b.s(str5, "message", "L1-imp", i3 + 1, string2, mapC2));
                break;
        }
    }

    public final void c(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        int i4 = this.f45521a;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        str.getClass();
        str4.getClass();
        switch (i4) {
            case 0:
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("suggested_prompt", str), new Pair("conversation_id", str2), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str3), new Pair("widget_position", String.valueOf(i3)))));
                string.getClass();
                aVar.a(this.b.f(i2 + 1, str4, "suggestion-pill", "L2-imp", string));
                break;
            default:
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("suggested_prompt", str), new Pair("conversation_id", str2), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str3), new Pair("widget_position", String.valueOf(i3)))));
                string2.getClass();
                aVar.a(this.b.f(i2 + 1, str4, "suggestion-pill", "L2-imp", string2));
                break;
        }
    }

    public final void d(int i2, String str, String str2, String str3, List list) {
        int i3 = this.f45521a;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        str2.getClass();
        list.getClass();
        switch (i3) {
            case 0:
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("conversation_id", str), new Pair("widget_position", String.valueOf(i2)))));
                string.getClass();
                aVar.a(this.b.s(str2, "suggestion-pill", "L1-imp", 9999, string, androidx.compose.ui.unit.a.q("suggestions", CollectionsKt.b0(list, ", ", null, null, new u(15), 30))));
                break;
            default:
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str3), new Pair("conversation_id", str), new Pair("widget_position", String.valueOf(i2)))));
                string2.getClass();
                aVar.a(this.b.s(str2, "suggestion-pill", "L1-imp", 9999, string2, androidx.compose.ui.unit.a.q("suggestions", CollectionsKt.b0(list, ", ", null, null, new j(7), 30))));
                break;
        }
    }

    public final void e(String str, String str2, String str3, String str4) {
        int i2 = this.f45521a;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        switch (i2) {
            case 0:
                str3.getClass();
                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str4), new Pair("thinking_message", str2), new Pair("conversation_id", str))));
                string.getClass();
                aVar.a(this.b.s(str3, "message", "thinking-response", 9999, string, p0.c()));
                break;
            default:
                str3.getClass();
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str4), new Pair("thinking_message", str2), new Pair("conversation_id", str))));
                string2.getClass();
                aVar.a(this.b.s(str3, "message", "thinking-response", 9999, string2, p0.c()));
                break;
        }
    }
}
