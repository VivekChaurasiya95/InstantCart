package androidx.camera.core.streamsharing;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w1;
import androidx.camera.core.internal.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final double f1890h = Math.sqrt(2.3703703703703702d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f1891a;
    public final Rational b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rational f1892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f1893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f1894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f1895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1896g;

    public b(v vVar, HashSet hashSet) {
        Size sizeE = q.e(vVar.e().b());
        u uVarH = vVar.h();
        j jVar = new j(uVarH, sizeE);
        this.f1896g = new HashMap();
        this.f1891a = sizeE;
        Rational rational = ((double) sizeE.getWidth()) / ((double) sizeE.getHeight()) > f1890h ? androidx.camera.core.impl.utils.b.f1548c : androidx.camera.core.impl.utils.b.f1547a;
        in.swiggy.android.instamart_widgets.di.b.s("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + sizeE + ") is " + rational + CLConstants.DOT_SALT_DELIMETER);
        this.b = rational;
        Rational rational2 = androidx.camera.core.impl.utils.b.f1547a;
        if (rational.equals(rational2)) {
            rational2 = androidx.camera.core.impl.utils.b.f1548c;
        } else if (!rational.equals(androidx.camera.core.impl.utils.b.f1548c)) {
            com.facebook.appevents.h.g(rational, "Invalid sensor aspect-ratio: ");
            throw null;
        }
        this.f1892c = rational2;
        this.f1895f = uVarH;
        this.f1893d = hashSet;
        this.f1894e = jVar;
    }

    public static Rect a(Size size, Size size2) {
        RectF rectF;
        RectF rectF2;
        Rational rationalG = g(size2);
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalG2 = g(size);
        if (rationalG.floatValue() == rationalG2.floatValue()) {
            rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
        } else {
            if (rationalG.floatValue() > rationalG2.floatValue()) {
                float f2 = width;
                float fFloatValue = f2 / rationalG.floatValue();
                float f3 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f2, fFloatValue + f3);
            } else {
                float f4 = height;
                float fFloatValue2 = rationalG.floatValue() * f4;
                float f5 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue2 + f5, f4);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static boolean c(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    public static Rational g(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final List b(w1 w1Var) {
        Rational rationalG;
        if (!this.f1893d.contains(w1Var)) {
            com.facebook.appevents.h.g(w1Var, "Invalid child config: ");
            return null;
        }
        HashMap map = this.f1896g;
        if (map.containsKey(w1Var)) {
            List list = (List) map.get(w1Var);
            Objects.requireNonNull(list);
            return list;
        }
        ArrayList<Size> arrayListB = this.f1894e.b(w1Var);
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Size size : arrayListB) {
            Iterator it = map2.keySet().iterator();
            do {
                if (!it.hasNext()) {
                    rationalG = null;
                    break;
                }
                rationalG = (Rational) it.next();
            } while (!androidx.camera.core.impl.utils.b.a(rationalG, size));
            if (rationalG != null) {
                Size size2 = (Size) map2.get(rationalG);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalG = g(size);
            }
            arrayList.add(size);
            map2.put(rationalG, size);
        }
        map.put(w1Var, arrayList);
        return arrayList;
    }

    public final boolean d(Rational rational, Size size) {
        Rational rational2 = this.b;
        if (rational2.equals(rational) || androidx.camera.core.impl.utils.b.a(rational, size)) {
            return false;
        }
        float fFloatValue = rational2.floatValue();
        float fFloatValue2 = rational.floatValue();
        Rational rationalG = androidx.camera.core.impl.utils.b.f1547a;
        if (!androidx.camera.core.impl.utils.b.a(rationalG, size)) {
            rationalG = androidx.camera.core.impl.utils.b.f1548c;
            if (!androidx.camera.core.impl.utils.b.a(rationalG, size)) {
                rationalG = g(size);
            }
        }
        float fFloatValue3 = rationalG.floatValue();
        if (fFloatValue == fFloatValue2 || fFloatValue2 == fFloatValue3) {
            return false;
        }
        if (fFloatValue > fFloatValue2) {
            return fFloatValue2 < fFloatValue3;
        }
        return fFloatValue2 > fFloatValue3;
    }

    public final ArrayList e(List list, boolean z) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = androidx.camera.core.impl.utils.b.f1547a;
        map.put(rational, new ArrayList());
        Rational rational2 = androidx.camera.core.impl.utils.b.f1548c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getHeight() > 0) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList = null;
                        break;
                    }
                    Rational rational3 = (Rational) it2.next();
                    if (androidx.camera.core.impl.utils.b.a(rational3, size)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalG = g(size);
                    arrayList2.add(rationalG);
                    map.put(rationalG, arrayList);
                }
                arrayList.add(size);
            }
        }
        ArrayList<Rational> arrayList3 = new ArrayList(map.keySet());
        Collections.sort(arrayList3, new a(g(this.f1891a), 0));
        ArrayList arrayList4 = new ArrayList();
        for (Rational rational4 : arrayList3) {
            if (!rational4.equals(androidx.camera.core.impl.utils.b.f1548c) && !rational4.equals(androidx.camera.core.impl.utils.b.f1547a)) {
                List list2 = (List) map.get(rational4);
                Objects.requireNonNull(list2);
                arrayList4.addAll(f(rational4, list2, z));
            }
        }
        return arrayList4;
    }

    public final ArrayList f(Rational rational, List list, boolean z) {
        ArrayList arrayList;
        ArrayList<Size> arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (androidx.camera.core.impl.utils.b.a(rational, size)) {
                arrayList2.add(size);
            }
        }
        Collections.sort(arrayList2, new androidx.camera.core.impl.utils.d(true));
        HashSet hashSet = new HashSet(arrayList2);
        Iterator it2 = this.f1893d.iterator();
        while (it2.hasNext()) {
            List<Size> listB = b((w1) it2.next());
            if (!z) {
                ArrayList arrayList3 = new ArrayList();
                for (Size size2 : listB) {
                    if (!d(rational, size2)) {
                        arrayList3.add(size2);
                    }
                }
                listB = arrayList3;
            }
            if (listB.isEmpty()) {
                return new ArrayList();
            }
            if (listB.isEmpty() || arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList4 = new ArrayList();
                for (Size size3 : arrayList2) {
                    Iterator it3 = listB.iterator();
                    while (it3.hasNext()) {
                        if (!c((Size) it3.next(), size3)) {
                            arrayList4.add(size3);
                            break;
                        }
                    }
                }
                arrayList2 = arrayList4;
            }
            if (listB.isEmpty() || arrayList2.isEmpty()) {
                arrayList = new ArrayList();
            } else {
                ArrayList<Size> arrayList5 = arrayList2.isEmpty() ? arrayList2 : new ArrayList(new LinkedHashSet(arrayList2));
                arrayList = new ArrayList();
                for (Size size4 : arrayList5) {
                    Iterator it4 = listB.iterator();
                    do {
                        if (!it4.hasNext()) {
                            arrayList.add(size4);
                            break;
                        }
                    } while (!c((Size) it4.next(), size4));
                }
                if (!arrayList.isEmpty()) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
            hashSet.retainAll(arrayList);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Size size5 : arrayList2) {
            if (!hashSet.contains(size5)) {
                arrayList6.add(size5);
            }
        }
        return arrayList6;
    }
}
