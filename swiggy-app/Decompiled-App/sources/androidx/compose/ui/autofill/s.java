package androidx.compose.ui.autofill;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.autofill.AutofillValue;
import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final Bitmap a(androidx.compose.ui.graphics.i iVar) {
        if (iVar instanceof androidx.compose.ui.graphics.i) {
            return iVar.f7116a;
        }
        kotlinx.io.a.y("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final Bitmap b(int i2, int i3, int i4, androidx.compose.ui.graphics.colorspace.b bVar) {
        ColorSpace rgb;
        ColorSpace rgb2;
        ColorSpace colorSpaceF;
        ColorSpace colorSpace;
        Bitmap.Config configE = e(i4);
        if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7033e)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.q)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.r)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7038j)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7037i)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.t)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.s)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7039k)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7040l)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7035g)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7036h)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7034f)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.f7041m)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else {
            if (!Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.p)) {
                if (Intrinsics.e(bVar, androidx.compose.ui.graphics.colorspace.c.n)) {
                    colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
                } else if (Build.VERSION.SDK_INT < 34 || (colorSpaceF = androidx.camera.core.imagecapture.g.f(bVar)) == null) {
                    if (bVar instanceof androidx.compose.ui.graphics.colorspace.o) {
                        String str = bVar.f7028a;
                        androidx.compose.ui.graphics.colorspace.o oVar = (androidx.compose.ui.graphics.colorspace.o) bVar;
                        float[] fArrA = oVar.f7061d.a();
                        androidx.compose.ui.graphics.colorspace.p pVar = oVar.f7064g;
                        ColorSpace.Rgb.TransferParameters transferParameters = pVar != null ? new ColorSpace.Rgb.TransferParameters(pVar.b, pVar.f7072c, pVar.f7073d, pVar.f7074e, pVar.f7075f, pVar.f7076g, pVar.f7071a) : null;
                        float[] fArr = oVar.f7066i;
                        final int i5 = 0;
                        if (transferParameters != null) {
                            ColorSpace.Rgb rgb3 = new ColorSpace.Rgb(str, oVar.f7065h, fArrA, transferParameters);
                            if (Float.isNaN(fArr[0]) || Arrays.equals(rgb3.getTransform(), fArr)) {
                                rgb2 = rgb3;
                            } else {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr2 = oVar.f7065h;
                            final Function1 function1 = oVar.f7069l;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.e0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    int i6 = i5;
                                    Function1 function2 = function1;
                                    switch (i6) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) function2.invoke(Double.valueOf(d2))).doubleValue();
                                }
                            };
                            final Function1 function2 = oVar.o;
                            final int i6 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.e0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    int i7 = i6;
                                    Function1 function3 = function2;
                                    switch (i7) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) function3.invoke(Double.valueOf(d2))).doubleValue();
                                }
                            }, oVar.f7062e, oVar.f7063f);
                        }
                    } else {
                        configE = configE;
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                    rgb2 = rgb;
                } else {
                    rgb2 = colorSpaceF;
                    configE = configE;
                }
                return Bitmap.createBitmap((DisplayMetrics) null, i2, i3, configE, true, rgb2);
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        rgb2 = colorSpace;
        configE = configE;
        return Bitmap.createBitmap((DisplayMetrics) null, i2, i3, configE, true, rgb2);
    }

    public static final g c(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new g(AutofillValue.forToggle(z));
        }
        return null;
    }

    public static final g d(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new g(AutofillValue.forText(charSequence));
        }
        return null;
    }

    public static final Bitmap.Config e(int i2) {
        if (i2 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i2 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i2 == 2) {
            return Bitmap.Config.RGB_565;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26 || i2 != 3) {
            return (i3 < 26 || i2 != 4) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.RGBA_F16;
    }

    public static final int f(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 || config != Bitmap.Config.RGBA_F16) {
            return (i2 < 26 || config != Bitmap.Config.HARDWARE) ? 0 : 4;
        }
        return 3;
    }
}
