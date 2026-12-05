package com.google.android.exoplayer2.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.text.f;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {
    public static final Pattern o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    public static final Pattern p = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final StringBuilder f19148m = new StringBuilder();
    public final ArrayList n = new ArrayList();

    public static long h(Matcher matcher, int i2) {
        String strGroup = matcher.group(i2 + 1);
        long j2 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i2 + 2);
        strGroup2.getClass();
        long j3 = (Long.parseLong(strGroup2) * 60000) + j2;
        String strGroup3 = matcher.group(i2 + 3);
        strGroup3.getClass();
        long j4 = (Long.parseLong(strGroup3) * 1000) + j3;
        String strGroup4 = matcher.group(i2 + 4);
        if (strGroup4 != null) {
            j4 += Long.parseLong(strGroup4);
        }
        return j4 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:62:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0187  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ae  */
    @Override // com.google.android.exoplayer2.text.e
    public final f e(int i2, boolean z, byte[] bArr) {
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        float f3;
        b bVar;
        this = this;
        ArrayList arrayList = new ArrayList();
        long[] jArrCopyOf = new long[32];
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(bArr, i2);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            String strE = aVar.e();
            if (strE != null) {
                if (strE.length() != 0) {
                    try {
                        Integer.parseInt(strE);
                        String strE2 = aVar.e();
                        if (strE2 == null) {
                            LogInstrumentation.w("SubripDecoder", "Unexpected end");
                        } else {
                            Matcher matcher = o.matcher(strE2);
                            if (matcher.matches()) {
                                long jH = h(matcher, 1);
                                if (i8 == jArrCopyOf.length) {
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i8 * 2);
                                }
                                int i9 = i8 + 1;
                                jArrCopyOf[i8] = jH;
                                long jH2 = h(matcher, 6);
                                if (i9 == jArrCopyOf.length) {
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9 * 2);
                                }
                                i8 += 2;
                                jArrCopyOf[i9] = jH2;
                                StringBuilder sb = this.f19148m;
                                sb.setLength(i7);
                                ArrayList arrayList2 = this.n;
                                arrayList2.clear();
                                String strE3 = aVar.e();
                                while (!TextUtils.isEmpty(strE3)) {
                                    if (sb.length() > 0) {
                                        sb.append("<br>");
                                    }
                                    String strTrim = strE3.trim();
                                    StringBuilder sb2 = new StringBuilder(strTrim);
                                    Matcher matcher2 = p.matcher(strTrim);
                                    int i10 = i7;
                                    while (matcher2.find()) {
                                        String strGroup = matcher2.group();
                                        arrayList2.add(strGroup);
                                        int iStart = matcher2.start() - i10;
                                        int length = strGroup.length();
                                        sb2.replace(iStart, iStart + length, "");
                                        i10 += length;
                                    }
                                    sb.append(sb2.toString());
                                    strE3 = aVar.e();
                                    i7 = 0;
                                }
                                Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                                int i11 = 0;
                                while (true) {
                                    if (i11 < arrayList2.size()) {
                                        str = (String) arrayList2.get(i11);
                                        if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                            i11++;
                                        }
                                    } else {
                                        str = null;
                                    }
                                }
                                if (str == null) {
                                    bVar = new b(spannedFromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                } else {
                                    switch (str.hashCode()) {
                                        case -685620710:
                                            if (!str.equals("{\\an1}")) {
                                                i3 = 1;
                                            } else {
                                                i3 = 0;
                                            }
                                            break;
                                        case -685620679:
                                            str.equals("{\\an2}");
                                            i3 = 1;
                                            break;
                                        case -685620648:
                                            if (!str.equals("{\\an3}")) {
                                                i3 = 1;
                                            } else {
                                                i3 = 2;
                                            }
                                            break;
                                        case -685620617:
                                            if (!str.equals("{\\an4}")) {
                                                i3 = 1;
                                            } else {
                                                i3 = 0;
                                            }
                                            break;
                                        case -685620586:
                                            str.equals("{\\an5}");
                                            i3 = 1;
                                            break;
                                        case -685620555:
                                            if (!str.equals("{\\an6}")) {
                                                i3 = 1;
                                            } else {
                                                i3 = 2;
                                            }
                                            break;
                                        case -685620524:
                                            if (!str.equals("{\\an7}")) {
                                                i3 = 1;
                                            } else {
                                                i3 = 0;
                                            }
                                            break;
                                        case -685620493:
                                            str.equals("{\\an8}");
                                            i3 = 1;
                                            break;
                                        case -685620462:
                                            if (!str.equals("{\\an9}")) {
                                                i3 = 1;
                                            } else {
                                                i3 = 2;
                                            }
                                            break;
                                        default:
                                            i3 = 1;
                                            break;
                                    }
                                    switch (str.hashCode()) {
                                        case -685620710:
                                            if (!str.equals("{\\an1}")) {
                                                i4 = 1;
                                            } else {
                                                i4 = 2;
                                            }
                                            break;
                                        case -685620679:
                                            if (!str.equals("{\\an2}")) {
                                                i4 = 1;
                                            } else {
                                                i4 = 2;
                                            }
                                            break;
                                        case -685620648:
                                            if (!str.equals("{\\an3}")) {
                                                i4 = 1;
                                            } else {
                                                i4 = 2;
                                            }
                                            break;
                                        case -685620617:
                                            str.equals("{\\an4}");
                                            i4 = 1;
                                            break;
                                        case -685620586:
                                            str.equals("{\\an5}");
                                            i4 = 1;
                                            break;
                                        case -685620555:
                                            str.equals("{\\an6}");
                                            i4 = 1;
                                            break;
                                        case -685620524:
                                            if (!str.equals("{\\an7}")) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            break;
                                        case -685620493:
                                            if (!str.equals("{\\an8}")) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            break;
                                        case -685620462:
                                            if (!str.equals("{\\an9}")) {
                                                i4 = 1;
                                            } else {
                                                i4 = 0;
                                            }
                                            break;
                                        default:
                                            i4 = 1;
                                            break;
                                    }
                                    if (i3 != 0) {
                                        i5 = 1;
                                        if (i3 != 1) {
                                            i6 = 2;
                                            if (i3 != 2) {
                                                kotlinx.io.a.w();
                                                return null;
                                            }
                                            f2 = 0.92f;
                                        } else {
                                            i6 = 2;
                                            f2 = 0.5f;
                                        }
                                    } else {
                                        i5 = 1;
                                        i6 = 2;
                                        f2 = 0.08f;
                                    }
                                    if (i4 == 0) {
                                        f3 = 0.08f;
                                    } else if (i4 == i5) {
                                        f3 = 0.5f;
                                    } else {
                                        if (i4 != i6) {
                                            kotlinx.io.a.w();
                                            return null;
                                        }
                                        f3 = 0.92f;
                                    }
                                    bVar = new b(spannedFromHtml, null, null, null, f3, 0, i4, f2, i3, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                }
                                arrayList.add(bVar);
                                arrayList.add(b.r);
                                jArrCopyOf = jArrCopyOf;
                            } else {
                                LogInstrumentation.w("SubripDecoder", strE2.length() != 0 ? "Skipping invalid timing: ".concat(strE2) : new String("Skipping invalid timing: "));
                            }
                            i7 = 0;
                        }
                    } catch (NumberFormatException unused) {
                        LogInstrumentation.w("SubripDecoder", strE.length() != 0 ? "Skipping invalid index: ".concat(strE) : new String("Skipping invalid index: "));
                    }
                }
            }
        }
        return new in.swiggy.android.web.intentChooser.b(8, (b[]) arrayList.toArray(new b[i7]), Arrays.copyOf(jArrCopyOf, i8));
    }
}
