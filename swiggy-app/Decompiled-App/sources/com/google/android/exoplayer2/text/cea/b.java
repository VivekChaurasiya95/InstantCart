package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.util.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19010a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StringBuilder f19011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19016h;

    public b(int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        this.f19010a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f19011c = sb;
        this.f19015g = i2;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.f19012d = 15;
        this.f19013e = 0;
        this.f19014f = 0;
        this.f19016h = i3;
    }

    public final void a(char c2) {
        StringBuilder sb = this.f19011c;
        if (sb.length() < 32) {
            sb.append(c2);
        }
    }

    public final void b() {
        StringBuilder sb = this.f19011c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f19010a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                int i2 = aVar.f19009c;
                if (i2 != length) {
                    return;
                }
                aVar.f19009c = i2 - 1;
            }
        }
    }

    public final com.google.android.exoplayer2.text.b c(int i2) {
        int i3;
        float f2;
        int i4 = this.f19013e + this.f19014f;
        int i5 = 32 - i4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i6 >= arrayList.size()) {
                break;
            }
            CharSequence charSequenceSubSequence = (CharSequence) arrayList.get(i6);
            int i7 = x.f19759a;
            if (charSequenceSubSequence.length() > i5) {
                charSequenceSubSequence = charSequenceSubSequence.subSequence(0, i5);
            }
            spannableStringBuilder.append(charSequenceSubSequence);
            spannableStringBuilder.append('\n');
            i6++;
        }
        SpannableString spannableStringD = d();
        int i8 = x.f19759a;
        int length = spannableStringD.length();
        SpannableString spannableStringSubSequence = spannableStringD;
        if (length > i5) {
            spannableStringSubSequence = spannableStringD.subSequence(0, i5);
        }
        spannableStringBuilder.append((CharSequence) spannableStringSubSequence);
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int length2 = i5 - spannableStringBuilder.length();
        int i9 = i4 - length2;
        if (i2 != Integer.MIN_VALUE) {
            i3 = i2;
        } else if (this.f19015g != 2 || (Math.abs(i9) >= 3 && length2 >= 0)) {
            i3 = (this.f19015g != 2 || i9 <= 0) ? 0 : 2;
        } else {
            i3 = 1;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i4 = 32 - length2;
            }
            f2 = ((i4 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f2 = 0.5f;
        }
        float f3 = f2;
        int i10 = this.f19012d;
        if (i10 > 7) {
            i10 -= 17;
        } else if (this.f19015g == 1) {
            i10 -= this.f19016h - 1;
        }
        return new com.google.android.exoplayer2.text.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i10, 1, Integer.MIN_VALUE, f3, i3, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f19011c);
        int length = spannableStringBuilder.length();
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.f19010a;
            if (i6 >= arrayList.size()) {
                break;
            }
            a aVar = (a) arrayList.get(i6);
            boolean z2 = aVar.b;
            int i8 = aVar.f19008a;
            if (i8 != 8) {
                boolean z3 = i8 == 7;
                if (i8 != 7) {
                    i5 = c.A[i8];
                }
                z = z3;
            }
            int i9 = aVar.f19009c;
            i6++;
            if (i9 != (i6 < arrayList.size() ? ((a) arrayList.get(i6)).f19009c : length)) {
                if (i2 != -1 && !z2) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i9, 33);
                    i2 = -1;
                } else if (i2 == -1 && z2) {
                    i2 = i9;
                }
                if (i3 != -1 && !z) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i3, i9, 33);
                    i3 = -1;
                } else if (i3 == -1 && z) {
                    i3 = i9;
                }
                if (i5 != i4) {
                    if (i4 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i7, i9, 33);
                    }
                    i4 = i5;
                    i7 = i9;
                }
            }
        }
        if (i2 != -1 && i2 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, length, 33);
        }
        if (i3 != -1 && i3 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
        }
        if (i7 != length && i4 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i7, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f19010a.isEmpty() && this.b.isEmpty() && this.f19011c.length() == 0;
    }
}
