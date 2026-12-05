package in.swiggy.android.widget.menu.freebie.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75325a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuFreebieDietaryType f75329f;

    public a(String str, String str2, String str3, String str4, String str5, MenuFreebieDietaryType menuFreebieDietaryType) {
        str4.getClass();
        menuFreebieDietaryType.getClass();
        this.f75325a = str;
        this.b = str2;
        this.f75326c = str3;
        this.f75327d = str4;
        this.f75328e = str5;
        this.f75329f = menuFreebieDietaryType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f75325a, aVar.f75325a) && this.b.equals(aVar.b) && this.f75326c.equals(aVar.f75326c) && Intrinsics.e(this.f75327d, aVar.f75327d) && Intrinsics.e(this.f75328e, aVar.f75328e) && this.f75329f == aVar.f75329f;
    }

    public final int hashCode() {
        String str = this.f75325a;
        int iB = w.b(w.b(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f75326c), 31, this.f75327d);
        String str2 = this.f75328e;
        return this.f75329f.hashCode() + ((iB + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuFreebieUiData(headingLottieUrl=", this.f75325a, ", dishName=", this.b, ", dishPrice=");
        androidx.compose.ui.unit.a.z(sbW, this.f75326c, ", stateText=", this.f75327d, ", dishImageUrl=");
        sbW.append(this.f75328e);
        sbW.append(", dietaryType=");
        sbW.append(this.f75329f);
        sbW.append(")");
        return sbW.toString();
    }
}
