package f;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import android.util.Size;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.m0;
import androidx.appcompat.app.n0;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.y;
import androidx.appcompat.widget.e2;
import androidx.appcompat.widget.q;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.f1;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import androidx.camera.core.x0;
import androidx.compose.animation.core.p;
import androidx.compose.animation.u0;
import androidx.compose.foundation.gestures.v0;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.node.i1;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.shared.APIListener;
import com.bureau.devicefingerprint.BureauAPI;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.SubmitResponse;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.source.c1;
import com.google.android.exoplayer2.source.dash.DashManifestStaleException;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource$RtspPlaybackException;
import com.google.android.exoplayer2.source.rtsp.a0;
import com.google.android.exoplayer2.source.rtsp.m;
import com.google.android.exoplayer2.source.rtsp.o;
import com.google.android.exoplayer2.source.rtsp.r;
import com.google.android.exoplayer2.source.rtsp.s;
import com.google.android.exoplayer2.source.rtsp.t;
import com.google.android.exoplayer2.source.rtsp.w;
import com.google.android.exoplayer2.source.rtsp.z;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.gms.ads.internal.client.y1;
import com.google.android.gms.common.api.internal.c0;
import com.google.common.collect.ImmutableList;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.juspay.hypersdk.core.Constants;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.BindException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
public class b implements y, e2, q, k, p, androidx.compose.foundation.gestures.snapping.b, x, APIListener, com.bumptech.glide.load.data.f, DataCallback, i0, com.google.android.exoplayer2.extractor.l, d0, c1, com.google.android.exoplayer2.text.f, com.google.android.gms.common.internal.e {
    public static b b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f27420a;

    public b(Context context) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        byte[] bArrDoFinal;
        if (context == null) {
            com.google.gson.internal.c.t("Context can not be null");
            throw null;
        }
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias("LWA_KEYSTORE_ALIAS")) {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 30);
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias("LWA_KEYSTORE_ALIAS").setSubject(new X500Principal("CN=LWA_KEYSTORE_ALIAS")).setSerialNumber(BigInteger.TEN).setKeySize(Barcode.FORMAT_PDF417).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(Constants.ALG_RSA, "AndroidKeyStore");
            keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
            keyPairGenerator.generateKeyPair();
        }
        String string = context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).getString("com.amazon.lwa.encryption.key", null);
        if (string != null) {
            PrivateKey privateKey = (PrivateKey) keyStore.getKey("LWA_KEYSTORE_ALIAS", null);
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithMD5AndMGF1Padding");
            cipher.init(2, privateKey);
            int i2 = a.f27418d;
            bArrDoFinal = cipher.doFinal(Base64.decode(string, 2));
        } else {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY);
            keyGenerator.init(256);
            byte[] encoded = keyGenerator.generateKey().getEncoded();
            PublicKey publicKey = keyStore.getCertificate("LWA_KEYSTORE_ALIAS").getPublicKey();
            Cipher cipher2 = Cipher.getInstance("RSA/ECB/OAEPWithMD5AndMGF1Padding");
            cipher2.init(1, publicKey);
            byte[] bArrDoFinal2 = cipher2.doFinal(encoded);
            int i3 = a.f27418d;
            context.getSharedPreferences("com.amazon.lwa.LWASharedPreferences", 0).edit().putString("com.amazon.lwa.encryption.key", bArrDoFinal2 == null ? null : Base64.encodeToString(bArrDoFinal2, 2)).commit();
            bArrDoFinal = encoded;
        }
        if (bArrDoFinal != null) {
            this.f27420a = new SecretKeySpec(bArrDoFinal, CLConstants.AES_KEY_VAULT_KEY);
        } else {
            com.google.gson.internal.c.t("Encryption key is null!");
            throw null;
        }
    }

    public static androidx.camera.core.processing.b I(androidx.camera.core.imagecapture.b bVar) throws ImageCaptureException {
        androidx.camera.core.processing.b bVar2 = bVar.f1346a;
        x0 x0Var = (x0) bVar2.f1738a;
        Rect rect = bVar2.f1741e;
        try {
            byte[] bArrD = androidx.camera.core.internal.utils.a.d(x0Var, rect, bVar.b, bVar2.f1742f);
            try {
                androidx.camera.core.impl.utils.f fVar = new androidx.camera.core.impl.utils.f(new androidx.exifinterface.media.g(new ByteArrayInputStream(bArrD)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                int i2 = bVar2.f1742f;
                Matrix matrix = bVar2.f1743g;
                RectF rectF = androidx.camera.core.impl.utils.q.f1633a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-rect.left, -rect.top);
                return new androidx.camera.core.processing.b(bArrD, fVar, 256, size, rect2, i2, matrix2, bVar2.f1744h);
            } catch (IOException e2) {
                throw new ImageCaptureException("Failed to extract Exif from YUV-generated JPEG", e2);
            }
        } catch (ImageUtil$CodecFailedException e3) {
            throw new ImageCaptureException("Failed to encode the image to JPEG.", e3);
        }
    }

    public static synchronized b z(Context context) {
        try {
            if (b == null) {
                b = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public int A() {
        return ((Image.Plane) this.f27420a).getPixelStride();
    }

    public int B() {
        return ((Image.Plane) this.f27420a).getRowStride();
    }

    public a1 C(androidx.compose.ui.layout.e eVar, i1 i1Var, long j2) {
        return ((u0) ((androidx.compose.ui.layout.f) this.f27420a)).a1(eVar, i1Var, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void D(long j2, ImmutableList immutableList) {
        com.google.android.exoplayer2.source.rtsp.f fVar;
        ArrayList arrayList = new ArrayList(immutableList.size());
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            String path = ((a0) immutableList.get(i2)).f18675c.getPath();
            path.getClass();
            arrayList.add(path);
        }
        for (int i3 = 0; i3 < ((r) this.f27420a).f18781f.size(); i3++) {
            if (!arrayList.contains(((com.google.android.exoplayer2.source.rtsp.p) ((r) this.f27420a).f18781f.get(i3)).b.b.b.getPath())) {
                s sVar = (s) ((r) this.f27420a).f18782g.b;
                sVar.n = false;
                sVar.v();
                if (((r) this.f27420a).f()) {
                    r rVar = (r) this.f27420a;
                    rVar.q = true;
                    rVar.n = -9223372036854775807L;
                    rVar.f18788m = -9223372036854775807L;
                    rVar.o = -9223372036854775807L;
                }
            }
        }
        for (int i4 = 0; i4 < immutableList.size(); i4++) {
            a0 a0Var = (a0) immutableList.get(i4);
            r rVar2 = (r) this.f27420a;
            Uri uri = a0Var.f18675c;
            ArrayList arrayList2 = rVar2.f18780e;
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    fVar = null;
                    break;
                }
                if (!((com.google.android.exoplayer2.source.rtsp.q) arrayList2.get(i5)).f18774d) {
                    com.google.android.exoplayer2.source.rtsp.p pVar = ((com.google.android.exoplayer2.source.rtsp.q) arrayList2.get(i5)).f18772a;
                    if (pVar.b.b.b.equals(uri)) {
                        fVar = pVar.b;
                        break;
                    }
                }
                i5++;
            }
            if (fVar != null) {
                long j3 = a0Var.f18674a;
                if (j3 != -9223372036854775807L) {
                    com.google.android.exoplayer2.source.rtsp.g gVar = fVar.f18721g;
                    gVar.getClass();
                    if (!gVar.f18731h) {
                        fVar.f18721g.f18732i = j3;
                    }
                }
                int i6 = a0Var.b;
                com.google.android.exoplayer2.source.rtsp.g gVar2 = fVar.f18721g;
                gVar2.getClass();
                if (!gVar2.f18731h) {
                    fVar.f18721g.f18733j = i6;
                }
                if (((r) this.f27420a).f()) {
                    r rVar3 = (r) this.f27420a;
                    if (rVar3.n == rVar3.f18788m) {
                        long j4 = a0Var.f18674a;
                        fVar.f18723i = j2;
                        fVar.f18724j = j4;
                    }
                }
            }
        }
        boolean zF = ((r) this.f27420a).f();
        r rVar4 = (r) this.f27420a;
        if (!zF) {
            long j5 = rVar4.o;
            if (j5 != -9223372036854775807L) {
                rVar4.d(j5);
                ((r) this.f27420a).o = -9223372036854775807L;
                return;
            }
            return;
        }
        long j6 = rVar4.n;
        long j7 = rVar4.f18788m;
        if (j6 == j7) {
            rVar4.n = -9223372036854775807L;
            rVar4.f18788m = -9223372036854775807L;
        } else {
            rVar4.n = -9223372036854775807L;
            rVar4.d(j7);
        }
    }

    public void E(String str, IOException iOException) {
        ((r) this.f27420a).f18786k = iOException == null ? new IOException(str) : new IOException(str, iOException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void F(z zVar, ImmutableList immutableList) {
        long j2 = zVar.b;
        r rVar = (r) this.f27420a;
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            com.google.android.exoplayer2.source.rtsp.q qVar = new com.google.android.exoplayer2.source.rtsp.q(rVar, (t) immutableList.get(i2), i2, rVar.f18783h);
            rVar.f18780e.add(qVar);
            qVar.b.f(qVar.f18772a.b, rVar.f18778c, 0);
        }
        s sVar = (s) rVar.f18782g.b;
        sVar.f18808m = com.google.android.exoplayer2.util.x.D(j2 - zVar.f18833a);
        sVar.n = !(j2 == -9223372036854775807L);
        sVar.o = j2 == -9223372036854775807L;
        sVar.p = false;
        sVar.v();
    }

    public void G() {
        ((c0) this.f27420a).f20617m.n.post(new androidx.appcompat.app.y(this, 25));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r1 != (-1)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public androidx.camera.core.processing.b H(androidx.camera.core.imagecapture.b bVar, int i2) {
        byte[] bArr;
        byte[] bArrCopyOfRange;
        byte b2;
        androidx.camera.core.processing.b bVar2 = bVar.f1346a;
        b bVar3 = (b) this.f27420a;
        x0 x0Var = (x0) bVar2.f1738a;
        int i3 = 0;
        if (((IncorrectJpegMetadataQuirk) bVar3.f27420a) == null) {
            ByteBuffer byteBufferS = x0Var.j0()[0].s();
            bArrCopyOfRange = new byte[byteBufferS.capacity()];
            byteBufferS.rewind();
            byteBufferS.get(bArrCopyOfRange);
        } else {
            ByteBuffer byteBufferS2 = x0Var.j0()[0].s();
            int iCapacity = byteBufferS2.capacity();
            bArr = new byte[iCapacity];
            byteBufferS2.rewind();
            byteBufferS2.get(bArr);
            int i4 = 2;
            int i5 = 2;
            while (true) {
                if (i5 + 4 <= iCapacity && (b2 = bArr[i5]) == -1) {
                    if (b2 == -1 && bArr[i5 + 1] == -38) {
                        break;
                    }
                    i5 += (((bArr[i5 + 2] & 255) << 8) | (bArr[i5 + 3] & 255)) + 2;
                } else {
                    while (true) {
                        int i6 = i4 + 1;
                        if (i6 <= iCapacity) {
                            if (bArr[i4] == -1 && bArr[i6] == -40) {
                                i3 = i4;
                                break;
                            }
                            i4 = i6;
                            i2 = i2;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                }
            }
            bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, byteBufferS2.limit());
        }
        bArr = bArrCopyOfRange;
        androidx.camera.core.impl.utils.f fVar = bVar2.b;
        Objects.requireNonNull(fVar);
        return new androidx.camera.core.processing.b(bArr, fVar, i2, bVar2.f1740d, bVar2.f1741e, bVar2.f1742f, bVar2.f1743g, bVar2.f1744h);
    }

    public void J(Integer num) {
        this.f27420a = num;
    }

    public void K() {
        androidx.camera.core.u0 u0Var = (androidx.camera.core.u0) this.f27420a;
        synchronized (u0Var.p) {
            try {
                Integer num = (Integer) u0Var.p.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != u0Var.F()) {
                    u0Var.I();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.i0
    public void a() throws DashManifestStaleException {
        com.google.android.exoplayer2.source.dash.f fVar = (com.google.android.exoplayer2.source.dash.f) this.f27420a;
        fVar.A.a();
        DashManifestStaleException dashManifestStaleException = fVar.C;
        if (dashManifestStaleException != null) {
            throw dashManifestStaleException;
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(j jVar) {
        androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) this.f27420a;
        in.swiggy.android.feature.logout.a.o(dVar.b == null, "The result can only set once!");
        dVar.b = jVar;
        return "FutureChain[" + dVar + "]";
    }

    @Override // androidx.appcompat.view.menu.y
    public void b(n nVar, boolean z) {
        m0 m0Var;
        n0 n0Var = (n0) this.f27420a;
        n nVarL = nVar.l();
        int i2 = 0;
        boolean z2 = nVarL != nVar;
        if (z2) {
            nVar = nVarL;
        }
        m0[] m0VarArr = n0Var.L;
        int length = m0VarArr != null ? m0VarArr.length : 0;
        while (true) {
            if (i2 < length) {
                m0Var = m0VarArr[i2];
                if (m0Var != null && m0Var.f278h == nVar) {
                    break;
                } else {
                    i2++;
                }
            } else {
                m0Var = null;
                break;
            }
        }
        if (m0Var != null) {
            if (!z2) {
                n0Var.t(m0Var, z);
            } else {
                n0Var.r(m0Var.f272a, m0Var, nVarL);
                n0Var.t(m0Var, true);
            }
        }
    }

    @Override // androidx.appcompat.widget.e2
    public void d(n nVar, androidx.appcompat.view.menu.p pVar) {
        androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) this.f27420a;
        Handler handler = hVar.f457f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = hVar.f459h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (nVar == ((androidx.appcompat.view.menu.g) arrayList.get(i2)).b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        int i3 = i2 + 1;
        handler.postAtTime(new androidx.appcompat.view.menu.f(this, i3 < arrayList.size() ? (androidx.appcompat.view.menu.g) arrayList.get(i3) : null, pVar, nVar, 0), nVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // com.bumptech.glide.load.data.f
    public Object e() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f27420a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    public String f(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strSubstring = str.substring(7);
        int i2 = a.f27418d;
        byte[] bArrDecode = Base64.decode(strSubstring, 2);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrDecode, 0, 16);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, (SecretKeySpec) this.f27420a, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bArrDecode, 16, bArrDecode.length - 16);
        if (bArrDoFinal == null) {
            return null;
        }
        try {
            return new String(bArrDoFinal, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        return -1;
    }

    @Override // androidx.compose.animation.core.p
    public androidx.compose.animation.core.c0 get(int i2) {
        return (androidx.compose.animation.core.d0) this.f27420a;
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        h2 h2Var = k2Var.f9964a;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f27420a;
        if (!Objects.equals(coordinatorLayout.n, k2Var)) {
            coordinatorLayout.n = k2Var;
            boolean z = k2Var.d() > 0;
            coordinatorLayout.o = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!h2Var.o()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = coordinatorLayout.getChildAt(i2);
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    if (childAt.getFitsSystemWindows() && ((androidx.coordinatorlayout.widget.e) childAt.getLayoutParams()).f9567a != null && h2Var.o()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return k2Var;
    }

    public Object i(Object obj) throws Exception {
        androidx.camera.core.processing.b bVarI;
        androidx.camera.core.imagecapture.b bVar = (androidx.camera.core.imagecapture.b) obj;
        androidx.camera.core.processing.b bVar2 = bVar.f1346a;
        try {
            int i2 = bVar2.f1739c;
            Object obj2 = bVar2.f1738a;
            if (i2 == 35) {
                bVarI = I(bVar);
            } else {
                if (i2 != 256 && i2 != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + i2);
                }
                bVarI = H(bVar, i2);
            }
            ((x0) obj2).close();
            return bVarI;
        } catch (Throwable th) {
            ((x0) bVar2.f1738a).close();
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public /* bridge */ /* synthetic */ void j(f0 f0Var, long j2, long j3, boolean z) {
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        return (List) this.f27420a;
    }

    @Override // com.google.android.exoplayer2.source.c1
    public void l() {
        r rVar = (r) this.f27420a;
        rVar.b.post(new o(rVar, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.upstream.d0
    public void m(f0 f0Var, long j2, long j3) {
        com.google.android.exoplayer2.source.rtsp.f fVar = (com.google.android.exoplayer2.source.rtsp.f) f0Var;
        r rVar = (r) this.f27420a;
        long jS = rVar.s();
        ArrayList arrayList = rVar.f18780e;
        int i2 = 0;
        if (jS != 0) {
            while (i2 < arrayList.size()) {
                com.google.android.exoplayer2.source.rtsp.q qVar = (com.google.android.exoplayer2.source.rtsp.q) arrayList.get(i2);
                if (qVar.f18772a.b == fVar) {
                    qVar.a();
                    return;
                }
                i2++;
            }
            return;
        }
        if (rVar.v) {
            return;
        }
        ArrayList arrayList2 = rVar.f18781f;
        ArrayList arrayList3 = rVar.f18780e;
        m mVar = rVar.f18779d;
        mVar.getClass();
        try {
            mVar.close();
            w wVar = new w(new in.swiggy.android.mndutils.m(mVar));
            mVar.f18762i = wVar;
            wVar.a(mVar.k(mVar.f18761h));
            mVar.f18764k = null;
            mVar.p = false;
            mVar.f18766m = null;
        } catch (IOException e2) {
            ((r) mVar.b.f27420a).f18787l = new RtspMediaSource$RtspPlaybackException(e2);
        }
        com.google.android.exoplayer2.source.rtsp.d dVarL = rVar.f18783h.l();
        if (dVarL == null) {
            rVar.f18787l = new RtspMediaSource$RtspPlaybackException("No fallback data channel factory for TCP retry");
        } else {
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            ArrayList arrayList5 = new ArrayList(arrayList2.size());
            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                com.google.android.exoplayer2.source.rtsp.q qVar2 = (com.google.android.exoplayer2.source.rtsp.q) arrayList3.get(i3);
                boolean z = qVar2.f18774d;
                com.google.android.exoplayer2.source.rtsp.p pVar = qVar2.f18772a;
                if (z) {
                    arrayList4.add(qVar2);
                } else {
                    com.google.android.exoplayer2.source.rtsp.q qVar3 = new com.google.android.exoplayer2.source.rtsp.q(rVar, pVar.f18769a, i3, dVarL);
                    arrayList4.add(qVar3);
                    com.google.android.exoplayer2.source.rtsp.p pVar2 = qVar3.f18772a;
                    qVar3.b.f(pVar2.b, rVar.f18778c, 0);
                    if (arrayList2.contains(pVar)) {
                        arrayList5.add(pVar2);
                    }
                }
            }
            ImmutableList immutableListJ = ImmutableList.j(arrayList3);
            arrayList3.clear();
            arrayList3.addAll(arrayList4);
            arrayList2.clear();
            arrayList2.addAll(arrayList5);
            while (i2 < immutableListJ.size()) {
                ((com.google.android.exoplayer2.source.rtsp.q) immutableListJ.get(i2)).a();
                i2++;
            }
        }
        rVar.v = true;
    }

    @Override // androidx.appcompat.widget.e2
    public void n(n nVar, MenuItem menuItem) {
        ((androidx.appcompat.view.menu.h) this.f27420a).f457f.removeCallbacksAndMessages(nVar);
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        return 0L;
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onError(ErrorResponse errorResponse) {
        Deobfuscator$devicefingerprint$Release.getString(-65534461597059L);
        errorResponse.getClass();
        BureauAPI.submitGuard.a();
        ((DataCallback) this.f27420a).onError(errorResponse);
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onResult(SubmitResponse submitResponse) {
        Deobfuscator$devicefingerprint$Release.getString(-65500101858691L);
        submitResponse.getClass();
        BureauAPI.submitGuard.a();
        ((DataCallback) this.f27420a).onResult(submitResponse);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onSuccess(Bundle bundle) {
        ((com.amazon.identity.auth.device.authorization.c) this.f27420a).b.onSuccess(bundle);
    }

    @Override // androidx.compose.foundation.gestures.snapping.b
    public Object p(v0 v0Var, Float f2, Float f3, Function1 function1, kotlin.coroutines.d dVar) {
        float fFloatValue = f2.floatValue();
        float fFloatValue2 = f3.floatValue();
        Object objB = androidx.compose.foundation.gestures.snapping.h.b(v0Var, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, com.facebook.appevents.f.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue2, 28), (androidx.compose.animation.core.i) this.f27420a, function1, (ContinuationImpl) dVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : (androidx.compose.foundation.gestures.snapping.a) objB;
    }

    public String q(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bytes = null;
        if (str == null) {
            com.google.gson.internal.c.t("The data to be encrypted is null!");
            return null;
        }
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        int i2 = a.f27418d;
        try {
            bytes = str.getBytes("utf-8");
        } catch (UnsupportedEncodingException e2) {
            e2.toString();
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, (SecretKeySpec) this.f27420a, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(bytes, 0, bytes.length);
        byte[] bArr2 = new byte[bArrDoFinal.length + 16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        System.arraycopy(bArrDoFinal, 0, bArr2, 16, bArrDoFinal.length);
        return "AES_00|" + Base64.encodeToString(bArr2, 2);
    }

    public com.google.android.datatransport.cct.internal.r r() {
        return new com.google.android.datatransport.cct.internal.r((Integer) this.f27420a);
    }

    public ByteBuffer s() {
        return ((Image.Plane) this.f27420a).getBuffer();
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        com.google.android.exoplayer2.source.rtsp.f fVar = (com.google.android.exoplayer2.source.rtsp.f) f0Var;
        r rVar = (r) this.f27420a;
        if (!rVar.s) {
            rVar.f18786k = iOException;
        } else if (iOException.getCause() instanceof BindException) {
            int i3 = rVar.u;
            rVar.u = i3 + 1;
            if (i3 < 3) {
                return h0.f19583d;
            }
        } else {
            rVar.f18787l = new RtspMediaSource$RtspPlaybackException(fVar.b.b.toString(), iOException);
        }
        return h0.f19584e;
    }

    @Override // androidx.appcompat.view.menu.y
    public boolean u(n nVar) {
        Window.Callback callback;
        n0 n0Var = (n0) this.f27420a;
        if (nVar != nVar.l() || !n0Var.F || (callback = n0Var.f287l.getCallback()) == null || n0Var.Q) {
            return true;
        }
        callback.onMenuOpened(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, nVar);
        return true;
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void x() {
        r rVar = (r) this.f27420a;
        rVar.b.post(new o(rVar, 0));
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public v y(int i2, int i3) {
        com.google.android.exoplayer2.source.rtsp.q qVar = (com.google.android.exoplayer2.source.rtsp.q) ((r) this.f27420a).f18780e.get(i2);
        qVar.getClass();
        return qVar.f18773c;
    }

    @Override // com.bumptech.glide.load.data.f
    public void c() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public void onError(AuthError authError) {
        ((com.amazon.identity.auth.device.authorization.c) this.f27420a).b.onError(authError);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void v(com.google.android.exoplayer2.extractor.s sVar) {
    }

    public /* synthetic */ b(Object obj) {
        this.f27420a = obj;
    }

    public b(int i2) {
        switch (i2) {
            case 13:
                this.f27420a = new androidx.compose.runtime.collection.c(new androidx.compose.foundation.lazy.layout.p[16]);
                break;
            case 23:
                break;
            case 28:
                y1 y1Var = new y1();
                this.f27420a = y1Var;
                y1Var.f20142d.add("B3EEABB8EE11C2BE770B684D95219ECB");
                break;
            default:
                this.f27420a = (ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ExtraCroppingQuirk.class);
                break;
        }
    }

    public b(f1 f1Var, int i2) {
        switch (i2) {
            case 10:
                this.f27420a = (IncorrectJpegMetadataQuirk) f1Var.b(IncorrectJpegMetadataQuirk.class);
                break;
            default:
                this.f27420a = new b(f1Var, 10);
                break;
        }
    }
}
