package in.swiggy.android.nux.onboarding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f60871a;
    public final Function0 b;

    public a0(Function0 function0, Function0 function1) {
        this.f60871a = function0;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f60871a.equals(a0Var.f60871a) && this.b.equals(a0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f60871a.hashCode() * 31);
    }

    public final String toString() {
        return "StartSmsRetriever(smsRetrieverRegistrationSuccessAction=" + this.f60871a + ", smsRetrieverRegistrationFailureAction=" + this.b + ")";
    }
}
