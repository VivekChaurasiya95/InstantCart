package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f16663a = new l();

    @Override // com.google.firebase.encoders.config.Configurator
    public final void configure(EncoderConfig encoderConfig) {
        c cVar = c.f16636a;
        encoderConfig.registerEncoder(y.class, cVar);
        encoderConfig.registerEncoder(n.class, cVar);
        j jVar = j.f16654a;
        encoderConfig.registerEncoder(f0.class, jVar);
        encoderConfig.registerEncoder(v.class, jVar);
        d dVar = d.f16637a;
        encoderConfig.registerEncoder(z.class, dVar);
        encoderConfig.registerEncoder(o.class, dVar);
        b bVar = b.f16624a;
        encoderConfig.registerEncoder(a.class, bVar);
        encoderConfig.registerEncoder(m.class, bVar);
        i iVar = i.f16645a;
        encoderConfig.registerEncoder(e0.class, iVar);
        encoderConfig.registerEncoder(u.class, iVar);
        e eVar = e.f16639a;
        encoderConfig.registerEncoder(a0.class, eVar);
        encoderConfig.registerEncoder(p.class, eVar);
        h hVar = h.f16644a;
        encoderConfig.registerEncoder(d0.class, hVar);
        encoderConfig.registerEncoder(s.class, hVar);
        g gVar = g.f16643a;
        encoderConfig.registerEncoder(c0.class, gVar);
        encoderConfig.registerEncoder(r.class, gVar);
        k kVar = k.f16661a;
        encoderConfig.registerEncoder(g0.class, kVar);
        encoderConfig.registerEncoder(x.class, kVar);
        f fVar = f.f16641a;
        encoderConfig.registerEncoder(b0.class, fVar);
        encoderConfig.registerEncoder(q.class, fVar);
    }
}
