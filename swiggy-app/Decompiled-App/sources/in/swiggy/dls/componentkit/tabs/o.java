package in.swiggy.dls.componentkit.tabs;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82168a;
    public final com.google.net.cronet.okhttptransport.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f82169c;

    public o(String str, com.google.net.cronet.okhttptransport.b bVar, com.google.net.cronet.okhttptransport.b bVar2) {
        str.getClass();
        this.f82168a = str;
        this.b = bVar;
        this.f82169c = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return Intrinsics.e(this.f82168a, oVar.f82168a) && this.b == oVar.b && this.f82169c == oVar.f82169c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82169c.hashCode() + ((this.b.hashCode() + (this.f82168a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TextProperties(text=" + this.f82168a + ", textColor=" + this.b + ", textStyle=" + this.f82169c + ")";
    }
}
