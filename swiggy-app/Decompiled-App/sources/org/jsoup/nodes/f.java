package org.jsoup.nodes;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Entities$EscapeMode f90270a;
    public Charset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ThreadLocal f90271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Entities$CoreCharset f90272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f90273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f90274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Document$OutputSettings$Syntax f90275g;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final f clone() {
        try {
            f fVar = (f) super.clone();
            String strName = this.b.name();
            fVar.getClass();
            fVar.b = Charset.forName(strName);
            fVar.f90270a = Entities$EscapeMode.valueOf(this.f90270a.name());
            return fVar;
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }
}
