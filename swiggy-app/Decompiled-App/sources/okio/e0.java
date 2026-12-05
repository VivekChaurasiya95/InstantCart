package okio;

import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements Comparable {
    public static final String b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f88826a;

    static {
        String str = File.separator;
        str.getClass();
        b = str;
    }

    public e0(ByteString byteString) {
        byteString.getClass();
        this.f88826a = byteString;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = okio.internal.c.a(this);
        ByteString byteString = this.f88826a;
        if (iA == -1) {
            iA = 0;
        } else if (iA < byteString.e() && byteString.j(iA) == 92) {
            iA++;
        }
        int iE = byteString.e();
        int i2 = iA;
        while (iA < iE) {
            if (byteString.j(iA) == 47 || byteString.j(iA) == 92) {
                arrayList.add(byteString.p(i2, iA));
                i2 = iA + 1;
            }
            iA++;
        }
        if (i2 < byteString.e()) {
            arrayList.add(byteString.p(i2, byteString.e()));
        }
        return arrayList;
    }

    public final String b() {
        ByteString byteString = okio.internal.c.f88843a;
        ByteString byteStringQ = this.f88826a;
        int iL = ByteString.l(byteStringQ, byteString);
        if (iL == -1) {
            iL = ByteString.l(byteStringQ, okio.internal.c.b);
        }
        if (iL != -1) {
            byteStringQ = ByteString.q(iL + 1, 0, 2, byteStringQ);
        } else if (f() != null && byteStringQ.e() == 2) {
            byteStringQ = ByteString.f88811d;
        }
        return byteStringQ.u();
    }

    public final e0 c() {
        ByteString byteString = okio.internal.c.f88845d;
        ByteString byteString2 = this.f88826a;
        if (Intrinsics.e(byteString2, byteString)) {
            return null;
        }
        ByteString byteString3 = okio.internal.c.f88843a;
        if (Intrinsics.e(byteString2, byteString3)) {
            return null;
        }
        ByteString byteString4 = okio.internal.c.b;
        if (Intrinsics.e(byteString2, byteString4)) {
            return null;
        }
        ByteString byteString5 = okio.internal.c.f88846e;
        byteString2.getClass();
        byteString5.getClass();
        int iE = byteString2.e();
        byte[] bArr = byteString5.data;
        if (byteString2.m(iE - bArr.length, bArr.length, byteString5) && (byteString2.e() == 2 || byteString2.m(byteString2.e() - 3, 1, byteString3) || byteString2.m(byteString2.e() - 3, 1, byteString4))) {
            return null;
        }
        int iL = ByteString.l(byteString2, byteString3);
        if (iL == -1) {
            iL = ByteString.l(byteString2, byteString4);
        }
        if (iL == 2 && f() != null) {
            if (byteString2.e() == 3) {
                return null;
            }
            return new e0(ByteString.q(0, 3, 1, byteString2));
        }
        if (iL == 1) {
            byteString4.getClass();
            if (byteString2.m(0, byteString4.e(), byteString4)) {
                return null;
            }
        }
        if (iL != -1 || f() == null) {
            if (iL == -1) {
                return new e0(byteString);
            }
            return iL == 0 ? new e0(ByteString.q(0, 1, 1, byteString2)) : new e0(ByteString.q(0, iL, 1, byteString2));
        }
        if (byteString2.e() == 2) {
            return null;
        }
        return new e0(ByteString.q(0, 2, 1, byteString2));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        e0 e0Var = (e0) obj;
        e0Var.getClass();
        return this.f88826a.compareTo(e0Var.f88826a);
    }

    public final e0 d(e0 e0Var) {
        e0Var.getClass();
        ByteString byteString = e0Var.f88826a;
        int iA = okio.internal.c.a(this);
        ByteString byteString2 = this.f88826a;
        e0 e0Var2 = iA == -1 ? null : new e0(byteString2.p(0, iA));
        int iA2 = okio.internal.c.a(e0Var);
        if (!Intrinsics.e(e0Var2, iA2 == -1 ? null : new e0(byteString.p(0, iA2)))) {
            kotlinx.io.a.k("Paths of different roots cannot be relative to each other: ", this, " and ", e0Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = e0Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i2 = 0;
        while (i2 < iMin && Intrinsics.e(arrayListA.get(i2), arrayListA2.get(i2))) {
            i2++;
        }
        if (i2 == iMin && byteString2.e() == byteString.e()) {
            return in.swiggy.dls.componentkit.view.recycler.c.f(CLConstants.DOT_SALT_DELIMETER, false);
        }
        if (arrayListA2.subList(i2, arrayListA2.size()).indexOf(okio.internal.c.f88846e) != -1) {
            kotlinx.io.a.k("Impossible relative path to resolve: ", this, " and ", e0Var);
            return null;
        }
        if (Intrinsics.e(byteString, okio.internal.c.f88845d)) {
            return this;
        }
        f fVar = new f();
        ByteString byteStringC = okio.internal.c.c(e0Var);
        if (byteStringC == null && (byteStringC = okio.internal.c.c(this)) == null) {
            byteStringC = okio.internal.c.f(b);
        }
        int size = arrayListA2.size();
        for (int i3 = i2; i3 < size; i3++) {
            fVar.U(okio.internal.c.f88846e);
            fVar.U(byteStringC);
        }
        int size2 = arrayListA.size();
        while (i2 < size2) {
            fVar.U((ByteString) arrayListA.get(i2));
            fVar.U(byteStringC);
            i2++;
        }
        return okio.internal.c.d(fVar, false);
    }

    public final e0 e(String str) {
        str.getClass();
        f fVar = new f();
        fVar.l0(str);
        return okio.internal.c.b(this, okio.internal.c.d(fVar, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e0) && Intrinsics.e(((e0) obj).f88826a, this.f88826a);
    }

    public final Character f() {
        ByteString byteString = okio.internal.c.f88843a;
        ByteString byteString2 = this.f88826a;
        if (ByteString.h(byteString2, byteString) != -1 || byteString2.e() < 2 || byteString2.j(1) != 58) {
            return null;
        }
        char cJ = (char) byteString2.j(0);
        if (('a' > cJ || cJ >= '{') && ('A' > cJ || cJ >= '[')) {
            return null;
        }
        return Character.valueOf(cJ);
    }

    public final int hashCode() {
        return this.f88826a.hashCode();
    }

    public final File toFile() {
        return new File(this.f88826a.u());
    }

    public final String toString() {
        return this.f88826a.u();
    }
}
