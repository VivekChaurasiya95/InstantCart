package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.PreferencesProto$Value$ValueCase;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.b0;
import androidx.datastore.preferences.protobuf.c0;
import androidx.datastore.preferences.protobuf.m;
import androidx.datastore.preferences.protobuf.z;
import androidx.work.impl.model.p;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f10384a = new i();

    public final Object a(InputStream inputStream) throws CorruptionException {
        byte[] bArr;
        inputStream.getClass();
        try {
            androidx.datastore.preferences.f fVarO = androidx.datastore.preferences.f.o(inputStream);
            b bVar = new b(false);
            f[] fVarArr = (f[]) Arrays.copyOf(new f[0], 0);
            bVar.c();
            if (fVarArr.length > 0) {
                f fVar = fVarArr[0];
                throw null;
            }
            Map mapM = fVarO.m();
            mapM.getClass();
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                androidx.datastore.preferences.j jVar = (androidx.datastore.preferences.j) entry.getValue();
                str.getClass();
                jVar.getClass();
                PreferencesProto$Value$ValueCase preferencesProto$Value$ValueCaseC = jVar.C();
                switch (preferencesProto$Value$ValueCaseC == null ? -1 : h.f10383a[preferencesProto$Value$ValueCaseC.ordinal()]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", null);
                    case 0:
                    default:
                        p.j();
                        return null;
                    case 1:
                        bVar.d(new e(str), Boolean.valueOf(jVar.t()));
                        break;
                    case 2:
                        bVar.d(new e(str), Float.valueOf(jVar.x()));
                        break;
                    case 3:
                        bVar.d(new e(str), Double.valueOf(jVar.w()));
                        break;
                    case 4:
                        bVar.d(new e(str), Integer.valueOf(jVar.y()));
                        break;
                    case 5:
                        bVar.d(new e(str), Long.valueOf(jVar.z()));
                        break;
                    case 6:
                        e eVar = new e(str);
                        String strA = jVar.A();
                        strA.getClass();
                        bVar.d(eVar, strA);
                        break;
                    case 7:
                        e eVar2 = new e(str);
                        b0 b0VarO = jVar.B().o();
                        b0VarO.getClass();
                        bVar.d(eVar2, CollectionsKt.I0(b0VarO));
                        break;
                    case 8:
                        e eVar3 = new e(str);
                        ByteString byteStringU = jVar.u();
                        int size = byteStringU.size();
                        if (size == 0) {
                            bArr = c0.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            byteStringU.d(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        bVar.d(eVar3, bArr);
                        break;
                    case 9:
                        throw new CorruptionException("Value not set.", null);
                }
            }
            return new b(new LinkedHashMap(bVar.a()), true);
        } catch (InvalidProtocolBufferException e2) {
            throw new CorruptionException("Unable to parse preferences proto.", e2);
        }
    }

    public final Object b(Object obj, OutputStream outputStream, ContinuationImpl continuationImpl) throws IOException {
        z zVarA;
        Map mapA = ((g) obj).a();
        androidx.datastore.preferences.d dVarN = androidx.datastore.preferences.f.n();
        for (Map.Entry entry : mapA.entrySet()) {
            e eVar = (e) entry.getKey();
            Object value = entry.getValue();
            String str = eVar.f10382a;
            if (value instanceof Boolean) {
                androidx.datastore.preferences.i iVarD = androidx.datastore.preferences.j.D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                iVarD.c();
                androidx.datastore.preferences.j.q((androidx.datastore.preferences.j) iVarD.b, zBooleanValue);
                zVarA = iVarD.a();
            } else if (value instanceof Float) {
                androidx.datastore.preferences.i iVarD2 = androidx.datastore.preferences.j.D();
                float fFloatValue = ((Number) value).floatValue();
                iVarD2.c();
                androidx.datastore.preferences.j.r((androidx.datastore.preferences.j) iVarD2.b, fFloatValue);
                zVarA = iVarD2.a();
            } else if (value instanceof Double) {
                androidx.datastore.preferences.i iVarD3 = androidx.datastore.preferences.j.D();
                double dDoubleValue = ((Number) value).doubleValue();
                iVarD3.c();
                androidx.datastore.preferences.j.o((androidx.datastore.preferences.j) iVarD3.b, dDoubleValue);
                zVarA = iVarD3.a();
            } else if (value instanceof Integer) {
                androidx.datastore.preferences.i iVarD4 = androidx.datastore.preferences.j.D();
                int iIntValue = ((Number) value).intValue();
                iVarD4.c();
                androidx.datastore.preferences.j.s((androidx.datastore.preferences.j) iVarD4.b, iIntValue);
                zVarA = iVarD4.a();
            } else if (value instanceof Long) {
                androidx.datastore.preferences.i iVarD5 = androidx.datastore.preferences.j.D();
                long jLongValue = ((Number) value).longValue();
                iVarD5.c();
                androidx.datastore.preferences.j.l((androidx.datastore.preferences.j) iVarD5.b, jLongValue);
                zVarA = iVarD5.a();
            } else if (value instanceof String) {
                androidx.datastore.preferences.i iVarD6 = androidx.datastore.preferences.j.D();
                iVarD6.c();
                androidx.datastore.preferences.j.m((androidx.datastore.preferences.j) iVarD6.b, (String) value);
                zVarA = iVarD6.a();
            } else if (value instanceof Set) {
                androidx.datastore.preferences.i iVarD7 = androidx.datastore.preferences.j.D();
                androidx.datastore.preferences.g gVarP = androidx.datastore.preferences.h.p();
                gVarP.d((Set) value);
                iVarD7.c();
                androidx.datastore.preferences.j.n((androidx.datastore.preferences.j) iVarD7.b, (androidx.datastore.preferences.h) gVarP.a());
                zVarA = iVarD7.a();
            } else {
                if (!(value instanceof byte[])) {
                    defpackage.e.f("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                androidx.datastore.preferences.i iVarD8 = androidx.datastore.preferences.j.D();
                byte[] bArr = (byte[]) value;
                ByteString byteStringC = ByteString.c(0, bArr, bArr.length);
                iVarD8.c();
                androidx.datastore.preferences.j.p((androidx.datastore.preferences.j) iVarD8.b, byteStringC);
                zVarA = iVarD8.a();
            }
            dVarN.getClass();
            str.getClass();
            dVarN.c();
            androidx.datastore.preferences.f.l((androidx.datastore.preferences.f) dVarN.b).put(str, (androidx.datastore.preferences.j) zVarA);
        }
        androidx.datastore.preferences.f fVar = (androidx.datastore.preferences.f) dVarN.a();
        int iA = fVar.a(null);
        Logger logger = m.f10440f;
        if (iA > 4096) {
            iA = 4096;
        }
        m mVar = new m(outputStream, iA);
        fVar.b(mVar);
        if (mVar.f10444d > 0) {
            mVar.k();
        }
        return Unit.f87273a;
    }
}
