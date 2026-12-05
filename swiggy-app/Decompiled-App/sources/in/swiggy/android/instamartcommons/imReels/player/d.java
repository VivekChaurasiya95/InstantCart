package in.swiggy.android.instamartcommons.imReels.player;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import androidx.camera.camera2.internal.j;
import androidx.camera.core.b0;
import androidx.concurrent.futures.q;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.r;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamartcommons.imReels.fragment.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static final List w = a0.j(25, 50, 75);
    public static float x = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f55197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f55198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.instamartcommons.imReels.adapter.c f55199e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f55201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.instamartcommons.imReels.fragment.d f55202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f55203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.instamartcommons.imReels.fragment.d f55204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function1 f55205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Float f55206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f55207m;
    public in.swiggy.android.instamartcommons.imReels.fragment.a n;
    public final q o;
    public final Set p;
    public final LinkedHashSet q;
    public final LinkedHashSet r;
    public final LinkedHashSet s;
    public final List[] t;
    public final ArrayList u;
    public final int[] v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f55196a = new ArrayList();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f55200f = new Handler(Looper.getMainLooper());

    public d() {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.o = n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(n.d()));
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.p = setNewSetFromMap;
        this.q = new LinkedHashSet();
        this.r = new LinkedHashSet();
        this.s = new LinkedHashSet();
        List[] listArr = new List[2];
        for (int i2 = 0; i2 < 2; i2++) {
            listArr[i2] = new ArrayList();
        }
        this.t = listArr;
        this.u = new ArrayList();
        int[] iArr = new int[2];
        for (int i3 = 0; i3 < 2; i3++) {
            iArr[i3] = -1;
        }
        this.v = iArr;
    }

    public final void a(int i2) {
        for (r1 r1Var : this.t[i2]) {
            try {
                synchronized (r1Var) {
                    try {
                        com.google.android.exoplayer2.util.c.i(r1Var.f18131j);
                        r1Var.f18134m = true;
                        r1Var.b(false);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.t[i2].clear();
    }

    public final com.google.android.exoplayer2.source.a b(String str, String str2) {
        r rVar = this.f55197c;
        if (rVar == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        str2.getClass();
        Uri uri = Uri.parse(str);
        v0 v0Var = uri != null ? new v0(uri, null, null, list, null, immutableListM, null) : null;
        x0 x0Var = new x0(str2, new s0(q0Var), v0Var, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
        if (x.z(str) == 2) {
            return new HlsMediaSource$Factory(rVar).a(x0Var);
        }
        b0 b0Var = new b0(new h(), 25);
        w wVar = new w();
        v0Var.getClass();
        v0 v0Var2 = x0Var.b;
        v0Var2.getClass();
        v0Var2.getClass();
        return new com.google.android.exoplayer2.source.z0(x0Var, rVar, b0Var, g.f17176a, wVar, 1048576);
    }

    public final void c(int i2, boolean z) {
        String strS;
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar;
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar2;
        if (i2 >= 0) {
            ArrayList arrayList = this.u;
            if (i2 >= arrayList.size()) {
                return;
            }
            int i3 = i2 % 2;
            ArrayList arrayList2 = this.f55196a;
            com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) arrayList2.get(i3);
            int[] iArr = this.v;
            if (iArr[i3] == i2 && rVar.a0() && z) {
                return;
            }
            int i4 = 0;
            if (iArr[i3] != i2) {
                in.swiggy.android.instamartcommons.imReels.model.a aVar = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(i2, arrayList);
                if (aVar == null) {
                    return;
                }
                Context context = this.f55198d;
                if (context == null) {
                    strS = null;
                } else {
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    strS = in.swiggy.android.commons.utils.imageutil.g.s(aVar.b, context, displayMetrics.heightPixels, displayMetrics.widthPixels, false, BusinessLine.Instamart, false, 80);
                }
                com.google.android.exoplayer2.source.a aVarB = strS == null ? null : b(strS, aVar.b);
                if (aVarB == null) {
                    return;
                }
                this.q.remove(Integer.valueOf(i2));
                this.r.remove(Integer.valueOf(i2));
                this.s.remove(Integer.valueOf(i2));
                a(i3);
                if (z) {
                    int i5 = 0;
                    for (Object obj : arrayList2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            a0.p();
                            throw null;
                        }
                        com.google.android.exoplayer2.r rVar2 = (com.google.android.exoplayer2.r) obj;
                        if (i5 != i3 && rVar2.Z() != 1) {
                            int i7 = iArr[i5];
                            if (i7 >= 0 && (cVar2 = this.f55199e) != null) {
                                cVar2.w(rVar2, i7, true);
                            }
                            rVar2.stop();
                            iArr[i5] = -1;
                        }
                        i5 = i6;
                    }
                }
                rVar.v(false);
                rVar.stop();
                int i8 = iArr[i3];
                if (i8 >= 0 && (cVar = this.f55199e) != null) {
                    cVar.w(rVar, i8, true);
                }
                in.swiggy.android.instamartcommons.imReels.adapter.c cVar3 = this.f55199e;
                if (cVar3 != null) {
                    cVar3.w(rVar, i2, false);
                }
                rVar.g();
                rVar.r(aVarB);
                rVar.f0(1);
                iArr[i3] = i2;
                rVar.b();
            } else {
                if (!z) {
                    rVar.v(false);
                }
                in.swiggy.android.instamartcommons.imReels.adapter.c cVar4 = this.f55199e;
                if (cVar4 != null) {
                    cVar4.w(rVar, i2, false);
                }
                if (rVar.Z() == 4) {
                    rVar.stop();
                }
                if (rVar.Z() == 1 && z) {
                    rVar.b();
                }
            }
            if (z) {
                for (Object obj2 : arrayList2) {
                    int i9 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    com.google.android.exoplayer2.r rVar3 = (com.google.android.exoplayer2.r) obj2;
                    if (i4 != i3) {
                        rVar3.pause();
                    }
                    i4 = i9;
                }
                rVar.v(true);
                if (rVar.Z() == 3) {
                    e eVar = this.f55201g;
                    if (eVar != null) {
                        eVar.invoke(Integer.valueOf(i2), Boolean.TRUE);
                    }
                    e(rVar, i3);
                    g(rVar, i3);
                    f(rVar, i3);
                }
            }
        }
    }

    public final void d(int i2) {
        r rVar;
        in.swiggy.android.instamartcommons.imReels.adapter.c cVar;
        in.swiggy.android.instamartcommons.imReels.model.a aVarY;
        Context context = this.f55198d;
        if (context == null || (rVar = this.f55197c) == null || (cVar = this.f55199e) == null || (aVarY = cVar.y(i2)) == null) {
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        String strS = in.swiggy.android.commons.utils.imageutil.g.s(aVarY.b, context, displayMetrics.heightPixels, displayMetrics.widthPixels, false, BusinessLine.Instamart, false, 80);
        if (this.p.add(strS)) {
            n.w(this.o, null, null, new ImReelsPlayerImpl$prefetchPosition$1(rVar, strS, this, null), 3);
        }
    }

    public final void e(com.google.android.exoplayer2.r rVar, int i2) {
        int i3 = this.v[i2];
        if (i3 < 0) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i3);
        LinkedHashSet linkedHashSet = this.q;
        if (linkedHashSet.contains(numValueOf)) {
            return;
        }
        long duration = rVar.getDuration();
        if (duration <= 0) {
            return;
        }
        linkedHashSet.add(Integer.valueOf(i3));
        r1 r1VarI0 = rVar.i0(new a(this, i3, 1));
        com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
        r1VarI0.f18130i = duration / 2;
        com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
        r1VarI0.c();
    }

    public final void f(com.google.android.exoplayer2.r rVar, int i2) {
        int i3 = this.v[i2];
        if (i3 < 0) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i3);
        LinkedHashSet linkedHashSet = this.s;
        if (linkedHashSet.contains(numValueOf)) {
            return;
        }
        long duration = rVar.getDuration();
        if (duration <= 0) {
            return;
        }
        linkedHashSet.add(Integer.valueOf(i3));
        a(i2);
        Iterator it = w.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            r1 r1VarI0 = rVar.i0(new j(i3, this, i2, iIntValue));
            Looper mainLooper = Looper.getMainLooper();
            com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
            r1VarI0.f18128g = mainLooper;
            com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
            r1VarI0.f18130i = (((long) iIntValue) * duration) / 100;
            com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
            this.t[i2].add(r1VarI0);
            r1VarI0.c();
        }
    }

    public final void g(com.google.android.exoplayer2.r rVar, int i2) {
        Float f2 = this.f55206l;
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            int i3 = this.v[i2];
            if (i3 < 0) {
                return;
            }
            Integer numValueOf = Integer.valueOf(i3);
            LinkedHashSet linkedHashSet = this.r;
            if (linkedHashSet.contains(numValueOf)) {
                return;
            }
            long duration = rVar.getDuration();
            if (duration <= 0) {
                return;
            }
            linkedHashSet.add(Integer.valueOf(i3));
            long jF = kotlin.ranges.r.f((long) (duration * fFloatValue), 0L, duration);
            r1 r1VarI0 = rVar.i0(new a(this, i3, 0));
            com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
            r1VarI0.f18130i = jF;
            com.google.android.exoplayer2.util.c.i(!r1VarI0.f18131j);
            r1VarI0.c();
        }
    }
}
