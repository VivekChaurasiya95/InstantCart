package in.swiggy.android.compose.search.result.filters;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.f1;
import androidx.compose.foundation.text.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.j1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.z0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {
    /* JADX WARN: Code duplicated, block: B:220:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:223:0x0604  */
    /* JADX WARN: Code duplicated, block: B:224:0x0608  */
    /* JADX WARN: Code duplicated, block: B:228:0x0624  */
    /* JADX WARN: Code duplicated, block: B:229:0x0627  */
    /* JADX WARN: Code duplicated, block: B:232:0x0646  */
    /* JADX WARN: Code duplicated, block: B:234:0x064c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0650  */
    /* JADX WARN: Code duplicated, block: B:237:0x0652  */
    /* JADX WARN: Code duplicated, block: B:240:0x067f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x068e  */
    /* JADX WARN: Code duplicated, block: B:246:0x06c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:252:0x06de  */
    /* JADX WARN: Code duplicated, block: B:253:0x06e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:258:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:259:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:262:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:264:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:265:0x0703  */
    /* JADX WARN: Code duplicated, block: B:269:0x0731  */
    /* JADX WARN: Code duplicated, block: B:270:0x0735  */
    /* JADX WARN: Code duplicated, block: B:273:0x075d  */
    /* JADX WARN: Code duplicated, block: B:277:0x0771  */
    /* JADX WARN: Code duplicated, block: B:280:0x0783 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x0785  */
    /* JADX WARN: Code duplicated, block: B:284:0x0795  */
    /* JADX WARN: Code duplicated, block: B:285:0x0797  */
    /* JADX WARN: Code duplicated, block: B:288:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:289:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:292:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:294:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:296:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:299:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:302:0x0816  */
    /* JADX WARN: Code duplicated, block: B:304:0x081b  */
    /* JADX WARN: Code duplicated, block: B:306:0x0830  */
    /* JADX WARN: Code duplicated, block: B:308:0x0835  */
    /* JADX WARN: Code duplicated, block: B:311:0x0842  */
    /* JADX WARN: Code duplicated, block: B:312:0x0844  */
    /* JADX WARN: Code duplicated, block: B:315:0x084c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x0852  */
    /* JADX WARN: Code duplicated, block: B:320:0x087c  */
    /* JADX WARN: Code duplicated, block: B:322:0x0891  */
    /* JADX WARN: Code duplicated, block: B:323:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:326:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:327:0x090c  */
    /* JADX WARN: Code duplicated, block: B:330:0x0957  */
    /* JADX WARN: Code duplicated, block: B:331:0x095b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0996 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:335:0x0998  */
    /* JADX WARN: Code duplicated, block: B:338:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:339:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:342:0x0a1b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:343:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0a4a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:347:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:350:0x0ad5  */
    /* JADX WARN: Code duplicated, block: B:351:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:354:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:355:0x0ae9  */
    /* JADX WARN: Code duplicated, block: B:358:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:360:0x0b0a  */
    public static final void a(final in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, final String str, final String str2, final boolean z, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, final Function0 function6, final androidx.compose.foundation.lazy.d0 d0Var, final float f2, final float f3, final androidx.compose.ui.q qVar, final b bVar2, final androidx.compose.ui.graphics.painter.c cVar, final androidx.compose.ui.graphics.a0 a0Var, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        float f4;
        androidx.compose.runtime.i0 i0Var;
        Object obj;
        Object obj2;
        Object[] objArr;
        b bVar3;
        h1 h1Var;
        h1 h1Var2;
        h1 h1Var3;
        h1 h1Var4;
        h1 h1Var5;
        h1 h1Var6;
        final h1 h1Var7;
        h1 h1Var8;
        final f2 f2Var;
        h1 h1Var9;
        androidx.compose.ui.unit.d dVar;
        androidx.compose.runtime.i0 i0Var2;
        boolean zG;
        Object objU;
        int i6;
        Object obj3;
        String str3;
        String str4;
        boolean z2;
        boolean z3;
        boolean zG2;
        Object searchMoreFilterChipKt$SearchMoreFilterChip$3$1;
        final h1 h1Var10;
        h1 h1Var11;
        h1 h1Var12;
        h1 h1Var13;
        boolean zG3;
        Object objU2;
        final int i7;
        Integer numValueOf;
        androidx.compose.foundation.layout.f fVar;
        Function0 function7;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        Function1 function11;
        final f2 f2Var2;
        Function2 function12;
        androidx.compose.ui.n nVar;
        Integer num;
        androidx.compose.ui.q qVarS;
        h1 h1Var14;
        h1 h1Var15;
        boolean zG4;
        Object objU3;
        boolean z4;
        androidx.compose.foundation.shape.f fVarB;
        Function0 function13;
        Function1 function14;
        androidx.compose.ui.n nVar2;
        androidx.compose.foundation.shape.f fVar2;
        Function2 function15;
        androidx.compose.ui.q qVarF;
        final int i8;
        h1 h1Var16;
        boolean zG5;
        Object objU4;
        int i9;
        long jD;
        final h1 h1Var17;
        final h1 h1Var18;
        boolean zG6;
        Object objU5;
        boolean zG7;
        Object objU6;
        h1 h1Var19;
        androidx.compose.ui.n nVar3;
        boolean z5;
        boolean z6;
        boolean zG8;
        Object objU7;
        boolean z7;
        UIType uIType;
        boolean z8;
        boolean z9;
        Object objU8;
        UIType uIType2;
        Object objU9;
        int iIntValue;
        Integer numValueOf2;
        int i10;
        int iIntValue2;
        bVar.getClass();
        boolean z10 = bVar.f70651l;
        in.swiggy.android.widget.multisizemxn.item.n nVar4 = bVar.x;
        String str5 = bVar.b;
        String str6 = bVar.f70641a;
        str.getClass();
        str2.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        d0Var.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(244973283);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var3.g(bVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var3.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var3.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var3.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var3.i(function1) ? 16384 : 8192;
        }
        int i11 = i2 & 196608;
        int i12 = Streams.DEFAULT_BUFFER_SIZE;
        if (i11 == 0) {
            i4 |= i0Var3.i(function0) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var3.i(function2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var3.i(function3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= i0Var3.i(function4) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var3.i(function5) ? 536870912 : 268435456;
        }
        int i13 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var3.i(function6) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var3.g(d0Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var3.d(f2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            f4 = f3;
            i5 |= i0Var3.d(f4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            f4 = f3;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var3.g(qVar) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (i0Var3.g(bVar2)) {
                i12 = 131072;
            }
            i5 |= i12;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= (i3 & 2097152) == 0 ? i0Var3.g(cVar) : i0Var3.i(cVar) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var3.g(a0Var) ? 8388608 : 4194304;
        }
        if (i0Var3.Z(i13 & 1, ((i13 & 306783379) == 306783378 && (i5 & 4793491) == 4793490) ? false : true)) {
            boolean zG9 = i0Var3.g(str6);
            Object objU10 = i0Var3.U();
            Object obj4 = androidx.compose.runtime.l.f6605a;
            if (zG9 || objU10 == obj4) {
                objU10 = defpackage.w.d(i0Var3);
            }
            androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) objU10;
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var3.k(i1.f8067i);
            f2 f2Var3 = (f2) i0Var3.k(i1.q);
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
            i0Var3.j0(-803849705);
            int iS = dVar2.S(kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.more_chip_expanded_width));
            i0Var3.s(false);
            i0Var3.j0(-803846103);
            int iS2 = dVar2.S(kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.dimen_22dp));
            i0Var3.s(false);
            i0Var3.j0(-803842866);
            int iS3 = dVar2.S(kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.spacing_x_small));
            i0Var3.s(false);
            i0Var3.j0(-803839479);
            int iS4 = dVar2.S(kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.dimen_12dp));
            i0Var3.s(false);
            int i14 = iS4 * 2;
            i0Var3.j0(-803836287);
            int iS5 = dVar2.S(kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.dimen_6dp) + kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.dimen_16dp));
            i0Var3.s(false);
            i0Var3.j0(-803831455);
            int iS6 = dVar2.S(kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.dimen_6dp) + kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.dimen_12dp));
            i0Var3.s(false);
            int iS7 = dVar2.S(f2);
            int iS8 = dVar2.S(f4) - iS3;
            int i15 = iS8 < 0 ? 0 : iS8;
            z0 z0VarE = in.swiggy.android.discovery.viewmodels.l.E(i0Var3);
            int i16 = i15;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            b1 b1VarF = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var3);
            int iB = b(z0VarE, b1VarF, dVar2, str5) + i14;
            if (nVar4 == null) {
                iS5 = 0;
            }
            int i17 = iB + iS5;
            h1 h1VarW = androidx.compose.runtime.t.w(function6, i0Var3);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function1, i0Var3);
            h1 h1VarW3 = androidx.compose.runtime.t.w(function2, i0Var3);
            h1 h1VarW4 = androidx.compose.runtime.t.w(function5, i0Var3);
            h1 h1VarW5 = androidx.compose.runtime.t.w(function3, i0Var3);
            h1 h1VarW6 = androidx.compose.runtime.t.w(Boolean.valueOf(z), i0Var3);
            h1 h1VarW7 = androidx.compose.runtime.t.w(bVar2 != null ? bVar2.f36676a : null, i0Var3);
            boolean zG10 = i0Var3.g(str6);
            Object objU11 = i0Var3.U();
            if (zG10 || objU11 == obj4) {
                objU11 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU11);
            }
            h1 h1Var20 = (h1) objU11;
            boolean zG11 = i0Var3.g(str6);
            Object objU12 = i0Var3.U();
            if (zG11 || objU12 == obj4) {
                objU12 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU12);
            }
            h1 h1Var21 = (h1) objU12;
            boolean zG12 = i0Var3.g(str6);
            Object objU13 = i0Var3.U();
            if (zG12 || objU13 == obj4) {
                objU13 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU13);
            }
            h1 h1Var22 = (h1) objU13;
            boolean zG13 = i0Var3.g(str6);
            Object objU14 = i0Var3.U();
            if (zG13 || objU14 == obj4) {
                objU14 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU14);
            }
            h1 h1Var23 = (h1) objU14;
            boolean zG14 = i0Var3.g(str6);
            Object objU15 = i0Var3.U();
            if (zG14 || objU15 == obj4) {
                objU15 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU15);
            }
            h1 h1Var24 = (h1) objU15;
            boolean zG15 = i0Var3.g(str6);
            Object objU16 = i0Var3.U();
            if (zG15 || objU16 == obj4) {
                objU16 = androidx.compose.runtime.t.p(0);
                i0Var3.t0(objU16);
            }
            h1 h1Var25 = (h1) objU16;
            boolean zG16 = i0Var3.g(str6);
            Object objU17 = i0Var3.U();
            if (zG16 || objU17 == obj4) {
                objU17 = androidx.compose.runtime.t.p(null);
                i0Var3.t0(objU17);
            }
            h1 h1Var26 = (h1) objU17;
            boolean zG17 = i0Var3.g(str6);
            Object objU18 = i0Var3.U();
            if (zG17 || objU18 == obj4) {
                objU18 = androidx.compose.runtime.t.p(0);
                i0Var3.t0(objU18);
            }
            h1 h1Var27 = (h1) objU18;
            boolean zG18 = i0Var3.g(str6);
            Object objU19 = i0Var3.U();
            if (zG18 || objU19 == obj4) {
                objU19 = androidx.compose.runtime.t.p(null);
                i0Var3.t0(objU19);
            }
            h1 h1Var28 = (h1) objU19;
            Boolean bool = (Boolean) ((Function0) h1VarW.getValue()).invoke();
            bool.getClass();
            Object[] objArr2 = {str6, Boolean.valueOf(z), bVar2 != null ? bVar2.f36676a : null, d0Var, bool};
            int i18 = i13 & 7168;
            int i19 = i5 & 458752;
            boolean zG19 = (i18 == 2048) | (i19 == 131072) | i0Var3.g(h1Var26) | i0Var3.g(h1VarW) | i0Var3.e(iS) | i0Var3.g(h1Var28) | ((i5 & 112) == 32) | ((i13 & 14) == 4) | i0Var3.g(h1Var25) | i0Var3.e(i17) | i0Var3.g(z0VarE) | i0Var3.g(b1VarF) | i0Var3.g(dVar2) | i0Var3.e(i14) | i0Var3.e(iS6) | i0Var3.e(iS7) | i0Var3.e(iS2) | i0Var3.e(i16) | i0Var3.g(h1Var27) | i0Var3.e(iS3) | i0Var3.g(h1Var23) | i0Var3.g(f2Var3) | i0Var3.i(jVar) | i0Var3.g(h1Var22) | i0Var3.g(h1Var24) | i0Var3.g(h1VarW2) | i0Var3.g(h1Var20) | i0Var3.g(h1VarW6) | i0Var3.g(h1VarW7) | i0Var3.g(rVar) | i0Var3.g(h1VarW3) | i0Var3.g(h1VarW4) | i0Var3.g(h1VarW5);
            Object objU20 = i0Var3.U();
            if (zG19) {
                obj = obj4;
            } else {
                obj = obj4;
                if (objU20 != obj) {
                    obj2 = obj;
                    h1Var2 = h1VarW;
                    objArr = objArr2;
                    i0Var2 = i0Var3;
                    h1Var4 = h1Var23;
                    dVar = dVar2;
                    f2Var = f2Var3;
                    h1Var8 = h1VarW5;
                    h1Var7 = h1Var20;
                    bVar3 = bVar2;
                    h1Var3 = h1Var28;
                    h1Var = h1Var25;
                    h1Var9 = h1Var26;
                    h1Var5 = h1Var22;
                    h1Var6 = h1Var24;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) objU20, i0Var2);
                Function0 function16 = (Function0) h1Var3.getValue();
                zG = i0Var2.g(h1Var7) | i0Var2.g(h1Var2) | i0Var2.g(h1Var3);
                objU = i0Var2.U();
                if (zG) {
                    i6 = i17;
                    obj3 = obj2;
                } else {
                    i6 = i17;
                    obj3 = obj2;
                    if (objU == obj3) {
                        str3 = null;
                    }
                    androidx.compose.runtime.j.i(function16, bool, (Function2) objU, i0Var2);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (bVar3 != null) {
                        str4 = bVar3.f36676a;
                    } else {
                        str4 = str3;
                    }
                    Boolean bool2 = (Boolean) h1Var21.getValue();
                    bool2.getClass();
                    Boolean bool3 = (Boolean) h1Var4.getValue();
                    bool3.getClass();
                    Object[] objArr3 = {boolValueOf, str4, bool2, bool3};
                    if (i18 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i19 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zG2 = z2 | z3 | i0Var2.g(h1Var5) | i0Var2.g(h1Var21) | i0Var2.g(h1Var4) | i0Var2.g(h1Var2) | i0Var2.g(h1Var6) | i0Var2.g(h1Var8);
                    Object objU21 = i0Var2.U();
                    if (!zG2 || objU21 == obj3) {
                        h1 h1Var29 = h1Var6;
                        h1 h1Var30 = h1Var2;
                        h1 h1Var31 = h1Var8;
                        searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var30, h1Var29, h1Var31, null);
                        h1Var10 = h1Var21;
                        h1Var11 = h1Var29;
                        h1Var12 = h1Var31;
                        h1Var13 = h1Var30;
                        i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
                    } else {
                        h1Var11 = h1Var6;
                        h1Var12 = h1Var8;
                        searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = objU21;
                        h1Var10 = h1Var21;
                        h1Var13 = h1Var2;
                    }
                    androidx.compose.runtime.j.j(objArr3, (Function2) searchMoreFilterChipKt$SearchMoreFilterChip$3$1, i0Var2);
                    zG3 = i0Var2.g(h1Var7) | i0Var2.g(h1Var10) | i0Var2.g(f2Var);
                    objU2 = i0Var2.U();
                    if (!zG3 || objU2 == obj3) {
                        i7 = 0;
                        objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                int i20 = i7;
                                h1 h1Var32 = h1Var10;
                                h1 h1Var33 = h1Var7;
                                f2 f2Var4 = f2Var;
                                switch (i20) {
                                    case 0:
                                        ((androidx.compose.runtime.d0) obj5).getClass();
                                        return new l(f2Var4, h1Var33, h1Var32);
                                    default:
                                        ((f1) obj5).getClass();
                                        if (((Boolean) ((Function0) h1Var33.getValue()).invoke()).booleanValue()) {
                                            h1Var32.setValue(Boolean.FALSE);
                                            if (f2Var4 != null) {
                                                ((j1) f2Var4).a();
                                            }
                                        }
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var2.t0(objU2);
                    } else {
                        i7 = 0;
                    }
                    androidx.compose.runtime.j.e(str6, (Function1) objU2, i0Var2);
                    numValueOf = (Integer) h1Var9.getValue();
                    if (numValueOf == null) {
                        if (z && bVar3 == null) {
                            numValueOf = null;
                        } else {
                            iIntValue = ((Number) h1Var.getValue()).intValue();
                            numValueOf2 = Integer.valueOf(iIntValue);
                            if (iIntValue > 0) {
                                i10 = 1;
                            } else {
                                i10 = i7;
                            }
                            if (i10 == 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                iIntValue2 = numValueOf2.intValue();
                            } else {
                                iIntValue2 = i6;
                            }
                            numValueOf = Integer.valueOf(iIntValue2);
                        }
                    }
                    androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
                    fVar = androidx.compose.foundation.layout.k.f3586a;
                    i2 i2VarA = g2.a(fVar, fVar3, i0Var2, i7);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    function7 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function7);
                    } else {
                        i0Var2.w0();
                    }
                    function8 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function8);
                    function9 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function9);
                    Integer numValueOf3 = Integer.valueOf(iHashCode);
                    function10 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf3, function10);
                    function11 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function11);
                    f2Var2 = f2Var;
                    function12 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function12);
                    nVar = androidx.compose.ui.n.b;
                    num = numValueOf;
                    if (numValueOf != null || (qVarS = n2.s(nVar, dVar.n0(num.intValue()))) == null) {
                        qVarS = nVar;
                    }
                    h1Var14 = h1Var5;
                    h1Var15 = h1Var;
                    zG4 = i0Var2.g(h1Var15);
                    objU3 = i0Var2.U();
                    androidx.compose.ui.unit.d dVar3 = dVar;
                    if (zG4 || objU3 == obj3) {
                        objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarS, (Function1) objU3);
                    if (num != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarH);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function7);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function8);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function9);
                    androidx.activity.a.u(iHashCode2, i0Var2, function10, i0Var2, function11);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function12);
                    if (bVar3 != 0) {
                        i0Var2.j0(1435770088);
                        in.swiggy.android.dls.compose.filterchip.model.a aVar = new in.swiggy.android.dls.compose.filterchip.model.a(bVar3.f36677c.f36667c);
                        String str7 = bVar.f70641a;
                        if (z10) {
                            uIType2 = UIType.SWIGGY_AI;
                        } else {
                            uIType2 = UIType.DEFAULT;
                        }
                        UIType uIType3 = uIType2;
                        objU9 = i0Var2.U();
                        if (objU9 == obj3) {
                            objU9 = new le(12);
                            i0Var2.t0(objU9);
                        }
                        in.swiggy.android.dls.compose.filterchip.model.d dVar4 = new in.swiggy.android.dls.compose.filterchip.model.d(aVar, str7, uIType3, (Function1) objU9, 4);
                        i0Var = i0Var2;
                        com.google.android.play.core.splitinstall.o.f(dVar4, true, null, i0Var, 48, 4);
                        i0Var.s(false);
                    } else {
                        i0Var = i0Var2;
                        if (z) {
                            i0Var.j0(1437072057);
                            fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_x_small));
                            if (cVar != null) {
                                function15 = function10;
                                nVar2 = nVar;
                                function13 = function7;
                                fVar2 = fVarB;
                                function14 = function11;
                                qVarF = androidx.compose.ui.draw.n.c(nVar2, cVar, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52);
                            } else {
                                function13 = function7;
                                function14 = function11;
                                nVar2 = nVar;
                                fVar2 = fVarB;
                                function15 = function10;
                                qVarF = null;
                            }
                            if (qVarF == null) {
                                r0.j0(2124575819);
                                r0.j0(468356887);
                                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var);
                                r0.s(false);
                                androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(nVar2, wVar.Q1(), fVar2);
                                float fJ = kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_1dp);
                                r0.j0(468356887);
                                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var);
                                r0.s(false);
                                qVarF = androidx.compose.foundation.p.f(qVarD3, fJ, wVar2.I(), fVar2);
                                i0Var.s(false);
                            } else {
                                r0.j0(2124567759);
                                r0.s(false);
                            }
                            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.filter_chip_new_height)).then(qVarF), fVar2));
                            i2 i2VarA2 = g2.a(fVar, androidx.compose.ui.b.f6888k, r0, 48);
                            int iHashCode3 = Long.hashCode(r0.T);
                            androidx.compose.runtime.internal.k kVarM3 = r0.m();
                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(r0, qVarM);
                            r0.n0();
                            if (r0.S) {
                                r0.l(function13);
                            } else {
                                r0.w0();
                            }
                            androidx.compose.runtime.j.r(r0, i2VarA2, function8);
                            androidx.compose.runtime.j.r(r0, kVarM3, function9);
                            androidx.activity.a.u(iHashCode3, r0, function15, r0, function14);
                            i8 = 1;
                            androidx.compose.ui.q qVarC = androidx.compose.ui.focus.t.c(androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(r0, qVarD4, function12, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), rVar);
                            h1Var16 = h1Var10;
                            zG5 = r0.g(h1Var16) | r0.g(h1Var14);
                            objU4 = r0.U();
                            Object obj5 = obj3;
                            if (zG5 || objU4 == obj5) {
                                objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                                r0.t0(objU4);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU4);
                            b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, r0), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGH_EMPHASIS, r0), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                            if (a0Var == null) {
                                r0.j0(-2043148328);
                                r0.j0(468356887);
                                i9 = 0;
                                jD = com.airbnb.lottie.compose.a.D(r0, false, (in.swiggy.android.dls.compose.theme.w) r0.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                            } else {
                                i9 = 0;
                                r0.j0(-2043149382);
                                r0.s(false);
                                jD = a0Var.f7017a;
                            }
                            androidx.compose.ui.graphics.b1 b1Var = new androidx.compose.ui.graphics.b1(jD);
                            androidx.compose.foundation.text.h1 h1Var32 = new androidx.compose.foundation.text.h1(i9, 1, 7, 115);
                            h1Var17 = h1Var13;
                            h1Var18 = h1Var11;
                            zG6 = r0.g(h1Var17) | r0.g(h1Var18) | r0.g(f2Var2);
                            objU5 = r0.U();
                            if (zG6 || objU5 == obj5) {
                                objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        int i20 = i8;
                                        h1 h1Var33 = h1Var18;
                                        h1 h1Var34 = h1Var17;
                                        f2 f2Var4 = f2Var2;
                                        switch (i20) {
                                            case 0:
                                                ((androidx.compose.runtime.d0) obj6).getClass();
                                                return new l(f2Var4, h1Var34, h1Var33);
                                            default:
                                                ((f1) obj6).getClass();
                                                if (((Boolean) ((Function0) h1Var34.getValue()).invoke()).booleanValue()) {
                                                    h1Var33.setValue(Boolean.FALSE);
                                                    if (f2Var4 != null) {
                                                        ((j1) f2Var4).a();
                                                    }
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                };
                                r0.t0(objU5);
                            }
                            g1 g1Var = new g1((Function1) objU5, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62);
                            zG7 = r0.g(h1Var17) | r0.g(h1VarW2);
                            objU6 = r0.U();
                            if (zG7 || objU6 == obj5) {
                                objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                                r0.t0(objU6);
                            }
                            h1Var19 = h1Var12;
                            androidx.compose.foundation.text.k.b(str2, (Function1) objU6, qVarB, false, false, b1VarB, h1Var32, g1Var, true, 0, 0, null, null, null, b1Var, androidx.compose.runtime.internal.g.d(1700399380, new in.swiggy.android.accounts.components.ui.footer.a(str2, str), r0), r0, ((i13 >> 6) & 14) | 102236160, 196608, 15896);
                            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, r0, 0);
                            androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_DISABLED, r0), 5);
                            nVar3 = nVar2;
                            androidx.compose.ui.q qVarO = n2.o(nVar3, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp));
                            boolean zG20 = r0.g(h1Var17);
                            if ((i13 & 896) == 256) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            boolean zG21 = zG20 | z5 | r0.g(h1Var18);
                            if ((i13 & 234881024) == 67108864) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            zG8 = zG21 | z6 | r0.g(h1VarW2) | r0.g(rVar) | r0.g(h1Var19);
                            objU7 = r0.U();
                            if (zG8 || objU7 == obj5) {
                                in.swiggy.android.commonapp.search.compose.suggestion.b bVar4 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                                r0.t0(bVar4);
                                objU7 = bVar4;
                            }
                            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU7, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, r0, 56, 56);
                            i0Var = r0;
                            z7 = true;
                            i0Var.s(true);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1436453390);
                            in.swiggy.android.dls.compose.filterchip.model.c cVar2 = new in.swiggy.android.dls.compose.filterchip.model.c(str5, str, nVar4);
                            String str8 = bVar.f70641a;
                            if (r18 != 0) {
                                uIType = UIType.SWIGGY_AI;
                            } else {
                                uIType = UIType.DEFAULT;
                            }
                            UIType uIType4 = uIType;
                            boolean zG22 = i0Var.g(h1Var13);
                            if ((r53 & 458752) == 131072) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z9 = zG22 | z8;
                            objU8 = i0Var.U();
                            if (z9 || objU8 == obj3) {
                                objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                                i0Var.t0(objU8);
                            }
                            com.google.android.play.core.splitinstall.o.f(new in.swiggy.android.dls.compose.filterchip.model.d(cVar2, str8, uIType4, (Function1) objU8, 4), false, null, i0Var, 48, 4);
                            i0Var.s(false);
                        }
                        i0Var.s(z7);
                        n1.a(i0Var, n2.s(nVar3, dVar3.n0(((Number) h1Var27.getValue()).intValue())));
                        i0Var.s(z7);
                    }
                    nVar3 = nVar;
                    z7 = true;
                    i0Var.s(z7);
                    n1.a(i0Var, n2.s(nVar3, dVar3.n0(((Number) h1Var27.getValue()).intValue())));
                    i0Var.s(z7);
                }
                str3 = null;
                objU = new SearchMoreFilterChipKt$SearchMoreFilterChip$2$1(h1Var7, h1Var2, h1Var3, null);
                i0Var2.t0(objU);
                androidx.compose.runtime.j.i(function16, bool, (Function2) objU, i0Var2);
                Boolean boolValueOf2 = Boolean.valueOf(z);
                if (bVar3 != null) {
                    str4 = bVar3.f36676a;
                } else {
                    str4 = str3;
                }
                Boolean bool4 = (Boolean) h1Var21.getValue();
                bool4.getClass();
                Boolean bool5 = (Boolean) h1Var4.getValue();
                bool5.getClass();
                Object[] objArr4 = {boolValueOf2, str4, bool4, bool5};
                if (i18 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i19 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zG2 = z2 | z3 | i0Var2.g(h1Var5) | i0Var2.g(h1Var21) | i0Var2.g(h1Var4) | i0Var2.g(h1Var2) | i0Var2.g(h1Var6) | i0Var2.g(h1Var8);
                Object objU22 = i0Var2.U();
                if (zG2) {
                    h1 h1Var210 = h1Var6;
                    h1 h1Var33 = h1Var2;
                    h1 h1Var34 = h1Var8;
                    searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var33, h1Var210, h1Var34, null);
                    h1Var10 = h1Var21;
                    h1Var11 = h1Var210;
                    h1Var12 = h1Var34;
                    h1Var13 = h1Var33;
                    i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
                } else {
                    h1 h1Var211 = h1Var6;
                    h1 h1Var35 = h1Var2;
                    h1 h1Var36 = h1Var8;
                    searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var35, h1Var211, h1Var36, null);
                    h1Var10 = h1Var21;
                    h1Var11 = h1Var211;
                    h1Var12 = h1Var36;
                    h1Var13 = h1Var35;
                    i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
                }
                androidx.compose.runtime.j.j(objArr4, (Function2) searchMoreFilterChipKt$SearchMoreFilterChip$3$1, i0Var2);
                zG3 = i0Var2.g(h1Var7) | i0Var2.g(h1Var10) | i0Var2.g(f2Var);
                objU2 = i0Var2.U();
                if (zG3) {
                    i7 = 0;
                    objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i20 = i7;
                            h1 h1Var37 = h1Var10;
                            h1 h1Var38 = h1Var7;
                            f2 f2Var4 = f2Var;
                            switch (i20) {
                                case 0:
                                    ((androidx.compose.runtime.d0) obj6).getClass();
                                    return new l(f2Var4, h1Var38, h1Var37);
                                default:
                                    ((f1) obj6).getClass();
                                    if (((Boolean) ((Function0) h1Var38.getValue()).invoke()).booleanValue()) {
                                        h1Var37.setValue(Boolean.FALSE);
                                        if (f2Var4 != null) {
                                            ((j1) f2Var4).a();
                                        }
                                    }
                                    return Unit.f87273a;
                            }
                        }
                    };
                    i0Var2.t0(objU2);
                } else {
                    i7 = 0;
                    objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i20 = i7;
                            h1 h1Var37 = h1Var10;
                            h1 h1Var38 = h1Var7;
                            f2 f2Var4 = f2Var;
                            switch (i20) {
                                case 0:
                                    ((androidx.compose.runtime.d0) obj6).getClass();
                                    return new l(f2Var4, h1Var38, h1Var37);
                                default:
                                    ((f1) obj6).getClass();
                                    if (((Boolean) ((Function0) h1Var38.getValue()).invoke()).booleanValue()) {
                                        h1Var37.setValue(Boolean.FALSE);
                                        if (f2Var4 != null) {
                                            ((j1) f2Var4).a();
                                        }
                                    }
                                    return Unit.f87273a;
                            }
                        }
                    };
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.j.e(str6, (Function1) objU2, i0Var2);
                numValueOf = (Integer) h1Var9.getValue();
                if (numValueOf == null) {
                    if (z) {
                        iIntValue = ((Number) h1Var.getValue()).intValue();
                        numValueOf2 = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            i10 = 1;
                        } else {
                            i10 = i7;
                        }
                        if (i10 == 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = i6;
                        }
                        numValueOf = Integer.valueOf(iIntValue2);
                    } else {
                        iIntValue = ((Number) h1Var.getValue()).intValue();
                        numValueOf2 = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            i10 = 1;
                        } else {
                            i10 = i7;
                        }
                        if (i10 == 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = i6;
                        }
                        numValueOf = Integer.valueOf(iIntValue2);
                    }
                }
                androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6887j;
                fVar = androidx.compose.foundation.layout.k.f3586a;
                i2 i2VarA3 = g2.a(fVar, fVar4, i0Var2, i7);
                int iHashCode4 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function7 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function7);
                } else {
                    i0Var2.w0();
                }
                function8 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA3, function8);
                function9 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function9);
                Integer numValueOf4 = Integer.valueOf(iHashCode4);
                function10 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf4, function10);
                function11 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function11);
                f2Var2 = f2Var;
                function12 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD5, function12);
                nVar = androidx.compose.ui.n.b;
                num = numValueOf;
                if (numValueOf != null) {
                    qVarS = nVar;
                } else {
                    qVarS = nVar;
                }
                h1Var14 = h1Var5;
                h1Var15 = h1Var;
                zG4 = i0Var2.g(h1Var15);
                objU3 = i0Var2.U();
                androidx.compose.ui.unit.d dVar5 = dVar;
                if (zG4) {
                    objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarH2 = androidx.compose.ui.layout.f0.h(qVarS, (Function1) objU3);
                if (num != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                int iHashCode5 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarH2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function7);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD2, function8);
                androidx.compose.runtime.j.r(i0Var2, kVarM5, function9);
                androidx.activity.a.u(iHashCode5, i0Var2, function10, i0Var2, function11);
                androidx.compose.runtime.j.r(i0Var2, qVarD6, function12);
                if (bVar3 != 0) {
                    i0Var2.j0(1435770088);
                    in.swiggy.android.dls.compose.filterchip.model.a aVar2 = new in.swiggy.android.dls.compose.filterchip.model.a(bVar3.f36677c.f36667c);
                    String str9 = bVar.f70641a;
                    if (z10) {
                        uIType2 = UIType.SWIGGY_AI;
                    } else {
                        uIType2 = UIType.DEFAULT;
                    }
                    UIType uIType5 = uIType2;
                    objU9 = i0Var2.U();
                    if (objU9 == obj3) {
                        objU9 = new le(12);
                        i0Var2.t0(objU9);
                    }
                    in.swiggy.android.dls.compose.filterchip.model.d dVar6 = new in.swiggy.android.dls.compose.filterchip.model.d(aVar2, str9, uIType5, (Function1) objU9, 4);
                    i0Var = i0Var2;
                    com.google.android.play.core.splitinstall.o.f(dVar6, true, null, i0Var, 48, 4);
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    if (z) {
                        i0Var.j0(1436453390);
                        in.swiggy.android.dls.compose.filterchip.model.c cVar3 = new in.swiggy.android.dls.compose.filterchip.model.c(str5, str, nVar4);
                        String str10 = bVar.f70641a;
                        if (r18 != 0) {
                            uIType = UIType.SWIGGY_AI;
                        } else {
                            uIType = UIType.DEFAULT;
                        }
                        UIType uIType6 = uIType;
                        boolean zG23 = i0Var.g(h1Var13);
                        if ((r53 & 458752) == 131072) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = zG23 | z8;
                        objU8 = i0Var.U();
                        if (z9) {
                            objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                            i0Var.t0(objU8);
                        } else {
                            objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                            i0Var.t0(objU8);
                        }
                        com.google.android.play.core.splitinstall.o.f(new in.swiggy.android.dls.compose.filterchip.model.d(cVar3, str10, uIType6, (Function1) objU8, 4), false, null, i0Var, 48, 4);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1437072057);
                        fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_x_small));
                        if (cVar != null) {
                            function15 = function10;
                            nVar2 = nVar;
                            function13 = function7;
                            fVar2 = fVarB;
                            function14 = function11;
                            qVarF = androidx.compose.ui.draw.n.c(nVar2, cVar, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52);
                        } else {
                            function13 = function7;
                            function14 = function11;
                            nVar2 = nVar;
                            fVar2 = fVarB;
                            function15 = function10;
                            qVarF = null;
                        }
                        if (qVarF == null) {
                            r0.j0(2124575819);
                            r0.j0(468356887);
                            z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var2);
                            r0.s(false);
                            androidx.compose.ui.q qVarD7 = androidx.compose.foundation.p.d(nVar2, wVar3.Q1(), fVar2);
                            float fJ2 = kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_1dp);
                            r0.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var2);
                            r0.s(false);
                            qVarF = androidx.compose.foundation.p.f(qVarD7, fJ2, wVar4.I(), fVar2);
                            i0Var.s(false);
                        } else {
                            r0.j0(2124567759);
                            r0.s(false);
                        }
                        androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.filter_chip_new_height)).then(qVarF), fVar2));
                        i2 i2VarA4 = g2.a(fVar, androidx.compose.ui.b.f6888k, r0, 48);
                        int iHashCode6 = Long.hashCode(r0.T);
                        androidx.compose.runtime.internal.k kVarM6 = r0.m();
                        androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(r0, qVarM2);
                        r0.n0();
                        if (r0.S) {
                            r0.l(function13);
                        } else {
                            r0.w0();
                        }
                        androidx.compose.runtime.j.r(r0, i2VarA4, function8);
                        androidx.compose.runtime.j.r(r0, kVarM6, function9);
                        androidx.activity.a.u(iHashCode6, r0, function15, r0, function14);
                        i8 = 1;
                        androidx.compose.ui.q qVarC2 = androidx.compose.ui.focus.t.c(androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(r0, qVarD8, function12, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), rVar);
                        h1Var16 = h1Var10;
                        zG5 = r0.g(h1Var16) | r0.g(h1Var14);
                        objU4 = r0.U();
                        Object obj6 = obj3;
                        if (zG5) {
                            objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                            r0.t0(objU4);
                        } else {
                            objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                            r0.t0(objU4);
                        }
                        androidx.compose.ui.q qVarB2 = androidx.compose.ui.focus.c.b(qVarC2, (Function1) objU4);
                        b1 b1VarB2 = b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, r0), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGH_EMPHASIS, r0), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        if (a0Var == null) {
                            r0.j0(-2043148328);
                            r0.j0(468356887);
                            i9 = 0;
                            jD = com.airbnb.lottie.compose.a.D(r0, false, (in.swiggy.android.dls.compose.theme.w) r0.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        } else {
                            i9 = 0;
                            r0.j0(-2043149382);
                            r0.s(false);
                            jD = a0Var.f7017a;
                        }
                        androidx.compose.ui.graphics.b1 b1Var2 = new androidx.compose.ui.graphics.b1(jD);
                        androidx.compose.foundation.text.h1 h1Var37 = new androidx.compose.foundation.text.h1(i9, 1, 7, 115);
                        h1Var17 = h1Var13;
                        h1Var18 = h1Var11;
                        zG6 = r0.g(h1Var17) | r0.g(h1Var18) | r0.g(f2Var2);
                        objU5 = r0.U();
                        if (zG6) {
                            objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    int i20 = i8;
                                    h1 h1Var38 = h1Var18;
                                    h1 h1Var39 = h1Var17;
                                    f2 f2Var4 = f2Var2;
                                    switch (i20) {
                                        case 0:
                                            ((androidx.compose.runtime.d0) obj7).getClass();
                                            return new l(f2Var4, h1Var39, h1Var38);
                                        default:
                                            ((f1) obj7).getClass();
                                            if (((Boolean) ((Function0) h1Var39.getValue()).invoke()).booleanValue()) {
                                                h1Var38.setValue(Boolean.FALSE);
                                                if (f2Var4 != null) {
                                                    ((j1) f2Var4).a();
                                                }
                                            }
                                            return Unit.f87273a;
                                    }
                                }
                            };
                            r0.t0(objU5);
                        } else {
                            objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    int i20 = i8;
                                    h1 h1Var38 = h1Var18;
                                    h1 h1Var39 = h1Var17;
                                    f2 f2Var4 = f2Var2;
                                    switch (i20) {
                                        case 0:
                                            ((androidx.compose.runtime.d0) obj7).getClass();
                                            return new l(f2Var4, h1Var39, h1Var38);
                                        default:
                                            ((f1) obj7).getClass();
                                            if (((Boolean) ((Function0) h1Var39.getValue()).invoke()).booleanValue()) {
                                                h1Var38.setValue(Boolean.FALSE);
                                                if (f2Var4 != null) {
                                                    ((j1) f2Var4).a();
                                                }
                                            }
                                            return Unit.f87273a;
                                    }
                                }
                            };
                            r0.t0(objU5);
                        }
                        g1 g1Var2 = new g1((Function1) objU5, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62);
                        zG7 = r0.g(h1Var17) | r0.g(h1VarW2);
                        objU6 = r0.U();
                        if (zG7) {
                            objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                            r0.t0(objU6);
                        } else {
                            objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                            r0.t0(objU6);
                        }
                        h1Var19 = h1Var12;
                        androidx.compose.foundation.text.k.b(str2, (Function1) objU6, qVarB2, false, false, b1VarB2, h1Var37, g1Var2, true, 0, 0, null, null, null, b1Var2, androidx.compose.runtime.internal.g.d(1700399380, new in.swiggy.android.accounts.components.ui.footer.a(str2, str), r0), r0, ((i13 >> 6) & 14) | 102236160, 196608, 15896);
                        androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, r0, 0);
                        androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_DISABLED, r0), 5);
                        nVar3 = nVar2;
                        androidx.compose.ui.q qVarO2 = n2.o(nVar3, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp));
                        boolean zG24 = r0.g(h1Var17);
                        if ((i13 & 896) == 256) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean zG25 = zG24 | z5 | r0.g(h1Var18);
                        if ((i13 & 234881024) == 67108864) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zG8 = zG25 | z6 | r0.g(h1VarW2) | r0.g(rVar) | r0.g(h1Var19);
                        objU7 = r0.U();
                        if (zG8) {
                            in.swiggy.android.commonapp.search.compose.suggestion.b bVar5 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                            r0.t0(bVar5);
                            objU7 = bVar5;
                        } else {
                            in.swiggy.android.commonapp.search.compose.suggestion.b bVar6 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                            r0.t0(bVar6);
                            objU7 = bVar6;
                        }
                        androidx.compose.foundation.p.a(cVarA1, null, androidx.compose.foundation.p.k(qVarO2, false, null, null, null, (Function0) objU7, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, r0, 56, 56);
                        i0Var = r0;
                        z7 = true;
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    i0Var.s(z7);
                    n1.a(i0Var, n2.s(nVar3, dVar5.n0(((Number) h1Var27.getValue()).intValue())));
                    i0Var.s(z7);
                }
                nVar3 = nVar;
                z7 = true;
                i0Var.s(z7);
                n1.a(i0Var, n2.s(nVar3, dVar5.n0(((Number) h1Var27.getValue()).intValue())));
                i0Var.s(z7);
            }
            obj2 = obj;
            objArr = objArr2;
            bVar3 = bVar2;
            h1Var = h1Var25;
            objU20 = new SearchMoreFilterChipKt$SearchMoreFilterChip$1$1(z, bVar3, iS, d0Var, i17, i14, iS6, iS7, iS2, i16, iS3, f2Var3, jVar, h1Var26, h1VarW, h1Var28, bVar, h1Var, z0VarE, b1VarF, dVar2, h1Var27, h1Var23, h1Var22, h1Var24, h1VarW2, h1Var20, h1VarW6, h1VarW7, rVar, h1VarW3, h1VarW4, h1VarW5, null);
            i17 = i17;
            h1Var2 = h1VarW;
            h1Var3 = h1Var28;
            h1Var4 = h1Var23;
            h1Var5 = h1Var22;
            h1Var6 = h1Var24;
            h1Var7 = h1Var20;
            h1Var8 = h1VarW5;
            f2Var = f2Var3;
            h1Var9 = h1Var26;
            dVar = dVar2;
            i0Var2 = i0Var3;
            i0Var2.t0(objU20);
            androidx.compose.runtime.j.j(objArr, (Function2) objU20, i0Var2);
            Function0 function17 = (Function0) h1Var3.getValue();
            zG = i0Var2.g(h1Var7) | i0Var2.g(h1Var2) | i0Var2.g(h1Var3);
            objU = i0Var2.U();
            if (zG) {
                i6 = i17;
                obj3 = obj2;
                if (objU == obj3) {
                    str3 = null;
                }
                androidx.compose.runtime.j.i(function17, bool, (Function2) objU, i0Var2);
                Boolean boolValueOf3 = Boolean.valueOf(z);
                if (bVar3 != null) {
                    str4 = bVar3.f36676a;
                } else {
                    str4 = str3;
                }
                Boolean bool6 = (Boolean) h1Var21.getValue();
                bool6.getClass();
                Boolean bool7 = (Boolean) h1Var4.getValue();
                bool7.getClass();
                Object[] objArr5 = {boolValueOf3, str4, bool6, bool7};
                if (i18 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i19 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zG2 = z2 | z3 | i0Var2.g(h1Var5) | i0Var2.g(h1Var21) | i0Var2.g(h1Var4) | i0Var2.g(h1Var2) | i0Var2.g(h1Var6) | i0Var2.g(h1Var8);
                Object objU23 = i0Var2.U();
                if (zG2) {
                    h1 h1Var212 = h1Var6;
                    h1 h1Var38 = h1Var2;
                    h1 h1Var39 = h1Var8;
                    searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var38, h1Var212, h1Var39, null);
                    h1Var10 = h1Var21;
                    h1Var11 = h1Var212;
                    h1Var12 = h1Var39;
                    h1Var13 = h1Var38;
                    i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
                } else {
                    h1 h1Var213 = h1Var6;
                    h1 h1Var310 = h1Var2;
                    h1 h1Var311 = h1Var8;
                    searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var310, h1Var213, h1Var311, null);
                    h1Var10 = h1Var21;
                    h1Var11 = h1Var213;
                    h1Var12 = h1Var311;
                    h1Var13 = h1Var310;
                    i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
                }
                androidx.compose.runtime.j.j(objArr5, (Function2) searchMoreFilterChipKt$SearchMoreFilterChip$3$1, i0Var2);
                zG3 = i0Var2.g(h1Var7) | i0Var2.g(h1Var10) | i0Var2.g(f2Var);
                objU2 = i0Var2.U();
                if (zG3) {
                    i7 = 0;
                    objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            int i20 = i7;
                            h1 h1Var312 = h1Var10;
                            h1 h1Var313 = h1Var7;
                            f2 f2Var4 = f2Var;
                            switch (i20) {
                                case 0:
                                    ((androidx.compose.runtime.d0) obj7).getClass();
                                    return new l(f2Var4, h1Var313, h1Var312);
                                default:
                                    ((f1) obj7).getClass();
                                    if (((Boolean) ((Function0) h1Var313.getValue()).invoke()).booleanValue()) {
                                        h1Var312.setValue(Boolean.FALSE);
                                        if (f2Var4 != null) {
                                            ((j1) f2Var4).a();
                                        }
                                    }
                                    return Unit.f87273a;
                            }
                        }
                    };
                    i0Var2.t0(objU2);
                } else {
                    i7 = 0;
                    objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            int i20 = i7;
                            h1 h1Var312 = h1Var10;
                            h1 h1Var313 = h1Var7;
                            f2 f2Var4 = f2Var;
                            switch (i20) {
                                case 0:
                                    ((androidx.compose.runtime.d0) obj7).getClass();
                                    return new l(f2Var4, h1Var313, h1Var312);
                                default:
                                    ((f1) obj7).getClass();
                                    if (((Boolean) ((Function0) h1Var313.getValue()).invoke()).booleanValue()) {
                                        h1Var312.setValue(Boolean.FALSE);
                                        if (f2Var4 != null) {
                                            ((j1) f2Var4).a();
                                        }
                                    }
                                    return Unit.f87273a;
                            }
                        }
                    };
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.j.e(str6, (Function1) objU2, i0Var2);
                numValueOf = (Integer) h1Var9.getValue();
                if (numValueOf == null) {
                    if (z) {
                        iIntValue = ((Number) h1Var.getValue()).intValue();
                        numValueOf2 = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            i10 = 1;
                        } else {
                            i10 = i7;
                        }
                        if (i10 == 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = i6;
                        }
                        numValueOf = Integer.valueOf(iIntValue2);
                    } else {
                        iIntValue = ((Number) h1Var.getValue()).intValue();
                        numValueOf2 = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            i10 = 1;
                        } else {
                            i10 = i7;
                        }
                        if (i10 == 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = i6;
                        }
                        numValueOf = Integer.valueOf(iIntValue2);
                    }
                }
                androidx.compose.ui.f fVar5 = androidx.compose.ui.b.f6887j;
                fVar = androidx.compose.foundation.layout.k.f3586a;
                i2 i2VarA5 = g2.a(fVar, fVar5, i0Var2, i7);
                int iHashCode7 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                function7 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function7);
                } else {
                    i0Var2.w0();
                }
                function8 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA5, function8);
                function9 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM7, function9);
                Integer numValueOf5 = Integer.valueOf(iHashCode7);
                function10 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf5, function10);
                function11 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function11);
                f2Var2 = f2Var;
                function12 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD9, function12);
                nVar = androidx.compose.ui.n.b;
                num = numValueOf;
                if (numValueOf != null) {
                    qVarS = nVar;
                } else {
                    qVarS = nVar;
                }
                h1Var14 = h1Var5;
                h1Var15 = h1Var;
                zG4 = i0Var2.g(h1Var15);
                objU3 = i0Var2.U();
                androidx.compose.ui.unit.d dVar7 = dVar;
                if (zG4) {
                    objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarH3 = androidx.compose.ui.layout.f0.h(qVarS, (Function1) objU3);
                if (num != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                int iHashCode8 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
                androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var2, qVarH3);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function7);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD3, function8);
                androidx.compose.runtime.j.r(i0Var2, kVarM8, function9);
                androidx.activity.a.u(iHashCode8, i0Var2, function10, i0Var2, function11);
                androidx.compose.runtime.j.r(i0Var2, qVarD10, function12);
                if (bVar3 != 0) {
                    i0Var2.j0(1435770088);
                    in.swiggy.android.dls.compose.filterchip.model.a aVar3 = new in.swiggy.android.dls.compose.filterchip.model.a(bVar3.f36677c.f36667c);
                    String str11 = bVar.f70641a;
                    if (z10) {
                        uIType2 = UIType.SWIGGY_AI;
                    } else {
                        uIType2 = UIType.DEFAULT;
                    }
                    UIType uIType7 = uIType2;
                    objU9 = i0Var2.U();
                    if (objU9 == obj3) {
                        objU9 = new le(12);
                        i0Var2.t0(objU9);
                    }
                    in.swiggy.android.dls.compose.filterchip.model.d dVar8 = new in.swiggy.android.dls.compose.filterchip.model.d(aVar3, str11, uIType7, (Function1) objU9, 4);
                    i0Var = i0Var2;
                    com.google.android.play.core.splitinstall.o.f(dVar8, true, null, i0Var, 48, 4);
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    if (z) {
                        i0Var.j0(1436453390);
                        in.swiggy.android.dls.compose.filterchip.model.c cVar4 = new in.swiggy.android.dls.compose.filterchip.model.c(str5, str, nVar4);
                        String str12 = bVar.f70641a;
                        if (r18 != 0) {
                            uIType = UIType.SWIGGY_AI;
                        } else {
                            uIType = UIType.DEFAULT;
                        }
                        UIType uIType8 = uIType;
                        boolean zG26 = i0Var.g(h1Var13);
                        if ((r53 & 458752) == 131072) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = zG26 | z8;
                        objU8 = i0Var.U();
                        if (z9) {
                            objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                            i0Var.t0(objU8);
                        } else {
                            objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                            i0Var.t0(objU8);
                        }
                        com.google.android.play.core.splitinstall.o.f(new in.swiggy.android.dls.compose.filterchip.model.d(cVar4, str12, uIType8, (Function1) objU8, 4), false, null, i0Var, 48, 4);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1437072057);
                        fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_x_small));
                        if (cVar != null) {
                            function15 = function10;
                            nVar2 = nVar;
                            function13 = function7;
                            fVar2 = fVarB;
                            function14 = function11;
                            qVarF = androidx.compose.ui.draw.n.c(nVar2, cVar, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52);
                        } else {
                            function13 = function7;
                            function14 = function11;
                            nVar2 = nVar;
                            fVar2 = fVarB;
                            function15 = function10;
                            qVarF = null;
                        }
                        if (qVarF == null) {
                            r0.j0(2124575819);
                            r0.j0(468356887);
                            z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                            in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var3);
                            r0.s(false);
                            androidx.compose.ui.q qVarD11 = androidx.compose.foundation.p.d(nVar2, wVar5.Q1(), fVar2);
                            float fJ3 = kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_1dp);
                            r0.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var3);
                            r0.s(false);
                            qVarF = androidx.compose.foundation.p.f(qVarD11, fJ3, wVar6.I(), fVar2);
                            i0Var.s(false);
                        } else {
                            r0.j0(2124567759);
                            r0.s(false);
                        }
                        androidx.compose.ui.q qVarM3 = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.filter_chip_new_height)).then(qVarF), fVar2));
                        i2 i2VarA6 = g2.a(fVar, androidx.compose.ui.b.f6888k, r0, 48);
                        int iHashCode9 = Long.hashCode(r0.T);
                        androidx.compose.runtime.internal.k kVarM9 = r0.m();
                        androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(r0, qVarM3);
                        r0.n0();
                        if (r0.S) {
                            r0.l(function13);
                        } else {
                            r0.w0();
                        }
                        androidx.compose.runtime.j.r(r0, i2VarA6, function8);
                        androidx.compose.runtime.j.r(r0, kVarM9, function9);
                        androidx.activity.a.u(iHashCode9, r0, function15, r0, function14);
                        i8 = 1;
                        androidx.compose.ui.q qVarC3 = androidx.compose.ui.focus.t.c(androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(r0, qVarD12, function12, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), rVar);
                        h1Var16 = h1Var10;
                        zG5 = r0.g(h1Var16) | r0.g(h1Var14);
                        objU4 = r0.U();
                        Object obj7 = obj3;
                        if (zG5) {
                            objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                            r0.t0(objU4);
                        } else {
                            objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                            r0.t0(objU4);
                        }
                        androidx.compose.ui.q qVarB3 = androidx.compose.ui.focus.c.b(qVarC3, (Function1) objU4);
                        b1 b1VarB3 = b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, r0), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGH_EMPHASIS, r0), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        if (a0Var == null) {
                            r0.j0(-2043148328);
                            r0.j0(468356887);
                            i9 = 0;
                            jD = com.airbnb.lottie.compose.a.D(r0, false, (in.swiggy.android.dls.compose.theme.w) r0.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        } else {
                            i9 = 0;
                            r0.j0(-2043149382);
                            r0.s(false);
                            jD = a0Var.f7017a;
                        }
                        androidx.compose.ui.graphics.b1 b1Var3 = new androidx.compose.ui.graphics.b1(jD);
                        androidx.compose.foundation.text.h1 h1Var312 = new androidx.compose.foundation.text.h1(i9, 1, 7, 115);
                        h1Var17 = h1Var13;
                        h1Var18 = h1Var11;
                        zG6 = r0.g(h1Var17) | r0.g(h1Var18) | r0.g(f2Var2);
                        objU5 = r0.U();
                        if (zG6) {
                            objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj8) {
                                    int i20 = i8;
                                    h1 h1Var313 = h1Var18;
                                    h1 h1Var314 = h1Var17;
                                    f2 f2Var4 = f2Var2;
                                    switch (i20) {
                                        case 0:
                                            ((androidx.compose.runtime.d0) obj8).getClass();
                                            return new l(f2Var4, h1Var314, h1Var313);
                                        default:
                                            ((f1) obj8).getClass();
                                            if (((Boolean) ((Function0) h1Var314.getValue()).invoke()).booleanValue()) {
                                                h1Var313.setValue(Boolean.FALSE);
                                                if (f2Var4 != null) {
                                                    ((j1) f2Var4).a();
                                                }
                                            }
                                            return Unit.f87273a;
                                    }
                                }
                            };
                            r0.t0(objU5);
                        } else {
                            objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj8) {
                                    int i20 = i8;
                                    h1 h1Var313 = h1Var18;
                                    h1 h1Var314 = h1Var17;
                                    f2 f2Var4 = f2Var2;
                                    switch (i20) {
                                        case 0:
                                            ((androidx.compose.runtime.d0) obj8).getClass();
                                            return new l(f2Var4, h1Var314, h1Var313);
                                        default:
                                            ((f1) obj8).getClass();
                                            if (((Boolean) ((Function0) h1Var314.getValue()).invoke()).booleanValue()) {
                                                h1Var313.setValue(Boolean.FALSE);
                                                if (f2Var4 != null) {
                                                    ((j1) f2Var4).a();
                                                }
                                            }
                                            return Unit.f87273a;
                                    }
                                }
                            };
                            r0.t0(objU5);
                        }
                        g1 g1Var3 = new g1((Function1) objU5, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62);
                        zG7 = r0.g(h1Var17) | r0.g(h1VarW2);
                        objU6 = r0.U();
                        if (zG7) {
                            objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                            r0.t0(objU6);
                        } else {
                            objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                            r0.t0(objU6);
                        }
                        h1Var19 = h1Var12;
                        androidx.compose.foundation.text.k.b(str2, (Function1) objU6, qVarB3, false, false, b1VarB3, h1Var312, g1Var3, true, 0, 0, null, null, null, b1Var3, androidx.compose.runtime.internal.g.d(1700399380, new in.swiggy.android.accounts.components.ui.footer.a(str2, str), r0), r0, ((i13 >> 6) & 14) | 102236160, 196608, 15896);
                        androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, r0, 0);
                        androidx.compose.ui.graphics.q qVar4 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_DISABLED, r0), 5);
                        nVar3 = nVar2;
                        androidx.compose.ui.q qVarO3 = n2.o(nVar3, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp));
                        boolean zG27 = r0.g(h1Var17);
                        if ((i13 & 896) == 256) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean zG28 = zG27 | z5 | r0.g(h1Var18);
                        if ((i13 & 234881024) == 67108864) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zG8 = zG28 | z6 | r0.g(h1VarW2) | r0.g(rVar) | r0.g(h1Var19);
                        objU7 = r0.U();
                        if (zG8) {
                            in.swiggy.android.commonapp.search.compose.suggestion.b bVar7 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                            r0.t0(bVar7);
                            objU7 = bVar7;
                        } else {
                            in.swiggy.android.commonapp.search.compose.suggestion.b bVar8 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                            r0.t0(bVar8);
                            objU7 = bVar8;
                        }
                        androidx.compose.foundation.p.a(cVarA2, null, androidx.compose.foundation.p.k(qVarO3, false, null, null, null, (Function0) objU7, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar4, r0, 56, 56);
                        i0Var = r0;
                        z7 = true;
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    i0Var.s(z7);
                    n1.a(i0Var, n2.s(nVar3, dVar7.n0(((Number) h1Var27.getValue()).intValue())));
                    i0Var.s(z7);
                }
                nVar3 = nVar;
                z7 = true;
                i0Var.s(z7);
                n1.a(i0Var, n2.s(nVar3, dVar7.n0(((Number) h1Var27.getValue()).intValue())));
                i0Var.s(z7);
            } else {
                i6 = i17;
                obj3 = obj2;
            }
            str3 = null;
            objU = new SearchMoreFilterChipKt$SearchMoreFilterChip$2$1(h1Var7, h1Var2, h1Var3, null);
            i0Var2.t0(objU);
            androidx.compose.runtime.j.i(function17, bool, (Function2) objU, i0Var2);
            Boolean boolValueOf4 = Boolean.valueOf(z);
            if (bVar3 != null) {
                str4 = bVar3.f36676a;
            } else {
                str4 = str3;
            }
            Boolean bool8 = (Boolean) h1Var21.getValue();
            bool8.getClass();
            Boolean bool9 = (Boolean) h1Var4.getValue();
            bool9.getClass();
            Object[] objArr6 = {boolValueOf4, str4, bool8, bool9};
            if (i18 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i19 == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            zG2 = z2 | z3 | i0Var2.g(h1Var5) | i0Var2.g(h1Var21) | i0Var2.g(h1Var4) | i0Var2.g(h1Var2) | i0Var2.g(h1Var6) | i0Var2.g(h1Var8);
            Object objU24 = i0Var2.U();
            if (zG2) {
                h1 h1Var214 = h1Var6;
                h1 h1Var313 = h1Var2;
                h1 h1Var314 = h1Var8;
                searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var313, h1Var214, h1Var314, null);
                h1Var10 = h1Var21;
                h1Var11 = h1Var214;
                h1Var12 = h1Var314;
                h1Var13 = h1Var313;
                i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
            } else {
                h1 h1Var215 = h1Var6;
                h1 h1Var315 = h1Var2;
                h1 h1Var316 = h1Var8;
                searchMoreFilterChipKt$SearchMoreFilterChip$3$1 = new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(z, bVar3, h1Var5, h1Var21, h1Var4, h1Var315, h1Var215, h1Var316, null);
                h1Var10 = h1Var21;
                h1Var11 = h1Var215;
                h1Var12 = h1Var316;
                h1Var13 = h1Var315;
                i0Var2.t0(searchMoreFilterChipKt$SearchMoreFilterChip$3$1);
            }
            androidx.compose.runtime.j.j(objArr6, (Function2) searchMoreFilterChipKt$SearchMoreFilterChip$3$1, i0Var2);
            zG3 = i0Var2.g(h1Var7) | i0Var2.g(h1Var10) | i0Var2.g(f2Var);
            objU2 = i0Var2.U();
            if (zG3) {
                i7 = 0;
                objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj8) {
                        int i20 = i7;
                        h1 h1Var317 = h1Var10;
                        h1 h1Var318 = h1Var7;
                        f2 f2Var4 = f2Var;
                        switch (i20) {
                            case 0:
                                ((androidx.compose.runtime.d0) obj8).getClass();
                                return new l(f2Var4, h1Var318, h1Var317);
                            default:
                                ((f1) obj8).getClass();
                                if (((Boolean) ((Function0) h1Var318.getValue()).invoke()).booleanValue()) {
                                    h1Var317.setValue(Boolean.FALSE);
                                    if (f2Var4 != null) {
                                        ((j1) f2Var4).a();
                                    }
                                }
                                return Unit.f87273a;
                        }
                    }
                };
                i0Var2.t0(objU2);
            } else {
                i7 = 0;
                objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj8) {
                        int i20 = i7;
                        h1 h1Var317 = h1Var10;
                        h1 h1Var318 = h1Var7;
                        f2 f2Var4 = f2Var;
                        switch (i20) {
                            case 0:
                                ((androidx.compose.runtime.d0) obj8).getClass();
                                return new l(f2Var4, h1Var318, h1Var317);
                            default:
                                ((f1) obj8).getClass();
                                if (((Boolean) ((Function0) h1Var318.getValue()).invoke()).booleanValue()) {
                                    h1Var317.setValue(Boolean.FALSE);
                                    if (f2Var4 != null) {
                                        ((j1) f2Var4).a();
                                    }
                                }
                                return Unit.f87273a;
                        }
                    }
                };
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.e(str6, (Function1) objU2, i0Var2);
            numValueOf = (Integer) h1Var9.getValue();
            if (numValueOf == null) {
                if (z) {
                    iIntValue = ((Number) h1Var.getValue()).intValue();
                    numValueOf2 = Integer.valueOf(iIntValue);
                    if (iIntValue > 0) {
                        i10 = 1;
                    } else {
                        i10 = i7;
                    }
                    if (i10 == 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = i6;
                    }
                    numValueOf = Integer.valueOf(iIntValue2);
                } else {
                    iIntValue = ((Number) h1Var.getValue()).intValue();
                    numValueOf2 = Integer.valueOf(iIntValue);
                    if (iIntValue > 0) {
                        i10 = 1;
                    } else {
                        i10 = i7;
                    }
                    if (i10 == 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = i6;
                    }
                    numValueOf = Integer.valueOf(iIntValue2);
                }
            }
            androidx.compose.ui.f fVar6 = androidx.compose.ui.b.f6887j;
            fVar = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA7 = g2.a(fVar, fVar6, i0Var2, i7);
            int iHashCode10 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM10 = i0Var2.m();
            androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            function7 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function7);
            } else {
                i0Var2.w0();
            }
            function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA7, function8);
            function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM10, function9);
            Integer numValueOf6 = Integer.valueOf(iHashCode10);
            function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf6, function10);
            function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function11);
            f2Var2 = f2Var;
            function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD13, function12);
            nVar = androidx.compose.ui.n.b;
            num = numValueOf;
            if (numValueOf != null) {
                qVarS = nVar;
            } else {
                qVarS = nVar;
            }
            h1Var14 = h1Var5;
            h1Var15 = h1Var;
            zG4 = i0Var2.g(h1Var15);
            objU3 = i0Var2.U();
            androidx.compose.ui.unit.d dVar9 = dVar;
            if (zG4) {
                objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                i0Var2.t0(objU3);
            } else {
                objU3 = new androidx.compose.foundation.text.n(12, h1Var15);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarH4 = androidx.compose.ui.layout.f0.h(qVarS, (Function1) objU3);
            if (num != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
            int iHashCode11 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM11 = i0Var2.m();
            androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var2, qVarH4);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function7);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD4, function8);
            androidx.compose.runtime.j.r(i0Var2, kVarM11, function9);
            androidx.activity.a.u(iHashCode11, i0Var2, function10, i0Var2, function11);
            androidx.compose.runtime.j.r(i0Var2, qVarD14, function12);
            if (bVar3 != 0) {
                i0Var2.j0(1435770088);
                in.swiggy.android.dls.compose.filterchip.model.a aVar4 = new in.swiggy.android.dls.compose.filterchip.model.a(bVar3.f36677c.f36667c);
                String str13 = bVar.f70641a;
                if (z10) {
                    uIType2 = UIType.SWIGGY_AI;
                } else {
                    uIType2 = UIType.DEFAULT;
                }
                UIType uIType9 = uIType2;
                objU9 = i0Var2.U();
                if (objU9 == obj3) {
                    objU9 = new le(12);
                    i0Var2.t0(objU9);
                }
                in.swiggy.android.dls.compose.filterchip.model.d dVar10 = new in.swiggy.android.dls.compose.filterchip.model.d(aVar4, str13, uIType9, (Function1) objU9, 4);
                i0Var = i0Var2;
                com.google.android.play.core.splitinstall.o.f(dVar10, true, null, i0Var, 48, 4);
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                if (z) {
                    i0Var.j0(1436453390);
                    in.swiggy.android.dls.compose.filterchip.model.c cVar5 = new in.swiggy.android.dls.compose.filterchip.model.c(str5, str, nVar4);
                    String str14 = bVar.f70641a;
                    if (r18 != 0) {
                        uIType = UIType.SWIGGY_AI;
                    } else {
                        uIType = UIType.DEFAULT;
                    }
                    UIType uIType10 = uIType;
                    boolean zG29 = i0Var.g(h1Var13);
                    if ((r53 & 458752) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zG29 | z8;
                    objU8 = i0Var.U();
                    if (z9) {
                        objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                        i0Var.t0(objU8);
                    } else {
                        objU8 = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.e(function0, h1Var13, 3);
                        i0Var.t0(objU8);
                    }
                    com.google.android.play.core.splitinstall.o.f(new in.swiggy.android.dls.compose.filterchip.model.d(cVar5, str14, uIType10, (Function1) objU8, 4), false, null, i0Var, 48, 4);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1437072057);
                    fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_x_small));
                    if (cVar != null) {
                        function15 = function10;
                        nVar2 = nVar;
                        function13 = function7;
                        fVar2 = fVarB;
                        function14 = function11;
                        qVarF = androidx.compose.ui.draw.n.c(nVar2, cVar, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52);
                    } else {
                        function13 = function7;
                        function14 = function11;
                        nVar2 = nVar;
                        fVar2 = fVarB;
                        function15 = function10;
                        qVarF = null;
                    }
                    if (qVarF == null) {
                        r0.j0(2124575819);
                        r0.j0(468356887);
                        z2 z2Var4 = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var4);
                        r0.s(false);
                        androidx.compose.ui.q qVarD15 = androidx.compose.foundation.p.d(nVar2, wVar7.Q1(), fVar2);
                        float fJ4 = kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_1dp);
                        r0.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) r0.k(z2Var4);
                        r0.s(false);
                        qVarF = androidx.compose.foundation.p.f(qVarD15, fJ4, wVar8.I(), fVar2);
                        i0Var.s(false);
                    } else {
                        r0.j0(2124567759);
                        r0.s(false);
                    }
                    androidx.compose.ui.q qVarM4 = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.filter_chip_new_height)).then(qVarF), fVar2));
                    i2 i2VarA8 = g2.a(fVar, androidx.compose.ui.b.f6888k, r0, 48);
                    int iHashCode12 = Long.hashCode(r0.T);
                    androidx.compose.runtime.internal.k kVarM12 = r0.m();
                    androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(r0, qVarM4);
                    r0.n0();
                    if (r0.S) {
                        r0.l(function13);
                    } else {
                        r0.w0();
                    }
                    androidx.compose.runtime.j.r(r0, i2VarA8, function8);
                    androidx.compose.runtime.j.r(r0, kVarM12, function9);
                    androidx.activity.a.u(iHashCode12, r0, function15, r0, function14);
                    i8 = 1;
                    androidx.compose.ui.q qVarC4 = androidx.compose.ui.focus.t.c(androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(r0, qVarD16, function12, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), rVar);
                    h1Var16 = h1Var10;
                    zG5 = r0.g(h1Var16) | r0.g(h1Var14);
                    objU4 = r0.U();
                    Object obj8 = obj3;
                    if (zG5) {
                        objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                        r0.t0(objU4);
                    } else {
                        objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var16, h1Var14, 4);
                        r0.t0(objU4);
                    }
                    androidx.compose.ui.q qVarB4 = androidx.compose.ui.focus.c.b(qVarC4, (Function1) objU4);
                    b1 b1VarB4 = b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, r0), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGH_EMPHASIS, r0), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                    if (a0Var == null) {
                        r0.j0(-2043148328);
                        r0.j0(468356887);
                        i9 = 0;
                        jD = com.airbnb.lottie.compose.a.D(r0, false, (in.swiggy.android.dls.compose.theme.w) r0.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                    } else {
                        i9 = 0;
                        r0.j0(-2043149382);
                        r0.s(false);
                        jD = a0Var.f7017a;
                    }
                    androidx.compose.ui.graphics.b1 b1Var4 = new androidx.compose.ui.graphics.b1(jD);
                    androidx.compose.foundation.text.h1 h1Var317 = new androidx.compose.foundation.text.h1(i9, 1, 7, 115);
                    h1Var17 = h1Var13;
                    h1Var18 = h1Var11;
                    zG6 = r0.g(h1Var17) | r0.g(h1Var18) | r0.g(f2Var2);
                    objU5 = r0.U();
                    if (zG6) {
                        objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                int i20 = i8;
                                h1 h1Var318 = h1Var18;
                                h1 h1Var319 = h1Var17;
                                f2 f2Var4 = f2Var2;
                                switch (i20) {
                                    case 0:
                                        ((androidx.compose.runtime.d0) obj9).getClass();
                                        return new l(f2Var4, h1Var319, h1Var318);
                                    default:
                                        ((f1) obj9).getClass();
                                        if (((Boolean) ((Function0) h1Var319.getValue()).invoke()).booleanValue()) {
                                            h1Var318.setValue(Boolean.FALSE);
                                            if (f2Var4 != null) {
                                                ((j1) f2Var4).a();
                                            }
                                        }
                                        return Unit.f87273a;
                                }
                            }
                        };
                        r0.t0(objU5);
                    } else {
                        objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.filters.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                int i20 = i8;
                                h1 h1Var318 = h1Var18;
                                h1 h1Var319 = h1Var17;
                                f2 f2Var4 = f2Var2;
                                switch (i20) {
                                    case 0:
                                        ((androidx.compose.runtime.d0) obj9).getClass();
                                        return new l(f2Var4, h1Var319, h1Var318);
                                    default:
                                        ((f1) obj9).getClass();
                                        if (((Boolean) ((Function0) h1Var319.getValue()).invoke()).booleanValue()) {
                                            h1Var318.setValue(Boolean.FALSE);
                                            if (f2Var4 != null) {
                                                ((j1) f2Var4).a();
                                            }
                                        }
                                        return Unit.f87273a;
                                }
                            }
                        };
                        r0.t0(objU5);
                    }
                    g1 g1Var4 = new g1((Function1) objU5, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62);
                    zG7 = r0.g(h1Var17) | r0.g(h1VarW2);
                    objU6 = r0.U();
                    if (zG7) {
                        objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                        r0.t0(objU6);
                    } else {
                        objU6 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var17, h1VarW2, 5);
                        r0.t0(objU6);
                    }
                    h1Var19 = h1Var12;
                    androidx.compose.foundation.text.k.b(str2, (Function1) objU6, qVarB4, false, false, b1VarB4, h1Var317, g1Var4, true, 0, 0, null, null, null, b1Var4, androidx.compose.runtime.internal.g.d(1700399380, new in.swiggy.android.accounts.components.ui.footer.a(str2, str), r0), r0, ((i13 >> 6) & 14) | 102236160, 196608, 15896);
                    androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, r0, 0);
                    androidx.compose.ui.graphics.q qVar5 = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_DISABLED, r0), 5);
                    nVar3 = nVar2;
                    androidx.compose.ui.q qVarO4 = n2.o(nVar3, kotlin.jvm.internal.m.j(r0, in.swiggy.android.dls.h.dimen_12dp));
                    boolean zG210 = r0.g(h1Var17);
                    if ((i13 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean zG211 = zG210 | z5 | r0.g(h1Var18);
                    if ((i13 & 234881024) == 67108864) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zG8 = zG211 | z6 | r0.g(h1VarW2) | r0.g(rVar) | r0.g(h1Var19);
                    objU7 = r0.U();
                    if (zG8) {
                        in.swiggy.android.commonapp.search.compose.suggestion.b bVar9 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                        r0.t0(bVar9);
                        objU7 = bVar9;
                    } else {
                        in.swiggy.android.commonapp.search.compose.suggestion.b bVar10 = new in.swiggy.android.commonapp.search.compose.suggestion.b(str2, function4, rVar, h1Var17, h1Var18, h1VarW2, h1Var19);
                        r0.t0(bVar10);
                        objU7 = bVar10;
                    }
                    androidx.compose.foundation.p.a(cVarA3, null, androidx.compose.foundation.p.k(qVarO4, false, null, null, null, (Function0) objU7, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar5, r0, 56, 56);
                    i0Var = r0;
                    z7 = true;
                    i0Var.s(true);
                    i0Var.s(false);
                }
                i0Var.s(z7);
                n1.a(i0Var, n2.s(nVar3, dVar9.n0(((Number) h1Var27.getValue()).intValue())));
                i0Var.s(z7);
            }
            nVar3 = nVar;
            z7 = true;
            i0Var.s(z7);
            n1.a(i0Var, n2.s(nVar3, dVar9.n0(((Number) h1Var27.getValue()).intValue())));
            i0Var.s(z7);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.result.filters.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    m.a(bVar, str, str2, z, function1, function0, function2, function3, function4, function5, function6, d0Var, f2, f3, qVar, bVar2, cVar, a0Var, (androidx.compose.runtime.m) obj9, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final int b(z0 z0Var, b1 b1Var, androidx.compose.ui.unit.d dVar, String str) {
        return (int) (z0.a(z0Var, str, b1Var, 0, 1, 0L, new androidx.compose.ui.unit.e(dVar.l0(), 1.0f), 868).f8701c >> 32);
    }

    public static final void c(final String str, final String str2, final in.swiggy.android.dls.imageloading.a aVar, final boolean z, final Function0 function0, final Function0 function1, androidx.compose.ui.q qVar, final float f2, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.ui.q qVar2;
        aVar.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1809073437);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(aVar) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | 1572864 | (i0Var.d(f2) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            com.airbnb.lottie.j value = null;
            if (str == null) {
                i0Var.j0(857637938);
            } else {
                i0Var.j0(857637939);
                value = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62).getValue();
            }
            i0Var.s(false);
            final com.airbnb.lottie.j jVar = value;
            final com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(jVar, z && ((Boolean) function1.invoke()).booleanValue(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 952);
            i0Var = i0Var;
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var);
            h1 h1VarW2 = androidx.compose.runtime.t.w(Boolean.valueOf(z), i0Var);
            h1 h1VarW3 = androidx.compose.runtime.t.w(function0, i0Var);
            boolean zI = i0Var.i(jVar) | i0Var.g(fVarA) | i0Var.g(h1VarW2) | i0Var.g(h1VarW) | i0Var.g(h1VarW3);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new SearchSmartFilterFtueLoaderKt$SearchSmartFilterFtueLoader$1$1(jVar, fVarA, h1VarW2, h1VarW, h1VarW3, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, jVar, (Function2) objU);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.c.a(11.111111f, androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "secondary_facets_ftue_loader"), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_16dp), f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), false), null, false, androidx.compose.runtime.internal.g.d(-1219265037, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.result.filters.o0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    String str3;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                        com.airbnb.lottie.j jVar2 = jVar;
                        if (jVar2 != null || (str3 = str2) == null || StringsKt.T(str3)) {
                            i0Var2.j0(-589652913);
                        } else {
                            i0Var2.j0(-586154718);
                            in.swiggy.android.dls.compose.utils.f.a(str3, aVar, dVar.S(yVar.c()), dVar.S(yVar.d()), n2.f3607c, i0Var2, 24576);
                        }
                        i0Var2.s(false);
                        if (jVar2 != null) {
                            i0Var2.j0(-585770318);
                            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                            com.airbnb.lottie.compose.f fVar = fVarA;
                            boolean zG = i0Var2.g(fVar);
                            Object objU2 = i0Var2.U();
                            if (zG || objU2 == androidx.compose.runtime.l.f6605a) {
                                objU2 = new in.swiggy.address.ui.editaddressV2.a(fVar, 6);
                                i0Var2.t0(objU2);
                            }
                            com.airbnb.lottie.compose.c.c(jVar2, (Function0) objU2, k0Var, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, null, null, false, i0Var2, 384, 48, 129016);
                            i0Var2 = i0Var2;
                        } else {
                            i0Var2.j0(-589652913);
                        }
                        i0Var2.s(false);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, str2, aVar, z, function0, function1, qVar2, f2, i2) { // from class: in.swiggy.android.compose.search.result.filters.p0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36804a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.dls.imageloading.a f36805c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f36806d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f36807e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f36808f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f36809g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ float f36810h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    m.c(this.f36804a, this.b, this.f36805c, this.f36806d, this.f36807e, this.f36808f, this.f36809g, this.f36810h, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
