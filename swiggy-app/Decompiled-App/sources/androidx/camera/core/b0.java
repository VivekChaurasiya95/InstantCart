package androidx.camera.core;

import android.content.ClipData;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import android.view.Display;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.CDNAssetLoader;
import com.android.volley.VolleyError;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements d0, androidx.camera.core.impl.q0, androidx.compose.foundation.layout.i, kotlin.properties.c, kotlin.properties.d, androidx.work.multiprocess.l, com.android.volley.j, com.facebook.appevents.internal.j, com.google.android.datatransport.runtime.synchronization.a, com.google.android.exoplayer2.util.h, com.google.android.exoplayer2.extractor.c, com.google.android.exoplayer2.mediacodec.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1299a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i2) {
        this.f1299a = i2;
        this.b = obj;
    }

    @Override // androidx.work.multiprocess.l
    public void a(IInterface iInterface, androidx.work.multiprocess.m mVar) {
        RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = (RemoteListenableDelegatingWorker) this.b;
        androidx.work.multiprocess.c cVar = (androidx.work.multiprocess.c) iInterface;
        cVar.getClass();
        String string = remoteListenableDelegatingWorker.f12845f.f12340a.toString();
        string.getClass();
        byte[] bArrL = com.facebook.appevents.cloudbridge.c.L(new ParcelableInterruptRequest(string, remoteListenableDelegatingWorker.getStopReason()));
        bArrL.getClass();
        androidx.work.multiprocess.a aVar = (androidx.work.multiprocess.a) cVar;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(androidx.work.multiprocess.c.V0);
            parcelObtain.writeByteArray(bArrL);
            parcelObtain.writeStrongInterface(mVar);
            aVar.f12860a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.camera.core.d0
    public void analyze(x0 x0Var) {
        d0 d0Var = (d0) this.b;
        g0 g0Var = i0.u;
        d0Var.analyze(x0Var);
    }

    @Override // com.facebook.appevents.internal.j
    public void b(File file) {
        HashMap map;
        HashMap map2;
        com.facebook.appevents.ml.b bVar;
        HashMap map3;
        ArrayList<com.facebook.appevents.ml.d> arrayList = (ArrayList) this.b;
        file.getClass();
        HashMap map4 = com.facebook.appevents.ml.b.f16177m;
        int i2 = 0;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.ml.h.class)) {
            map = null;
            break;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int iAvailable = fileInputStream.available();
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            byte[] bArr = new byte[iAvailable];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (iAvailable >= 4) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i3 = byteBufferWrap.getInt();
                int i4 = i3 + 4;
                if (iAvailable >= i4) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, 4, i3, Charsets.UTF_8));
                    JSONArray jSONArrayNames = jSONObject.names();
                    int length = jSONArrayNames.length();
                    String[] strArr = new String[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        strArr[i5] = jSONArrayNames.getString(i5);
                    }
                    int i6 = 1;
                    if (length > 1) {
                        Arrays.sort(strArr);
                    }
                    map = new HashMap();
                    int i7 = 0;
                    while (i7 < length) {
                        String str = strArr[i7];
                        if (str != null) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            int length2 = jSONArray.length();
                            int[] iArr = new int[length2];
                            int i8 = i6;
                            int i9 = i8;
                            for (int i10 = i2; i10 < length2; i10++) {
                                int i11 = jSONArray.getInt(i10);
                                iArr[i10] = i11;
                                i9 *= i11;
                            }
                            int i12 = i9 * 4;
                            int i13 = i4 + i12;
                            if (i13 <= iAvailable) {
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i4, i12);
                                byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                                com.facebook.appevents.ml.a aVar = new com.facebook.appevents.ml.a(iArr);
                                byteBufferWrap2.asFloatBuffer().get(aVar.f16176c, 0, i9);
                                map.put(str, aVar);
                                i4 = i13;
                            }
                        }
                        i7++;
                        i2 = 0;
                        i6 = 1;
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.ml.h.class);
        }
        map = null;
        break;
        if (map == null) {
            map2 = null;
            break;
        }
        map2 = new HashMap();
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.ml.b.class)) {
            map3 = null;
        } else {
            try {
                map3 = com.facebook.appevents.ml.b.f16177m;
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.ml.b.class);
                map3 = null;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (map3.containsKey(entry.getKey()) && (str2 = (String) map3.get(entry.getKey())) == null) {
                map2 = null;
                break;
            }
            map2.put(str2, entry.getValue());
        }
        if (map2 == null) {
            bVar = null;
        } else {
            try {
                bVar = new com.facebook.appevents.ml.b(map2);
            } catch (Exception unused2) {
                bVar = null;
            }
        }
        if (bVar != null) {
            for (com.facebook.appevents.ml.d dVar : arrayList) {
                StringBuilder sb = new StringBuilder();
                sb.append(dVar.f16190a);
                sb.append('_');
                String strR = androidx.camera.camera2.internal.l.r(sb, dVar.f16192d, "_rule");
                String str3 = dVar.f16191c;
                androidx.camera.camera2.interop.d dVar2 = new androidx.camera.camera2.interop.d(13, dVar, bVar);
                File file2 = new File(com.facebook.appevents.ml.h.a(), strR);
                if (str3 == null || file2.exists()) {
                    dVar2.b(file2);
                } else {
                    AsyncTaskInstrumentation.execute(new com.facebook.appevents.internal.k(str3, file2, dVar2), new String[0]);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.c
    public long c(long j2) {
        com.google.android.exoplayer2.extractor.o oVar = (com.google.android.exoplayer2.extractor.o) this.b;
        return com.google.android.exoplayer2.util.x.j((j2 * ((long) oVar.f17477e)) / Constants.Network.MAX_PAYLOAD_SIZE, 0L, oVar.f17482j - 1);
    }

    @Override // androidx.camera.core.impl.q0
    public void d(androidx.camera.core.impl.r0 r0Var) {
        boolean z;
        int i2 = this.f1299a;
        boolean z2 = true;
        Object obj = this.b;
        switch (i2) {
            case 2:
                b1 b1Var = (b1) obj;
                synchronized (b1Var.f1300a) {
                    b1Var.f1301c++;
                    break;
                }
                b1Var.g(r0Var);
                return;
            default:
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) obj;
                int i3 = 10;
                try {
                    x0 x0VarA = r0Var.a();
                    if (x0VarA != null) {
                        kVar.B(x0VarA);
                        return;
                    }
                    androidx.camera.core.imagecapture.o oVar = (androidx.camera.core.imagecapture.o) kVar.f1365c;
                    if (oVar != null) {
                        int i4 = oVar.f1383a;
                        ImageCaptureException imageCaptureException = new ImageCaptureException("Failed to acquire latest image", null);
                        in.swiggy.android.nux.fragments.b.v();
                        androidx.camera.core.imagecapture.o oVar2 = (androidx.camera.core.imagecapture.o) kVar.f1365c;
                        if (oVar2 == null || oVar2.f1383a != i4) {
                            return;
                        }
                        androidx.camera.core.imagecapture.p pVar = oVar2.f1388g;
                        androidx.camera.core.imagecapture.f fVar = pVar.f1393a;
                        in.swiggy.android.nux.fragments.b.v();
                        if (pVar.f1398g) {
                            return;
                        }
                        in.swiggy.android.nux.fragments.b.v();
                        int i5 = fVar.f1352a;
                        if (i5 > 0) {
                            fVar.f1352a = i5 - 1;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            in.swiggy.android.nux.fragments.b.v();
                            fVar.b.execute(new androidx.appcompat.app.q(i3, fVar, imageCaptureException));
                        }
                        pVar.a();
                        pVar.f1396e.d(imageCaptureException);
                        if (z) {
                            pVar.b.d(fVar);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (IllegalStateException e2) {
                    androidx.camera.core.imagecapture.o oVar3 = (androidx.camera.core.imagecapture.o) kVar.f1365c;
                    if (oVar3 != null) {
                        int i6 = oVar3.f1383a;
                        ImageCaptureException imageCaptureException2 = new ImageCaptureException("Failed to acquire latest image", e2);
                        in.swiggy.android.nux.fragments.b.v();
                        androidx.camera.core.imagecapture.o oVar4 = (androidx.camera.core.imagecapture.o) kVar.f1365c;
                        if (oVar4 == null || oVar4.f1383a != i6) {
                            return;
                        }
                        androidx.camera.core.imagecapture.p pVar2 = oVar4.f1388g;
                        androidx.camera.core.imagecapture.f fVar2 = pVar2.f1393a;
                        in.swiggy.android.nux.fragments.b.v();
                        if (pVar2.f1398g) {
                            return;
                        }
                        in.swiggy.android.nux.fragments.b.v();
                        int i7 = fVar2.f1352a;
                        if (i7 > 0) {
                            fVar2.f1352a = i7 - 1;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            in.swiggy.android.nux.fragments.b.v();
                            fVar2.b.execute(new androidx.appcompat.app.q(i3, fVar2, imageCaptureException2));
                        }
                        pVar2.a();
                        pVar2.f1396e.d(imageCaptureException2);
                        if (z2) {
                            pVar2.b.d(fVar2);
                            return;
                        }
                        return;
                    }
                    return;
                }
        }
    }

    @Override // androidx.compose.foundation.layout.i
    public int e(int i2, LayoutDirection layoutDirection) {
        int i3 = this.f1299a;
        Object obj = this.b;
        switch (i3) {
            case 5:
                return ((androidx.compose.ui.e) obj).a(0, i2, layoutDirection);
            default:
                return ((androidx.compose.ui.f) obj).a(0, i2);
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        int i2 = this.f1299a;
        Object obj = this.b;
        switch (i2) {
            case 14:
                com.google.android.datatransport.runtime.scheduling.persistence.j jVar = (com.google.android.datatransport.runtime.scheduling.persistence.j) obj;
                Integer num = (Integer) jVar.e(new com.google.android.datatransport.runtime.scheduling.persistence.e(jVar, jVar.b.e() - jVar.f16827d.f16810d));
                num.getClass();
                return num;
            default:
                androidx.work.impl.model.o oVar = (androidx.work.impl.model.o) obj;
                SQLiteDatabase sQLiteDatabaseA = ((com.google.android.datatransport.runtime.scheduling.persistence.j) oVar.f12637c).a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    Cursor cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseA, "SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            byte[] bArrDecode = null;
                            if (!cursorRawQuery.moveToNext()) {
                                cursorRawQuery.close();
                                sQLiteDatabaseA.setTransactionSuccessful();
                                sQLiteDatabaseA.endTransaction();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((androidx.work.impl.model.z) oVar.f12638d).L((com.google.android.datatransport.runtime.j) it.next(), 1, false);
                                }
                                return null;
                            }
                            androidx.work.impl.model.z zVarA = com.google.android.datatransport.runtime.j.a();
                            zVarA.N(cursorRawQuery.getString(1));
                            zVarA.S(com.google.android.datatransport.runtime.util.a.valueOf(cursorRawQuery.getInt(2)));
                            String string = cursorRawQuery.getString(3);
                            if (string != null) {
                                bArrDecode = Base64.decode(string, 0);
                            }
                            zVarA.f12685c = bArrDecode;
                            arrayList.add(zVarA.e());
                        }
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseA.endTransaction();
                    throw th2;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.r
    public int f(Object obj) {
        try {
            return ((com.google.android.exoplayer2.mediacodec.l) obj).c((com.google.android.exoplayer2.o0) this.b) ? 1 : 0;
        } catch (MediaCodecUtil$DecoderQueryException unused) {
            return -1;
        }
    }

    @Override // com.android.volley.j
    public void g(VolleyError volleyError) throws IOException {
        int i2 = this.f1299a;
        Object obj = this.b;
        switch (i2) {
            case 11:
                RiveAnimationView.loadFromNetwork$lambda$5((String) obj, volleyError);
                break;
            default:
                CDNAssetLoader.loadContents$lambda$0((CDNAssetLoader) obj, volleyError);
                break;
        }
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        return SavedStateHandleSaverKt.saveable$lambda$1$0(this.b, obj, kVar);
    }

    public boolean h(com.google.android.gms.auth.api.signin.internal.h hVar, int i2, Bundle bundle) {
        androidx.core.view.d cVar;
        AppCompatEditText appCompatEditText = (AppCompatEditText) this.b;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 25 && (i2 & 1) != 0) {
            try {
                ((androidx.core.view.inputmethod.f) hVar.b).j();
                Parcelable parcelable = (Parcelable) ((androidx.core.view.inputmethod.f) hVar.b).f();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e2) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e2);
                return false;
            }
        }
        androidx.core.view.inputmethod.f fVar = (androidx.core.view.inputmethod.f) hVar.b;
        ClipData clipData = new ClipData(fVar.b(), new ClipData.Item(fVar.i()));
        if (i3 >= 31) {
            cVar = new androidx.core.view.c(clipData, 2);
        } else {
            androidx.core.view.e eVar = new androidx.core.view.e();
            eVar.b = clipData;
            eVar.f9897c = 2;
            cVar = eVar;
        }
        cVar.a(fVar.k());
        cVar.setExtras(bundle);
        return androidx.core.view.x0.k(appCompatEditText, cVar.build()) == null;
    }

    public void i(Display display) {
        com.google.android.exoplayer2.video.q qVar = (com.google.android.exoplayer2.video.q) this.b;
        qVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            qVar.f19834k = refreshRate;
            qVar.f19835l = (refreshRate * 80) / 100;
        } else {
            LogInstrumentation.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            qVar.f19834k = -9223372036854775807L;
            qVar.f19835l = -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        int i2 = this.f1299a;
        Object obj2 = this.b;
        switch (i2) {
            case 16:
                ((com.google.android.exoplayer2.m1) obj).onMediaMetadataChanged((com.google.android.exoplayer2.z0) obj2);
                break;
            case 17:
                ((com.google.android.exoplayer2.m1) obj).onTrackSelectionParametersChanged((com.google.android.exoplayer2.trackselection.w) obj2);
                break;
            case 18:
                ((com.google.android.exoplayer2.m1) obj).onCues((List) obj2);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((com.google.android.exoplayer2.m1) obj).onMediaMetadataChanged(((com.google.android.exoplayer2.b0) obj2).f17084a.P);
                break;
            case 20:
                ((com.google.android.exoplayer2.m1) obj).onMetadata((Metadata) obj2);
                break;
            case 21:
                ((com.google.android.exoplayer2.m1) obj).onDeviceInfoChanged((com.google.android.exoplayer2.l) obj2);
                break;
            default:
                ((com.google.android.exoplayer2.m1) obj).onVideoSizeChanged((com.google.android.exoplayer2.video.u) obj2);
                break;
        }
    }
}
