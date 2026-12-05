package in.swiggy.android.overlays.trackCrouton.logs;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61505a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f61512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f61513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f61514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f61515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f61516m;
    public final String n;
    public final String o;

    public /* synthetic */ d(int i2, boolean z, String str, String str2, String str3, boolean z2, String str4, String str5, String str6, boolean z3, String str7, int i3, String str8, String str9, String str10, String str11) {
        if (2047 != (i2 & 2047)) {
            a2.b(i2, 2047, b.f61504a.getDescriptor());
            throw null;
        }
        this.f61505a = z;
        this.b = str;
        this.f61506c = str2;
        this.f61507d = str3;
        this.f61508e = z2;
        this.f61509f = str4;
        this.f61510g = str5;
        this.f61511h = str6;
        this.f61512i = z3;
        this.f61513j = str7;
        this.f61514k = i3;
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f61515l = "";
        } else {
            this.f61515l = str8;
        }
        if ((i2 & 4096) == 0) {
            this.f61516m = "";
        } else {
            this.f61516m = str9;
        }
        this.n = (i2 & 8192) == 0 ? "FALSE" : str10;
        if ((i2 & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str11;
        }
    }

    public static d a(d dVar, String str, int i2) {
        boolean z = dVar.f61505a;
        String str2 = dVar.b;
        String str3 = dVar.f61506c;
        String str4 = dVar.f61507d;
        boolean z2 = (i2 & 16) != 0 ? dVar.f61508e : true;
        String str5 = dVar.f61509f;
        boolean z3 = z2;
        String str6 = dVar.f61510g;
        String str7 = dVar.f61511h;
        boolean z4 = dVar.f61512i;
        String str8 = dVar.f61513j;
        int i3 = dVar.f61514k;
        String str9 = (i2 & Barcode.FORMAT_PDF417) != 0 ? dVar.f61515l : "VISIBLE";
        String str10 = (i2 & 4096) != 0 ? dVar.f61516m : str;
        String str11 = dVar.n;
        String str12 = (i2 & 16384) != 0 ? dVar.o : "";
        dVar.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        androidx.compose.ui.unit.a.w(str6, str7, str8, str9, str10);
        str11.getClass();
        str12.getClass();
        return new d(z, str2, str3, str4, z3, str5, str6, str7, z4, str8, i3, str9, str10, str11, str12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f61505a == dVar.f61505a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f61506c, dVar.f61506c) && Intrinsics.e(this.f61507d, dVar.f61507d) && this.f61508e == dVar.f61508e && Intrinsics.e(this.f61509f, dVar.f61509f) && Intrinsics.e(this.f61510g, dVar.f61510g) && Intrinsics.e(this.f61511h, dVar.f61511h) && this.f61512i == dVar.f61512i && Intrinsics.e(this.f61513j, dVar.f61513j) && this.f61514k == dVar.f61514k && Intrinsics.e(this.f61515l, dVar.f61515l) && Intrinsics.e(this.f61516m, dVar.f61516m) && Intrinsics.e(this.n, dVar.n) && Intrinsics.e(this.o, dVar.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + w.b(w.b(w.b(l.b(this.f61514k, w.b(w.c(w.b(w.b(w.b(w.c(w.b(w.b(w.b(Boolean.hashCode(this.f61505a) * 31, 31, this.b), 31, this.f61506c), 31, this.f61507d), 31, this.f61508e), 31, this.f61509f), 31, this.f61510g), 31, this.f61511h), 31, this.f61512i), 31, this.f61513j), 31), 31, this.f61515l), 31, this.f61516m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("MultiTrackCroutonLog(loggedIn=", ", businessLines=", this.b, this.f61505a, ", orderIds=");
        androidx.compose.ui.unit.a.z(sbH, this.f61506c, ", returnIds=", this.f61507d, ", isVisible=");
        androidx.compose.ui.unit.a.B(sbH, this.f61508e, ", bottomBarTab=", this.f61509f, ", orderStatuses=");
        androidx.compose.ui.unit.a.z(sbH, this.f61510g, ", croutonSources=", this.f61511h, ", splashEnded=");
        androidx.compose.ui.unit.a.B(sbH, this.f61512i, ", otherCroutonVisibility=", this.f61513j, ", currentCroutonIndex=");
        androidx.compose.ui.unit.a.x(sbH, this.f61514k, ", visibilityReason=", this.f61515l, ", visibilitySetFrom=");
        androidx.compose.ui.unit.a.z(sbH, this.f61516m, ", isAnomaly=", this.n, ", lastHideReason=");
        return l.v(sbH, this.o, ")");
    }

    public d(boolean z, String str, String str2, String str3, boolean z2, String str4, String str5, String str6, boolean z3, String str7, int i2, String str8, String str9, String str10, String str11) {
        str4.getClass();
        str11.getClass();
        this.f61505a = z;
        this.b = str;
        this.f61506c = str2;
        this.f61507d = str3;
        this.f61508e = z2;
        this.f61509f = str4;
        this.f61510g = str5;
        this.f61511h = str6;
        this.f61512i = z3;
        this.f61513j = str7;
        this.f61514k = i2;
        this.f61515l = str8;
        this.f61516m = str9;
        this.n = str10;
        this.o = str11;
    }
}
