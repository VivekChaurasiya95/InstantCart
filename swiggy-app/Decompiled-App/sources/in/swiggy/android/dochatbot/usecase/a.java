package in.swiggy.android.dochatbot.usecase;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dochatbot.events.f;
import in.swiggy.android.dochatbot.model.MessageType;
import in.swiggy.android.dochatbot.model.e;
import in.swiggy.android.dochatbot.viewmodels.h;
import in.swiggy.android.donetwork.repositories.b;
import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableArrayList f45562a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f45563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f45564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f45567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f45568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BusinessLine f45569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f45570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f45571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f45572l;

    public a(ObservableArrayList observableArrayList, b bVar, ObservableInt observableInt, f fVar, String str, String str2, k kVar, c cVar, BusinessLine businessLine, in.swiggy.android.analytics.newrelic.b bVar2, j jVar, i iVar) {
        bVar.getClass();
        observableInt.getClass();
        str.getClass();
        kVar.getClass();
        cVar.getClass();
        businessLine.getClass();
        bVar2.getClass();
        this.f45562a = observableArrayList;
        this.b = bVar;
        this.f45563c = observableInt;
        this.f45564d = fVar;
        this.f45565e = str;
        this.f45566f = str2;
        this.f45567g = kVar;
        this.f45568h = cVar;
        this.f45569i = businessLine;
        this.f45570j = bVar2;
        this.f45571k = jVar;
        this.f45572l = iVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(boolean z, in.swiggy.android.dochatbot.model.b bVar, Function0 function0) {
        ObservableArrayList observableArrayList = this.f45562a;
        if (CollectionsKt.d0(observableArrayList) instanceof in.swiggy.android.dochatbot.viewmodels.a) {
            observableArrayList.remove(observableArrayList.size() - 1);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof h) {
                arrayList.add(obj);
            }
        }
        h hVar = (h) CollectionsKt.d0(arrayList);
        if (hVar != null) {
        }
        observableArrayList.add(new in.swiggy.android.dochatbot.viewmodels.j(bVar, this.f45567g, this.f45568h, this.f45569i, this.f45570j, z, function0, this.f45571k, this.f45572l));
        int size = observableArrayList.size() - 1;
        ObservableInt observableInt = this.f45563c;
        observableInt.f(size);
        observableInt.b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(String str, e eVar) {
        ObservableArrayList observableArrayList = this.f45562a;
        if (CollectionsKt.d0(observableArrayList) instanceof in.swiggy.android.dochatbot.viewmodels.a) {
            observableArrayList.remove(observableArrayList.size() - 1);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof h) {
                arrayList.add(obj);
            }
        }
        h hVar = (h) CollectionsKt.d0(arrayList);
        if (hVar != null) {
        }
        h hVar2 = new h(eVar, true);
        observableArrayList.add(hVar2);
        this.f45563c.f(observableArrayList.size() - 1);
        b bVar = this.b;
        String str2 = bVar.b;
        String str3 = bVar.f47197a;
        String strValueOf = String.valueOf(hVar2.f45650c.b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = MessageType.USER.toString();
        int size = observableArrayList.size();
        f fVar = this.f45564d;
        int i2 = fVar.f45521a;
        String str4 = this.f45565e;
        String str5 = this.f45566f;
        string.getClass();
        str4.getClass();
        switch (i2) {
            case 0:
                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("message", strValueOf), new Pair("conversation_id", str), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str3), new Pair("parent_message_id", str2), new Pair("message_timestamp", String.valueOf(jCurrentTimeMillis)), new Pair("sender", string))));
                string2.getClass();
                fVar.b.a(fVar.b.s(str4, "message", "L1-imp", size, string2, p0.c()));
                break;
            default:
                String string3 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str5), new Pair("message", strValueOf), new Pair("conversation_id", str), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str3), new Pair("parent_message_id", str2), new Pair("message_timestamp", String.valueOf(jCurrentTimeMillis)), new Pair("sender", string))));
                string3.getClass();
                fVar.b.a(fVar.b.s(str4, "message", "L1-imp", size, string3, p0.c()));
                break;
        }
    }
}
