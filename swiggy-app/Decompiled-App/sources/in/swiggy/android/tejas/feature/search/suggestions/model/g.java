package in.swiggy.android.tejas.feature.search.suggestions.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final String iconId;
    private final String text;
    private final String textColor;

    public g(String str, String str2, String str3) {
        this.text = str;
        this.textColor = str2;
        this.iconId = str3;
    }

    public final String a() {
        return this.iconId;
    }

    public final String b() {
        return this.text;
    }

    public final String c() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.text, gVar.text) && Intrinsics.e(this.textColor, gVar.textColor) && Intrinsics.e(this.iconId, gVar.iconId);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        return l.v(w.w("SuggestionsCommunication(text=", str, ", textColor=", str2, ", iconId="), this.iconId, ")");
    }

    public g() {
        this(null, null, null);
    }
}
