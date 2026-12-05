package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.s1;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f18578a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f18567c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f18568d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f18569e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f18570f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f18571g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f18572h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f18573i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f18574j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f18575k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f18576l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f18577m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern n = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern s = a("CAN-SKIP-DATERANGES");
    public static final Pattern t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern w = a("CAN-BLOCK-RELOAD");
    public static final Pattern x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern A = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern B = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern I = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern L = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern N = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern O = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern P = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern Q = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern T = a("AUTOSELECT");
    public static final Pattern U = a("DEFAULT");
    public static final Pattern V = a("FORCED");
    public static final Pattern W = a("INDEPENDENT");
    public static final Pattern X = a("GAP");
    public static final Pattern Y = a("PRECISE");
    public static final Pattern Z = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern c0 = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern p0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public o(m mVar, j jVar) {
        this.f18578a = mVar;
        this.b = jVar;
    }

    public static Pattern a(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 9);
        sb.append(str);
        sb.append("=(NO|YES)");
        return Pattern.compile(sb.toString());
    }

    public static DrmInitData b(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i2 = 0; i2 < schemeDataArr.length; i2++) {
            DrmInitData.SchemeData schemeData = schemeDataArr[i2];
            schemeDataArr2[i2] = new DrmInitData.SchemeData(schemeData.b, schemeData.f17170c, schemeData.f17171d, null);
        }
        return new DrmInitData(str, true, schemeDataArr2);
    }

    public static DrmInitData.SchemeData c(HashMap map, String str, String str2) throws ParserException {
        String strI = i(str, J, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = K;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new DrmInitData.SchemeData(com.google.android.exoplayer2.h.f17825d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = com.google.android.exoplayer2.h.f17825d;
            int i2 = x.f19759a;
            return new DrmInitData.SchemeData(uuid, null, "hls", str.getBytes(com.google.common.base.i.f22913c));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = com.google.android.exoplayer2.h.f17826e;
        return new DrmInitData.SchemeData(uuid2, null, "video/mp4", androidx.transition.o.l(uuid2, null, bArrDecode));
    }

    /* JADX WARN: Code duplicated, block: B:276:0x079b  */
    /* JADX WARN: Code duplicated, block: B:278:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:281:0x07e2  */
    /* JADX WARN: Multi-variable type inference failed */
    public static j d(m mVar, j jVar, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar, String str) throws HlsPlaylistParser$DeltaUpdateException, ParserException {
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        DrmInitData drmInitData;
        long j2;
        DrmInitData drmInitData2;
        long j3;
        String str3;
        HashMap map;
        DrmInitData drmInitDataB;
        g gVar;
        int i3;
        m mVar2 = mVar;
        jVar = jVar;
        boolean z2 = mVar2.f18566c;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        i iVar = new i(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        boolean z3 = z2;
        String strI = "";
        long j4 = -9223372036854775807L;
        long j5 = 0;
        long jD = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long jLongValue = 0;
        long j9 = 0;
        long j10 = -1;
        boolean zF = false;
        e eVar = null;
        int i4 = 0;
        DrmInitData drmInitData3 = null;
        g gVar2 = null;
        DrmInitData drmInitData4 = null;
        int i5 = 0;
        String strJ = null;
        String strI2 = null;
        boolean z4 = false;
        int i6 = 0;
        boolean z5 = false;
        int i7 = 0;
        String str4 = null;
        boolean z6 = false;
        boolean z7 = false;
        long j11 = -9223372036854775807L;
        long j12 = -9223372036854775807L;
        long j13 = 0;
        int i8 = 1;
        while (aVar.N()) {
            String strS = aVar.S();
            if (strS.startsWith("#EXT")) {
                arrayList7.add(strS);
            }
            if (strS.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strS, q, map2);
                if ("VOD".equals(strJ2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i4 = 2;
                }
            } else if (strS.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else {
                if (strS.startsWith("#EXT-X-START")) {
                    double d2 = Double.parseDouble(j(strS, C, Collections.EMPTY_MAP));
                    arrayList = arrayList7;
                    iVar = iVar;
                    zF = f(strS, Y);
                    j4 = (long) (d2 * 1000000.0d);
                } else {
                    arrayList = arrayList7;
                    iVar = iVar;
                    if (strS.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dG = g(strS, r);
                        long j14 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                        boolean zF2 = f(strS, s);
                        double dG2 = g(strS, u);
                        long j15 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                        double dG3 = g(strS, v);
                        iVar = new i(j14, zF2, j15, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strS, w));
                    } else if (strS.startsWith("#EXT-X-PART-INF")) {
                        j12 = (long) (Double.parseDouble(j(strS, o, Collections.EMPTY_MAP)) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strS.startsWith("#EXT-X-MAP");
                        Pattern pattern = E;
                        zF = zF;
                        Pattern pattern2 = K;
                        if (zStartsWith) {
                            String strJ3 = j(strS, pattern2, map2);
                            String strI3 = i(strS, pattern, null, map2);
                            if (strI3 != null) {
                                int i9 = x.f19759a;
                                String[] strArrSplit = strI3.split("@", -1);
                                j10 = Long.parseLong(strArrSplit[i6]);
                                if (strArrSplit.length > 1) {
                                    j7 = Long.parseLong(strArrSplit[1]);
                                }
                            }
                            long j16 = j10;
                            if (j16 == -1) {
                                j7 = 0;
                            }
                            if (strJ != null && strI2 == null) {
                                throw ParserException.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            String str5 = strJ;
                            g gVar3 = new g(strJ3, str5, j7, strI2, j16);
                            String str6 = strI2;
                            strJ = str5;
                            if (j16 != -1) {
                                j7 += j16;
                            }
                            arrayList7 = arrayList;
                            gVar2 = gVar3;
                            j10 = -1;
                            iVar = iVar;
                            zF = zF;
                            strI2 = str6;
                        } else {
                            arrayList7 = arrayList;
                            strI2 = strI2;
                            ArrayList arrayList8 = arrayList5;
                            ArrayList arrayList9 = arrayList6;
                            if (strS.startsWith("#EXT-X-TARGETDURATION")) {
                                j11 = ((long) Integer.parseInt(j(strS, f18577m, Collections.EMPTY_MAP))) * Constants.Network.MAX_PAYLOAD_SIZE;
                            } else if (strS.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j6 = Long.parseLong(j(strS, x, Collections.EMPTY_MAP));
                                j13 = j6;
                            } else if (strS.startsWith("#EXT-X-VERSION")) {
                                i8 = Integer.parseInt(j(strS, p, Collections.EMPTY_MAP));
                            } else {
                                if (strS.startsWith("#EXT-X-DEFINE")) {
                                    String strI4 = i(strS, c0, null, map2);
                                    if (strI4 != null) {
                                        String str7 = (String) mVar2.f18563l.get(strI4);
                                        if (str7 != null) {
                                            map2.put(strI4, str7);
                                        }
                                    } else {
                                        map2.put(j(strS, P, map2), j(strS, Z, map2));
                                    }
                                    str2 = str4;
                                } else if (strS.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(j(strS, y, Collections.EMPTY_MAP)).multiply(new BigDecimal(Constants.Network.MAX_PAYLOAD_SIZE)).longValue();
                                    strI = i(strS, z, "", map2);
                                } else if (strS.startsWith("#EXT-X-SKIP")) {
                                    int i10 = Integer.parseInt(j(strS, t, Collections.EMPTY_MAP));
                                    com.google.android.exoplayer2.util.c.i((jVar == null || !arrayList4.isEmpty()) ? i6 : 1);
                                    int i11 = x.f19759a;
                                    long j17 = jVar.f18545k;
                                    ImmutableList immutableList = jVar.r;
                                    int i12 = (int) (j13 - j17);
                                    int i13 = i10 + i12;
                                    if (i12 < 0 || i13 > immutableList.size()) {
                                        throw new HlsPlaylistParser$DeltaUpdateException();
                                    }
                                    long j18 = j8;
                                    while (i12 < i13) {
                                        g gVar4 = (g) immutableList.get(i12);
                                        if (j13 != jVar.f18545k) {
                                            int i14 = (jVar.f18544j - i7) + gVar4.f18526d;
                                            ImmutableList immutableList2 = gVar4.f18523m;
                                            ArrayList arrayList10 = new ArrayList();
                                            int i15 = i6;
                                            long j19 = j18;
                                            while (i15 < immutableList2.size()) {
                                                e eVar2 = (e) immutableList2.get(i15);
                                                arrayList10.add(new e(eVar2.f18524a, eVar2.b, eVar2.f18525c, i14, j19, eVar2.f18528f, eVar2.f18529g, eVar2.f18530h, eVar2.f18531i, eVar2.f18532j, eVar2.f18533k, eVar2.f18518l, eVar2.f18519m));
                                                j19 += eVar2.f18525c;
                                                i15++;
                                                i13 = i13;
                                            }
                                            i3 = i13;
                                            gVar4 = new g(gVar4.f18524a, gVar4.b, gVar4.f18522l, gVar4.f18525c, i14, j18, gVar4.f18528f, gVar4.f18529g, gVar4.f18530h, gVar4.f18531i, gVar4.f18532j, gVar4.f18533k, arrayList10);
                                        } else {
                                            i3 = i13;
                                        }
                                        arrayList4.add(gVar4);
                                        long j20 = gVar4.f18525c;
                                        String str8 = gVar4.f18530h;
                                        j18 += j20;
                                        long j21 = gVar4.f18532j;
                                        if (j21 != -1) {
                                            j7 = gVar4.f18531i + j21;
                                        }
                                        int i16 = gVar4.f18526d;
                                        g gVar5 = gVar4.b;
                                        DrmInitData drmInitData5 = gVar4.f18528f;
                                        String str9 = gVar4.f18529g;
                                        if (str8 == null || !str8.equals(Long.toHexString(j6))) {
                                            strI2 = str8;
                                        }
                                        j6++;
                                        i12++;
                                        i5 = i16;
                                        gVar2 = gVar5;
                                        strJ = str9;
                                        drmInitData3 = drmInitData5;
                                        i13 = i3;
                                        j5 = j18;
                                        jVar = jVar;
                                    }
                                    mVar2 = mVar;
                                    jVar = jVar;
                                    iVar = iVar;
                                    zF = zF;
                                    strI2 = strI2;
                                    arrayList7 = arrayList7;
                                    arrayList6 = arrayList9;
                                    arrayList5 = arrayList8;
                                    j8 = j18;
                                } else if (strS.startsWith("#EXT-X-KEY")) {
                                    String strJ4 = j(strS, H, map2);
                                    String strI5 = i(strS, I, "identity", map2);
                                    if ("NONE".equals(strJ4)) {
                                        treeMap.clear();
                                        drmInitData3 = null;
                                        strJ = null;
                                        strI2 = null;
                                    } else {
                                        strI2 = i(strS, L, null, map2);
                                        if (!"identity".equals(strI5)) {
                                            String str10 = str4;
                                            str4 = str10 == null ? ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs" : str10;
                                            DrmInitData.SchemeData schemeDataC = c(map2, strS, strI5);
                                            if (schemeDataC != null) {
                                                treeMap.put(strI5, schemeDataC);
                                                drmInitData3 = null;
                                            }
                                            strJ = null;
                                        } else if ("AES-128".equals(strJ4)) {
                                            strJ = j(strS, pattern2, map2);
                                            strI2 = strI2;
                                        }
                                        strJ = null;
                                    }
                                    mVar2 = mVar;
                                    jVar = jVar;
                                    arrayList7 = arrayList7;
                                    arrayList6 = arrayList9;
                                    arrayList5 = arrayList8;
                                } else {
                                    str2 = str4;
                                    if (strS.startsWith("#EXT-X-BYTERANGE")) {
                                        String strJ5 = j(strS, D, map2);
                                        int i17 = x.f19759a;
                                        String[] strArrSplit2 = strJ5.split("@", -1);
                                        j10 = Long.parseLong(strArrSplit2[i6]);
                                        if (strArrSplit2.length > 1) {
                                            j7 = Long.parseLong(strArrSplit2[1]);
                                        }
                                    } else if (strS.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i7 = Integer.parseInt(strS.substring(strS.indexOf(58) + 1));
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z5 = true;
                                    } else if (strS.equals("#EXT-X-DISCONTINUITY")) {
                                        i5++;
                                    } else if (strS.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (jD == 0) {
                                            jD = x.D(x.G(strS.substring(strS.indexOf(58) + 1))) - j8;
                                        }
                                    } else if (strS.equals("#EXT-X-GAP")) {
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z7 = true;
                                    } else if (strS.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z3 = true;
                                    } else if (strS.equals("#EXT-X-ENDLIST")) {
                                        mVar2 = mVar;
                                        jVar = jVar;
                                        str4 = str2;
                                        iVar = iVar;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z4 = true;
                                    } else {
                                        if (strS.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            long jH = h(strS, A);
                                            Matcher matcher = B.matcher(strS);
                                            if (matcher.find()) {
                                                String strGroup = matcher.group(1);
                                                strGroup.getClass();
                                                i2 = Integer.parseInt(strGroup);
                                            } else {
                                                i2 = -1;
                                            }
                                            f fVar = new f(i2, jH, Uri.parse(com.google.android.exoplayer2.util.b.o(str, j(strS, pattern2, map2))));
                                            arrayList2 = arrayList9;
                                            arrayList2.add(fVar);
                                        } else {
                                            arrayList2 = arrayList9;
                                            if (!strS.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                DrmInitData drmInitDataB2 = drmInitData4;
                                                g gVar6 = gVar2;
                                                if (strS.startsWith("#EXT-X-PART")) {
                                                    String hexString = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j6);
                                                    String strJ6 = j(strS, pattern2, map2);
                                                    long j22 = (long) (Double.parseDouble(j(strS, n, Collections.EMPTY_MAP)) * 1000000.0d);
                                                    boolean zF3 = f(strS, W) | (z3 && arrayList8.isEmpty());
                                                    boolean zF4 = f(strS, X);
                                                    String strI6 = i(strS, pattern, null, map2);
                                                    if (strI6 != null) {
                                                        int i18 = x.f19759a;
                                                        String[] strArrSplit3 = strI6.split("@", -1);
                                                        long j23 = Long.parseLong(strArrSplit3[0]);
                                                        if (strArrSplit3.length > 1) {
                                                            j9 = Long.parseLong(strArrSplit3[1]);
                                                        }
                                                        j2 = j23;
                                                    } else {
                                                        j2 = -1;
                                                    }
                                                    long j24 = j2 == -1 ? 0L : j9;
                                                    if (drmInitData3 != null || treeMap.isEmpty()) {
                                                        drmInitData2 = drmInitData3;
                                                    } else {
                                                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                        DrmInitData drmInitData6 = new DrmInitData(str2, true, schemeDataArr);
                                                        if (drmInitDataB2 == null) {
                                                            drmInitDataB2 = b(str2, schemeDataArr);
                                                        }
                                                        drmInitData2 = drmInitData6;
                                                    }
                                                    long j25 = j5;
                                                    arrayList8.add(new e(strJ6, gVar6, j22, i5, j25, drmInitData2, strJ, hexString, j24, j2, zF4, zF3, false));
                                                    j5 = j25 + j22;
                                                    if (j2 != -1) {
                                                        j24 += j2;
                                                    }
                                                    j9 = j24;
                                                    drmInitData4 = drmInitDataB2;
                                                    gVar2 = gVar6;
                                                    arrayList5 = arrayList8;
                                                    str4 = str2;
                                                    drmInitData3 = drmInitData2;
                                                    i6 = 0;
                                                    arrayList6 = arrayList2;
                                                    mVar2 = mVar;
                                                } else {
                                                    gVar2 = gVar6;
                                                    j5 = j5;
                                                    arrayList3 = arrayList8;
                                                    if (strS.startsWith(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX)) {
                                                        drmInitData4 = drmInitDataB2;
                                                        map2 = map2;
                                                        strJ = strJ;
                                                        j10 = j10;
                                                        z7 = z7;
                                                        strI = strI;
                                                        gVar2 = gVar2;
                                                        arrayList5 = arrayList3;
                                                        str4 = str2;
                                                        strI = strI;
                                                        j5 = j5;
                                                        strJ = strJ;
                                                        j10 = j10;
                                                        z7 = z7;
                                                        map2 = map2;
                                                        i6 = 0;
                                                        arrayList6 = arrayList2;
                                                        mVar2 = mVar;
                                                    } else {
                                                        String hexString2 = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j6);
                                                        long j26 = j6 + 1;
                                                        String strL = l(strS, map2);
                                                        g gVar7 = (g) map3.get(strL);
                                                        if (j10 == -1) {
                                                            drmInitDataB2 = drmInitDataB2;
                                                            j3 = 0;
                                                        } else {
                                                            if (z6 && gVar2 == null && gVar7 == null) {
                                                                g gVar8 = new g(strL, null, 0L, null, j7);
                                                                map3.put(strL, gVar8);
                                                                gVar7 = gVar8;
                                                            }
                                                            j3 = j7;
                                                        }
                                                        if (drmInitData3 != null || treeMap.isEmpty()) {
                                                            str3 = hexString2;
                                                            map = map2;
                                                        } else {
                                                            str3 = hexString2;
                                                            map = map2;
                                                            DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                            DrmInitData drmInitData7 = new DrmInitData(str2, true, schemeDataArr2);
                                                            if (drmInitDataB2 == null) {
                                                                drmInitDataB = b(str2, schemeDataArr2);
                                                                drmInitData3 = drmInitData7;
                                                            } else {
                                                                drmInitData3 = drmInitData7;
                                                            }
                                                            if (gVar2 != null) {
                                                                gVar = gVar2;
                                                            } else {
                                                                gVar = gVar7;
                                                            }
                                                            DrmInitData drmInitData8 = drmInitData3;
                                                            g gVar9 = new g(strL, gVar, strI, jLongValue, i5, j8, drmInitData8, strJ, str3, j3, j10, z7, arrayList3);
                                                            i5 = i5;
                                                            String str11 = strJ;
                                                            arrayList4.add(gVar9);
                                                            j5 = j8 + jLongValue;
                                                            ArrayList arrayList11 = new ArrayList();
                                                            if (j10 != -1) {
                                                                j3 += j10;
                                                            }
                                                            j7 = j3;
                                                            arrayList6 = arrayList2;
                                                            drmInitData4 = drmInitDataB;
                                                            gVar2 = gVar2;
                                                            j6 = j26;
                                                            str4 = str2;
                                                            strI = "";
                                                            j8 = j5;
                                                            drmInitData3 = drmInitData8;
                                                            map2 = map;
                                                            jLongValue = 0;
                                                            j10 = -1;
                                                            iVar = iVar;
                                                            strI2 = strI2;
                                                            arrayList7 = arrayList7;
                                                            i6 = 0;
                                                            z7 = false;
                                                            mVar2 = mVar;
                                                            jVar = jVar;
                                                            arrayList5 = arrayList11;
                                                            strJ = str11;
                                                            zF = zF;
                                                        }
                                                        drmInitDataB = drmInitDataB2;
                                                        if (gVar2 != null) {
                                                            gVar = gVar2;
                                                        } else {
                                                            gVar = gVar7;
                                                        }
                                                        DrmInitData drmInitData9 = drmInitData3;
                                                        g gVar10 = new g(strL, gVar, strI, jLongValue, i5, j8, drmInitData9, strJ, str3, j3, j10, z7, arrayList3);
                                                        i5 = i5;
                                                        String str12 = strJ;
                                                        arrayList4.add(gVar10);
                                                        j5 = j8 + jLongValue;
                                                        ArrayList arrayList12 = new ArrayList();
                                                        if (j10 != -1) {
                                                            j3 += j10;
                                                        }
                                                        j7 = j3;
                                                        arrayList6 = arrayList2;
                                                        drmInitData4 = drmInitDataB;
                                                        gVar2 = gVar2;
                                                        j6 = j26;
                                                        str4 = str2;
                                                        strI = "";
                                                        j8 = j5;
                                                        drmInitData3 = drmInitData9;
                                                        map2 = map;
                                                        jLongValue = 0;
                                                        j10 = -1;
                                                        iVar = iVar;
                                                        strI2 = strI2;
                                                        arrayList7 = arrayList7;
                                                        i6 = 0;
                                                        z7 = false;
                                                        mVar2 = mVar;
                                                        jVar = jVar;
                                                        arrayList5 = arrayList12;
                                                        strJ = str12;
                                                        zF = zF;
                                                    }
                                                }
                                            } else if (eVar == null && "PART".equals(j(strS, N, map2))) {
                                                DrmInitData drmInitDataB3 = drmInitData4;
                                                g gVar11 = gVar2;
                                                String strJ7 = j(strS, pattern2, map2);
                                                long jH2 = h(strS, F);
                                                long jH3 = h(strS, G);
                                                String hexString3 = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j6);
                                                if (drmInitData3 != null || treeMap.isEmpty()) {
                                                    drmInitData = drmInitData3;
                                                } else {
                                                    DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[i6]);
                                                    DrmInitData drmInitData10 = new DrmInitData(str2, true, schemeDataArr3);
                                                    if (drmInitDataB3 == null) {
                                                        drmInitDataB3 = b(str2, schemeDataArr3);
                                                    }
                                                    drmInitData = drmInitData10;
                                                }
                                                if (jH2 == -1 || jH3 != -1) {
                                                    long j27 = j5;
                                                    j5 = j27;
                                                    eVar = new e(strJ7, gVar11, 0L, i5, j27, drmInitData, strJ, hexString3, jH2 != -1 ? jH2 : 0L, jH3, false, false, true);
                                                }
                                                arrayList6 = arrayList2;
                                                str4 = str2;
                                                gVar2 = gVar11;
                                                drmInitData3 = drmInitData;
                                                iVar = iVar;
                                                zF = zF;
                                                strI2 = strI2;
                                                arrayList7 = arrayList7;
                                                arrayList5 = arrayList8;
                                                i6 = 0;
                                                mVar2 = mVar;
                                                drmInitData4 = drmInitDataB3;
                                                jVar = jVar;
                                            }
                                        }
                                        map2 = map2;
                                        gVar2 = gVar2;
                                        j5 = j5;
                                        strJ = strJ;
                                        j10 = j10;
                                        arrayList3 = arrayList8;
                                        gVar2 = gVar2;
                                        arrayList5 = arrayList3;
                                        str4 = str2;
                                        strI = strI;
                                        j5 = j5;
                                        strJ = strJ;
                                        j10 = j10;
                                        z7 = z7;
                                        map2 = map2;
                                        i6 = 0;
                                        arrayList6 = arrayList2;
                                        mVar2 = mVar;
                                    }
                                    mVar2 = mVar;
                                    jVar = jVar;
                                    str4 = str2;
                                }
                                arrayList2 = arrayList9;
                                arrayList3 = arrayList8;
                                gVar2 = gVar2;
                                arrayList5 = arrayList3;
                                str4 = str2;
                                strI = strI;
                                j5 = j5;
                                strJ = strJ;
                                j10 = j10;
                                z7 = z7;
                                map2 = map2;
                                i6 = 0;
                                arrayList6 = arrayList2;
                                mVar2 = mVar;
                            }
                            strI2 = strI2;
                            arrayList7 = arrayList7;
                            arrayList6 = arrayList9;
                            arrayList5 = arrayList8;
                        }
                    }
                }
                arrayList7 = arrayList;
                iVar = iVar;
            }
        }
        boolean z8 = zF;
        ArrayList arrayList13 = arrayList6;
        ArrayList arrayList14 = arrayList7;
        i iVar2 = iVar;
        ArrayList arrayList15 = arrayList5;
        HashMap map4 = new HashMap();
        for (int i19 = 0; i19 < arrayList13.size(); i19++) {
            f fVar2 = (f) arrayList13.get(i19);
            long size = fVar2.b;
            if (size == -1) {
                size = (j13 + ((long) arrayList4.size())) - (arrayList15.isEmpty() ? 1L : 0L);
            }
            int size2 = fVar2.f18521c;
            if (size2 == -1 && j12 != -9223372036854775807L) {
                size2 = (arrayList15.isEmpty() ? ((g) s1.d(arrayList4)).f18523m : arrayList15).size() - 1;
            }
            Uri uri = fVar2.f18520a;
            map4.put(uri, new f(size2, size, uri));
        }
        if (eVar != null) {
            arrayList15.add(eVar);
        }
        return new j(i4, str, arrayList14, j4, z8, jD, z5, i7, j13, i8, j11, j12, z3, z4, jD != 0, drmInitData4, arrayList4, arrayList15, iVar2, map4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0397  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static m e(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar, String str) throws IOException {
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        l lVar;
        String strD;
        int i3;
        String str2;
        l lVar2;
        String strD2;
        l lVar3;
        int i4;
        int i5;
        int i6;
        Uri uriP;
        int i7;
        String str3 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            boolean zN = aVar.N();
            Pattern pattern = K;
            ArrayList arrayList11 = arrayList7;
            Pattern pattern2 = P;
            boolean z4 = z2;
            if (!zN) {
                ArrayList arrayList12 = arrayList8;
                ArrayList arrayList13 = arrayList4;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList6;
                ArrayList arrayList16 = arrayList10;
                ArrayList arrayList17 = arrayList9;
                boolean z5 = z3;
                ArrayList arrayList18 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                    l lVar4 = (l) arrayList3.get(i8);
                    Uri uri = lVar4.f18550a;
                    o0 o0Var = lVar4.b;
                    if (hashSet.add(uri)) {
                        com.google.android.exoplayer2.util.c.i(o0Var.f18087j == null);
                        ArrayList arrayList19 = (ArrayList) map.get(lVar4.f18550a);
                        arrayList19.getClass();
                        Metadata metadata = new Metadata(new HlsTrackMetadataEntry(null, null, arrayList19));
                        n0 n0VarA = o0Var.a();
                        n0VarA.f18065i = metadata;
                        arrayList18.add(new l(lVar4.f18550a, new o0(n0VarA), lVar4.f18551c, lVar4.f18552d, lVar4.f18553e, lVar4.f18554f));
                    }
                }
                int i9 = 0;
                o0 o0Var2 = null;
                List arrayList20 = null;
                while (i9 < arrayList12.size()) {
                    ArrayList arrayList21 = arrayList12;
                    String str4 = (String) arrayList21.get(i9);
                    String strJ = j(str4, Q, map2);
                    String strJ2 = j(str4, pattern2, map2);
                    n0 n0Var = new n0();
                    int i10 = i9;
                    StringBuilder sb = new StringBuilder(strJ2.length() + strJ.length() + 1);
                    sb.append(strJ);
                    sb.append(":");
                    sb.append(strJ2);
                    n0Var.f18058a = sb.toString();
                    n0Var.b = strJ2;
                    n0Var.f18066j = "application/x-mpegURL";
                    boolean zF = f(str4, U);
                    ?? r0 = zF;
                    if (f(str4, V)) {
                        r0 = (zF ? 1 : 0) | 2;
                    }
                    int i11 = r0;
                    if (f(str4, T)) {
                        i11 = (r0 == true ? 1 : 0) | 4;
                    }
                    n0Var.f18060d = i11;
                    String strI = i(str4, R, null, map2);
                    if (TextUtils.isEmpty(strI)) {
                        arrayList = arrayList18;
                        i2 = 0;
                    } else {
                        int i12 = x.f19759a;
                        arrayList = arrayList18;
                        String[] strArrSplit = strI.split(",", -1);
                        i2 = x.k(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        if (x.k(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i2 |= 4096;
                        }
                        if (x.k(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i2 |= 1024;
                        }
                        if (x.k(strArrSplit, "public.easy-to-read")) {
                            i2 |= 8192;
                        }
                    }
                    n0Var.f18061e = i2;
                    n0Var.f18059c = i(str4, O, null, map2);
                    String strI2 = i(str4, pattern, null, map2);
                    Uri uriP2 = strI2 == null ? null : com.google.android.exoplayer2.util.b.p(str3, strI2);
                    arrayList12 = arrayList21;
                    Metadata metadata2 = new Metadata(new HlsTrackMetadataEntry(strJ, strJ2, Collections.EMPTY_LIST));
                    switch (j(str4, M, map2)) {
                        case "SUBTITLES":
                            arrayList2 = arrayList14;
                            int i13 = 0;
                            while (true) {
                                if (i13 < arrayList3.size()) {
                                    lVar = (l) arrayList3.get(i13);
                                    if (!strJ.equals(lVar.f18553e)) {
                                        i13++;
                                    }
                                } else {
                                    lVar = null;
                                }
                            }
                            if (lVar != null) {
                                String strP = x.p(3, lVar.b.f18086i);
                                n0Var.f18064h = strP;
                                strD = com.google.android.exoplayer2.util.m.d(strP);
                            } else {
                                strD = null;
                            }
                            if (strD == null) {
                                strD = "text/vtt";
                            }
                            n0Var.f18067k = strD;
                            n0Var.f18065i = metadata2;
                            if (uriP2 != null) {
                                arrayList15 = arrayList15;
                                arrayList15.add(new k(uriP2, new o0(n0Var), strJ2));
                                break;
                            } else {
                                arrayList15 = arrayList15;
                                LogInstrumentation.w("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList2 = arrayList14;
                            String strJ3 = j(str4, S, map2);
                            if (strJ3.startsWith("CC")) {
                                i3 = Integer.parseInt(strJ3.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i3 = Integer.parseInt(strJ3.substring(7));
                                str2 = "application/cea-708";
                            }
                            if (arrayList20 == null) {
                                arrayList20 = new ArrayList();
                            }
                            n0Var.f18067k = str2;
                            n0Var.C = i3;
                            arrayList20.add(new o0(n0Var));
                            break;
                        case "AUDIO":
                            ArrayList arrayList22 = arrayList13;
                            int i14 = 0;
                            while (true) {
                                if (i14 < arrayList3.size()) {
                                    lVar2 = (l) arrayList3.get(i14);
                                    int i15 = i14;
                                    if (!strJ.equals(lVar2.f18552d)) {
                                        i14 = i15 + 1;
                                    }
                                } else {
                                    lVar2 = null;
                                }
                            }
                            if (lVar2 != null) {
                                String strP2 = x.p(1, lVar2.b.f18086i);
                                n0Var.f18064h = strP2;
                                strD2 = com.google.android.exoplayer2.util.m.d(strP2);
                            } else {
                                strD2 = null;
                            }
                            arrayList13 = arrayList22;
                            String strI3 = i(str4, f18573i, null, map2);
                            if (strI3 != null) {
                                int i16 = x.f19759a;
                                n0Var.x = Integer.parseInt(strI3.split(RemoteSettings.FORWARD_SLASH_STRING, 2)[0]);
                                if ("audio/eac3".equals(strD2) && strI3.endsWith("/JOC")) {
                                    n0Var.f18064h = "ec+3";
                                    strD2 = "audio/eac3-joc";
                                }
                            }
                            n0Var.f18067k = strD2;
                            if (uriP2 != null) {
                                n0Var.f18065i = metadata2;
                                arrayList2 = arrayList14;
                                arrayList2.add(new k(uriP2, new o0(n0Var), strJ2));
                            } else {
                                arrayList2 = arrayList14;
                                if (lVar2 != null) {
                                    o0Var2 = new o0(n0Var);
                                }
                            }
                            break;
                        case "VIDEO":
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList3.size()) {
                                    lVar3 = (l) arrayList3.get(i17);
                                    if (!strJ.equals(lVar3.f18551c)) {
                                        i17++;
                                    }
                                } else {
                                    lVar3 = null;
                                }
                            }
                            if (lVar3 != null) {
                                o0 o0Var3 = lVar3.b;
                                String strP3 = x.p(2, o0Var3.f18086i);
                                n0Var.f18064h = strP3;
                                n0Var.f18067k = com.google.android.exoplayer2.util.m.d(strP3);
                                n0Var.p = o0Var3.q;
                                n0Var.q = o0Var3.r;
                                n0Var.r = o0Var3.s;
                            }
                            if (uriP2 != null) {
                                n0Var.f18065i = metadata2;
                                arrayList13.add(new k(uriP2, new o0(n0Var), strJ2));
                                break;
                            }
                        default:
                            arrayList2 = arrayList14;
                            break;
                    }
                    i9 = i10 + 1;
                    arrayList18 = arrayList;
                    str3 = str;
                    arrayList14 = arrayList2;
                    arrayList15 = arrayList15;
                }
                ArrayList arrayList23 = arrayList18;
                ArrayList arrayList24 = arrayList15;
                ArrayList arrayList25 = arrayList14;
                if (z4) {
                    arrayList20 = Collections.EMPTY_LIST;
                }
                return new m(str, arrayList16, arrayList23, arrayList13, arrayList25, arrayList24, arrayList11, o0Var2, arrayList20, z5, map2, arrayList17);
            }
            String strS = aVar.S();
            if (strS.startsWith("#EXT")) {
                arrayList10.add(strS);
            }
            boolean zStartsWith = strS.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList26 = arrayList10;
            if (strS.startsWith("#EXT-X-DEFINE")) {
                map2.put(j(strS, pattern2, map2), j(strS, Z, map2));
            } else {
                if (strS.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList5 = arrayList5;
                    arrayList9 = arrayList9;
                    z2 = z4;
                    z3 = true;
                } else if (strS.startsWith("#EXT-X-MEDIA")) {
                    arrayList8.add(strS);
                } else if (strS.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataC = c(map2, strS, i(strS, I, "identity", map2));
                    if (schemeDataC != null) {
                        String strJ4 = j(strS, H, map2);
                        arrayList9.add(new DrmInitData(("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs", true, schemeDataC));
                    }
                } else if (strS.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z4 | strS.contains("CLOSED-CAPTIONS=NONE");
                    int i18 = zStartsWith ? 16384 : 0;
                    int i19 = Integer.parseInt(j(strS, f18572h, Collections.EMPTY_MAP));
                    Matcher matcher = f18567c.matcher(strS);
                    if (matcher.find()) {
                        String strGroup = matcher.group(1);
                        strGroup.getClass();
                        i4 = Integer.parseInt(strGroup);
                    } else {
                        i4 = -1;
                    }
                    boolean z6 = z3;
                    String strI4 = i(strS, f18574j, null, map2);
                    String strI5 = i(strS, f18575k, null, map2);
                    if (strI5 != null) {
                        int i20 = x.f19759a;
                        String[] strArrSplit2 = strI5.split(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, -1);
                        int i21 = Integer.parseInt(strArrSplit2[0]);
                        i6 = Integer.parseInt(strArrSplit2[1]);
                        if (i21 <= 0 || i6 <= 0) {
                            i6 = -1;
                            i7 = -1;
                        } else {
                            i7 = i21;
                        }
                        i5 = i7;
                    } else {
                        i5 = -1;
                        i6 = -1;
                    }
                    String strI6 = i(strS, f18576l, null, map2);
                    float f2 = strI6 != null ? Float.parseFloat(strI6) : -1.0f;
                    String strI7 = i(strS, f18568d, null, map2);
                    String strI8 = i(strS, f18569e, null, map2);
                    String strI9 = i(strS, f18570f, null, map2);
                    String strI10 = i(strS, f18571g, null, map2);
                    if (zStartsWith) {
                        uriP = com.google.android.exoplayer2.util.b.p(str3, j(strS, pattern, map2));
                    } else {
                        if (!aVar.N()) {
                            throw ParserException.b("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriP = com.google.android.exoplayer2.util.b.p(str3, l(aVar.S(), map2));
                    }
                    n0 n0Var2 = new n0();
                    n0Var2.f18058a = Integer.toString(arrayList3.size());
                    n0Var2.f18066j = "application/x-mpegURL";
                    n0Var2.f18064h = strI4;
                    n0Var2.f18062f = i4;
                    n0Var2.f18063g = i19;
                    n0Var2.p = i5;
                    n0Var2.q = i6;
                    n0Var2.r = f2;
                    n0Var2.f18061e = i18;
                    arrayList3.add(new l(uriP, new o0(n0Var2), strI7, strI8, strI9, strI10));
                    ArrayList arrayList27 = (ArrayList) map.get(uriP);
                    if (arrayList27 == null) {
                        arrayList27 = new ArrayList();
                        map.put(uriP, arrayList27);
                    }
                    arrayList27.add(new HlsTrackMetadataEntry.VariantInfo(strI7, strI8, i4, i19, strI9, strI10));
                    z2 = zContains;
                    z3 = z6;
                }
                arrayList7 = arrayList11;
                arrayList10 = arrayList26;
                arrayList9 = arrayList9;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                arrayList8 = arrayList8;
            }
            arrayList5 = arrayList5;
            arrayList9 = arrayList9;
            z2 = z4;
            arrayList7 = arrayList11;
            arrayList10 = arrayList26;
            arrayList9 = arrayList9;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList4 = arrayList4;
            arrayList8 = arrayList8;
        }
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -9.223372036854776E18d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : l(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) throws ParserException {
        String strI = i(str, pattern, null, map);
        if (strI != null) {
            return strI;
        }
        String strPattern = pattern.pattern();
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(19, strPattern), str));
        sb.append("Couldn't match ");
        sb.append(strPattern);
        sb.append(" in ");
        sb.append(str);
        throw ParserException.b(sb.toString(), null);
    }

    public static String l(String str, Map map) {
        Matcher matcher = p0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:9:0x0028, B:34:0x006c, B:35:0x0072, B:12:0x002f, B:14:0x0035, B:18:0x003e, B:20:0x0046, B:23:0x0053, B:25:0x0059, B:29:0x0060, B:30:0x0065, B:38:0x0076, B:40:0x007c, B:43:0x0087, B:45:0x008f, B:48:0x00a3, B:50:0x00ab, B:52:0x00b3, B:54:0x00bb, B:56:0x00c3, B:58:0x00cb, B:60:0x00d3, B:62:0x00db, B:65:0x00e4, B:66:0x00e8), top: B:73:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0046 A[Catch: all -> 0x0073, LOOP:1: B:16:0x003b->B:20:0x0046, LOOP_END, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:9:0x0028, B:34:0x006c, B:35:0x0072, B:12:0x002f, B:14:0x0035, B:18:0x003e, B:20:0x0046, B:23:0x0053, B:25:0x0059, B:29:0x0060, B:30:0x0065, B:38:0x0076, B:40:0x007c, B:43:0x0087, B:45:0x008f, B:48:0x00a3, B:50:0x00ab, B:52:0x00b3, B:54:0x00bb, B:56:0x00c3, B:58:0x00cb, B:60:0x00d3, B:62:0x00db, B:65:0x00e4, B:66:0x00e8), top: B:73:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:78:0x006c A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:22:0x0051
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.google.android.exoplayer2.upstream.j0
    public final java.lang.Object k(android.net.Uri r8, com.google.android.exoplayer2.upstream.k r9) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.playlist.o.k(android.net.Uri, com.google.android.exoplayer2.upstream.k):java.lang.Object");
    }
}
