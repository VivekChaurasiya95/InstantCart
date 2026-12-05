package org.apache.xml.security.c14n.implementations;

import org.w3c.dom.Attr;

/* JADX INFO: loaded from: classes8.dex */
class NameSpaceSymbEntry implements Cloneable {
    String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f89069c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f89071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Attr f89072f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f89068a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f89070d = null;

    public NameSpaceSymbEntry(String str, Attr attr, boolean z, String str2) {
        this.f89069c = str;
        this.f89071e = z;
        this.f89072f = attr;
        this.b = str2;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
