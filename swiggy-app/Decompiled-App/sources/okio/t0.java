package okio;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f88903d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f88904a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f88905c;

    static {
        String str = e0.b;
        f88903d = in.swiggy.dls.componentkit.view.recycler.c.f(RemoteSettings.FORWARD_SLASH_STRING, false);
    }

    public t0(e0 e0Var, o oVar, LinkedHashMap linkedHashMap) {
        oVar.getClass();
        this.f88904a = e0Var;
        this.b = oVar;
        this.f88905c = linkedHashMap;
    }

    @Override // okio.o
    public final n0 appendingSink(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.o
    public final void atomicMove(e0 e0Var, e0 e0Var2) throws IOException {
        e0Var.getClass();
        e0Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.o
    public final void createDirectory(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.o
    public final void delete(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.o
    public final List list(e0 e0Var) throws IOException {
        e0Var.getClass();
        e0 e0Var2 = f88903d;
        e0Var2.getClass();
        okio.internal.i iVar = (okio.internal.i) this.f88905c.get(okio.internal.c.b(e0Var2, e0Var, true));
        if (iVar == null) {
            kotlinx.io.a.A(e0Var, "not a directory: ");
            return null;
        }
        List listE0 = CollectionsKt.E0(iVar.q);
        listE0.getClass();
        return listE0;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // okio.o
    public final l metadataOrNull(e0 e0Var) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l2;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        e0Var.getClass();
        e0 e0Var2 = f88903d;
        e0Var2.getClass();
        okio.internal.i iVarH = (okio.internal.i) this.f88905c.get(okio.internal.c.b(e0Var2, e0Var, true));
        if (iVarH == null) {
            return null;
        }
        long j2 = iVarH.f88863h;
        if (j2 != -1) {
            k kVarOpenReadOnly = this.b.openReadOnly(this.f88904a);
            try {
                k0 k0Var = new k0(kVarOpenReadOnly.d(j2));
                try {
                    iVarH = okio.internal.l.h(k0Var, iVarH);
                    iVarH.getClass();
                    try {
                        k0Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        k0Var.close();
                    } catch (Throwable th5) {
                        kotlin.e.a(th4, th5);
                    }
                    th2 = th4;
                    iVarH = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    kVarOpenReadOnly.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (kVarOpenReadOnly != null) {
                    try {
                        kVarOpenReadOnly.close();
                    } catch (Throwable th8) {
                        kotlin.e.a(th7, th8);
                    }
                }
                th = th7;
                iVarH = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = iVarH.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(iVarH.f88861f);
        Long l3 = iVarH.f88868m;
        if (l3 != null) {
            lValueOf = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = iVarH.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l4 = iVarH.f88866k;
        if (l4 != null) {
            lValueOf2 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = iVarH.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i2 = iVarH.f88865j;
                if (i2 != -1) {
                    int i3 = iVarH.f88864i;
                    if (i2 == -1) {
                        lValueOf2 = null;
                    } else {
                        int i4 = (i2 >> 11) & 31;
                        int i5 = (i2 >> 5) & 63;
                        int i6 = (i2 & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i3 >> 9) & 127) + 1980, ((i3 >> 5) & 15) - 1, i3 & 31, i4, i5, i6);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l5 = iVarH.f88867l;
        if (l5 == null) {
            Integer num3 = iVarH.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l2 = null;
            }
            return new l(z2, z, null, lValueOf4, lValueOf, lValueOf2, l2);
        }
        lValueOf3 = Long.valueOf((l5.longValue() / 10000) - 11644473600000L);
        l2 = lValueOf3;
        return new l(z2, z, null, lValueOf4, lValueOf, lValueOf2, l2);
    }

    @Override // okio.o
    public final k openReadOnly(e0 e0Var) {
        e0Var.getClass();
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.o
    public final k openReadWrite(e0 e0Var, boolean z, boolean z2) throws IOException {
        e0Var.getClass();
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.o
    public final n0 sink(e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.o
    public final p0 source(e0 e0Var) throws Throwable {
        Throwable th;
        k0 k0Var;
        e0Var.getClass();
        e0 e0Var2 = f88903d;
        e0Var2.getClass();
        okio.internal.i iVar = (okio.internal.i) this.f88905c.get(okio.internal.c.b(e0Var2, e0Var, true));
        if (iVar == null) {
            m.w(e0Var, "no such file: ");
            return null;
        }
        long j2 = iVar.f88861f;
        k kVarOpenReadOnly = this.b.openReadOnly(this.f88904a);
        try {
            k0Var = new k0(kVarOpenReadOnly.d(iVar.f88863h));
            try {
                kVarOpenReadOnly.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (kVarOpenReadOnly != null) {
                try {
                    kVarOpenReadOnly.close();
                } catch (Throwable th4) {
                    kotlin.e.a(th3, th4);
                }
            }
            th = th3;
            k0Var = null;
        }
        if (th != null) {
            throw th;
        }
        k0Var.getClass();
        okio.internal.l.h(k0Var, null);
        return iVar.f88862g == 0 ? new okio.internal.f(k0Var, j2, true) : new okio.internal.f(new w(new okio.internal.f(k0Var, iVar.f88860e, true), new Inflater(true)), j2, false);
    }
}
