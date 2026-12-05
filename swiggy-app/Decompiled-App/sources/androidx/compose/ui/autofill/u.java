package androidx.compose.ui.autofill;

import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.collection.l0;
import androidx.collection.p0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.state.ToggleableState;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    /* JADX WARN: Code duplicated, block: B:120:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:130:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:145:0x030d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0317  */
    /* JADX WARN: Code duplicated, block: B:150:0x0320  */
    /* JADX WARN: Code duplicated, block: B:151:0x0322  */
    /* JADX WARN: Code duplicated, block: B:153:0x0327  */
    /* JADX WARN: Code duplicated, block: B:168:0x0360  */
    /* JADX WARN: Code duplicated, block: B:170:0x0364 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x0369  */
    /* JADX WARN: Code duplicated, block: B:175:0x036c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x0371  */
    /* JADX WARN: Code duplicated, block: B:182:0x0382  */
    /* JADX WARN: Code duplicated, block: B:185:0x0388  */
    /* JADX WARN: Code duplicated, block: B:187:0x0394 A[LOOP:5: B:186:0x0392->B:187:0x0394, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x03bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:198:0x03d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:204:0x0197 A[EDGE_INSN: B:204:0x0197->B:70:0x0197 BREAK  A[LOOP:0: B:9:0x003e->B:68:0x0175], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0173 A[DONT_INVERT, PHI: r6 r20 r21 r22 r23 r24 r25 r26 r27 r28 r29
  0x0173: PHI (r6v12 androidx.compose.ui.autofill.e) = (r6v11 androidx.compose.ui.autofill.e), (r6v13 androidx.compose.ui.autofill.e) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r20v6 boolean) = (r20v5 boolean), (r20v7 boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r21v8 androidx.compose.ui.state.ToggleableState) = (r21v7 androidx.compose.ui.state.ToggleableState), (r21v9 androidx.compose.ui.state.ToggleableState) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r22v5 androidx.compose.ui.text.h) = (r22v4 androidx.compose.ui.text.h), (r22v6 androidx.compose.ui.text.h) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r23v5 androidx.compose.ui.autofill.g) = (r23v4 androidx.compose.ui.autofill.g), (r23v6 androidx.compose.ui.autofill.g) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r24v6 androidx.compose.ui.autofill.q) = (r24v5 androidx.compose.ui.autofill.q), (r24v7 androidx.compose.ui.autofill.q) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r26v8 androidx.compose.ui.semantics.k) = (r26v7 androidx.compose.ui.semantics.k), (r26v9 androidx.compose.ui.semantics.k) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r28v6 boolean) = (r28v5 boolean), (r28v7 boolean) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r29v6 java.lang.Integer) = (r29v5 java.lang.Integer), (r29v7 java.lang.Integer) binds: [B:10:0x004d, B:66:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0175 A[LOOP:0: B:9:0x003e->B:68:0x0175, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final ViewStructure viewStructure, f0 f0Var, AutofillId autofillId, String str, androidx.compose.ui.spatial.b bVar) {
        long j2;
        long j3;
        char c2;
        long j4;
        boolean zBooleanValue;
        ToggleableState toggleableState;
        androidx.compose.ui.text.h hVar;
        g gVar;
        androidx.compose.ui.semantics.k kVar;
        e eVar;
        boolean z;
        q qVar;
        Boolean bool;
        boolean z2;
        Integer num;
        int i2;
        List list;
        Integer numValueOf;
        int iIntValue;
        Integer numValueOf2;
        boolean z3;
        boolean z4;
        boolean z5;
        String strH0;
        int size;
        String strT;
        int i3;
        String[] strArrQ;
        boolean z6;
        String[] strArrQ2;
        p0 p0Var;
        long[] jArr;
        Object[] objArr;
        int i4;
        long[] jArr2;
        Object[] objArr2;
        p0 p0Var2;
        ToggleableState toggleableState2;
        androidx.compose.ui.text.h hVar2;
        g gVar2;
        androidx.compose.ui.semantics.k kVar2;
        a0 a0Var = w.f8255a;
        a0 a0Var2 = androidx.compose.ui.semantics.m.f8229a;
        androidx.compose.ui.semantics.n nVarX = f0Var.x();
        int i5 = 8;
        if (nVarX == null || (p0Var2 = nVarX.f8241a) == null) {
            j2 = 128;
            j3 = 255;
            c2 = 7;
            j4 = -9187201950435737472L;
            zBooleanValue = true;
            toggleableState = null;
            hVar = null;
            gVar = null;
            kVar = null;
            eVar = null;
            z = false;
            qVar = null;
            bool = null;
            z2 = false;
            num = null;
        } else {
            Object[] objArr3 = p0Var2.b;
            j2 = 128;
            Object[] objArr4 = p0Var2.f2183c;
            long[] jArr3 = p0Var2.f2182a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i6 = 0;
                eVar = null;
                j3 = 255;
                z = false;
                toggleableState2 = null;
                hVar2 = null;
                gVar2 = null;
                qVar = null;
                bool = null;
                kVar2 = null;
                z2 = false;
                num = null;
                c2 = 7;
                while (true) {
                    long j5 = jArr3[i6];
                    j4 = -9187201950435737472L;
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                Object obj = objArr3[i9];
                                Object obj2 = objArr4[i9];
                                a0 a0Var3 = (a0) obj;
                                if (Intrinsics.e(a0Var3, w.s)) {
                                    obj2.getClass();
                                    eVar = (e) obj2;
                                } else if (Intrinsics.e(a0Var3, w.f8255a)) {
                                    obj2.getClass();
                                    CharSequence charSequence = (String) CollectionsKt.firstOrNull((List) obj2);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (Intrinsics.e(a0Var3, w.r)) {
                                    obj2.getClass();
                                    qVar = (q) obj2;
                                } else if (Intrinsics.e(a0Var3, w.t)) {
                                    obj2.getClass();
                                    gVar2 = (g) obj2;
                                } else if (Intrinsics.e(a0Var3, w.G)) {
                                    obj2.getClass();
                                    hVar2 = (androidx.compose.ui.text.h) obj2;
                                } else if (Intrinsics.e(a0Var3, w.f8265l)) {
                                    obj2.getClass();
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (Intrinsics.e(a0Var3, w.P)) {
                                    obj2.getClass();
                                    num = (Integer) obj2;
                                } else if (Intrinsics.e(a0Var3, w.L)) {
                                    z2 = true;
                                } else if (Intrinsics.e(a0Var3, w.o)) {
                                    obj2.getClass();
                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                } else if (Intrinsics.e(a0Var3, w.z)) {
                                    obj2.getClass();
                                    kVar2 = (androidx.compose.ui.semantics.k) obj2;
                                } else if (Intrinsics.e(a0Var3, w.J)) {
                                    obj2.getClass();
                                    bool = (Boolean) obj2;
                                } else if (Intrinsics.e(a0Var3, w.K)) {
                                    obj2.getClass();
                                    toggleableState2 = (ToggleableState) obj2;
                                } else if (Intrinsics.e(a0Var3, androidx.compose.ui.semantics.m.b)) {
                                    viewStructure.setClickable(true);
                                } else if (Intrinsics.e(a0Var3, androidx.compose.ui.semantics.m.f8230c)) {
                                    viewStructure.setLongClickable(true);
                                } else if (Intrinsics.e(a0Var3, androidx.compose.ui.semantics.m.w)) {
                                    viewStructure.setFocusable(true);
                                } else if (Intrinsics.e(a0Var3, androidx.compose.ui.semantics.m.f8238k)) {
                                    z = true;
                                }
                            }
                            j5 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            } else {
                j3 = 255;
                c2 = 7;
                j4 = -9187201950435737472L;
                zBooleanValue = true;
                eVar = null;
                z = false;
                toggleableState2 = null;
                hVar2 = null;
                gVar2 = null;
                qVar = null;
                bool = null;
                kVar2 = null;
                z2 = false;
                num = null;
            }
            toggleableState = toggleableState2;
            hVar = hVar2;
            gVar = gVar2;
            kVar = kVar2;
        }
        androidx.compose.ui.semantics.n nVarX2 = f0Var.x();
        if (nVarX2 != null && nVarX2.f8242c && !nVarX2.f8243d) {
            nVarX2 = nVarX2.b();
            l0 l0Var = new l0(((androidx.compose.runtime.collection.b) f0Var.n()).f6309a.f6311c);
            l0Var.c(f0Var.n());
            while (l0Var.i()) {
                f0 f0Var2 = (f0) l0Var.k(l0Var.b - 1);
                androidx.compose.ui.semantics.n nVarX3 = f0Var2.x();
                if (nVarX3 != null && !nVarX3.f8242c) {
                    nVarX2.d(nVarX3);
                    if (!nVarX3.f8243d) {
                        l0Var.c(f0Var2.n());
                    }
                }
            }
        }
        if (nVarX2 != null && (p0Var = nVarX2.f8241a) != null) {
            Object[] objArr5 = p0Var.b;
            Object[] objArr6 = p0Var.f2183c;
            long[] jArr4 = p0Var.f2182a;
            int length2 = jArr4.length - 2;
            i2 = 1;
            if (length2 >= 0) {
                int i10 = 0;
                list = null;
                while (true) {
                    long j6 = jArr4[i10];
                    int i11 = i5;
                    int i12 = i10;
                    if ((((~j6) << c2) & j6 & j4) != j4) {
                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j6 & j3) < j2) {
                                int i15 = (i12 << 3) + i14;
                                Object obj3 = objArr5[i15];
                                Object obj4 = objArr6[i15];
                                jArr2 = jArr4;
                                a0 a0Var4 = (a0) obj3;
                                objArr2 = objArr5;
                                if (Intrinsics.e(a0Var4, w.f8263j)) {
                                    viewStructure.setEnabled(false);
                                } else if (Intrinsics.e(a0Var4, w.C)) {
                                    obj4.getClass();
                                    list = (List) obj4;
                                }
                            } else {
                                jArr2 = jArr4;
                                objArr2 = objArr5;
                            }
                            j6 >>= i11;
                            i14++;
                            objArr5 = objArr2;
                            jArr4 = jArr2;
                        }
                        jArr = jArr4;
                        objArr = objArr5;
                        i4 = i11;
                        if (i13 != i4) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        objArr = objArr5;
                        i4 = i11;
                    }
                    if (i12 == length2) {
                        break;
                    }
                    i10 = i12 + 1;
                    i5 = i4;
                    objArr5 = objArr;
                    jArr4 = jArr;
                }
            }
            numValueOf = Integer.valueOf(f0Var.b);
            if (f0Var.v() == null) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
            i.f(viewStructure, autofillId, iIntValue);
            viewStructure.setId(iIntValue, str, null, null);
            if (eVar != null) {
                numValueOf2 = Integer.valueOf(eVar.f6869a);
            } else if (z) {
                numValueOf2 = Integer.valueOf(i2);
            } else if (toggleableState != null) {
                numValueOf2 = 2;
            } else {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                i.g(viewStructure, numValueOf2.intValue());
            }
            if (hVar != null) {
                i.h(viewStructure, i.b(hVar.b));
            }
            if (gVar != null) {
                i.h(viewStructure, gVar.f6870a);
            }
            if (qVar != null && (strArrQ2 = kotlin.jvm.internal.m.q(qVar)) != null) {
                i.e(viewStructure, strArrQ2);
            }
            bVar.b.k(f0Var.b, new kotlin.jvm.functions.d() { // from class: androidx.compose.ui.autofill.PopulateViewStructure_androidKt$populate$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                    int iIntValue2 = ((Number) obj5).intValue();
                    int iIntValue3 = ((Number) obj6).intValue();
                    int iIntValue4 = ((Number) obj7).intValue();
                    int iIntValue5 = ((Number) obj8).intValue() - iIntValue3;
                    viewStructure.setDimens(iIntValue2, iIntValue3, 0, 0, iIntValue4 - iIntValue2, iIntValue5);
                    return Unit.f87273a;
                }
            });
            if (bool != null) {
                viewStructure.setSelected(bool.booleanValue());
            }
            if (toggleableState != null) {
                viewStructure.setCheckable(i2);
                if (toggleableState == ToggleableState.On) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                viewStructure.setChecked(z6);
            } else if (bool != null && (kVar == null || kVar.f8227a != 4)) {
                viewStructure.setCheckable(true);
                viewStructure.setChecked(bool.booleanValue());
            }
            q.f6877a.getClass();
            String str2 = (String) x.x(kotlin.jvm.internal.m.q(p.b));
            if (qVar == null && (strArrQ = kotlin.jvm.internal.m.q(qVar)) != null) {
                boolean zU = x.u(strArrQ, str2);
                z3 = true;
                boolean z7 = zU;
                if (!z2 || z7) {
                    z4 = z3;
                } else {
                    z4 = false;
                }
                if (!z4 || zBooleanValue) {
                    z5 = z3;
                } else {
                    z5 = false;
                }
                i.i(viewStructure, z5);
                viewStructure.setVisibility(((g1) f0Var.G.f7781e).p1() ? 4 : 0);
                if (list != null) {
                    size = list.size();
                    strT = "";
                    for (i3 = 0; i3 < size; i3++) {
                        strT = androidx.camera.camera2.internal.l.t(androidx.camera.camera2.internal.l.y(strT), ((androidx.compose.ui.text.h) list.get(i3)).b, '\n');
                    }
                    viewStructure.setText(strT);
                    viewStructure.setClassName("android.widget.TextView");
                }
                if (((androidx.compose.runtime.collection.b) f0Var.n()).isEmpty() && kVar != null && (strH0 = com.facebook.appevents.c.H0(kVar.f8227a)) != null) {
                    viewStructure.setClassName(strH0);
                }
                if (z) {
                    viewStructure.setClassName("android.widget.EditText");
                    if (Build.VERSION.SDK_INT >= 28 && num != null) {
                        k.a(viewStructure, num.intValue());
                    }
                    if (z4) {
                        i.j(viewStructure);
                    }
                }
            }
            z3 = true;
            if (z2) {
                z4 = z3;
            } else {
                z4 = z3;
            }
            if (z4) {
                z5 = z3;
            } else {
                z5 = z3;
            }
            i.i(viewStructure, z5);
            viewStructure.setVisibility(((g1) f0Var.G.f7781e).p1() ? 4 : 0);
            if (list != null) {
                size = list.size();
                strT = "";
                while (i3 < size) {
                    strT = androidx.camera.camera2.internal.l.t(androidx.camera.camera2.internal.l.y(strT), ((androidx.compose.ui.text.h) list.get(i3)).b, '\n');
                }
                viewStructure.setText(strT);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (((androidx.compose.runtime.collection.b) f0Var.n()).isEmpty()) {
                viewStructure.setClassName(strH0);
            }
            if (z) {
                viewStructure.setClassName("android.widget.EditText");
                if (Build.VERSION.SDK_INT >= 28) {
                    k.a(viewStructure, num.intValue());
                }
                if (z4) {
                    i.j(viewStructure);
                }
            }
        }
        i2 = 1;
        list = null;
        numValueOf = Integer.valueOf(f0Var.b);
        if (f0Var.v() == null) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        i.f(viewStructure, autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (eVar != null) {
            numValueOf2 = Integer.valueOf(eVar.f6869a);
        } else if (z) {
            numValueOf2 = Integer.valueOf(i2);
        } else if (toggleableState != null) {
            numValueOf2 = 2;
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            i.g(viewStructure, numValueOf2.intValue());
        }
        if (hVar != null) {
            i.h(viewStructure, i.b(hVar.b));
        }
        if (gVar != null) {
            i.h(viewStructure, gVar.f6870a);
        }
        if (qVar != null) {
            i.e(viewStructure, strArrQ2);
        }
        bVar.b.k(f0Var.b, new kotlin.jvm.functions.d() { // from class: androidx.compose.ui.autofill.PopulateViewStructure_androidKt$populate$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.d
            public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                int iIntValue2 = ((Number) obj5).intValue();
                int iIntValue3 = ((Number) obj6).intValue();
                int iIntValue4 = ((Number) obj7).intValue();
                int iIntValue5 = ((Number) obj8).intValue() - iIntValue3;
                viewStructure.setDimens(iIntValue2, iIntValue3, 0, 0, iIntValue4 - iIntValue2, iIntValue5);
                return Unit.f87273a;
            }
        });
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (toggleableState != null) {
            viewStructure.setCheckable(i2);
            if (toggleableState == ToggleableState.On) {
                z6 = true;
            } else {
                z6 = false;
            }
            viewStructure.setChecked(z6);
        } else if (bool != null) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        q.f6877a.getClass();
        String str3 = (String) x.x(kotlin.jvm.internal.m.q(p.b));
        if (qVar == null) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (z2) {
            z4 = z3;
        } else {
            z4 = z3;
        }
        if (z4) {
            z5 = z3;
        } else {
            z5 = z3;
        }
        i.i(viewStructure, z5);
        viewStructure.setVisibility(((g1) f0Var.G.f7781e).p1() ? 4 : 0);
        if (list != null) {
            size = list.size();
            strT = "";
            while (i3 < size) {
                strT = androidx.camera.camera2.internal.l.t(androidx.camera.camera2.internal.l.y(strT), ((androidx.compose.ui.text.h) list.get(i3)).b, '\n');
            }
            viewStructure.setText(strT);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (((androidx.compose.runtime.collection.b) f0Var.n()).isEmpty()) {
            viewStructure.setClassName(strH0);
        }
        if (z) {
            viewStructure.setClassName("android.widget.EditText");
            if (Build.VERSION.SDK_INT >= 28) {
                k.a(viewStructure, num.intValue());
            }
            if (z4) {
                i.j(viewStructure);
            }
        }
    }
}
