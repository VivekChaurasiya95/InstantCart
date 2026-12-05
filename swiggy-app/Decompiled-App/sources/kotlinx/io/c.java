package kotlinx.io;

import defpackage.w;
import java.io.IOException;
import java.io.InputStream;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f88436a;

    public c(InputStream inputStream) {
        inputStream.getClass();
        this.f88436a = inputStream;
    }

    @Override // kotlinx.io.f
    public final long A0(b bVar, long j2) {
        if (j2 == 0) {
            return 0L;
        }
        if (j2 < 0) {
            a.q(w.h(j2, "byteCount (", ") < 0"));
            return 0L;
        }
        boolean z = false;
        try {
            i iVarU = bVar.u(1);
            byte[] bArr = iVarU.f88446a;
            int i2 = iVarU.f88447c;
            long j3 = this.f88436a.read(bArr, i2, (int) Math.min(j2, bArr.length - i2));
            int i3 = j3 == -1 ? 0 : (int) j3;
            if (i3 == 1) {
                iVarU.f88447c += i3;
                bVar.f88432c += (long) i3;
                return j3;
            }
            if (i3 < 0 || i3 > iVarU.a()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i3 + ". Should be in 0.." + iVarU.a()).toString());
            }
            if (i3 != 0) {
                iVarU.f88447c += i3;
                bVar.f88432c += (long) i3;
                return j3;
            }
            if (iVarU.b() == 0) {
                bVar.q();
            }
            return j3;
        } catch (AssertionError e2) {
            if (e2.getCause() != null) {
                String message = e2.getMessage();
                if (message != null ? StringsKt.K(message, "getsockname failed", false) : false) {
                    z = true;
                }
            }
            if (z) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f88436a.close();
    }

    public final String toString() {
        return "RawSource(" + this.f88436a + ')';
    }
}
