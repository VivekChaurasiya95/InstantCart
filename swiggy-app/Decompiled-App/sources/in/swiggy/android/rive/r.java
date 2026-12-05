package in.swiggy.android.rive;

import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends coil3.svg.internal.a {
    public final byte[] b;

    public r(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!r.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return Arrays.equals(this.b, ((r) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b);
    }

    public final String toString() {
        return w.D("RiveByteArray(bytes=", Arrays.toString(this.b), ", fileAssetLoader=null)");
    }
}
