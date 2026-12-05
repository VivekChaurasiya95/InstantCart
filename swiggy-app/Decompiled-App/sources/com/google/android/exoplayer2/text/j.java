package com.google.android.exoplayer2.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.x;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.google.android.exoplayer2.e implements Handler.Callback {
    public long A;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f19108m;
    public final b0 n;
    public final h o;
    public final in.swiggy.android.widget.compact.item.compose.factory.j p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public o0 u;
    public g v;
    public i w;
    public c x;
    public c y;
    public int z;

    public j(b0 b0Var, Looper looper) {
        Handler handler;
        super(3);
        this.n = b0Var;
        if (looper == null) {
            handler = null;
        } else {
            int i2 = x.f19759a;
            handler = new Handler(looper, this);
        }
        this.f19108m = handler;
        this.o = h.f19106a;
        this.p = new in.swiggy.android.widget.compact.item.compose.factory.j((char) 0, 6);
        this.A = -9223372036854775807L;
    }

    public final void A(SubtitleDecoderException subtitleDecoderException) {
        g aVar;
        String strValueOf = String.valueOf(this.u);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 39);
        sb.append("Subtitle decoding failed. streamFormat=");
        sb.append(strValueOf);
        com.google.android.exoplayer2.util.b.d("TextRenderer", sb.toString(), subtitleDecoderException);
        List list = Collections.EMPTY_LIST;
        byte b = 0;
        Handler handler = this.f19108m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            e0 e0Var = this.n.f17084a;
            e0Var.e0 = list;
            e0Var.f17199l.f(27, new androidx.camera.core.b0(list, 18));
        }
        B();
        g gVar = this.v;
        gVar.getClass();
        gVar.release();
        this.v = null;
        this.t = 0;
        this.s = true;
        o0 o0Var = this.u;
        o0Var.getClass();
        this.o.getClass();
        String str = o0Var.f18089l;
        int i2 = o0Var.D;
        List list2 = o0Var.n;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (!str.equals("application/dvbsubs")) {
                        b = -1;
                    }
                    break;
                case -1248334819:
                    b = !str.equals("application/pgs") ? (byte) -1 : (byte) 1;
                    break;
                case -1026075066:
                    b = !str.equals("application/x-mp4-vtt") ? (byte) -1 : (byte) 2;
                    break;
                case -1004728940:
                    b = !str.equals("text/vtt") ? (byte) -1 : (byte) 3;
                    break;
                case 691401887:
                    b = !str.equals("application/x-quicktime-tx3g") ? (byte) -1 : (byte) 4;
                    break;
                case 822864842:
                    b = !str.equals("text/x-ssa") ? (byte) -1 : (byte) 5;
                    break;
                case 930165504:
                    b = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 6;
                    break;
                case 1201784583:
                    b = !str.equals("text/x-exoplayer-cues") ? (byte) -1 : (byte) 7;
                    break;
                case 1566015601:
                    b = !str.equals("application/cea-608") ? (byte) -1 : (byte) 8;
                    break;
                case 1566016562:
                    b = !str.equals("application/cea-708") ? (byte) -1 : (byte) 9;
                    break;
                case 1668750253:
                    b = !str.equals("application/x-subrip") ? (byte) -1 : (byte) 10;
                    break;
                case 1693976202:
                    b = !str.equals("application/ttml+xml") ? (byte) -1 : (byte) 11;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    aVar = new com.google.android.exoplayer2.text.dvb.a(list2);
                    break;
                case 1:
                    aVar = new com.google.android.exoplayer2.text.pgs.b();
                    break;
                case 2:
                    aVar = new com.google.android.exoplayer2.text.dvb.a();
                    break;
                case 3:
                    aVar = new com.google.android.exoplayer2.text.webvtt.i();
                    break;
                case 4:
                    aVar = new com.google.android.exoplayer2.text.tx3g.a(list2);
                    break;
                case 5:
                    aVar = new com.google.android.exoplayer2.text.ssa.a(list2);
                    break;
                case 6:
                case 8:
                    aVar = new com.google.android.exoplayer2.text.cea.c(str, i2);
                    break;
                case 7:
                    aVar = new d();
                    break;
                case 9:
                    aVar = new com.google.android.exoplayer2.text.cea.f(i2, list2);
                    break;
                case 10:
                    aVar = new com.google.android.exoplayer2.text.subrip.a();
                    break;
                case 11:
                    aVar = new com.google.android.exoplayer2.text.ttml.d();
                    break;
            }
            this.v = aVar;
            return;
        }
        String strValueOf2 = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf2) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final void B() {
        this.w = null;
        this.z = -1;
        c cVar = this.x;
        if (cVar != null) {
            cVar.e();
            this.x = null;
        }
        c cVar2 = this.y;
        if (cVar2 != null) {
            cVar2.e();
            this.y = null;
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final String h() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            kotlinx.io.a.z();
            return false;
        }
        List list = (List) message.obj;
        e0 e0Var = this.n.f17084a;
        e0Var.e0 = list;
        e0Var.f17199l.f(27, new androidx.camera.core.b0(list, 18));
        return true;
    }

    @Override // com.google.android.exoplayer2.e
    public final boolean j() {
        return this.r;
    }

    @Override // com.google.android.exoplayer2.e
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e
    public final void l() {
        this.u = null;
        this.A = -9223372036854775807L;
        List list = Collections.EMPTY_LIST;
        Handler handler = this.f19108m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            e0 e0Var = this.n.f17084a;
            e0Var.e0 = list;
            e0Var.f17199l.f(27, new androidx.camera.core.b0(list, 18));
        }
        B();
        g gVar = this.v;
        gVar.getClass();
        gVar.release();
        this.v = null;
        this.t = 0;
    }

    @Override // com.google.android.exoplayer2.e
    public final void n(long j2, boolean z) {
        g aVar;
        List list = Collections.EMPTY_LIST;
        byte b = 0;
        Handler handler = this.f19108m;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            e0 e0Var = this.n.f17084a;
            e0Var.e0 = list;
            e0Var.f17199l.f(27, new androidx.camera.core.b0(list, 18));
        }
        this.q = false;
        this.r = false;
        this.A = -9223372036854775807L;
        if (this.t == 0) {
            B();
            g gVar = this.v;
            gVar.getClass();
            gVar.flush();
            return;
        }
        B();
        g gVar2 = this.v;
        gVar2.getClass();
        gVar2.release();
        this.v = null;
        this.t = 0;
        this.s = true;
        o0 o0Var = this.u;
        o0Var.getClass();
        this.o.getClass();
        String str = o0Var.f18089l;
        int i2 = o0Var.D;
        List list2 = o0Var.n;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (!str.equals("application/dvbsubs")) {
                        b = -1;
                    }
                    break;
                case -1248334819:
                    b = !str.equals("application/pgs") ? (byte) -1 : (byte) 1;
                    break;
                case -1026075066:
                    b = !str.equals("application/x-mp4-vtt") ? (byte) -1 : (byte) 2;
                    break;
                case -1004728940:
                    b = !str.equals("text/vtt") ? (byte) -1 : (byte) 3;
                    break;
                case 691401887:
                    b = !str.equals("application/x-quicktime-tx3g") ? (byte) -1 : (byte) 4;
                    break;
                case 822864842:
                    b = !str.equals("text/x-ssa") ? (byte) -1 : (byte) 5;
                    break;
                case 930165504:
                    b = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 6;
                    break;
                case 1201784583:
                    b = !str.equals("text/x-exoplayer-cues") ? (byte) -1 : (byte) 7;
                    break;
                case 1566015601:
                    b = !str.equals("application/cea-608") ? (byte) -1 : (byte) 8;
                    break;
                case 1566016562:
                    b = !str.equals("application/cea-708") ? (byte) -1 : (byte) 9;
                    break;
                case 1668750253:
                    b = !str.equals("application/x-subrip") ? (byte) -1 : (byte) 10;
                    break;
                case 1693976202:
                    b = !str.equals("application/ttml+xml") ? (byte) -1 : (byte) 11;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    aVar = new com.google.android.exoplayer2.text.dvb.a(list2);
                    break;
                case 1:
                    aVar = new com.google.android.exoplayer2.text.pgs.b();
                    break;
                case 2:
                    aVar = new com.google.android.exoplayer2.text.dvb.a();
                    break;
                case 3:
                    aVar = new com.google.android.exoplayer2.text.webvtt.i();
                    break;
                case 4:
                    aVar = new com.google.android.exoplayer2.text.tx3g.a(list2);
                    break;
                case 5:
                    aVar = new com.google.android.exoplayer2.text.ssa.a(list2);
                    break;
                case 6:
                case 8:
                    aVar = new com.google.android.exoplayer2.text.cea.c(str, i2);
                    break;
                case 7:
                    aVar = new d();
                    break;
                case 9:
                    aVar = new com.google.android.exoplayer2.text.cea.f(i2, list2);
                    break;
                case 10:
                    aVar = new com.google.android.exoplayer2.text.subrip.a();
                    break;
                case 11:
                    aVar = new com.google.android.exoplayer2.text.ttml.d();
                    break;
            }
            this.v = aVar;
            return;
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    @Override // com.google.android.exoplayer2.e
    public final void r(o0[] o0VarArr, long j2, long j3) {
        g aVar;
        g bVar;
        byte b = 0;
        o0 o0Var = o0VarArr[0];
        this.u = o0Var;
        if (this.v != null) {
            this.t = 1;
            return;
        }
        this.s = true;
        o0Var.getClass();
        this.o.getClass();
        String str = o0Var.f18089l;
        int i2 = o0Var.D;
        List list = o0Var.n;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (!str.equals("application/dvbsubs")) {
                        b = -1;
                    }
                    break;
                case -1248334819:
                    b = !str.equals("application/pgs") ? (byte) -1 : (byte) 1;
                    break;
                case -1026075066:
                    b = !str.equals("application/x-mp4-vtt") ? (byte) -1 : (byte) 2;
                    break;
                case -1004728940:
                    b = !str.equals("text/vtt") ? (byte) -1 : (byte) 3;
                    break;
                case 691401887:
                    b = !str.equals("application/x-quicktime-tx3g") ? (byte) -1 : (byte) 4;
                    break;
                case 822864842:
                    b = !str.equals("text/x-ssa") ? (byte) -1 : (byte) 5;
                    break;
                case 930165504:
                    b = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 6;
                    break;
                case 1201784583:
                    b = !str.equals("text/x-exoplayer-cues") ? (byte) -1 : (byte) 7;
                    break;
                case 1566015601:
                    b = !str.equals("application/cea-608") ? (byte) -1 : (byte) 8;
                    break;
                case 1566016562:
                    b = !str.equals("application/cea-708") ? (byte) -1 : (byte) 9;
                    break;
                case 1668750253:
                    b = !str.equals("application/x-subrip") ? (byte) -1 : (byte) 10;
                    break;
                case 1693976202:
                    b = !str.equals("application/ttml+xml") ? (byte) -1 : (byte) 11;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    aVar = new com.google.android.exoplayer2.text.dvb.a(list);
                    bVar = aVar;
                    this.v = bVar;
                    return;
                case 1:
                    bVar = new com.google.android.exoplayer2.text.pgs.b();
                    this.v = bVar;
                    return;
                case 2:
                    bVar = new com.google.android.exoplayer2.text.dvb.a();
                    this.v = bVar;
                    return;
                case 3:
                    bVar = new com.google.android.exoplayer2.text.webvtt.i();
                    this.v = bVar;
                    return;
                case 4:
                    aVar = new com.google.android.exoplayer2.text.tx3g.a(list);
                    bVar = aVar;
                    this.v = bVar;
                    return;
                case 5:
                    aVar = new com.google.android.exoplayer2.text.ssa.a(list);
                    bVar = aVar;
                    this.v = bVar;
                    return;
                case 6:
                case 8:
                    bVar = new com.google.android.exoplayer2.text.cea.c(str, i2);
                    this.v = bVar;
                    return;
                case 7:
                    bVar = new d();
                    this.v = bVar;
                    return;
                case 9:
                    aVar = new com.google.android.exoplayer2.text.cea.f(i2, list);
                    bVar = aVar;
                    this.v = bVar;
                    return;
                case 10:
                    bVar = new com.google.android.exoplayer2.text.subrip.a();
                    this.v = bVar;
                    return;
                case 11:
                    bVar = new com.google.android.exoplayer2.text.ttml.d();
                    this.v = bVar;
                    return;
            }
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    @Override // com.google.android.exoplayer2.e
    public final void t(long j2, long j3) {
        boolean z;
        g aVar;
        g bVar;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = this.p;
        if (this.f17187k) {
            long j4 = this.A;
            if (j4 != -9223372036854775807L && j2 >= j4) {
                B();
                this.r = true;
            }
        }
        if (this.r) {
            return;
        }
        if (this.y == null) {
            g gVar = this.v;
            gVar.getClass();
            gVar.a(j2);
            try {
                g gVar2 = this.v;
                gVar2.getClass();
                this.y = (c) gVar2.b();
            } catch (SubtitleDecoderException e2) {
                A(e2);
                return;
            }
        }
        if (this.f17182f != 2) {
            return;
        }
        if (this.x != null) {
            long jZ = z();
            z = false;
            while (jZ <= j2) {
                this.z++;
                jZ = z();
                z = true;
            }
        } else {
            z = false;
        }
        c cVar = this.y;
        if (cVar != null) {
            if (cVar.c(4)) {
                if (!z && z() == Long.MAX_VALUE) {
                    if (this.t == 2) {
                        B();
                        g gVar3 = this.v;
                        gVar3.getClass();
                        gVar3.release();
                        this.v = null;
                        this.t = 0;
                        this.s = true;
                        o0 o0Var = this.u;
                        o0Var.getClass();
                        this.o.getClass();
                        String str = o0Var.f18089l;
                        int i2 = o0Var.D;
                        List list = o0Var.n;
                        if (str != null) {
                            switch (str) {
                                case "application/dvbsubs":
                                    aVar = new com.google.android.exoplayer2.text.dvb.a(list);
                                    bVar = aVar;
                                    this.v = bVar;
                                    break;
                                case "application/pgs":
                                    bVar = new com.google.android.exoplayer2.text.pgs.b();
                                    this.v = bVar;
                                    break;
                                case "application/x-mp4-vtt":
                                    bVar = new com.google.android.exoplayer2.text.dvb.a();
                                    this.v = bVar;
                                    break;
                                case "text/vtt":
                                    bVar = new com.google.android.exoplayer2.text.webvtt.i();
                                    this.v = bVar;
                                    break;
                                case "application/x-quicktime-tx3g":
                                    aVar = new com.google.android.exoplayer2.text.tx3g.a(list);
                                    bVar = aVar;
                                    this.v = bVar;
                                    break;
                                case "text/x-ssa":
                                    aVar = new com.google.android.exoplayer2.text.ssa.a(list);
                                    bVar = aVar;
                                    this.v = bVar;
                                    break;
                                case "application/x-mp4-cea-608":
                                case "application/cea-608":
                                    bVar = new com.google.android.exoplayer2.text.cea.c(str, i2);
                                    this.v = bVar;
                                    break;
                                case "text/x-exoplayer-cues":
                                    bVar = new d();
                                    this.v = bVar;
                                    break;
                                case "application/cea-708":
                                    aVar = new com.google.android.exoplayer2.text.cea.f(i2, list);
                                    bVar = aVar;
                                    this.v = bVar;
                                    break;
                                case "application/x-subrip":
                                    bVar = new com.google.android.exoplayer2.text.subrip.a();
                                    this.v = bVar;
                                    break;
                                case "application/ttml+xml":
                                    bVar = new com.google.android.exoplayer2.text.ttml.d();
                                    this.v = bVar;
                                    break;
                            }
                        }
                        String strValueOf = String.valueOf(str);
                        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
                    }
                    B();
                    this.r = true;
                }
            } else if (cVar.f17161c <= j2) {
                c cVar2 = this.x;
                if (cVar2 != null) {
                    cVar2.e();
                }
                this.z = cVar.g(j2);
                this.x = cVar;
                this.y = null;
                z = true;
            }
        }
        if (z) {
            this.x.getClass();
            List listK = this.x.k(j2);
            Handler handler = this.f19108m;
            if (handler != null) {
                handler.obtainMessage(0, listK).sendToTarget();
            } else {
                e0 e0Var = this.n.f17084a;
                e0Var.e0 = listK;
                e0Var.f17199l.f(27, new androidx.camera.core.b0(listK, 18));
            }
        }
        if (this.t == 2) {
            return;
        }
        while (!this.q) {
            try {
                i iVar = this.w;
                if (iVar == null) {
                    g gVar4 = this.v;
                    gVar4.getClass();
                    iVar = (i) gVar4.c();
                    if (iVar == null) {
                        return;
                    } else {
                        this.w = iVar;
                    }
                }
                if (this.t == 1) {
                    iVar.b = 4;
                    g gVar5 = this.v;
                    gVar5.getClass();
                    gVar5.d(iVar);
                    this.w = null;
                    this.t = 2;
                    return;
                }
                int iS = s(jVar, iVar, 0);
                if (iS == -4) {
                    if (iVar.c(4)) {
                        this.q = true;
                        this.s = false;
                    } else {
                        o0 o0Var2 = (o0) jVar.f69688c;
                        if (o0Var2 == null) {
                            return;
                        }
                        iVar.f19107i = o0Var2.p;
                        iVar.i();
                        this.s &= !iVar.c(1);
                    }
                    if (!this.s) {
                        g gVar6 = this.v;
                        gVar6.getClass();
                        gVar6.d(iVar);
                        this.w = null;
                    }
                } else if (iS == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e3) {
                A(e3);
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final int x(o0 o0Var) {
        this.o.getClass();
        String str = o0Var.f18089l;
        if ("text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str)) {
            return com.google.android.exoplayer2.e.e(o0Var.E == 0 ? 4 : 2, 0, 0);
        }
        return m.k(o0Var.f18089l) ? com.google.android.exoplayer2.e.e(1, 0, 0) : com.google.android.exoplayer2.e.e(0, 0, 0);
    }

    public final long z() {
        if (this.z == -1) {
            return Long.MAX_VALUE;
        }
        this.x.getClass();
        if (this.z >= this.x.w()) {
            return Long.MAX_VALUE;
        }
        return this.x.o(this.z);
    }
}
