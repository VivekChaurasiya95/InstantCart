package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchSuggestionItemNewFactKind f78179a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f78180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f78181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f78182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SearchSuggestionItemNewTrailingIcon f78183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f78184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f78185h;

    public d(SearchSuggestionItemNewFactKind searchSuggestionItemNewFactKind, String str, TextStyleV2 textStyleV2, TextColor textColor, boolean z, SearchSuggestionItemNewTrailingIcon searchSuggestionItemNewTrailingIcon, TextColor textColor2, i iVar, int i2) {
        z = (i2 & 16) != 0 ? false : z;
        searchSuggestionItemNewTrailingIcon = (i2 & 32) != 0 ? SearchSuggestionItemNewTrailingIcon.NONE : searchSuggestionItemNewTrailingIcon;
        textColor2 = (i2 & 64) != 0 ? TextColor.TEXT_COLOR_MED_EMPHASIS : textColor2;
        iVar = (i2 & 128) != 0 ? null : iVar;
        searchSuggestionItemNewFactKind.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        searchSuggestionItemNewTrailingIcon.getClass();
        textColor2.getClass();
        this.f78179a = searchSuggestionItemNewFactKind;
        this.b = str;
        this.f78180c = textStyleV2;
        this.f78181d = textColor;
        this.f78182e = z;
        this.f78183f = searchSuggestionItemNewTrailingIcon;
        this.f78184g = textColor2;
        this.f78185h = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f78179a == dVar.f78179a && Intrinsics.e(this.b, dVar.b) && this.f78180c == dVar.f78180c && this.f78181d == dVar.f78181d && this.f78182e == dVar.f78182e && this.f78183f == dVar.f78183f && this.f78184g == dVar.f78184g && Intrinsics.e(this.f78185h, dVar.f78185h);
    }

    public final int hashCode() {
        int iC = x0.c(this.f78184g, (this.f78183f.hashCode() + w.c(x0.c(this.f78181d, com.swiggy.gandalf.widgets.v2.h.b(this.f78180c, w.b(this.f78179a.hashCode() * 31, 31, this.b), 31), 31), 31, this.f78182e)) * 31, 31);
        i iVar = this.f78185h;
        return iC + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionItemNewFact(kind=");
        sb.append(this.f78179a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", textStyle=");
        j4.s(this.f78181d, this.f78180c, ", textColor=", ", allCaps=", sb);
        sb.append(this.f78182e);
        sb.append(", trailingIcon=");
        sb.append(this.f78183f);
        sb.append(", trailingIconColor=");
        sb.append(this.f78184g);
        sb.append(", rating=");
        sb.append(this.f78185h);
        sb.append(")");
        return sb.toString();
    }
}
