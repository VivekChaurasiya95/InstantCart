package com.google.android.exoplayer2.extractor.ogg;

import androidx.compose.animation.core.d2;
import com.google.android.exoplayer2.extractor.o;
import com.google.android.exoplayer2.o0;
import com.google.android.gms.ads.y;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends i {
    public o n;
    public d2 o;

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final long b(com.bumptech.glide.util.a aVar) {
        byte[] bArr = aVar.f15602a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i2 = (bArr[2] & 255) >> 4;
        if (i2 == 6 || i2 == 7) {
            aVar.B(4);
            aVar.w();
        }
        int iG = in.swiggy.android.instamart_widgets.di.a.G(i2, aVar);
        aVar.A(0);
        return iG;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final boolean c(com.bumptech.glide.util.a aVar, long j2, com.google.net.cronet.okhttptransport.b bVar) {
        byte[] bArr = aVar.f15602a;
        o oVar = this.n;
        if (oVar == null) {
            o oVar2 = new o(bArr, 17);
            this.n = oVar2;
            bVar.f23455a = oVar2.c(Arrays.copyOfRange(bArr, 9, aVar.f15603c), null);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            d2 d2Var = this.o;
            if (d2Var != null) {
                d2Var.f2505a = j2;
                bVar.b = d2Var;
            }
            ((o0) bVar.f23455a).getClass();
            return false;
        }
        com.airbnb.lottie.network.f fVarQ = y.Q(aVar);
        o oVar3 = new o(oVar.f17474a, oVar.b, oVar.f17475c, oVar.f17476d, oVar.f17477e, oVar.f17479g, oVar.f17480h, oVar.f17482j, fVarQ, oVar.f17484l);
        this.n = oVar3;
        d2 d2Var2 = new d2();
        d2Var2.f2506c = oVar3;
        d2Var2.f2507d = fVarQ;
        d2Var2.f2505a = -1L;
        d2Var2.b = -1L;
        this.o = d2Var2;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.i
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
