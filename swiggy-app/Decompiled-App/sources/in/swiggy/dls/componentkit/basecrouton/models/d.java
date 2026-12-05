package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f80003a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f80004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f80005d;

    public /* synthetic */ d(Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i2) {
        this((i2 & 1) != 0 ? null : function0, (i2 & 2) != 0 ? null : function1, (i2 & 4) != 0 ? null : function2, (i2 & 8) != 0 ? null : function3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f80003a, dVar.f80003a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f80004c, dVar.f80004c) && Intrinsics.e(this.f80005d, dVar.f80005d);
    }

    public final int hashCode() {
        Function0 function0 = this.f80003a;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Function0 function1 = this.b;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0 function2 = this.f80004c;
        int iHashCode3 = (iHashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0 function3 = this.f80005d;
        return iHashCode3 + (function3 != null ? function3.hashCode() : 0);
    }

    public final String toString() {
        return "ClickHandlersConfig(onTitleClick=" + this.f80003a + ", onSubtitleClick=" + this.b + ", onCroutonClick=" + this.f80004c + ", onLeadingImageClick=" + this.f80005d + ")";
    }

    public d(Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        this.f80003a = function0;
        this.b = function1;
        this.f80004c = function2;
        this.f80005d = function3;
    }
}
