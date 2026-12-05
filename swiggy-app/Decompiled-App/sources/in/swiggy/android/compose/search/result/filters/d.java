package in.swiggy.android.compose.search.result.filters;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36695a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f36696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f36699f;

    public d(boolean z, String str, List list, boolean z2, boolean z3, b bVar) {
        list.getClass();
        this.f36695a = z;
        this.b = str;
        this.f36696c = list;
        this.f36697d = z2;
        this.f36698e = z3;
        this.f36699f = bVar;
    }

    public static d a(d dVar, boolean z, String str, List list, boolean z2, boolean z3, b bVar, int i2) {
        if ((i2 & 1) != 0) {
            z = dVar.f36695a;
        }
        boolean z4 = z;
        if ((i2 & 2) != 0) {
            str = dVar.b;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            list = dVar.f36696c;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            z2 = dVar.f36697d;
        }
        boolean z5 = z2;
        if ((i2 & 16) != 0) {
            z3 = dVar.f36698e;
        }
        boolean z6 = z3;
        if ((i2 & 32) != 0) {
            bVar = dVar.f36699f;
        }
        dVar.getClass();
        str2.getClass();
        list2.getClass();
        return new d(z4, str2, list2, z5, z6, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f36695a == dVar.f36695a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f36696c, dVar.f36696c) && this.f36697d == dVar.f36697d && this.f36698e == dVar.f36698e && Intrinsics.e(this.f36699f, dVar.f36699f);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(Boolean.hashCode(this.f36695a) * 31, 31, this.b), 31, this.f36696c), 31, this.f36697d), 31, this.f36698e);
        b bVar = this.f36699f;
        return iC + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("SearchFilterSuggestionsState(expanded=", ", query=", this.b, this.f36695a, ", suggestions=");
        sbH.append(this.f36696c);
        sbH.append(", showSuggestions=");
        sbH.append(this.f36697d);
        sbH.append(", showNoMatches=");
        sbH.append(this.f36698e);
        sbH.append(", selectedSuggestion=");
        sbH.append(this.f36699f);
        sbH.append(")");
        return sbH.toString();
    }

    public d() {
        this(false, "", EmptyList.f87280a, false, false, null);
    }
}
