package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.x;
import com.google.common.base.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.google.android.exoplayer2.text.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.bumptech.glide.util.a f19230m = new com.bumptech.glide.util.a();
    public final a n = new a();

    /* JADX WARN: Code duplicated, block: B:121:0x0228  */
    /* JADX WARN: Code duplicated, block: B:130:0x0249  */
    /* JADX WARN: Code duplicated, block: B:131:0x0254  */
    /* JADX WARN: Code duplicated, block: B:133:0x025d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0267  */
    /* JADX WARN: Code duplicated, block: B:136:0x026f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0277  */
    /* JADX WARN: Code duplicated, block: B:139:0x027b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0283  */
    /* JADX WARN: Code duplicated, block: B:142:0x028a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0292  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:152:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:157:0x02be  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02de  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:167:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:173:0x0300  */
    /* JADX WARN: Code duplicated, block: B:175:0x0310  */
    /* JADX WARN: Code duplicated, block: B:176:0x0333  */
    /* JADX WARN: Code duplicated, block: B:179:0x0344  */
    /* JADX WARN: Code duplicated, block: B:182:0x034d  */
    /* JADX WARN: Code duplicated, block: B:183:0x034f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0358  */
    /* JADX WARN: Code duplicated, block: B:187:0x035a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0363  */
    /* JADX WARN: Code duplicated, block: B:194:0x036b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0370  */
    /* JADX WARN: Code duplicated, block: B:196:0x0375  */
    /* JADX WARN: Code duplicated, block: B:198:0x0388  */
    /* JADX WARN: Code duplicated, block: B:220:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:239:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r22v5, types: [com.google.android.exoplayer2.text.f] */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.google.android.exoplayer2.text.e
    public final com.google.android.exoplayer2.text.f e(int i2, boolean z, byte[] bArr) throws SubtitleDecoderException {
        c cVarD;
        ?? Trim;
        ?? r8;
        ?? Substring;
        ?? r22;
        int i3;
        ?? string;
        int i4;
        Matcher matcher;
        String strGroup;
        byte b;
        boolean z2;
        i iVar = this;
        com.bumptech.glide.util.a aVar = iVar.f19230m;
        aVar.y(i2, bArr);
        ArrayList arrayList = new ArrayList();
        try {
            j.c(aVar);
            while (!TextUtils.isEmpty(aVar.e())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z3 = false;
                int i5 = -1;
                int i6 = 0;
                byte b2 = -1;
                while (true) {
                    int i7 = 1;
                    if (b2 == -1) {
                        i6 = aVar.b;
                        String strE = aVar.e();
                        if (strE == null) {
                            b2 = 0;
                        } else if ("STYLE".equals(strE)) {
                            b2 = 2;
                        } else {
                            b2 = strE.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        aVar.A(i6);
                        if (b2 == 0) {
                            return new io.ktor.client.plugins.api.c(arrayList2);
                        }
                        if (b2 == 1) {
                            while (!TextUtils.isEmpty(aVar.e())) {
                            }
                        } else {
                            ?? r7 = 0;
                            if (b2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    throw new SubtitleDecoderException("A style block was found after the first cue.");
                                }
                                aVar.e();
                                a aVar2 = iVar.n;
                                com.bumptech.glide.util.a aVar3 = aVar2.f19196a;
                                StringBuilder sb = aVar2.b;
                                sb.setLength(0);
                                int i8 = aVar.b;
                                while (!TextUtils.isEmpty(aVar.e())) {
                                }
                                aVar3.y(aVar.b, aVar.f15602a);
                                aVar3.A(i8);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    a.c(aVar3);
                                    if (aVar3.a() >= 5 && "::cue".equals(aVar3.o(5, com.google.common.base.i.f22913c))) {
                                        int i9 = aVar3.b;
                                        String strB = a.b(aVar3, sb);
                                        if (strB == null) {
                                            r8 = r7;
                                        } else if ("{".equals(strB)) {
                                            aVar3.A(i9);
                                            r8 = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i10 = aVar3.b;
                                                int i11 = aVar3.f15603c;
                                                int i12 = z3 ? 1 : 0;
                                                while (i10 < i11 && i12 == 0) {
                                                    int i13 = i10 + 1;
                                                    i12 = ((char) aVar3.f15602a[i10]) == ')' ? i7 : z3 ? 1 : 0;
                                                    i10 = i13;
                                                }
                                                Trim = aVar3.o((i10 - 1) - aVar3.b, com.google.common.base.i.f22913c).trim();
                                            } else {
                                                Trim = r7;
                                            }
                                            r8 = Trim;
                                            if (!")".equals(a.b(aVar3, sb))) {
                                                r8 = r7;
                                            }
                                        }
                                    } else {
                                        r8 = r7;
                                    }
                                    if (r8 != 0 && "{".equals(a.b(aVar3, sb))) {
                                        b bVar = new b();
                                        bVar.f19197a = "";
                                        bVar.b = "";
                                        bVar.f19198c = Collections.EMPTY_SET;
                                        bVar.f19199d = "";
                                        bVar.f19200e = r7;
                                        bVar.f19202g = z3;
                                        bVar.f19204i = z3;
                                        bVar.f19205j = i5;
                                        bVar.f19206k = i5;
                                        bVar.f19207l = i5;
                                        bVar.f19208m = i5;
                                        bVar.n = i5;
                                        bVar.p = i5;
                                        bVar.q = z3;
                                        if ("".equals(r8)) {
                                            r22 = r7;
                                        } else {
                                            int iIndexOf = r8.indexOf(91);
                                            if (iIndexOf != i5) {
                                                Matcher matcher2 = a.f19194c.matcher(r8.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i7);
                                                    strGroup2.getClass();
                                                    bVar.f19199d = strGroup2;
                                                }
                                                Substring = r8.substring(z3 ? 1 : 0, iIndexOf);
                                            } else {
                                                Substring = r8;
                                            }
                                            int i14 = x.f19759a;
                                            String[] strArrSplit = Substring.split("\\.", i5);
                                            String str = strArrSplit[z3 ? 1 : 0];
                                            int iIndexOf2 = str.indexOf(35);
                                            if (iIndexOf2 != i5) {
                                                bVar.b = str.substring(z3 ? 1 : 0, iIndexOf2);
                                                bVar.f19197a = str.substring(iIndexOf2 + 1);
                                            } else {
                                                bVar.b = str;
                                            }
                                            int length = strArrSplit.length;
                                            r22 = r7;
                                            if (length > i7) {
                                                int length2 = strArrSplit.length;
                                                com.google.android.exoplayer2.util.c.e(length2 <= strArrSplit.length ? i7 : z3 ? 1 : 0);
                                                bVar.f19198c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i7, length2)));
                                                r22 = r7;
                                            }
                                        }
                                        ?? r9 = r22;
                                        ?? r10 = z3 ? 1 : 0;
                                        while (r10 == 0) {
                                            int i15 = aVar3.b;
                                            String strB2 = a.b(aVar3, sb);
                                            ?? r14 = (strB2 == null || "}".equals(strB2)) ? i7 : z3;
                                            if (r14 == 0) {
                                                aVar3.A(i15);
                                                a.c(aVar3);
                                                String strA = a.a(aVar3, sb);
                                                if (!"".equals(strA) && ":".equals(a.b(aVar3, sb))) {
                                                    a.c(aVar3);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z4 = false;
                                                    while (true) {
                                                        if (z4) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i16 = aVar3.b;
                                                            boolean z5 = z4;
                                                            String strB3 = a.b(aVar3, sb);
                                                            if (strB3 == null) {
                                                                string = r22;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                aVar3.A(i16);
                                                                z4 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                                z4 = z5;
                                                            }
                                                        }
                                                    }
                                                    if (string == 0 || "".equals(string)) {
                                                        i3 = 1;
                                                    } else {
                                                        int i17 = aVar3.b;
                                                        String strB4 = a.b(aVar3, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                bVar.f19201f = com.google.android.exoplayer2.util.d.a(string, true);
                                                                bVar.f19202g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if (ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR.equals(strA)) {
                                                                    bVar.f19203h = com.google.android.exoplayer2.util.d.a(string, true);
                                                                    bVar.f19204i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string)) {
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = true;
                                                                        }
                                                                        bVar.q = z2;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i4 = 1;
                                                                            bVar.f19206k = 1;
                                                                        }
                                                                    } else if (ComposeSessionReplayConstants.CSS.FONT_FAMILY.equals(strA)) {
                                                                        bVar.f19200e = n.f(string);
                                                                    } else if (ComposeSessionReplayConstants.CSS.FONT_WEIGHT.equals(strA)) {
                                                                        i4 = 1;
                                                                        if (ComposeSessionReplayConstants.CSS.FONT_STYLE.equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                bVar.f19208m = 1;
                                                                            }
                                                                        } else if (ComposeSessionReplayConstants.CSS.FONT_SIZE.equals(strA)) {
                                                                            matcher = a.f19195d.matcher(n.f(string));
                                                                            if (matcher.matches()) {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                bVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                bVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                bVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                kotlinx.io.a.z();
                                                                                                return r22;
                                                                                        }
                                                                                        String strGroup3 = matcher.group(i3);
                                                                                        strGroup3.getClass();
                                                                                        bVar.o = Float.parseFloat(strGroup3);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                bVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                bVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                bVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                kotlinx.io.a.z();
                                                                                                return r22;
                                                                                        }
                                                                                        String strGroup4 = matcher.group(i3);
                                                                                        strGroup4.getClass();
                                                                                        bVar.o = Float.parseFloat(strGroup4);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals(ComposeSessionReplayConstants.CSS.PX_UNIT)) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                bVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                bVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                bVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                kotlinx.io.a.z();
                                                                                                return r22;
                                                                                        }
                                                                                        String strGroup5 = matcher.group(i3);
                                                                                        strGroup5.getClass();
                                                                                        bVar.o = Float.parseFloat(strGroup5);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        bVar.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        bVar.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        bVar.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        kotlinx.io.a.z();
                                                                                        return r22;
                                                                                }
                                                                                String strGroup6 = matcher.group(i3);
                                                                                strGroup6.getClass();
                                                                                bVar.o = Float.parseFloat(strGroup6);
                                                                            } else {
                                                                                ?? sb3 = new StringBuilder(string.length() + 22);
                                                                                sb3.append("Invalid font-size: '");
                                                                                sb3.append(string);
                                                                                sb3.append("'.");
                                                                                LogInstrumentation.w("WebvttCssParser", sb3.toString());
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i4 = 1;
                                                                        bVar.f19207l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    bVar.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    bVar.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else if ("}".equals(strB4)) {
                                                            aVar3.A(i17);
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                bVar.f19201f = com.google.android.exoplayer2.util.d.a(string, true);
                                                                bVar.f19202g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if (ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR.equals(strA)) {
                                                                    bVar.f19203h = com.google.android.exoplayer2.util.d.a(string, true);
                                                                    bVar.f19204i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string) || string.startsWith("digits")) {
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                        bVar.q = z2;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i4 = 1;
                                                                            bVar.f19206k = 1;
                                                                        }
                                                                    } else if (ComposeSessionReplayConstants.CSS.FONT_FAMILY.equals(strA)) {
                                                                        bVar.f19200e = n.f(string);
                                                                    } else if (ComposeSessionReplayConstants.CSS.FONT_WEIGHT.equals(strA)) {
                                                                        i4 = 1;
                                                                        if (ComposeSessionReplayConstants.CSS.FONT_STYLE.equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                bVar.f19208m = 1;
                                                                            }
                                                                        } else if (ComposeSessionReplayConstants.CSS.FONT_SIZE.equals(strA)) {
                                                                            matcher = a.f19195d.matcher(n.f(string));
                                                                            if (matcher.matches()) {
                                                                                ?? sb4 = new StringBuilder(string.length() + 22);
                                                                                sb4.append("Invalid font-size: '");
                                                                                sb4.append(string);
                                                                                sb4.append("'.");
                                                                                LogInstrumentation.w("WebvttCssParser", sb4.toString());
                                                                            } else {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                bVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                bVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                bVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                kotlinx.io.a.z();
                                                                                                return r22;
                                                                                        }
                                                                                        String strGroup7 = matcher.group(i3);
                                                                                        strGroup7.getClass();
                                                                                        bVar.o = Float.parseFloat(strGroup7);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                bVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                bVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                bVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                kotlinx.io.a.z();
                                                                                                return r22;
                                                                                        }
                                                                                        String strGroup8 = matcher.group(i3);
                                                                                        strGroup8.getClass();
                                                                                        bVar.o = Float.parseFloat(strGroup8);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals(ComposeSessionReplayConstants.CSS.PX_UNIT)) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                bVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                bVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                bVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                kotlinx.io.a.z();
                                                                                                return r22;
                                                                                        }
                                                                                        String strGroup9 = matcher.group(i3);
                                                                                        strGroup9.getClass();
                                                                                        bVar.o = Float.parseFloat(strGroup9);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        bVar.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        bVar.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        bVar.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        kotlinx.io.a.z();
                                                                                        return r22;
                                                                                }
                                                                                String strGroup10 = matcher.group(i3);
                                                                                strGroup10.getClass();
                                                                                bVar.o = Float.parseFloat(strGroup10);
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i4 = 1;
                                                                        bVar.f19207l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    bVar.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    bVar.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else {
                                                            i3 = 1;
                                                        }
                                                    }
                                                } else {
                                                    i3 = i7;
                                                }
                                            } else {
                                                i3 = i7;
                                            }
                                            i7 = i3;
                                            r10 = r14;
                                            z3 = false;
                                            r9 = strB2;
                                        }
                                        int i18 = i7;
                                        if ("}".equals(r9)) {
                                            arrayList3.add(bVar);
                                        }
                                        r7 = r22;
                                        i7 = i18;
                                        z3 = false;
                                        i5 = -1;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b2 == 3) {
                                Pattern pattern = h.f19227a;
                                String strE2 = aVar.e();
                                if (strE2 == null) {
                                    cVarD = null;
                                } else {
                                    Pattern pattern2 = h.f19227a;
                                    Matcher matcher3 = pattern2.matcher(strE2);
                                    if (matcher3.matches()) {
                                        cVarD = h.d(null, matcher3, aVar, arrayList);
                                    } else {
                                        String strE3 = aVar.e();
                                        if (strE3 == null) {
                                            cVarD = null;
                                        } else {
                                            Matcher matcher4 = pattern2.matcher(strE3);
                                            if (matcher4.matches()) {
                                                cVarD = h.d(strE2.trim(), matcher4, aVar, arrayList);
                                            } else {
                                                cVarD = null;
                                            }
                                        }
                                    }
                                }
                                if (cVarD != null) {
                                    arrayList2.add(cVarD);
                                }
                            }
                            iVar = this;
                        }
                    }
                }
            }
        } catch (ParserException e2) {
            throw new SubtitleDecoderException(e2);
        }
    }
}
