package in.swiggy.android.commonsui.exoplayer.datasource;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink$CacheDataSinkException;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.upstream.m;
import com.google.android.exoplayer2.upstream.q;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.commonapp.navigator.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f32237a;
    public final com.google.android.exoplayer2.upstream.cache.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f32240e;

    public c(j jVar, com.google.android.exoplayer2.upstream.cache.a aVar) {
        jVar.getClass();
        this.f32237a = jVar;
        aVar.getClass();
        this.b = aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(q qVar) {
        qVar.getClass();
        this.f32237a.C(qVar);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() throws CacheDataSink$CacheDataSinkException {
        com.google.android.exoplayer2.upstream.cache.a aVar = this.b;
        try {
            this.f32237a.close();
        } finally {
            if (this.f32238c) {
                this.f32238c = false;
                aVar.a();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f32237a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        return this.f32237a.k();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1 A[EDGE_INSN: B:37:0x00f1->B:44:0x010c BREAK  A[LOOP:3: B:39:0x00f7->B:71:?]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x010f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:3: B:39:0x00f7->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0081, please report this as an issue */
    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws CacheDataSink$CacheDataSinkException {
        Map mapK;
        LinkedHashMap linkedHashMap;
        ArrayList arrayListR;
        Iterator it;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.f32239d == 0) {
            return -1;
        }
        j jVar = this.f32237a;
        int i4 = jVar.read(bArr, i2, i3);
        e eVar = this.f32240e;
        boolean z4 = true;
        com.google.android.exoplayer2.upstream.cache.a aVar = this.b;
        if (eVar != null) {
            aVar.getClass();
            bArr.getClass();
            Map mapK2 = jVar.k();
            mapK2.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : mapK2.entrySet()) {
                if (x.l((String) entry.getKey(), "Cache-Control", true)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayListR2 = b0.r(linkedHashMap2.values());
            if (!arrayListR2.isEmpty()) {
                Iterator it2 = arrayListR2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (StringsKt.K((String) it2.next(), "no-store", true)) {
                        }
                    } else if (StringsKt.K(String.valueOf(jVar.getUri()), "tr=orig", false)) {
                        mapK = jVar.k();
                        mapK.getClass();
                        if (StringsKt.K(String.valueOf(jVar.getUri()), "f_webm", false)) {
                            linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry2 : mapK.entrySet()) {
                                if (x.l((String) entry2.getKey(), Constants.Network.CONTENT_TYPE_HEADER, true)) {
                                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            arrayListR = b0.r(linkedHashMap.values());
                            if (arrayListR.isEmpty()) {
                                z = false;
                                break;
                            }
                            it = arrayListR.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                if (StringsKt.K((String) it.next(), "webm", true)) {
                                    z = true;
                                    break;
                                }
                            }
                            z2 = !z;
                        } else {
                            z2 = false;
                        }
                        z3 = z2;
                    }
                }
            } else if (StringsKt.K(String.valueOf(jVar.getUri()), "tr=orig", false)) {
                mapK = jVar.k();
                mapK.getClass();
                if (StringsKt.K(String.valueOf(jVar.getUri()), "f_webm", false)) {
                    z2 = false;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    while (r1.hasNext()) {
                        if (x.l((String) entry2.getKey(), Constants.Network.CONTENT_TYPE_HEADER, true)) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    arrayListR = b0.r(linkedHashMap.values());
                    if (arrayListR.isEmpty()) {
                        z = false;
                        break;
                    }
                    it = arrayListR.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (StringsKt.K((String) it.next(), "webm", true)) {
                            z = true;
                            break;
                        }
                    }
                    z2 = !z;
                }
                if (z2) {
                }
            }
            if (!z3) {
                z4 = false;
            }
        }
        if (i4 > 0 && z4) {
            aVar.e(bArr, i2, i4);
            long j2 = this.f32239d;
            if (j2 != -1) {
                this.f32239d = j2 - ((long) i4);
            }
        }
        return i4;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws CacheDataSink$CacheDataSinkException {
        long jU = this.f32237a.u(mVar);
        this.f32239d = jU;
        if (jU == 0) {
            return 0L;
        }
        if (mVar.f19617g == -1 && jU != -1) {
            mVar = mVar.d(0L, jU);
        }
        this.f32238c = true;
        this.b.c(mVar);
        return this.f32239d;
    }
}
