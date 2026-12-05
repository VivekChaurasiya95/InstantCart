package org.jose4j.jwx;

import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f90246a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f90247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f90248d;

    public final String a() {
        if (this.f90247c == null) {
            Map map = this.b;
            StringWriter stringWriter = new StringWriter();
            try {
                h.M(map, stringWriter);
                this.f90247c = stringWriter.toString();
            } catch (IOException e2) {
                kotlinx.io.a.n(e2);
                return null;
            }
        }
        return this.f90247c;
    }

    public final String b(String str) {
        return (String) this.b.get(str);
    }

    public final void c(String str, Serializable serializable) {
        this.b.put(str, serializable);
        this.f90247c = null;
        this.f90248d = null;
    }
}
