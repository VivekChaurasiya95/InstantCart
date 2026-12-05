package org.jsoup.select;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f90371a;
    public Pattern b;

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        String str = this.f90371a;
        return iVar2.l(str) && this.b.matcher(iVar2.c(str)).find();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("[", this.f90371a, "~=", this.b.toString(), "]");
    }
}
