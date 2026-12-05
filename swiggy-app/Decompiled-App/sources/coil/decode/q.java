package coil.decode;

import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import okio.ByteString;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements g {
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r2 != (-1)) goto L23;
     */
    @Override // coil.decode.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h a(coil.fetch.l lVar, coil.request.n nVar, coil.g gVar) {
        long jW;
        String str = lVar.b;
        m mVar = lVar.f13205a;
        if (!Intrinsics.e(str, "image/svg+xml")) {
            BufferedSource bufferedSourceSource = mVar.source();
            if (bufferedSourceSource.O(0L, p.b)) {
                ByteString byteString = p.f13143a;
                byte[] bArr = byteString.data;
                if (bArr.length > 0) {
                    byte b = bArr[0];
                    long length = FileUtils.ONE_KB - ((long) bArr.length);
                    long j2 = 0;
                    while (true) {
                        if (j2 >= length) {
                            jW = -1;
                            break;
                        }
                        byte b2 = b;
                        long j3 = length;
                        jW = bufferedSourceSource.w(b2, j2, j3);
                        if (jW == -1 || bufferedSourceSource.O(jW, byteString)) {
                            break;
                        }
                        j2 = jW + 1;
                        length = j3;
                        b = b2;
                    }
                } else {
                    com.google.gson.internal.c.t("bytes is empty");
                }
            }
            return null;
        }
        return new r(mVar, nVar);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof q);
    }

    public final int hashCode() {
        return Boolean.hashCode(true);
    }
}
