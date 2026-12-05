package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.Image;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_common.zzmw;
import com.google.android.odml.image.MlImage;
import com.google.gson.internal.c;
import com.google.mlkit.vision.common.InputImage;
import defpackage.e;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CommonConvertUtils {
    public static InputImage convertMlImagetoInputImage(@NonNull MlImage mlImage) {
        a aVar = mlImage.f22609a;
        com.google.android.odml.image.a aVar2 = (com.google.android.odml.image.a) aVar.b;
        int i2 = ((com.google.android.odml.image.a) Collections.singletonList((com.google.android.odml.image.a) aVar.b).get(0)).b;
        InputImage inputImageFromMediaImage = null;
        if (i2 == 1) {
            if (aVar2.b != 1) {
                c.t("Extracting Bitmap from an MlImage created by objects other than Bitmap is not supported");
                return null;
            }
            e.c();
            return null;
        }
        if (i2 == 2) {
            if (aVar2.b != 2) {
                c.t("Extract ByteBuffer from an MlImage created by objects other than Bytebuffer is not supported");
                return null;
            }
            e.c();
            return null;
        }
        if (i2 == 3) {
            if (aVar2.b != 3) {
                c.t("Extract Media Image from an MlImage created by objects other than Media Image is not supported");
                return null;
            }
            Image image = (Image) aVar.f73254a;
            zza(image.getFormat(), 5, SystemClock.elapsedRealtime(), mlImage.f22611d, mlImage.f22610c, image.getFormat() == 256 ? image.getPlanes()[0].getBuffer().limit() : (image.getPlanes()[0].getBuffer().limit() * 3) / 2, mlImage.b);
            inputImageFromMediaImage = InputImage.fromMediaImage(image, mlImage.b);
        }
        if (inputImageFromMediaImage != null) {
            zzmw.zza();
        }
        return inputImageFromMediaImage;
    }

    public static int convertToAndroidImageFormat(@InputImage.ImageFormat int i2) {
        int i3 = 17;
        if (i2 != 17) {
            i3 = 35;
            if (i2 != 35) {
                i3 = InputImage.IMAGE_FORMAT_YV12;
                if (i2 != 842094169) {
                    return 0;
                }
            }
        }
        return i3;
    }

    public static int convertToMVRotation(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 90) {
            return 1;
        }
        if (i2 == 180) {
            return 2;
        }
        if (i2 == 270) {
            return 3;
        }
        c.t(l.i(i2, "Invalid rotation: "));
        return 0;
    }

    public static void transformPointArray(@NonNull Point[] pointArr, @NonNull Matrix matrix) {
        int length = pointArr.length;
        float[] fArr = new float[length + length];
        for (int i2 = 0; i2 < pointArr.length; i2++) {
            Point point = pointArr[i2];
            int i3 = i2 + i2;
            fArr[i3] = point.x;
            fArr[i3 + 1] = point.y;
        }
        matrix.mapPoints(fArr);
        for (int i4 = 0; i4 < pointArr.length; i4++) {
            int i5 = i4 + i4;
            pointArr[i4].set((int) fArr[i5], (int) fArr[i5 + 1]);
        }
    }

    public static void transformPointF(@NonNull PointF pointF, @NonNull Matrix matrix) {
        float[] fArr = {pointF.x, pointF.y};
        matrix.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
    }

    public static void transformPointList(@NonNull List<PointF> list, @NonNull Matrix matrix) {
        int size = list.size();
        float[] fArr = new float[size + size];
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = i2 + i2;
            fArr[i3] = list.get(i2).x;
            fArr[i3 + 1] = list.get(i2).y;
        }
        matrix.mapPoints(fArr);
        for (int i4 = 0; i4 < list.size(); i4++) {
            int i5 = i4 + i4;
            list.get(i4).set(fArr[i5], fArr[i5 + 1]);
        }
    }

    public static void transformRect(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    private static void zza(int i2, int i3, long j2, int i4, int i5, int i6, int i7) {
        zzmu.zzb(zzms.zzb("vision-common"), i2, i3, j2, i4, i5, i6, i7);
    }
}
