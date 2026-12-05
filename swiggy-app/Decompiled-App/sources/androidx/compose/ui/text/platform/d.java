package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import androidx.appcompat.app.v;
import androidx.compose.foundation.text.a2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.text.b0;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.e0;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.font.g0;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.style.n;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.style.p;
import androidx.compose.ui.text.style.r;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.ranges.IntRange;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8569a;
    public final b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f8572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f8573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f8574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f8575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.android.g f8576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public org.jose4j.jwa.e f8577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8579l;

    /* JADX WARN: Code duplicated, block: B:15:0x0072  */
    /* JADX WARN: Code duplicated, block: B:177:0x0375  */
    /* JADX WARN: Code duplicated, block: B:179:0x0379  */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:180:0x037c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0394  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:198:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:208:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:213:0x0407  */
    /* JADX WARN: Code duplicated, block: B:214:0x040a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0410  */
    /* JADX WARN: Code duplicated, block: B:218:0x0413  */
    /* JADX WARN: Code duplicated, block: B:222:0x042e  */
    /* JADX WARN: Code duplicated, block: B:224:0x0440  */
    /* JADX WARN: Code duplicated, block: B:226:0x044a  */
    /* JADX WARN: Code duplicated, block: B:228:0x0450  */
    /* JADX WARN: Code duplicated, block: B:234:0x046c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0476  */
    /* JADX WARN: Code duplicated, block: B:237:0x0481  */
    /* JADX WARN: Code duplicated, block: B:238:0x0487  */
    /* JADX WARN: Code duplicated, block: B:241:0x0498  */
    /* JADX WARN: Code duplicated, block: B:242:0x049d  */
    /* JADX WARN: Code duplicated, block: B:244:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:245:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:249:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:251:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:253:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:259:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:261:0x0502  */
    /* JADX WARN: Code duplicated, block: B:263:0x0508  */
    /* JADX WARN: Code duplicated, block: B:267:0x0514  */
    /* JADX WARN: Code duplicated, block: B:273:0x051f  */
    /* JADX WARN: Code duplicated, block: B:275:0x0523  */
    /* JADX WARN: Code duplicated, block: B:279:0x052b  */
    /* JADX WARN: Code duplicated, block: B:282:0x0564  */
    /* JADX WARN: Code duplicated, block: B:284:0x056a  */
    /* JADX WARN: Code duplicated, block: B:287:0x0578  */
    /* JADX WARN: Code duplicated, block: B:291:0x059d  */
    /* JADX WARN: Code duplicated, block: B:293:0x05ad A[LOOP:8: B:292:0x05ab->B:293:0x05ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:296:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:299:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:301:0x05da  */
    /* JADX WARN: Code duplicated, block: B:302:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:304:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:306:0x0600  */
    /* JADX WARN: Code duplicated, block: B:315:0x0624  */
    /* JADX WARN: Code duplicated, block: B:320:0x0641  */
    /* JADX WARN: Code duplicated, block: B:322:0x064d  */
    /* JADX WARN: Code duplicated, block: B:324:0x0653  */
    /* JADX WARN: Code duplicated, block: B:329:0x0661  */
    /* JADX WARN: Code duplicated, block: B:383:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:385:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:387:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:389:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:394:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:407:0x0814  */
    /* JADX WARN: Code duplicated, block: B:409:0x0825  */
    /* JADX WARN: Code duplicated, block: B:410:0x082a  */
    /* JADX WARN: Code duplicated, block: B:412:0x0835  */
    /* JADX WARN: Code duplicated, block: B:413:0x083c  */
    /* JADX WARN: Code duplicated, block: B:415:0x0841  */
    /* JADX WARN: Code duplicated, block: B:418:0x084a  */
    /* JADX WARN: Code duplicated, block: B:420:0x0856  */
    /* JADX WARN: Code duplicated, block: B:421:0x0859  */
    /* JADX WARN: Code duplicated, block: B:423:0x085d  */
    /* JADX WARN: Code duplicated, block: B:425:0x087b  */
    /* JADX WARN: Code duplicated, block: B:433:0x08af  */
    /* JADX WARN: Code duplicated, block: B:435:0x08c9 A[LOOP:7: B:434:0x08c7->B:435:0x08c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:438:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:439:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:441:0x0902  */
    /* JADX WARN: Code duplicated, block: B:442:0x0904  */
    /* JADX WARN: Code duplicated, block: B:445:0x0924  */
    /* JADX WARN: Code duplicated, block: B:446:0x092e  */
    /* JADX WARN: Code duplicated, block: B:448:0x0939  */
    /* JADX WARN: Code duplicated, block: B:449:0x093e  */
    /* JADX WARN: Code duplicated, block: B:452:0x094d  */
    /* JADX WARN: Code duplicated, block: B:455:0x095f  */
    /* JADX WARN: Code duplicated, block: B:457:0x0966  */
    /* JADX WARN: Code duplicated, block: B:458:0x0971  */
    /* JADX WARN: Code duplicated, block: B:460:0x0978  */
    /* JADX WARN: Code duplicated, block: B:461:0x098b  */
    /* JADX WARN: Code duplicated, block: B:463:0x0992  */
    /* JADX WARN: Code duplicated, block: B:465:0x099f  */
    /* JADX WARN: Code duplicated, block: B:467:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:468:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:470:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:471:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:473:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:489:0x050b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x08a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x08a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:0x09f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:514:0x0613 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:433:0x08af, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [androidx.compose.ui.text.style.a] */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [androidx.compose.ui.text.s0] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [androidx.compose.ui.text.s0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [androidx.compose.ui.text.l] */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.compose.foundation.text.a2] */
    /* JADX WARN: Type inference failed for: r9v74 */
    /* JADX WARN: Type inference failed for: r9v75, types: [androidx.compose.ui.text.p] */
    /* JADX WARN: Type inference failed for: r9v81 */
    public d(String str, b1 b1Var, List list, List list2, androidx.compose.ui.text.font.h hVar, androidx.compose.ui.unit.d dVar) throws Throwable {
        boolean zBooleanValue;
        Locale locale;
        int i2;
        Throwable th;
        Object obj;
        Typeface typefaceT;
        CharSequence charSequence;
        Spannable spannableString;
        s0 s0Var;
        c0 c0Var;
        h0 h0Var;
        boolean z;
        androidx.compose.ui.text.style.i iVar;
        float fA0;
        int length;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        p pVar;
        ArrayList arrayList;
        List list3;
        int size;
        int i5;
        s0 s0Var2;
        androidx.compose.ui.text.font.i iVar2;
        boolean z4;
        ?? s0Var3;
        ?? a2Var;
        int size2;
        int i6;
        int[] iArr;
        int size3;
        int i7;
        Collection collection;
        int iW;
        int i8;
        ?? r5;
        int i9;
        int size4;
        int i10;
        ?? D;
        ArrayList arrayList2;
        int i11;
        androidx.compose.ui.unit.d dVar2;
        int i12;
        int i13;
        androidx.compose.ui.unit.d dVar3;
        int size5;
        int i14;
        boolean z5;
        androidx.compose.ui.unit.d dVar4;
        List list4;
        p pVar2;
        float f2;
        int size6;
        int i15;
        int size7;
        int i16;
        Spannable spannable;
        int i17;
        long jB;
        int i18;
        long jB2;
        long j2;
        int i19;
        int iB;
        int i20;
        Spannable spannable2;
        Spannable spannable3;
        Object obj2;
        ?? r6;
        float fZ;
        long j3;
        long jB3;
        float fC;
        int size8;
        int i21;
        androidx.compose.ui.text.f fVar;
        androidx.compose.ui.text.b bVar;
        List list5;
        int i22;
        androidx.compose.ui.text.f fVar2;
        Object obj3;
        int i23;
        int i24;
        c0 c0Var2;
        androidx.compose.ui.unit.d dVar5;
        int i25;
        int i26;
        int i27;
        androidx.compose.ui.text.f fVar3;
        Object obj4;
        s0 s0Var4;
        boolean z6;
        int i28;
        long j4;
        long j5;
        long jB4;
        float fC2;
        long jB5;
        float fC3;
        f0 f0Var;
        CharSequence charSequence2;
        f0 f0Var2;
        this.f8569a = str;
        this.b = b1Var;
        this.f8570c = list;
        this.f8571d = list2;
        this.f8572e = hVar;
        this.f8573f = dVar;
        float fL0 = dVar.l0();
        int i29 = 1;
        f fVar4 = new f(1);
        ((TextPaint) fVar4).density = fL0;
        fVar4.b = androidx.compose.ui.text.style.k.b;
        fVar4.f8583c = 3;
        fVar4.f8584d = y0.f7445d;
        this.f8574g = fVar4;
        boolean zB = in.swiggy.android.feature.logout.a.b(b1Var);
        s0 s0Var5 = b1Var.f8379a;
        c0 c0Var3 = b1Var.b;
        int i30 = 0;
        if (zB) {
            v vVar = j.f8593a;
            v vVar2 = j.f8593a;
            y2 y2VarM = (y2) vVar2.b;
            if (y2VarM == null) {
                if (androidx.emoji2.text.i.d()) {
                    y2VarM = vVar2.m();
                    vVar2.b = y2VarM;
                } else {
                    y2VarM = k.f8594a;
                }
            }
            zBooleanValue = ((Boolean) y2VarM.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f8578k = zBooleanValue;
        int i31 = c0Var3.b;
        androidx.compose.ui.text.intl.b bVar2 = s0Var5.f8642k;
        if (i31 == 4) {
            i2 = 2;
        } else if (i31 == 5) {
            i2 = 3;
        } else if (i31 == 1) {
            i2 = 0;
        } else if (i31 == 2) {
            i2 = 1;
        } else {
            if (i31 != 3 && i31 != 0) {
                defpackage.e.f("Invalid TextDirection.");
                throw null;
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar2 == null || (locale = ((androidx.compose.ui.text.intl.a) bVar2.f8545a.get(0)).f8543a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i2 = 2;
            } else {
                i2 = 3;
            }
        }
        this.f8579l = i2;
        c cVar = new c(this, i30);
        r rVar = c0Var3.f8391i;
        rVar = rVar == null ? r.f8670c : rVar;
        fVar4.setFlags(rVar.b ? fVar4.getFlags() | 128 : fVar4.getFlags() & (-129));
        int i32 = rVar.f8672a;
        if (i32 == 1) {
            fVar4.setFlags(fVar4.getFlags() | 64);
            fVar4.setHinting(0);
        } else if (i32 == 2) {
            fVar4.getFlags();
            fVar4.setHinting(1);
        } else if (i32 == 3) {
            fVar4.getFlags();
            fVar4.setHinting(0);
        } else {
            fVar4.getFlags();
        }
        int size9 = list.size();
        int i33 = 0;
        while (true) {
            if (i33 >= size9) {
                th = null;
                obj = null;
                break;
            } else {
                obj = list.get(i33);
                th = null;
                if (((androidx.compose.ui.text.f) obj).f8400a instanceof s0) {
                    break;
                } else {
                    i33++;
                }
            }
        }
        boolean z7 = obj != null;
        long j6 = s0Var5.b;
        t tVar = s0Var5.f8634c;
        androidx.compose.ui.text.font.p pVar3 = s0Var5.f8635d;
        String str2 = s0Var5.f8638g;
        androidx.compose.ui.text.intl.b bVar3 = s0Var5.f8642k;
        n nVar = s0Var5.f8633a;
        o oVar = s0Var5.f8641j;
        long j7 = s0Var5.f8639h;
        long jB6 = androidx.compose.ui.unit.o.b(j6);
        boolean z8 = z7;
        if (androidx.compose.ui.unit.p.a(jB6, 4294967296L)) {
            fVar4.setTextSize(dVar.U(j6));
        } else if (androidx.compose.ui.unit.p.a(jB6, 8589934592L)) {
            fVar4.setTextSize(androidx.compose.ui.unit.o.c(j6) * fVar4.getTextSize());
        }
        androidx.compose.ui.text.font.i iVar3 = s0Var5.f8637f;
        if (iVar3 != null || pVar3 != null || tVar != null) {
            t tVar2 = tVar == null ? t.f8453g : tVar;
            int i34 = pVar3 != null ? pVar3.f8446a : 0;
            q qVar = s0Var5.f8636e;
            int i35 = qVar != null ? qVar.f8447a : Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
            d dVar6 = (d) cVar.b;
            androidx.compose.ui.text.font.h0 h0VarB = ((androidx.compose.ui.text.font.k) dVar6.f8572e).b(iVar3, tVar2, i34, i35);
            if (h0VarB instanceof g0) {
                Object obj5 = ((g0) h0VarB).f8429a;
                obj5.getClass();
                typefaceT = (Typeface) obj5;
            } else {
                org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(h0VarB, dVar6.f8577j);
                dVar6.f8577j = eVar;
                typefaceT = eVar.t();
            }
            fVar4.setTypeface(typefaceT);
        }
        if (bVar3 != null) {
            androidx.compose.ui.text.intl.b bVar4 = androidx.compose.ui.text.intl.b.f8544c;
            if (!bVar3.equals(androidx.compose.ui.text.intl.c.f8546a.p())) {
                coil3.network.g.c0(fVar4, bVar3);
            }
        }
        if (str2 != null && !str2.equals("")) {
            fVar4.setFontFeatureSettings(str2);
        }
        if (oVar != null && !oVar.equals(o.f8665c)) {
            fVar4.setTextScaleX(fVar4.getTextScaleX() * oVar.f8666a);
            fVar4.setTextSkewX(fVar4.getTextSkewX() + oVar.b);
        }
        fVar4.d(nVar.b());
        fVar4.c(nVar.c(), 9205357640488583168L, nVar.a());
        fVar4.f(s0Var5.n);
        fVar4.g(s0Var5.f8644m);
        fVar4.e(s0Var5.p);
        if (androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j7), 4294967296L) && androidx.compose.ui.unit.o.c(j7) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float textScaleX = fVar4.getTextScaleX() * fVar4.getTextSize();
            float fU = dVar.U(j7);
            if (textScaleX != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fVar4.setLetterSpacing(fU / textScaleX);
            }
        } else if (androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j7), 8589934592L)) {
            fVar4.setLetterSpacing(androidx.compose.ui.unit.o.c(j7));
        }
        long j8 = s0Var5.f8643l;
        androidx.compose.ui.text.style.a aVar = s0Var5.f8640i;
        boolean z9 = z8 && androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j7), 4294967296L) && androidx.compose.ui.unit.o.c(j7) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        long j9 = a0.f7015k;
        boolean z10 = (a0.d(j8, j9) || a0.d(j8, a0.f7014j)) ? false : true;
        boolean z11 = (aVar == null || Float.compare(aVar.f8645a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0) ? false : true;
        Object s0Var6 = (z9 || z10 || z11) ? new s0(0L, 0L, null, null, null, null, null, z9 ? j7 : androidx.compose.ui.unit.o.f8739c, z11 ? aVar : th, null, null, z10 ? j8 : j9, null, null, 63103) : th;
        List list6 = this.f8570c;
        if (s0Var6 != null) {
            int size10 = list6.size() + 1;
            ArrayList arrayList3 = new ArrayList(size10);
            int i36 = 0;
            while (i36 < size10) {
                arrayList3.add(i36 == 0 ? new androidx.compose.ui.text.f(s0Var6, 0, this.f8569a.length()) : (androidx.compose.ui.text.f) this.f8570c.get(i36 - 1));
                i36++;
            }
            list6 = arrayList3;
        }
        String str3 = this.f8569a;
        float textSize = this.f8574g.getTextSize();
        b1 b1Var2 = this.b;
        List list7 = this.f8571d;
        androidx.compose.ui.unit.d dVar7 = this.f8573f;
        boolean z12 = this.f8578k;
        a aVar2 = b.f8567a;
        if (z12 && androidx.emoji2.text.i.d()) {
            h0 h0Var2 = b1Var2.f8380c;
            ?? pVar4 = (h0Var2 == null || (f0Var2 = h0Var2.b) == null) ? th : new androidx.compose.ui.text.p(f0Var2.b);
            CharSequence charSequenceG = androidx.emoji2.text.i.a().g(0, str3.length(), (pVar4 != 0 && pVar4.f8565a == 2) ? 1 : 0, str3);
            charSequenceG.getClass();
            charSequence = charSequenceG;
        } else {
            charSequence = str3;
        }
        if (list6.isEmpty() && list7.isEmpty() && Intrinsics.e(b1Var2.b.f8386d, p.f8667c)) {
            charSequence2 = charSequence;
            if ((b1Var2.b.f8385c & 1095216660480L) != 0) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                s0Var = b1Var2.f8379a;
                c0Var = b1Var2.b;
                if (Intrinsics.e(s0Var.f8644m, androidx.compose.ui.text.style.k.f8660c)) {
                    spannableString.setSpan(b.f8567a, 0, str3.length(), 33);
                }
                h0Var = b1Var2.f8380c;
                if (h0Var != null) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    iVar = c0Var.f8388f;
                    if (iVar == null) {
                    }
                    fA0 = u.a0(c0Var.f8385c, textSize, dVar7);
                    if (Float.isNaN(fA0)) {
                        i4 = 0;
                    } else {
                        if (spannableString.length() == 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i37 = length;
                        i3 = iVar.b;
                        if ((i3 & 1) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 16) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i4 = 0;
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.g(fA0, i37, z2, z3, iVar.f8657a, iVar.f8658c), 0, spannableString.length(), 33);
                    }
                } else {
                    iVar = c0Var.f8388f;
                    if (iVar == null) {
                    }
                    fA0 = u.a0(c0Var.f8385c, textSize, dVar7);
                    if (Float.isNaN(fA0)) {
                        if (spannableString.length() == 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i38 = length;
                        i3 = iVar.b;
                        if ((i3 & 1) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 16) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        i4 = 0;
                        spannableString.setSpan(new androidx.compose.ui.text.android.style.g(fA0, i38, z2, z3, iVar.f8657a, iVar.f8658c), 0, spannableString.length(), 33);
                    } else {
                        i4 = 0;
                    }
                }
                pVar = c0Var.f8386d;
                if (pVar != null) {
                    i28 = i4;
                    j4 = pVar.f8668a;
                    j5 = pVar.b;
                    if (androidx.compose.ui.unit.o.a(j4, com.google.android.gms.dynamite.f.o0(i28))) {
                        jB4 = androidx.compose.ui.unit.o.b(j4);
                        if (androidx.compose.ui.unit.p.a(jB4, 4294967296L)) {
                            fC2 = dVar7.U(j4);
                        } else if (androidx.compose.ui.unit.p.a(jB4, 8589934592L)) {
                            fC2 = androidx.compose.ui.unit.o.c(j4) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB5 = androidx.compose.ui.unit.o.b(j5);
                        if (androidx.compose.ui.unit.p.a(jB5, 4294967296L)) {
                            fC3 = dVar7.U(j5);
                        } else if (androidx.compose.ui.unit.p.a(jB5, 8589934592L)) {
                            fC3 = androidx.compose.ui.unit.o.c(j5) * textSize;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB4 = androidx.compose.ui.unit.o.b(j4);
                        if (androidx.compose.ui.unit.p.a(jB4, 4294967296L)) {
                            fC2 = dVar7.U(j4);
                        } else if (androidx.compose.ui.unit.p.a(jB4, 8589934592L)) {
                            fC2 = androidx.compose.ui.unit.o.c(j4) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB5 = androidx.compose.ui.unit.o.b(j5);
                        if (androidx.compose.ui.unit.p.a(jB5, 4294967296L)) {
                            fC3 = dVar7.U(j5);
                        } else if (androidx.compose.ui.unit.p.a(jB5, 8589934592L)) {
                            fC3 = androidx.compose.ui.unit.o.c(j5) * textSize;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList = new ArrayList(list6.size());
                list3 = list6;
                size = list3.size();
                for (i5 = 0; i5 < size; i5++) {
                    fVar3 = (androidx.compose.ui.text.f) list6.get(i5);
                    obj4 = fVar3.f8400a;
                    if (obj4 instanceof s0) {
                        s0Var4 = (s0) obj4;
                        if (s0Var4.f8637f != null) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (z6) {
                            arrayList.add(fVar3);
                        } else {
                            arrayList.add(fVar3);
                        }
                    }
                }
                s0Var2 = b1Var2.f8379a;
                iVar2 = s0Var2.f8637f;
                if (iVar2 != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (z4) {
                    s0Var3 = new s0(0L, 0L, s0Var2.f8634c, s0Var2.f8635d, s0Var2.f8636e, iVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    s0Var3 = new s0(0L, 0L, s0Var2.f8634c, s0Var2.f8635d, s0Var2.f8636e, iVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                a2Var = new a2(i29, spannableString, cVar);
                if (arrayList.size() <= 1) {
                    if (!arrayList.isEmpty()) {
                        s0 s0Var7 = (s0) ((androidx.compose.ui.text.f) arrayList.get(0)).f8400a;
                        a2Var.invoke(s0Var3 != 0 ? s0Var3.d(s0Var7) : s0Var7, Integer.valueOf(((androidx.compose.ui.text.f) arrayList.get(0)).b), Integer.valueOf(((androidx.compose.ui.text.f) arrayList.get(0)).f8401c));
                    }
                    collection = list3;
                } else {
                    size2 = arrayList.size();
                    i6 = size2 * 2;
                    iArr = new int[i6];
                    size3 = arrayList.size();
                    i7 = 0;
                    while (i7 < size3) {
                        androidx.compose.ui.text.f fVar5 = (androidx.compose.ui.text.f) arrayList.get(i7);
                        iArr[i7] = fVar5.b;
                        iArr[i7 + size2] = fVar5.f8401c;
                        i7++;
                        list3 = list3;
                    }
                    collection = list3;
                    if (i6 > 1) {
                        Arrays.sort(iArr);
                    }
                    iW = x.w(iArr);
                    i8 = 0;
                    r5 = s0Var3;
                    while (i8 < i6) {
                        i9 = iArr[i8];
                        if (i9 == iW) {
                            arrayList2 = arrayList;
                            i11 = i8;
                            dVar2 = dVar7;
                        } else {
                            size4 = arrayList.size();
                            i10 = 0;
                            D = r5;
                            while (i10 < size4) {
                                ArrayList arrayList4 = arrayList;
                                androidx.compose.ui.text.f fVar6 = (androidx.compose.ui.text.f) arrayList.get(i10);
                                int i39 = i8;
                                i12 = fVar6.b;
                                androidx.compose.ui.unit.d dVar8 = dVar7;
                                i13 = fVar6.f8401c;
                                if (i12 == i13) {
                                }
                                i10++;
                                i8 = i39;
                                arrayList = arrayList4;
                                dVar7 = dVar8;
                                D = D;
                            }
                            arrayList2 = arrayList;
                            i11 = i8;
                            dVar2 = dVar7;
                            if (D != 0) {
                                a2Var.invoke(D, Integer.valueOf(iW), Integer.valueOf(i9));
                            }
                            iW = i9;
                        }
                        i8 = i11 + 1;
                        r5 = r5;
                        arrayList = arrayList2;
                        dVar7 = dVar2;
                    }
                }
                dVar3 = dVar7;
                size5 = collection.size();
                i14 = 0;
                z5 = false;
                while (i14 < size5) {
                    fVar2 = (androidx.compose.ui.text.f) list6.get(i14);
                    obj3 = fVar2.f8400a;
                    if (obj3 instanceof s0) {
                        i25 = fVar2.b;
                        int i40 = fVar2.f8401c;
                        if (i25 >= 0) {
                            i23 = size5;
                            i24 = i14;
                            z5 = z5;
                            c0Var2 = c0Var;
                            dVar5 = dVar3;
                            z5 = z5;
                        } else {
                            i23 = size5;
                            i24 = i14;
                            z5 = z5;
                            c0Var2 = c0Var;
                            dVar5 = dVar3;
                            z5 = z5;
                        }
                    } else {
                        i23 = size5;
                        i24 = i14;
                        z5 = z5;
                        c0Var2 = c0Var;
                        dVar5 = dVar3;
                        z5 = z5;
                    }
                    i14 = i24 + 1;
                    c0Var = c0Var2;
                    dVar3 = dVar5;
                    size5 = i23;
                }
                c0 c0Var4 = c0Var;
                dVar4 = dVar3;
                if (z5) {
                    size8 = collection.size();
                    i21 = 0;
                    while (i21 < size8) {
                        fVar = (androidx.compose.ui.text.f) list6.get(i21);
                        bVar = (androidx.compose.ui.text.b) fVar.f8400a;
                        if (bVar instanceof s0) {
                            i22 = fVar.b;
                            int i41 = fVar.f8401c;
                            if (i22 >= 0) {
                                list5 = list7;
                            } else {
                                list5 = list7;
                            }
                        } else {
                            list5 = list7;
                        }
                        i21++;
                        list7 = list5;
                    }
                }
                list4 = list7;
                pVar2 = c0Var4.f8386d;
                if (pVar2 != null) {
                    j3 = pVar2.f8668a;
                    jB3 = androidx.compose.ui.unit.o.b(j3);
                    if (androidx.compose.ui.unit.p.a(jB3, 4294967296L)) {
                        fC = dVar4.U(j3);
                    } else if (androidx.compose.ui.unit.p.a(jB3, 8589934592L)) {
                        fC = androidx.compose.ui.unit.o.c(j3) * textSize;
                    } else {
                        fC = 0.0f;
                    }
                    f2 = fC;
                } else {
                    f2 = 0.0f;
                }
                size6 = collection.size();
                for (i15 = 0; i15 < size6; i15++) {
                    androidx.compose.ui.text.f fVar7 = (androidx.compose.ui.text.f) list6.get(i15);
                    obj2 = fVar7.f8400a;
                    if (obj2 instanceof androidx.compose.ui.text.l) {
                        r6 = (androidx.compose.ui.text.l) obj2;
                    } else {
                        r6 = th;
                    }
                    if (r6 != 0) {
                        fZ = u.Z(r6.c(), textSize, dVar4);
                        float fZ2 = u.Z(r6.a(), textSize, dVar4);
                        float fZ3 = u.Z(r6.b(), textSize, dVar4);
                        if (Float.isNaN(fZ)) {
                        }
                    }
                }
                size7 = list4.size();
                i16 = 0;
                spannable = spannableString;
                while (i16 < size7) {
                    List list8 = list4;
                    androidx.compose.ui.text.f fVar8 = (androidx.compose.ui.text.f) list8.get(i16);
                    e0 e0Var = (e0) fVar8.f8400a;
                    int i42 = fVar8.b;
                    int i43 = fVar8.f8401c;
                    for (Object obj6 : spannable.getSpans(i42, i43, androidx.emoji2.text.x.class)) {
                        spannable.removeSpan((androidx.emoji2.text.x) obj6);
                    }
                    float fC4 = androidx.compose.ui.unit.o.c(e0Var.c());
                    jB = androidx.compose.ui.unit.o.b(e0Var.c());
                    if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
                        i18 = 0;
                    } else if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
                        i18 = 1;
                    } else {
                        i18 = 2;
                    }
                    float fC5 = androidx.compose.ui.unit.o.c(e0Var.a());
                    jB2 = androidx.compose.ui.unit.o.b(e0Var.a());
                    int i44 = size7;
                    int i45 = i16;
                    if (androidx.compose.ui.unit.p.a(jB2, 4294967296L)) {
                        j2 = 8589934592L;
                        i19 = 0;
                    } else {
                        j2 = 8589934592L;
                        if (androidx.compose.ui.unit.p.a(jB2, 8589934592L)) {
                            i19 = 1;
                        } else {
                            i19 = 2;
                        }
                    }
                    iB = e0Var.b();
                    if (in.swiggy.android.discovery.b.u(iB, 1)) {
                        spannable3 = spannable;
                        dVar4 = dVar4;
                        i20 = 0;
                    } else if (in.swiggy.android.discovery.b.u(iB, 2)) {
                        spannable3 = spannable;
                        i20 = 1;
                        dVar4 = dVar4;
                    } else {
                        i20 = 3;
                        if (in.swiggy.android.discovery.b.u(iB, 3)) {
                            spannable2 = spannable;
                            i20 = 2;
                            dVar4 = dVar4;
                        } else {
                            if (!in.swiggy.android.discovery.b.u(iB, 4)) {
                                if (in.swiggy.android.discovery.b.u(iB, 5)) {
                                    dVar4 = dVar4;
                                    i20 = 4;
                                    spannable2 = spannable;
                                } else if (in.swiggy.android.discovery.b.u(iB, 6)) {
                                    spannable2 = spannable;
                                    dVar4 = dVar4;
                                    i20 = 5;
                                } else {
                                    if (!in.swiggy.android.discovery.b.u(iB, 7)) {
                                        defpackage.e.f("Invalid PlaceholderVerticalAlign");
                                        throw th;
                                    }
                                    i20 = 6;
                                }
                            }
                            spannable3 = spannable;
                        }
                        new androidx.compose.ui.text.android.style.h(fC4, i18, fC5, i19, dVar4, i20);
                        dVar4 = dVar4;
                        spannable2.setSpan(r7, i42, i43, 33);
                        spannable = spannable2;
                        list4 = list8;
                        i16 = i45 + 1;
                        size7 = i44;
                    }
                    spannable2 = spannable3;
                    new androidx.compose.ui.text.android.style.h(fC4, i18, fC5, i19, dVar4, i20);
                    dVar4 = dVar4;
                    spannable2.setSpan(r7, i42, i43, 33);
                    spannable = spannable2;
                    list4 = list8;
                    i16 = i45 + 1;
                    size7 = i44;
                }
                charSequence2 = spannable;
            }
        } else {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            s0Var = b1Var2.f8379a;
            c0Var = b1Var2.b;
            if (Intrinsics.e(s0Var.f8644m, androidx.compose.ui.text.style.k.f8660c)) {
                spannableString.setSpan(b.f8567a, 0, str3.length(), 33);
            }
            h0Var = b1Var2.f8380c;
            if (h0Var != null || (f0Var = h0Var.b) == null) {
                z = false;
            } else {
                z = f0Var.f8404a;
            }
            if (z || c0Var.f8388f != null) {
                iVar = c0Var.f8388f;
                iVar = iVar == null ? androidx.compose.ui.text.style.i.f8656d : iVar;
                fA0 = u.a0(c0Var.f8385c, textSize, dVar7);
                if (Float.isNaN(fA0)) {
                    if (spannableString.length() == 0 && kotlin.text.b0.G(spannableString) != '\n') {
                        length = spannableString.length();
                    } else {
                        length = spannableString.length() + 1;
                    }
                    int i310 = length;
                    i3 = iVar.b;
                    if ((i3 & 1) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 16) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    i4 = 0;
                    spannableString.setSpan(new androidx.compose.ui.text.android.style.g(fA0, i310, z2, z3, iVar.f8657a, iVar.f8658c), 0, spannableString.length(), 33);
                }
                pVar = c0Var.f8386d;
                if (pVar != null) {
                    i28 = i4;
                    j4 = pVar.f8668a;
                    j5 = pVar.b;
                    if ((androidx.compose.ui.unit.o.a(j4, com.google.android.gms.dynamite.f.o0(i28)) || !androidx.compose.ui.unit.o.a(j5, com.google.android.gms.dynamite.f.o0(i28))) && (j4 & 1095216660480L) != r12 && (j5 & 1095216660480L) != 0) {
                        jB4 = androidx.compose.ui.unit.o.b(j4);
                        if (androidx.compose.ui.unit.p.a(jB4, 4294967296L)) {
                            fC2 = dVar7.U(j4);
                        } else if (androidx.compose.ui.unit.p.a(jB4, 8589934592L)) {
                            fC2 = androidx.compose.ui.unit.o.c(j4) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB5 = androidx.compose.ui.unit.o.b(j5);
                        if (androidx.compose.ui.unit.p.a(jB5, 4294967296L)) {
                            fC3 = dVar7.U(j5);
                        } else if (androidx.compose.ui.unit.p.a(jB5, 8589934592L)) {
                            fC3 = androidx.compose.ui.unit.o.c(j5) * textSize;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList = new ArrayList(list6.size());
                list3 = list6;
                size = list3.size();
                while (i5 < size) {
                    fVar3 = (androidx.compose.ui.text.f) list6.get(i5);
                    obj4 = fVar3.f8400a;
                    if (obj4 instanceof s0) {
                        s0Var4 = (s0) obj4;
                        if (s0Var4.f8637f != null && s0Var4.f8635d == null && s0Var4.f8634c == null) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (z6 || ((s0) obj4).f8636e != null) {
                            arrayList.add(fVar3);
                        }
                    }
                }
                s0Var2 = b1Var2.f8379a;
                iVar2 = s0Var2.f8637f;
                if (iVar2 != null && s0Var2.f8635d == null && s0Var2.f8634c == null) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4 || s0Var2.f8636e != null) {
                    s0Var3 = new s0(0L, 0L, s0Var2.f8634c, s0Var2.f8635d, s0Var2.f8636e, iVar2, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    s0Var3 = th;
                }
                a2Var = new a2(i29, spannableString, cVar);
                if (arrayList.size() <= 1) {
                    if (!arrayList.isEmpty()) {
                        s0 s0Var8 = (s0) ((androidx.compose.ui.text.f) arrayList.get(0)).f8400a;
                        a2Var.invoke(s0Var3 != 0 ? s0Var3.d(s0Var8) : s0Var8, Integer.valueOf(((androidx.compose.ui.text.f) arrayList.get(0)).b), Integer.valueOf(((androidx.compose.ui.text.f) arrayList.get(0)).f8401c));
                    }
                    collection = list3;
                } else {
                    size2 = arrayList.size();
                    i6 = size2 * 2;
                    iArr = new int[i6];
                    size3 = arrayList.size();
                    i7 = 0;
                    while (i7 < size3) {
                        androidx.compose.ui.text.f fVar9 = (androidx.compose.ui.text.f) arrayList.get(i7);
                        iArr[i7] = fVar9.b;
                        iArr[i7 + size2] = fVar9.f8401c;
                        i7++;
                        list3 = list3;
                    }
                    collection = list3;
                    if (i6 > 1) {
                        Arrays.sort(iArr);
                    }
                    iW = x.w(iArr);
                    i8 = 0;
                    r5 = s0Var3;
                    while (i8 < i6) {
                        i9 = iArr[i8];
                        if (i9 == iW) {
                            arrayList2 = arrayList;
                            i11 = i8;
                            dVar2 = dVar7;
                        } else {
                            size4 = arrayList.size();
                            i10 = 0;
                            D = r5;
                            while (i10 < size4) {
                                ArrayList arrayList5 = arrayList;
                                androidx.compose.ui.text.f fVar10 = (androidx.compose.ui.text.f) arrayList.get(i10);
                                int i311 = i8;
                                i12 = fVar10.b;
                                androidx.compose.ui.unit.d dVar9 = dVar7;
                                i13 = fVar10.f8401c;
                                if (i12 == i13 && androidx.compose.ui.text.i.c(iW, i9, i12, i13)) {
                                    s0 s0Var9 = (s0) fVar10.f8400a;
                                    D = D != 0 ? D.d(s0Var9) : s0Var9;
                                }
                                i10++;
                                i8 = i311;
                                arrayList = arrayList5;
                                dVar7 = dVar9;
                                D = D;
                            }
                            arrayList2 = arrayList;
                            i11 = i8;
                            dVar2 = dVar7;
                            if (D != 0) {
                                a2Var.invoke(D, Integer.valueOf(iW), Integer.valueOf(i9));
                            }
                            iW = i9;
                        }
                        i8 = i11 + 1;
                        r5 = r5;
                        arrayList = arrayList2;
                        dVar7 = dVar2;
                    }
                }
                dVar3 = dVar7;
                size5 = collection.size();
                i14 = 0;
                z5 = false;
                while (i14 < size5) {
                    fVar2 = (androidx.compose.ui.text.f) list6.get(i14);
                    obj3 = fVar2.f8400a;
                    if (obj3 instanceof s0) {
                        i25 = fVar2.b;
                        int i46 = fVar2.f8401c;
                        if (i25 >= 0 || i25 >= spannableString.length() || i46 <= i25 || i46 > spannableString.length()) {
                            i23 = size5;
                            i24 = i14;
                            z5 = z5;
                            c0Var2 = c0Var;
                            dVar5 = dVar3;
                        } else {
                            s0 s0Var10 = (s0) obj3;
                            long j10 = s0Var10.f8639h;
                            androidx.compose.ui.text.style.a aVar3 = s0Var10.f8640i;
                            n nVar2 = s0Var10.f8633a;
                            if (aVar3 != null) {
                                spannableString.setSpan(new androidx.compose.ui.text.android.style.a(aVar3.f8645a), i25, i46, 33);
                            }
                            i23 = size5;
                            i24 = i14;
                            u.b0(spannableString, nVar2.b(), i25, i46);
                            w wVarC = nVar2.c();
                            float fA = nVar2.a();
                            if (wVarC != null) {
                                if (wVarC instanceof androidx.compose.ui.graphics.b1) {
                                    u.b0(spannableString, ((androidx.compose.ui.graphics.b1) wVarC).f7023a, i25, i46);
                                } else {
                                    spannableString.setSpan(new androidx.compose.ui.text.platform.style.d((x0) wVarC, fA), i25, i46, 33);
                                }
                            }
                            androidx.compose.ui.text.style.k kVar = s0Var10.f8644m;
                            if (kVar != null) {
                                int i47 = kVar.f8662a;
                                spannableString.setSpan(new androidx.compose.ui.text.android.style.k((i47 | 1) == i47, (i47 | 2) == i47), i25, i46, 33);
                                i26 = 33;
                            } else {
                                i26 = 33;
                            }
                            int i48 = i26;
                            c0Var2 = c0Var;
                            dVar5 = dVar3;
                            u.c0(spannableString, s0Var10.b, dVar5, i25, i46);
                            String str4 = s0Var10.f8638g;
                            if (str4 != null) {
                                spannableString.setSpan(new androidx.compose.ui.text.android.style.l(str4, 3), i25, i46, i48);
                            }
                            o oVar2 = s0Var10.f8641j;
                            if (oVar2 != null) {
                                spannableString.setSpan(new ScaleXSpan(oVar2.f8666a), i25, i46, i48);
                                spannableString.setSpan(new androidx.compose.ui.text.android.style.j(oVar2.b), i25, i46, i48);
                            }
                            androidx.compose.ui.text.intl.b bVar5 = s0Var10.f8642k;
                            if (bVar5 != null) {
                                spannableString.setSpan(coil3.network.g.H(bVar5), i25, i46, i48);
                            }
                            long j11 = s0Var10.f8643l;
                            if (j11 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(i0.o(j11)), i25, i46, i48);
                            }
                            y0 y0Var = s0Var10.n;
                            if (y0Var != null) {
                                long j12 = y0Var.b;
                                int iO = i0.o(y0Var.f7446a);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j12 & 4294967295L));
                                float f3 = y0Var.f7447c;
                                androidx.compose.ui.text.android.style.i iVar4 = new androidx.compose.ui.text.android.style.i(fIntBitsToFloat, fIntBitsToFloat2, f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.MIN_VALUE : f3, iO);
                                i27 = 33;
                                spannableString.setSpan(iVar4, i25, i46, 33);
                            } else {
                                i27 = i48;
                            }
                            androidx.compose.ui.graphics.drawscope.e eVar2 = s0Var10.p;
                            if (eVar2 != null) {
                                spannableString.setSpan(new androidx.compose.ui.text.platform.style.c(eVar2), i25, i46, i27);
                            }
                            z5 = (androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j10), 4294967296L) || androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j10), 8589934592L)) ? true : z5;
                        }
                        z5 = z5;
                    } else {
                        i23 = size5;
                        i24 = i14;
                        z5 = z5;
                        c0Var2 = c0Var;
                        dVar5 = dVar3;
                        z5 = z5;
                    }
                    i14 = i24 + 1;
                    c0Var = c0Var2;
                    dVar3 = dVar5;
                    size5 = i23;
                }
                c0 c0Var5 = c0Var;
                dVar4 = dVar3;
                if (z5) {
                    size8 = collection.size();
                    i21 = 0;
                    while (i21 < size8) {
                        fVar = (androidx.compose.ui.text.f) list6.get(i21);
                        bVar = (androidx.compose.ui.text.b) fVar.f8400a;
                        if (bVar instanceof s0) {
                            i22 = fVar.b;
                            int i49 = fVar.f8401c;
                            if (i22 >= 0 || i22 >= spannableString.length() || i49 <= i22 || i49 > spannableString.length()) {
                                list5 = list7;
                            } else {
                                long j13 = ((s0) bVar).f8639h;
                                long jB7 = androidx.compose.ui.unit.o.b(j13);
                                list5 = list7;
                                Object eVar3 = androidx.compose.ui.unit.p.a(jB7, 4294967296L) ? new androidx.compose.ui.text.android.style.e(dVar4.U(j13)) : androidx.compose.ui.unit.p.a(jB7, 8589934592L) ? new androidx.compose.ui.text.android.style.d(androidx.compose.ui.unit.o.c(j13)) : th;
                                if (eVar3 != null) {
                                    spannableString.setSpan(eVar3, i22, i49, 33);
                                }
                            }
                        } else {
                            list5 = list7;
                        }
                        i21++;
                        list7 = list5;
                    }
                }
                list4 = list7;
                pVar2 = c0Var5.f8386d;
                if (pVar2 != null) {
                    j3 = pVar2.f8668a;
                    jB3 = androidx.compose.ui.unit.o.b(j3);
                    if (androidx.compose.ui.unit.p.a(jB3, 4294967296L)) {
                        fC = dVar4.U(j3);
                    } else if (androidx.compose.ui.unit.p.a(jB3, 8589934592L)) {
                        fC = androidx.compose.ui.unit.o.c(j3) * textSize;
                    } else {
                        fC = 0.0f;
                    }
                    f2 = fC;
                } else {
                    f2 = 0.0f;
                }
                size6 = collection.size();
                while (i15 < size6) {
                    androidx.compose.ui.text.f fVar11 = (androidx.compose.ui.text.f) list6.get(i15);
                    obj2 = fVar11.f8400a;
                    if (obj2 instanceof androidx.compose.ui.text.l) {
                        r6 = (androidx.compose.ui.text.l) obj2;
                    } else {
                        r6 = th;
                    }
                    if (r6 != 0) {
                        fZ = u.Z(r6.c(), textSize, dVar4);
                        float fZ4 = u.Z(r6.a(), textSize, dVar4);
                        float fZ5 = u.Z(r6.b(), textSize, dVar4);
                        if (Float.isNaN(fZ) && !Float.isNaN(fZ4) && !Float.isNaN(fZ5)) {
                            spannableString.setSpan(new androidx.compose.ui.text.platform.style.b(androidx.compose.ui.text.o.f8563a, fZ, fZ4, fZ5, null, Float.NaN, androidx.compose.ui.graphics.drawscope.g.f7088a, dVar4, f2), fVar11.b, fVar11.f8401c, 33);
                        }
                    }
                }
                size7 = list4.size();
                i16 = 0;
                spannable = spannableString;
                while (i16 < size7) {
                    List list9 = list4;
                    androidx.compose.ui.text.f fVar12 = (androidx.compose.ui.text.f) list9.get(i16);
                    e0 e0Var2 = (e0) fVar12.f8400a;
                    int i410 = fVar12.b;
                    int i411 = fVar12.f8401c;
                    while (i17 < r9) {
                        spannable.removeSpan((androidx.emoji2.text.x) obj6);
                    }
                    float fC6 = androidx.compose.ui.unit.o.c(e0Var2.c());
                    jB = androidx.compose.ui.unit.o.b(e0Var2.c());
                    if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
                        i18 = 0;
                    } else if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
                        i18 = 1;
                    } else {
                        i18 = 2;
                    }
                    float fC7 = androidx.compose.ui.unit.o.c(e0Var2.a());
                    jB2 = androidx.compose.ui.unit.o.b(e0Var2.a());
                    int i412 = size7;
                    int i413 = i16;
                    if (androidx.compose.ui.unit.p.a(jB2, 4294967296L)) {
                        j2 = 8589934592L;
                        i19 = 0;
                    } else {
                        j2 = 8589934592L;
                        if (androidx.compose.ui.unit.p.a(jB2, 8589934592L)) {
                            i19 = 1;
                        } else {
                            i19 = 2;
                        }
                    }
                    iB = e0Var2.b();
                    if (in.swiggy.android.discovery.b.u(iB, 1)) {
                        spannable3 = spannable;
                        dVar4 = dVar4;
                        i20 = 0;
                    } else if (in.swiggy.android.discovery.b.u(iB, 2)) {
                        spannable3 = spannable;
                        i20 = 1;
                        dVar4 = dVar4;
                    } else {
                        i20 = 3;
                        if (in.swiggy.android.discovery.b.u(iB, 3)) {
                            spannable2 = spannable;
                            i20 = 2;
                            dVar4 = dVar4;
                        } else {
                            if (!in.swiggy.android.discovery.b.u(iB, 4)) {
                                if (in.swiggy.android.discovery.b.u(iB, 5)) {
                                    dVar4 = dVar4;
                                    i20 = 4;
                                    spannable2 = spannable;
                                } else if (in.swiggy.android.discovery.b.u(iB, 6)) {
                                    spannable2 = spannable;
                                    dVar4 = dVar4;
                                    i20 = 5;
                                } else {
                                    if (!in.swiggy.android.discovery.b.u(iB, 7)) {
                                        defpackage.e.f("Invalid PlaceholderVerticalAlign");
                                        throw th;
                                    }
                                    i20 = 6;
                                }
                            }
                            spannable3 = spannable;
                        }
                        new androidx.compose.ui.text.android.style.h(fC6, i18, fC7, i19, dVar4, i20);
                        dVar4 = dVar4;
                        spannable2.setSpan(r7, i410, i411, 33);
                        spannable = spannable2;
                        list4 = list9;
                        i16 = i413 + 1;
                        size7 = i412;
                    }
                    spannable2 = spannable3;
                    new androidx.compose.ui.text.android.style.h(fC6, i18, fC7, i19, dVar4, i20);
                    dVar4 = dVar4;
                    spannable2.setSpan(r7, i410, i411, 33);
                    spannable = spannable2;
                    list4 = list9;
                    i16 = i413 + 1;
                    size7 = i412;
                }
                charSequence2 = spannable;
            } else {
                float fA1 = u.a0(c0Var.f8385c, textSize, dVar7);
                if (!Float.isNaN(fA1)) {
                    spannableString.setSpan(new androidx.compose.ui.text.android.style.f(fA1), 0, spannableString.length(), 33);
                }
            }
            i4 = 0;
            pVar = c0Var.f8386d;
            if (pVar != null) {
                i28 = i4;
                j4 = pVar.f8668a;
                j5 = pVar.b;
                if (androidx.compose.ui.unit.o.a(j4, com.google.android.gms.dynamite.f.o0(i28))) {
                    jB4 = androidx.compose.ui.unit.o.b(j4);
                    if (androidx.compose.ui.unit.p.a(jB4, 4294967296L)) {
                        fC2 = dVar7.U(j4);
                    } else if (androidx.compose.ui.unit.p.a(jB4, 8589934592L)) {
                        fC2 = androidx.compose.ui.unit.o.c(j4) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB5 = androidx.compose.ui.unit.o.b(j5);
                    if (androidx.compose.ui.unit.p.a(jB5, 4294967296L)) {
                        fC3 = dVar7.U(j5);
                    } else if (androidx.compose.ui.unit.p.a(jB5, 8589934592L)) {
                        fC3 = androidx.compose.ui.unit.o.c(j5) * textSize;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                } else {
                    jB4 = androidx.compose.ui.unit.o.b(j4);
                    if (androidx.compose.ui.unit.p.a(jB4, 4294967296L)) {
                        fC2 = dVar7.U(j4);
                    } else if (androidx.compose.ui.unit.p.a(jB4, 8589934592L)) {
                        fC2 = androidx.compose.ui.unit.o.c(j4) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB5 = androidx.compose.ui.unit.o.b(j5);
                    if (androidx.compose.ui.unit.p.a(jB5, 4294967296L)) {
                        fC3 = dVar7.U(j5);
                    } else if (androidx.compose.ui.unit.p.a(jB5, 8589934592L)) {
                        fC3 = androidx.compose.ui.unit.o.c(j5) * textSize;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
            }
            arrayList = new ArrayList(list6.size());
            list3 = list6;
            size = list3.size();
            while (i5 < size) {
                fVar3 = (androidx.compose.ui.text.f) list6.get(i5);
                obj4 = fVar3.f8400a;
                if (obj4 instanceof s0) {
                    s0Var4 = (s0) obj4;
                    if (s0Var4.f8637f != null) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (z6) {
                        arrayList.add(fVar3);
                    } else {
                        arrayList.add(fVar3);
                    }
                }
            }
            s0Var2 = b1Var2.f8379a;
            iVar2 = s0Var2.f8637f;
            if (iVar2 != null) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (z4) {
                s0Var3 = new s0(0L, 0L, s0Var2.f8634c, s0Var2.f8635d, s0Var2.f8636e, iVar2, null, 0L, null, null, null, 0L, null, null, 65475);
            } else {
                s0Var3 = new s0(0L, 0L, s0Var2.f8634c, s0Var2.f8635d, s0Var2.f8636e, iVar2, null, 0L, null, null, null, 0L, null, null, 65475);
            }
            a2Var = new a2(i29, spannableString, cVar);
            if (arrayList.size() <= 1) {
                if (!arrayList.isEmpty()) {
                    s0 s0Var11 = (s0) ((androidx.compose.ui.text.f) arrayList.get(0)).f8400a;
                    a2Var.invoke(s0Var3 != 0 ? s0Var3.d(s0Var11) : s0Var11, Integer.valueOf(((androidx.compose.ui.text.f) arrayList.get(0)).b), Integer.valueOf(((androidx.compose.ui.text.f) arrayList.get(0)).f8401c));
                }
                collection = list3;
            } else {
                size2 = arrayList.size();
                i6 = size2 * 2;
                iArr = new int[i6];
                size3 = arrayList.size();
                i7 = 0;
                while (i7 < size3) {
                    androidx.compose.ui.text.f fVar13 = (androidx.compose.ui.text.f) arrayList.get(i7);
                    iArr[i7] = fVar13.b;
                    iArr[i7 + size2] = fVar13.f8401c;
                    i7++;
                    list3 = list3;
                }
                collection = list3;
                if (i6 > 1) {
                    Arrays.sort(iArr);
                }
                iW = x.w(iArr);
                i8 = 0;
                r5 = s0Var3;
                while (i8 < i6) {
                    i9 = iArr[i8];
                    if (i9 == iW) {
                        arrayList2 = arrayList;
                        i11 = i8;
                        dVar2 = dVar7;
                    } else {
                        size4 = arrayList.size();
                        i10 = 0;
                        D = r5;
                        while (i10 < size4) {
                            ArrayList arrayList6 = arrayList;
                            androidx.compose.ui.text.f fVar14 = (androidx.compose.ui.text.f) arrayList.get(i10);
                            int i312 = i8;
                            i12 = fVar14.b;
                            androidx.compose.ui.unit.d dVar10 = dVar7;
                            i13 = fVar14.f8401c;
                            if (i12 == i13) {
                            }
                            i10++;
                            i8 = i312;
                            arrayList = arrayList6;
                            dVar7 = dVar10;
                            D = D;
                        }
                        arrayList2 = arrayList;
                        i11 = i8;
                        dVar2 = dVar7;
                        if (D != 0) {
                            a2Var.invoke(D, Integer.valueOf(iW), Integer.valueOf(i9));
                        }
                        iW = i9;
                    }
                    i8 = i11 + 1;
                    r5 = r5;
                    arrayList = arrayList2;
                    dVar7 = dVar2;
                }
            }
            dVar3 = dVar7;
            size5 = collection.size();
            i14 = 0;
            z5 = false;
            while (i14 < size5) {
                fVar2 = (androidx.compose.ui.text.f) list6.get(i14);
                obj3 = fVar2.f8400a;
                if (obj3 instanceof s0) {
                    i25 = fVar2.b;
                    int i414 = fVar2.f8401c;
                    if (i25 >= 0) {
                        i23 = size5;
                        i24 = i14;
                        z5 = z5;
                        c0Var2 = c0Var;
                        dVar5 = dVar3;
                        z5 = z5;
                    } else {
                        i23 = size5;
                        i24 = i14;
                        z5 = z5;
                        c0Var2 = c0Var;
                        dVar5 = dVar3;
                        z5 = z5;
                    }
                } else {
                    i23 = size5;
                    i24 = i14;
                    z5 = z5;
                    c0Var2 = c0Var;
                    dVar5 = dVar3;
                    z5 = z5;
                }
                i14 = i24 + 1;
                c0Var = c0Var2;
                dVar3 = dVar5;
                size5 = i23;
            }
            c0 c0Var6 = c0Var;
            dVar4 = dVar3;
            if (z5) {
                size8 = collection.size();
                i21 = 0;
                while (i21 < size8) {
                    fVar = (androidx.compose.ui.text.f) list6.get(i21);
                    bVar = (androidx.compose.ui.text.b) fVar.f8400a;
                    if (bVar instanceof s0) {
                        i22 = fVar.b;
                        int i415 = fVar.f8401c;
                        if (i22 >= 0) {
                            list5 = list7;
                        } else {
                            list5 = list7;
                        }
                    } else {
                        list5 = list7;
                    }
                    i21++;
                    list7 = list5;
                }
            }
            list4 = list7;
            pVar2 = c0Var6.f8386d;
            if (pVar2 != null) {
                j3 = pVar2.f8668a;
                jB3 = androidx.compose.ui.unit.o.b(j3);
                if (androidx.compose.ui.unit.p.a(jB3, 4294967296L)) {
                    fC = dVar4.U(j3);
                } else if (androidx.compose.ui.unit.p.a(jB3, 8589934592L)) {
                    fC = androidx.compose.ui.unit.o.c(j3) * textSize;
                } else {
                    fC = 0.0f;
                }
                f2 = fC;
            } else {
                f2 = 0.0f;
            }
            size6 = collection.size();
            while (i15 < size6) {
                androidx.compose.ui.text.f fVar15 = (androidx.compose.ui.text.f) list6.get(i15);
                obj2 = fVar15.f8400a;
                if (obj2 instanceof androidx.compose.ui.text.l) {
                    r6 = (androidx.compose.ui.text.l) obj2;
                } else {
                    r6 = th;
                }
                if (r6 != 0) {
                    fZ = u.Z(r6.c(), textSize, dVar4);
                    float fZ6 = u.Z(r6.a(), textSize, dVar4);
                    float fZ7 = u.Z(r6.b(), textSize, dVar4);
                    if (Float.isNaN(fZ)) {
                    }
                }
            }
            size7 = list4.size();
            i16 = 0;
            spannable = spannableString;
            while (i16 < size7) {
                List list10 = list4;
                androidx.compose.ui.text.f fVar16 = (androidx.compose.ui.text.f) list10.get(i16);
                e0 e0Var3 = (e0) fVar16.f8400a;
                int i416 = fVar16.b;
                int i417 = fVar16.f8401c;
                while (i17 < r9) {
                    spannable.removeSpan((androidx.emoji2.text.x) obj6);
                }
                float fC8 = androidx.compose.ui.unit.o.c(e0Var3.c());
                jB = androidx.compose.ui.unit.o.b(e0Var3.c());
                if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
                    i18 = 0;
                } else if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
                    i18 = 1;
                } else {
                    i18 = 2;
                }
                float fC9 = androidx.compose.ui.unit.o.c(e0Var3.a());
                jB2 = androidx.compose.ui.unit.o.b(e0Var3.a());
                int i418 = size7;
                int i419 = i16;
                if (androidx.compose.ui.unit.p.a(jB2, 4294967296L)) {
                    j2 = 8589934592L;
                    i19 = 0;
                } else {
                    j2 = 8589934592L;
                    if (androidx.compose.ui.unit.p.a(jB2, 8589934592L)) {
                        i19 = 1;
                    } else {
                        i19 = 2;
                    }
                }
                iB = e0Var3.b();
                if (in.swiggy.android.discovery.b.u(iB, 1)) {
                    spannable3 = spannable;
                    dVar4 = dVar4;
                    i20 = 0;
                } else if (in.swiggy.android.discovery.b.u(iB, 2)) {
                    spannable3 = spannable;
                    i20 = 1;
                    dVar4 = dVar4;
                } else {
                    i20 = 3;
                    if (in.swiggy.android.discovery.b.u(iB, 3)) {
                        spannable2 = spannable;
                        i20 = 2;
                        dVar4 = dVar4;
                    } else {
                        if (!in.swiggy.android.discovery.b.u(iB, 4)) {
                            if (in.swiggy.android.discovery.b.u(iB, 5)) {
                                dVar4 = dVar4;
                                i20 = 4;
                                spannable2 = spannable;
                            } else if (in.swiggy.android.discovery.b.u(iB, 6)) {
                                spannable2 = spannable;
                                dVar4 = dVar4;
                                i20 = 5;
                            } else {
                                if (!in.swiggy.android.discovery.b.u(iB, 7)) {
                                    defpackage.e.f("Invalid PlaceholderVerticalAlign");
                                    throw th;
                                }
                                i20 = 6;
                            }
                        }
                        spannable3 = spannable;
                    }
                    new androidx.compose.ui.text.android.style.h(fC8, i18, fC9, i19, dVar4, i20);
                    dVar4 = dVar4;
                    spannable2.setSpan(r7, i416, i417, 33);
                    spannable = spannable2;
                    list4 = list10;
                    i16 = i419 + 1;
                    size7 = i418;
                }
                spannable2 = spannable3;
                new androidx.compose.ui.text.android.style.h(fC8, i18, fC9, i19, dVar4, i20);
                dVar4 = dVar4;
                spannable2.setSpan(r7, i416, i417, 33);
                spannable = spannable2;
                list4 = list10;
                i16 = i419 + 1;
                size7 = i418;
            }
            charSequence2 = spannable;
        }
        this.f8575h = charSequence2;
        this.f8576i = new androidx.compose.ui.text.android.g(charSequence2, this.f8574g, this.f8579l);
    }

    @Override // androidx.compose.ui.text.b0
    public final boolean a() {
        org.jose4j.jwa.e eVar = this.f8577j;
        if (eVar != null ? eVar.z() : false) {
            return true;
        }
        if (!this.f8578k && in.swiggy.android.feature.logout.a.b(this.b)) {
            v vVar = j.f8593a;
            v vVar2 = j.f8593a;
            y2 y2VarM = (y2) vVar2.b;
            if (y2VarM == null) {
                if (androidx.emoji2.text.i.d()) {
                    y2VarM = vVar2.m();
                    vVar2.b = y2VarM;
                } else {
                    y2VarM = k.f8594a;
                }
            }
            if (((Boolean) y2VarM.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.b0
    public final float b() {
        return this.f8576i.c();
    }

    @Override // androidx.compose.ui.text.b0
    public final float c() {
        androidx.compose.ui.text.android.g gVar = this.f8576i;
        float f2 = gVar.f8321e;
        TextPaint textPaint = gVar.b;
        if (!Float.isNaN(f2)) {
            return gVar.f8321e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = gVar.f8318a;
        lineInstance.setText(new androidx.compose.ui.text.android.c(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, androidx.compose.ui.text.android.h.f8325a);
        int i2 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new IntRange(i2, next, 1));
            } else {
                IntRange intRange = (IntRange) priorityQueue.peek();
                if (intRange != null && intRange.b - intRange.f87487a < next - i2) {
                    priorityQueue.poll();
                    priorityQueue.add(new IntRange(i2, next, 1));
                }
            }
            i2 = next;
        }
        boolean zIsEmpty = priorityQueue.isEmpty();
        float desiredWidth = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (!zIsEmpty) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                retrofit2.b.a();
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            IntRange intRange2 = (IntRange) it.next();
            desiredWidth = Layout.getDesiredWidth(gVar.b(), intRange2.f87487a, intRange2.b, textPaint);
            while (it.hasNext()) {
                IntRange intRange3 = (IntRange) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(gVar.b(), intRange3.f87487a, intRange3.b, textPaint));
            }
        }
        gVar.f8321e = desiredWidth;
        return desiredWidth;
    }
}
