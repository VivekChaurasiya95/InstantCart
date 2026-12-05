package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19159a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f19163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f19164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f19167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f19168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f19169l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f19170m;

    public e(String str, String str2, long j2, long j3, g gVar, String[] strArr, String str3, String str4, e eVar) {
        this.f19159a = str;
        this.b = str2;
        this.f19166i = str4;
        this.f19163f = gVar;
        this.f19164g = strArr;
        this.f19160c = str2 != null;
        this.f19161d = j2;
        this.f19162e = j3;
        str3.getClass();
        this.f19165h = str3;
        this.f19167j = eVar;
        this.f19168k = new HashMap();
        this.f19169l = new HashMap();
    }

    public static e a(String str) {
        return new e(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            com.google.android.exoplayer2.text.a aVar = new com.google.android.exoplayer2.text.a();
            aVar.f18980a = new SpannableStringBuilder();
            treeMap.put(str, aVar);
        }
        CharSequence charSequence = ((com.google.android.exoplayer2.text.a) treeMap.get(str)).f18980a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final e b(int i2) {
        ArrayList arrayList = this.f19170m;
        if (arrayList != null) {
            return (e) arrayList.get(i2);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f19170m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z) {
        String str = this.f19159a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z || zEquals || (zEquals2 && this.f19166i != null)) {
            long j2 = this.f19161d;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
            long j3 = this.f19162e;
            if (j3 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j3));
            }
        }
        if (this.f19170m == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f19170m.size(); i2++) {
            ((e) this.f19170m.get(i2)).d(treeSet, z || zEquals);
        }
    }

    public final boolean f(long j2) {
        long j3 = this.f19161d;
        long j4 = this.f19162e;
        if (j3 == -9223372036854775807L && j4 == -9223372036854775807L) {
            return true;
        }
        if (j3 <= j2 && j4 == -9223372036854775807L) {
            return true;
        }
        if (j3 != -9223372036854775807L || j2 >= j4) {
            return j3 <= j2 && j2 < j4;
        }
        return true;
    }

    public final void g(long j2, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f19165h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j2) && "div".equals(this.f19159a) && (str2 = this.f19166i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i2 = 0; i2 < c(); i2++) {
            b(i2).g(j2, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    public final void h(long j2, Map map, HashMap map2, String str, TreeMap treeMap) {
        int i2;
        e eVar;
        g gVarA;
        int i3;
        int i4;
        int i5;
        int i6;
        Map map3 = map;
        if (f(j2)) {
            String str2 = this.f19165h;
            String str3 = "".equals(str2) ? str : str2;
            for (Map.Entry entry : this.f19169l.entrySet()) {
                String str4 = (String) entry.getKey();
                HashMap map4 = this.f19168k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    com.google.android.exoplayer2.text.a aVar = (com.google.android.exoplayer2.text.a) treeMap.get(str4);
                    aVar.getClass();
                    f fVar = (f) map2.get(str3);
                    fVar.getClass();
                    int i7 = fVar.f19179j;
                    g gVarA2 = in.swiggy.android.accounts.utils.b.A(this.f19163f, this.f19164g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.f18980a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.f18980a = spannableStringBuilder;
                    }
                    if (gVarA2 != null) {
                        int i8 = gVarA2.f19186h;
                        int i9 = 1;
                        if (((i8 == -1 && gVarA2.f19187i == -1) ? -1 : (i8 == 1 ? (char) 1 : (char) 0) | (gVarA2.f19187i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i10 = gVarA2.f19186h;
                            if (i10 != -1) {
                                if (i10 == i9) {
                                    i4 = i9;
                                } else {
                                    i4 = 0;
                                }
                                if (gVarA2.f19187i == i9) {
                                    i5 = 2;
                                } else {
                                    i5 = 0;
                                }
                                i6 = i4 | i5;
                            } else if (gVarA2.f19187i == -1) {
                                i6 = -1;
                                i9 = 1;
                            } else {
                                i9 = 1;
                                if (i10 == i9) {
                                    i4 = i9;
                                } else {
                                    i4 = 0;
                                }
                                if (gVarA2.f19187i == i9) {
                                    i5 = 2;
                                } else {
                                    i5 = 0;
                                }
                                i6 = i4 | i5;
                            }
                            StyleSpan styleSpan = new StyleSpan(i6);
                            i2 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i2 = 33;
                        }
                        if (gVarA2.f19184f == i9) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (gVarA2.f19185g == i9) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i2);
                        }
                        if (gVarA2.f19181c) {
                            if (!gVarA2.f19181c) {
                                defpackage.e.f("Font color has not been defined.");
                                return;
                            }
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new ForegroundColorSpan(gVarA2.b), iIntValue, iIntValue2);
                        }
                        if (gVarA2.f19183e) {
                            if (!gVarA2.f19183e) {
                                defpackage.e.f("Background color has not been defined.");
                                return;
                            }
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new BackgroundColorSpan(gVarA2.f19182d), iIntValue, iIntValue2);
                        }
                        if (gVarA2.f19180a != null) {
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new TypefaceSpan(gVarA2.f19180a), iIntValue, iIntValue2);
                        }
                        b bVar = gVarA2.r;
                        if (bVar != null) {
                            int i11 = bVar.f19154a;
                            if (i11 == -1) {
                                i11 = (i7 == 2 || i7 == 1) ? 3 : 1;
                                i3 = 1;
                            } else {
                                i3 = bVar.b;
                            }
                            int i12 = bVar.f19155c;
                            if (i12 == -2) {
                                i12 = 1;
                            }
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new com.google.android.exoplayer2.text.span.d(i11, i3, i12), iIntValue, iIntValue2);
                        }
                        int i13 = gVarA2.f19191m;
                        if (i13 == 2) {
                            e eVar2 = this.f19167j;
                            while (true) {
                                if (eVar2 == null) {
                                    eVar2 = null;
                                    break;
                                }
                                g gVarA3 = in.swiggy.android.accounts.utils.b.A(eVar2.f19163f, eVar2.f19164g, map3);
                                if (gVarA3 != null && gVarA3.f19191m == 1) {
                                    break;
                                } else {
                                    eVar2 = eVar2.f19167j;
                                }
                            }
                            if (eVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(eVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        eVar = null;
                                        break;
                                    }
                                    e eVar3 = (e) arrayDeque.pop();
                                    g gVarA4 = in.swiggy.android.accounts.utils.b.A(eVar3.f19163f, eVar3.f19164g, map3);
                                    if (gVarA4 != null && gVarA4.f19191m == 3) {
                                        eVar = eVar3;
                                        break;
                                    }
                                    for (int iC = eVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(eVar3.b(iC));
                                    }
                                }
                                if (eVar != null) {
                                    if (eVar.c() != 1 || eVar.b(0).b == null) {
                                        LogInstrumentation.i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = eVar.b(0).b;
                                        int i14 = x.f19759a;
                                        g gVarA5 = in.swiggy.android.accounts.utils.b.A(eVar.f19163f, eVar.f19164g, map3);
                                        int i15 = gVarA5 != null ? gVarA5.n : -1;
                                        if (i15 == -1 && (gVarA = in.swiggy.android.accounts.utils.b.A(eVar2.f19163f, eVar2.f19164g, map3)) != null) {
                                            i15 = gVarA.n;
                                        }
                                        spannableStringBuilder.setSpan(new com.google.android.exoplayer2.text.span.c(str5, i15), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                        } else if (i13 == 3 || i13 == 4) {
                            spannableStringBuilder.setSpan(new a(), iIntValue, iIntValue2, 33);
                        }
                        if (gVarA2.q == 1) {
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new com.google.android.exoplayer2.text.span.a(), iIntValue, iIntValue2);
                        }
                        int i16 = gVarA2.f19188j;
                        if (i16 == 1) {
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new AbsoluteSizeSpan((int) gVarA2.f19189k, true), iIntValue, iIntValue2);
                        } else if (i16 == 2) {
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new RelativeSizeSpan(gVarA2.f19189k), iIntValue, iIntValue2);
                        } else if (i16 == 3) {
                            in.swiggy.android.nux.fragments.b.n(spannableStringBuilder, new RelativeSizeSpan(gVarA2.f19189k / 100.0f), iIntValue, iIntValue2);
                        }
                        if ("p".equals(this.f19159a)) {
                            float f2 = gVarA2.s;
                            if (f2 != Float.MAX_VALUE) {
                                aVar.q = (f2 * (-90.0f)) / 100.0f;
                            }
                            Layout.Alignment alignment = gVarA2.o;
                            if (alignment != null) {
                                aVar.f18981c = alignment;
                            }
                            Layout.Alignment alignment2 = gVarA2.p;
                            if (alignment2 != null) {
                                aVar.f18982d = alignment2;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            int i17 = 0;
            while (i17 < c()) {
                b(i17).h(j2, map3, map2, str3, treeMap);
                i17++;
                map3 = map;
            }
        }
    }

    public final void i(long j2, boolean z, String str, TreeMap treeMap) {
        HashMap map = this.f19168k;
        map.clear();
        HashMap map2 = this.f19169l;
        map2.clear();
        String str2 = this.f19159a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f19165h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f19160c && z) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j2)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((com.google.android.exoplayer2.text.a) entry.getValue()).f18980a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i2 = 0; i2 < c(); i2++) {
                b(i2).i(j2, z || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((com.google.android.exoplayer2.text.a) entry2.getValue()).f18980a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
