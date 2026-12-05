package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56056a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f56058d;

    public f0(String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, Function2 function2) {
        str.getClass();
        this.f56056a = str;
        this.b = kVar;
        this.f56057c = aVar;
        this.f56058d = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f56056a, f0Var.f56056a) && this.b.equals(f0Var.b) && this.f56057c.equals(f0Var.f56057c) && this.f56058d.equals(f0Var.f56058d);
    }

    public final int hashCode() {
        return this.f56058d.hashCode() + ((this.f56057c.hashCode() + ((this.b.hashCode() + (this.f56056a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "OpenVoiceSearch(screenName=" + this.f56056a + ", resourcesService=" + this.b + ", swiggyEventHandler=" + this.f56057c + ", handleVoiceSearchQuery=" + this.f56058d + ")";
    }
}
