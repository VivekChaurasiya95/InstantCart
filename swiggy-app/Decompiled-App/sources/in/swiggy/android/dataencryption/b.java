package in.swiggy.android.dataencryption;

import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.collections.u;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41378a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f41379c;

    public /* synthetic */ b(d dVar, byte[] bArr, int i2) {
        this.f41378a = i2;
        this.b = dVar;
        this.f41379c = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte[] bArrCopyOf;
        byte[] bArrDoFinal;
        switch (this.f41378a) {
            case 0:
                d dVar = this.b;
                byte[] bArr = this.f41379c;
                synchronized (dVar) {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.getClass();
                    cipher.init(1, dVar.d());
                    byte[] iv = cipher.getIV();
                    byte[] bArrDoFinal2 = cipher.doFinal(bArr);
                    iv.getClass();
                    bArrDoFinal2.getClass();
                    int length = iv.length;
                    int length2 = bArrDoFinal2.length;
                    bArrCopyOf = Arrays.copyOf(iv, length + length2);
                    System.arraycopy(bArrDoFinal2, 0, bArrCopyOf, length, length2);
                }
                return bArrCopyOf;
            default:
                d dVar2 = this.b;
                byte[] bArr2 = this.f41379c;
                synchronized (dVar2) {
                    Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher2.getClass();
                    byte[] bArrJ = u.j(0, bArr2, 12);
                    byte[] bArrJ2 = u.j(12, bArr2, bArr2.length);
                    cipher2.init(2, dVar2.d(), new GCMParameterSpec(128, bArrJ));
                    bArrDoFinal = cipher2.doFinal(bArrJ2);
                    bArrDoFinal.getClass();
                }
                return bArrDoFinal;
        }
    }
}
