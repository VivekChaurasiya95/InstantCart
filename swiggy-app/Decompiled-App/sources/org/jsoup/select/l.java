package org.jsoup.select;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90375a;
    public Pattern b;

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        switch (this.f90375a) {
            case 0:
                Pattern pattern = this.b;
                iVar2.getClass();
                StringBuilder sbA = org.jsoup.internal.b.a();
                coil3.svg.internal.a.Y(new in.swiggy.dls.dodigitalmenu.databinding.f(sbA), iVar2);
                return pattern.matcher(org.jsoup.internal.b.g(sbA).trim()).find();
            default:
                return this.b.matcher(iVar2.G()).find();
        }
    }

    public final String toString() {
        switch (this.f90375a) {
            case 0:
                return ":matches(" + this.b + ")";
            default:
                return ":matchesOwn(" + this.b + ")";
        }
    }
}
