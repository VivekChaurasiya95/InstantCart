package in.swiggy.swiggylytics.core.models;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.swiggy.swiggylytics.core.utils.NetworkUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class Batch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f85615a;
    public boolean b = false;

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.models.Batch$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes8.dex */
    class AnonymousClass1 extends TypeToken<List<Event>> {
    }

    public Batch(ArrayList arrayList) {
        this.f85615a = arrayList;
    }

    public final String a() {
        Gson gsonA = NetworkUtils.a();
        Type type = new AnonymousClass1().getType();
        ArrayList arrayList = this.f85615a;
        return gsonA == null ? gsonA.toJson(arrayList, type) : GsonInstrumentation.toJson(gsonA, arrayList, type);
    }

    public final boolean b() {
        Iterator it = this.f85615a.iterator();
        while (it.hasNext()) {
            if (((Event) it.next()).m()) {
                return true;
            }
        }
        return false;
    }

    public final void c(boolean z) {
        Iterator it = this.f85615a.iterator();
        while (it.hasNext()) {
            ((Event) it.next()).p(z);
        }
    }

    public final String toString() {
        Gson gsonA = NetworkUtils.a();
        return gsonA == null ? gsonA.toJson(this) : GsonInstrumentation.toJson(gsonA, this);
    }
}
