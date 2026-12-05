package in.swiggy.android.commons.utils.imageutil;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31984a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f31986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31987e;

    public d(String str, String str2, String str3, LinkedHashSet linkedHashSet, String str4) {
        this.f31984a = str;
        this.b = str2;
        this.f31985c = str3;
        this.f31986d = linkedHashSet;
        this.f31987e = str4;
    }

    public final String a() {
        return this.f31985c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f31987e;
    }

    public final String d() {
        return this.f31984a;
    }

    public final Set e() {
        return this.f31986d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f31984a.equals(dVar.f31984a) && this.b.equals(dVar.b) && this.f31985c.equals(dVar.f31985c) && this.f31986d.equals(dVar.f31986d) && this.f31987e.equals(dVar.f31987e);
    }

    public final int hashCode() {
        return this.f31987e.hashCode() + ((this.f31986d.hashCode() + w.b(w.b(this.f31984a.hashCode() * 31, 31, this.b), 31, this.f31985c)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ParsedAssetUrl(scheme=", this.f31984a, ", host=", this.b, ", basePath=");
        sbW.append(this.f31985c);
        sbW.append(", transformations=");
        sbW.append(this.f31986d);
        sbW.append(", resourcePath=");
        return l.v(sbW, this.f31987e, ")");
    }
}
