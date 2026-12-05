package com.google.android.exoplayer2.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.util.x;
import com.google.common.base.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.google.android.exoplayer2.text.e {
    public static final Pattern r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f19125m;
    public final b n;
    public LinkedHashMap o;
    public float p = -3.4028235E38f;
    public float q = -3.4028235E38f;

    public a(List list) {
        if (list == null || list.isEmpty()) {
            this.f19125m = false;
            this.n = null;
            return;
        }
        this.f19125m = true;
        String strM = x.m((byte[]) list.get(0));
        com.google.android.exoplayer2.util.c.e(strM.startsWith("Format:"));
        b bVarA = b.a(strM);
        bVarA.getClass();
        this.n = bVarA;
        i(new com.bumptech.glide.util.a((byte[]) list.get(1)));
    }

    public static int h(long j2, ArrayList arrayList, ArrayList arrayList2) {
        int i2;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i2 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j2) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j2) {
                i2 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i2, Long.valueOf(j2));
        arrayList2.add(i2, i2 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i2 - 1)));
        return i2;
    }

    public static long j(String str) {
        Matcher matcher = r.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i2 = x.f19759a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * Constants.Network.MAX_PAYLOAD_SIZE) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // com.google.android.exoplayer2.text.e
    public final f e(int i2, boolean z, byte[] bArr) {
        com.bumptech.glide.util.a aVar;
        int i3;
        float f2;
        int i4;
        Layout.Alignment alignment;
        int i5;
        int i6;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        float f7;
        int i8;
        int i9;
        int iA;
        int i10;
        a aVar2 = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        com.bumptech.glide.util.a aVar3 = new com.bumptech.glide.util.a(bArr, i2);
        boolean z2 = aVar2.f19125m;
        if (!z2) {
            aVar2.i(aVar3);
        }
        b bVarA = z2 ? aVar2.n : null;
        while (true) {
            String strE = aVar3.e();
            if (strE == null) {
                return new in.swiggy.android.web.intentChooser.a(8, arrayList, arrayList2);
            }
            if (strE.startsWith("Format:")) {
                bVarA = b.a(strE);
            } else {
                if (strE.startsWith("Dialogue:")) {
                    if (bVarA == null) {
                        LogInstrumentation.w("SsaDecoder", strE.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strE) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        int i11 = bVarA.f19129e;
                        com.google.android.exoplayer2.util.c.e(strE.startsWith("Dialogue:"));
                        String[] strArrSplit = strE.substring(9).split(",", i11);
                        if (strArrSplit.length != i11) {
                            LogInstrumentation.w("SsaDecoder", strE.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(strE) : new String("Skipping dialogue line with fewer columns than format: "));
                        } else {
                            if (j(strArrSplit[bVarA.f19126a]) == -9223372036854775807L) {
                                LogInstrumentation.w("SsaDecoder", strE.length() != 0 ? "Skipping invalid timing: ".concat(strE) : new String("Skipping invalid timing: "));
                            } else {
                                long j2 = j(strArrSplit[bVarA.b]);
                                if (j2 == -9223372036854775807L) {
                                    LogInstrumentation.w("SsaDecoder", strE.length() != 0 ? "Skipping invalid timing: ".concat(strE) : new String("Skipping invalid timing: "));
                                } else {
                                    LinkedHashMap linkedHashMap = aVar2.o;
                                    e eVar = (linkedHashMap == null || (i10 = bVarA.f19127c) == -1) ? null : (e) linkedHashMap.get(strArrSplit[i10].trim());
                                    String str = strArrSplit[bVarA.f19128d];
                                    Matcher matcher = d.f19138a.matcher(str);
                                    int i12 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        com.bumptech.glide.util.a aVar4 = aVar3;
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = d.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher2 = d.f19140d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = e.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i12 = iA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        aVar3 = aVar4;
                                    }
                                    aVar = aVar3;
                                    String strReplace = d.f19138a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f8 = aVar2.p;
                                    float f9 = aVar2.q;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (eVar != null) {
                                        boolean z3 = eVar.f19145f;
                                        Integer num = eVar.f19142c;
                                        if (num != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f10 = eVar.f19143d;
                                        if (f10 == -3.4028235E38f || f9 == -3.4028235E38f) {
                                            f6 = -3.4028235E38f;
                                            i7 = Integer.MIN_VALUE;
                                        } else {
                                            f6 = f10 / f9;
                                            i7 = 1;
                                        }
                                        boolean z4 = eVar.f19144e;
                                        if (z4 && z3) {
                                            f7 = f6;
                                            i8 = i7;
                                            i9 = 33;
                                            i3 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            f7 = f6;
                                            i8 = i7;
                                            i9 = 33;
                                            i3 = 0;
                                            if (z4) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z3 != 0) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (eVar.f19146g) {
                                            spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), i9);
                                        }
                                        if (eVar.f19147h) {
                                            spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), i9);
                                        }
                                        i4 = i8;
                                        f2 = f7;
                                    } else {
                                        bVarA = bVarA;
                                        f8 = f8;
                                        i3 = 0;
                                        f2 = -3.4028235E38f;
                                        i4 = Integer.MIN_VALUE;
                                    }
                                    int i13 = -1;
                                    if (i12 != -1) {
                                        i13 = i12;
                                    } else if (eVar != null) {
                                        i13 = eVar.b;
                                    }
                                    switch (i13) {
                                        case 0:
                                        default:
                                            a1.s(30, i13, "Unknown alignment: ", "SsaDecoder");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    int i14 = Integer.MIN_VALUE;
                                    switch (i13) {
                                        case 0:
                                        default:
                                            a1.s(30, i13, "Unknown alignment: ", "SsaDecoder");
                                        case -1:
                                            i3 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i3 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i3 = 2;
                                            break;
                                    }
                                    switch (i13) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            a1.s(30, i13, "Unknown alignment: ", "SsaDecoder");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i14 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i14 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i14 = 0;
                                            break;
                                    }
                                    if (pointF == null || f9 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                        float f11 = 0.05f;
                                        if (i3 != 0) {
                                            i6 = 1;
                                            if (i3 != 1) {
                                                i5 = 2;
                                                f3 = i3 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i5 = 2;
                                                f3 = 0.5f;
                                            }
                                        } else {
                                            i5 = 2;
                                            i6 = 1;
                                            f3 = 0.05f;
                                        }
                                        if (i14 != 0) {
                                            f11 = i14 != i6 ? i14 != i5 ? -3.4028235E38f : 0.95f : 0.5f;
                                        }
                                        f4 = f11;
                                        f5 = f3;
                                    } else {
                                        f5 = pointF.x / f8;
                                        f4 = pointF.y / f9;
                                    }
                                    com.google.android.exoplayer2.text.b bVar = new com.google.android.exoplayer2.text.b(spannableString, alignment, null, null, f4, 0, i14, f5, i3, i4, f2, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    int iH = h(j2, arrayList2, arrayList);
                                    for (int iH2 = h(r9, arrayList2, arrayList); iH2 < iH; iH2++) {
                                        ((List) arrayList.get(iH2)).add(bVar);
                                    }
                                }
                            }
                        }
                    }
                    aVar = aVar3;
                    bVarA = bVarA;
                } else {
                    aVar = aVar3;
                    bVarA = bVarA;
                }
                aVar2 = this;
                aVar3 = aVar;
                bVarA = bVarA;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0298  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void i(com.bumptech.glide.util.a aVar) {
        int i2;
        float f2;
        e eVar;
        float f3;
        while (true) {
            String strE = aVar.e();
            if (strE == null) {
                return;
            }
            int i3 = 2;
            int i4 = 0;
            char c2 = '[';
            if ("[Script Info]".equalsIgnoreCase(strE)) {
                while (true) {
                    String strE2 = aVar.e();
                    if (strE2 == null || (aVar.a() != 0 && (aVar.f15602a[aVar.b] & 255) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strE2.split(":");
                    if (strArrSplit.length == 2) {
                        String strF = n.f(strArrSplit[0].trim());
                        strF.getClass();
                        if (strF.equals("playresx")) {
                            this.p = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strF.equals("playresy")) {
                            try {
                                this.q = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strE)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    c cVar = null;
                    while (true) {
                        String strE3 = aVar.e();
                        if (strE3 != null && (aVar.a() == 0 || (aVar.f15602a[aVar.b] & 255) != c2)) {
                            if (strE3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strE3.substring(7), ",");
                                int i5 = -1;
                                int i6 = -1;
                                int i7 = -1;
                                int i8 = -1;
                                int i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                for (int i13 = i4; i13 < strArrSplit2.length; i13++) {
                                    String strF2 = n.f(strArrSplit2[i13].trim());
                                    strF2.getClass();
                                    switch (strF2.hashCode()) {
                                        case -1178781136:
                                            i2 = strF2.equals("italic") ? i4 : -1;
                                            break;
                                        case -1026963764:
                                            i2 = strF2.equals("underline") ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i2 = strF2.equals("strikeout") ? i3 : -1;
                                            break;
                                        case -70925746:
                                            i2 = strF2.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i2 = strF2.equals("bold") ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i2 = strF2.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i2 = strF2.equals("fontsize") ? 6 : -1;
                                            break;
                                        case 1767875043:
                                            i2 = strF2.equals("alignment") ? 7 : -1;
                                            break;
                                        default:
                                            i2 = -1;
                                            break;
                                    }
                                    switch (i2) {
                                        case 0:
                                            i10 = i13;
                                            break;
                                        case 1:
                                            i11 = i13;
                                            break;
                                        case 2:
                                            i12 = i13;
                                            break;
                                        case 3:
                                            i7 = i13;
                                            break;
                                        case 4:
                                            i9 = i13;
                                            break;
                                        case 5:
                                            i5 = i13;
                                            break;
                                        case 6:
                                            i8 = i13;
                                            break;
                                        case 7:
                                            i6 = i13;
                                            break;
                                    }
                                }
                                if (i5 != -1) {
                                    cVar = new c(i5, i6, i7, i8, i9, i10, i11, i12, strArrSplit2.length);
                                }
                            } else {
                                if (strE3.startsWith("Style:")) {
                                    if (cVar == null) {
                                        LogInstrumentation.w("SsaDecoder", strE3.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strE3) : new String("Skipping 'Style:' line before 'Format:' line: "));
                                    } else {
                                        com.google.android.exoplayer2.util.c.e(strE3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strE3.substring(6), ",");
                                        int length = strArrSplit3.length;
                                        int i14 = cVar.f19137i;
                                        if (length != i14) {
                                            int length2 = strArrSplit3.length;
                                            int i15 = x.f19759a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbU = w.u("Skipping malformed 'Style:' line (expected ", " values, found ", i14, length2, "): '");
                                            sbU.append(strE3);
                                            sbU.append("'");
                                            LogInstrumentation.w("SsaStyle", sbU.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[cVar.f19130a].trim();
                                                int i16 = cVar.b;
                                                int iA = i16 != -1 ? e.a(strArrSplit3[i16].trim()) : -1;
                                                int i17 = cVar.f19131c;
                                                Integer numC = i17 != -1 ? e.c(strArrSplit3[i17].trim()) : null;
                                                int i18 = cVar.f19132d;
                                                if (i18 != -1) {
                                                    String strTrim2 = strArrSplit3[i18].trim();
                                                    try {
                                                        f3 = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e2) {
                                                        StringBuilder sb = new StringBuilder(String.valueOf(strTrim2).length() + 29);
                                                        sb.append("Failed to parse font size: '");
                                                        sb.append(strTrim2);
                                                        sb.append("'");
                                                        com.google.android.exoplayer2.util.b.r("SsaStyle", sb.toString(), e2);
                                                        f3 = -3.4028235E38f;
                                                    }
                                                    f2 = f3;
                                                } else {
                                                    f2 = -3.4028235E38f;
                                                }
                                                int i19 = cVar.f19133e;
                                                boolean z = i19 != -1 && e.b(strArrSplit3[i19].trim());
                                                int i20 = cVar.f19134f;
                                                boolean z2 = i20 != -1 && e.b(strArrSplit3[i20].trim());
                                                int i21 = cVar.f19135g;
                                                boolean z3 = i21 != -1 && e.b(strArrSplit3[i21].trim());
                                                int i22 = cVar.f19136h;
                                                eVar = new e(strTrim, iA, numC, f2, z, z2, z3, i22 != -1 && e.b(strArrSplit3[i22].trim()));
                                            } catch (RuntimeException e3) {
                                                StringBuilder sb2 = new StringBuilder(strE3.length() + 36);
                                                sb2.append("Skipping malformed 'Style:' line: '");
                                                sb2.append(strE3);
                                                sb2.append("'");
                                                com.google.android.exoplayer2.util.b.r("SsaStyle", sb2.toString(), e3);
                                                eVar = null;
                                            }
                                            if (eVar != null) {
                                                linkedHashMap.put(eVar.f19141a, eVar);
                                            }
                                        }
                                        eVar = null;
                                        if (eVar != null) {
                                            linkedHashMap.put(eVar.f19141a, eVar);
                                        }
                                    }
                                }
                                i3 = 2;
                                i4 = 0;
                                c2 = '[';
                            }
                        }
                    }
                }
                this.o = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strE)) {
                LogInstrumentation.i("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strE)) {
                return;
            }
        }
    }
}
