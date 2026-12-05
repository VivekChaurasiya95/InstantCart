package androidx.datastore;

import android.content.Context;
import androidx.appcompat.app.w;
import androidx.datastore.core.g;
import androidx.datastore.core.k;
import in.swiggy.dls.componentkit.view.recycler.c;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.properties.d;
import kotlinx.coroutines.d0;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f10151a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f10152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10153d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile k f10154e;

    public b(w wVar, Function1 function1, d0 d0Var) {
        this.f10151a = wVar;
        this.b = function1;
        this.f10152c = d0Var;
    }

    @Override // kotlin.properties.d
    public final Object getValue(Object obj, kotlin.reflect.k kVar) {
        k kVar2;
        Context context = (Context) obj;
        context.getClass();
        kVar.getClass();
        k kVar3 = this.f10154e;
        if (kVar3 != null) {
            return kVar3;
        }
        synchronized (this.f10153d) {
            try {
                if (this.f10154e == null) {
                    final Context applicationContext = context.getApplicationContext();
                    androidx.datastore.core.okio.b bVar = new androidx.datastore.core.okio.b(o.SYSTEM, this.f10151a, new Function0<e0>(applicationContext, this) { // from class: androidx.datastore.DataStoreSingletonDelegate$getValue$1$1
                        public final /* synthetic */ Context b;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String str = e0.b;
                            Context context2 = this.b;
                            context2.getClass();
                            String absolutePath = m.i(context2, "user-info").getAbsolutePath();
                            absolutePath.getClass();
                            return c.f(absolutePath, false);
                        }
                    });
                    Function1 function1 = this.b;
                    applicationContext.getClass();
                    this.f10154e = g.a(bVar, null, (List) function1.invoke(applicationContext), this.f10152c);
                }
                kVar2 = this.f10154e;
                kVar2.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar2;
    }
}
