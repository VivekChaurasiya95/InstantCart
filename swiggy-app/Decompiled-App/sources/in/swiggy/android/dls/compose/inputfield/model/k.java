package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f44402a;

    public k(Function0 function0) {
        this.f44402a = function0;
    }

    public final Function0 a() {
        return this.f44402a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f44402a, ((k) obj).f44402a);
    }

    public final int hashCode() {
        Function0 function0 = this.f44402a;
        if (function0 == null) {
            return 0;
        }
        return function0.hashCode();
    }

    public final String toString() {
        return "DlsImeActionClickListeners(onGoImeActionClicked=null, onSearchImeActionClicked=null, onSendImeActionClicked=null, onPreviousImeActionClicked=null, onNextImeActionClicked=null, onDoneImeActionClicked=" + this.f44402a + ")";
    }
}
