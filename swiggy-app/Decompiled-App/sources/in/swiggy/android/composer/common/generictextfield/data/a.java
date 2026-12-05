package in.swiggy.android.composer.common.generictextfield.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37691a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.list.label.di.a f37695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f37696g;

    public /* synthetic */ a(String str, int i2, b bVar, int i3) {
        this("", str, (i3 & 8) == 0, true, i2, f.f37700d, (i3 & 128) != 0 ? c.f37698a : bVar);
    }

    public static a a(a aVar, String str, in.swiggy.android.widget.list.label.di.a aVar2, int i2) {
        if ((i2 & 1) != 0) {
            str = aVar.f37691a;
        }
        String str2 = str;
        String str3 = aVar.b;
        aVar.getClass();
        boolean z = aVar.f37692c;
        boolean z2 = aVar.f37693d;
        int i3 = aVar.f37694e;
        if ((i2 & 64) != 0) {
            aVar2 = aVar.f37695f;
        }
        in.swiggy.android.widget.list.label.di.a aVar3 = aVar2;
        d dVar = aVar.f37696g;
        aVar.getClass();
        str2.getClass();
        str3.getClass();
        aVar3.getClass();
        dVar.getClass();
        return new a(str2, str3, z, z2, i3, aVar3, dVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f37691a, aVar.f37691a) && Intrinsics.e(this.b, aVar.b) && this.f37692c == aVar.f37692c && this.f37693d == aVar.f37693d && this.f37694e == aVar.f37694e && Intrinsics.e(this.f37695f, aVar.f37695f) && Intrinsics.e(this.f37696g, aVar.f37696g);
    }

    public final int hashCode() {
        return this.f37696g.hashCode() + ((this.f37695f.hashCode() + l.b(this.f37694e, w.c(w.c(w.b(this.f37691a.hashCode() * 31, 961, this.b), 31, this.f37692c), 31, this.f37693d), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FieldState(value=", this.f37691a, ", placeholder=", this.b, ", hintText=null, isFocused=");
        com.airbnb.lottie.compose.a.A(sbW, this.f37692c, ", isEnabled=", this.f37693d, ", charLimit=");
        sbW.append(this.f37694e);
        sbW.append(", validationState=");
        sbW.append(this.f37695f);
        sbW.append(", rhsContent=");
        sbW.append(this.f37696g);
        sbW.append(")");
        return sbW.toString();
    }

    public a(String str, String str2, boolean z, boolean z2, int i2, in.swiggy.android.widget.list.label.di.a aVar, d dVar) {
        dVar.getClass();
        this.f37691a = str;
        this.b = str2;
        this.f37692c = z;
        this.f37693d = z2;
        this.f37694e = i2;
        this.f37695f = aVar;
        this.f37696g = dVar;
    }
}
