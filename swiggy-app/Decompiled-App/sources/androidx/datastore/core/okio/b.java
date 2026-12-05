package androidx.datastore.core.okio;

import androidx.appcompat.app.w;
import androidx.datastore.core.t;
import androidx.datastore.core.v;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedHashSet f10348f = new LinkedHashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.moengage.core.internal.utils.a f10349g = new com.moengage.core.internal.utils.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f10350a;
    public final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f10351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f10352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f10353e;

    public b(o oVar, w wVar, Function0 function0) {
        oVar.getClass();
        this.f10350a = oVar;
        this.b = wVar;
        this.f10351c = OkioStorage$1.b;
        this.f10352d = function0;
        this.f10353e = LazyKt.lazy(new Function0<e0>() { // from class: androidx.datastore.core.okio.OkioStorage$canonicalPath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Function0 function1 = this.b.f10352d;
                e0 e0Var = (e0) function1.invoke();
                e0Var.getClass();
                if (okio.internal.c.a(e0Var) != -1) {
                    return in.swiggy.dls.componentkit.view.recycler.c.f(e0Var.f88826a.u(), true);
                }
                com.google.gson.internal.c.m("OkioStorage requires absolute paths, but did not get an absolute path from producePath = ", function1, ", instead got ", e0Var);
                return null;
            }
        });
    }

    @Override // androidx.datastore.core.v
    public final androidx.datastore.core.w a() {
        String strU = ((e0) this.f10353e.getF87262a()).f88826a.u();
        synchronized (f10349g) {
            LinkedHashSet linkedHashSet = f10348f;
            if (linkedHashSet.contains(strU)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strU + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            linkedHashSet.add(strU);
        }
        return new c(this.f10350a, (e0) this.f10353e.getF87262a(), this.b, (t) this.f10351c.invoke((e0) this.f10353e.getF87262a(), this.f10350a), new OkioStorage$createConnection$2(this));
    }
}
