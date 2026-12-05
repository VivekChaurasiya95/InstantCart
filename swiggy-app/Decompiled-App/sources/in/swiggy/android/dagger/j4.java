package in.swiggy.android.dagger;

import android.animation.ObjectAnimator;
import android.os.Parcel;
import android.util.Property;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class j4 {
    public static /* synthetic */ boolean A(AtomicReferenceArray atomicReferenceArray, int i2, kotlinx.coroutines.scheduling.h hVar) {
        while (!atomicReferenceArray.compareAndSet(i2, hVar, null)) {
            if (atomicReferenceArray.get(i2) != hVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kotlinx.coroutines.channels.b bVar, kotlinx.coroutines.internal.r rVar, kotlinx.coroutines.channels.i iVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bVar, rVar, iVar)) {
            if (atomicReferenceFieldUpdater.get(bVar) != rVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kotlinx.coroutines.internal.c cVar, Object obj, kotlinx.coroutines.internal.c cVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, obj, cVar2)) {
            if (atomicReferenceFieldUpdater.get(cVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int D(int i2) {
        return (int) (4294967295L / (((long) i2) & 4294967295L));
    }

    public static long b(long j2, long j3, long j4, long j5) {
        return (j2 * j3) + j4 + j5;
    }

    public static ObjectAnimator c(DlsTextView dlsTextView, Property property, float[] fArr, long j2) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, fArr).setDuration(j2);
        duration.getClass();
        return duration;
    }

    public static ViewGroup.LayoutParams d(ImageCard imageCard, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.dls.imageloading.h hVar, String str) {
        hVar.getClass();
        gVar.getClass();
        str.getClass();
        return imageCard.getLayoutParams();
    }

    public static dagger.internal.e e(w1 w1Var, y0 y0Var, int i2) {
        return dagger.internal.b.b(new q4(w1Var, y0Var, i2, 21));
    }

    public static dagger.internal.e f(w1 w1Var, y1 y1Var, j6 j6Var, int i2) {
        return dagger.internal.b.b(new a6(w1Var, y1Var, j6Var, i2, 6));
    }

    public static dagger.internal.e g(w1 w1Var, w3 w3Var, r3 r3Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, w3Var, r3Var, i2, 13));
    }

    public static dagger.internal.e h(w1 w1Var, n4 n4Var, int i2) {
        return dagger.internal.b.b(new v3(w1Var, n4Var, i2, 25));
    }

    public static dagger.internal.e i(w1 w1Var, y4 y4Var, int i2) {
        return dagger.internal.b.b(new q4(w1Var, y4Var, i2, 4));
    }

    public static dagger.internal.e j(w1 w1Var, x5 x5Var, int i2) {
        return dagger.internal.b.b(new q4(w1Var, x5Var, i2, 23));
    }

    public static dagger.internal.e k(w1 w1Var, c6 c6Var, d6 d6Var, int i2) {
        return dagger.internal.b.b(new a6(w1Var, c6Var, d6Var, i2, 1));
    }

    public static String l(String str, Throwable th) {
        return str + th;
    }

    public static Throwable m(ClassNotFoundException classNotFoundException) {
        return new NoClassDefFoundError().initCause(classNotFoundException);
    }

    public static Iterator n(Parcel parcel, int i2, List list) {
        parcel.writeInt(i2);
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static org.bouncycastle.math.ec.m o(org.bouncycastle.math.ec.m mVar, org.bouncycastle.math.ec.m mVar2, org.bouncycastle.math.ec.m mVar3) {
        return mVar.o().a(mVar2).a(mVar3);
    }

    public static void p(int i2, int i3, org.bouncycastle.asn1.k kVar, HashMap map, Integer num) {
        map.put(num, new org.bouncycastle.pqc.crypto.xmss.m(i2, i3, kVar));
    }

    public static void q(Parcel parcel, int i2, Double d2) {
        parcel.writeInt(i2);
        parcel.writeDouble(d2.doubleValue());
    }

    public static void r(ObservableArrayList observableArrayList, int i2) {
        observableArrayList.subList(i2, observableArrayList.size()).clear();
    }

    public static void s(TextColor textColor, TextStyleV2 textStyleV2, String str, String str2, StringBuilder sb) {
        sb.append(textStyleV2);
        sb.append(str);
        sb.append(textColor);
        sb.append(str2);
    }

    public static void t(IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.imCart.listeners.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine) {
        iMProductWithAnalytics.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
    }

    public static void u(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
    }

    public static void v(StringBuilder sb, androidx.compose.ui.text.b1 b1Var, String str, androidx.compose.ui.text.b1 b1Var2, String str2) {
        sb.append(b1Var);
        sb.append(str);
        sb.append(b1Var2);
        sb.append(str2);
    }

    public static /* synthetic */ void w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kotlinx.coroutines.m1 m1Var, kotlinx.coroutines.s0 s0Var, kotlinx.coroutines.d1 d1Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(m1Var, s0Var, d1Var) && atomicReferenceFieldUpdater.get(m1Var) == s0Var) {
        }
    }

    public static /* synthetic */ void x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kotlinx.coroutines.internal.l lVar, kotlinx.coroutines.internal.l lVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(lVar, null, lVar2) && atomicReferenceFieldUpdater.get(lVar) == null) {
        }
    }

    public static boolean y(in.swiggy.android.payment.utility.juspay.model.a aVar, String str) {
        return Intrinsics.e(aVar.getValue().getAction(), str);
    }

    public static /* synthetic */ boolean z(AtomicReference atomicReference, Object obj) {
        while (!atomicReference.compareAndSet(null, obj)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }
}
