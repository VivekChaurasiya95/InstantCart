package in.swiggy.grouporder.states;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84562a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f84563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f84564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f84565e;

    public g(String str, String str2, a aVar, a aVar2, Function0 function0) {
        str2.getClass();
        this.f84562a = str;
        this.b = str2;
        this.f84563c = aVar;
        this.f84564d = aVar2;
        this.f84565e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f84562a.equals(gVar.f84562a) && Intrinsics.e(this.b, gVar.b) && this.f84563c.equals(gVar.f84563c) && this.f84564d.equals(gVar.f84564d) && this.f84565e.equals(gVar.f84565e);
    }

    public final int hashCode() {
        return this.f84565e.hashCode() + ((this.f84564d.hashCode() + ((this.f84563c.hashCode() + w.b(this.f84562a.hashCode() * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExitGroupOrderState(title=", this.f84562a, ", subtitle=", this.b, ", primaryCta=");
        sbW.append(this.f84563c);
        sbW.append(", secondaryCta=");
        sbW.append(this.f84564d);
        sbW.append(", closeButtonClick=");
        return x0.o(sbW, this.f84565e, ")");
    }
}
