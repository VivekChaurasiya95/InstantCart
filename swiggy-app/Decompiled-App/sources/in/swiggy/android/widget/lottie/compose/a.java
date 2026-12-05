package in.swiggy.android.widget.lottie.compose;

import app.rive.runtime.kotlin.core.File;
import defpackage.w;
import in.swiggy.android.rive.q;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f74744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f74745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f74746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f74747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f74748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f74749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f74750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f74751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f74752m;
    public final String n;
    public final in.swiggy.android.widget.griddishfirst.view.di.a o;
    public final in.swiggy.android.widget.griddishfirst.view.di.a p;

    public a(String str, String str2, byte[] bArr, File file, q qVar, String str3, String str4, String str5, boolean z, String str6, String str7, String str8, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str.getClass();
        str2.getClass();
        str8.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f74742c = str;
        this.f74743d = str2;
        this.f74744e = bArr;
        this.f74745f = file;
        this.f74746g = qVar;
        this.f74747h = str3;
        this.f74748i = str4;
        this.f74749j = str5;
        this.f74750k = z;
        this.f74751l = str6;
        this.f74752m = str7;
        this.n = str8;
        this.o = aVar;
        this.p = aVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f74742c, aVar.f74742c) && Intrinsics.e(this.f74743d, aVar.f74743d) && Arrays.equals(this.f74744e, aVar.f74744e) && Intrinsics.e(this.f74747h, aVar.f74747h) && Intrinsics.e(this.f74748i, aVar.f74748i) && Intrinsics.e(this.f74749j, aVar.f74749j) && this.f74750k == aVar.f74750k && Intrinsics.e(this.f74751l, aVar.f74751l) && Intrinsics.e(this.f74752m, aVar.f74752m) && Intrinsics.e(this.n, aVar.n);
    }

    public final int hashCode() {
        int iB = w.b(this.f74742c.hashCode() * 31, 31, this.f74743d);
        byte[] bArr = this.f74744e;
        int iHashCode = (iB + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str = this.f74747h;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f74748i;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f74749j;
        int iC = w.c((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f74750k);
        String str4 = this.f74751l;
        int iHashCode4 = (iC + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f74752m;
        return this.n.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74742c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.o;
    }

    public final String toString() {
        String string = Arrays.toString(this.f74744e);
        StringBuilder sbW = w.w("GridRiveItem(id=", this.f74742c, ", riveUrl=", this.f74743d, ", bytes=");
        sbW.append(string);
        sbW.append(", riveFile=");
        sbW.append(this.f74745f);
        sbW.append(", assetLoader=");
        sbW.append(this.f74746g);
        sbW.append(", artboardName=");
        sbW.append(this.f74747h);
        sbW.append(", animationName=");
        androidx.compose.ui.unit.a.z(sbW, this.f74748i, ", stateMachineName=", this.f74749j, ", autoBind=");
        androidx.compose.ui.unit.a.B(sbW, this.f74750k, ", loopMode=", this.f74751l, ", thumbnailImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f74752m, ", contentDescription=", this.n, ", widthDimension=");
        sbW.append(this.o);
        sbW.append(", heightDimension=");
        sbW.append(this.p);
        sbW.append(")");
        return sbW.toString();
    }
}
