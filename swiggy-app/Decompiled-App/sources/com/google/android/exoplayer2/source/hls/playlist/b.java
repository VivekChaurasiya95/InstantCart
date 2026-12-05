package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.o0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.s1;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f18496a;
    public final h0 b = new h0("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f18497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f18498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IOException f18504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f18505k;

    public b(c cVar, Uri uri) {
        this.f18505k = cVar;
        this.f18496a = uri;
        this.f18497c = ((com.google.android.exoplayer2.upstream.i) cVar.f18506a.f18442a).createDataSource();
    }

    public static boolean a(b bVar, long j2) {
        bVar.f18502h = SystemClock.elapsedRealtime() + j2;
        Uri uri = bVar.f18496a;
        c cVar = bVar.f18505k;
        if (!uri.equals(cVar.f18515k)) {
            return false;
        }
        List list = cVar.f18514j.f18556e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar2 = (b) cVar.f18508d.get(((l) list.get(i2)).f18550a);
            bVar2.getClass();
            if (jElapsedRealtime > bVar2.f18502h) {
                Uri uri2 = bVar2.f18496a;
                cVar.f18515k = uri2;
                bVar2.c(cVar.b(uri2));
                return false;
            }
        }
        return true;
    }

    public final void b(Uri uri) {
        c cVar = this.f18505k;
        k0 k0Var = new k0(this.f18497c, uri, 4, cVar.b.t(cVar.f18514j, this.f18498d));
        w wVar = cVar.f18507c;
        int i2 = k0Var.f19593c;
        this.b.f(k0Var, this, wVar.c(i2));
        cVar.f18510f.p(new u(k0Var.b), i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void c(Uri uri) {
        this.f18502h = 0L;
        if (this.f18503i) {
            return;
        }
        h0 h0Var = this.b;
        if (h0Var.d() || h0Var.c()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.f18501g;
        if (jElapsedRealtime >= j2) {
            b(uri);
        } else {
            this.f18503i = true;
            this.f18505k.f18512h.postDelayed(new androidx.work.impl.utils.c(14, this, uri), j2 - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0263  */
    /* JADX WARN: Code duplicated, block: B:114:0x0270  */
    /* JADX WARN: Code duplicated, block: B:116:0x027c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0297  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x011a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Code duplicated, block: B:67:0x0144  */
    /* JADX WARN: Code duplicated, block: B:72:0x019f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ca A[LOOP:0: B:79:0x01c4->B:81:0x01ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x0205  */
    /* JADX WARN: Code duplicated, block: B:91:0x020c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0224 A[LOOP:1: B:94:0x021e->B:96:0x0224, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0236  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(j jVar) {
        boolean z;
        long j2;
        ImmutableList immutableList;
        long j3;
        boolean z2;
        j jVar2;
        long j4;
        long j5;
        ImmutableList immutableList2;
        int size;
        int i2;
        g gVar;
        long j6;
        long j7;
        long j8;
        j jVar3;
        int i3;
        int i4;
        ImmutableList immutableList3;
        g gVar2;
        int i5;
        j jVar4;
        IOException iOException;
        Uri uriBuild;
        long size2;
        j jVar5;
        IOException hlsPlaylistTracker$PlaylistStuckException;
        boolean z3;
        androidx.compose.foundation.gestures.k0 k0Var;
        Iterator it;
        j jVar6;
        j jVar7;
        i iVar;
        Uri.Builder builderBuildUpon;
        j jVar8;
        i iVar2;
        String str;
        j jVar9;
        ImmutableList immutableList4;
        int size3;
        long j9;
        Iterator it2;
        int size4;
        int size5;
        int size6;
        j jVar10 = this.f18498d;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f18499e = jElapsedRealtime;
        c cVar = this.f18505k;
        CopyOnWriteArrayList copyOnWriteArrayList = cVar.f18509e;
        if (jVar10 != null) {
            long j10 = jVar.f18545k;
            long j11 = jVar10.f18545k;
            z = j10 > j11 || (j10 >= j11 && ((size4 = jVar.r.size() - jVar10.r.size()) == 0 ? (size5 = jVar.s.size()) > (size6 = jVar10.s.size()) || (size5 == size6 && jVar.o && !jVar10.o) : size4 > 0));
            j2 = jVar.f18545k;
            immutableList = jVar.r;
            j3 = 0;
            if (z) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                z2 = true;
                if (jVar.p) {
                    j7 = jVar.f18542h;
                } else {
                    jVar2 = cVar.f18516l;
                    if (jVar2 != null) {
                        j4 = jVar2.f18542h;
                    } else {
                        j4 = 0;
                    }
                    if (jVar10 == null) {
                        long j12 = jVar10.f18542h;
                        j5 = jVar10.f18545k;
                        immutableList2 = jVar10.r;
                        size = immutableList2.size();
                        i2 = (int) (j2 - j5);
                        if (i2 < immutableList2.size()) {
                            gVar = (g) immutableList2.get(i2);
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            j6 = gVar.f18527e;
                        } else {
                            if (size == j2 - j5) {
                                j6 = jVar10.u;
                            }
                            if (jVar.f18543i) {
                                i5 = jVar.f18544j;
                            } else {
                                jVar3 = cVar.f18516l;
                                if (jVar3 != null) {
                                    i3 = jVar3.f18544j;
                                } else {
                                    i3 = 0;
                                }
                                if (jVar10 == null) {
                                    i4 = (int) (j2 - jVar10.f18545k);
                                    immutableList3 = jVar10.r;
                                    if (i4 < immutableList3.size()) {
                                        gVar2 = (g) immutableList3.get(i4);
                                    } else {
                                        gVar2 = null;
                                    }
                                    if (gVar2 != null) {
                                        i3 = (jVar10.f18544j + gVar2.f18526d) - ((g) immutableList.get(0)).f18526d;
                                    }
                                }
                                i5 = i3;
                            }
                            iOException = null;
                            jVar4 = new j(jVar.f18538d, jVar.f18565a, jVar.b, jVar.f18539e, jVar.f18541g, j8, true, i5, jVar.f18545k, jVar.f18546l, jVar.f18547m, jVar.n, jVar.f18566c, jVar.o, jVar.p, jVar.q, immutableList, jVar.s, jVar.v, jVar.t);
                        }
                        j7 = j12 + j6;
                    }
                    j8 = j4;
                    if (jVar.f18543i) {
                        i5 = jVar.f18544j;
                    } else {
                        jVar3 = cVar.f18516l;
                        if (jVar3 != null) {
                            i3 = jVar3.f18544j;
                        } else {
                            i3 = 0;
                        }
                        if (jVar10 == null) {
                            i4 = (int) (j2 - jVar10.f18545k);
                            immutableList3 = jVar10.r;
                            if (i4 < immutableList3.size()) {
                                gVar2 = (g) immutableList3.get(i4);
                            } else {
                                gVar2 = null;
                            }
                            if (gVar2 != null) {
                                i3 = (jVar10.f18544j + gVar2.f18526d) - ((g) immutableList.get(0)).f18526d;
                            }
                        }
                        i5 = i3;
                    }
                    iOException = null;
                    jVar4 = new j(jVar.f18538d, jVar.f18565a, jVar.b, jVar.f18539e, jVar.f18541g, j8, true, i5, jVar.f18545k, jVar.f18546l, jVar.f18547m, jVar.n, jVar.f18566c, jVar.o, jVar.p, jVar.q, immutableList, jVar.s, jVar.v, jVar.t);
                }
                j8 = j7;
                if (jVar.f18543i) {
                    i5 = jVar.f18544j;
                } else {
                    jVar3 = cVar.f18516l;
                    if (jVar3 != null) {
                        i3 = jVar3.f18544j;
                    } else {
                        i3 = 0;
                    }
                    if (jVar10 == null) {
                        i4 = (int) (j2 - jVar10.f18545k);
                        immutableList3 = jVar10.r;
                        if (i4 < immutableList3.size()) {
                            gVar2 = (g) immutableList3.get(i4);
                        } else {
                            gVar2 = null;
                        }
                        if (gVar2 != null) {
                            i3 = (jVar10.f18544j + gVar2.f18526d) - ((g) immutableList.get(0)).f18526d;
                        }
                    }
                    i5 = i3;
                }
                iOException = null;
                jVar4 = new j(jVar.f18538d, jVar.f18565a, jVar.b, jVar.f18539e, jVar.f18541g, j8, true, i5, jVar.f18545k, jVar.f18546l, jVar.f18547m, jVar.n, jVar.f18566c, jVar.o, jVar.p, jVar.q, immutableList, jVar.s, jVar.v, jVar.t);
            } else {
                if (jVar.o) {
                    z2 = true;
                    jVar4 = jVar10;
                } else if (jVar10.o) {
                    jVar4 = jVar10;
                    copyOnWriteArrayList = copyOnWriteArrayList;
                    iOException = null;
                    z2 = true;
                } else {
                    z2 = true;
                    jVar4 = new j(jVar10.f18538d, jVar10.f18565a, jVar10.b, jVar10.f18539e, jVar10.f18541g, jVar10.f18542h, jVar10.f18543i, jVar10.f18544j, jVar10.f18545k, jVar10.f18546l, jVar10.f18547m, jVar10.n, jVar10.f18566c, true, jVar10.p, jVar10.q, jVar10.r, jVar10.s, jVar10.v, jVar10.t);
                }
                iOException = null;
            }
            this.f18498d = jVar4;
            uriBuild = this.f18496a;
            if (jVar4 != jVar10) {
                this.f18504j = iOException;
                this.f18500f = jElapsedRealtime;
                if (uriBuild.equals(cVar.f18515k)) {
                    if (cVar.f18516l == null) {
                        cVar.f18517m = !jVar4.o;
                        cVar.n = jVar4.f18542h;
                    }
                    cVar.f18516l = jVar4;
                    cVar.f18513i.w(jVar4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((q) it2.next()).f();
                }
            } else if (!jVar4.o) {
                size2 = jVar.f18545k + ((long) jVar.r.size());
                jVar5 = this.f18498d;
                if (size2 < jVar5.f18545k) {
                    hlsPlaylistTracker$PlaylistStuckException = new HlsPlaylistTracker$PlaylistResetException();
                    z3 = z2;
                } else {
                    if (jElapsedRealtime - this.f18500f > x.O(jVar5.f18547m) * 3.5d) {
                        hlsPlaylistTracker$PlaylistStuckException = new HlsPlaylistTracker$PlaylistStuckException();
                    } else {
                        hlsPlaylistTracker$PlaylistStuckException = iOException;
                    }
                    z3 = false;
                }
                if (hlsPlaylistTracker$PlaylistStuckException != null) {
                    this.f18504j = hlsPlaylistTracker$PlaylistStuckException;
                    k0Var = new androidx.compose.foundation.gestures.k0(hlsPlaylistTracker$PlaylistStuckException, z2 ? 1 : 0, 7);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((q) it.next()).a(uriBuild, k0Var, z3);
                    }
                }
            }
            jVar6 = this.f18498d;
            if (!jVar6.v.f18537e) {
                j9 = jVar6.f18547m;
                if (jVar6 == jVar10) {
                    j9 /= 2;
                }
                j3 = j9;
            }
            this.f18501g = x.O(j3) + jElapsedRealtime;
            if (this.f18498d.n == -9223372036854775807L || uriBuild.equals(cVar.f18515k)) {
                jVar7 = this.f18498d;
                if (jVar7.o) {
                }
                iVar = jVar7.v;
                if (iVar.f18534a == -9223372036854775807L || iVar.f18537e) {
                    builderBuildUpon = uriBuild.buildUpon();
                    jVar8 = this.f18498d;
                    if (jVar8.v.f18537e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(jVar8.f18545k + ((long) jVar8.r.size())));
                        jVar9 = this.f18498d;
                        if (jVar9.n != -9223372036854775807L) {
                            immutableList4 = jVar9.s;
                            size3 = immutableList4.size();
                            if (!immutableList4.isEmpty() && ((e) s1.d(immutableList4)).f18519m) {
                                size3--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                        }
                    }
                    iVar2 = this.f18498d.v;
                    if (iVar2.f18534a != -9223372036854775807L) {
                        if (iVar2.b) {
                            str = "v2";
                        } else {
                            str = "YES";
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                    }
                    uriBuild = builderBuildUpon.build();
                }
                c(uriBuild);
            }
            return;
        }
        jVar.getClass();
        j2 = jVar.f18545k;
        immutableList = jVar.r;
        j3 = 0;
        if (z) {
            if (jVar.o) {
                z2 = true;
                jVar4 = jVar10;
            } else if (jVar10.o) {
                jVar4 = jVar10;
                copyOnWriteArrayList = copyOnWriteArrayList;
                iOException = null;
                z2 = true;
            } else {
                z2 = true;
                jVar4 = new j(jVar10.f18538d, jVar10.f18565a, jVar10.b, jVar10.f18539e, jVar10.f18541g, jVar10.f18542h, jVar10.f18543i, jVar10.f18544j, jVar10.f18545k, jVar10.f18546l, jVar10.f18547m, jVar10.n, jVar10.f18566c, true, jVar10.p, jVar10.q, jVar10.r, jVar10.s, jVar10.v, jVar10.t);
            }
            iOException = null;
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList;
            z2 = true;
            if (jVar.p) {
                j7 = jVar.f18542h;
            } else {
                jVar2 = cVar.f18516l;
                if (jVar2 != null) {
                    j4 = jVar2.f18542h;
                } else {
                    j4 = 0;
                }
                if (jVar10 == null) {
                    long j13 = jVar10.f18542h;
                    j5 = jVar10.f18545k;
                    immutableList2 = jVar10.r;
                    size = immutableList2.size();
                    i2 = (int) (j2 - j5);
                    if (i2 < immutableList2.size()) {
                        gVar = (g) immutableList2.get(i2);
                    } else {
                        gVar = null;
                    }
                    if (gVar != null) {
                        j6 = gVar.f18527e;
                    } else {
                        if (size == j2 - j5) {
                            j6 = jVar10.u;
                        }
                        if (jVar.f18543i) {
                            i5 = jVar.f18544j;
                        } else {
                            jVar3 = cVar.f18516l;
                            if (jVar3 != null) {
                                i3 = jVar3.f18544j;
                            } else {
                                i3 = 0;
                            }
                            if (jVar10 == null) {
                                i4 = (int) (j2 - jVar10.f18545k);
                                immutableList3 = jVar10.r;
                                if (i4 < immutableList3.size()) {
                                    gVar2 = (g) immutableList3.get(i4);
                                } else {
                                    gVar2 = null;
                                }
                                if (gVar2 != null) {
                                    i3 = (jVar10.f18544j + gVar2.f18526d) - ((g) immutableList.get(0)).f18526d;
                                }
                            }
                            i5 = i3;
                        }
                        iOException = null;
                        jVar4 = new j(jVar.f18538d, jVar.f18565a, jVar.b, jVar.f18539e, jVar.f18541g, j8, true, i5, jVar.f18545k, jVar.f18546l, jVar.f18547m, jVar.n, jVar.f18566c, jVar.o, jVar.p, jVar.q, immutableList, jVar.s, jVar.v, jVar.t);
                    }
                    j7 = j13 + j6;
                }
                j8 = j4;
                if (jVar.f18543i) {
                    i5 = jVar.f18544j;
                } else {
                    jVar3 = cVar.f18516l;
                    if (jVar3 != null) {
                        i3 = jVar3.f18544j;
                    } else {
                        i3 = 0;
                    }
                    if (jVar10 == null) {
                        i4 = (int) (j2 - jVar10.f18545k);
                        immutableList3 = jVar10.r;
                        if (i4 < immutableList3.size()) {
                            gVar2 = (g) immutableList3.get(i4);
                        } else {
                            gVar2 = null;
                        }
                        if (gVar2 != null) {
                            i3 = (jVar10.f18544j + gVar2.f18526d) - ((g) immutableList.get(0)).f18526d;
                        }
                    }
                    i5 = i3;
                }
                iOException = null;
                jVar4 = new j(jVar.f18538d, jVar.f18565a, jVar.b, jVar.f18539e, jVar.f18541g, j8, true, i5, jVar.f18545k, jVar.f18546l, jVar.f18547m, jVar.n, jVar.f18566c, jVar.o, jVar.p, jVar.q, immutableList, jVar.s, jVar.v, jVar.t);
            }
            j8 = j7;
            if (jVar.f18543i) {
                i5 = jVar.f18544j;
            } else {
                jVar3 = cVar.f18516l;
                if (jVar3 != null) {
                    i3 = jVar3.f18544j;
                } else {
                    i3 = 0;
                }
                if (jVar10 == null) {
                    i4 = (int) (j2 - jVar10.f18545k);
                    immutableList3 = jVar10.r;
                    if (i4 < immutableList3.size()) {
                        gVar2 = (g) immutableList3.get(i4);
                    } else {
                        gVar2 = null;
                    }
                    if (gVar2 != null) {
                        i3 = (jVar10.f18544j + gVar2.f18526d) - ((g) immutableList.get(0)).f18526d;
                    }
                }
                i5 = i3;
            }
            iOException = null;
            jVar4 = new j(jVar.f18538d, jVar.f18565a, jVar.b, jVar.f18539e, jVar.f18541g, j8, true, i5, jVar.f18545k, jVar.f18546l, jVar.f18547m, jVar.n, jVar.f18566c, jVar.o, jVar.p, jVar.q, immutableList, jVar.s, jVar.v, jVar.t);
        }
        this.f18498d = jVar4;
        uriBuild = this.f18496a;
        if (jVar4 != jVar10) {
            this.f18504j = iOException;
            this.f18500f = jElapsedRealtime;
            if (uriBuild.equals(cVar.f18515k)) {
                if (cVar.f18516l == null) {
                    cVar.f18517m = !jVar4.o;
                    cVar.n = jVar4.f18542h;
                }
                cVar.f18516l = jVar4;
                cVar.f18513i.w(jVar4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((q) it2.next()).f();
            }
        } else if (!jVar4.o) {
            size2 = jVar.f18545k + ((long) jVar.r.size());
            jVar5 = this.f18498d;
            if (size2 < jVar5.f18545k) {
                hlsPlaylistTracker$PlaylistStuckException = new HlsPlaylistTracker$PlaylistResetException();
                z3 = z2;
            } else {
                if (jElapsedRealtime - this.f18500f > x.O(jVar5.f18547m) * 3.5d) {
                    hlsPlaylistTracker$PlaylistStuckException = new HlsPlaylistTracker$PlaylistStuckException();
                } else {
                    hlsPlaylistTracker$PlaylistStuckException = iOException;
                }
                z3 = false;
            }
            if (hlsPlaylistTracker$PlaylistStuckException != null) {
                this.f18504j = hlsPlaylistTracker$PlaylistStuckException;
                k0Var = new androidx.compose.foundation.gestures.k0(hlsPlaylistTracker$PlaylistStuckException, z2 ? 1 : 0, 7);
                it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((q) it.next()).a(uriBuild, k0Var, z3);
                }
            }
        }
        jVar6 = this.f18498d;
        if (!jVar6.v.f18537e) {
            j9 = jVar6.f18547m;
            if (jVar6 == jVar10) {
                j9 /= 2;
            }
            j3 = j9;
        }
        this.f18501g = x.O(j3) + jElapsedRealtime;
        if (this.f18498d.n == -9223372036854775807L) {
        }
        jVar7 = this.f18498d;
        if (jVar7.o) {
            iVar = jVar7.v;
            if (iVar.f18534a == -9223372036854775807L) {
                builderBuildUpon = uriBuild.buildUpon();
                jVar8 = this.f18498d;
                if (jVar8.v.f18537e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(jVar8.f18545k + ((long) jVar8.r.size())));
                    jVar9 = this.f18498d;
                    if (jVar9.n != -9223372036854775807L) {
                        immutableList4 = jVar9.s;
                        size3 = immutableList4.size();
                        if (!immutableList4.isEmpty()) {
                            size3--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                    }
                }
                iVar2 = this.f18498d.v;
                if (iVar2.f18534a != -9223372036854775807L) {
                    if (iVar2.b) {
                        str = "v2";
                    } else {
                        str = "YES";
                    }
                    builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                }
                uriBuild = builderBuildUpon.build();
            } else {
                builderBuildUpon = uriBuild.buildUpon();
                jVar8 = this.f18498d;
                if (jVar8.v.f18537e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(jVar8.f18545k + ((long) jVar8.r.size())));
                    jVar9 = this.f18498d;
                    if (jVar9.n != -9223372036854775807L) {
                        immutableList4 = jVar9.s;
                        size3 = immutableList4.size();
                        if (!immutableList4.isEmpty()) {
                            size3--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size3));
                    }
                }
                iVar2 = this.f18498d.v;
                if (iVar2.f18534a != -9223372036854775807L) {
                    if (iVar2.b) {
                        str = "v2";
                    } else {
                        str = "YES";
                    }
                    builderBuildUpon.appendQueryParameter("_HLS_skip", str);
                }
                uriBuild = builderBuildUpon.build();
            }
            c(uriBuild);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void j(f0 f0Var, long j2, long j3, boolean z) {
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        c cVar = this.f18505k;
        cVar.f18507c.getClass();
        cVar.f18510f.h(uVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void m(f0 f0Var, long j2, long j3) {
        k0 k0Var = (k0) f0Var;
        n nVar = (n) k0Var.f19596f;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        if (nVar instanceof j) {
            d((j) nVar);
            this.f18505k.f18510f.j(uVar, 4);
        } else {
            ParserException parserExceptionB = ParserException.b("Loaded playlist has unexpected type.", null);
            this.f18504j = parserExceptionB;
            this.f18505k.f18510f.n(uVar, 4, parserExceptionB, true);
        }
        this.f18505k.f18507c.getClass();
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        int i3 = k0Var.f19593c;
        o0 o0Var = k0Var.f19594d;
        Uri uri = o0Var.f19637c;
        u uVar = new u(uri, o0Var.f19638d, j3);
        boolean z = uri.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof HlsPlaylistParser$DeltaUpdateException;
        com.caverock.androidsvg.n nVar = h0.f19584e;
        Uri uri2 = this.f18496a;
        c cVar = this.f18505k;
        if (z || z2) {
            int i4 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).b : Integer.MAX_VALUE;
            if (z2 || i4 == 400 || i4 == 503) {
                this.f18501g = SystemClock.elapsedRealtime();
                c(uri2);
                com.android.volley.toolbox.d dVar = cVar.f18510f;
                int i5 = x.f19759a;
                dVar.n(uVar, i3, iOException, true);
                return nVar;
            }
        }
        androidx.compose.foundation.gestures.k0 k0Var2 = new androidx.compose.foundation.gestures.k0(iOException, i2, 7);
        Iterator it = cVar.f18509e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((q) it.next()).a(uri2, k0Var2, false);
        }
        w wVar = cVar.f18507c;
        if (z3) {
            wVar.getClass();
            long jD = w.d(k0Var2);
            nVar = jD != -9223372036854775807L ? new com.caverock.androidsvg.n(jD, 0, false) : h0.f19585f;
        }
        boolean zA = nVar.a();
        cVar.f18510f.n(uVar, i3, iOException, !zA);
        if (!zA) {
            wVar.getClass();
        }
        return nVar;
    }
}
