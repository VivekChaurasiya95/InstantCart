package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.u;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.a1;
import com.google.android.exoplayer2.source.d1;
import com.google.android.exoplayer2.util.x;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f18393a;
    public final in.swiggy.android.widget.compact.item.compose.factory.j b = new in.swiggy.android.widget.compact.item.compose.factory.j((char) 0, 6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.metadata.c f18394c = new com.google.android.exoplayer2.metadata.c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18395d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f18396e;

    public n(o oVar, com.google.android.exoplayer2.upstream.n nVar) {
        this.f18396e = oVar;
        this.f18393a = new d1(nVar, null, null);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final int a(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z) {
        return this.f18393a.d(gVar, i2, z);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void b(o0 o0Var) {
        this.f18393a.b(o0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        this.f18393a.c(i2, aVar);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void e(long j2, int i2, int i3, int i4, u uVar) {
        long jF;
        long jG;
        this.f18393a.e(j2, i2, i3, i4, uVar);
        while (this.f18393a.s(false)) {
            com.google.android.exoplayer2.metadata.c cVar = this.f18394c;
            cVar.e();
            if (this.f18393a.x(this.b, cVar, 0, false) == -4) {
                cVar.i();
            } else {
                cVar = null;
            }
            if (cVar != null) {
                long j3 = cVar.f17158f;
                Metadata metadataK = this.f18396e.f18398c.k(cVar);
                if (metadataK != null) {
                    EventMessage eventMessage = (EventMessage) metadataK.f17953a[0];
                    String str = eventMessage.f17960a;
                    String str2 = eventMessage.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || APIConstants.AUTH_OUTSIDE_PAYU.equals(str2) || LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT.equals(str2))) {
                        try {
                            jG = x.G(x.m(eventMessage.f17963e));
                        } catch (ParserException unused) {
                            jG = -9223372036854775807L;
                        }
                        if (jG != -9223372036854775807L) {
                            m mVar = new m(j3, jG);
                            Handler handler = this.f18396e.f18399d;
                            handler.sendMessage(handler.obtainMessage(1, mVar));
                        }
                    }
                }
            }
        }
        d1 d1Var = this.f18393a;
        a1 a1Var = d1Var.f18242a;
        synchronized (d1Var) {
            int i5 = d1Var.s;
            jF = i5 == 0 ? -1L : d1Var.f(i5);
        }
        a1Var.b(jF);
    }
}
