package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.tracking.remindNudge.model.b f66859a;
    public final Function1 b;

    public d0(in.swiggy.android.tejas.feature.tracking.remindNudge.model.b bVar, in.swiggy.android.track.v4.viewmodels.l lVar) {
        bVar.getClass();
        lVar.getClass();
        this.f66859a = bVar;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f66859a, d0Var.f66859a) && Intrinsics.e(this.b, d0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66859a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowCBCCReminderNudge(trackPageHalfCardInfoWidget=" + this.f66859a + ", openCbccReminder=" + this.b + ")";
    }
}
