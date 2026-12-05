package com.android.volley.toolbox;

import androidx.camera.camera2.internal.l;
import com.android.volley.p;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14925a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f14929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f14931h;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    public b(String str, com.android.volley.a aVar) {
        String str2 = aVar.b;
        long j2 = aVar.f14880c;
        long j3 = aVar.f14881d;
        long j4 = aVar.f14882e;
        long j5 = aVar.f14883f;
        ?? arrayList = aVar.f14885h;
        if (arrayList == 0) {
            Map map = aVar.f14884g;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new com.android.volley.c((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j2, j3, j4, j5, arrayList);
    }

    public static b a(c cVar) throws IOException {
        if (d.v(cVar) != 538247942) {
            throw new IOException();
        }
        String strX = d.x(cVar);
        String strX2 = d.x(cVar);
        long jW = d.w(cVar);
        long jW2 = d.w(cVar);
        long jW3 = d.w(cVar);
        long jW4 = d.w(cVar);
        int iV = d.v(cVar);
        if (iV < 0) {
            kotlinx.io.a.B(l.i(iV, "readHeaderList size="));
            return null;
        }
        List arrayList = iV == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i2 = 0; i2 < iV; i2++) {
            arrayList.add(new com.android.volley.c(d.x(cVar).intern(), d.x(cVar).intern()));
        }
        return new b(strX, strX2, jW, jW2, jW3, jW4, arrayList);
    }

    public final com.android.volley.a b(byte[] bArr) {
        com.android.volley.a aVar = new com.android.volley.a();
        aVar.f14879a = bArr;
        aVar.b = this.f14926c;
        aVar.f14880c = this.f14927d;
        aVar.f14881d = this.f14928e;
        aVar.f14882e = this.f14929f;
        aVar.f14883f = this.f14930g;
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        List<com.android.volley.c> list = this.f14931h;
        for (com.android.volley.c cVar : list) {
            treeMap.put(cVar.f14892a, cVar.b);
        }
        aVar.f14884g = treeMap;
        aVar.f14885h = Collections.unmodifiableList(list);
        return aVar;
    }

    public final boolean c(BufferedOutputStream bufferedOutputStream) {
        try {
            d.A(bufferedOutputStream, 538247942);
            d.C(bufferedOutputStream, this.b);
            String str = this.f14926c;
            if (str == null) {
                str = "";
            }
            d.C(bufferedOutputStream, str);
            d.B(bufferedOutputStream, this.f14927d);
            d.B(bufferedOutputStream, this.f14928e);
            d.B(bufferedOutputStream, this.f14929f);
            d.B(bufferedOutputStream, this.f14930g);
            List<com.android.volley.c> list = this.f14931h;
            if (list != null) {
                d.A(bufferedOutputStream, list.size());
                for (com.android.volley.c cVar : list) {
                    d.C(bufferedOutputStream, cVar.f14892a);
                    d.C(bufferedOutputStream, cVar.b);
                }
            } else {
                d.A(bufferedOutputStream, 0);
            }
            bufferedOutputStream.flush();
            return true;
        } catch (IOException e2) {
            p.b("%s", e2.toString());
            return false;
        }
    }

    public b(String str, String str2, long j2, long j3, long j4, long j5, List list) {
        this.b = str;
        this.f14926c = "".equals(str2) ? null : str2;
        this.f14927d = j2;
        this.f14928e = j3;
        this.f14929f = j4;
        this.f14930g = j5;
        this.f14931h = list;
    }
}
