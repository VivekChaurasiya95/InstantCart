package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78176a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f78178d;

    public c(String str, TextColor textColor, String str2, Integer num) {
        textColor.getClass();
        this.f78176a = str;
        this.b = textColor;
        this.f78177c = str2;
        this.f78178d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f78176a.equals(cVar.f78176a) && this.b == cVar.b && this.f78177c.equals(cVar.f78177c) && this.f78178d.equals(cVar.f78178d);
    }

    public final int hashCode() {
        return this.f78178d.hashCode() + w.b(x0.c(this.b, this.f78176a.hashCode() * 31, 31), 31, this.f78177c);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("SearchSuggestionItemNewCommunication(text=", this.f78176a, ", textColor=", this.b, ", iconUrl=");
        sbS.append(this.f78177c);
        sbS.append(", iconPlaceholderRes=");
        sbS.append(this.f78178d);
        sbS.append(")");
        return sbS.toString();
    }
}
