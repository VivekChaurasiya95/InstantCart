package com.moengage.core.internal.repository;

import android.content.Context;
import android.graphics.Typeface;
import android.location.Location;
import androidx.core.content.res.m;
import com.facebook.appevents.j;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.i;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.network.interceptors.v;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.text.Charsets;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class e implements in.swiggy.android.deeplinks.services.b, io.reactivex.functions.b {
    public static ByteString a(String str) {
        str.getClass();
        byte[] bArrA = okio.a.a(str);
        if (bArrA != null) {
            return new ByteString(bArrA);
        }
        return null;
    }

    public static ByteString b(String str) {
        if (str.length() % 2 != 0) {
            kotlinx.io.a.q("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (v.a(str.charAt(i3 + 1)) + (v.a(str.charAt(i3)) << 4));
        }
        return new ByteString(bArr);
    }

    public static ByteString d(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        ByteString byteString = new ByteString(bytes);
        byteString.f88813c = str;
        return byteString;
    }

    public static AddressTwoStepScreen1Configuration f(List list) {
        boolean zIsEmpty = list.isEmpty();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = "Home".toLowerCase(locale);
        lowerCase.getClass();
        boolean z = !list.contains(lowerCase);
        Locale locale2 = Locale.getDefault();
        locale2.getClass();
        String lowerCase2 = "Work".toLowerCase(locale2);
        lowerCase2.getClass();
        boolean z2 = !list.contains(lowerCase2);
        Locale locale3 = Locale.getDefault();
        locale3.getClass();
        String lowerCase3 = "Other".toLowerCase(locale3);
        lowerCase3.getClass();
        boolean z3 = !list.contains(lowerCase3);
        Locale locale4 = Locale.getDefault();
        locale4.getClass();
        String lowerCase4 = "Friends and Family".toLowerCase(locale4);
        lowerCase4.getClass();
        boolean z4 = false;
        boolean z5 = false;
        return new AddressTwoStepScreen1Configuration(false, z4, z5, "ofo-events-add-new-address", null, new AddressFormConfiguration(false, z4, z5, false, false, false, false, zIsEmpty, z, z2, z3, !list.contains(lowerCase4), false, 0, 12415, null), 384);
    }

    public static void g(e eVar, in.swiggy.android.base.services.uicomponent.a aVar) {
        in.swiggy.android.utils.c.n(aVar, new AddressTwoStepScreen1Configuration(false, false, true, "cart", null, null, 896), null);
    }

    public static ByteString h(int i2, byte[] bArr, int i3) {
        bArr.getClass();
        j.n(bArr.length, i2, i3);
        return new ByteString(u.j(i2, bArr, i3 + i2));
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        j.G(new OnErrorNotImplementedException((Throwable) obj));
    }

    public double c(in.swiggy.koordinates.core.e eVar, in.swiggy.koordinates.core.e eVar2) {
        eVar.getClass();
        eVar2.getClass();
        Location location = new Location("");
        location.setLatitude(eVar.f85061a);
        location.setLongitude(eVar.b);
        Location location2 = new Location("");
        location2.setLatitude(eVar2.f85061a);
        location2.setLongitude(eVar2.b);
        return location.distanceTo(location2);
    }

    public synchronized Typeface e(Context context, Font font) {
        try {
            context.getClass();
            font.getClass();
            Context applicationContext = context.getApplicationContext();
            try {
                switch (in.swiggy.android.commonsui.view.fonts.c.f32822a[font.ordinal()]) {
                    case 1:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32832l == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32832l = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_regular);
                        }
                        Typeface typeface = in.swiggy.android.commonsui.view.fonts.d.f32832l;
                        typeface.getClass();
                        return typeface;
                    case 2:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32824d == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32824d = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_medium);
                        }
                        Typeface typeface2 = in.swiggy.android.commonsui.view.fonts.d.f32824d;
                        typeface2.getClass();
                        return typeface2;
                    case 3:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32825e == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32825e = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_medium);
                        }
                        Typeface typeface3 = in.swiggy.android.commonsui.view.fonts.d.f32825e;
                        typeface3.getClass();
                        return typeface3;
                    case 4:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32826f == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32826f = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_bold);
                        }
                        Typeface typeface4 = in.swiggy.android.commonsui.view.fonts.d.f32826f;
                        typeface4.getClass();
                        return typeface4;
                    case 5:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32831k == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32831k = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_black);
                        }
                        Typeface typeface5 = in.swiggy.android.commonsui.view.fonts.d.f32831k;
                        typeface5.getClass();
                        return typeface5;
                    case 6:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32830j == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32830j = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_black);
                        }
                        Typeface typeface6 = in.swiggy.android.commonsui.view.fonts.d.f32830j;
                        typeface6.getClass();
                        return typeface6;
                    case 7:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32828h == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32828h = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_bold);
                        }
                        Typeface typeface7 = in.swiggy.android.commonsui.view.fonts.d.f32828h;
                        typeface7.getClass();
                        return typeface7;
                    case 8:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32827g == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32827g = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_regular);
                        }
                        Typeface typeface8 = in.swiggy.android.commonsui.view.fonts.d.f32827g;
                        typeface8.getClass();
                        return typeface8;
                    case 9:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32833m == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32833m = m.a(applicationContext, i.swiggy_icon_font);
                        }
                        Typeface typeface9 = in.swiggy.android.commonsui.view.fonts.d.f32833m;
                        typeface9.getClass();
                        return typeface9;
                    case 10:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32823c == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32823c = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_regular);
                        }
                        Typeface typeface10 = in.swiggy.android.commonsui.view.fonts.d.f32823c;
                        typeface10.getClass();
                        return typeface10;
                    case 11:
                        if (in.swiggy.android.commonsui.view.fonts.d.f32829i == null) {
                            in.swiggy.android.commonsui.view.fonts.d.f32829i = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_black);
                        }
                        Typeface typeface11 = in.swiggy.android.commonsui.view.fonts.d.f32829i;
                        typeface11.getClass();
                        return typeface11;
                    case 12:
                        if (in.swiggy.android.commonsui.view.fonts.d.n == null) {
                            in.swiggy.android.commonsui.view.fonts.d.n = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_black);
                        }
                        Typeface typeface12 = in.swiggy.android.commonsui.view.fonts.d.n;
                        typeface12.getClass();
                        return typeface12;
                    case 13:
                        if (in.swiggy.android.commonsui.view.fonts.d.o == null) {
                            in.swiggy.android.commonsui.view.fonts.d.o = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_bold);
                        }
                        Typeface typeface13 = in.swiggy.android.commonsui.view.fonts.d.o;
                        typeface13.getClass();
                        return typeface13;
                    case 14:
                        if (in.swiggy.android.commonsui.view.fonts.d.p == null) {
                            in.swiggy.android.commonsui.view.fonts.d.p = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_black);
                        }
                        Typeface typeface14 = in.swiggy.android.commonsui.view.fonts.d.p;
                        typeface14.getClass();
                        return typeface14;
                    case 15:
                        if (in.swiggy.android.commonsui.view.fonts.d.q == null) {
                            in.swiggy.android.commonsui.view.fonts.d.q = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_medium);
                        }
                        Typeface typeface15 = in.swiggy.android.commonsui.view.fonts.d.q;
                        typeface15.getClass();
                        return typeface15;
                    case 16:
                        if (in.swiggy.android.commonsui.view.fonts.d.r == null) {
                            in.swiggy.android.commonsui.view.fonts.d.r = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_regular);
                        }
                        Typeface typeface16 = in.swiggy.android.commonsui.view.fonts.d.r;
                        typeface16.getClass();
                        return typeface16;
                    case 17:
                        if (in.swiggy.android.commonsui.view.fonts.d.s == null) {
                            in.swiggy.android.commonsui.view.fonts.d.s = m.a(applicationContext, in.swiggy.android.dls.j.gilroy_medium);
                        }
                        Typeface typeface17 = in.swiggy.android.commonsui.view.fonts.d.s;
                        typeface17.getClass();
                        return typeface17;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } catch (Exception e2) {
                w.l("FontService", new Throwable("Exception:- " + e2.getMessage() + "\nFont name:- " + font.name()));
                Typeface typeface18 = Typeface.DEFAULT;
                typeface18.getClass();
                return typeface18;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
