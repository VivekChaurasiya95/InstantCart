package in.swiggy.android.widget.background.layout.compose.kit;

import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.rive.q;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69016a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f69019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f69020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f69021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.collections.immutable.c f69022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final File f69023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewModelInstance f69024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f69025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.rive.j f69026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f69027m;
    public final Function1 n;

    public e(String str, byte[] bArr, String str2, String str3, String str4, boolean z, String str5, kotlinx.collections.immutable.c cVar, File file, ViewModelInstance viewModelInstance, q qVar, in.swiggy.android.rive.j jVar, boolean z2, Function1 function1) {
        str.getClass();
        cVar.getClass();
        this.f69016a = str;
        this.b = bArr;
        this.f69017c = str2;
        this.f69018d = str3;
        this.f69019e = str4;
        this.f69020f = z;
        this.f69021g = str5;
        this.f69022h = cVar;
        this.f69023i = file;
        this.f69024j = viewModelInstance;
        this.f69025k = qVar;
        this.f69026l = jVar;
        this.f69027m = z2;
        this.n = function1;
    }

    public static e a(e eVar, String str, String str2, String str3, boolean z, String str4, kotlinx.collections.immutable.c cVar, File file, ViewModelInstance viewModelInstance, q qVar, in.swiggy.android.rive.j jVar, boolean z2, in.swiggy.android.swiggylynx.webchromeclient.a aVar, int i2) {
        String str5 = eVar.f69016a;
        byte[] bArr = eVar.b;
        String str6 = (i2 & 4) != 0 ? eVar.f69017c : str;
        String str7 = (i2 & 8) != 0 ? eVar.f69018d : str2;
        String str8 = (i2 & 16) != 0 ? eVar.f69019e : str3;
        boolean z3 = (i2 & 32) != 0 ? eVar.f69020f : z;
        String str9 = (i2 & 64) != 0 ? eVar.f69021g : str4;
        kotlinx.collections.immutable.c cVar2 = (i2 & 128) != 0 ? eVar.f69022h : cVar;
        File file2 = (i2 & 256) != 0 ? eVar.f69023i : file;
        ViewModelInstance viewModelInstance2 = (i2 & 512) != 0 ? eVar.f69024j : viewModelInstance;
        q qVar2 = (i2 & 1024) != 0 ? eVar.f69025k : qVar;
        in.swiggy.android.rive.j jVar2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? eVar.f69026l : jVar;
        boolean z4 = (i2 & 4096) != 0 ? eVar.f69027m : z2;
        Function1 function1 = (i2 & 8192) != 0 ? eVar.n : aVar;
        str5.getClass();
        cVar2.getClass();
        return new e(str5, bArr, str6, str7, str8, z3, str9, cVar2, file2, viewModelInstance2, qVar2, jVar2, z4, function1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f69016a, eVar.f69016a) && Arrays.equals(this.b, eVar.b) && Intrinsics.e(this.f69017c, eVar.f69017c) && Intrinsics.e(this.f69018d, eVar.f69018d) && Intrinsics.e(this.f69019e, eVar.f69019e) && this.f69020f == eVar.f69020f && this.f69027m == eVar.f69027m && Intrinsics.e(this.f69021g, eVar.f69021g) && Intrinsics.e(this.f69022h, eVar.f69022h);
    }

    public final int hashCode() {
        int iHashCode = this.f69016a.hashCode() * 31;
        byte[] bArr = this.b;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str = this.f69017c;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f69018d;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f69019e;
        int iC = w.c(w.c((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f69020f), 31, this.f69027m);
        String str4 = this.f69021g;
        return this.f69022h.hashCode() + ((iC + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Rive(url=", this.f69016a, ", bytes=", Arrays.toString(this.b), ", artboardName=");
        androidx.compose.ui.unit.a.z(sbW, this.f69017c, ", animationName=", this.f69018d, ", stateMachineName=");
        androidx.compose.ui.unit.a.A(sbW, this.f69019e, ", autoBind=", this.f69020f, ", loopMode=");
        sbW.append(this.f69021g);
        sbW.append(", eventKeys=");
        sbW.append(this.f69022h);
        sbW.append(", riveFile=");
        sbW.append(this.f69023i);
        sbW.append(", viewModelInstance=");
        sbW.append(this.f69024j);
        sbW.append(", assetLoader=");
        sbW.append(this.f69025k);
        sbW.append(", eventHandler=");
        sbW.append(this.f69026l);
        sbW.append(", effectiveAutoBind=");
        sbW.append(this.f69027m);
        sbW.append(", onMotionSensorAvailable=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }

    public e(int i2, String str, byte[] bArr) {
        this(str, (i2 & 2) != 0 ? null : bArr, null, null, null, false, null, kotlinx.collections.immutable.implementations.persistentOrderedSet.b.f87674e, null, null, null, null, false, null);
    }
}
