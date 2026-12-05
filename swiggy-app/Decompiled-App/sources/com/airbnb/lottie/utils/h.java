package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.a1;
import com.airbnb.lottie.model.content.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f14555a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
    }

    public static int c(int i2) {
        return Math.max(0, Math.min(255, i2));
    }

    public static int d(float f2, float f3) {
        int i2 = (int) f2;
        int i3 = (int) f3;
        int i4 = i2 / i3;
        int i5 = i2 % i3;
        if (!((i2 ^ i3) >= 0) && i5 != 0) {
            i4--;
        }
        return i2 - (i3 * i4);
    }

    public static void e(l lVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = lVar.b;
        ArrayList arrayList = lVar.f14392a;
        path.moveTo(pointF.x, pointF.y);
        float f2 = pointF.x;
        float f3 = pointF.y;
        PointF pointF2 = f14555a;
        pointF2.set(f2, f3);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            com.airbnb.lottie.model.a aVar = (com.airbnb.lottie.model.a) arrayList.get(i2);
            PointF pointF3 = aVar.f14315a;
            PointF pointF4 = aVar.b;
            PointF pointF5 = aVar.f14316c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i2++;
            path = path2;
        }
        Path path3 = path;
        if (lVar.f14393c) {
            path3.close();
        }
    }

    public static float f(float f2, float f3, float f4) {
        return a1.a(f3, f2, f4, f2);
    }

    public static void g(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2, com.airbnb.lottie.animation.content.l lVar) {
        if (eVar.a(i2, lVar.getName())) {
            String name = lVar.getName();
            com.airbnb.lottie.model.e eVar3 = new com.airbnb.lottie.model.e(eVar2);
            eVar3.f14419a.add(name);
            com.airbnb.lottie.model.e eVar4 = new com.airbnb.lottie.model.e(eVar3);
            eVar4.b = lVar;
            arrayList.add(eVar4);
        }
    }
}
