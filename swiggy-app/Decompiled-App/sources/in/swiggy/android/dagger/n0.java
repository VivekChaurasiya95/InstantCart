package in.swiggy.android.dagger;

import android.os.Parcel;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class n0 {
    public static boolean A(InstamartProduct instamartProduct) {
        instamartProduct.getClass();
        return instamartProduct.getVariations().isEmpty();
    }

    public static /* synthetic */ boolean B(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }

    public static boolean C(String str, String str2) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return str2.equals(lowerCase);
    }

    public static /* synthetic */ boolean D(Optional optional) {
        return !optional.isPresent();
    }

    public static int a(DoTextInfoV2 doTextInfoV2, int i2, int i3) {
        return (doTextInfoV2.hashCode() + i2) * i3;
    }

    public static dagger.internal.e b(w1 w1Var, y0 y0Var, t4 t4Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, y0Var, t4Var, i2, 17));
    }

    public static dagger.internal.e c(w1 w1Var, y0 y0Var, d5 d5Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, y0Var, d5Var, i2, 24));
    }

    public static dagger.internal.e d(w1 w1Var, y0 y0Var, u5 u5Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, y0Var, u5Var, i2, 27));
    }

    public static dagger.internal.e e(w1 w1Var, g1 g1Var, int i2) {
        return dagger.internal.b.b(new k(w1Var, g1Var, i2, 14));
    }

    public static dagger.internal.e f(w1 w1Var, g1 g1Var, r0 r0Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, g1Var, r0Var, i2, 2));
    }

    public static dagger.internal.e g(w1 w1Var, j1 j1Var, y0 y0Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, j1Var, y0Var, i2, 7));
    }

    public static dagger.internal.e h(w1 w1Var, j1 j1Var, v2 v2Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, j1Var, v2Var, i2, 20));
    }

    public static dagger.internal.e i(w1 w1Var, c2 c2Var, p1 p1Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, c2Var, p1Var, i2, 10));
    }

    public static dagger.internal.e j(w1 w1Var, e2 e2Var, int i2) {
        return dagger.internal.b.b(new d2(w1Var, e2Var, i2));
    }

    public static dagger.internal.e k(w1 w1Var, e2 e2Var, h2 h2Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, e2Var, h2Var, i2, 13));
    }

    public static dagger.internal.e l(w1 w1Var, m3 m3Var, p2 p2Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, m3Var, p2Var, i2, 16));
    }

    public static dagger.internal.e m(w1 w1Var, m3 m3Var, c3 c3Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, m3Var, c3Var, i2, 26));
    }

    public static dagger.internal.e n(w1 w1Var, m3 m3Var, e3 e3Var, int i2) {
        return dagger.internal.b.b(new o0(w1Var, m3Var, e3Var, i2, 29));
    }

    public static dagger.internal.e o(w1 w1Var, m3 m3Var, i3 i3Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, m3Var, i3Var, i2, 2));
    }

    public static dagger.internal.e p(w1 w1Var, s3 s3Var, r3 r3Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, s3Var, r3Var, i2, 5));
    }

    public static dagger.internal.e q(w1 w1Var, z3 z3Var, d4 d4Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, z3Var, d4Var, i2, 11));
    }

    public static dagger.internal.e r(w1 w1Var, n4 n4Var, l4 l4Var, int i2) {
        return dagger.internal.b.b(new f3(w1Var, n4Var, l4Var, i2, 15));
    }

    public static dagger.internal.e s(w1 w1Var, p4 p4Var, int i2) {
        return dagger.internal.b.b(new q4(w1Var, p4Var, i2, 26));
    }

    public static dagger.internal.e t(w1 w1Var, g6 g6Var, h6 h6Var, int i2) {
        return dagger.internal.b.b(new a6(w1Var, g6Var, h6Var, i2, 4));
    }

    public static in.swiggy.android.discovery.services.d u(String str, String str2) {
        str.getClass();
        return new in.swiggy.android.discovery.services.d(str2);
    }

    public static in.swiggy.android.dodineoutwidgets.factories.a v(com.google.common.collect.n0 n0Var, Class cls, in.swiggy.android.widget.inlineFilters.utils.b bVar) {
        n0Var.b(cls, bVar);
        return new in.swiggy.android.dodineoutwidgets.factories.a(1);
    }

    public static StringBuilder w(String str, String str2, String str3, in.swiggy.android.widget.griddishfirst.view.di.a aVar, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(aVar);
        sb.append(str4);
        return sb;
    }

    public static ArrayList x(String str, String str2, String str3, String str4, HashMap map) {
        ArrayList arrayList = new ArrayList();
        map.remove(str);
        map.remove(str2);
        map.remove(str3);
        map.remove(str4);
        return arrayList;
    }

    public static void y(Parcel parcel, int i2, Float f2) {
        parcel.writeInt(i2);
        parcel.writeFloat(f2.floatValue());
    }

    public static void z(String str, String str2, String str3, String str4, HashMap map) {
        map.remove(str);
        map.remove(str2);
        map.remove(str3);
        map.remove(str4);
    }
}
