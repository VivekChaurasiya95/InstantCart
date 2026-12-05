package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29304a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f29308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f29309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f29310h;

    public c(boolean z, String str, boolean z2, boolean z3, in.swiggy.android.differentialapps.b bVar, Function0 function0, Function0 function1) {
        boolean z4 = (str == null || str.equals("0")) ? false : true;
        function0.getClass();
        function1.getClass();
        this.f29304a = z;
        this.b = str;
        this.f29305c = z4;
        this.f29306d = z2;
        this.f29307e = z3;
        this.f29308f = bVar;
        this.f29309g = function0;
        this.f29310h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f29304a == cVar.f29304a && Intrinsics.e(this.b, cVar.b) && this.f29305c == cVar.f29305c && this.f29306d == cVar.f29306d && this.f29307e == cVar.f29307e && Intrinsics.e(this.f29308f, cVar.f29308f) && Intrinsics.e(this.f29309g, cVar.f29309g) && Intrinsics.e(this.f29310h, cVar.f29310h);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f29304a) * 31;
        String str = this.b;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f29305c), 31, this.f29306d), 31, this.f29307e);
        in.swiggy.android.differentialapps.b bVar = this.f29308f;
        return this.f29310h.hashCode() + androidx.activity.a.e(this.f29309g, (iC + (bVar != null ? bVar.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("HelpPillUIState(isEnabled=", ", unreadCount=", this.b, this.f29304a, ", isThreadCountVisible=");
        com.airbnb.lottie.compose.a.A(sbH, this.f29305c, ", isSuperUser=", this.f29306d, ", isHelpPillVisible=");
        sbH.append(this.f29307e);
        sbH.append(", differentialAppExperienceProvider=");
        sbH.append(this.f29308f);
        sbH.append(", onClick=");
        sbH.append(this.f29309g);
        sbH.append(", clickEvent=");
        sbH.append(this.f29310h);
        sbH.append(")");
        return sbH.toString();
    }
}
