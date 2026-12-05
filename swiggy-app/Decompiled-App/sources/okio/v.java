package okio;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f88910a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d dVar) throws NoSuchAlgorithmException {
        super(dVar);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.getClass();
        this.f88910a = messageDigest;
    }

    public final ByteString a() {
        MessageDigest messageDigest = this.f88910a;
        messageDigest.getClass();
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ByteString(bArrDigest);
    }

    @Override // okio.q, okio.n0
    public final void write(f fVar, long j2) throws IOException {
        fVar.getClass();
        com.facebook.appevents.j.n(fVar.b, 0L, j2);
        l0 l0Var = fVar.f88827a;
        l0Var.getClass();
        long j3 = 0;
        while (j3 < j2) {
            int iMin = (int) Math.min(j2 - j3, l0Var.f88891c - l0Var.b);
            MessageDigest messageDigest = this.f88910a;
            messageDigest.getClass();
            messageDigest.update(l0Var.f88890a, l0Var.b, iMin);
            j3 += (long) iMin;
            l0Var = l0Var.f88894f;
            l0Var.getClass();
        }
        super.write(fVar, j2);
    }
}
