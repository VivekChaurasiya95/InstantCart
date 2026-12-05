package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.y;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.util.Constants;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends i {
    public static final byte[] n = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] o = {79, 112, 117, 115, 84, 97, 103, 115};

    public static boolean e(com.bumptech.glide.util.a aVar, byte[] bArr) {
        if (aVar.a() < bArr.length) {
            return false;
        }
        int i2 = aVar.b;
        byte[] bArr2 = new byte[bArr.length];
        aVar.c(0, bArr2, bArr.length);
        aVar.A(i2);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final long b(com.bumptech.glide.util.a aVar) {
        int i2;
        int i3;
        byte[] bArr = aVar.f15602a;
        byte b = bArr[0];
        int i4 = b & 255;
        int i5 = b & 3;
        if (i5 != 0) {
            i2 = 2;
            if (i5 != 1 && i5 != 2) {
                i2 = bArr[1] & 63;
            }
        } else {
            i2 = 1;
        }
        int i6 = i4 >> 3;
        int i7 = i6 & 3;
        if (i6 >= 16) {
            i3 = 2500 << i7;
        } else if (i6 >= 12) {
            i3 = 10000 << (i6 & 1);
        } else {
            i3 = i7 == 3 ? 60000 : 10000 << i7;
        }
        return (((long) this.f17516i) * (((long) i2) * ((long) i3))) / Constants.Network.MAX_PAYLOAD_SIZE;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final boolean c(com.bumptech.glide.util.a aVar, long j2, com.google.net.cronet.okhttptransport.b bVar) {
        if (e(aVar, n)) {
            byte[] bArrCopyOf = Arrays.copyOf(aVar.f15602a, aVar.f15603c);
            int i2 = bArrCopyOf[9] & 255;
            ArrayList arrayListC = com.google.android.exoplayer2.audio.a.c(bArrCopyOf);
            com.google.android.exoplayer2.util.c.i(((o0) bVar.f23455a) == null);
            n0 n0Var = new n0();
            n0Var.f18067k = "audio/opus";
            n0Var.x = i2;
            n0Var.y = 48000;
            n0Var.f18069m = arrayListC;
            bVar.f23455a = new o0(n0Var);
            return true;
        }
        if (!e(aVar, o)) {
            com.google.android.exoplayer2.util.c.j((o0) bVar.f23455a);
            return false;
        }
        com.google.android.exoplayer2.util.c.j((o0) bVar.f23455a);
        aVar.B(8);
        Metadata metadataA = y.a(ImmutableList.k((String[]) y.b(aVar, false, false).b));
        if (metadataA == null) {
            return true;
        }
        n0 n0VarA = ((o0) bVar.f23455a).a();
        Metadata metadata = ((o0) bVar.f23455a).f18087j;
        if (metadata != null) {
            Metadata.Entry[] entryArr = metadata.f17953a;
            if (entryArr.length != 0) {
                Metadata.Entry[] entryArr2 = metadataA.f17953a;
                int i3 = x.f19759a;
                Object[] objArrCopyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
                System.arraycopy(entryArr, 0, objArrCopyOf, entryArr2.length, entryArr.length);
                metadataA = new Metadata((Metadata.Entry[]) objArrCopyOf);
            }
        }
        n0VarA.f18065i = metadataA;
        bVar.f23455a = new o0(n0VarA);
        return true;
    }
}
