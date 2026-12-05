package in.swiggy.android.overlays.groupOrderCrouton.ui;

import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61368a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b f61370d;

    public a(String str, String str2, String str3, in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar) {
        this.f61368a = str;
        this.b = str2;
        this.f61369c = str3;
        this.f61370d = bVar;
    }

    public final Function0 a() {
        return this.f61370d;
    }

    public final String b() {
        return this.f61369c;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.f61368a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f61368a.equals(aVar.f61368a) && this.b.equals(aVar.b) && this.f61369c.equals(aVar.f61369c) && this.f61370d == aVar.f61370d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f61370d.hashCode() + w.b(w.b(this.f61368a.hashCode() * 31, 31, this.b), 31, this.f61369c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("GroupCartCroutonOrderPlacedUIData(titlePrefix=", this.f61368a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f61369c);
        sbW.append(", closeClick=");
        sbW.append(this.f61370d);
        sbW.append(")");
        return sbW.toString();
    }
}
