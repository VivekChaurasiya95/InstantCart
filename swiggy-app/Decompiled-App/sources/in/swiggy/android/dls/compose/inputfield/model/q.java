package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44420a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f44421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f44422d;

    public q(String str, String str2, z zVar, p pVar) {
        str.getClass();
        str2.getClass();
        zVar.getClass();
        this.f44420a = str;
        this.b = str2;
        this.f44421c = zVar;
        this.f44422d = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f44420a, qVar.f44420a) && Intrinsics.e(this.b, qVar.b) && Intrinsics.e(this.f44421c, qVar.f44421c) && this.f44422d.equals(qVar.f44422d);
    }

    public final int hashCode() {
        return this.f44422d.hashCode() + ((this.f44421c.hashCode() + defpackage.w.b(this.f44420a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("TextFieldDataModel(title=", this.f44420a, ", text=", this.b, ", textFieldState=");
        sbW.append(this.f44421c);
        sbW.append(", keyboardConfig=");
        sbW.append(this.f44422d);
        sbW.append(")");
        return sbW.toString();
    }
}
