package in.swiggy.grouporder.states;

import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84574a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f84576d;

    public o(int i2, String str, String str2, Function0 function0) {
        str.getClass();
        this.f84574a = str;
        this.b = str2;
        this.f84575c = i2;
        this.f84576d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f84574a, oVar.f84574a) && this.b.equals(oVar.b) && this.f84575c == oVar.f84575c && this.f84576d.equals(oVar.f84576d);
    }

    public final int hashCode() {
        return this.f84576d.hashCode() + androidx.camera.camera2.internal.l.b(this.f84575c, w.b(this.f84574a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LoadingState(title=", this.f84574a, ", subtitle=", this.b, ", asset=");
        sbW.append(this.f84575c);
        sbW.append(", closeButtonClick=");
        sbW.append(this.f84576d);
        sbW.append(")");
        return sbW.toString();
    }
}
