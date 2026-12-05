package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.c;
import com.google.android.play.core.splitinstall.l;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends l {
    public static EventMessage h0(com.bumptech.glide.util.a aVar) {
        String strL = aVar.l();
        strL.getClass();
        String strL2 = aVar.l();
        strL2.getClass();
        return new EventMessage(strL, strL2, aVar.k(), aVar.k(), Arrays.copyOfRange(aVar.f15602a, aVar.b, aVar.f15603c));
    }

    @Override // com.google.android.play.core.splitinstall.l
    public final Metadata l(c cVar, ByteBuffer byteBuffer) {
        return new Metadata(h0(new com.bumptech.glide.util.a(byteBuffer.array(), byteBuffer.limit())));
    }
}
