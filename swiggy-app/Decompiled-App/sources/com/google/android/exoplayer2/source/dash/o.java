package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.util.x;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18397a;
    public final com.airbnb.lottie.network.d b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.exoplayer2.source.dash.manifest.c f18401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18404i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TreeMap f18400e = new TreeMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f18399d = x.l(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.metadata.emsg.a f18398c = new com.google.android.exoplayer2.metadata.emsg.a();

    public o(com.google.android.exoplayer2.source.dash.manifest.c cVar, com.airbnb.lottie.network.d dVar, com.google.android.exoplayer2.upstream.n nVar) {
        this.f18401f = cVar;
        this.b = dVar;
        this.f18397a = nVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f18404i) {
            if (message.what != 1) {
                return false;
            }
            m mVar = (m) message.obj;
            long j2 = mVar.f18322a;
            long j3 = mVar.b;
            Long lValueOf = Long.valueOf(j3);
            TreeMap treeMap = this.f18400e;
            Long l2 = (Long) treeMap.get(lValueOf);
            if (l2 == null) {
                treeMap.put(Long.valueOf(j3), Long.valueOf(j2));
                return true;
            }
            if (l2.longValue() > j2) {
                treeMap.put(Long.valueOf(j3), Long.valueOf(j2));
            }
        }
        return true;
    }
}
