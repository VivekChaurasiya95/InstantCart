package androidx.compose.ui.input.pointer.util;

import androidx.compose.foundation.lazy.b0;
import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f;
import in.swiggy.dls.componentkit.util.PaybillOfferUtil$ListType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7584a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f7590h;

    public d(boolean z, VelocityTracker1D$Strategy velocityTracker1D$Strategy) {
        this.f7585c = z;
        this.f7586d = velocityTracker1D$Strategy;
        if (z && velocityTracker1D$Strategy.equals(VelocityTracker1D$Strategy.Lsq2)) {
            e.f("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int i2 = c.f7583a[velocityTracker1D$Strategy.ordinal()];
        int i3 = 2;
        if (i2 != 1) {
            if (i2 != 2) {
                p.j();
                throw null;
            }
            i3 = 3;
        }
        this.f7584a = i3;
        this.f7587e = new a[20];
        this.f7588f = new float[20];
        this.f7589g = new float[20];
        this.f7590h = new float[3];
    }

    public static in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e c(t tVar) {
        DoTextInfoV2 doTextInfoV2 = tVar.f79687e.f79683a;
        String str = doTextInfoV2.f79601a;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        return new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e(str, doTextInfoV2.b, doTextInfoV2.f79602c, true);
    }

    public static in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e e(f fVar) {
        t tVar = fVar.f80281a;
        boolean z = fVar.f80282c;
        if (z && fVar.f80283d) {
            return c(tVar);
        }
        if (z) {
            return null;
        }
        DoTextInfoV2 doTextInfoV2 = tVar.f79686d.f79683a;
        String str = doTextInfoV2.f79601a;
        if (str == null || str.length() == 0) {
            return c(tVar);
        }
        if (str == null) {
            str = "";
        }
        return new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e(str, doTextInfoV2.b, doTextInfoV2.f79602c, false);
    }

    public void a(long j2, float f2) {
        int i2 = (this.b + 1) % 20;
        this.b = i2;
        a[] aVarArr = (a[]) this.f7587e;
        a aVar = aVarArr[i2];
        if (aVar != null) {
            aVar.f7580a = j2;
            aVar.b = f2;
        } else {
            a aVar2 = new a();
            aVar2.f7580a = j2;
            aVar2.b = f2;
            aVarArr[i2] = aVar2;
        }
    }

    public float b(float f2) {
        float f3;
        boolean z;
        int i2;
        float f4;
        float fSignum;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            androidx.compose.ui.internal.a.c("maximumVelocity should be a positive value. You specified=" + f2);
        }
        boolean z2 = this.f7585c;
        VelocityTracker1D$Strategy velocityTracker1D$Strategy = (VelocityTracker1D$Strategy) this.f7586d;
        float[] fArr = (float[]) this.f7588f;
        float[] fArr2 = (float[]) this.f7589g;
        int i3 = this.b;
        a[] aVarArr = (a[]) this.f7587e;
        a aVar = aVarArr[i3];
        if (aVar == null) {
            f4 = 0.0f;
            f3 = 0.0f;
        } else {
            int i4 = 0;
            a aVar2 = aVar;
            while (true) {
                a aVar3 = aVarArr[i3];
                if (aVar3 == null) {
                    f3 = f5;
                    z = z2;
                    i2 = 1;
                    break;
                }
                long j2 = aVar.f7580a;
                f3 = f5;
                z = z2;
                long j3 = aVar3.f7580a;
                float f6 = j2 - j3;
                i2 = 1;
                float fAbs = Math.abs(j3 - aVar2.f7580a);
                aVar2 = (velocityTracker1D$Strategy == VelocityTracker1D$Strategy.Lsq2 || z) ? aVar3 : aVar;
                if (f6 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i4] = aVar3.b;
                fArr2[i4] = -f6;
                if (i3 == 0) {
                    i3 = 20;
                }
                i3--;
                i4++;
                if (i4 >= 20) {
                    break;
                }
                f5 = f3;
                z2 = z;
            }
            if (i4 >= this.f7584a) {
                int i5 = c.f7583a[velocityTracker1D$Strategy.ordinal()];
                if (i5 == i2) {
                    int i6 = i4 - i2;
                    float f7 = fArr2[i6];
                    int i7 = i6;
                    float fAbs2 = f3;
                    while (i7 > 0) {
                        int i8 = i7 - 1;
                        float f8 = fArr2[i8];
                        if (f7 != f8) {
                            float f9 = (z ? -fArr[i8] : fArr[i7] - fArr[i8]) / (f7 - f8);
                            fAbs2 += Math.abs(f9) * (f9 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i7 == i6) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i7--;
                        f7 = f8;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                } else {
                    if (i5 != 2) {
                        p.j();
                        return f3;
                    }
                    try {
                        float[] fArr3 = (float[]) this.f7590h;
                        in.swiggy.android.restaurantlistingpage.repeatitems.e.C(fArr2, fArr, i4, fArr3);
                        fSignum = fArr3[i2];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f3;
                    }
                }
                f4 = fSignum * 1000.0f;
            } else {
                f4 = f3;
            }
        }
        if (f4 == f3 || Float.isNaN(f4)) {
            return f3;
        }
        if (f4 <= f3) {
            float f10 = -f2;
            if (f4 < f10) {
                return f10;
            }
        } else if (f4 > f2) {
            f4 = f2;
        }
        return f4;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d d() {
        boolean zBooleanValue;
        int iIntValue;
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar;
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar2;
        boolean z;
        ArrayList arrayList = (ArrayList) this.f7590h;
        ArrayList arrayList2 = (ArrayList) this.f7589g;
        if (!arrayList2.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        t tVar = ((in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) it.next()).f80273d;
                        if (tVar != null && (z = tVar.f79684a) && tVar != null && z) {
                            Long l2 = tVar.b;
                            if ((l2 != null ? l2.longValue() * 1000 : 0L) - System.currentTimeMillis() <= 0) {
                            }
                        }
                        if (!this.f7585c) {
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                if (this.f7584a >= arrayList.size()) {
                    this.f7584a = arrayList.size() - 1;
                }
                Pair pairM = in.swiggy.android.instamart_widgets.di.a.m(this.f7584a, arrayList);
                zBooleanValue = ((Boolean) pairM.f87263a).booleanValue();
                iIntValue = ((Number) pairM.b).intValue();
                if (zBooleanValue) {
                    this.f7584a = iIntValue;
                    dVar2 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(iIntValue, arrayList);
                    if (dVar2 != null) {
                        f(PaybillOfferUtil$ListType.NEW_NEXT_BEST_OFFER_LIST, this.f7584a, dVar2);
                    }
                    return dVar2;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                int size = arrayList.size() - 1;
                this.f7584a = size;
                dVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(size, arrayList);
                if (dVar != null) {
                    f(PaybillOfferUtil$ListType.NEW_NEXT_BEST_OFFER_LIST, this.f7584a, dVar);
                }
                return dVar;
            }
        } else if (!this.f7585c) {
            if (!arrayList.isEmpty()) {
                if (this.f7584a >= arrayList.size()) {
                    this.f7584a = arrayList.size() - 1;
                }
                Pair pairM2 = in.swiggy.android.instamart_widgets.di.a.m(this.f7584a, arrayList);
                zBooleanValue = ((Boolean) pairM2.f87263a).booleanValue();
                iIntValue = ((Number) pairM2.b).intValue();
                if (zBooleanValue) {
                    this.f7584a = iIntValue;
                    dVar2 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(iIntValue, arrayList);
                    if (dVar2 != null) {
                        f(PaybillOfferUtil$ListType.NEW_NEXT_BEST_OFFER_LIST, this.f7584a, dVar2);
                    }
                    return dVar2;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                int size2 = arrayList.size() - 1;
                this.f7584a = size2;
                dVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(size2, arrayList);
                if (dVar != null) {
                    f(PaybillOfferUtil$ListType.NEW_NEXT_BEST_OFFER_LIST, this.f7584a, dVar);
                }
                return dVar;
            }
        }
        this.f7585c = true;
        if (this.b >= arrayList2.size()) {
            this.b = 0;
        }
        Pair pairM3 = in.swiggy.android.instamart_widgets.di.a.m(this.b, arrayList2);
        boolean zBooleanValue2 = ((Boolean) pairM3.f87263a).booleanValue();
        int iIntValue2 = ((Number) pairM3.b).intValue();
        if (zBooleanValue2) {
            this.b = iIntValue2;
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar3 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(iIntValue2, arrayList2);
            if (dVar3 != null) {
                f(PaybillOfferUtil$ListType.NEW_LIST, this.b, dVar3);
            }
            return dVar3;
        }
        if (!arrayList.isEmpty()) {
            this.f7585c = false;
            this.f7584a = 0;
            return d();
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        if (this.b >= arrayList2.size()) {
            this.b = arrayList2.size() - 1;
        }
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar4 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.W(this.b, arrayList2);
        if (dVar4 != null) {
            f(PaybillOfferUtil$ListType.NEW_LIST, this.b, dVar4);
        }
        return dVar4;
    }

    public void f(PaybillOfferUtil$ListType paybillOfferUtil$ListType, int i2, in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar) {
        ((b0) this.f7587e).invoke(new in.swiggy.dls.componentkit.util.f(paybillOfferUtil$ListType, i2, dVar));
    }

    public d(ArrayList arrayList, ArrayList arrayList2, Function1 function1, b0 b0Var, a0 a0Var) {
        this.f7586d = function1;
        this.f7587e = b0Var;
        this.f7588f = a0Var;
        this.f7589g = arrayList;
        this.f7590h = arrayList2;
        this.f7585c = true;
    }

    public d() {
        this(true, VelocityTracker1D$Strategy.Impulse);
    }
}
