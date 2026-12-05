package in.swiggy.android.commons.utils.gson;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Gson f31976a;

    public final Object a(String str, Class cls) {
        Gson gson = this.f31976a;
        return gson == null ? gson.fromJson(str, cls) : GsonInstrumentation.fromJson(gson, str, cls);
    }

    public final Object b(String str, Type type) {
        Gson gson = this.f31976a;
        return gson == null ? gson.fromJson(str, type) : GsonInstrumentation.fromJson(gson, str, type);
    }

    public final String c(Object obj) {
        Gson gson = this.f31976a;
        return gson == null ? gson.toJson(obj) : GsonInstrumentation.toJson(gson, obj);
    }

    public final String d(Object obj) {
        Gson gson = this.f31976a;
        return gson == null ? gson.toJson(obj) : GsonInstrumentation.toJson(gson, obj);
    }
}
