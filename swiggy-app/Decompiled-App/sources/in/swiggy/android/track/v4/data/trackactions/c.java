package in.swiggy.android.track.v4.data.trackactions;

import androidx.compose.ui.graphics.w;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66701a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f66702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f66703d;

    public c(ArrayList arrayList, String str, TextColor textColor, w wVar) {
        textColor.getClass();
        this.f66701a = arrayList;
        this.b = str;
        this.f66702c = textColor;
        this.f66703d = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f66701a.equals(cVar.f66701a) && Intrinsics.e(this.b, cVar.b) && this.f66702c == cVar.f66702c && this.f66703d.equals(cVar.f66703d);
    }

    public final int hashCode() {
        int iHashCode = this.f66701a.hashCode() * 31;
        String str = this.b;
        return this.f66703d.hashCode() + x0.c(this.f66702c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "BillingDetailsUIState(lineItems=" + this.f66701a + ", footerText=" + this.b + ", footerTextColor=" + this.f66702c + ", footerBackground=" + this.f66703d + ")";
    }
}
