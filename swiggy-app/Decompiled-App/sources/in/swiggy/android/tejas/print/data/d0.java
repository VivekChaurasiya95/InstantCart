package in.swiggy.android.tejas.print.data;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class d0 {

    @NotNull
    public static final c0 Companion = new c0(0);
    private final String fileUrl;

    @NotNull
    private final String message;
    private final boolean success;

    public /* synthetic */ d0(int i2, String str, String str2, boolean z) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, b0.INSTANCE.getDescriptor());
            throw null;
        }
        this.success = z;
        this.message = str;
        this.fileUrl = str2;
    }

    public static final /* synthetic */ void a(d0 d0Var, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.y(serialDescriptor, 0, d0Var.success);
        bVar.z(serialDescriptor, 1, d0Var.message);
        bVar.i(serialDescriptor, 2, z1.f88597a, d0Var.fileUrl);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.success == d0Var.success && Intrinsics.e(this.message, d0Var.message) && Intrinsics.e(this.fileUrl, d0Var.fileUrl);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(Boolean.hashCode(this.success) * 31, 31, this.message);
        String str = this.fileUrl;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        boolean z = this.success;
        String str = this.message;
        return androidx.camera.camera2.internal.l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("UploadMediaResponse(success=", ", message=", str, z, ", fileUrl="), this.fileUrl, ")");
    }

    public d0() {
        this.success = true;
        this.message = "Upload successful";
        this.fileUrl = null;
    }
}
