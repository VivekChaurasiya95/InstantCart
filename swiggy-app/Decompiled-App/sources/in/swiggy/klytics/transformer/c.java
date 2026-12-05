package in.swiggy.klytics.transformer;

import androidx.camera.camera2.internal.l;
import androidx.collection.i;
import androidx.compose.foundation.gestures.k0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.klytics.model.output.EventSyncType;
import in.swiggy.klytics.model.output.j;
import in.swiggy.klytics.model.output.n;
import in.swiggy.klytics.swiggylytics.EventType;
import in.swiggy.klytics.swiggylytics.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.w;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.z;
import org.bouncycastle.asn1.k;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.h;
import org.bouncycastle.pqc.math.linearalgebra.e;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f84681a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f84682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f84683d;

    public c(org.bouncycastle.pqc.math.linearalgebra.b bVar, e eVar) {
        int i2;
        int iD;
        int[] iArr;
        this.f84681a = bVar;
        this.b = eVar;
        int[] iArr2 = eVar.f90037c;
        int i3 = 1;
        int length = iArr2.length - 1;
        int i4 = -1;
        length = iArr2[length] == 0 ? -1 : length;
        this.f84682c = new e[length];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i2 = length >> 1;
            if (i6 >= i2) {
                break;
            }
            int i7 = i6 << 1;
            int[] iArr3 = new int[i7 + 1];
            iArr3[i7] = 1;
            ((e[]) this.f84682c)[i6] = new e(bVar, iArr3);
            i6++;
        }
        while (i2 < length) {
            int i8 = i2 << 1;
            int[] iArr4 = new int[i8 + 1];
            iArr4[i8] = i3;
            e eVar2 = new e(bVar, iArr4);
            e[] eVarArr = (e[]) this.f84682c;
            int[] iArr5 = eVar2.f90037c;
            int[] iArr6 = eVar.f90037c;
            int iB = e.b(iArr6);
            if (iB == i4) {
                kotlinx.io.a.C("Division by zero");
                throw null;
            }
            int length2 = iArr5.length;
            int[] iArrA = new int[length2];
            int iB2 = e.b(iArr6);
            int iA = bVar.a(iB2 == i4 ? i5 : iArr6[iB2]);
            System.arraycopy(iArr5, i5, iArrA, i5, length2);
            while (iB <= e.b(iArrA)) {
                int iB3 = e.b(iArrA);
                int iX = g.X(iB3 == i4 ? i5 : iArrA[iB3], iA, bVar.b);
                int iB4 = e.b(iArrA) - iB;
                int iB5 = e.b(iArr6);
                if (iB5 == i4) {
                    iArr = new int[i3];
                } else {
                    int[] iArr7 = new int[iB5 + iB4 + 1];
                    System.arraycopy(iArr6, 0, iArr7, iB4, iB5 + 1);
                    iArr = iArr7;
                }
                iArrA = eVar2.a(eVar2.f(iX, iArr), iArrA);
                i3 = i3;
                i5 = 0;
                i4 = -1;
            }
            eVarArr[i2] = new e(bVar, iArrA);
            i2++;
            i5 = 0;
            i4 = -1;
        }
        int i9 = i3;
        org.bouncycastle.pqc.math.linearalgebra.b bVar2 = (org.bouncycastle.pqc.math.linearalgebra.b) this.f84681a;
        int[] iArr8 = ((e) this.b).f90037c;
        int length3 = iArr8.length - 1;
        int i10 = iArr8[length3] == 0 ? -1 : length3;
        e[] eVarArr2 = new e[i10];
        int i11 = i10 - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            e eVar3 = ((e[]) this.f84682c)[i12];
            e eVar4 = new e();
            eVar4.f90036a = eVar3.f90036a;
            eVar4.b = eVar3.b;
            int[] iArr9 = eVar3.f90037c;
            int[] iArr10 = new int[iArr9.length];
            System.arraycopy(iArr9, 0, iArr10, 0, iArr9.length);
            eVar4.f90037c = iArr10;
            eVarArr2[i12] = eVar4;
        }
        this.f84683d = new e[i10];
        while (i11 >= 0) {
            e[] eVarArr3 = (e[]) this.f84683d;
            e eVar5 = new e();
            eVar5.f90036a = bVar2;
            eVar5.b = i11;
            int[] iArr11 = new int[i11 + 1];
            eVar5.f90037c = iArr11;
            iArr11[i11] = i9;
            eVarArr3[i11] = eVar5;
            i11--;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            if (eVarArr2[i13].d(i13) == 0) {
                int i14 = i13 + 1;
                int i15 = 0;
                while (i14 < i10) {
                    if (eVarArr2[i14].d(i13) != 0) {
                        e eVar6 = eVarArr2[i13];
                        eVarArr2[i13] = eVarArr2[i14];
                        eVarArr2[i14] = eVar6;
                        e[] eVarArr4 = (e[]) this.f84683d;
                        e eVar7 = eVarArr4[i13];
                        eVarArr4[i13] = eVarArr4[i14];
                        eVarArr4[i14] = eVar7;
                        i14 = i10;
                        i15 = i9;
                    }
                    i14++;
                }
                if (i15 == 0) {
                    kotlinx.io.a.C("Squaring matrix is not invertible.");
                    throw null;
                }
            }
            int iA2 = bVar2.a(eVarArr2[i13].d(i13));
            e eVar8 = eVarArr2[i13];
            if (!eVar8.f90036a.b(iA2)) {
                kotlinx.io.a.C("Not an element of the finite field this polynomial is defined over.");
                throw null;
            }
            eVar8.f90037c = eVar8.f(iA2, eVar8.f90037c);
            eVar8.c();
            e eVar9 = ((e[]) this.f84683d)[i13];
            if (!eVar9.f90036a.b(iA2)) {
                kotlinx.io.a.C("Not an element of the finite field this polynomial is defined over.");
                throw null;
            }
            eVar9.f90037c = eVar9.f(iA2, eVar9.f90037c);
            eVar9.c();
            for (int i16 = 0; i16 < i10; i16++) {
                if (i16 != i13 && (iD = eVarArr2[i16].d(i13)) != 0) {
                    e eVar10 = eVarArr2[i13];
                    org.bouncycastle.pqc.math.linearalgebra.b bVar3 = eVar10.f90036a;
                    if (!bVar3.b(iD)) {
                        kotlinx.io.a.C("Not an element of the finite field this polynomial is defined over.");
                        throw null;
                    }
                    e eVar11 = new e(bVar3, eVar10.f(iD, eVar10.f90037c));
                    e eVar12 = ((e[]) this.f84683d)[i13];
                    org.bouncycastle.pqc.math.linearalgebra.b bVar4 = eVar12.f90036a;
                    if (!bVar4.b(iD)) {
                        kotlinx.io.a.C("Not an element of the finite field this polynomial is defined over.");
                        throw null;
                    }
                    e eVar13 = new e(bVar4, eVar12.f(iD, eVar12.f90037c));
                    e eVar14 = eVarArr2[i16];
                    eVar14.f90037c = eVar14.a(eVar14.f90037c, eVar11.f90037c);
                    eVar14.c();
                    e eVar15 = ((e[]) this.f84683d)[i16];
                    eVar15.f90037c = eVar15.a(eVar15.f90037c, eVar13.f90037c);
                    eVar15.c();
                }
            }
        }
    }

    public byte[] a(byte[] bArr, int i2, h hVar) {
        k0 k0Var = (k0) this.b;
        i iVar = (i) this.f84681a;
        int i3 = iVar.b;
        if (bArr.length != i3) {
            com.google.gson.internal.c.t(l.j(i3, "startHash needs to be ", "bytes"));
            return null;
        }
        hVar.a();
        if (i2 > iVar.f2146c - 1) {
            com.google.gson.internal.c.t("max chain length must not be greater than w");
            return null;
        }
        if (i2 == 0) {
            return bArr;
        }
        byte[] bArrA = a(bArr, i2 - 1, hVar);
        f fVar = new f(1);
        fVar.b = hVar.f89953a;
        fVar.f89951c = hVar.b;
        fVar.f89940e = hVar.f89946e;
        fVar.f89941f = hVar.f89947f;
        fVar.f89942g = i2 - 1;
        fVar.f89952d = 0;
        h hVar2 = new h(fVar);
        byte[] bArrC = k0Var.c((byte[]) this.f84683d, hVar2.a());
        f fVar2 = new f(1);
        fVar2.b = hVar2.f89953a;
        fVar2.f89951c = hVar2.b;
        fVar2.f89940e = hVar2.f89946e;
        fVar2.f89941f = hVar2.f89947f;
        fVar2.f89942g = hVar2.f89948g;
        fVar2.f89952d = 1;
        byte[] bArrC2 = k0Var.c((byte[]) this.f84683d, new h(fVar2).a());
        byte[] bArr2 = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr2[i4] = (byte) (bArrA[i4] ^ bArrC2[i4]);
        }
        int length = bArrC.length;
        int i5 = k0Var.b;
        if (length != i5) {
            com.google.gson.internal.c.t("wrong key length");
            return null;
        }
        if (i3 == i5) {
            return k0Var.g(0, bArrC, bArr2);
        }
        com.google.gson.internal.c.t("wrong in length");
        return null;
    }

    public io.github.jamsesso.jsonlogic.evaluator.b b(h hVar) {
        i iVar = (i) this.f84681a;
        byte[][] bArr = new byte[iVar.f2147d][];
        int i2 = 0;
        while (true) {
            int i3 = iVar.f2147d;
            if (i2 >= i3) {
                return new io.github.jamsesso.jsonlogic.evaluator.b(iVar, bArr);
            }
            f fVar = new f(1);
            fVar.b = hVar.f89953a;
            fVar.f89951c = hVar.b;
            fVar.f89940e = hVar.f89946e;
            fVar.f89941f = i2;
            fVar.f89942g = hVar.f89948g;
            fVar.f89952d = hVar.f89955d;
            hVar = new h(fVar);
            if (i2 < 0 || i2 >= i3) {
                com.google.gson.internal.c.t("index out of bounds");
                return null;
            }
            bArr[i2] = a(((k0) this.b).c((byte[]) this.f84682c, o.a0(32, i2)), iVar.f2146c - 1, hVar);
            i2++;
        }
    }

    public byte[] c(byte[] bArr, h hVar) {
        f fVar = new f(1);
        fVar.b = hVar.f89953a;
        fVar.f89951c = hVar.b;
        fVar.f89940e = hVar.f89946e;
        return ((k0) this.b).c(bArr, new h(fVar).a());
    }

    public void d(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i2 = ((i) this.f84681a).b;
        if (length != i2) {
            com.google.gson.internal.c.t("size of secretKeySeed needs to be equal to size of digest");
            return;
        }
        if (bArr2 == null) {
            com.google.gson.internal.c.s("publicSeed == null");
        } else if (bArr2.length != i2) {
            com.google.gson.internal.c.t("size of publicSeed needs to be equal to size of digest");
        } else {
            this.f84682c = bArr;
            this.f84683d = bArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f2 A[EDGE_INSN: B:101:0x01f2->B:102:0x01fc BREAK  A[LOOP:2: B:96:0x01d4->B:209:?]] */
    /* JADX WARN: Code duplicated, block: B:129:0x024a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0263  */
    /* JADX WARN: Code duplicated, block: B:133:0x026d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0283  */
    /* JADX WARN: Code duplicated, block: B:138:0x0293  */
    /* JADX WARN: Code duplicated, block: B:139:0x0296  */
    /* JADX WARN: Code duplicated, block: B:141:0x0299  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:175:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:177:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:188:0x0327 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x0283, please report this as an issue */
    public in.swiggy.klytics.model.output.g e(in.swiggy.klytics.model.common.f fVar) {
        in.swiggy.klytics.model.output.f fVar2;
        long jO;
        String strG;
        Lazy lazy;
        com.google.android.gms.maps.l lVar;
        com.google.android.gms.maps.l lVar2;
        in.swiggy.klytics.model.input.a aVar;
        String str;
        boolean z;
        com.google.android.gms.maps.l lVar3;
        LinkedHashMap linkedHashMap;
        n nVar;
        String str2;
        kotlinx.serialization.json.l lVar4;
        Long lValueOf;
        in.swiggy.klytics.swiggylytics.l lVar5;
        Boolean bool;
        in.swiggy.klytics.swiggylytics.f fVar3;
        List list;
        in.swiggy.klytics.swiggylytics.l lVar6;
        in.swiggy.klytics.swiggylytics.f fVar4;
        in.swiggy.klytics.swiggylytics.i iVar;
        in.swiggy.klytics.swiggylytics.f fVar5;
        in.swiggy.klytics.swiggylytics.f fVar6;
        List list2;
        in.swiggy.klytics.swiggylytics.l lVar7;
        in.swiggy.klytics.swiggylytics.f fVar7;
        in.swiggy.klytics.swiggylytics.i iVar2;
        in.swiggy.klytics.swiggylytics.f fVar8;
        in.swiggy.klytics.swiggylytics.f fVar9;
        String string;
        ((a) ((Lazy) this.b).getF87262a()).getClass();
        Lazy lazy2 = a.b;
        ((in.swiggy.klytics.singleton.a) lazy2.getF87262a()).getClass();
        com.google.android.gms.maps.l lVar8 = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar8 == null) {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
        ((in.swiggy.klytics.singleton.a) lazy2.getF87262a()).getClass();
        in.swiggy.klytics.model.input.b bVar = in.swiggy.klytics.singleton.a.b;
        if (bVar == null) {
            Intrinsics.l("staticData");
            throw null;
        }
        in.swiggy.klytics.model.input.d dVar = (in.swiggy.klytics.model.input.d) ((co.touchlab.kermit.e) lVar8.b).f12960a;
        String str3 = (String) ((co.touchlab.kermit.e) lVar8.f21196e).f12960a;
        String str4 = (String) ((co.touchlab.kermit.e) lVar8.f21195d).f12960a;
        in.swiggy.klytics.model.input.h hVar = (in.swiggy.klytics.model.input.h) ((co.touchlab.kermit.e) lVar8.f21193a).f12960a;
        String str5 = hVar != null ? hVar.f84633a : null;
        Long l2 = (Long) ((co.touchlab.kermit.e) lVar8.f21200i).f12960a;
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        String str6 = bVar.b;
        int i2 = bVar.f84623a;
        String strValueOf = String.valueOf(i2);
        String str7 = (String) ((co.touchlab.kermit.e) lVar8.f21197f).f12960a;
        String str8 = str7 == null ? "-" : str7;
        String str9 = (String) ((co.touchlab.kermit.e) lVar8.f21198g).f12960a;
        String str10 = str9 == null ? "-" : str9;
        long jO2 = com.google.android.play.core.splitinstall.l.o();
        String str11 = androidx.transition.o.A(str4) ? str4 : null;
        String str12 = (!androidx.transition.o.A(str5) || str5 == null) ? "0" : str5;
        boolean zBooleanValue = true;
        String str13 = (str3 == null || (string = StringsKt.u0(str3).toString()) == null || !androidx.transition.o.A(string)) ? null : str3;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        Double dValueOf = Double.valueOf(dVar != null ? dVar.f84631a : 0.0d);
        if (dVar != null) {
            d2 = dVar.b;
        }
        in.swiggy.klytics.model.output.c cVar = new in.swiggy.klytics.model.output.c(fVar, new in.swiggy.klytics.model.common.c(str6, i2, strValueOf, jLongValue, str8, str10, jO2, str11, str12, str13, dValueOf, Double.valueOf(d2), bVar.f84624c, bVar.f84627f, bVar.f84628g));
        LinkedHashMap linkedHashMapZ = com.google.common.util.concurrent.c.z(((kotlinx.serialization.json.b) ((Lazy) this.f84682c).getF87262a()).c(in.swiggy.klytics.serializers.c.b, cVar));
        ((d) ((Lazy) this.f84681a).getF87262a()).getClass();
        ((m) d.b.getF87262a()).getClass();
        Lazy lazy3 = m.b;
        in.swiggy.klytics.swiggylytics.l lVar9 = (in.swiggy.klytics.swiggylytics.l) lazy3.getF87262a();
        if (((lVar9 == null || (fVar9 = lVar9.b) == null) ? null : fVar9.f84659a) != null) {
            HashMap map = m.f84678c;
            if (map.containsKey(com.google.android.play.core.splitinstall.o.A(fVar))) {
                Object obj = map.get(com.google.android.play.core.splitinstall.o.A(fVar));
                obj.getClass();
                EventType eventType = (EventType) obj;
                if (eventType == EventType.Dropped) {
                    zBooleanValue = false;
                } else if (eventType == EventType.Batched) {
                    in.swiggy.klytics.swiggylytics.l lVar10 = (in.swiggy.klytics.swiggylytics.l) lazy3.getF87262a();
                    if (((lVar10 == null || (fVar8 = lVar10.b) == null) ? null : fVar8.f84659a) != null && (lVar7 = (in.swiggy.klytics.swiggylytics.l) lazy3.getF87262a()) != null && (fVar7 = lVar7.b) != null && (iVar2 = fVar7.f84659a) != null && iVar2.s == 1) {
                        zBooleanValue = false;
                    }
                }
            } else {
                in.swiggy.klytics.swiggylytics.l lVar11 = (in.swiggy.klytics.swiggylytics.l) lazy3.getF87262a();
                if (lVar11 == null || (fVar6 = lVar11.b) == null || (list2 = fVar6.b) == null) {
                    lVar5 = (in.swiggy.klytics.swiggylytics.l) m.b.getF87262a();
                    if (lVar5 != null && (fVar3 = lVar5.b) != null && (list = fVar3.f84660c) != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                map.put(com.google.android.play.core.splitinstall.o.A(fVar), EventType.Batched);
                                bool = null;
                                break;
                            }
                            in.swiggy.klytics.swiggylytics.c cVar2 = (in.swiggy.klytics.swiggylytics.c) it.next();
                            map.put(cVar2.a(), EventType.RealTime);
                            if (cVar2.b(fVar)) {
                                bool = Boolean.FALSE;
                                break;
                            }
                        }
                    } else {
                        map.put(com.google.android.play.core.splitinstall.o.A(fVar), EventType.Batched);
                        bool = null;
                        break;
                    }
                } else {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            lVar5 = (in.swiggy.klytics.swiggylytics.l) m.b.getF87262a();
                            if (lVar5 != null) {
                                map.put(com.google.android.play.core.splitinstall.o.A(fVar), EventType.Batched);
                                bool = null;
                                break;
                            }
                            map.put(com.google.android.play.core.splitinstall.o.A(fVar), EventType.Batched);
                            bool = null;
                            break;
                        }
                        in.swiggy.klytics.swiggylytics.c cVar3 = (in.swiggy.klytics.swiggylytics.c) it2.next();
                        map.put(cVar3.a(), EventType.RealTime);
                        if (cVar3.b(fVar)) {
                            bool = Boolean.TRUE;
                        }
                    }
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    Lazy lazy4 = m.b;
                    in.swiggy.klytics.swiggylytics.l lVar12 = (in.swiggy.klytics.swiggylytics.l) lazy4.getF87262a();
                    if (((lVar12 == null || (fVar5 = lVar12.b) == null) ? null : fVar5.f84659a) != null && (lVar6 = (in.swiggy.klytics.swiggylytics.l) lazy4.getF87262a()) != null && (fVar4 = lVar6.b) != null && (iVar = fVar4.f84659a) != null && iVar.s == 1) {
                        zBooleanValue = false;
                    }
                }
            }
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            jO = com.google.android.play.core.splitinstall.l.o();
            strG = androidx.compose.ui.unit.a.g();
            lazy = d.f84685c;
            ((in.swiggy.klytics.singleton.a) lazy.getF87262a()).getClass();
            lVar = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar != null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            Long l3 = (Long) ((co.touchlab.kermit.e) lVar.f21200i).f12960a;
            fVar2 = new in.swiggy.klytics.model.output.f(jO, strG, l3 != null ? l3.longValue() : 0L);
            ((in.swiggy.klytics.singleton.a) lazy.getF87262a()).getClass();
            lVar2 = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar2 != null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            aVar = (in.swiggy.klytics.model.input.a) ((co.touchlab.kermit.e) lVar2.f21194c).f12960a;
            if (aVar != null) {
                str = aVar.f84622a;
            } else {
                str = "";
            }
            if (aVar != null) {
            }
            ((in.swiggy.klytics.singleton.a) lazy.getF87262a()).getClass();
            lVar3 = in.swiggy.klytics.singleton.a.f84653c;
            if (lVar3 != null) {
                Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                throw null;
            }
            String str14 = (String) ((co.touchlab.kermit.e) lVar3.f21199h).f12960a;
            j jVar = new j(cVar, new in.swiggy.klytics.model.output.m(str, z, str14 != null ? str14 : ""));
            Lazy lazy5 = d.f84686d;
            kotlinx.serialization.json.b bVar2 = (kotlinx.serialization.json.b) lazy5.getF87262a();
            kotlinx.serialization.json.b bVar3 = (kotlinx.serialization.json.b) lazy5.getF87262a();
            bVar3.getClass();
            kotlinx.serialization.json.l lVarE = bVar2.e(bVar3.d(in.swiggy.klytics.model.output.f.Companion.serializer(), fVar2));
            lVarE.getClass();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((z) lVarE).f88705a.entrySet()) {
                str2 = (String) entry.getKey();
                lVar4 = (kotlinx.serialization.json.l) entry.getValue();
                lValueOf = Long.valueOf(kotlinx.serialization.json.m.m(kotlinx.serialization.json.m.k(lVar4)));
                if (lValueOf != null) {
                    linkedHashMap.put(str2, Long.valueOf(kotlinx.serialization.json.m.l(kotlinx.serialization.json.m.k(lVar4))));
                } else if (kotlinx.serialization.json.m.h(kotlinx.serialization.json.m.k(lVar4)) != null) {
                    linkedHashMap.put(str2, Integer.valueOf(kotlinx.serialization.json.m.g(kotlinx.serialization.json.m.k(lVar4))));
                } else if (kotlinx.serialization.json.m.k(lVar4).b()) {
                    linkedHashMap.put(str2, kotlinx.serialization.json.m.k(lVar4).a());
                } else if (a0.b(kotlinx.serialization.json.m.k(lVar4).a()) != null) {
                    linkedHashMap.put(str2, Boolean.valueOf(kotlinx.serialization.json.m.e(kotlinx.serialization.json.m.k(lVar4))));
                } else if (w.f(kotlinx.serialization.json.m.k(lVar4).a()) != null) {
                    linkedHashMap.put(str2, Double.valueOf(Double.parseDouble(kotlinx.serialization.json.m.k(lVar4).a())));
                }
            }
            nVar = new n(linkedHashMap, com.google.common.util.concurrent.c.z(((kotlinx.serialization.json.b) d.f84686d.getF87262a()).c(in.swiggy.klytics.serializers.b.b, jVar)));
        } else {
            ((in.swiggy.klytics.singleton.a) d.f84685c.getF87262a()).getClass();
            in.swiggy.klytics.model.input.b bVar4 = in.swiggy.klytics.singleton.a.b;
            if (bVar4 == null) {
                Intrinsics.l("staticData");
                throw null;
            }
            if (bVar4.f84626e) {
                jO = com.google.android.play.core.splitinstall.l.o();
                strG = androidx.compose.ui.unit.a.g();
                lazy = d.f84685c;
                ((in.swiggy.klytics.singleton.a) lazy.getF87262a()).getClass();
                lVar = in.swiggy.klytics.singleton.a.f84653c;
                if (lVar != null) {
                    Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                    throw null;
                }
                Long l4 = (Long) ((co.touchlab.kermit.e) lVar.f21200i).f12960a;
                fVar2 = new in.swiggy.klytics.model.output.f(jO, strG, l4 != null ? l4.longValue() : 0L);
                ((in.swiggy.klytics.singleton.a) lazy.getF87262a()).getClass();
                lVar2 = in.swiggy.klytics.singleton.a.f84653c;
                if (lVar2 != null) {
                    Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                    throw null;
                }
                aVar = (in.swiggy.klytics.model.input.a) ((co.touchlab.kermit.e) lVar2.f21194c).f12960a;
                if (aVar != null) {
                    str = aVar.f84622a;
                } else {
                    str = "";
                }
                z = aVar != null ? aVar.b : false;
                ((in.swiggy.klytics.singleton.a) lazy.getF87262a()).getClass();
                lVar3 = in.swiggy.klytics.singleton.a.f84653c;
                if (lVar3 != null) {
                    Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
                    throw null;
                }
                String str15 = (String) ((co.touchlab.kermit.e) lVar3.f21199h).f12960a;
                j jVar2 = new j(cVar, new in.swiggy.klytics.model.output.m(str, z, str15 != null ? str15 : ""));
                Lazy lazy6 = d.f84686d;
                kotlinx.serialization.json.b bVar5 = (kotlinx.serialization.json.b) lazy6.getF87262a();
                kotlinx.serialization.json.b bVar6 = (kotlinx.serialization.json.b) lazy6.getF87262a();
                bVar6.getClass();
                kotlinx.serialization.json.l lVarE2 = bVar5.e(bVar6.d(in.swiggy.klytics.model.output.f.Companion.serializer(), fVar2));
                lVarE2.getClass();
                linkedHashMap = new LinkedHashMap();
                while (r0.hasNext()) {
                    str2 = (String) entry.getKey();
                    lVar4 = (kotlinx.serialization.json.l) entry.getValue();
                    try {
                        lValueOf = Long.valueOf(kotlinx.serialization.json.m.m(kotlinx.serialization.json.m.k(lVar4)));
                    } catch (JsonDecodingException unused) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        linkedHashMap.put(str2, Long.valueOf(kotlinx.serialization.json.m.l(kotlinx.serialization.json.m.k(lVar4))));
                    } else if (kotlinx.serialization.json.m.h(kotlinx.serialization.json.m.k(lVar4)) != null) {
                        linkedHashMap.put(str2, Integer.valueOf(kotlinx.serialization.json.m.g(kotlinx.serialization.json.m.k(lVar4))));
                    } else if (kotlinx.serialization.json.m.k(lVar4).b()) {
                        linkedHashMap.put(str2, kotlinx.serialization.json.m.k(lVar4).a());
                    } else if (a0.b(kotlinx.serialization.json.m.k(lVar4).a()) != null) {
                        linkedHashMap.put(str2, Boolean.valueOf(kotlinx.serialization.json.m.e(kotlinx.serialization.json.m.k(lVar4))));
                    } else if (w.f(kotlinx.serialization.json.m.k(lVar4).a()) != null) {
                        linkedHashMap.put(str2, Double.valueOf(Double.parseDouble(kotlinx.serialization.json.m.k(lVar4).a())));
                    }
                }
                nVar = new n(linkedHashMap, com.google.common.util.concurrent.c.z(((kotlinx.serialization.json.b) d.f84686d.getF87262a()).c(in.swiggy.klytics.serializers.b.b, jVar2)));
            } else {
                nVar = null;
            }
        }
        return new in.swiggy.klytics.model.output.g(nVar == null ? EventSyncType.GTM : EventSyncType.GTM_SWIGGYLYTICS, linkedHashMapZ, nVar, fVar.f84611a);
    }

    public /* synthetic */ c(Object obj) {
        this.b = null;
        this.f84682c = null;
        this.f84683d = null;
        this.f84681a = obj;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f84681a = obj;
        this.b = obj2;
        this.f84682c = obj3;
        this.f84683d = obj4;
    }

    public c(i iVar) {
        if (iVar == null) {
            com.google.gson.internal.c.s("params == null");
            throw null;
        }
        this.f84681a = iVar;
        int i2 = iVar.b;
        this.b = new k0(i2, (k) iVar.f2148e);
        this.f84682c = new byte[i2];
        this.f84683d = new byte[i2];
    }

    public c(int i2) {
        switch (i2) {
            case 2:
                this.f84681a = new int[10];
                this.b = new int[10];
                this.f84682c = new int[10];
                this.f84683d = new int[10];
                break;
            default:
                this.f84681a = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(28));
                this.b = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(29));
                this.f84682c = LazyKt.lazy(new b(0));
                this.f84683d = LazyKt.lazy(new b(1));
                break;
        }
    }
}
