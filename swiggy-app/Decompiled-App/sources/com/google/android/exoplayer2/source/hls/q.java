package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.d1;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends d1 {
    public final Map H;
    public DrmInitData I;

    public q(com.google.android.exoplayer2.upstream.n nVar, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar, Map map) {
        super(nVar, gVar, jVar);
        this.H = map;
    }

    @Override // com.google.android.exoplayer2.source.d1
    public final o0 l(o0 o0Var) {
        DrmInitData drmInitData;
        DrmInitData drmInitData2 = this.I;
        if (drmInitData2 == null) {
            drmInitData2 = o0Var.o;
        }
        if (drmInitData2 != null && (drmInitData = (DrmInitData) this.H.get(drmInitData2.f17168c)) != null) {
            drmInitData2 = drmInitData;
        }
        Metadata metadata = o0Var.f18087j;
        Metadata metadata2 = null;
        if (metadata == null) {
            metadata = metadata2;
        } else {
            Metadata.Entry[] entryArr = metadata.f17953a;
            int length = entryArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                Metadata.Entry entry = entryArr[i3];
                if ((entry instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entry).b)) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                if (length != 1) {
                    Metadata.Entry[] entryArr2 = new Metadata.Entry[length - 1];
                    while (i2 < length) {
                        if (i2 != i3) {
                            entryArr2[i2 < i3 ? i2 : i2 - 1] = entryArr[i2];
                        }
                        i2++;
                    }
                    metadata2 = new Metadata(entryArr2);
                }
                metadata = metadata2;
            }
        }
        if (drmInitData2 != o0Var.o || metadata != o0Var.f18087j) {
            n0 n0VarA = o0Var.a();
            n0VarA.n = drmInitData2;
            n0VarA.f18065i = metadata;
            o0Var = new o0(n0VarA);
        }
        return super.l(o0Var);
    }
}
