package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.google.android.exoplayer2.offline.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18331a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.lottie.network.f f18338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t0 f18339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f18340k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f18341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f18342m;

    public c(long j2, long j3, long j4, boolean z, long j5, long j6, long j7, long j8, i iVar, com.airbnb.lottie.network.f fVar, t0 t0Var, Uri uri, ArrayList arrayList) {
        this.f18331a = j2;
        this.b = j3;
        this.f18332c = j4;
        this.f18333d = z;
        this.f18334e = j5;
        this.f18335f = j6;
        this.f18336g = j7;
        this.f18337h = j8;
        this.f18341l = iVar;
        this.f18338i = fVar;
        this.f18340k = uri;
        this.f18339j = t0Var;
        this.f18342m = arrayList;
    }

    @Override // com.google.android.exoplayer2.offline.a
    public final Object a(List list) {
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey());
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f18342m.size()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f18097a != i2) {
                long jC = c(i2);
                if (jC != -9223372036854775807L) {
                    j3 += jC;
                }
            } else {
                h hVarB = b(i2);
                List list2 = hVarB.f18360c;
                StreamKey streamKey = (StreamKey) linkedList.poll();
                int i3 = streamKey.f18097a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = streamKey.b;
                    a aVar = (a) list2.get(i4);
                    List list3 = aVar.f18324c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((m) list3.get(streamKey.f18098c));
                        streamKey = (StreamKey) linkedList.poll();
                        if (streamKey.f18097a != i3) {
                            break;
                        }
                    } while (streamKey.b == i4);
                    j2 = j3;
                    arrayList2.add(new a(aVar.f18323a, aVar.b, arrayList3, aVar.f18325d, aVar.f18326e, aVar.f18327f));
                    if (streamKey.f18097a != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(streamKey);
                arrayList.add(new h(hVarB.f18359a, hVarB.b - j2, arrayList2, hVarB.f18361d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        return new c(this.f18331a, j5 != -9223372036854775807L ? j5 - j4 : -9223372036854775807L, this.f18332c, this.f18333d, this.f18334e, this.f18335f, this.f18336g, this.f18337h, this.f18341l, this.f18338i, this.f18339j, this.f18340k, arrayList);
    }

    public final h b(int i2) {
        return (h) this.f18342m.get(i2);
    }

    public final long c(int i2) {
        long j2;
        long j3;
        List list = this.f18342m;
        if (i2 == list.size() - 1) {
            j2 = this.b;
            if (j2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j3 = ((h) list.get(i2)).b;
        } else {
            j2 = ((h) list.get(i2 + 1)).b;
            j3 = ((h) list.get(i2)).b;
        }
        return j2 - j3;
    }

    public final long d(int i2) {
        return x.D(c(i2));
    }
}
