package com.airbnb.lottie.network;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Size;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.o;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a3;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.utils.futures.n;
import androidx.camera.core.impl.y0;
import androidx.camera.core.x0;
import androidx.compose.animation.core.e1;
import androidx.compose.animation.core.q;
import androidx.compose.animation.u0;
import androidx.compose.foundation.g2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.layout.b1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.y;
import androidx.compose.ui.node.i1;
import androidx.concurrent.futures.k;
import androidx.work.RxWorker;
import coil.memory.MemoryCache$Key;
import coil.memory.g;
import com.android.volley.h;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.ErrorResponsePayloadCallback;
import com.bureau.devicefingerprint.models.GetPayloadError;
import com.bureau.devicefingerprint.models.SubmitResponse;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.i;
import com.google.android.material.button.MaterialButtonToggleGroup;
import defpackage.w;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import io.reactivex.u;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import kotlin.jvm.functions.Function1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements l, androidx.camera.core.impl.utils.futures.c, y0, k, u, g, j, DataCallback, com.google.android.exoplayer2.source.dash.g, j0, s, com.google.android.material.button.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14454a;
    public final Object b;

    /* JADX WARN: Code duplicated, block: B:14:0x002a A[PHI: r10
  0x002a: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x001a, B:10:0x0023, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public d(int[] iArr, float[] fArr, float[][] fArr2) {
        int i2;
        this.f14454a = 10;
        int i3 = 1;
        int length = fArr.length - 1;
        q[][] qVarArr = new q[length][];
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        while (i6 < length) {
            int i7 = iArr[i6];
            int i8 = 3;
            if (i7 == 0) {
                i2 = i8;
            } else if (i7 == i3) {
                i4 = i3;
                i2 = i4;
            } else {
                if (i7 != 2) {
                    if (i7 != 3) {
                        i8 = 4;
                        if (i7 != 4) {
                            i8 = 5;
                            if (i7 != 5) {
                                i2 = i5;
                            } else {
                                i2 = i8;
                            }
                        } else {
                            i2 = i8;
                        }
                    } else {
                        if (i4 != i3) {
                            i4 = i3;
                        }
                        i2 = i4;
                    }
                }
                i4 = 2;
                i2 = i4;
            }
            float[] fArr3 = fArr2[i6];
            int i9 = i6 + 1;
            float[] fArr4 = fArr2[i9];
            float f2 = fArr[i6];
            float f3 = fArr[i9];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            q[] qVarArr2 = new q[length2];
            int i10 = 0;
            while (i10 < length2) {
                int i11 = i10 * 2;
                int i12 = i10;
                int i13 = i11 + 1;
                qVarArr2[i12] = new q(i2, f2, f3, fArr3[i11], fArr3[i13], fArr4[i11], fArr4[i13]);
                i10 = i12 + 1;
            }
            qVarArr[i6] = qVarArr2;
            i6 = i9;
            i5 = i2;
            i3 = 1;
        }
        this.b = qVarArr;
    }

    public static String p(String str, FileExtension fileExtension, boolean z) {
        String strTempExtension = z ? fileExtension.tempExtension() : fileExtension.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strTempExtension.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return w.D("lottie_cache_", strReplaceAll, strTempExtension);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long A() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long B(long j2, long j3) {
        return 1L;
    }

    public void C(h hVar, com.android.volley.l lVar, com.google.common.util.concurrent.h hVar2) {
        hVar.markDelivered();
        hVar.addMarker("post-response");
        ((androidx.core.os.g) this.b).execute(new androidx.core.provider.j(2, hVar, lVar, hVar2));
    }

    public b1 D(int i2, e1 e1Var) {
        d0 d0Var = (d0) this.b;
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            androidx.compose.foundation.lazy.u uVar = (androidx.compose.foundation.lazy.u) ((w2) d0Var.f3760f).getValue();
            return d0Var.q.a(i2, uVar.f4269j, d0Var.f3758d, new g2(e1Var, i2, uVar, 1));
        } finally {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
        }
    }

    public File E(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(x(), p(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    @Override // androidx.camera.core.impl.y0
    public void a(Object obj) {
        ((androidx.core.util.a) this.b).accept(obj);
    }

    @Override // com.google.android.gms.common.api.internal.s
    public void accept(Object obj, Object obj2) throws RemoteException {
        com.google.android.gms.common.moduleinstall.internal.b bVar = new com.google.android.gms.common.moduleinstall.internal.b(1, (i) obj2);
        com.google.android.gms.common.moduleinstall.internal.a aVar = (com.google.android.gms.common.moduleinstall.internal.a) ((com.google.android.gms.common.moduleinstall.internal.d) obj).getService();
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) this.b;
        Parcel parcelZaa = aVar.zaa();
        zac.zac(parcelZaa, bVar);
        zac.zab(parcelZaa, apiFeatureRequest);
        zac.zac(parcelZaa, null);
        aVar.zac(2, parcelZaa);
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        n nVar = (n) this.b;
        in.swiggy.android.feature.logout.a.o(nVar.f1599f == null, "The result can only set once!");
        nVar.f1599f = jVar;
        return "ListFuture[" + this + "]";
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long b(long j2) {
        return 0L;
    }

    @Override // coil.memory.g
    public void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        ((coil.memory.f) this.b).d(memoryCache$Key, bitmap, map, androidx.appcompat.app.d0.p(bitmap));
    }

    public boolean equals(Object obj) {
        switch (this.f14454a) {
            case 7:
                return ((androidx.camera.core.g) this.b).equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long f(long j2, long j3) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long g(long j2, long j3) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public com.google.android.exoplayer2.source.dash.manifest.j h(long j2) {
        return (com.google.android.exoplayer2.source.dash.manifest.j) this.b;
    }

    public int hashCode() {
        switch (this.f14454a) {
            case 7:
                return ((androidx.camera.core.g) this.b).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public int i() {
        return q() | (q() << 8);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long j(long j2, long j3) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.j0
    public Object k(Uri uri, com.google.android.exoplayer2.upstream.k kVar) throws ParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = ((XmlPullParserFactory) this.b).newPullParser();
            xmlPullParserNewPullParser.setInput(kVar, null);
            return (com.google.android.exoplayer2.source.smoothstreaming.manifest.c) new com.google.android.exoplayer2.source.smoothstreaming.manifest.g(uri.toString()).e(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e2) {
            throw ParserException.b(null, e2);
        }
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean l(androidx.appcompat.view.menu.n nVar, MenuItem menuItem) {
        boolean zOnMenuItemClick;
        androidx.appcompat.widget.q qVar = ((ActionMenuView) this.b).A;
        if (qVar != null) {
            Toolbar toolbar = (Toolbar) ((f.b) qVar).f27420a;
            if (toolbar.G.a(menuItem)) {
                zOnMenuItemClick = true;
            } else {
                a3 a3Var = toolbar.I;
                zOnMenuItemClick = a3Var != null ? a3Var.onMenuItemClick(menuItem) : false;
            }
            if (zOnMenuItemClick) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public int m(int i2, byte[] bArr) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        int iMin = Math.min(i2, byteBuffer.remaining());
        if (iMin == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, iMin);
        return iMin;
    }

    @Override // androidx.appcompat.view.menu.l
    public void n(androidx.appcompat.view.menu.n nVar) {
        l lVar = ((ActionMenuView) this.b).v;
        if (lVar != null) {
            lVar.n(nVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long o(long j2) {
        return 1L;
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onError(ErrorResponse errorResponse) {
        Deobfuscator$devicefingerprint$Release.getString(-69472946607491L);
        errorResponse.getClass();
        ((com.google.android.gms.auth.api.signin.internal.h) this.b).onError(new ErrorResponsePayloadCallback(GetPayloadError.UNKNOWN, errorResponse.getEventId()));
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) throws Exception {
        ((x0) this.b).close();
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onResult(SubmitResponse submitResponse) {
        Deobfuscator$devicefingerprint$Release.getString(-69438586869123L);
        submitResponse.getClass();
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.b;
        Objects.requireNonNull(bVar);
        jVar.a(new o(bVar, 24), RxWorker.f12338e);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f14454a) {
            case 6:
                break;
            default:
                ((androidx.concurrent.futures.j) this.b).b(obj);
                break;
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public short q() throws DefaultImageHeaderParser$Reader$EndOfFileException {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    public File r(String str) {
        File file = new File(x(), p(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(x(), p(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(x(), p(str, FileExtension.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    public a1 s(androidx.compose.ui.layout.e eVar, i1 i1Var, long j2) {
        return ((u0) ((androidx.compose.ui.layout.f) this.b)).a1(eVar, i1Var, j2);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.j
    public long skip(long j2) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        int iMin = (int) Math.min(byteBuffer.remaining(), j2);
        byteBuffer.position(byteBuffer.position() + iMin);
        return iMin;
    }

    public a1 t(y yVar, i1 i1Var, long j2) {
        return ((androidx.compose.ui.node.w) this.b).i(yVar, i1Var, j2);
    }

    public String toString() {
        switch (this.f14454a) {
            case 7:
                return ((androidx.camera.core.g) this.b).toString();
            default:
                return super.toString();
        }
    }

    public View u(int i2) {
        if (i2 == 0) {
            return new View(((androidx.appcompat.app.u0) this.b).f319a.f659a.getContext());
        }
        return null;
    }

    public void v(int i2) {
        if (i2 == 0) {
            androidx.appcompat.app.u0 u0Var = (androidx.appcompat.app.u0) this.b;
            if (u0Var.f321d) {
                return;
            }
            u0Var.f319a.f669l = true;
            u0Var.f321d = true;
        }
    }

    public void w() {
        ((MaterialButtonToggleGroup) this.b).invalidate();
    }

    public File x() {
        File file = new File(((com.airbnb.lottie.c) this.b).f14139a.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // coil.memory.g
    public coil.memory.a y(MemoryCache$Key memoryCache$Key) {
        return null;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public boolean z() {
        return true;
    }

    @Override // androidx.camera.core.impl.y0
    public void onError(Throwable th) {
        switch (this.f14454a) {
            case 8:
                in.swiggy.android.instamart_widgets.di.b.v("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
                break;
            default:
                ((androidx.concurrent.futures.j) this.b).d(th);
                break;
        }
    }

    @Override // coil.memory.g
    public void c(int i2) {
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long e(long j2, long j3) {
        return j3;
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f14454a = i2;
        this.b = obj;
    }

    public d(Context context, ArrayList arrayList) {
        this.f14454a = 27;
        TreeSet<String> treeSet = new TreeSet();
        this.b = treeSet;
        treeSet.clear();
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(arrayList);
        if (context != null) {
            hashSet.add(context.getApplicationContext().getPackageName());
        }
        for (String str : hashSet) {
            boolean z = true;
            for (String str2 : treeSet) {
                if (!str.startsWith(str2)) {
                    if (!str2.startsWith(str)) {
                        break;
                    }
                    treeSet.remove(str2);
                    break;
                }
                z = false;
            }
            if (z) {
                treeSet.add(str);
            }
        }
    }

    public d(Handler handler) {
        this.f14454a = 18;
        this.b = new androidx.core.os.g(handler, 3);
    }

    public /* synthetic */ d(com.google.android.gms.common.moduleinstall.internal.c cVar, ApiFeatureRequest apiFeatureRequest) {
        this.f14454a = 28;
        this.b = apiFeatureRequest;
    }

    public d(int i2) {
        this.f14454a = i2;
        switch (i2) {
            case 25:
                try {
                    this.b = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e2) {
                    retrofit2.b.c("Couldn't create XmlPullParserFactory instance", e2);
                    throw null;
                }
            default:
                this.b = (ExtraCroppingQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ExtraCroppingQuirk.class);
                return;
        }
    }

    public d(f1 f1Var) {
        this.f14454a = 4;
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) f1Var.b(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.b = null;
        } else {
            this.b = aeFpsRangeLegacyQuirk.f1002a;
        }
    }

    public d(Serializable serializable) {
        this.f14454a = 1;
        this.b = serializable;
    }

    public d(int i2, Rect rect, Size size) {
        this.f14454a = 7;
        this.b = new androidx.camera.core.g(i2, rect, size);
    }

    public d(ByteBuffer byteBuffer) {
        this.f14454a = 19;
        this.b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
