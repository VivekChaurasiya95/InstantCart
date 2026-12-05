package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.work.impl.model.m;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f16715a;
    public final com.facebook.applinks.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f16716c;

    public e(Context context, com.facebook.applinks.c cVar) {
        m mVar = new m(context, 8);
        this.f16716c = new HashMap();
        this.f16715a = mVar;
        this.b = cVar;
    }

    public final synchronized g a(String str) {
        if (this.f16716c.containsKey(str)) {
            return (g) this.f16716c.get(str);
        }
        CctBackendFactory cctBackendFactoryC = this.f16715a.c(str);
        if (cctBackendFactoryC == null) {
            return null;
        }
        com.facebook.applinks.c cVar = this.b;
        g gVarCreate = cctBackendFactoryC.create(new b((Context) cVar.b, (com.google.android.datatransport.runtime.time.a) cVar.f16241c, (com.google.android.datatransport.runtime.time.a) cVar.f16242d, str));
        this.f16716c.put(str, gVarCreate);
        return gVarCreate;
    }
}
