package androidx.camera.core.imagecapture;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.CancellationSignal;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.widget.TextView;
import androidx.compose.foundation.o1;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.v0;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final void a(CursorAnchorInfo.Builder builder, x0 x0Var, androidx.compose.ui.geometry.c cVar) {
        if (cVar.f()) {
            return;
        }
        x xVar = x0Var.b;
        int i2 = xVar.f8697f - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        int iD = kotlin.ranges.r.d(xVar.e(cVar.b), 0, i2);
        int iD2 = kotlin.ranges.r.d(xVar.e(cVar.f6995d), 0, i2);
        if (iD > iD2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(x0Var.e(iD), xVar.f(iD), x0Var.f(iD), xVar.b(iD));
            if (iD == iD2) {
                return;
            } else {
                iD++;
            }
        }
    }

    public static Context b(Context context, int i2) {
        return context.createDeviceContext(i2);
    }

    public static int c(HandwritingGesture handwritingGesture, o1 o1Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        o1Var.invoke(new androidx.compose.ui.text.input.a(fallbackText, 1));
        return 5;
    }

    public static int d(Context context) {
        return context.getDeviceId();
    }

    public static boolean e(Bitmap bitmap) {
        return bitmap.hasGainmap();
    }

    public static final ColorSpace f(androidx.compose.ui.graphics.colorspace.b bVar) {
        if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.v)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.w)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }

    public static void g(long j2, androidx.compose.ui.text.h hVar, boolean z, o1 o1Var) {
        if (z) {
            int i2 = a1.f8308c;
            int iCharCount = (int) (j2 >> 32);
            int iCharCount2 = (int) (j2 & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(hVar, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < hVar.b.length() ? Character.codePointAt(hVar, iCharCount2) : 10;
            if (com.google.android.play.core.splitinstall.o.M(iCodePointBefore) && (com.google.android.play.core.splitinstall.o.L(iCodePointAt) || com.google.android.play.core.splitinstall.o.K(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(hVar, iCharCount);
                    }
                } while (com.google.android.play.core.splitinstall.o.M(iCodePointBefore));
                j2 = com.facebook.appevents.j.e(iCharCount, iCharCount2);
            } else if (com.google.android.play.core.splitinstall.o.M(iCodePointAt) && (com.google.android.play.core.splitinstall.o.L(iCodePointBefore) || com.google.android.play.core.splitinstall.o.K(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == hVar.b.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(hVar, iCharCount2);
                    }
                } while (com.google.android.play.core.splitinstall.o.M(iCodePointAt));
                j2 = com.facebook.appevents.j.e(iCharCount, iCharCount2);
            }
        }
        int i3 = (int) (4294967295L & j2);
        o1Var.invoke(new androidx.compose.foundation.text.input.internal.m(new androidx.compose.ui.text.input.f[]{new androidx.compose.ui.text.input.x(i3, i3), new androidx.compose.ui.text.input.d(a1.d(j2), 0)}));
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0264  */
    public static int h(i1 i1Var, HandwritingGesture handwritingGesture, p0 p0Var, r2 r2Var, o1 o1Var) {
        long jH;
        int i2;
        m2 m2VarD;
        m2 m2VarD2;
        w0 w0Var;
        androidx.compose.ui.text.h hVar = i1Var.f4764j;
        if (hVar == null) {
            return 3;
        }
        m2 m2VarD3 = i1Var.d();
        if (!hVar.equals((m2VarD3 == null || (w0Var = m2VarD3.f4920a.f8700a) == null) ? null : w0Var.f8684a)) {
            return 3;
        }
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jH2 = com.google.android.play.core.splitinstall.o.H(i1Var, com.facebook.appevents.c.D0(selectGesture.getSelectionArea()), selectGesture.getGranularity() == 1 ? 1 : 0);
            if (a1.c(jH2)) {
                return c(selectGesture, o1Var);
            }
            o1Var.invoke(new androidx.compose.ui.text.input.x((int) (jH2 >> 32), (int) (jH2 & 4294967295L)));
            if (p0Var != null) {
                p0Var.h(true);
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                int i3 = deleteGesture.getGranularity() != 1 ? 0 : 1;
                long jH3 = com.google.android.play.core.splitinstall.o.H(i1Var, com.facebook.appevents.c.D0(deleteGesture.getDeletionArea()), i3);
                if (a1.c(jH3)) {
                    return c(deleteGesture, o1Var);
                }
                g(jH3, hVar, i3 == 1, o1Var);
                return 1;
            }
            if (!(handwritingGesture instanceof SelectRangeGesture)) {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    int i4 = deleteRangeGesture.getGranularity() != 1 ? 0 : 1;
                    long jP = com.google.android.play.core.splitinstall.o.p(i1Var, com.facebook.appevents.c.D0(deleteRangeGesture.getDeletionStartArea()), com.facebook.appevents.c.D0(deleteRangeGesture.getDeletionEndArea()), i4);
                    if (a1.c(jP)) {
                        return c(deleteRangeGesture, o1Var);
                    }
                    g(jP, hVar, i4 == 1, o1Var);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (r2Var == null) {
                        return c(joinOrSplitGesture, o1Var);
                    }
                    int iO = com.google.android.play.core.splitinstall.o.o(i1Var, com.google.android.play.core.splitinstall.o.t(joinOrSplitGesture.getJoinOrSplitPoint()), r2Var);
                    if (iO == -1 || ((m2VarD2 = i1Var.d()) != null && com.google.android.play.core.splitinstall.o.q(m2VarD2.f4920a, iO))) {
                        return c(joinOrSplitGesture, o1Var);
                    }
                    int iCharCount = iO;
                    while (iCharCount > 0) {
                        int iCodePointBefore = Character.codePointBefore(hVar, iCharCount);
                        if (!com.google.android.play.core.splitinstall.o.L(iCodePointBefore)) {
                            break;
                        }
                        iCharCount -= Character.charCount(iCodePointBefore);
                    }
                    while (iO < hVar.b.length()) {
                        int iCodePointAt = Character.codePointAt(hVar, iO);
                        if (!com.google.android.play.core.splitinstall.o.L(iCodePointAt)) {
                            break;
                        }
                        iO += Character.charCount(iCodePointAt);
                    }
                    long jE = com.facebook.appevents.j.e(iCharCount, iO);
                    if (!a1.c(jE)) {
                        g(jE, hVar, false, o1Var);
                        return 1;
                    }
                    int i5 = (int) (jE >> 32);
                    o1Var.invoke(new androidx.compose.foundation.text.input.internal.m(new androidx.compose.ui.text.input.f[]{new androidx.compose.ui.text.input.x(i5, i5), new androidx.compose.ui.text.input.a(" ", 1)}));
                    return 1;
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    if (r2Var == null) {
                        return c(insertGesture, o1Var);
                    }
                    int iO2 = com.google.android.play.core.splitinstall.o.o(i1Var, com.google.android.play.core.splitinstall.o.t(insertGesture.getInsertionPoint()), r2Var);
                    if (iO2 == -1 || ((m2VarD = i1Var.d()) != null && com.google.android.play.core.splitinstall.o.q(m2VarD.f4920a, iO2))) {
                        return c(insertGesture, o1Var);
                    }
                    o1Var.invoke(new androidx.compose.foundation.text.input.internal.m(new androidx.compose.ui.text.input.f[]{new androidx.compose.ui.text.input.x(iO2, iO2), new androidx.compose.ui.text.input.a(insertGesture.getTextToInsert(), 1)}));
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                m2 m2VarD4 = i1Var.d();
                x0 x0Var = m2VarD4 != null ? m2VarD4.f4920a : null;
                long jT = com.google.android.play.core.splitinstall.o.t(removeSpaceGesture.getStartPoint());
                long jT2 = com.google.android.play.core.splitinstall.o.t(removeSpaceGesture.getEndPoint());
                c0 c0VarC = i1Var.c();
                if (x0Var != null) {
                    x xVar = x0Var.b;
                    if (c0VarC == null) {
                        jH = a1.b;
                    } else {
                        long jX = c0VarC.x(jT);
                        long jX2 = c0VarC.x(jT2);
                        int iE = com.google.android.play.core.splitinstall.o.E(xVar, jX, r2Var);
                        int iE2 = com.google.android.play.core.splitinstall.o.E(xVar, jX2, r2Var);
                        if (iE != -1) {
                            if (iE2 != -1) {
                                iE = Math.min(iE, iE2);
                            }
                            iE2 = iE;
                        } else if (iE2 == -1) {
                            jH = a1.b;
                        }
                        float fB = (xVar.b(iE2) + xVar.f(iE2)) / 2.0f;
                        int i6 = (int) (jX >> 32);
                        int i7 = (int) (jX2 >> 32);
                        jH = xVar.h(new androidx.compose.ui.geometry.c(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), fB - 0.1f, Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), fB + 0.1f), 0, v0.f8680a);
                    }
                } else {
                    jH = a1.b;
                }
                if (a1.c(jH)) {
                    return c(removeSpaceGesture, o1Var);
                }
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.f87427a = -1;
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                ref$IntRef2.f87427a = -1;
                String strG = new Regex("\\s+").g(hVar.subSequence(a1.f(jH), a1.e(jH)).b, new androidx.activity.compose.i(22, ref$IntRef, ref$IntRef2));
                int i8 = ref$IntRef.f87427a;
                if (i8 == -1 || (i2 = ref$IntRef2.f87427a) == -1) {
                    return c(removeSpaceGesture, o1Var);
                }
                int i9 = (int) (jH >> 32);
                o1Var.invoke(new androidx.compose.foundation.text.input.internal.m(new androidx.compose.ui.text.input.f[]{new androidx.compose.ui.text.input.x(i9 + i8, i9 + i2), new androidx.compose.ui.text.input.a(strG.substring(i8, strG.length() - (a1.d(jH) - ref$IntRef2.f87427a)), 1)}));
                return 1;
            }
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
            long jP2 = com.google.android.play.core.splitinstall.o.p(i1Var, com.facebook.appevents.c.D0(selectRangeGesture.getSelectionStartArea()), com.facebook.appevents.c.D0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() == 1 ? 1 : 0);
            if (a1.c(jP2)) {
                return c(selectRangeGesture, o1Var);
            }
            o1Var.invoke(new androidx.compose.ui.text.input.x((int) (jP2 >> 32), (int) (jP2 & 4294967295L)));
            if (p0Var != null) {
                p0Var.h(true);
            }
        }
        return 1;
    }

    public static boolean i(CancellationSignal cancellationSignal, PreviewableHandwritingGesture previewableHandwritingGesture, i1 i1Var, p0 p0Var) {
        w0 w0Var;
        androidx.compose.ui.text.h hVar = i1Var.f4764j;
        int i2 = 0;
        if (hVar != null) {
            m2 m2VarD = i1Var.d();
            if (hVar.equals((m2VarD == null || (w0Var = m2VarD.f4920a.f8700a) == null) ? null : w0Var.f8684a)) {
                if (previewableHandwritingGesture instanceof SelectGesture) {
                    SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
                    if (p0Var != null) {
                        long jH = com.google.android.play.core.splitinstall.o.H(i1Var, com.facebook.appevents.c.D0(selectGesture.getSelectionArea()), selectGesture.getGranularity() != 1 ? 0 : 1);
                        i1 i1Var2 = p0Var.f5195d;
                        if (i1Var2 != null) {
                            i1Var2.f(jH);
                        }
                        i1 i1Var3 = p0Var.f5195d;
                        if (i1Var3 != null) {
                            i1Var3.e(a1.b);
                        }
                        if (!a1.c(jH)) {
                            p0Var.u(false);
                            p0Var.r(HandleState.None);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteGesture) {
                    DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
                    if (p0Var != null) {
                        long jH2 = com.google.android.play.core.splitinstall.o.H(i1Var, com.facebook.appevents.c.D0(deleteGesture.getDeletionArea()), deleteGesture.getGranularity() != 1 ? 0 : 1);
                        i1 i1Var4 = p0Var.f5195d;
                        if (i1Var4 != null) {
                            i1Var4.e(jH2);
                        }
                        i1 i1Var5 = p0Var.f5195d;
                        if (i1Var5 != null) {
                            i1Var5.f(a1.b);
                        }
                        if (!a1.c(jH2)) {
                            p0Var.u(false);
                            p0Var.r(HandleState.None);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
                    SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
                    if (p0Var != null) {
                        long jP = com.google.android.play.core.splitinstall.o.p(i1Var, com.facebook.appevents.c.D0(selectRangeGesture.getSelectionStartArea()), com.facebook.appevents.c.D0(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() != 1 ? 0 : 1);
                        i1 i1Var6 = p0Var.f5195d;
                        if (i1Var6 != null) {
                            i1Var6.f(jP);
                        }
                        i1 i1Var7 = p0Var.f5195d;
                        if (i1Var7 != null) {
                            i1Var7.e(a1.b);
                        }
                        if (!a1.c(jP)) {
                            p0Var.u(false);
                            p0Var.r(HandleState.None);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
                    if (p0Var != null) {
                        long jP2 = com.google.android.play.core.splitinstall.o.p(i1Var, com.facebook.appevents.c.D0(deleteRangeGesture.getDeletionStartArea()), com.facebook.appevents.c.D0(deleteRangeGesture.getDeletionEndArea()), deleteRangeGesture.getGranularity() != 1 ? 0 : 1);
                        i1 i1Var8 = p0Var.f5195d;
                        if (i1Var8 != null) {
                            i1Var8.e(jP2);
                        }
                        i1 i1Var9 = p0Var.f5195d;
                        if (i1Var9 != null) {
                            i1Var9.f(a1.b);
                        }
                        if (!a1.c(jP2)) {
                            p0Var.u(false);
                            p0Var.r(HandleState.None);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new androidx.compose.foundation.text.input.internal.l(p0Var, i2));
                }
                return true;
            }
        }
        return false;
    }

    public static void j(float f2, int i2, TextView textView) {
        textView.setLineHeight(i2, f2);
    }
}
