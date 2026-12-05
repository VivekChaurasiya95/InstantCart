package com.google.android.exoplayer2.extractor;

import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    public static Metadata a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = com.google.android.exoplayer2.util.x.f19759a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                LogInstrumentation.w("VorbisUtil", str.length() != 0 ? "Failed to parse Vorbis comment: ".concat(str) : new String("Failed to parse Vorbis comment: "));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.a(new com.bumptech.glide.util.a(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e2) {
                    com.google.android.exoplayer2.util.b.r("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new VorbisComment(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static com.airbnb.lottie.network.d b(com.bumptech.glide.util.a aVar, boolean z, boolean z2) throws ParserException {
        if (z) {
            c(3, aVar, false);
        }
        aVar.o((int) aVar.h(), com.google.common.base.i.f22913c);
        long jH = aVar.h();
        String[] strArr = new String[(int) jH];
        for (int i2 = 0; i2 < jH; i2++) {
            strArr[i2] = aVar.o((int) aVar.h(), com.google.common.base.i.f22913c);
        }
        if (z2 && (aVar.q() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new com.airbnb.lottie.network.d(strArr, 22);
    }

    public static boolean c(int i2, com.bumptech.glide.util.a aVar, boolean z) throws ParserException {
        if (aVar.a() < 7) {
            if (z) {
                return false;
            }
            int iA = aVar.a();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(iA);
            throw ParserException.a(sb.toString(), null);
        }
        if (aVar.q() != i2) {
            if (z) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i2));
            throw ParserException.a(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (aVar.q() == 118 && aVar.q() == 111 && aVar.q() == 114 && aVar.q() == 98 && aVar.q() == 105 && aVar.q() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.a("expected characters 'vorbis'", null);
    }
}
