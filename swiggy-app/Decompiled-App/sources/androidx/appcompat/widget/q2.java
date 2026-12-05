package androidx.appcompat.widget;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f779a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q2(Class cls, String str, int i2) {
        super(cls, str);
        this.f779a = i2;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f779a) {
            case 0:
                return Float.valueOf(((SwitchCompat) obj).z);
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return Float.valueOf(androidx.transition.f0.f12095a.x((View) obj));
            case 7:
                return ((View) obj).getClipBounds();
            case 8:
                return Float.valueOf(((com.google.android.material.progressindicator.g) obj).f22233i);
            case 9:
                return Float.valueOf(((com.google.android.material.progressindicator.g) obj).f22234j);
            default:
                return Float.valueOf(((com.google.android.material.progressindicator.l) obj).b());
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f779a) {
            case 0:
                ((SwitchCompat) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                androidx.transition.d dVar = (androidx.transition.d) obj;
                PointF pointF = (PointF) obj2;
                dVar.getClass();
                dVar.f12079a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                dVar.b = iRound;
                int i2 = dVar.f12083f + 1;
                dVar.f12083f = i2;
                if (i2 == dVar.f12084g) {
                    androidx.transition.f0.a(dVar.f12082e, dVar.f12079a, iRound, dVar.f12080c, dVar.f12081d);
                    dVar.f12083f = 0;
                    dVar.f12084g = 0;
                }
                break;
            case 2:
                androidx.transition.d dVar2 = (androidx.transition.d) obj;
                PointF pointF2 = (PointF) obj2;
                dVar2.getClass();
                dVar2.f12080c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                dVar2.f12081d = iRound2;
                int i3 = dVar2.f12084g + 1;
                dVar2.f12084g = i3;
                if (dVar2.f12083f == i3) {
                    androidx.transition.f0.a(dVar2.f12082e, dVar2.f12079a, dVar2.b, dVar2.f12080c, iRound2);
                    dVar2.f12083f = 0;
                    dVar2.f12084g = 0;
                }
                break;
            case 3:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                androidx.transition.f0.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 4:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                androidx.transition.f0.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 5:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                androidx.transition.f0.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 6:
                androidx.transition.f0.f12095a.C((View) obj, ((Float) obj2).floatValue());
                break;
            case 7:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            case 8:
                com.google.android.material.progressindicator.g gVar = (com.google.android.material.progressindicator.g) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                gVar.f22233i = fFloatValue;
                int i4 = (int) (5400.0f * fFloatValue);
                androidx.interpolator.view.animation.b bVar = gVar.f22230f;
                float[] fArr = gVar.b;
                float f2 = fFloatValue * 1520.0f;
                fArr[0] = (-20.0f) + f2;
                fArr[1] = f2;
                for (int i5 = 0; i5 < 4; i5++) {
                    fArr[1] = (bVar.getInterpolation((i4 - com.google.android.material.progressindicator.g.f22224l[i5]) / 667.0f) * 250.0f) + fArr[1];
                    fArr[0] = (bVar.getInterpolation((i4 - com.google.android.material.progressindicator.g.f22225m[i5]) / 667.0f) * 250.0f) + fArr[0];
                }
                float f3 = fArr[0];
                float f4 = fArr[1];
                float f5 = ((f4 - f3) * gVar.f22234j) + f3;
                fArr[0] = f5;
                fArr[0] = f5 / 360.0f;
                fArr[1] = f4 / 360.0f;
                com.google.android.material.progressindicator.h hVar = gVar.f22231g;
                for (int i6 = 0; i6 < 4; i6++) {
                    float f6 = (i4 - com.google.android.material.progressindicator.g.n[i6]) / 333.0f;
                    if (f6 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f6 <= 1.0f) {
                        int i7 = i6 + gVar.f22232h;
                        int[] iArr = hVar.f22237c;
                        int length = i7 % iArr.length;
                        int length2 = (length + 1) % iArr.length;
                        int iU = kotlin.jvm.internal.u.u(iArr[length], gVar.f22226a.f22256j);
                        int iU2 = kotlin.jvm.internal.u.u(hVar.f22237c[length2], gVar.f22226a.f22256j);
                        float interpolation = bVar.getInterpolation(f6);
                        int[] iArr2 = gVar.f22227c;
                        Integer numValueOf = Integer.valueOf(iU);
                        Integer numValueOf2 = Integer.valueOf(iU2);
                        int iIntValue = numValueOf.intValue();
                        float f7 = ((iIntValue >> 24) & 255) / 255.0f;
                        int iIntValue2 = numValueOf2.intValue();
                        float f8 = ((iIntValue2 >> 24) & 255) / 255.0f;
                        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
                        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
                        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
                        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
                        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
                        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
                        float fA = a1.a(f8, f7, interpolation, f7);
                        float fA2 = a1.a(fPow4, fPow, interpolation, fPow);
                        float fA3 = a1.a(fPow5, fPow2, interpolation, fPow2);
                        float fA4 = a1.a(fPow6, fPow3, interpolation, fPow3);
                        float fPow7 = ((float) Math.pow(fA2, 0.45454545454545453d)) * 255.0f;
                        float fPow8 = ((float) Math.pow(fA3, 0.45454545454545453d)) * 255.0f;
                        iArr2[0] = Integer.valueOf(Math.round(((float) Math.pow(fA4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fA * 255.0f) << 24) | (Math.round(fPow8) << 8)).intValue();
                        gVar.f22226a.invalidateSelf();
                    }
                    break;
                }
                gVar.f22226a.invalidateSelf();
                break;
            case 9:
                ((com.google.android.material.progressindicator.g) obj).f22234j = ((Float) obj2).floatValue();
                break;
            default:
                com.google.android.material.progressindicator.l lVar = (com.google.android.material.progressindicator.l) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (lVar.f22254h != fFloatValue2) {
                    lVar.f22254h = fFloatValue2;
                    lVar.invalidateSelf();
                }
                break;
        }
    }
}
