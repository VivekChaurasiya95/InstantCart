package in.swiggy.android.searchresults;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f63997a;

    public d0(Function1 function1) {
        this.f63997a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && this.f63997a.equals(((d0) obj).f63997a);
    }

    public final int hashCode() {
        return this.f63997a.hashCode();
    }

    public final String toString() {
        return "GetPreviousSuggestionCTAForRecents(onValue=" + this.f63997a + ")";
    }
}
