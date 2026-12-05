package in.swiggy.android.commonapp.search.compose.suggestion;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f31801a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f31802c;

    public /* synthetic */ r(h0 h0Var, in.swiggy.android.accounts.components.ui.header.m mVar, int i2) {
        this(h0Var, (String) null, (i2 & 4) != 0 ? null : mVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f31801a, rVar.f31801a) && Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f31802c, rVar.f31802c);
    }

    public final int hashCode() {
        int iHashCode = this.f31801a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function0 function0 = this.f31802c;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionEntityContribution(slot=");
        sb.append(this.f31801a);
        sb.append(", aggregateSuggestionText=");
        sb.append(this.b);
        sb.append(", firstSuggestionAction=");
        return x0.o(sb, this.f31802c, ")");
    }

    public r(h0 h0Var, String str, Function0 function0) {
        this.f31801a = h0Var;
        this.b = str;
        this.f31802c = function0;
    }
}
