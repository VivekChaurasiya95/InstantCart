package in.swiggy.android.pnrscan_kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62236a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f62239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f62240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f62241g;

    public /* synthetic */ k(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f62236a = (i2 & 1) == 0 ? "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/irctc%20ticket%20scanner.lottie" : str;
        if ((i2 & 2) == 0) {
            this.b = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%201.png";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f62237c = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%202.png";
        } else {
            this.f62237c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f62238d = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%203.png";
        } else {
            this.f62238d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f62239e = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%204.png";
        } else {
            this.f62239e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f62240f = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%205.png";
        } else {
            this.f62240f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f62241g = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%206.png";
        } else {
            this.f62241g = str7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f62236a, kVar.f62236a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f62237c, kVar.f62237c) && Intrinsics.e(this.f62238d, kVar.f62238d) && Intrinsics.e(this.f62239e, kVar.f62239e) && Intrinsics.e(this.f62240f, kVar.f62240f) && Intrinsics.e(this.f62241g, kVar.f62241g);
    }

    public final int hashCode() {
        return this.f62241g.hashCode() + w.b(w.b(w.b(w.b(w.b(this.f62236a.hashCode() * 31, 31, this.b), 31, this.f62237c), 31, this.f62238d), 31, this.f62239e), 31, this.f62240f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PnrScanAssets(loaderLottie=", this.f62236a, ", imTooLarge=", this.b, ", imNoPermission=");
        androidx.compose.ui.unit.a.z(sbW, this.f62237c, ", imUploadFailure=", this.f62238d, ", imMultiplePnrs=");
        androidx.compose.ui.unit.a.z(sbW, this.f62239e, ", imCouldntDetect=", this.f62240f, ", imSomethingWentWrong=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f62241g, ")");
    }

    public k() {
        this.f62236a = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/irctc%20ticket%20scanner.lottie";
        this.b = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%201.png";
        this.f62237c = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%202.png";
        this.f62238d = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%203.png";
        this.f62239e = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%204.png";
        this.f62240f = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%205.png";
        this.f62241g = "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%206.png";
    }
}
