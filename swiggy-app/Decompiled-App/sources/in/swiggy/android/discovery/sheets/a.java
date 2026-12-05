package in.swiggy.android.discovery.sheets;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.camera2.CaptureResult;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import androidx.appcompat.app.c0;
import androidx.camera.camera2.internal.d;
import androidx.camera.camera2.internal.d2;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.s1;
import androidx.camera.core.n0;
import androidx.camera.core.x0;
import androidx.compose.foundation.layout.g;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.b0;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.c;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import androidx.preference.e;
import com.bumptech.glide.load.engine.cache.b;
import com.caverock.androidsvg.n;
import com.facebook.f;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.mediacodec.i;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.mediacodec.k;
import com.google.android.exoplayer2.source.rtsp.w;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.gms.ads.internal.client.p1;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.k0;
import kotlin.coroutines.h;
import kotlin.ranges.r;
import kotlin.text.Regex;
import kotlin.text.x;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class a implements d, m, g, b0, c, e, h, coil.network.d, b, com.bumptech.glide.manager.g, f, com.google.android.exoplayer2.extractor.ogg.g, j, j0, d0, com.google.android.gms.ads.internal.util.client.f {
    public static a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42444a;

    public a(Context context, c0 c0Var) {
        this.f42444a = 5;
        context.getClass();
        ViewConfiguration.get(context).getScaledTouchSlop();
        new GestureDetector(context, new androidx.camera.view.impl.a(this, 0));
    }

    public static MediaCodec D(i iVar) throws IOException {
        iVar.f17936a.getClass();
        String str = iVar.f17936a.f17940a;
        String strValueOf = String.valueOf(str);
        com.google.android.exoplayer2.util.c.b(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        com.google.android.exoplayer2.util.c.m();
        return mediaCodecCreateByCodecName;
    }

    public static String G() {
        Deobfuscator$devicefingerprint$Release.getString(-52275897554307L);
        return new Regex(Deobfuscator$devicefingerprint$Release.getString(-52525005657475L)).replace(x.t(x.t("-----BEGIN PUBLIC KEY-----MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3DHNjMcMZC2uBUJcn25aoOe/z0AqqbOP2od7ag4sNW/MbvAD8wXu0QmnHIlhdYrdMurlZbtQqj23RhYqvw6/qMI5+Crf2O/nvz+QBr0UahowTszPo6Q3HTQyoBzJeP1ZuddkO/T2JOcCbfRup+5Te33ThPqvaw224LKZceYurtlC4CyrePt8HODAJdqcFIQeuE7u4MaOyA52dH2M37iiDdRO9FB+t1ILNZsLz8TjXd2JhB2WUebO/uoCUscSIKapD46AarfSNtDeGHSde5D5oeNVY9NfwjxucISbgZn7amxqAElBNnRJzzqUT40KB+WLzyUF0GUpSneKHIE/PRSzewIDAQAB-----END PUBLIC KEY-----", Deobfuscator$devicefingerprint$Release.getString(-52293077423491L), Deobfuscator$devicefingerprint$Release.getString(-52409041540483L), false), Deobfuscator$devicefingerprint$Release.getString(-52413336507779L), Deobfuscator$devicefingerprint$Release.getString(-52520710690179L), false), Deobfuscator$devicefingerprint$Release.getString(-52537890559363L));
    }

    public static void H() {
        File[] fileArrListFiles;
        if (com.facebook.internal.x.l0()) {
            return;
        }
        File fileB = coil3.svg.internal.a.B();
        int i2 = 0;
        if (fileB == null) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = fileB.listFiles(new com.facebook.internal.instrument.d(i2));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(coil3.network.g.G(file));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((com.facebook.internal.instrument.c) obj).a()) {
                arrayList2.add(obj);
            }
        }
        List listS0 = CollectionsKt.s0(new d2(5), arrayList2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = r.k(0, Math.min(listS0.size(), 5)).iterator();
        while (((kotlin.ranges.j) it).f87490c) {
            jSONArray.put(listS0.get(((k0) it).nextInt()));
        }
        coil3.svg.internal.a.N("crash_reports", jSONArray, new com.facebook.internal.instrument.anrreport.b(listS0, 1));
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public k A(i iVar) {
        MediaCodec mediaCodecD = null;
        try {
            mediaCodecD = D(iVar);
            com.google.android.exoplayer2.util.c.b("configureCodec");
            mediaCodecD.configure(iVar.b, iVar.f17938d, iVar.f17939e, 0);
            com.google.android.exoplayer2.util.c.m();
            com.google.android.exoplayer2.util.c.b("startCodec");
            mediaCodecD.start();
            com.google.android.exoplayer2.util.c.m();
            return new io.ktor.client.plugins.api.c(mediaCodecD);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodecD != null) {
                mediaCodecD.release();
            }
            throw e2;
        }
    }

    public Object C(Object obj) throws Throwable {
        Throwable th;
        defpackage.b bVar;
        Bitmap bitmapCreateBitmap;
        androidx.camera.core.processing.b bVar2 = (androidx.camera.core.processing.b) obj;
        defpackage.b bVar3 = null;
        try {
            try {
                int i2 = bVar2.f1739c;
                Object obj2 = bVar2.f1738a;
                int i3 = bVar2.f1742f;
                if (i2 == 35) {
                    x0 x0Var = (x0) obj2;
                    boolean z = i3 % 180 != 0;
                    bVar = new defpackage.b(androidx.transition.h.x(z ? x0Var.getHeight() : x0Var.getWidth(), z ? x0Var.getWidth() : x0Var.getHeight(), 1, 2));
                    try {
                        n0 n0VarD = ImageProcessingUtil.d(x0Var, bVar, ByteBuffer.allocateDirect(x0Var.getWidth() * x0Var.getHeight() * 4), i3, false);
                        x0Var.close();
                        if (n0VarD == null) {
                            throw new ImageCaptureException("Can't covert YUV to RGB", null);
                        }
                        bitmapCreateBitmap = androidx.camera.core.internal.utils.a.b(n0VarD);
                        n0VarD.close();
                    } catch (UnsupportedOperationException e2) {
                        e = e2;
                        throw new ImageCaptureException("Can't convert " + (bVar2.f1739c == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        bVar3 = bVar;
                        if (bVar3 == null) {
                            throw th;
                        }
                        bVar3.close();
                        throw th;
                    }
                } else {
                    if (i2 != 256) {
                        throw new IllegalArgumentException("Invalid postview image format : " + bVar2.f1739c);
                    }
                    x0 x0Var2 = (x0) obj2;
                    Bitmap bitmapB = androidx.camera.core.internal.utils.a.b(x0Var2);
                    x0Var2.close();
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i3);
                    bVar = null;
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapB, 0, 0, bitmapB.getWidth(), bitmapB.getHeight(), matrix, true);
                }
                if (bVar != null) {
                    bVar.close();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnsupportedOperationException e3) {
            e = e3;
        }
    }

    public Signature[] E(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean F(CharSequence charSequence) {
        return charSequence instanceof androidx.core.text.d;
    }

    @Override // androidx.camera.core.impl.m
    public s1 b() {
        return s1.b;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$FlashState c() {
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // coil.network.d
    public boolean d() {
        return true;
    }

    @Override // androidx.camera.camera2.internal.d
    public CamcorderProfile f(int i2, int i3) {
        return CamcorderProfile.get(i2, i3);
    }

    @Override // androidx.preference.e
    public CharSequence g(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f11286a.getString(androidx.preference.i.not_set);
        }
        return null;
    }

    @Override // androidx.camera.core.impl.m
    public long getTimestamp() {
        return -1L;
    }

    @Override // com.facebook.f
    public String i() {
        return "fb_extend_sso_token";
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public /* bridge */ /* synthetic */ void j(f0 f0Var, long j2, long j3, boolean z) {
    }

    @Override // com.google.android.exoplayer2.upstream.j0
    public Object k(Uri uri, com.google.android.exoplayer2.upstream.k kVar) {
        return Long.valueOf(com.google.android.exoplayer2.util.x.G(new BufferedReader(new InputStreamReader(kVar)).readLine()));
    }

    @Override // com.bumptech.glide.load.engine.cache.b
    public File l(com.bumptech.glide.load.d dVar) {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public /* bridge */ /* synthetic */ void m(f0 f0Var, long j2, long j3) {
    }

    @Override // androidx.camera.core.impl.m
    public CaptureResult n() {
        return null;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AfState o() {
        return CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AwbState r() {
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // com.bumptech.glide.manager.g
    public void s(com.bumptech.glide.manager.i iVar) {
        iVar.onStart();
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        return h0.f19584e;
    }

    public String toString() {
        switch (this.f42444a) {
            case 6:
                return "AbsoluteArrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public s u() {
        return new com.google.android.exoplayer2.extractor.n(-9223372036854775807L);
    }

    @Override // com.facebook.f
    public String v() {
        return "oauth/access_token";
    }

    @Override // androidx.camera.camera2.internal.d
    public boolean w(int i2, int i3) {
        return CamcorderProfile.hasProfile(i2, i3);
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AeState x() {
        return CameraCaptureMetaData$AeState.UNKNOWN;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public long y(com.google.android.exoplayer2.extractor.k kVar) {
        return -1L;
    }

    @Override // androidx.compose.foundation.layout.g
    public void z(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        androidx.compose.foundation.layout.k.s(i2, iArr, iArr2, false);
    }

    @Override // com.google.android.gms.ads.internal.util.client.f
    public Object zza(Object obj) {
        IBinder iBinder = (IBinder) obj;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
        return iInterfaceQueryLocalInterface instanceof p1 ? (p1) iInterfaceQueryLocalInterface : new p1(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
    }

    @Override // coil.network.d
    public void shutdown() {
    }

    public /* synthetic */ a(int i2) {
        this.f42444a = i2;
    }

    public a(w wVar) {
        this.f42444a = 27;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public void B(long j2) {
    }

    @Override // com.bumptech.glide.manager.g
    public void h(com.bumptech.glide.manager.i iVar) {
    }

    @Override // androidx.datastore.core.c
    public Object p(CorruptionException corruptionException) throws CorruptionException {
        throw corruptionException;
    }

    @Override // com.bumptech.glide.load.engine.cache.b
    public void q(com.bumptech.glide.load.d dVar, com.facebook.applinks.c cVar) {
    }

    @Override // androidx.core.view.b0
    public void onScrollLimit(int i2, int i3, int i4, boolean z) {
    }

    @Override // androidx.core.view.b0
    public void onScrollProgress(int i2, int i3, int i4, int i5) {
    }
}
