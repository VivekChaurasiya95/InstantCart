package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.internal.x;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f8328a;
    public final TextUtils.TruncateAt b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.activity.result.i f8331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout f8332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f8336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f8337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f8339m;
    public final int n;
    public final androidx.compose.ui.text.android.style.g[] o;
    public final Rect p = new Rect();
    public androidx.compose.runtime.internal.b q;

    /* JADX WARN: Code duplicated, block: B:118:0x020d  */
    /* JADX WARN: Code duplicated, block: B:119:0x020f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x0216  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:91:0x0198 A[PHI: r23
  0x0198: PHI (r23v5 char) = (r23v4 char), (r23v7 char) binds: [B:96:0x01ac, B:89:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r25v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public n(CharSequence charSequence, float f2, TextPaint textPaint, int i2, TextUtils.TruncateAt truncateAt, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, int i9, g gVar) {
        int i10;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutA;
        androidx.compose.ui.text.android.style.g[] gVarArr;
        int i11;
        int i12;
        int i13;
        char c2;
        long j2;
        int i14;
        int i15;
        int i16;
        long jA;
        ?? A;
        long jA2;
        int i17;
        Paint.FontMetricsInt fontMetricsInt;
        androidx.compose.ui.text.android.style.g gVar2;
        androidx.compose.ui.text.android.style.g gVar3;
        int i18;
        this.f8328a = textPaint;
        this.b = truncateAt;
        this.f8329c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = o.b(i3);
        Layout.Alignment alignment = l.f8326a;
        Layout.Alignment alignment2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? Layout.Alignment.ALIGN_NORMAL : l.b : l.f8326a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z2 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, androidx.compose.ui.text.android.style.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        boolean z3 = z2;
        try {
            BoringLayout.Metrics metricsA = gVar.a();
            double d2 = f2;
            int iCeil = (int) Math.ceil(d2);
            if (metricsA == null || gVar.c() > f2 || z3) {
                this.f8338l = false;
                i10 = i4;
                textDirectionHeuristic = textDirectionHeuristicB;
                layoutA = h.a(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i10, truncateAt, (int) Math.ceil(d2), i9, z, i5, i6, i7, i8);
            } else {
                this.f8338l = true;
                if (iCeil < 0) {
                    androidx.compose.ui.text.internal.a.a("negative width");
                }
                if (iCeil < 0) {
                    androidx.compose.ui.text.internal.a.a("negative ellipsized width");
                }
                layoutA = Build.VERSION.SDK_INT >= 33 ? b.a(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : in.swiggy.android.widget.instamart.item.kit.marker.c.j(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil);
                i10 = i4;
                textDirectionHeuristic = textDirectionHeuristicB;
            }
            this.f8332f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i10);
            this.f8333g = iMin;
            int i19 = iMin - 1;
            this.f8330d = iMin >= i10 && (layoutA.getEllipsisCount(i19) > 0 || layoutA.getLineEnd(i19) != charSequence.length());
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text = layoutA.getText();
                text.getClass();
                if (x.d0((Spanned) text, androidx.compose.ui.text.android.style.g.class) || layoutA.getText().length() <= 0) {
                    CharSequence text2 = layoutA.getText();
                    text2.getClass();
                    i11 = 0;
                    gVarArr = (androidx.compose.ui.text.android.style.g[]) ((Spanned) text2).getSpans(0, layoutA.getText().length(), androidx.compose.ui.text.android.style.g.class);
                } else {
                    gVarArr = null;
                    i11 = 0;
                }
            } else {
                gVarArr = null;
                i11 = 0;
            }
            this.o = gVarArr;
            if (gVarArr == null || (gVar3 = (androidx.compose.ui.text.android.style.g) kotlin.collections.x.y(gVarArr)) == null) {
                i12 = 2;
                i13 = i11;
            } else {
                if (gVar3.f8352c) {
                    i12 = 2;
                    i18 = gVar3.f8355f == 2 ? 1 : i18;
                    i13 = i18;
                } else {
                    i12 = 2;
                }
                i18 = i11;
                i13 = i18;
            }
            int i20 = (gVarArr == null || (gVar2 = (androidx.compose.ui.text.android.style.g) kotlin.collections.x.y(gVarArr)) == null || !gVar2.f8353d || gVar2.f8355f != i12) ? i11 : 1;
            if (i13 == 0 || i20 == 0) {
                long jA3 = o.b;
                if (z) {
                    c2 = SafeJsonPrimitive.NULL_CHAR;
                } else {
                    if (this.f8338l) {
                        BoringLayout boringLayout = (BoringLayout) layoutA;
                        int i21 = Build.VERSION.SDK_INT;
                        c2 = SafeJsonPrimitive.NULL_CHAR;
                        if (i21 >= 33) {
                            A = androidx.compose.foundation.text.input.internal.h.c(boringLayout);
                        } else {
                            A = i11;
                        }
                    } else {
                        c2 = SafeJsonPrimitive.NULL_CHAR;
                        StaticLayout staticLayout = (StaticLayout) layoutA;
                        int i22 = Build.VERSION.SDK_INT;
                        if (i22 >= 33) {
                            A = j.a(staticLayout);
                        } else if (i22 >= 28) {
                            A = 1;
                        } else {
                            A = i11;
                        }
                    }
                    if (A == 0) {
                        TextPaint paint = layoutA.getPaint();
                        CharSequence text3 = layoutA.getText();
                        j2 = 4294967295L;
                        Rect rectR = in.swiggy.android.widget.multisizemxn.item.n.r(paint, text3, layoutA.getLineStart(i11), layoutA.getLineEnd(i11));
                        int lineAscent = layoutA.getLineAscent(i11);
                        int i23 = rectR.top;
                        int topPadding = i23 < lineAscent ? lineAscent - i23 : layoutA.getTopPadding();
                        i14 = 1;
                        rectR = iMin != 1 ? in.swiggy.android.widget.multisizemxn.item.n.r(paint, text3, layoutA.getLineStart(i19), layoutA.getLineEnd(i19)) : rectR;
                        int lineDescent = layoutA.getLineDescent(i19);
                        int i24 = rectR.bottom;
                        int bottomPadding = i24 > lineDescent ? i24 - lineDescent : layoutA.getBottomPadding();
                        if (topPadding != 0 || bottomPadding != 0) {
                            jA3 = o.a(topPadding, bottomPadding);
                        }
                    }
                    if (i13 != 0) {
                        i15 = i11;
                    } else {
                        i15 = (int) (jA3 >> c2);
                    }
                    if (i20 != 0) {
                        i16 = i11;
                    } else {
                        i16 = (int) (jA3 & j2);
                    }
                    jA = o.a(i15, i16);
                }
                j2 = 4294967295L;
                i14 = 1;
                if (i13 != 0) {
                    i15 = i11;
                } else {
                    i15 = (int) (jA3 >> c2);
                }
                if (i20 != 0) {
                    i16 = i11;
                } else {
                    i16 = (int) (jA3 & j2);
                }
                jA = o.a(i15, i16);
            } else {
                jA = o.b;
                c2 = SafeJsonPrimitive.NULL_CHAR;
                j2 = 4294967295L;
                i14 = 1;
            }
            if (gVarArr != null) {
                int length2 = gVarArr.length;
                int iMax = i11;
                int iMax2 = iMax;
                for (int i25 = iMax2; i25 < length2; i25++) {
                    androidx.compose.ui.text.android.style.g gVar4 = gVarArr[i25];
                    int i26 = gVar4.f8360k;
                    iMax = i26 < 0 ? Math.max(iMax, Math.abs(i26)) : iMax;
                    int i27 = gVar4.f8361l;
                    if (i27 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i27));
                    }
                }
                jA2 = (iMax == 0 && iMax2 == 0) ? o.b : o.a(iMax, iMax2);
            } else {
                jA2 = o.b;
            }
            this.f8334h = Math.max((int) (jA >> c2), (int) (jA2 >> c2));
            this.f8335i = Math.max((int) (jA & j2), (int) (jA2 & j2));
            TextPaint textPaint2 = this.f8328a;
            androidx.compose.ui.text.android.style.g[] gVarArr2 = this.o;
            int i28 = this.f8333g - i14;
            Layout layout = this.f8332f;
            if (layout.getLineStart(i28) != layout.getLineEnd(i28) || gVarArr2 == null || gVarArr2.length == 0) {
                i17 = i11;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                androidx.compose.ui.text.android.style.g gVar5 = (androidx.compose.ui.text.android.style.g) kotlin.collections.x.x(gVarArr2);
                spannableString.setSpan(new androidx.compose.ui.text.android.style.g(gVar5.f8351a, spannableString.length(), (i28 == 0 || !gVar5.f8353d) ? gVar5.f8353d : i11, gVar5.f8353d, gVar5.f8354e, gVar5.f8355f), i11, spannableString.length(), 33);
                i17 = i11;
                StaticLayout staticLayoutA = h.a(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, e.a(), Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.f8329c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(i17);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(i17);
                fontMetricsInt.top = staticLayoutA.getLineTop(i17);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(i17);
            }
            this.n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i19) - g(i19))) : i17;
            this.f8339m = fontMetricsInt;
            Layout layout2 = this.f8332f;
            this.f8336j = com.google.android.gms.dynamite.f.f0(layout2, i19, layout2.getPaint());
            Layout layout3 = this.f8332f;
            this.f8337k = com.google.android.gms.dynamite.f.g0(layout3, i19, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.f8330d;
        Layout layout = this.f8332f;
        return (z ? layout.getLineBottom(this.f8333g - 1) : layout.getHeight()) + this.f8334h + this.f8335i + this.n;
    }

    public final float b(int i2) {
        return i2 == this.f8333g + (-1) ? this.f8336j + this.f8337k : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final androidx.compose.runtime.internal.b c() {
        androidx.compose.runtime.internal.b bVar = this.q;
        if (bVar != null) {
            return bVar;
        }
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b();
        bVar2.f6552a = this.f8332f;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iQ = StringsKt.Q(((Layout) bVar2.f6552a).getText(), '\n', length, 4);
            length = iQ < 0 ? ((Layout) bVar2.f6552a).getText().length() : iQ + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) bVar2.f6552a).getText().length());
        bVar2.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        bVar2.f6553c = arrayList2;
        bVar2.f6554d = new boolean[((ArrayList) bVar2.b).size()];
        ((ArrayList) bVar2.b).size();
        this.q = bVar2;
        return bVar2;
    }

    public final float d(int i2) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f8334h + ((i2 != this.f8333g + (-1) || (fontMetricsInt = this.f8339m) == null) ? this.f8332f.getLineBaseline(i2) : g(i2) - fontMetricsInt.ascent);
    }

    public final float e(int i2) {
        Paint.FontMetricsInt fontMetricsInt;
        int i3 = this.f8333g;
        int i4 = i3 - 1;
        Layout layout = this.f8332f;
        if (i2 != i4 || (fontMetricsInt = this.f8339m) == null) {
            return this.f8334h + layout.getLineBottom(i2) + (i2 == i3 + (-1) ? this.f8335i : 0);
        }
        return layout.getLineBottom(i2 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i2) {
        ThreadLocal threadLocal = o.f8340a;
        Layout layout = this.f8332f;
        return (layout.getEllipsisCount(i2) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i2) : layout.getText().length();
    }

    public final float g(int i2) {
        return this.f8332f.getLineTop(i2) + (i2 == 0 ? 0 : this.f8334h);
    }

    public final float h(int i2, boolean z) {
        return b(this.f8332f.getLineForOffset(i2)) + c().i(i2, true, z);
    }

    public final float i(int i2, boolean z) {
        return b(this.f8332f.getLineForOffset(i2)) + c().i(i2, false, z);
    }

    public final androidx.activity.result.i j() {
        androidx.activity.result.i iVar = this.f8331e;
        if (iVar != null) {
            return iVar;
        }
        Layout layout = this.f8332f;
        androidx.activity.result.i iVar2 = new androidx.activity.result.i(layout.getText(), layout.getText().length(), this.f8328a.getTextLocale());
        this.f8331e = iVar2;
        return iVar2;
    }
}
