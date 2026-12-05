package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44391a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f44392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.h f44393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.b f44394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f44395f;

    public a(String str, String str2, h hVar, in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar2, in.swiggy.android.discovery.b bVar, p pVar) {
        str.getClass();
        str2.getClass();
        hVar.getClass();
        this.f44391a = str;
        this.b = str2;
        this.f44392c = hVar;
        this.f44393d = hVar2;
        this.f44394e = bVar;
        this.f44395f = pVar;
    }

    public final h a() {
        return this.f44392c;
    }

    public final in.swiggy.android.discovery.b b() {
        return this.f44394e;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.f44391a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f44391a, aVar.f44391a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f44392c, aVar.f44392c) && this.f44393d.equals(aVar.f44393d) && this.f44394e.equals(aVar.f44394e) && this.f44395f.equals(aVar.f44395f);
    }

    public final int hashCode() {
        return this.f44395f.hashCode() + ((this.f44394e.hashCode() + ((this.f44393d.hashCode() + ((this.f44392c.hashCode() + defpackage.w.b(this.f44391a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ContentFieldDataModel(title=", this.f44391a, ", text=", this.b, ", contentFieldState=");
        sbW.append(this.f44392c);
        sbW.append(", wordLimit=");
        sbW.append(this.f44393d);
        sbW.append(", lineLimit=");
        sbW.append(this.f44394e);
        sbW.append(", keyboardConfig=");
        sbW.append(this.f44395f);
        sbW.append(")");
        return sbW.toString();
    }
}
