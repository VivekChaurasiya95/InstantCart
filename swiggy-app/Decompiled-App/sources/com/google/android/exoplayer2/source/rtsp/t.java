package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f18809a;
    public final Uri b;

    /* JADX WARN: Multi-variable type inference failed */
    public t(c cVar, Uri uri) {
        String str;
        int i2;
        int i3;
        ImmutableMap immutableMapA;
        int i4;
        ImmutableMap immutableMap = cVar.f18697i;
        com.google.android.exoplayer2.util.c.e(immutableMap.containsKey("control"));
        n0 n0Var = new n0();
        int i5 = cVar.f18693e;
        b bVar = cVar.f18698j;
        if (i5 > 0) {
            n0Var.f18062f = i5;
        }
        int i6 = bVar.f18676a;
        String str2 = bVar.b;
        String strG = com.google.common.base.n.g(str2);
        strG.getClass();
        int i7 = 0;
        switch (strG) {
            case "MPEG4-GENERIC":
                str = "audio/mp4a-latm";
                break;
            case "AC3":
                str = "audio/ac3";
                break;
            case "H264":
                str = "video/avc";
                break;
            default:
                com.google.gson.internal.c.t(str2);
                throw null;
        }
        n0Var.f18067k = str;
        int i8 = bVar.f18677c;
        if ("audio".equals(cVar.f18690a)) {
            i2 = bVar.f18678d;
            i2 = i2 == -1 ? str.equals("audio/ac3") ? 6 : 1 : i2;
            n0Var.y = i8;
            n0Var.x = i2;
        } else {
            i2 = -1;
        }
        String str3 = (String) immutableMap.get("fmtp");
        if (str3 == null) {
            immutableMapA = ImmutableMap.k();
            i3 = 0;
        } else {
            int i9 = com.google.android.exoplayer2.util.x.f19759a;
            String[] strArrSplit = str3.split(" ", 2);
            com.google.android.exoplayer2.util.c.f(strArrSplit.length == 2, str3);
            String[] strArrSplit2 = strArrSplit[1].split(";\\s?", 0);
            com.google.common.collect.n0 n0Var2 = new com.google.common.collect.n0(4);
            int length = strArrSplit2.length;
            i3 = 0;
            while (i7 < length) {
                String[] strArr = strArrSplit2;
                String[] strArrSplit3 = strArr[i7].split("=", 2);
                n0Var2.b(strArrSplit3[0], strArrSplit3[1]);
                i7++;
                strArrSplit2 = strArr;
            }
            immutableMapA = n0Var2.a();
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -53558318) {
            i4 = i3;
            if (str.equals("audio/mp4a-latm")) {
                com.google.android.exoplayer2.util.c.e(i2 != -1 ? 1 : i4);
                com.google.android.exoplayer2.util.c.e(!immutableMapA.isEmpty());
                com.google.android.exoplayer2.util.c.e(immutableMapA.containsKey("profile-level-id"));
                String str4 = (String) immutableMapA.get("profile-level-id");
                str4.getClass();
                n0Var.f18064h = str4.length() != 0 ? "mp4a.40.".concat(str4) : new String("mp4a.40.");
                n0Var.f18069m = ImmutableList.o(com.google.android.exoplayer2.audio.a.a(i8, i2));
            }
        } else if (iHashCode == 187078296) {
            i4 = i3;
            str.equals("audio/ac3");
        } else if (iHashCode == 1331836730 && str.equals("video/avc")) {
            com.google.android.exoplayer2.util.c.e(!immutableMapA.isEmpty());
            com.google.android.exoplayer2.util.c.e(immutableMapA.containsKey("sprop-parameter-sets"));
            String str5 = (String) immutableMapA.get("sprop-parameter-sets");
            str5.getClass();
            int i10 = com.google.android.exoplayer2.util.x.f19759a;
            String[] strArrSplit4 = str5.split(",", -1);
            com.google.android.exoplayer2.util.c.e(strArrSplit4.length == 2 ? 1 : i3);
            i4 = i3;
            byte[] bArrDecode = Base64.decode(strArrSplit4[i3], i4);
            int length2 = bArrDecode.length;
            byte[] bArr = com.google.android.exoplayer2.util.b.f19695a;
            byte[] bArr2 = new byte[length2 + 4];
            System.arraycopy(bArr, i4, bArr2, i4, 4);
            System.arraycopy(bArrDecode, i4, bArr2, 4, bArrDecode.length);
            byte[] bArrDecode2 = Base64.decode(strArrSplit4[1], i4);
            byte[] bArr3 = new byte[bArrDecode2.length + 4];
            System.arraycopy(bArr, i4, bArr3, i4, 4);
            System.arraycopy(bArrDecode2, i4, bArr3, 4, bArrDecode2.length);
            ImmutableList immutableListP = ImmutableList.p(bArr2, bArr3);
            n0Var.f18069m = immutableListP;
            byte[] bArr4 = (byte[]) immutableListP.get(i4);
            com.google.android.exoplayer2.util.p pVarK = com.google.android.exoplayer2.util.b.k(4, bArr4, bArr4.length);
            n0Var.t = pVarK.f19735g;
            n0Var.q = pVarK.f19734f;
            n0Var.p = pVarK.f19733e;
            String str6 = (String) immutableMapA.get("profile-level-id");
            if (str6 != null) {
                n0Var.f18064h = str6.length() != 0 ? "avc1.".concat(str6) : new String("avc1.");
            } else {
                n0Var.f18064h = com.google.android.exoplayer2.util.c.c(pVarK.f19730a, pVarK.b, pVarK.f19731c);
            }
        } else {
            i4 = i3;
        }
        com.google.android.exoplayer2.util.c.e(i8 > 0 ? 1 : i4);
        this.f18809a = new k(new o0(n0Var), i6, i8, immutableMapA);
        String str7 = (String) immutableMap.get("control");
        Uri uri2 = Uri.parse(str7);
        this.b = uri2.isAbsolute() ? uri2 : str7.equals(ComposeSessionReplayConstants.Masking.MASK_CHARACTER) ? uri : uri.buildUpon().appendEncodedPath(str7).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f18809a.equals(tVar.f18809a) && this.b.equals(tVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.f18809a.hashCode() + 217) * 31);
    }
}
