package in.swiggy.android.imCart.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52316a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f52322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f52323i;

    public /* synthetic */ o(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if ((i2 & 1) == 0) {
            this.f52316a = "";
        } else {
            this.f52316a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f52317c = "";
        } else {
            this.f52317c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f52318d = "";
        } else {
            this.f52318d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f52319e = "";
        } else {
            this.f52319e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f52320f = "";
        } else {
            this.f52320f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f52321g = "";
        } else {
            this.f52321g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f52322h = "";
        } else {
            this.f52322h = str8;
        }
        if ((i2 & 256) == 0) {
            this.f52323i = "";
        } else {
            this.f52323i = str9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f52316a, oVar.f52316a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f52317c, oVar.f52317c) && Intrinsics.e(this.f52318d, oVar.f52318d) && Intrinsics.e(this.f52319e, oVar.f52319e) && Intrinsics.e(this.f52320f, oVar.f52320f) && Intrinsics.e(this.f52321g, oVar.f52321g) && Intrinsics.e(this.f52322h, oVar.f52322h) && Intrinsics.e(this.f52323i, oVar.f52323i);
    }

    public final int hashCode() {
        return this.f52323i.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.f52316a.hashCode() * 31, 31, this.b), 31, this.f52317c), 31, this.f52318d), 31, this.f52319e), 31, this.f52320f), 31, this.f52321g), 31, this.f52322h);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RecipientDetails(recipientNumber=", this.f52316a, ", senderNumber=", this.b, ", message=");
        androidx.compose.ui.unit.a.z(sbW, this.f52317c, ", themeId=", this.f52318d, ", recipientName=");
        androidx.compose.ui.unit.a.z(sbW, this.f52319e, ", senderName=", this.f52320f, ", recipientType=");
        androidx.compose.ui.unit.a.z(sbW, this.f52321g, ", imageUrl=", this.f52322h, ", brandLogo=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f52323i, ")");
    }

    public o(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str9.getClass();
        this.f52316a = str;
        this.b = str2;
        this.f52317c = str3;
        this.f52318d = str4;
        this.f52319e = str5;
        this.f52320f = str6;
        this.f52321g = str7;
        this.f52322h = str8;
        this.f52323i = str9;
    }

    public /* synthetic */ o(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, "", str2, str3, str4, "", str5, str6, "");
    }
}
