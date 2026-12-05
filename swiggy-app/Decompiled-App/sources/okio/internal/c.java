package okio.internal;

import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import okio.e0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f88843a;
    public static final ByteString b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ByteString f88844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteString f88845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f88846e;

    static {
        ByteString byteString = ByteString.f88811d;
        f88843a = com.moengage.core.internal.repository.e.d(RemoteSettings.FORWARD_SLASH_STRING);
        b = com.moengage.core.internal.repository.e.d("\\");
        f88844c = com.moengage.core.internal.repository.e.d("/\\");
        f88845d = com.moengage.core.internal.repository.e.d(CLConstants.DOT_SALT_DELIMETER);
        f88846e = com.moengage.core.internal.repository.e.d("..");
    }

    public static final int a(e0 e0Var) {
        ByteString byteString = e0Var.f88826a;
        if (byteString.e() != 0) {
            if (byteString.j(0) != 47) {
                if (byteString.j(0) == 92) {
                    if (byteString.e() > 2 && byteString.j(1) == 92) {
                        ByteString byteString2 = b;
                        byteString2.getClass();
                        int iG = byteString.g(2, byteString2.getData());
                        return iG == -1 ? byteString.e() : iG;
                    }
                } else if (byteString.e() > 2 && byteString.j(1) == 58 && byteString.j(2) == 92) {
                    char cJ = (char) byteString.j(0);
                    if ('a' <= cJ && cJ < '{') {
                        return 3;
                    }
                    if ('A' <= cJ && cJ < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final e0 b(e0 e0Var, e0 e0Var2, boolean z) {
        e0Var2.getClass();
        if (a(e0Var2) != -1 || e0Var2.f() != null) {
            return e0Var2;
        }
        ByteString byteStringC = c(e0Var);
        if (byteStringC == null && (byteStringC = c(e0Var2)) == null) {
            byteStringC = f(e0.b);
        }
        okio.f fVar = new okio.f();
        fVar.U(e0Var.f88826a);
        if (fVar.b > 0) {
            fVar.U(byteStringC);
        }
        fVar.U(e0Var2.f88826a);
        return d(fVar, z);
    }

    public static final ByteString c(e0 e0Var) {
        ByteString byteString = e0Var.f88826a;
        ByteString byteString2 = f88843a;
        if (ByteString.h(byteString, byteString2) != -1) {
            return byteString2;
        }
        ByteString byteString3 = e0Var.f88826a;
        ByteString byteString4 = b;
        if (ByteString.h(byteString3, byteString4) != -1) {
            return byteString4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:53:0x00ab->B:112:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00fe A[SYNTHETIC] */
    public static final e0 d(okio.f fVar, boolean z) throws EOFException {
        ByteString byteString;
        long j2;
        char cQ;
        boolean z2;
        ArrayList arrayList;
        boolean zG;
        ByteString byteString2;
        int size;
        int i2;
        long jS;
        ByteString byteStringM0;
        ByteString byteString3;
        okio.f fVar2 = new okio.f();
        ByteString byteStringE = null;
        int i3 = 0;
        while (true) {
            if (!fVar.O(0L, f88843a)) {
                byteString = b;
                if (!fVar.O(0L, byteString)) {
                    break;
                }
            }
            byte b2 = fVar.readByte();
            if (byteStringE == null) {
                byteStringE = e(b2);
            }
            i3++;
        }
        boolean z3 = i3 >= 2 && Intrinsics.e(byteStringE, byteString);
        ByteString byteString4 = f88844c;
        if (z3) {
            byteStringE.getClass();
            fVar2.U(byteStringE);
            fVar2.U(byteStringE);
        } else {
            if (i3 <= 0) {
                long jS2 = fVar.s(byteString4);
                if (byteStringE == null) {
                    byteStringE = jS2 == -1 ? f(e0.b) : e(fVar.q(jS2));
                }
                if (Intrinsics.e(byteStringE, byteString) && fVar.b >= 2) {
                    j2 = -1;
                    if (fVar.q(1L) == 58 && (('a' <= (cQ = (char) fVar.q(0L)) && cQ < '{') || ('A' <= cQ && cQ < '['))) {
                        if (jS2 == 2) {
                            fVar2.write(fVar, 3L);
                        } else {
                            fVar2.write(fVar, 2L);
                        }
                    }
                }
                if (fVar2.b > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zG = fVar.g();
                    byteString2 = f88845d;
                    if (!zG) {
                        break;
                    }
                    jS = fVar.s(byteString4);
                    if (jS == j2) {
                        byteStringM0 = fVar.m0(fVar.b);
                    } else {
                        byteStringM0 = fVar.m0(jS);
                        fVar.readByte();
                    }
                    byteString3 = f88846e;
                    if (Intrinsics.e(byteStringM0, byteString3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || Intrinsics.e(CollectionsKt.c0(arrayList), byteString3)))) {
                                arrayList.add(byteStringM0);
                            } else if (!z3 || arrayList.size() != 1) {
                                f0.D(arrayList);
                            }
                        }
                    } else if (Intrinsics.e(byteStringM0, byteString2) && !Intrinsics.e(byteStringM0, ByteString.f88811d)) {
                        arrayList.add(byteStringM0);
                    }
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    if (i2 > 0) {
                        fVar2.U(byteStringE);
                    }
                    fVar2.U((ByteString) arrayList.get(i2));
                }
                if (fVar2.b == 0) {
                    fVar2.U(byteString2);
                }
                return new e0(fVar2.m0(fVar2.b));
            }
            byteStringE.getClass();
            fVar2.U(byteStringE);
        }
        j2 = -1;
        if (fVar2.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zG = fVar.g();
            byteString2 = f88845d;
            if (!zG) {
                break;
                break;
            }
            jS = fVar.s(byteString4);
            if (jS == j2) {
                byteStringM0 = fVar.m0(fVar.b);
            } else {
                byteStringM0 = fVar.m0(jS);
                fVar.readByte();
            }
            byteString3 = f88846e;
            if (Intrinsics.e(byteStringM0, byteString3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(byteStringM0);
            } else if (Intrinsics.e(byteStringM0, byteString2)) {
            }
        }
        size = arrayList.size();
        while (i2 < size) {
            if (i2 > 0) {
                fVar2.U(byteStringE);
            }
            fVar2.U((ByteString) arrayList.get(i2));
        }
        if (fVar2.b == 0) {
            fVar2.U(byteString2);
        }
        return new e0(fVar2.m0(fVar2.b));
    }

    public static final ByteString e(byte b2) {
        if (b2 == 47) {
            return f88843a;
        }
        if (b2 == 92) {
            return b;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(b2, "not a directory separator: "));
        return null;
    }

    public static final ByteString f(String str) {
        if (Intrinsics.e(str, RemoteSettings.FORWARD_SLASH_STRING)) {
            return f88843a;
        }
        if (Intrinsics.e(str, "\\")) {
            return b;
        }
        com.google.gson.internal.c.t(w.k("not a directory separator: ", str));
        return null;
    }
}
