package androidx.compose.ui.text;

import android.graphics.Typeface;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.foundation.k2;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8628a = new q();
    public static final androidx.work.impl.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8632f;

    static {
        int i2 = 1;
        b = new androidx.work.impl.model.e(i2, new k2(10), new androidx.compose.foundation.lazy.grid.o(29));
        f8629c = new androidx.work.impl.model.e(i2, new k2(11), new r0(0));
        f8630d = new androidx.work.impl.model.e(i2, new k2(12), new r0(1));
        f8631e = new androidx.work.impl.model.e(i2, new k2(13), new r0(2));
        f8632f = new androidx.work.impl.model.e(i2, new k2(14), new r0(3));
    }

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x034b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final h b(String str, y0 y0Var, in.swiggy.android.tejas.payment.manager.b bVar) {
        String url;
        androidx.compose.ui.text.font.i wVar;
        s0 s0Var;
        int i2;
        Spanned spannedFromHtml = Html.fromHtml(defpackage.w.k("<ContentHandlerReplacementTag />", str), 63, null, f8628a);
        d dVar = new d(spannedFromHtml.length());
        boolean z = spannedFromHtml instanceof h;
        StringBuilder sb = dVar.f8393a;
        if (z) {
            dVar.b((h) spannedFromHtml);
        } else {
            sb.append((CharSequence) spannedFromHtml);
        }
        for (Object obj : spannedFromHtml.getSpans(0, sb.length(), Object.class)) {
            long jE = com.facebook.appevents.j.e(spannedFromHtml.getSpanStart(obj), spannedFromHtml.getSpanEnd(obj));
            int i3 = a1.f8308c;
            int i4 = (int) (jE >> 32);
            int i5 = (int) (jE & 4294967295L);
            if (!(obj instanceof AbsoluteSizeSpan)) {
                boolean z2 = obj instanceof AlignmentSpan;
                ArrayList arrayList = dVar.f8394c;
                int i6 = 3;
                if (z2) {
                    Layout.Alignment alignment = ((AlignmentSpan) obj).getAlignment();
                    int i7 = alignment == null ? -1 : r.f8626a[alignment.ordinal()];
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                i2 = 0;
                            } else {
                                i6 = 6;
                            }
                        }
                        arrayList.add(new c(null, i4, i5, 8, new c0(i2, 0L, null, 510)));
                    } else {
                        i6 = 5;
                    }
                    i2 = i6;
                    arrayList.add(new c(null, i4, i5, 8, new c0(i2, 0L, null, 510)));
                } else if (obj instanceof k) {
                    k kVar = (k) obj;
                    arrayList.add(new c(kVar.f8551a, i4, i5, new u0(kVar.b)));
                } else if (obj instanceof BackgroundColorSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, androidx.compose.ui.graphics.i0.b(((BackgroundColorSpan) obj).getBackgroundColor()), null, null, 63487), i4, i5);
                } else if (obj instanceof m) {
                    long j2 = l.f8553d;
                    m mVar = (m) obj;
                    int i8 = mVar.b;
                    com.google.android.gms.dynamite.f.M(j2);
                    long jF0 = com.google.android.gms.dynamite.f.F0(1095216660480L & j2, androidx.compose.ui.unit.o.c(j2) * i8);
                    l lVar = mVar.f8558a;
                    arrayList.add(new c(null, i4, i5, 8, new c0(0, 0L, new androidx.compose.ui.text.style.p(jF0, jF0), in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL)));
                    arrayList.add(new c(null, i4, i5, 8, lVar));
                } else if (obj instanceof ForegroundColorSpan) {
                    dVar.a(new s0(androidx.compose.ui.graphics.i0.b(((ForegroundColorSpan) obj).getForegroundColor()), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), i4, i5);
                } else if (obj instanceof RelativeSizeSpan) {
                    dVar.a(new s0(0L, com.google.android.gms.dynamite.f.F0(8589934592L, ((RelativeSizeSpan) obj).getSizeChange()), null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65533), i4, i5);
                } else if (obj instanceof StrikethroughSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8661d, null, 61439), i4, i5);
                } else if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if (style == 1) {
                        s0Var = new s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531);
                    } else if (style != 2) {
                        s0Var = style != 3 ? null : new s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, new androidx.compose.ui.text.font.p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65523);
                    } else {
                        s0Var = new s0(0L, 0L, null, new androidx.compose.ui.text.font.p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65527);
                    }
                    if (s0Var != null) {
                        dVar.a(s0Var, i4, i5);
                    }
                } else if (obj instanceof SubscriptSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(-0.5f), null, null, 0L, null, null, 65279), i4, i5);
                } else if (obj instanceof SuperscriptSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65279), i4, i5);
                } else if (obj instanceof TypefaceSpan) {
                    TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                    String family = typefaceSpan.getFamily();
                    if (Intrinsics.e(family, ComposeSessionReplayConstants.CSS.CURSIVE)) {
                        wVar = androidx.compose.ui.text.font.i.f8433e;
                    } else if (Intrinsics.e(family, ComposeSessionReplayConstants.CSS.MONOSPACE)) {
                        wVar = androidx.compose.ui.text.font.i.f8432d;
                    } else if (Intrinsics.e(family, ComposeSessionReplayConstants.CSS.SANS_SERIF)) {
                        wVar = androidx.compose.ui.text.font.i.b;
                    } else if (Intrinsics.e(family, ComposeSessionReplayConstants.CSS.SERIF)) {
                        wVar = androidx.compose.ui.text.font.i.f8431c;
                    } else {
                        String family2 = typefaceSpan.getFamily();
                        if (family2 == null || family2.length() == 0) {
                            wVar = null;
                        } else {
                            Typeface typefaceCreate = Typeface.create(family2, 0);
                            Typeface typeface = Typeface.DEFAULT;
                            if (Intrinsics.e(typefaceCreate, typeface) || Intrinsics.e(typefaceCreate, Typeface.create(typeface, 0))) {
                                typefaceCreate = null;
                            }
                            if (typefaceCreate != null) {
                                wVar = new androidx.compose.ui.text.font.w(new i.c(typefaceCreate, 14));
                            } else {
                                wVar = null;
                            }
                        }
                    }
                    dVar.a(new s0(0L, 0L, null, null, null, wVar, null, 0L, null, null, null, 0L, null, null, 65503), i4, i5);
                } else if (obj instanceof UnderlineSpan) {
                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61439), i4, i5);
                } else if ((obj instanceof URLSpan) && (url = ((URLSpan) obj).getURL()) != null) {
                    arrayList.add(new c(null, i4, i5, 8, new u(url, y0Var, bVar)));
                }
            }
        }
        return dVar.j();
    }
}
