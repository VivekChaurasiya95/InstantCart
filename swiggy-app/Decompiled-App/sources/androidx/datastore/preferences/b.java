package androidx.datastore.preferences;

import android.content.Context;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements kotlin.properties.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10369a;
    public final androidx.datastore.core.handlers.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f10370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f10371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile androidx.datastore.preferences.core.c f10373f;

    public b(String str, androidx.datastore.core.handlers.a aVar, Function1 function1, d0 d0Var) {
        str.getClass();
        function1.getClass();
        d0Var.getClass();
        this.f10369a = str;
        this.b = aVar;
        this.f10370c = function1;
        this.f10371d = d0Var;
        this.f10372e = new Object();
    }

    @Override // kotlin.properties.d
    public final Object getValue(Object obj, k kVar) {
        androidx.datastore.preferences.core.c cVar;
        Context context = (Context) obj;
        context.getClass();
        kVar.getClass();
        androidx.datastore.preferences.core.c cVar2 = this.f10373f;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this.f10372e) {
            try {
                if (this.f10373f == null) {
                    final Context applicationContext = context.getApplicationContext();
                    androidx.datastore.core.handlers.a aVar = this.b;
                    Function1 function1 = this.f10370c;
                    applicationContext.getClass();
                    this.f10373f = androidx.datastore.preferences.core.d.a(aVar, (List) function1.invoke(applicationContext), this.f10371d, new Function0<File>() { // from class: androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$getValue$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Context context2 = applicationContext;
                            context2.getClass();
                            String str = this.f10369a;
                            str.getClass();
                            return m.i(context2, str.concat(".preferences_pb"));
                        }
                    });
                }
                cVar = this.f10373f;
                cVar.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
