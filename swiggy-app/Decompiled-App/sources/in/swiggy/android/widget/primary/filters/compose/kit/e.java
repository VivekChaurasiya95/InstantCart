package in.swiggy.android.widget.primary.filters.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76372a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PrimaryFilterVegModeState f76373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f76376f;

    public e(String str, String str2, PrimaryFilterVegModeState primaryFilterVegModeState, String str3, String str4, a aVar) {
        str.getClass();
        str2.getClass();
        primaryFilterVegModeState.getClass();
        str3.getClass();
        str4.getClass();
        this.f76372a = str;
        this.b = str2;
        this.f76373c = primaryFilterVegModeState;
        this.f76374d = str3;
        this.f76375e = str4;
        this.f76376f = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f76372a, eVar.f76372a) && Intrinsics.e(this.b, eVar.b) && this.f76373c == eVar.f76373c && Intrinsics.e(this.f76374d, eVar.f76374d) && Intrinsics.e(this.f76375e, eVar.f76375e) && this.f76376f.equals(eVar.f76376f);
    }

    public final int hashCode() {
        return this.f76376f.hashCode() + w.b(w.b((this.f76373c.hashCode() + w.b(this.f76372a.hashCode() * 31, 31, this.b)) * 31, 31, this.f76374d), 31, this.f76375e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PrimaryFilterVegModeUiModel(id=", this.f76372a, ", title=", this.b, ", state=");
        sbW.append(this.f76373c);
        sbW.append(", widgetId=");
        sbW.append(this.f76374d);
        sbW.append(", cardId=");
        sbW.append(this.f76375e);
        sbW.append(", analytics=");
        sbW.append(this.f76376f);
        sbW.append(")");
        return sbW.toString();
    }
}
