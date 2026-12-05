package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.common.collect.ImmutableMap;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 extends FrameLayout implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f19390a;
    public final a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f19391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f19392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19394f;

    public c1(Context context) {
        super(context, null);
        this.f19391c = Collections.EMPTY_LIST;
        this.f19392d = d.f19395g;
        this.f19393e = 0.0533f;
        this.f19394f = 0.08f;
        c cVar = new c(context, 0);
        this.f19390a = cVar;
        a1 a1Var = new a1(context, null);
        this.b = a1Var;
        a1Var.setBackgroundColor(0);
        addView(cVar);
        addView(a1Var);
    }

    @Override // com.google.android.exoplayer2.ui.w0
    public final void a(List list, d dVar, float f2, float f3) {
        this.f19392d = dVar;
        this.f19393e = f2;
        this.f19394f = f3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.google.android.exoplayer2.text.b bVar = (com.google.android.exoplayer2.text.b) list.get(i2);
            if (bVar.f18994d != null) {
                arrayList.add(bVar);
            } else {
                arrayList2.add(bVar);
            }
        }
        if (!this.f19391c.isEmpty() || !arrayList2.isEmpty()) {
            this.f19391c = arrayList2;
            c();
        }
        this.f19390a.a(arrayList, dVar, f2, f3);
        invalidate();
    }

    public final String b(float f2, int i2) {
        float fI = in.swiggy.android.dodineoutwidgets.di.a.I(f2, i2, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fI == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fI / getContext().getResources().getDisplayMetrics().density)};
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        return String.format(Locale.US, ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL_PX, objArr);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0230  */
    /* JADX WARN: Code duplicated, block: B:102:0x024a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0253  */
    /* JADX WARN: Code duplicated, block: B:105:0x0264  */
    /* JADX WARN: Code duplicated, block: B:107:0x0280 A[LOOP:2: B:106:0x027e->B:107:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02a3 A[LOOP:3: B:109:0x029d->B:111:0x02a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:116:0x0303  */
    /* JADX WARN: Code duplicated, block: B:119:0x0315  */
    /* JADX WARN: Code duplicated, block: B:121:0x031b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0333  */
    /* JADX WARN: Code duplicated, block: B:124:0x0339  */
    /* JADX WARN: Code duplicated, block: B:125:0x034f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0355  */
    /* JADX WARN: Code duplicated, block: B:128:0x0358  */
    /* JADX WARN: Code duplicated, block: B:130:0x035c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0365  */
    /* JADX WARN: Code duplicated, block: B:133:0x036b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0385  */
    /* JADX WARN: Code duplicated, block: B:137:0x0389  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:140:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:150:0x03da  */
    /* JADX WARN: Code duplicated, block: B:153:0x03de  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:155:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:165:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:166:0x0401  */
    /* JADX WARN: Code duplicated, block: B:167:0x0405  */
    /* JADX WARN: Code duplicated, block: B:168:0x0409  */
    /* JADX WARN: Code duplicated, block: B:170:0x040d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0411  */
    /* JADX WARN: Code duplicated, block: B:173:0x0415  */
    /* JADX WARN: Code duplicated, block: B:175:0x0428  */
    /* JADX WARN: Code duplicated, block: B:178:0x042c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0432  */
    /* JADX WARN: Code duplicated, block: B:181:0x043a  */
    /* JADX WARN: Code duplicated, block: B:183:0x043d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x043f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0442  */
    /* JADX WARN: Code duplicated, block: B:187:0x0446  */
    /* JADX WARN: Code duplicated, block: B:188:0x044c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0452  */
    /* JADX WARN: Code duplicated, block: B:190:0x0458  */
    /* JADX WARN: Code duplicated, block: B:193:0x0466  */
    /* JADX WARN: Code duplicated, block: B:194:0x0469  */
    /* JADX WARN: Code duplicated, block: B:197:0x047b  */
    /* JADX WARN: Code duplicated, block: B:209:0x0493  */
    /* JADX WARN: Code duplicated, block: B:239:0x0508  */
    /* JADX WARN: Code duplicated, block: B:241:0x0518  */
    /* JADX WARN: Code duplicated, block: B:244:0x052d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0560  */
    /* JADX WARN: Code duplicated, block: B:253:0x058c A[LOOP:6: B:251:0x0586->B:253:0x058c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:257:0x05a7 A[LOOP:7: B:255:0x05a1->B:257:0x05a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:265:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:269:0x0603  */
    /* JADX WARN: Code duplicated, block: B:273:0x061e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0621  */
    /* JADX WARN: Code duplicated, block: B:279:0x0628  */
    /* JADX WARN: Code duplicated, block: B:282:0x0643  */
    /* JADX WARN: Code duplicated, block: B:285:0x0660  */
    /* JADX WARN: Code duplicated, block: B:287:0x066b  */
    /* JADX WARN: Code duplicated, block: B:289:0x066e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0671  */
    /* JADX WARN: Code duplicated, block: B:291:0x0674  */
    /* JADX WARN: Code duplicated, block: B:293:0x0692  */
    /* JADX WARN: Code duplicated, block: B:311:0x053a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0179  */
    /* JADX WARN: Code duplicated, block: B:55:0x018c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0199  */
    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x01af  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x020b  */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x02a3, please report this as an issue */
    public final void c() {
        String strConcat;
        String str;
        String str2;
        int i2;
        float f2;
        String str3;
        Layout.Alignment alignment;
        String str4;
        int i3;
        int i4;
        Object obj;
        int i5;
        String str5;
        int i6;
        String str6;
        String str7;
        String str8;
        Object obj2;
        String str9;
        CharSequence charSequence;
        float f3;
        String str10;
        int i7;
        String str11;
        Spanned spanned;
        HashSet hashSet;
        BackgroundColorSpan[] backgroundColorSpanArr;
        int length;
        int i8;
        HashMap map;
        Iterator it;
        SparseArray sparseArray;
        Object[] spans;
        int length2;
        int i9;
        String str12;
        String str13;
        String str14;
        StringBuilder sb;
        int i10;
        int i11;
        androidx.camera.camera2.internal.compat.workaround.b bVar;
        Iterator it2;
        Iterator it3;
        Object obj3;
        boolean z;
        boolean z2;
        int i12;
        com.google.android.exoplayer2.text.span.d dVar;
        int i13;
        int i14;
        StringBuilder sb2;
        int i15;
        String str15;
        String strD;
        int i16;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size;
        String str16;
        int spanStart;
        int spanEnd;
        y yVar;
        y yVar2;
        float f4;
        String str17;
        Layout.Alignment alignment2;
        String str18;
        int i17;
        String str19;
        String str20;
        String str21;
        boolean z3;
        StringBuilder sb3 = new StringBuilder();
        String strH0 = in.swiggy.android.dish.dishviewmodels.h0.h0(this.f19392d.f19396a);
        int i18 = 0;
        String strB = b(this.f19393e, 0);
        float f5 = 1.2f;
        Float fValueOf = Float.valueOf(1.2f);
        d dVar2 = this.f19392d;
        int i19 = dVar2.f19398d;
        int i20 = dVar2.f19399e;
        int i21 = 2;
        int i22 = 1;
        if (i19 == 1) {
            Object[] objArr = {in.swiggy.android.dish.dishviewmodels.h0.h0(i20)};
            int i23 = com.google.android.exoplayer2.util.x.f19759a;
            strConcat = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i19 == 2) {
            String strH1 = in.swiggy.android.dish.dishviewmodels.h0.h0(i20);
            int i24 = com.google.android.exoplayer2.util.x.f19759a;
            Locale locale = Locale.US;
            strConcat = "0.1em 0.12em 0.15em ".concat(strH1);
        } else if (i19 == 3) {
            String strH2 = in.swiggy.android.dish.dishviewmodels.h0.h0(i20);
            int i25 = com.google.android.exoplayer2.util.x.f19759a;
            Locale locale2 = Locale.US;
            strConcat = "0.06em 0.08em 0.15em ".concat(strH2);
        } else if (i19 != 4) {
            strConcat = "unset";
        } else {
            String strH3 = in.swiggy.android.dish.dishviewmodels.h0.h0(i20);
            int i26 = com.google.android.exoplayer2.util.x.f19759a;
            Locale locale3 = Locale.US;
            strConcat = "-0.05em -0.05em 0.15em ".concat(strH3);
        }
        Object[] objArr2 = {strH0, strB, fValueOf, strConcat};
        int i27 = com.google.android.exoplayer2.util.x.f19759a;
        sb3.append(String.format(Locale.US, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr2));
        HashMap map2 = new HashMap();
        String strP = in.swiggy.android.dish.dishviewmodels.h0.p("default_bg");
        String strH4 = in.swiggy.android.dish.dishviewmodels.h0.h0(this.f19392d.b);
        String str22 = "background-color:";
        StringBuilder sb4 = new StringBuilder("background-color:");
        sb4.append(strH4);
        String str23 = ";";
        sb4.append(";");
        map2.put(strP, sb4.toString());
        int i28 = 0;
        while (i28 < this.f19391c.size()) {
            com.google.android.exoplayer2.text.b bVar2 = (com.google.android.exoplayer2.text.b) this.f19391c.get(i28);
            float f6 = bVar2.f18998h;
            int i29 = bVar2.p;
            float f7 = f6 != -3.4028235E38f ? f6 * 100.0f : 50.0f;
            float f8 = f5;
            int i30 = bVar2.f18999i;
            int i31 = -100;
            int i32 = i30 != i22 ? i30 != i21 ? i18 : -100 : -50;
            float f9 = bVar2.f18995e;
            if (f9 != r15) {
                if (bVar2.f18996f != i22) {
                    str = String.format(Locale.US, "%.2f%%", Float.valueOf(f9 * 100.0f));
                    int i33 = bVar2.f18997g;
                    if (i29 == i22) {
                        i31 = -(i33 != i22 ? i33 != i21 ? 0 : -100 : -50);
                    } else {
                        i31 = i33 != i22 ? i33 != i21 ? 0 : -100 : -50;
                    }
                } else {
                    if (f9 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(f9 * f8));
                        i2 = 0;
                    } else {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f9) - 1.0f) * f8));
                        i2 = i22;
                    }
                    i31 = 0;
                }
                f2 = bVar2.f19000j;
                if (f2 != -8388609) {
                    str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f2 * 100.0f));
                } else {
                    str3 = "fit-content";
                }
                String str24 = str3;
                alignment = bVar2.b;
                str4 = "end";
                if (alignment == null) {
                    i5 = i22;
                    obj = ComposeSessionReplayConstants.CSS.CENTER;
                    i4 = 2;
                } else {
                    i3 = b1.f19381a[alignment.ordinal()];
                    if (i3 != i22) {
                        i4 = 2;
                        if (i3 != 2) {
                            obj = ComposeSessionReplayConstants.CSS.CENTER;
                        } else {
                            obj = "end";
                        }
                    } else {
                        i4 = 2;
                        obj = "start";
                    }
                    i5 = 1;
                }
                if (i29 != i5) {
                    str5 = "vertical-rl";
                } else if (i29 != i4) {
                    str5 = "horizontal-tb";
                } else {
                    str5 = "vertical-lr";
                }
                String str25 = str5;
                String strB2 = b(bVar2.o, bVar2.n);
                if (bVar2.f19002l) {
                    i6 = bVar2.f19003m;
                } else {
                    i6 = this.f19392d.f19397c;
                }
                String strH5 = in.swiggy.android.dish.dishviewmodels.h0.h0(i6);
                str6 = ComposeSessionReplayConstants.CSS.RIGHT;
                str7 = ComposeSessionReplayConstants.CSS.TOP;
                int i34 = i28;
                if (i29 != 1) {
                    if (i2 != 0) {
                        str6 = "left";
                    }
                    str8 = str6;
                    obj2 = ComposeSessionReplayConstants.CSS.TOP;
                } else if (i29 != 2) {
                    if (i2 != 0) {
                        str7 = "bottom";
                    }
                    obj2 = "left";
                    str8 = str7;
                } else {
                    if (i2 == 0) {
                        str6 = "left";
                    }
                    str8 = str6;
                    obj2 = ComposeSessionReplayConstants.CSS.TOP;
                }
                if (i29 != 2 || i29 == 1) {
                    str9 = ComposeSessionReplayConstants.CSS.HEIGHT;
                    int i35 = i31;
                    i31 = i32;
                    i32 = i35;
                } else {
                    str9 = ComposeSessionReplayConstants.CSS.WIDTH;
                }
                String str26 = str9;
                charSequence = bVar2.f18992a;
                f3 = getContext().getResources().getDisplayMetrics().density;
                Pattern pattern = z.f19483a;
                str10 = "";
                if (charSequence == null) {
                    ImmutableMap.k();
                    i7 = i32;
                    str11 = "start";
                    bVar = new androidx.camera.camera2.internal.compat.workaround.b("", 2, false);
                } else {
                    i7 = i32;
                    str11 = "start";
                    if (charSequence instanceof Spanned) {
                        str10 = "";
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        i8 = 0;
                        for (length = backgroundColorSpanArr.length; i8 < length; length = length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i8].getBackgroundColor()));
                            i8++;
                        }
                        map = new HashMap();
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            Iterator it4 = it;
                            StringBuilder sb5 = new StringBuilder(14);
                            sb5.append("bg_");
                            sb5.append(iIntValue);
                            String strP2 = in.swiggy.android.dish.dishviewmodels.h0.p(sb5.toString());
                            String strH6 = in.swiggy.android.dish.dishviewmodels.h0.h0(iIntValue);
                            int i36 = com.google.android.exoplayer2.util.x.f19759a;
                            Locale locale4 = Locale.US;
                            map.put(strP2, str22 + strH6 + str23);
                            it = it4;
                        }
                        sparseArray = new SparseArray();
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        length2 = spans.length;
                        i9 = 0;
                        while (i9 < length2) {
                            Object[] objArr3 = spans;
                            obj3 = objArr3[i9];
                            String str27 = str23;
                            z = obj3 instanceof StrikethroughSpan;
                            String string = null;
                            if (z) {
                                z2 = z;
                                strD = "<span style='text-decoration:line-through;'>";
                            } else {
                                z2 = z;
                                if (obj3 instanceof ForegroundColorSpan) {
                                    String strH7 = in.swiggy.android.dish.dishviewmodels.h0.h0(((ForegroundColorSpan) obj3).getForegroundColor());
                                    int i37 = com.google.android.exoplayer2.util.x.f19759a;
                                    Locale locale5 = Locale.US;
                                    strD = defpackage.w.D("<span style='color:", strH7, ";'>");
                                } else {
                                    str22 = str22;
                                    if (obj3 instanceof BackgroundColorSpan) {
                                        int backgroundColor = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                        int i38 = com.google.android.exoplayer2.util.x.f19759a;
                                        Locale locale6 = Locale.US;
                                        i12 = length2;
                                        strD = androidx.camera.camera2.internal.l.j(backgroundColor, "<span class='bg_", "'>");
                                    } else {
                                        i12 = length2;
                                        if (obj3 instanceof com.google.android.exoplayer2.text.span.a) {
                                            strD = "<span style='text-combine-upright:all;'>";
                                        } else if (obj3 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f3;
                                            }
                                            Object[] objArr4 = {Float.valueOf(size)};
                                            int i39 = com.google.android.exoplayer2.util.x.f19759a;
                                            strD = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr4);
                                        } else if (obj3 instanceof RelativeSizeSpan) {
                                            Object[] objArr5 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                            int i40 = com.google.android.exoplayer2.util.x.f19759a;
                                            strD = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr5);
                                        } else if (obj3 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj3).getFamily();
                                            if (family != null) {
                                                int i41 = com.google.android.exoplayer2.util.x.f19759a;
                                                Locale locale7 = Locale.US;
                                                strD = defpackage.w.D("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strD = null;
                                            }
                                        } else if (obj3 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj3).getStyle();
                                            if (style != 1) {
                                                strD = "<b>";
                                            } else if (style != 2) {
                                                strD = "<i>";
                                            } else if (style != 3) {
                                                strD = null;
                                            } else {
                                                strD = "<b><i>";
                                            }
                                        } else if (obj3 instanceof com.google.android.exoplayer2.text.span.c) {
                                            i16 = ((com.google.android.exoplayer2.text.span.c) obj3).b;
                                            if (i16 != -1) {
                                                strD = "<ruby style='ruby-position:unset;'>";
                                            } else if (i16 != 1) {
                                                strD = "<ruby style='ruby-position:over;'>";
                                            } else if (i16 != 2) {
                                                strD = null;
                                            } else {
                                                strD = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            strD = "<u>";
                                        } else if (obj3 instanceof com.google.android.exoplayer2.text.span.d) {
                                            dVar = (com.google.android.exoplayer2.text.span.d) obj3;
                                            i13 = dVar.f19123a;
                                            i14 = dVar.b;
                                            sb2 = new StringBuilder();
                                            if (i14 != 1) {
                                                i15 = 2;
                                                if (i14 == 2) {
                                                    sb2.append("open ");
                                                }
                                            } else {
                                                i15 = 2;
                                                sb2.append("filled ");
                                            }
                                            if (i13 != 0) {
                                                sb2.append("none");
                                            } else if (i13 != 1) {
                                                sb2.append("circle");
                                            } else if (i13 != i15) {
                                                sb2.append("dot");
                                            } else if (i13 != 3) {
                                                sb2.append("unset");
                                            } else {
                                                sb2.append("sesame");
                                            }
                                            String string2 = sb2.toString();
                                            if (dVar.f19124c != 2) {
                                                str15 = "over right";
                                            } else {
                                                str15 = "under left";
                                            }
                                            Object[] objArr6 = {string2, str15};
                                            int i42 = com.google.android.exoplayer2.util.x.f19759a;
                                            strD = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr6);
                                        } else {
                                            strD = null;
                                        }
                                    }
                                }
                                if (z2 && !(obj3 instanceof ForegroundColorSpan) && !(obj3 instanceof BackgroundColorSpan) && !(obj3 instanceof com.google.android.exoplayer2.text.span.a) && !(obj3 instanceof AbsoluteSizeSpan) && !(obj3 instanceof RelativeSizeSpan) && !(obj3 instanceof com.google.android.exoplayer2.text.span.d)) {
                                    if (obj3 instanceof TypefaceSpan) {
                                        str16 = ((TypefaceSpan) obj3).getFamily() != null ? "</span>" : null;
                                    } else {
                                        if (obj3 instanceof StyleSpan) {
                                            int style2 = ((StyleSpan) obj3).getStyle();
                                            if (style2 == 1) {
                                                string = "</b>";
                                            } else if (style2 == 2) {
                                                string = "</i>";
                                            } else if (style2 == 3) {
                                                string = "</i></b>";
                                            }
                                        } else if (obj3 instanceof com.google.android.exoplayer2.text.span.c) {
                                            String strA = z.a(((com.google.android.exoplayer2.text.span.c) obj3).f19122a);
                                            StringBuilder sb6 = new StringBuilder(com.appsflyer.internal.k.b(16, strA));
                                            sb6.append("<rt>");
                                            sb6.append(strA);
                                            sb6.append("</rt></ruby>");
                                            string = sb6.toString();
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            string = "</u>";
                                        }
                                        str16 = string;
                                    }
                                }
                                spanStart = spanned.getSpanStart(obj3);
                                spanEnd = spanned.getSpanEnd(obj3);
                                if (strD != null) {
                                    str16.getClass();
                                    x xVar = new x(spanStart, spanEnd, strD, str16);
                                    yVar = (y) sparseArray.get(spanStart);
                                    if (yVar == null) {
                                        yVar = new y();
                                        sparseArray.put(spanStart, yVar);
                                    }
                                    yVar.f19482a.add(xVar);
                                    yVar2 = (y) sparseArray.get(spanEnd);
                                    if (yVar2 == null) {
                                        yVar2 = new y();
                                        sparseArray.put(spanEnd, yVar2);
                                    }
                                    yVar2.b.add(xVar);
                                }
                                i9++;
                                spans = objArr3;
                                str23 = str27;
                                str22 = str22;
                                length2 = i12;
                                str4 = str4;
                            }
                            i12 = length2;
                            str16 = z2 ? "</span>" : "</span>";
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strD != null) {
                                str16.getClass();
                                x xVar2 = new x(spanStart, spanEnd, strD, str16);
                                yVar = (y) sparseArray.get(spanStart);
                                if (yVar == null) {
                                    yVar = new y();
                                    sparseArray.put(spanStart, yVar);
                                }
                                yVar.f19482a.add(xVar2);
                                yVar2 = (y) sparseArray.get(spanEnd);
                                if (yVar2 == null) {
                                    yVar2 = new y();
                                    sparseArray.put(spanEnd, yVar2);
                                }
                                yVar2.b.add(xVar2);
                            }
                            i9++;
                            spans = objArr3;
                            str23 = str27;
                            str22 = str22;
                            length2 = i12;
                            str4 = str4;
                        }
                        str12 = str23;
                        str13 = str22;
                        str14 = str4;
                        sb = new StringBuilder(spanned.length());
                        i10 = 0;
                        i11 = 0;
                        while (i10 < sparseArray.size()) {
                            int iKeyAt = sparseArray.keyAt(i10);
                            sb.append(z.a(spanned.subSequence(i11, iKeyAt)));
                            y yVar3 = (y) sparseArray.get(iKeyAt);
                            ArrayList arrayList = yVar3.b;
                            ArrayList arrayList2 = yVar3.f19482a;
                            SparseArray sparseArray2 = sparseArray;
                            Collections.sort(arrayList, x.f19478f);
                            it2 = yVar3.b.iterator();
                            while (it2.hasNext()) {
                                sb.append(((x) it2.next()).f19481d);
                            }
                            Collections.sort(arrayList2, x.f19477e);
                            it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                sb.append(((x) it3.next()).f19480c);
                            }
                            i10++;
                            i11 = iKeyAt;
                            sparseArray = sparseArray2;
                        }
                        sb.append(z.a(spanned.subSequence(i11, spanned.length())));
                        bVar = new androidx.camera.camera2.internal.compat.workaround.b(sb.toString(), 2, false);
                    } else {
                        String strA2 = z.a(charSequence);
                        ImmutableMap.k();
                        bVar = new androidx.camera.camera2.internal.compat.workaround.b(strA2, 2, false);
                    }
                    for (String str28 : map2.keySet()) {
                        str21 = (String) map2.put(str28, (String) map2.get(str28));
                        if (str21 != null || str21.equals(map2.get(str28))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        com.google.android.exoplayer2.util.c.i(z3);
                    }
                    Integer numValueOf = Integer.valueOf(i34);
                    Float fValueOf2 = Float.valueOf(f7);
                    Integer numValueOf2 = Integer.valueOf(i7);
                    Integer numValueOf3 = Integer.valueOf(i31);
                    f4 = bVar2.q;
                    if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        if (i29 != 2 || i29 == 1) {
                            str20 = "skewY";
                        } else {
                            str20 = "skewX";
                        }
                        Object[] objArr7 = {str20, Float.valueOf(f4)};
                        int i43 = com.google.android.exoplayer2.util.x.f19759a;
                        str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                    } else {
                        str17 = str10;
                    }
                    sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, obj2, fValueOf2, str8, str2, str26, str24, obj, str25, strB2, strH5, numValueOf2, numValueOf3, str17));
                    sb3.append("<span class='default_bg'>");
                    alignment2 = bVar2.f18993c;
                    str18 = bVar.b;
                    if (alignment2 != null) {
                        i17 = b1.f19381a[alignment2.ordinal()];
                        if (i17 != 1) {
                            i21 = 2;
                            if (i17 != 2) {
                                str19 = ComposeSessionReplayConstants.CSS.CENTER;
                            } else {
                                str19 = str14;
                            }
                        } else {
                            i21 = 2;
                            str19 = str11;
                        }
                        sb3.append("<span style='display:inline-block; text-align:" + str19 + ";'>");
                        sb3.append(str18);
                        sb3.append("</span>");
                    } else {
                        i21 = 2;
                        sb3.append(str18);
                    }
                    sb3.append("</span></div>");
                    i28 = i34 + 1;
                    f5 = f8;
                    str23 = str12;
                    str22 = str13;
                    i18 = 0;
                    i22 = 1;
                }
                str12 = str23;
                str13 = str22;
                str14 = "end";
                while (r4.hasNext()) {
                    str21 = (String) map2.put(str28, (String) map2.get(str28));
                    if (str21 != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    com.google.android.exoplayer2.util.c.i(z3);
                }
                Integer numValueOf4 = Integer.valueOf(i34);
                Float fValueOf3 = Float.valueOf(f7);
                Integer numValueOf5 = Integer.valueOf(i7);
                Integer numValueOf6 = Integer.valueOf(i31);
                f4 = bVar2.q;
                if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if (i29 != 2) {
                        str20 = "skewY";
                    } else {
                        str20 = "skewY";
                    }
                    Object[] objArr8 = {str20, Float.valueOf(f4)};
                    int i44 = com.google.android.exoplayer2.util.x.f19759a;
                    str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr8);
                } else {
                    str17 = str10;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, obj2, fValueOf3, str8, str2, str26, str24, obj, str25, strB2, strH5, numValueOf5, numValueOf6, str17));
                sb3.append("<span class='default_bg'>");
                alignment2 = bVar2.f18993c;
                str18 = bVar.b;
                if (alignment2 != null) {
                    i17 = b1.f19381a[alignment2.ordinal()];
                    if (i17 != 1) {
                        i21 = 2;
                        if (i17 != 2) {
                            str19 = ComposeSessionReplayConstants.CSS.CENTER;
                        } else {
                            str19 = str14;
                        }
                    } else {
                        i21 = 2;
                        str19 = str11;
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str19 + ";'>");
                    sb3.append(str18);
                    sb3.append("</span>");
                } else {
                    i21 = 2;
                    sb3.append(str18);
                }
                sb3.append("</span></div>");
                i28 = i34 + 1;
                f5 = f8;
                str23 = str12;
                str22 = str13;
                i18 = 0;
                i22 = 1;
            } else {
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - this.f19394f) * 100.0f));
            }
            str2 = str;
            i2 = 0;
            f2 = bVar2.f19000j;
            if (f2 != -8388609) {
                str3 = String.format(Locale.US, "%.2f%%", Float.valueOf(f2 * 100.0f));
            } else {
                str3 = "fit-content";
            }
            String str29 = str3;
            alignment = bVar2.b;
            str4 = "end";
            if (alignment == null) {
                i5 = i22;
                obj = ComposeSessionReplayConstants.CSS.CENTER;
                i4 = 2;
            } else {
                i3 = b1.f19381a[alignment.ordinal()];
                if (i3 != i22) {
                    i4 = 2;
                    if (i3 != 2) {
                        obj = ComposeSessionReplayConstants.CSS.CENTER;
                    } else {
                        obj = "end";
                    }
                } else {
                    i4 = 2;
                    obj = "start";
                }
                i5 = 1;
            }
            if (i29 != i5) {
                str5 = "vertical-rl";
            } else if (i29 != i4) {
                str5 = "horizontal-tb";
            } else {
                str5 = "vertical-lr";
            }
            String str210 = str5;
            String strB3 = b(bVar2.o, bVar2.n);
            if (bVar2.f19002l) {
                i6 = bVar2.f19003m;
            } else {
                i6 = this.f19392d.f19397c;
            }
            String strH8 = in.swiggy.android.dish.dishviewmodels.h0.h0(i6);
            str6 = ComposeSessionReplayConstants.CSS.RIGHT;
            str7 = ComposeSessionReplayConstants.CSS.TOP;
            int i310 = i28;
            if (i29 != 1) {
                if (i2 != 0) {
                    str6 = "left";
                }
                str8 = str6;
                obj2 = ComposeSessionReplayConstants.CSS.TOP;
            } else if (i29 != 2) {
                if (i2 != 0) {
                    str7 = "bottom";
                }
                obj2 = "left";
                str8 = str7;
            } else {
                if (i2 == 0) {
                    str6 = "left";
                }
                str8 = str6;
                obj2 = ComposeSessionReplayConstants.CSS.TOP;
            }
            if (i29 != 2) {
                str9 = ComposeSessionReplayConstants.CSS.HEIGHT;
                int i311 = i31;
                i31 = i32;
                i32 = i311;
            } else {
                str9 = ComposeSessionReplayConstants.CSS.HEIGHT;
                int i312 = i31;
                i31 = i32;
                i32 = i312;
            }
            String str211 = str9;
            charSequence = bVar2.f18992a;
            f3 = getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = z.f19483a;
            str10 = "";
            if (charSequence == null) {
                ImmutableMap.k();
                i7 = i32;
                str11 = "start";
                bVar = new androidx.camera.camera2.internal.compat.workaround.b("", 2, false);
            } else {
                i7 = i32;
                str11 = "start";
                if (charSequence instanceof Spanned) {
                    String strA3 = z.a(charSequence);
                    ImmutableMap.k();
                    bVar = new androidx.camera.camera2.internal.compat.workaround.b(strA3, 2, false);
                } else {
                    str10 = "";
                    spanned = (Spanned) charSequence;
                    hashSet = new HashSet();
                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                    i8 = 0;
                    while (i8 < length) {
                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i8].getBackgroundColor()));
                        i8++;
                    }
                    map = new HashMap();
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                        int iIntValue2 = ((Integer) it.next()).intValue();
                        Iterator it5 = it;
                        StringBuilder sb7 = new StringBuilder(14);
                        sb7.append("bg_");
                        sb7.append(iIntValue2);
                        String strP3 = in.swiggy.android.dish.dishviewmodels.h0.p(sb7.toString());
                        String strH9 = in.swiggy.android.dish.dishviewmodels.h0.h0(iIntValue2);
                        int i313 = com.google.android.exoplayer2.util.x.f19759a;
                        Locale locale8 = Locale.US;
                        map.put(strP3, str22 + strH9 + str23);
                        it = it5;
                    }
                    sparseArray = new SparseArray();
                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                    length2 = spans.length;
                    i9 = 0;
                    while (i9 < length2) {
                        Object[] objArr9 = spans;
                        obj3 = objArr9[i9];
                        String str212 = str23;
                        z = obj3 instanceof StrikethroughSpan;
                        String string3 = null;
                        if (z) {
                            z2 = z;
                            strD = "<span style='text-decoration:line-through;'>";
                        } else {
                            z2 = z;
                            if (obj3 instanceof ForegroundColorSpan) {
                                String strH10 = in.swiggy.android.dish.dishviewmodels.h0.h0(((ForegroundColorSpan) obj3).getForegroundColor());
                                int i314 = com.google.android.exoplayer2.util.x.f19759a;
                                Locale locale9 = Locale.US;
                                strD = defpackage.w.D("<span style='color:", strH10, ";'>");
                            } else {
                                str22 = str22;
                                if (obj3 instanceof BackgroundColorSpan) {
                                    int backgroundColor2 = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                    int i315 = com.google.android.exoplayer2.util.x.f19759a;
                                    Locale locale10 = Locale.US;
                                    i12 = length2;
                                    strD = androidx.camera.camera2.internal.l.j(backgroundColor2, "<span class='bg_", "'>");
                                } else {
                                    i12 = length2;
                                    if (obj3 instanceof com.google.android.exoplayer2.text.span.a) {
                                        strD = "<span style='text-combine-upright:all;'>";
                                    } else if (obj3 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                        if (absoluteSizeSpan.getDip()) {
                                            size = absoluteSizeSpan.getSize();
                                        } else {
                                            size = absoluteSizeSpan.getSize() / f3;
                                        }
                                        Object[] objArr10 = {Float.valueOf(size)};
                                        int i316 = com.google.android.exoplayer2.util.x.f19759a;
                                        strD = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr10);
                                    } else if (obj3 instanceof RelativeSizeSpan) {
                                        Object[] objArr11 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                        int i45 = com.google.android.exoplayer2.util.x.f19759a;
                                        strD = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11);
                                    } else if (obj3 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj3).getFamily();
                                        if (family != null) {
                                            int i46 = com.google.android.exoplayer2.util.x.f19759a;
                                            Locale locale11 = Locale.US;
                                            strD = defpackage.w.D("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strD = null;
                                        }
                                    } else if (obj3 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj3).getStyle();
                                        if (style != 1) {
                                            strD = "<b>";
                                        } else if (style != 2) {
                                            strD = "<i>";
                                        } else if (style != 3) {
                                            strD = null;
                                        } else {
                                            strD = "<b><i>";
                                        }
                                    } else if (obj3 instanceof com.google.android.exoplayer2.text.span.c) {
                                        i16 = ((com.google.android.exoplayer2.text.span.c) obj3).b;
                                        if (i16 != -1) {
                                            strD = "<ruby style='ruby-position:unset;'>";
                                        } else if (i16 != 1) {
                                            strD = "<ruby style='ruby-position:over;'>";
                                        } else if (i16 != 2) {
                                            strD = null;
                                        } else {
                                            strD = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj3 instanceof UnderlineSpan) {
                                        strD = "<u>";
                                    } else if (obj3 instanceof com.google.android.exoplayer2.text.span.d) {
                                        dVar = (com.google.android.exoplayer2.text.span.d) obj3;
                                        i13 = dVar.f19123a;
                                        i14 = dVar.b;
                                        sb2 = new StringBuilder();
                                        if (i14 != 1) {
                                            i15 = 2;
                                            if (i14 == 2) {
                                                sb2.append("open ");
                                            }
                                        } else {
                                            i15 = 2;
                                            sb2.append("filled ");
                                        }
                                        if (i13 != 0) {
                                            sb2.append("none");
                                        } else if (i13 != 1) {
                                            sb2.append("circle");
                                        } else if (i13 != i15) {
                                            sb2.append("dot");
                                        } else if (i13 != 3) {
                                            sb2.append("unset");
                                        } else {
                                            sb2.append("sesame");
                                        }
                                        String string4 = sb2.toString();
                                        if (dVar.f19124c != 2) {
                                            str15 = "over right";
                                        } else {
                                            str15 = "under left";
                                        }
                                        Object[] objArr12 = {string4, str15};
                                        int i47 = com.google.android.exoplayer2.util.x.f19759a;
                                        strD = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr12);
                                    } else {
                                        strD = null;
                                    }
                                }
                            }
                            if (z2) {
                            }
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strD != null) {
                                str16.getClass();
                                x xVar3 = new x(spanStart, spanEnd, strD, str16);
                                yVar = (y) sparseArray.get(spanStart);
                                if (yVar == null) {
                                    yVar = new y();
                                    sparseArray.put(spanStart, yVar);
                                }
                                yVar.f19482a.add(xVar3);
                                yVar2 = (y) sparseArray.get(spanEnd);
                                if (yVar2 == null) {
                                    yVar2 = new y();
                                    sparseArray.put(spanEnd, yVar2);
                                }
                                yVar2.b.add(xVar3);
                            }
                            i9++;
                            spans = objArr9;
                            str23 = str212;
                            str22 = str22;
                            length2 = i12;
                            str4 = str4;
                        }
                        i12 = length2;
                        if (z2) {
                        }
                        spanStart = spanned.getSpanStart(obj3);
                        spanEnd = spanned.getSpanEnd(obj3);
                        if (strD != null) {
                            str16.getClass();
                            x xVar4 = new x(spanStart, spanEnd, strD, str16);
                            yVar = (y) sparseArray.get(spanStart);
                            if (yVar == null) {
                                yVar = new y();
                                sparseArray.put(spanStart, yVar);
                            }
                            yVar.f19482a.add(xVar4);
                            yVar2 = (y) sparseArray.get(spanEnd);
                            if (yVar2 == null) {
                                yVar2 = new y();
                                sparseArray.put(spanEnd, yVar2);
                            }
                            yVar2.b.add(xVar4);
                        }
                        i9++;
                        spans = objArr9;
                        str23 = str212;
                        str22 = str22;
                        length2 = i12;
                        str4 = str4;
                    }
                    str12 = str23;
                    str13 = str22;
                    str14 = str4;
                    sb = new StringBuilder(spanned.length());
                    i10 = 0;
                    i11 = 0;
                    while (i10 < sparseArray.size()) {
                        int iKeyAt2 = sparseArray.keyAt(i10);
                        sb.append(z.a(spanned.subSequence(i11, iKeyAt2)));
                        y yVar4 = (y) sparseArray.get(iKeyAt2);
                        ArrayList arrayList3 = yVar4.b;
                        ArrayList arrayList4 = yVar4.f19482a;
                        SparseArray sparseArray3 = sparseArray;
                        Collections.sort(arrayList3, x.f19478f);
                        it2 = yVar4.b.iterator();
                        while (it2.hasNext()) {
                            sb.append(((x) it2.next()).f19481d);
                        }
                        Collections.sort(arrayList4, x.f19477e);
                        it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            sb.append(((x) it3.next()).f19480c);
                        }
                        i10++;
                        i11 = iKeyAt2;
                        sparseArray = sparseArray3;
                    }
                    sb.append(z.a(spanned.subSequence(i11, spanned.length())));
                    bVar = new androidx.camera.camera2.internal.compat.workaround.b(sb.toString(), 2, false);
                }
                while (r4.hasNext()) {
                    str21 = (String) map2.put(str28, (String) map2.get(str28));
                    if (str21 != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    com.google.android.exoplayer2.util.c.i(z3);
                }
                Integer numValueOf7 = Integer.valueOf(i310);
                Float fValueOf4 = Float.valueOf(f7);
                Integer numValueOf8 = Integer.valueOf(i7);
                Integer numValueOf9 = Integer.valueOf(i31);
                f4 = bVar2.q;
                if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    if (i29 != 2) {
                        str20 = "skewY";
                    } else {
                        str20 = "skewY";
                    }
                    Object[] objArr13 = {str20, Float.valueOf(f4)};
                    int i48 = com.google.android.exoplayer2.util.x.f19759a;
                    str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr13);
                } else {
                    str17 = str10;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, obj2, fValueOf4, str8, str2, str211, str29, obj, str210, strB3, strH8, numValueOf8, numValueOf9, str17));
                sb3.append("<span class='default_bg'>");
                alignment2 = bVar2.f18993c;
                str18 = bVar.b;
                if (alignment2 != null) {
                    i17 = b1.f19381a[alignment2.ordinal()];
                    if (i17 != 1) {
                        i21 = 2;
                        if (i17 != 2) {
                            str19 = ComposeSessionReplayConstants.CSS.CENTER;
                        } else {
                            str19 = str14;
                        }
                    } else {
                        i21 = 2;
                        str19 = str11;
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str19 + ";'>");
                    sb3.append(str18);
                    sb3.append("</span>");
                } else {
                    i21 = 2;
                    sb3.append(str18);
                }
                sb3.append("</span></div>");
                i28 = i310 + 1;
                f5 = f8;
                str23 = str12;
                str22 = str13;
                i18 = 0;
                i22 = 1;
            }
            str12 = str23;
            str13 = str22;
            str14 = "end";
            while (r4.hasNext()) {
                str21 = (String) map2.put(str28, (String) map2.get(str28));
                if (str21 != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                com.google.android.exoplayer2.util.c.i(z3);
            }
            Integer numValueOf10 = Integer.valueOf(i310);
            Float fValueOf5 = Float.valueOf(f7);
            Integer numValueOf11 = Integer.valueOf(i7);
            Integer numValueOf12 = Integer.valueOf(i31);
            f4 = bVar2.q;
            if (f4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (i29 != 2) {
                    str20 = "skewY";
                } else {
                    str20 = "skewY";
                }
                Object[] objArr14 = {str20, Float.valueOf(f4)};
                int i49 = com.google.android.exoplayer2.util.x.f19759a;
                str17 = String.format(Locale.US, "%s(%.2fdeg)", objArr14);
            } else {
                str17 = str10;
            }
            sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, obj2, fValueOf5, str8, str2, str211, str29, obj, str210, strB3, strH8, numValueOf11, numValueOf12, str17));
            sb3.append("<span class='default_bg'>");
            alignment2 = bVar2.f18993c;
            str18 = bVar.b;
            if (alignment2 != null) {
                i17 = b1.f19381a[alignment2.ordinal()];
                if (i17 != 1) {
                    i21 = 2;
                    if (i17 != 2) {
                        str19 = ComposeSessionReplayConstants.CSS.CENTER;
                    } else {
                        str19 = str14;
                    }
                } else {
                    i21 = 2;
                    str19 = str11;
                }
                sb3.append("<span style='display:inline-block; text-align:" + str19 + ";'>");
                sb3.append(str18);
                sb3.append("</span>");
            } else {
                i21 = 2;
                sb3.append(str18);
            }
            sb3.append("</span></div>");
            i28 = i310 + 1;
            f5 = f8;
            str23 = str12;
            str22 = str13;
            i18 = 0;
            i22 = 1;
        }
        sb3.append("</div></body></html>");
        StringBuilder sb8 = new StringBuilder("<html><head><style>");
        for (String str30 : map2.keySet()) {
            sb8.append(str30);
            sb8.append("{");
            sb8.append((String) map2.get(str30));
            sb8.append("}");
        }
        sb8.append("</style></head>");
        sb3.insert(0, sb8.toString());
        this.b.loadData(Base64.encodeToString(sb3.toString().getBytes(com.google.common.base.i.f22913c), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (!z || this.f19391c.isEmpty()) {
            return;
        }
        c();
    }
}
