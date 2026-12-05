package com.google.android.datatransport.runtime;

import android.content.Context;
import androidx.work.impl.model.z;
import com.google.android.datatransport.cct.internal.t;
import defpackage.w;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile k f16767e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.time.a f16768a;
    public final com.google.android.datatransport.runtime.time.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.scheduling.a f16769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f16770d;

    public r(com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, com.google.android.datatransport.runtime.scheduling.a aVar3, t tVar, androidx.work.impl.model.o oVar) {
        this.f16768a = aVar;
        this.b = aVar2;
        this.f16769c = aVar3;
        this.f16770d = tVar;
        ((Executor) oVar.b).execute(new defpackage.i(oVar, 14));
    }

    public static r a() {
        k kVar = f16767e;
        if (kVar != null) {
            return (r) kVar.f16757g.get();
        }
        defpackage.e.f("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (f16767e == null) {
            synchronized (r.class) {
                try {
                    if (f16767e == null) {
                        androidx.compose.ui.text.font.a aVar = new androidx.compose.ui.text.font.a();
                        context.getClass();
                        aVar.f8412a = context;
                        f16767e = aVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final p c(com.google.android.datatransport.cct.a aVar) {
        byte[] bytes;
        Set setUnmodifiableSet = aVar instanceof com.google.android.datatransport.cct.a ? Collections.unmodifiableSet(com.google.android.datatransport.cct.a.f16612d) : Collections.singleton(new com.google.android.datatransport.c("proto"));
        z zVarA = j.a();
        aVar.getClass();
        zVarA.b = "cct";
        String str = aVar.f16615a;
        String str2 = aVar.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = w.n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        zVarA.f12685c = bytes;
        return new p(setUnmodifiableSet, zVarA.e(), this);
    }
}
