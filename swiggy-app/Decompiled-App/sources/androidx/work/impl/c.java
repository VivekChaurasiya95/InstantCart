package androidx.work.impl;

import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12500a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f12502d;

    public /* synthetic */ c(e eVar, ArrayList arrayList, String str) {
        this.f12501c = eVar;
        this.f12502d = arrayList;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f12500a;
        Serializable serializable = this.f12502d;
        String str = this.b;
        Object obj = this.f12501c;
        switch (i2) {
            case 0:
                WorkDatabase workDatabase = ((e) obj).f12581e;
                ((ArrayList) serializable).addAll(workDatabase.E().A(str));
                return workDatabase.D().j(str);
            default:
                in.swiggy.android.feature.logging.a aVar = (in.swiggy.android.feature.logging.a) obj;
                Throwable th = (Throwable) serializable;
                str.getClass();
                th.getClass();
                HashMap map = new HashMap();
                map.put("tag", str);
                String message = th.getMessage();
                if (message != null) {
                    map.put("message", message);
                }
                int iB = (int) ((in.swiggy.android.config.c) aVar.b).b("new_relic_exception_trace_size", 256L);
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                map.put("trace", stackTraceString.substring(0, Math.min(stackTraceString.length(), iB)));
                aVar.f49536a.a("global_exception", map);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(in.swiggy.android.feature.logging.a aVar, String str, Throwable th) {
        this.f12501c = aVar;
        this.b = str;
        this.f12502d = th;
    }
}
