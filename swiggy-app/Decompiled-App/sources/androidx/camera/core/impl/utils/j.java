package androidx.camera.core.impl.utils;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enumeration f1607a;

    public j(k kVar) {
        this.f1607a = Collections.enumeration(kVar.f1612a);
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f1607a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        return new HashMap((Map) this.f1607a.nextElement());
    }
}
