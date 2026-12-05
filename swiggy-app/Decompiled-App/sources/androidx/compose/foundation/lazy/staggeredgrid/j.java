package androidx.compose.foundation.lazy.staggeredgrid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.foundation.gestures.k0;
import androidx.compose.ui.platform.r2;
import androidx.databinding.DataBinderMapperImpl;
import com.appsflyer.attribution.RequestError;
import com.github.chrisbanes.photoview.PhotoView;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource$RtspPlaybackException;
import com.google.android.gms.internal.location.zzdh;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.s1;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import io.reactivex.internal.util.NotificationLite;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.net.ssl.HttpsURLConnection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.asn1.ASN1Exception;
import org.bouncycastle.asn1.a0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.c1;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.d1;
import org.bouncycastle.asn1.e0;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.f1;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.j1;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.bouncycastle.math.ec.b0;
import org.jose4j.json.internal.json_simple.parser.ParseException;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements com.google.android.exoplayer2.extractor.e, in.swiggy.android.dls.imageloading.f, org.bouncycastle.math.ec.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4173a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4174c;

    public j(String str, int i2) {
        switch (i2) {
            case 14:
                str.getClass();
                this.b = str;
                this.f4174c = kotlin.collections.x.U(new String[]{"br", "hr", "img", "input", "meta", "link", EntityTileTextContainer.AREA, "base", "col", "embed", "source", "track", "wbr"});
                return;
            default:
                int i3 = 0;
                if (str.contains(Character.toString((char) 0))) {
                    com.google.gson.internal.c.t("You cannot include TickerUtils.EMPTY_CHAR in the character list.");
                    throw null;
                }
                char[] charArray = str.toCharArray();
                int length = charArray.length;
                this.f4173a = length;
                this.f4174c = new HashMap(length);
                for (int i4 = 0; i4 < length; i4++) {
                    ((HashMap) this.f4174c).put(Character.valueOf(charArray[i4]), Integer.valueOf(i4));
                }
                char[] cArr = new char[(length * 2) + 1];
                this.b = cArr;
                cArr[0] = 0;
                while (i3 < length) {
                    char[] cArr2 = (char[]) this.b;
                    int i5 = i3 + 1;
                    cArr2[i5] = charArray[i3];
                    cArr2[length + 1 + i3] = charArray[i3];
                    i3 = i5;
                }
                return;
        }
    }

    public static int J(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((i) list.get(i4)).f4172a - i2;
            if (i5 < 0) {
                i3 = i4 + 1;
            } else {
                if (i5 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x0041
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String a(javax.net.ssl.HttpsURLConnection r6) {
        /*
            java.io.InputStream r0 = r6.getInputStream()     // Catch: java.io.IOException -> L5
            goto L9
        L5:
            java.io.InputStream r0 = r6.getErrorStream()
        L9:
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L3c
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L3c
            java.lang.String r5 = "UTF-8"
            r4.<init>(r0, r5)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L3c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L3c
        L1e:
            java.lang.String r1 = r3.readLine()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L30
            if (r1 == 0) goto L2a
            r2.append(r1)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L30
            goto L1e
        L28:
            r6 = move-exception
            goto L2e
        L2a:
            r3.close()     // Catch: java.io.IOException -> L41
            goto L41
        L2e:
            r1 = r3
            goto L33
        L30:
            r1 = r3
            goto L3c
        L32:
            r6 = move-exception
        L33:
            if (r1 == 0) goto L38
            r1.close()     // Catch: java.io.IOException -> L38
        L38:
            r0.close()     // Catch: java.io.IOException -> L3b
        L3b:
            throw r6
        L3c:
            if (r1 == 0) goto L41
            r1.close()     // Catch: java.io.IOException -> L41
        L41:
            r0.close()     // Catch: java.io.IOException -> L44
        L44:
            java.lang.String r0 = r2.toString()
            java.net.URL r6 = r6.getURL()
            r6.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.j.a(javax.net.ssl.HttpsURLConnection):java.lang.String");
    }

    public static HashMap g(HttpsURLConnection httpsURLConnection) {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<String>> entry : httpsURLConnection.getHeaderFields().entrySet()) {
            map.put(entry.getKey(), TextUtils.join(", ", entry.getValue()));
            entry.getKey();
        }
        return map;
    }

    public static void l(j jVar, org.brotli.dec.a aVar) {
        int length = ((int[]) jVar.f4174c).length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            ((int[]) jVar.f4174c)[i3] = i2;
            org.brotli.dec.d.f(jVar.f4173a, (int[]) jVar.b, i2, aVar);
            i2 += 1080;
        }
    }

    public Object A(String str) throws ParseException {
        try {
            return z(new StringReader(str));
        } catch (IOException e2) {
            throw new ParseException(-1, 2, e2);
        }
    }

    public ArrayList B() {
        String str = (String) this.b;
        ArrayList arrayList = new ArrayList();
        while (this.f4173a < str.length() && !kotlin.text.x.w(this.f4173a, str, "</", false)) {
            if (kotlin.text.x.w(this.f4173a, str, "<", false)) {
                arrayList.add(C());
            } else {
                arrayList.add(D());
            }
        }
        return arrayList;
    }

    public in.swiggy.dls.common_component_kit.util.htmlparser.a C() {
        int i2 = this.f4173a + 1;
        this.f4173a = i2;
        String str = (String) this.b;
        while (this.f4173a < str.length() && str.charAt(this.f4173a) != '>' && str.charAt(this.f4173a) != ' ') {
            this.f4173a++;
        }
        String strSubstring = str.substring(i2, this.f4173a);
        Set set = (Set) this.f4174c;
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (set.contains(lowerCase)) {
            while (this.f4173a < str.length() && str.charAt(this.f4173a) != '>') {
                this.f4173a++;
            }
            if (this.f4173a < str.length()) {
                this.f4173a++;
            }
            return new in.swiggy.dls.common_component_kit.util.htmlparser.a(strSubstring, EmptyList.f87280a);
        }
        while (this.f4173a < str.length() && str.charAt(this.f4173a) != '>') {
            this.f4173a++;
        }
        if (this.f4173a < str.length()) {
            this.f4173a++;
        }
        ArrayList arrayList = new ArrayList();
        while (this.f4173a < str.length()) {
            if (kotlin.text.x.w(this.f4173a, str, defpackage.w.D("</", strSubstring, ">"), false)) {
                break;
            }
            if (kotlin.text.x.w(this.f4173a, str, "<", false)) {
                arrayList.add(C());
            } else {
                arrayList.add(D());
            }
        }
        if (this.f4173a < str.length()) {
            if (kotlin.text.x.w(this.f4173a, str, defpackage.w.D("</", strSubstring, ">"), false)) {
                this.f4173a = strSubstring.length() + 3 + this.f4173a;
            }
        }
        return new in.swiggy.dls.common_component_kit.util.htmlparser.a(strSubstring, arrayList);
    }

    public in.swiggy.dls.common_component_kit.util.htmlparser.b D() {
        String str = (String) this.b;
        int i2 = this.f4173a;
        while (this.f4173a < str.length() && str.charAt(this.f4173a) != '<') {
            this.f4173a++;
        }
        return new in.swiggy.dls.common_component_kit.util.htmlparser.b(str.substring(i2, this.f4173a));
    }

    public org.bouncycastle.asn1.c E() throws IOException {
        String strJ;
        int i2 = this.f4173a;
        i1 i1Var = (i1) this.b;
        int i3 = i1Var.read();
        if (i3 == -1) {
            return null;
        }
        int i4 = 0;
        if (i1Var instanceof f1) {
            f1 f1Var = (f1) i1Var;
            f1Var.f89302f = false;
            f1Var.d();
        }
        int iR = org.bouncycastle.asn1.g.r(i1Var, i3);
        int i5 = 1;
        boolean z = (i3 & 32) != 0;
        int iK = org.bouncycastle.asn1.g.k(i1Var, i2, iR == 4 || iR == 16 || iR == 17 || iR == 8);
        if (iK >= 0) {
            d1 d1Var = new d1(i1Var, iK, i2);
            if ((i3 & 64) != 0) {
                return new org.bouncycastle.asn1.t(d1Var.d(), iR, 1, z);
            }
            if ((i3 & 128) != 0) {
                return new e0(z, iR, new j(d1Var));
            }
            if (!z) {
                if (iR != 4) {
                    try {
                        return org.bouncycastle.asn1.g.d(iR, d1Var, (byte[][]) this.f4174c);
                    } catch (IllegalArgumentException e2) {
                        throw new ASN1Exception("corrupted stream detected", e2);
                    }
                }
                y yVar = new y();
                yVar.b = d1Var;
                return yVar;
            }
            if (iR == 4) {
                return new y(new j(d1Var));
            }
            if (iR == 8) {
                return new c0(new j(d1Var));
            }
            if (iR == 16) {
                j jVar = new j(d1Var);
                a0 a0Var = new a0(i5);
                a0Var.b = jVar;
                return a0Var;
            }
            if (iR == 17) {
                j jVar2 = new j(d1Var);
                c0 c0Var = new c0(2);
                c0Var.b = jVar2;
                return c0Var;
            }
            strJ = androidx.camera.camera2.internal.l.j(iR, "unknown tag ", " encountered");
        } else {
            if (z) {
                j jVar3 = new j(new f1(i1Var, i2), i2);
                if ((i3 & 64) != 0) {
                    return new org.bouncycastle.asn1.u(iR, jVar3);
                }
                if ((i3 & 128) != 0) {
                    return new e0(true, iR, jVar3);
                }
                if (iR == 4) {
                    return new y(jVar3);
                }
                if (iR == 8) {
                    return new c0(jVar3);
                }
                if (iR == 16) {
                    a0 a0Var2 = new a0(i4);
                    a0Var2.b = jVar3;
                    return a0Var2;
                }
                if (iR == 17) {
                    c0 c0Var2 = new c0(i4);
                    c0Var2.b = jVar3;
                    return c0Var2;
                }
                throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(iR));
            }
            strJ = "indefinite-length primitive encoding encountered";
        }
        kotlinx.io.a.B(strJ);
        return null;
    }

    public org.bouncycastle.asn1.r F(int i2, boolean z) throws IOException {
        c1 c1Var;
        i1 i1Var = (i1) this.b;
        int i3 = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        boolean z2 = false;
        if (!z) {
            return new v0(z2, i2, new p0(((d1) i1Var).d()), i3);
        }
        org.bouncycastle.asn1.d dVarG = G();
        boolean z3 = i1Var instanceof f1;
        int i4 = dVarG.b;
        if (z3) {
            if (i4 == 1) {
                return new d0(true, i2, dVarG.b(0));
            }
            z zVar = org.bouncycastle.asn1.v.f89446a;
            return new org.bouncycastle.asn1.r(false, i2, i4 < 1 ? org.bouncycastle.asn1.v.f89446a : new z(dVarG));
        }
        if (i4 == 1) {
            return new v0(c4 == true ? 1 : 0, i2, dVarG.b(0), c3 == true ? 1 : 0);
        }
        if (i4 < 1) {
            c1Var = b1.f89265a;
        } else {
            c1 c1Var2 = b1.f89265a;
            c1 c1Var3 = new c1(dVarG);
            c1Var3.b = -1;
            c1Var = c1Var3;
        }
        return new v0(z2, i2, c1Var, c2 == true ? 1 : 0);
    }

    public org.bouncycastle.asn1.d G() throws IOException {
        org.bouncycastle.asn1.c cVarE = E();
        if (cVarE == null) {
            return new org.bouncycastle.asn1.d(0);
        }
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        do {
            dVar.a(cVarE instanceof e1 ? ((e1) cVarE).b() : cVarE.c());
            cVarE = E();
        } while (cVarE != null);
        return dVar;
    }

    public void H() {
        kotlin.collections.u.m(0, 0, 6, (int[]) this.b);
        ((kotlin.collections.r) this.f4174c).clear();
    }

    public void I() {
        com.google.android.exoplayer2.util.c.j((com.google.android.exoplayer2.source.rtsp.y) this.b);
        ImmutableListMultimap immutableListMultimap = ((com.google.android.exoplayer2.source.rtsp.y) this.b).f18829c.f18767a;
        HashMap map = new HashMap();
        for (String str : immutableListMultimap.f()) {
            if (!str.equals("CSeq") && !str.equals(Constants.Network.USER_AGENT_HEADER) && !str.equals("Session") && !str.equals("Authorization")) {
                map.put(str, (String) s1.d(immutableListMultimap.g(str)));
            }
        }
        com.google.android.exoplayer2.source.rtsp.y yVar = (com.google.android.exoplayer2.source.rtsp.y) this.b;
        K(x(yVar.b, ((com.google.android.exoplayer2.source.rtsp.m) this.f4174c).f18764k, map, yVar.f18828a));
    }

    public void K(com.google.android.exoplayer2.source.rtsp.y yVar) {
        String strB = yVar.f18829c.b("CSeq");
        strB.getClass();
        int i2 = Integer.parseInt(strB);
        com.google.android.exoplayer2.source.rtsp.m mVar = (com.google.android.exoplayer2.source.rtsp.m) this.f4174c;
        SparseArray sparseArray = mVar.f18759f;
        com.google.android.exoplayer2.util.c.i(sparseArray.get(i2) == null);
        sparseArray.append(i2, yVar);
        mVar.f18762i.d(com.google.android.exoplayer2.source.rtsp.x.f(yVar));
        this.b = yVar;
    }

    public void L(Object obj) {
        ((Object[]) this.b)[0] = obj;
    }

    public void N() {
        this.f4173a = 5;
    }

    public void O(int i2, int i3) {
        if (i2 < 0) {
            androidx.compose.foundation.internal.a.a("Negative lanes are not supported");
        }
        n(i2);
        ((int[]) this.b)[i2 - this.f4173a] = i3 + 1;
    }

    public void P(String str) {
        View view = (View) this.b;
        com.google.android.material.snackbar.n nVar = com.payu.otpparser.d.f25149c;
        if (nVar != null) {
            nVar.b(3);
        }
        if (view != null) {
            com.payu.otpparser.d.f25149c = com.google.android.material.snackbar.n.m(view, "", this.f4173a);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            int i2 = in.swiggy.dls.common_component_kit.databinding.a.y;
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
            in.swiggy.dls.common_component_kit.databinding.a aVar = (in.swiggy.dls.common_component_kit.databinding.a) androidx.databinding.z.s(layoutInflaterFrom, in.swiggy.dls.common_component_kit.e.dls_ck_custom_toast, null, false, null);
            aVar.getClass();
            aVar.w.setText(str);
            com.google.android.material.snackbar.n nVar2 = com.payu.otpparser.d.f25149c;
            com.google.android.material.snackbar.k kVar = nVar2 != null ? nVar2.f22417c : null;
            Snackbar$SnackbarLayout snackbar$SnackbarLayout = kVar instanceof Snackbar$SnackbarLayout ? (Snackbar$SnackbarLayout) kVar : null;
            in.swiggy.dls.common_component_kit.model.l lVar = (in.swiggy.dls.common_component_kit.model.l) this.f4174c;
            if (snackbar$SnackbarLayout != null) {
                snackbar$SnackbarLayout.setPadding((int) lVar.f79671a, (int) lVar.b, (int) lVar.f79672c, (int) lVar.f79673d);
            }
            if (snackbar$SnackbarLayout != null) {
                snackbar$SnackbarLayout.setBackgroundColor(0);
            }
            if (snackbar$SnackbarLayout != null) {
                snackbar$SnackbarLayout.addView(aVar.f10142e, 0);
            }
            com.google.android.material.snackbar.n nVar3 = com.payu.otpparser.d.f25149c;
            if (nVar3 != null) {
                nVar3.h();
            }
        }
    }

    public boolean b(org.reactivestreams.b bVar) {
        Object obj;
        Object obj2 = this.b;
        while (true) {
            Object[] objArr = obj2;
            if (objArr == null) {
                return false;
            }
            for (int i2 = 0; i2 < 4 && (obj = objArr[i2]) != null; i2++) {
                if (NotificationLite.acceptFull(obj, bVar)) {
                    return true;
                }
            }
            obj2 = objArr[4];
        }
    }

    public void c(Object obj) {
        int i2 = this.f4173a;
        if (i2 == 4) {
            Object[] objArr = new Object[5];
            ((Object[]) this.f4174c)[4] = objArr;
            this.f4174c = objArr;
            i2 = 0;
        }
        ((Object[]) this.f4174c)[i2] = obj;
        this.f4173a = i2 + 1;
    }

    @Override // com.google.android.exoplayer2.extractor.e
    public com.google.android.exoplayer2.extractor.d d(com.google.android.exoplayer2.extractor.k kVar, long j2) {
        long j3;
        long position = kVar.getPosition();
        int iMin = (int) Math.min(112800L, kVar.getLength() - position);
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f4174c;
        aVar.x(iMin);
        kVar.n(0, aVar.f15602a, iMin);
        int i2 = aVar.f15603c;
        long j4 = -1;
        long j5 = -1;
        long j6 = -9223372036854775807L;
        while (true) {
            if (aVar.a() < 188) {
                j3 = -9223372036854775807L;
                break;
            }
            byte[] bArr = aVar.f15602a;
            int i3 = aVar.b;
            while (true) {
                if (i3 >= i2) {
                    j3 = -9223372036854775807L;
                    break;
                }
                j3 = -9223372036854775807L;
                if (bArr[i3] == 71) {
                    break;
                }
                i3++;
            }
            int i4 = i3 + 188;
            if (i4 > i2) {
                break;
            }
            long jS = in.swiggy.android.instamart_widgets.di.b.S(aVar, i3, this.f4173a);
            if (jS != j3) {
                long jB = ((com.google.android.exoplayer2.util.w) this.b).b(jS);
                if (jB > j2) {
                    return j6 == j3 ? new com.google.android.exoplayer2.extractor.d(-1, jB, position) : new com.google.android.exoplayer2.extractor.d(0, -9223372036854775807L, position + j5);
                }
                j6 = jB;
                if (100000 + j6 > j2) {
                    return new com.google.android.exoplayer2.extractor.d(0, -9223372036854775807L, position + ((long) i3));
                }
                j5 = i3;
            }
            aVar.A(i4);
            j4 = i4;
        }
        return j6 != j3 ? new com.google.android.exoplayer2.extractor.d(-2, j6, position + j4) : com.google.android.exoplayer2.extractor.d.f17239d;
    }

    public void e(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzdh zzdhVar = (zzdh) it.next();
            if (zzdhVar != null) {
                ((ArrayList) this.b).add(zzdhVar);
            }
        }
    }

    public boolean f(int i2, int i3) {
        int iV = v(i2);
        return iV == i3 || iV == -1 || iV == -2;
    }

    public GeofencingRequest h() {
        ArrayList arrayList = (ArrayList) this.b;
        com.google.android.gms.common.internal.c0.b(!arrayList.isEmpty(), "No geofence has been added to this request.");
        return new GeofencingRequest(this.f4173a, (String) this.f4174c, null, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x010b A[PHI: r14
  0x010b: PHI (r14v6 org.bouncycastle.math.ec.q) = 
  (r14v4 org.bouncycastle.math.ec.q)
  (r14v9 org.bouncycastle.math.ec.q)
  (r14v9 org.bouncycastle.math.ec.q)
  (r14v9 org.bouncycastle.math.ec.q)
  (r14v9 org.bouncycastle.math.ec.q)
 binds: [B:44:0x00a7, B:46:0x00b3, B:48:0x00bf, B:50:0x00cb, B:56:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // org.bouncycastle.math.ec.v
    public org.bouncycastle.math.ec.w i(org.bouncycastle.math.ec.w wVar) {
        org.bouncycastle.math.ec.q qVarW;
        org.bouncycastle.math.ec.q[] qVarArr;
        org.bouncycastle.math.ec.q[] qVarArr2;
        int length;
        int i2;
        org.bouncycastle.math.ec.q qVarD;
        int i3;
        org.bouncycastle.math.ec.q[] qVarArr3;
        org.bouncycastle.math.ec.q[] qVarArr4;
        org.bouncycastle.math.ec.m mVarH = null;
        org.bouncycastle.math.ec.a0 a0Var = wVar instanceof org.bouncycastle.math.ec.a0 ? (org.bouncycastle.math.ec.a0) wVar : null;
        int iMax = Math.max(2, Math.min(16, this.f4173a));
        int i4 = 1 << (iMax - 2);
        if (a0Var != null && a0Var.f89555f >= Math.max(a0Var.b, iMax) && (qVarArr3 = a0Var.f89552c) != null && qVarArr3.length >= i4 && (qVarArr4 = a0Var.f89553d) != null && qVarArr4.length >= i4) {
            int i5 = a0Var.f89551a;
            if (i5 > 0) {
                a0Var.f89551a = i5 - 1;
            }
            return a0Var;
        }
        org.bouncycastle.math.ec.a0 a0Var2 = new org.bouncycastle.math.ec.a0();
        if (a0Var != null) {
            int i6 = a0Var.f89551a;
            if (i6 > 0) {
                i6--;
                a0Var.f89551a = i6;
            }
            a0Var2.f89551a = i6;
            a0Var2.b = a0Var.b;
            qVarArr = a0Var.f89552c;
            qVarArr2 = a0Var.f89553d;
            qVarW = a0Var.f89554e;
        } else {
            qVarW = null;
            qVarArr = null;
            qVarArr2 = null;
        }
        int iMin = Math.min(16, Math.max(a0Var2.b, iMax));
        int i7 = 1 << (iMin - 2);
        int i8 = 0;
        if (qVarArr == null) {
            qVarArr = b0.f89562d;
            length = 0;
        } else {
            length = qVarArr.length;
        }
        if (length < i7) {
            org.bouncycastle.math.ec.q[] qVarArr5 = new org.bouncycastle.math.ec.q[i7];
            System.arraycopy(qVarArr, 0, qVarArr5, 0, qVarArr.length);
            if (i7 == 1) {
                qVarArr5[0] = ((org.bouncycastle.math.ec.q) this.b).n();
            } else {
                if (length == 0) {
                    qVarArr5[0] = (org.bouncycastle.math.ec.q) this.b;
                    i2 = 1;
                } else {
                    i2 = length;
                }
                if (i7 == 2) {
                    qVarArr5[1] = ((org.bouncycastle.math.ec.q) this.b).u();
                } else {
                    org.bouncycastle.math.ec.q qVarA = qVarArr5[i2 - 1];
                    if (qVarW == null) {
                        qVarW = qVarArr5[0].w();
                        if (qVarW.j() || ((org.bouncycastle.math.ec.h) this.f4174c).f89734a.a() != 1 || ((org.bouncycastle.math.ec.h) this.f4174c).k() < 64 || !((i3 = ((org.bouncycastle.math.ec.h) this.f4174c).f89738f) == 2 || i3 == 3 || i3 == 4)) {
                            qVarD = qVarW;
                        } else {
                            mVarH = qVarW.h();
                            qVarD = ((org.bouncycastle.math.ec.h) this.f4174c).d(qVarW.b.t(), qVarW.g().t());
                            org.bouncycastle.math.ec.m mVarO = mVarH.o();
                            qVarA = qVarA.r(mVarO).s(mVarO.j(mVarH));
                            if (length == 0) {
                                qVarArr5[0] = qVarA;
                            }
                        }
                    } else {
                        qVarD = qVarW;
                    }
                    while (i2 < i7) {
                        qVarA = qVarA.a(qVarD);
                        qVarArr5[i2] = qVarA;
                        i2++;
                    }
                }
                ((org.bouncycastle.math.ec.h) this.f4174c).o(qVarArr5, length, i7 - length, mVarH);
            }
            qVarArr = qVarArr5;
        }
        if (qVarArr2 == null) {
            qVarArr2 = new org.bouncycastle.math.ec.q[i7];
        } else {
            int length2 = qVarArr2.length;
            if (length2 < i7) {
                org.bouncycastle.math.ec.q[] qVarArr6 = new org.bouncycastle.math.ec.q[i7];
                System.arraycopy(qVarArr2, 0, qVarArr6, 0, qVarArr2.length);
                i8 = length2;
                qVarArr2 = qVarArr6;
            } else {
                i8 = length2;
            }
        }
        while (i8 < i7) {
            qVarArr2[i8] = qVarArr[i8].m();
            i8++;
        }
        a0Var2.f89552c = qVarArr;
        a0Var2.f89553d = qVarArr2;
        a0Var2.f89554e = qVarW;
        a0Var2.f89555f = iMin;
        return a0Var2;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        in.swiggy.android.dogallery.ui.j jVar;
        Drawable drawable;
        Bitmap bitmapS;
        in.swiggy.android.dogallery.ui.k kVar = (in.swiggy.android.dogallery.ui.k) this.b;
        PhotoView photoView = kVar.u;
        int iP = kVar.p();
        int i2 = this.f4173a;
        if (iP == i2 && (jVar = (in.swiggy.android.dogallery.ui.j) ((Map) ((in.swiggy.android.dogallery.ui.i) this.f4174c).f47129j).get(Integer.valueOf(i2))) != null) {
            ArrayList<Rect> arrayList = jVar.f47131c;
            if (arrayList.isEmpty() || (drawable = photoView.getDrawable()) == null || (bitmapS = com.facebook.appevents.iap.t.S(drawable, 0, 0, 7)) == null) {
                return;
            }
            Bitmap bitmapCopy = bitmapS.copy(Bitmap.Config.ARGB_8888, true);
            if (bitmapCopy == null) {
                return;
            }
            float width = bitmapCopy.getWidth();
            int i3 = jVar.f47130a;
            if (i3 < 1) {
                i3 = 1;
            }
            float f2 = width / i3;
            float height = bitmapCopy.getHeight();
            int i4 = jVar.b;
            float f3 = height / (i4 >= 1 ? i4 : 1);
            Paint paint = new Paint();
            paint.setColor(-256);
            paint.setStyle(Paint.Style.FILL);
            paint.setAlpha(120);
            Canvas canvas = new Canvas(bitmapCopy);
            for (Rect rect : arrayList) {
                canvas.drawRect(rect.left * f2, rect.top * f3, rect.right * f2, rect.bottom * f3, paint);
            }
            photoView.setImageBitmap(bitmapCopy);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.e
    public void k() {
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f4174c;
        byte[] bArr = com.google.android.exoplayer2.util.x.f19763f;
        aVar.getClass();
        aVar.y(bArr.length, bArr);
    }

    public void m(int i2, int i3) {
        if (i2 > 131072) {
            androidx.compose.foundation.internal.a.a("Requested item capacity " + i2 + " is larger than max supported: 131072!");
        }
        int[] iArr = (int[]) this.b;
        if (iArr.length < i2) {
            int length = iArr.length;
            while (length < i2) {
                length *= 2;
            }
            int[] iArr2 = new int[length];
            kotlin.collections.u.h(i3, (int[]) this.b, 0, iArr2, 12);
            this.b = iArr2;
        }
    }

    public void n(int i2) {
        kotlin.collections.r rVar = (kotlin.collections.r) this.f4174c;
        int i3 = this.f4173a;
        int i4 = i2 - i3;
        if (i4 < 0 || i4 >= 131072) {
            int iMax = Math.max(i2 - (((int[]) this.b).length / 2), 0);
            this.f4173a = iMax;
            int i5 = iMax - i3;
            int[] iArr = (int[]) this.b;
            if (i5 >= 0) {
                if (i5 < iArr.length) {
                    kotlin.collections.u.e(0, iArr, i5, iArr, iArr.length);
                }
                int[] iArr2 = (int[]) this.b;
                Arrays.fill(iArr2, Math.max(0, iArr2.length - i5), ((int[]) this.b).length, 0);
            } else {
                int i6 = -i5;
                if (iArr.length + i6 < 131072) {
                    m(iArr.length + i6 + 1, i6);
                } else {
                    if (i6 < iArr.length) {
                        kotlin.collections.u.e(i6, iArr, 0, iArr, iArr.length - i6);
                    }
                    int[] iArr3 = (int[]) this.b;
                    Arrays.fill(iArr3, 0, Math.min(iArr3.length, i6), 0);
                }
            }
        } else {
            m(i4 + 1, 0);
        }
        while (!rVar.isEmpty() && ((i) rVar.first()).f4172a < this.f4173a) {
            rVar.removeFirst();
        }
        while (!rVar.isEmpty() && ((i) rVar.last()).f4172a > this.f4173a + ((int[]) this.b).length) {
            rVar.removeLast();
        }
    }

    public int o(int i2, int i3) {
        do {
            i2--;
            if (-1 >= i2) {
                return -1;
            }
        } while (!f(i2, i3));
        return i2;
    }

    public void p(io.reactivex.internal.util.a aVar) {
        Object obj;
        for (Object[] objArr = (Object[]) this.b; objArr != null; objArr = objArr[4]) {
            for (int i2 = 0; i2 < 4 && (obj = objArr[i2]) != null; i2++) {
                if (aVar.test(obj)) {
                    return;
                }
            }
        }
    }

    public Object q(int i2) {
        SparseArray sparseArray = (SparseArray) this.b;
        if (this.f4173a == -1) {
            this.f4173a = 0;
        }
        while (true) {
            int i3 = this.f4173a;
            if (i3 <= 0 || i2 >= sparseArray.keyAt(i3)) {
                break;
            }
            this.f4173a--;
        }
        while (this.f4173a < sparseArray.size() - 1 && i2 >= sparseArray.keyAt(this.f4173a + 1)) {
            this.f4173a++;
        }
        return sparseArray.valueAt(this.f4173a);
    }

    public List r() {
        return (ArrayList) this.b;
    }

    public int s() {
        return this.f4173a;
    }

    public int[] t(int i2) {
        kotlin.collections.r rVar = (kotlin.collections.r) this.f4174c;
        i iVar = (i) CollectionsKt.W(J(i2, rVar), rVar);
        if (iVar != null) {
            return iVar.b;
        }
        return null;
    }

    public int u(char c2) {
        HashMap map = (HashMap) this.f4174c;
        if (c2 == 0) {
            return 0;
        }
        if (map.containsKey(Character.valueOf(c2))) {
            return ((Integer) map.get(Character.valueOf(c2))).intValue() + 1;
        }
        return -1;
    }

    public int v(int i2) {
        int i3 = this.f4173a;
        if (i2 < i3) {
            return -1;
        }
        int[] iArr = (int[]) this.b;
        if (i2 >= iArr.length + i3) {
            return -1;
        }
        return iArr[i2 - i3] - 1;
    }

    public int w() {
        return this.f4173a;
    }

    public com.google.android.exoplayer2.source.rtsp.y x(int i2, String str, Map map, Uri uri) {
        com.google.android.exoplayer2.source.rtsp.m mVar = (com.google.android.exoplayer2.source.rtsp.m) this.f4174c;
        String str2 = mVar.f18756c;
        int i3 = this.f4173a;
        this.f4173a = i3 + 1;
        com.google.android.gms.auth.api.signin.internal.h hVar = new com.google.android.gms.auth.api.signin.internal.h(str2, str, i3);
        if (mVar.f18766m != null) {
            com.google.android.exoplayer2.util.c.j(mVar.f18763j);
            try {
                hVar.B("Authorization", mVar.f18766m.i(mVar.f18763j, uri, i2));
            } catch (ParserException e2) {
                com.google.android.exoplayer2.source.rtsp.m.d(mVar, new RtspMediaSource$RtspPlaybackException(e2));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            hVar.B((String) entry.getKey(), (String) entry.getValue());
        }
        return new com.google.android.exoplayer2.source.rtsp.y(uri, i2, new com.google.android.exoplayer2.source.rtsp.n(hVar), "");
    }

    public int y(Context context, List list) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = in.swiggy.android.dodineoutwidgets.databinding.q.J;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        in.swiggy.android.dodineoutwidgets.databinding.q qVar = (in.swiggy.android.dodineoutwidgets.databinding.q) androidx.databinding.z.s(layoutInflaterFrom, in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_luxe_tile, null, false, null);
        qVar.getClass();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMax = this.f4173a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o oVar = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o) it.next();
            qVar.Z(oVar);
            View view = qVar.f10142e;
            qVar.j();
            int i3 = oVar.f46964a.f46960j;
            view.measure(i3 > 0 ? View.MeasureSpec.makeMeasureSpec(i3, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
            iMax = Math.max(iMax, view.getMeasuredHeight());
        }
        for (androidx.databinding.d0 d0Var : qVar.f10141d) {
            if (d0Var != null) {
                d0Var.a();
            }
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:230:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    public Object z(StringReader stringReader) throws ParseException, IOException {
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        char[] cArr;
        int i6;
        int i7;
        char c2;
        int i8;
        k0 k0Var;
        k0 k0Var2;
        int i9;
        Object obj;
        String str;
        org.jose4j.json.internal.json_simple.parser.a aVar = (org.jose4j.json.internal.json_simple.parser.a) this.b;
        aVar.f90170a = stringReader;
        int i10 = 0;
        aVar.f90178j = false;
        aVar.f90175g = 0;
        aVar.f90176h = 0;
        aVar.f90173e = 0;
        aVar.f90174f = 0;
        aVar.f90177i = 0;
        aVar.f90171c = 0;
        this.f4174c = null;
        this.f4173a = 0;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        while (true) {
            int i11 = aVar.f90176h;
            char[] cArr2 = aVar.f90172d;
            char[] cArr3 = org.jose4j.json.internal.json_simple.parser.a.f90169m;
            int[] iArr = org.jose4j.json.internal.json_simple.parser.a.p;
            int[] iArr2 = org.jose4j.json.internal.json_simple.parser.a.o;
            int[] iArr3 = org.jose4j.json.internal.json_simple.parser.a.r;
            while (true) {
                int i12 = aVar.f90173e;
                aVar.f90177i = (i12 - aVar.f90175g) + aVar.f90177i;
                aVar.f90175g = i12;
                aVar.f90174f = i12;
                aVar.b = org.jose4j.json.internal.json_simple.parser.a.f90168l[aVar.f90171c];
                int i13 = i12;
                int i14 = -1;
                while (true) {
                    if (i12 < i11) {
                        c2 = cArr2[i12];
                        i7 = i12 + 1;
                    } else {
                        if (!aVar.f90178j) {
                            aVar.f90174f = i12;
                            aVar.f90173e = i13;
                            int i15 = aVar.f90175g;
                            if (i15 > 0) {
                                char[] cArr4 = aVar.f90172d;
                                System.arraycopy(cArr4, i15, cArr4, i10, aVar.f90176h - i15);
                                int i16 = aVar.f90176h;
                                int i17 = aVar.f90175g;
                                aVar.f90176h = i16 - i17;
                                aVar.f90174f -= i17;
                                aVar.f90173e -= i17;
                                aVar.f90175g = i10;
                            }
                            int i18 = aVar.f90174f;
                            char[] cArr5 = aVar.f90172d;
                            if (i18 >= cArr5.length) {
                                char[] cArr6 = new char[i18 * 2];
                                System.arraycopy(cArr5, i10, cArr6, i10, cArr5.length);
                                aVar.f90172d = cArr6;
                            }
                            StringReader stringReader2 = aVar.f90170a;
                            char[] cArr7 = aVar.f90172d;
                            int i19 = aVar.f90176h;
                            int i20 = stringReader2.read(cArr7, i19, cArr7.length - i19);
                            if (i20 > 0) {
                                aVar.f90176h += i20;
                            } else {
                                if (i20 != 0 || (i4 = aVar.f90170a.read()) == -1) {
                                    i3 = 1;
                                } else {
                                    char[] cArr8 = aVar.f90172d;
                                    int i21 = aVar.f90176h;
                                    aVar.f90176h = i21 + 1;
                                    cArr8[i21] = (char) i4;
                                }
                                i5 = aVar.f90174f;
                                i13 = aVar.f90173e;
                                cArr = aVar.f90172d;
                                i6 = aVar.f90176h;
                                if (i3 != 0) {
                                    cArr2 = cArr;
                                    i11 = i6;
                                } else {
                                    int i22 = i5 + 1;
                                    char c3 = cArr[i5];
                                    i7 = i22;
                                    c2 = c3;
                                    cArr2 = cArr;
                                    i11 = i6;
                                }
                            }
                            i3 = i10;
                            i5 = aVar.f90174f;
                            i13 = aVar.f90173e;
                            cArr = aVar.f90172d;
                            i6 = aVar.f90176h;
                            if (i3 != 0) {
                                cArr2 = cArr;
                                i11 = i6;
                            } else {
                                int i23 = i5 + 1;
                                char c4 = cArr[i5];
                                i7 = i23;
                                c2 = c4;
                                cArr2 = cArr;
                                i11 = i6;
                            }
                        }
                        i2 = i10;
                        b = -1;
                    }
                    i2 = i10;
                    int i24 = iArr[iArr2[aVar.b] + cArr3[c2]];
                    char c5 = c2;
                    if (i24 == -1) {
                        b = c5;
                    } else {
                        aVar.b = i24;
                        int i25 = iArr3[i24];
                        int i26 = i7;
                        if ((i25 & 1) == 1) {
                            i14 = i24;
                            if ((i25 & 8) == 8) {
                                b = c5;
                                i13 = i26;
                            } else {
                                i13 = i26;
                            }
                        }
                        i10 = i2;
                        i12 = i26;
                    }
                }
                aVar.f90173e = i13;
                if (i14 >= 0) {
                    i14 = org.jose4j.json.internal.json_simple.parser.a.n[i14];
                }
                switch (i14) {
                    case 1:
                        throw new ParseException(aVar.f90177i, 0, Character.valueOf(aVar.f90172d[aVar.f90175g]));
                    case 2:
                        String strA = aVar.a();
                        try {
                            i8 = 0;
                            try {
                                k0Var2 = new k0(0, Long.valueOf(strA));
                            } catch (NumberFormatException unused) {
                                k0Var = new k0(i8, new BigInteger(strA));
                                k0Var2 = k0Var;
                            }
                        } catch (NumberFormatException unused2) {
                            i8 = 0;
                        }
                        break;
                    case 3:
                    case 25:
                    case 26:
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case RequestError.NO_DEV_KEY /* 41 */:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                        i10 = 0;
                        break;
                    case 4:
                        aVar.f90179k = null;
                        aVar.f90179k = new StringBuilder();
                        aVar.f90171c = 2;
                        i10 = 0;
                        break;
                    case 5:
                        k0Var = new k0(1, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 6:
                        k0Var = new k0(2, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 7:
                        k0Var = new k0(3, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 8:
                        k0Var = new k0(4, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 9:
                        k0Var = new k0(5, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 10:
                        k0Var = new k0(6, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 11:
                        aVar.f90179k.append(aVar.a());
                        i10 = 0;
                        break;
                    case 12:
                        aVar.f90179k.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        i10 = 0;
                        break;
                    case 13:
                        int i27 = i2;
                        aVar.f90171c = i27;
                        k0Var2 = new k0(i27, aVar.f90179k.toString());
                        break;
                    case 14:
                        aVar.f90179k.append('\"');
                        i10 = 0;
                        break;
                    case 15:
                        aVar.f90179k.append(IOUtils.DIR_SEPARATOR_UNIX);
                        i10 = 0;
                        break;
                    case 16:
                        aVar.f90179k.append('\b');
                        i10 = 0;
                        break;
                    case 17:
                        aVar.f90179k.append('\f');
                        i10 = 0;
                        break;
                    case 18:
                        aVar.f90179k.append('\n');
                        i10 = 0;
                        break;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        aVar.f90179k.append('\r');
                        i10 = 0;
                        break;
                    case 20:
                        aVar.f90179k.append('\t');
                        i10 = 0;
                        break;
                    case 21:
                        k0Var2 = new k0(i2, Double.valueOf(aVar.a()));
                        break;
                    case 22:
                        k0Var = new k0(i2, (Object) null);
                        k0Var2 = k0Var;
                        break;
                    case 23:
                        k0Var2 = new k0(i2, Boolean.valueOf(aVar.a()));
                        break;
                    case 24:
                        try {
                            aVar.f90179k.append((char) Integer.parseInt(aVar.a().substring(2), 16));
                            i10 = 0;
                        } catch (Exception e2) {
                            throw new ParseException(aVar.f90177i, 2, e2);
                        }
                        break;
                    default:
                        if (b != -1 || aVar.f90175g != aVar.f90174f) {
                            String[] strArr = org.jose4j.json.internal.json_simple.parser.a.q;
                            try {
                                str = strArr[1];
                                break;
                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                str = strArr[i2];
                            }
                            throw new Error(str);
                        }
                        aVar.f90178j = true;
                        k0Var2 = null;
                        break;
                        break;
                }
            }
            this.f4174c = k0Var2;
            if (k0Var2 == null) {
                i9 = -1;
                obj = null;
                this.f4174c = new k0(-1, (Object) null);
            } else {
                i9 = -1;
                obj = null;
            }
            int i28 = this.f4173a;
            if (i28 == i9) {
                throw new ParseException(aVar.f90177i, 1, (k0) this.f4174c);
            }
            if (i28 == 0) {
                int i29 = ((k0) this.f4174c).b;
                if (i29 == 0) {
                    this.f4173a = 1;
                    linkedList.addFirst(1);
                    linkedList2.addFirst(((k0) this.f4174c).f3388c);
                } else if (i29 == 1) {
                    this.f4173a = 2;
                    linkedList.addFirst(2);
                    linkedList2.addFirst((HashMap) org.jose4j.json.a.a());
                } else if (i29 != 3) {
                    this.f4173a = -1;
                } else {
                    this.f4173a = 3;
                    linkedList.addFirst(3);
                    linkedList2.addFirst(new ArrayList());
                }
            } else {
                if (i28 == 1) {
                    if (((k0) this.f4174c).b == -1) {
                        return linkedList2.removeFirst();
                    }
                    throw new ParseException(aVar.f90177i, 1, (k0) this.f4174c);
                }
                if (i28 == 2) {
                    k0 k0Var3 = (k0) this.f4174c;
                    int i30 = k0Var3.b;
                    if (i30 == 0) {
                        Object obj2 = k0Var3.f3388c;
                        if (obj2 instanceof String) {
                            linkedList2.addFirst((String) obj2);
                            this.f4173a = 4;
                            linkedList.addFirst(4);
                        } else {
                            this.f4173a = -1;
                        }
                    } else if (i30 != 2) {
                        if (i30 != 5) {
                            this.f4173a = -1;
                        }
                    } else if (linkedList2.size() > 1) {
                        linkedList.removeFirst();
                        linkedList2.removeFirst();
                        this.f4173a = linkedList.size() == 0 ? -1 : ((Integer) linkedList.getFirst()).intValue();
                    } else {
                        this.f4173a = 1;
                    }
                } else if (i28 == 3) {
                    int i31 = ((k0) this.f4174c).b;
                    if (i31 == 0) {
                        ((List) linkedList2.getFirst()).add(((k0) this.f4174c).f3388c);
                    } else if (i31 == 1) {
                        List list = (List) linkedList2.getFirst();
                        HashMap map = (HashMap) org.jose4j.json.a.a();
                        list.add(map);
                        this.f4173a = 2;
                        linkedList.addFirst(2);
                        linkedList2.addFirst(map);
                    } else if (i31 == 3) {
                        List list2 = (List) linkedList2.getFirst();
                        ArrayList arrayList = new ArrayList();
                        list2.add(arrayList);
                        this.f4173a = 3;
                        linkedList.addFirst(3);
                        linkedList2.addFirst(arrayList);
                    } else if (i31 != 4) {
                        if (i31 != 5) {
                            this.f4173a = -1;
                        }
                    } else if (linkedList2.size() > 1) {
                        linkedList.removeFirst();
                        linkedList2.removeFirst();
                        this.f4173a = linkedList.size() == 0 ? -1 : ((Integer) linkedList.getFirst()).intValue();
                    } else {
                        this.f4173a = 1;
                    }
                } else if (i28 == 4) {
                    int i32 = ((k0) this.f4174c).b;
                    if (i32 == 0) {
                        linkedList.removeFirst();
                        ((Map) linkedList2.getFirst()).put((String) linkedList2.removeFirst(), ((k0) this.f4174c).f3388c);
                        this.f4173a = linkedList.size() == 0 ? -1 : ((Integer) linkedList.getFirst()).intValue();
                    } else if (i32 == 1) {
                        linkedList.removeFirst();
                        String str2 = (String) linkedList2.removeFirst();
                        Map map2 = (Map) linkedList2.getFirst();
                        HashMap map3 = (HashMap) org.jose4j.json.a.a();
                        map2.put(str2, map3);
                        this.f4173a = 2;
                        linkedList.addFirst(2);
                        linkedList2.addFirst(map3);
                    } else if (i32 == 3) {
                        linkedList.removeFirst();
                        String str3 = (String) linkedList2.removeFirst();
                        Map map4 = (Map) linkedList2.getFirst();
                        ArrayList arrayList2 = new ArrayList();
                        map4.put(str3, arrayList2);
                        this.f4173a = 3;
                        linkedList.addFirst(3);
                        linkedList2.addFirst(arrayList2);
                    } else if (i32 != 6) {
                        this.f4173a = -1;
                    }
                }
            }
            if (this.f4173a == -1) {
                throw new ParseException(aVar.f90177i, 1, (k0) this.f4174c);
            }
            if (((k0) this.f4174c).b == -1) {
                throw new ParseException(aVar.f90177i, 1, (k0) this.f4174c);
            }
            i10 = 0;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
    }

    public j(d1 d1Var) {
        this(d1Var, j1.c(d1Var));
    }

    public j(i1 i1Var, int i2) {
        this.b = i1Var;
        this.f4173a = i2;
        this.f4174c = new byte[11][];
    }

    public j(int i2) {
        switch (i2) {
            case 3:
                this(new CopyOnWriteArrayList(), 0, (h0) null);
                break;
            case 8:
                this.b = new ArrayList();
                this.f4173a = 5;
                this.f4174c = "";
                break;
            case 12:
                this.b = new ArrayList();
                break;
            case 16:
                Object[] objArr = new Object[5];
                this.b = objArr;
                this.f4174c = objArr;
                break;
            case 20:
                org.jose4j.json.internal.json_simple.parser.a aVar = new org.jose4j.json.internal.json_simple.parser.a();
                aVar.f90171c = 0;
                aVar.f90172d = new char[16384];
                aVar.f90179k = new StringBuilder();
                aVar.f90170a = null;
                this.b = aVar;
                this.f4174c = null;
                this.f4173a = 0;
                break;
            default:
                this.b = new int[16];
                this.f4174c = new kotlin.collections.r();
                break;
        }
    }

    public j(ArrayList arrayList, int i2, MotionEvent motionEvent) {
        this.b = arrayList;
        this.f4173a = i2;
        this.f4174c = motionEvent;
        if (arrayList.isEmpty()) {
            com.google.gson.internal.c.t("changes cannot be empty");
            throw null;
        }
    }

    public j(View view, in.swiggy.dls.common_component_kit.model.l lVar, int i2) {
        this.b = view;
        this.f4174c = lVar;
        this.f4173a = i2;
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f4173a = i2;
        this.b = obj;
        this.f4174c = obj2;
    }

    public j(CopyOnWriteArrayList copyOnWriteArrayList, int i2, h0 h0Var) {
        this.f4174c = copyOnWriteArrayList;
        this.f4173a = i2;
        this.b = h0Var;
    }

    public j(r2 r2Var) {
        this.b = r2Var;
    }
}
