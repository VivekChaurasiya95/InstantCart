package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.b0;
import androidx.collection.l0;
import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements androidx.compose.runtime.tooling.c, Iterable, kotlin.jvm.internal.markers.a {
    public int b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6400e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6403h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f6405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b0 f6406k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6397a = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f6398c = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6401f = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f6404i = new ArrayList();

    public static final void d(k kVar, int i2) {
        while (kVar.v >= 0 && kVar.u <= i2) {
            kVar.O();
            kVar.j();
        }
    }

    public final int a(b bVar) {
        if (this.f6402g) {
            o.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!bVar.a()) {
            s1.a("Anchor refers to a group that was removed");
        }
        return bVar.f6316a;
    }

    public final void b() {
        this.f6405j = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final p0 c(androidx.compose.runtime.b bVar, l0 l0Var) {
        int i2;
        Object[] objArr = l0Var.f2162a;
        int i3 = l0Var.b;
        boolean z = false;
        for (?? r3 = z; r3 < i3; r3++) {
            if (!i(com.facebook.appevents.c.e(((b1) objArr[r3]).a()))) {
                l0 l0Var2 = new l0();
                Object[] objArr2 = l0Var.f2162a;
                int i4 = l0Var.b;
                for (?? r4 = z; r4 < i4; r4++) {
                    Object obj = objArr2[r4];
                    if (i(com.facebook.appevents.c.e(((b1) obj).a()))) {
                        l0Var2.a(obj);
                    }
                }
                l0Var = l0Var2;
                break;
            }
        }
        l0 l0VarR = in.swiggy.android.discovery.b.R(l0Var, new o1(this, 20));
        if (l0VarR.h()) {
            p0 p0Var = w0.b;
            p0Var.getClass();
            return p0Var;
        }
        long[] jArr = w0.f2204a;
        p0 p0Var2 = new p0();
        k kVarH = h();
        try {
            Object[] objArr3 = l0VarR.f2162a;
            int i5 = l0VarR.b;
            for (?? r5 = z; r5 < i5; r5++) {
                b1 b1Var = (b1) objArr3[r5];
                int iC = kVarH.c(com.facebook.appevents.c.e(b1Var.a()));
                int iG = kVarH.G(iC, kVarH.b);
                d(kVarH, iG);
                d(kVarH, iG);
                while (true) {
                    i2 = kVarH.t;
                    if (i2 == iG || i2 == kVarH.u) {
                        break;
                        break;
                    }
                    if (iG < kVarH.u(i2) + i2) {
                        kVarH.R();
                    } else {
                        kVarH.N();
                    }
                }
                if (i2 != iG) {
                    o.a("Unexpected slot table structure");
                }
                kVarH.R();
                kVarH.a(iC - kVarH.t);
                p0Var2.m(b1Var, o.c(b1Var.b(), b1Var, kVarH, bVar));
            }
            d(kVarH, Integer.MAX_VALUE);
            boolean z2 = true;
            return p0Var2;
        } finally {
            kVarH.e(z);
        }
    }

    public final g f() {
        if (this.f6402g) {
            defpackage.e.f("Cannot read while a writer is pending");
            return null;
        }
        this.f6400e++;
        return new g(this);
    }

    public final k h() {
        if (this.f6402g) {
            o.a("Cannot start a writer when another writer is pending");
        }
        if (this.f6400e > 0) {
            o.a("Cannot start a writer when a reader is pending");
        }
        this.f6402g = true;
        this.f6403h++;
        return new k(this);
    }

    public final boolean i(b bVar) {
        int iE;
        return bVar.a() && (iE = j.e(this.f6404i, bVar.f6316a, this.b)) >= 0 && Intrinsics.e(this.f6404i.get(iE), bVar);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this, 0, this.b);
    }

    public final c j(int i2) {
        int i3;
        ArrayList arrayList;
        int iE;
        HashMap map = this.f6405j;
        if (map != null) {
            if (this.f6402g) {
                o.a("use active SlotWriter to crate an anchor for location instead");
            }
            b bVar = (i2 < 0 || i2 >= (i3 = this.b) || (iE = j.e((arrayList = this.f6404i), i2, i3)) < 0) ? null : (b) arrayList.get(iE);
            if (bVar != null) {
                return (c) map.get(bVar);
            }
        }
        return null;
    }
}
