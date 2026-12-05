package in.swiggy.android.widget.griddishfirst.view.di;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.location.LocationManager;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.x;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.core.view.x0;
import com.airbnb.lottie.compose.s;
import com.google.android.gms.ads.y;
import com.google.android.material.datepicker.b0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.android.dw.schema.properties.j2;
import com.swiggy.android.dw.schema.properties.q6;
import com.swiggy.android.dw.schema.properties.r6;
import defpackage.w;
import in.swiggy.address.ui.addAddress.c;
import in.swiggy.address.ui.addAddress.d;
import in.swiggy.address.ui.addAddress.e;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.cappingsdk.core.b;
import in.swiggy.android.commonsui.bindingadapters.p;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.landing.utils.SlideDirection;
import in.swiggy.android.feature.landing.utils.SlideType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupOrderCartItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.widget.presearchquery.compose.f0;
import in.swiggy.android.widget.rig.compose.f1;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.io.i;
import kotlinx.io.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.util.DigestFactory;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f73099a;

    public static b A(Context context) {
        b bVar;
        context.getClass();
        synchronized (q.a(b.class)) {
            try {
                if (b.f30854f == null) {
                    b bVar2 = new b();
                    Object applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof in.swiggy.android.cappingsdk.core.a)) {
                        throw new IllegalStateException("Capping SDK is not initialized properly. Declare configuration using CappingConfigurationProvider in Application class ");
                    }
                    dagger.a aVar = ((CommonAppApplication) ((in.swiggy.android.cappingsdk.core.a) applicationContext)).C;
                    if (aVar == null) {
                        Intrinsics.l("cappingSDKConfig");
                        throw null;
                    }
                    Object obj = aVar.get();
                    obj.getClass();
                    bVar2.b(context, (in.swiggy.android.cappingsdk.config.a) obj);
                    b.f30854f = bVar2;
                }
                bVar = b.f30854f;
                bVar.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r2 == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static in.swiggy.address.ui.addAddress.b B(Context context) {
        context.getClass();
        boolean z = androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
        boolean z2 = androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
        boolean z3 = z && z2;
        Object systemService = context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        boolean zIsProviderEnabled = locationManager != null ? locationManager.isProviderEnabled("gps") : false;
        if (!z3 || !zIsProviderEnabled) {
            if (!z3) {
                if (z || z2) {
                    return e.f28865a;
                }
                if (!z3) {
                    return d.f28864a;
                }
            }
            return c.f28863a;
        }
        return in.swiggy.address.ui.addAddress.a.f28862a;
    }

    public static String C(long j2, Locale locale) {
        AtomicReference atomicReference = b0.f22070a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j2));
    }

    public static final boolean D(MenuItemInCart menuItemInCart) {
        menuItemInCart.getClass();
        Map<String, Variation> map = menuItemInCart.mVariants;
        boolean zE = true;
        if (map != null) {
            Iterator<Variation> it = map.values().iterator();
            while (it.hasNext()) {
                zE &= Intrinsics.e(it.next().e(), MenuItem.VEG);
            }
        }
        HashMap<String, List<Addon>> map2 = menuItemInCart.mAddons;
        if (map2 != null) {
            Iterator<List<Addon>> it2 = map2.values().iterator();
            while (it2.hasNext()) {
                Iterator<Addon> it3 = it2.next().iterator();
                while (it3.hasNext()) {
                    zE &= Intrinsics.e(it3.next().b(), MenuItem.VEG);
                }
            }
        }
        return zE;
    }

    public static final d0 E(View view) {
        view.getClass();
        Object tag = view.getTag(j.view_scope);
        if (tag != null) {
            if (tag instanceof d0) {
                return (d0) tag;
            }
            LogInstrumentation.e("ViewScope", "check why the value of KEY_VIEW_SCOPE is ".concat(tag.getClass().getName()));
        }
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        in.swiggy.android.commonsui.view.util.a aVar = new in.swiggy.android.commonsui.view.util.a(g.c(w1VarD, m.f88127a.f87714d));
        view.setTag(j.view_scope, aVar);
        WeakHashMap weakHashMap = x0.f10008a;
        if (!view.isAttachedToWindow()) {
            androidx.compose.ui.unit.a.v("Creating a CoroutineScope before ", view.getClass().getName(), " attaches to a window. Coroutine jobs won't be canceled if the view has never been attached to a window.", "ViewScope");
        }
        view.addOnAttachStateChangeListener(new p(1, view, aVar));
        return aVar;
    }

    public static String F(long j2, Locale locale) {
        AtomicReference atomicReference = b0.f22070a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j2));
    }

    public static boolean G(int i2, List list) {
        int size = list.size();
        for (int i3 = i2 + 1; i3 < size; i3++) {
            in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) list.get(i3);
            if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b)) {
                if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a)) {
                    androidx.work.impl.model.p.j();
                    break;
                }
                String lowerCase = ((in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar).f79773a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (!lowerCase.equals("ul") && !lowerCase.equals("ol") && H(z.c(cVar))) {
                    return true;
                }
            } else {
                if (StringsKt.u0(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a).toString().length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean H(List list) {
        boolean zH;
        List<in.swiggy.dls.common_component_kit.util.htmlparser.c> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (in.swiggy.dls.common_component_kit.util.htmlparser.c cVar : list2) {
                if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b)) {
                    if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a)) {
                        androidx.work.impl.model.p.j();
                        break;
                    }
                    zH = H(((in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar).b);
                } else {
                    zH = StringsKt.u0(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a).toString().length() > 0;
                }
                if (zH) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int I(int i2, int i3, int i4, int i5, int i6) {
        q6 q6Var = r6.Companion;
        q6Var.getClass();
        if (i2 != 1) {
            q6Var.getClass();
            i3 = i2 == 3 ? i4 - i5 : w.a(i4, i3, 2, i3) - (i5 / 2);
        }
        return i6 + i3;
    }

    public static SpannableStringBuilder J(String str, Context context, in.swiggy.dls.do_component_kit.utils.e eVar) {
        str.getClass();
        try {
            ArrayList arrayListB = new androidx.compose.foundation.lazy.staggeredgrid.j(str, 14).B();
            in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
            in.swiggy.dls.do_component_kit.utils.b bVar = new in.swiggy.dls.do_component_kit.utils.b();
            bVar.f83262a = 0;
            ArrayList<in.swiggy.dls.do_component_kit.utils.c> arrayList = new ArrayList();
            N(arrayListB, eVar2, bVar, arrayList, eVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(eVar2.a(context));
            for (in.swiggy.dls.do_component_kit.utils.c cVar : arrayList) {
                int i2 = cVar.b;
                int i3 = cVar.f83264c;
                if (i2 < i3 && i3 <= spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(cVar.f83263a, cVar.b, i3, 33);
                }
            }
            return spannableStringBuilder;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e2);
            if (eVar != null) {
                eVar.a(e2);
            }
            in.swiggy.android.dls.span.e eVar3 = new in.swiggy.android.dls.span.e();
            eVar3.i(str);
            return eVar3.a(context);
        } catch (OutOfMemoryError e3) {
            in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e3);
            in.swiggy.android.dls.span.e eVar4 = new in.swiggy.android.dls.span.e();
            eVar4.i(str);
            return eVar4.a(context);
        }
    }

    public static void K(com.afollestad.materialdialogs.b bVar, TextView textView, CharSequence charSequence, int i2, Typeface typeface, Integer num, Float f2, int i3) {
        AppCompatActivity appCompatActivity = bVar.f13902k;
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        if ((i3 & 32) != 0) {
            num = null;
        }
        textView.getClass();
        if (charSequence == null) {
            appCompatActivity.getClass();
            if (i2 == 0) {
                charSequence = null;
            } else {
                charSequence = appCompatActivity.getResources().getText(i2);
                charSequence.getClass();
            }
        }
        if (charSequence == null) {
            textView.setVisibility(8);
            return;
        }
        Object parent = textView.getParent();
        if (parent == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
        ((View) parent).setVisibility(0);
        textView.setVisibility(0);
        textView.setText(charSequence);
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        com.afollestad.materialdialogs.utils.b.b(textView, appCompatActivity, num);
        textView.setTextSize(0, f2.floatValue());
    }

    public static void L() {
        CKToolTipType cKToolTipType = CKToolTipType.HANDPICKED;
    }

    public static void M(List list, in.swiggy.android.dls.span.e eVar, in.swiggy.dls.do_component_kit.utils.b bVar, in.swiggy.dls.do_component_kit.utils.e eVar2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) it.next();
            if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                String strP = p(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a, eVar2);
                eVar.i(strP);
                eVar.h(TextStyleV2.BODY1_NEUTRAL_BOLD);
                bVar.f83262a = strP.length() + bVar.f83262a;
            } else {
                if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.dls.common_component_kit.util.htmlparser.a aVar = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar;
                List list2 = aVar.b;
                String lowerCase = aVar.f79773a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 98) {
                    if (iHashCode != 112) {
                        if (iHashCode == 3152 && lowerCase.equals("br")) {
                            k(eVar, bVar);
                        } else {
                            M(list2, eVar, bVar, eVar2);
                        }
                    } else if (lowerCase.equals("p")) {
                        M(list2, eVar, bVar, eVar2);
                    } else {
                        M(list2, eVar, bVar, eVar2);
                    }
                } else if (lowerCase.equals("b")) {
                    M(list2, eVar, bVar, eVar2);
                } else {
                    M(list2, eVar, bVar, eVar2);
                }
            }
        }
    }

    public static void N(List list, in.swiggy.android.dls.span.e eVar, in.swiggy.dls.do_component_kit.utils.b bVar, ArrayList arrayList, in.swiggy.dls.do_component_kit.utils.e eVar2) {
        Iterator it;
        int i2;
        Iterator it2;
        Iterator it3 = list.iterator();
        int i3 = 0;
        int i4 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) next;
            if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                String strP = p(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a, eVar2);
                eVar.i(strP);
                bVar.f83262a = strP.length() + bVar.f83262a;
                it = it3;
                i2 = i3;
            } else {
                if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.dls.common_component_kit.util.htmlparser.a aVar = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar;
                List list2 = aVar.b;
                String lowerCase = aVar.f79773a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode == 98) {
                    it = it3;
                    i2 = i3;
                    if (lowerCase.equals("b")) {
                        M(list2, eVar, bVar, eVar2);
                    } else {
                        N(list2, eVar, bVar, arrayList, eVar2);
                    }
                } else if (iHashCode == 112) {
                    it = it3;
                    if (lowerCase.equals("p")) {
                        i2 = 0;
                        if (i4 > 0 && H(list.subList(0, i4))) {
                            eVar.i("\n\n");
                            bVar.f83262a += 2;
                        }
                        N(list2, eVar, bVar, arrayList, eVar2);
                        if (i4 < list.size() - 1 && G(i4, list)) {
                            k(eVar, bVar);
                        }
                    } else {
                        i2 = 0;
                        N(list2, eVar, bVar, arrayList, eVar2);
                    }
                } else if (iHashCode != 3152) {
                    if (iHashCode == 3453) {
                        it = it3;
                        if (lowerCase.equals("li")) {
                            O(aVar, eVar, bVar, arrayList, eVar2);
                        }
                        i2 = 0;
                        N(list2, eVar, bVar, arrayList, eVar2);
                    } else if (iHashCode == 3735 && lowerCase.equals("ul")) {
                        if (H(list.subList(i3, i4))) {
                            k(eVar, bVar);
                            l(eVar, bVar, arrayList);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list2) {
                            in.swiggy.dls.common_component_kit.util.htmlparser.c cVar2 = (in.swiggy.dls.common_component_kit.util.htmlparser.c) obj;
                            if (cVar2 instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                                if (StringsKt.u0(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar2).f79774a).toString().length() > 0) {
                                }
                            } else if (!(cVar2 instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a)) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            arrayList2.add(obj);
                        }
                        int i6 = i3;
                        for (Object obj2 : arrayList2) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                a0.p();
                                throw null;
                            }
                            in.swiggy.dls.common_component_kit.util.htmlparser.c cVar3 = (in.swiggy.dls.common_component_kit.util.htmlparser.c) obj2;
                            if (cVar3 instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a) {
                                in.swiggy.dls.common_component_kit.util.htmlparser.a aVar2 = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar3;
                                it2 = it3;
                                String lowerCase2 = aVar2.f79773a.toLowerCase(Locale.ROOT);
                                lowerCase2.getClass();
                                if (lowerCase2.equals("li")) {
                                    O(aVar2, eVar, bVar, arrayList, eVar2);
                                    if (i6 < arrayList2.size() - 1) {
                                        k(eVar, bVar);
                                        l(eVar, bVar, arrayList);
                                    }
                                } else {
                                    N(z.c(cVar3), eVar, bVar, arrayList, eVar2);
                                }
                            } else {
                                it2 = it3;
                                N(z.c(cVar3), eVar, bVar, arrayList, eVar2);
                            }
                            i6 = i7;
                            it3 = it2;
                        }
                        it = it3;
                        if (G(i4, list)) {
                            k(eVar, bVar);
                            l(eVar, bVar, arrayList);
                        }
                    } else {
                        it = it3;
                        i2 = i3;
                        N(list2, eVar, bVar, arrayList, eVar2);
                    }
                    i2 = 0;
                } else {
                    it = it3;
                    if (lowerCase.equals("br")) {
                        k(eVar, bVar);
                        i2 = 0;
                    }
                    i2 = 0;
                    N(list2, eVar, bVar, arrayList, eVar2);
                }
            }
            i3 = i2;
            i4 = i5;
            it3 = it;
        }
    }

    public static void O(in.swiggy.dls.common_component_kit.util.htmlparser.a aVar, in.swiggy.android.dls.span.e eVar, in.swiggy.dls.do_component_kit.utils.b bVar, ArrayList arrayList, in.swiggy.dls.do_component_kit.utils.e eVar2) {
        androidx.compose.ui.text.android.style.b bVar2 = new androidx.compose.ui.text.android.style.b(1);
        int i2 = bVar.f83262a;
        for (in.swiggy.dls.common_component_kit.util.htmlparser.c cVar : aVar.b) {
            if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b) {
                String strP = p(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a, eVar2);
                eVar.i(strP);
                bVar.f83262a = strP.length() + bVar.f83262a;
            } else {
                if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.dls.common_component_kit.util.htmlparser.a aVar2 = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar;
                List list = aVar2.b;
                String lowerCase = aVar2.f79773a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 98) {
                    if (iHashCode != 112) {
                        if (iHashCode == 3152 && lowerCase.equals("br")) {
                            k(eVar, bVar);
                        } else {
                            N(list, eVar, bVar, arrayList, eVar2);
                        }
                    } else if (lowerCase.equals("p")) {
                        N(list, eVar, bVar, arrayList, eVar2);
                    } else {
                        N(list, eVar, bVar, arrayList, eVar2);
                    }
                } else if (lowerCase.equals("b")) {
                    M(list, eVar, bVar, eVar2);
                } else {
                    N(list, eVar, bVar, arrayList, eVar2);
                }
            }
        }
        int i3 = bVar.f83262a;
        if (i2 < i3) {
            arrayList.add(new in.swiggy.dls.do_component_kit.utils.c(bVar2, i2, i3));
        }
    }

    public static final void P(k kVar, Function1 function1) {
        kVar.getClass();
        function1.getClass();
        kotlinx.io.b bVarC = kVar.c();
        if (bVarC.g()) {
            com.google.gson.internal.c.t("Buffer is empty");
            return;
        }
        i iVar = bVarC.f88431a;
        iVar.getClass();
        byte[] bArr = iVar.f88446a;
        int i2 = iVar.b;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, iVar.f88447c - i2);
        byteBufferWrap.getClass();
        function1.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        if (iPosition != 0) {
            if (iPosition < 0) {
                defpackage.e.f("Returned negative read bytes count");
            } else if (iPosition <= iVar.b()) {
                bVarC.skip(iPosition);
            } else {
                defpackage.e.f("Returned too many bytes");
            }
        }
    }

    public static final void Q(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, in.swiggy.android.repositories.cart.impl.a aVar) {
        in.swiggy.android.tejas.commons.oldapi.models.menu.b bVar;
        LinkedHashMap<String, LinkedHashMap<String, ComboItemInCart>> linkedHashMap3 = aVar.f62754a.b;
        linkedHashMap3.getClass();
        Iterator<Map.Entry<String, LinkedHashMap<String, ComboItemInCart>>> it = linkedHashMap3.entrySet().iterator();
        while (it.hasNext()) {
            LinkedHashMap<String, ComboItemInCart> value = it.next().getValue();
            value.getClass();
            for (Map.Entry<String, ComboItemInCart> entry : value.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
                for (MenuItemInCart menuItemInCart : entry.getValue().getComboItems()) {
                    menuItemInCart.x(entry.getValue().getQuantity());
                    List<in.swiggy.android.tejas.commons.oldapi.models.menu.b> list = menuItemInCart.comboInfoContainer;
                    if (list != null && (bVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.b) CollectionsKt.firstOrNull(list)) != null) {
                        bVar.d(entry.getValue().getQuantity());
                    }
                    if (linkedHashMap2.containsKey(menuItemInCart.i())) {
                        MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap2.get(menuItemInCart.i());
                        if (menuItemInCart2 != null && (!Intrinsics.e(menuItemInCart2.comboId, menuItemInCart.comboId) || !Intrinsics.e(menuItemInCart2.comboHash, menuItemInCart.comboHash))) {
                            menuItemInCart2.x(menuItemInCart.p() + menuItemInCart2.p());
                            List<in.swiggy.android.tejas.commons.oldapi.models.menu.b> list2 = menuItemInCart2.comboInfoContainer;
                            List<in.swiggy.android.tejas.commons.oldapi.models.menu.b> list3 = menuItemInCart.comboInfoContainer;
                            list3.getClass();
                            list2.add((in.swiggy.android.tejas.commons.oldapi.models.menu.b) CollectionsKt.firstOrNull(list3));
                        }
                    } else {
                        linkedHashMap2.put(menuItemInCart.i(), menuItemInCart);
                    }
                }
            }
        }
    }

    public static final void R(View view, in.swiggy.android.mvvm.utils.e eVar) {
        view.getClass();
        eVar.getClass();
        Context context = view.getContext();
        context.getClass();
        in.swiggy.android.mvvm.utils.d dVar = eVar.f57953a;
        int iE = androidx.core.graphics.b.e(in.swiggy.android.widget.instamart.grid.di.a.l(context, dVar.f57952a), dVar.b);
        Context context2 = view.getContext();
        context2.getClass();
        in.swiggy.android.mvvm.utils.d dVar2 = eVar.b;
        view.setBackground(new GradientDrawable(eVar.f57954c, new int[]{iE, androidx.core.graphics.b.e(in.swiggy.android.widget.instamart.grid.di.a.l(context2, dVar2.f57952a), dVar2.b)}));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c A[PHI: r9
  0x007c: PHI (r9v21 float) = (r9v19 float), (r9v27 float) binds: [B:35:0x0092, B:26:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 A[PHI: r9
  0x00b7: PHI (r9v7 float) = (r9v5 float), (r9v14 float) binds: [B:47:0x00c7, B:40:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    public static void S(View view, SlideDirection slideDirection, SlideType slideType, long j2) {
        float height;
        float height2;
        float f2;
        float width;
        float width2;
        view.getClass();
        slideDirection.getClass();
        slideType.getClass();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        SlideType slideType2 = SlideType.HIDE;
        if ((slideType == slideType2 && (slideDirection == SlideDirection.RIGHT || slideDirection == SlideDirection.DOWN)) || (slideType == SlideType.SHOW && (slideDirection == SlideDirection.LEFT || slideDirection == SlideDirection.UP))) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = view.getContext().getSystemService("window");
            systemService.getClass();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            iArr[0] = i2;
            iArr[1] = i3;
        }
        int i4 = in.swiggy.android.feature.landing.utils.a.f49322a[slideDirection.ordinal()];
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i4 == 1) {
            if (slideType == slideType2) {
                height = 0.0f;
            } else {
                height = view.getHeight() + iArr[1];
            }
            if (slideType == slideType2) {
                height2 = (view.getHeight() + iArr[1]) * (-1.0f);
            } else {
                height2 = 0.0f;
            }
            f2 = height2;
            width = 0.0f;
        } else if (i4 != 2) {
            if (i4 == 3) {
                if (slideType == slideType2) {
                    width2 = 0.0f;
                } else {
                    width2 = (view.getWidth() + iArr[0]) * 1.0f;
                }
                if (slideType == slideType2) {
                    width = (view.getWidth() + iArr[0]) * (-1.0f);
                } else {
                    width = 0.0f;
                }
            } else {
                if (i4 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                if (slideType == slideType2) {
                    width2 = 0.0f;
                } else {
                    width2 = (view.getWidth() + iArr[0]) * (-1.0f);
                }
                if (slideType == slideType2) {
                    width = (view.getWidth() + iArr[0]) * 1.0f;
                } else {
                    width = 0.0f;
                }
            }
            f2 = 0.0f;
            f3 = width2;
            height = 0.0f;
        } else {
            if (slideType == slideType2) {
                height = 0.0f;
            } else {
                height = (view.getHeight() + iArr[1]) * (-1.0f);
            }
            if (slideType == slideType2) {
                height2 = (view.getHeight() + iArr[1]) * 1.0f;
            } else {
                height2 = 0.0f;
            }
            f2 = height2;
            width = 0.0f;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(f3, width, height, f2);
        translateAnimation.setDuration(j2);
        translateAnimation.setAnimationListener(new in.swiggy.android.feature.landing.utils.b(slideType, view));
        view.startAnimation(translateAnimation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    public static final void T(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, in.swiggy.android.repositories.cart.impl.a aVar) {
        int i2;
        ArrayList arrayListC;
        ArrayList arrayListC2;
        ArrayList arrayListC3;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ComboItemInCart comboItemInCart = (ComboItemInCart) linkedHashMap2.get(entry.getKey());
            Integer numValueOf = null;
            Integer numValueOf2 = (comboItemInCart == null || (arrayListC3 = comboItemInCart.getComboItems()) == null) ? null : Integer.valueOf(arrayListC3.size());
            ComboItemInCart comboItemInCart2 = (ComboItemInCart) linkedHashMap.get(entry.getKey());
            if (Intrinsics.e(numValueOf2, (comboItemInCart2 == null || (arrayListC2 = comboItemInCart2.getComboItems()) == null) ? null : Integer.valueOf(arrayListC2.size()))) {
                ComboItemInCart comboItemInCart3 = (ComboItemInCart) linkedHashMap2.get(entry.getKey());
                if (comboItemInCart3 != null && (arrayListC = comboItemInCart3.getComboItems()) != null) {
                    numValueOf = Integer.valueOf(arrayListC.size());
                }
                if (numValueOf != null) {
                    i2 = ((ComboItemInCart) entry.getValue()).getQuantity();
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            for (MenuItemInCart menuItemInCart : ((ComboItemInCart) entry.getValue()).getComboItems()) {
                if (menuItemInCart.p() > i2) {
                    aVar.updateCompoundMenuItem(menuItemInCart.m(), menuItemInCart.p() - i2, menuItemInCart.mAddons, menuItemInCart.mVariants, "", menuItemInCart.k());
                }
                menuItemInCart.x(i2);
            }
            if (i2 > 0) {
                aVar.updateComboItemInCart((ComboItemInCart) entry.getValue(), i2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0392  */
    /* JADX WARN: Code duplicated, block: B:103:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:106:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x0124  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:74:0x0190  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01af  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0201  */
    /* JADX WARN: Code duplicated, block: B:87:0x026e  */
    /* JADX WARN: Code duplicated, block: B:89:0x027a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:93:0x02dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0332  */
    /* JADX WARN: Code duplicated, block: B:97:0x033e A[ADDED_TO_REGION] */
    public static final void a(in.swiggy.dls.componentkit.checkbox.a aVar, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.m mVar, int i2, int i3) {
        boolean z2;
        boolean z3;
        i0 i0Var;
        boolean z4;
        y1 y1VarW;
        boolean z5;
        Object objU;
        w0 w0Var;
        h1 h1Var;
        Object objU2;
        Object objU3;
        h1 h1Var2;
        View view;
        int i4;
        int i5;
        int i6;
        boolean z6;
        boolean z7;
        boolean zI;
        Object objU4;
        androidx.compose.ui.g gVar;
        Function0 function0;
        Object objU5;
        h1 h1Var3;
        Object objU6;
        h1 h1Var4;
        Object objU7;
        h1 h1Var5;
        boolean zBooleanValue;
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.w wVar;
        boolean z8;
        boolean z9;
        float f2;
        com.airbnb.lottie.compose.j jVar;
        boolean z10 = aVar.f80248a;
        Float fValueOf = Float.valueOf(0.2f);
        Float fValueOf2 = Float.valueOf(1.0f);
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(380537190);
        int i7 = (i0Var2.g(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i7 |= i0Var2.g(qVar) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i7 |= i0Var2.h(z2) ? 256 : 128;
            }
            if ((i7 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i7 & 1, z3)) {
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                objU = i0Var2.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = com.airbnb.lottie.compose.a.c(z10, i0Var2);
                }
                h1Var = (h1) objU;
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = t.p(Boolean.TRUE);
                    i0Var2.t0(objU3);
                }
                h1Var2 = (h1) objU3;
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                view.setHapticFeedbackEnabled(true);
                if (z5) {
                    i4 = in.swiggy.dls.componentkit.k.check20_im;
                } else {
                    i4 = in.swiggy.dls.componentkit.k.check20;
                }
                i5 = i4;
                if (z5) {
                    i6 = in.swiggy.dls.componentkit.k.uncheck20_im;
                } else {
                    i6 = in.swiggy.dls.componentkit.k.uncheck20;
                }
                int i9 = i6;
                DlsCheckBoxSize dlsCheckBoxSize = aVar.f80250d;
                z6 = aVar.b;
                androidx.compose.ui.q qVarO = n2.o(qVar, t(dlsCheckBoxSize, i0Var2));
                boolean z11 = aVar.b;
                if ((i7 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | i0Var2.i(view);
                objU4 = i0Var2.U();
                if (zI || objU4 == w0Var) {
                    g1 g1Var = new g1(aVar, view, h1Var, h1Var2, 17);
                    i0Var2.t0(g1Var);
                    objU4 = g1Var;
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarO, lVar, null, z11, null, null, (Function0) objU4, 24);
                gVar = androidx.compose.ui.b.f6882e;
                z0 z0VarD = r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarI);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, f.f7794d);
                objU5 = i0Var2.U();
                if (objU5 == w0Var) {
                    objU5 = t.p(new com.airbnb.lottie.compose.q(i5));
                    i0Var2.t0(objU5);
                }
                h1Var3 = (h1) objU5;
                objU6 = i0Var2.U();
                if (objU6 == w0Var) {
                    objU6 = t.p(fValueOf2);
                    i0Var2.t0(objU6);
                }
                h1Var4 = (h1) objU6;
                objU7 = i0Var2.U();
                if (objU7 == w0Var) {
                    objU7 = t.p(new com.airbnb.lottie.compose.j(3));
                    i0Var2.t0(objU7);
                }
                h1Var5 = (h1) objU7;
                zBooleanValue = ((Boolean) h1Var2.getValue()).booleanValue();
                nVar = androidx.compose.ui.n.b;
                wVar = androidx.compose.foundation.layout.w.f3660a;
                if (zBooleanValue) {
                    i0Var2.j0(-1522243719);
                    h1Var3.setValue(new com.airbnb.lottie.compose.q(i5));
                    if (z6) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.2f;
                    }
                    h1Var4.setValue(Float.valueOf(f2));
                    if (z10) {
                        jVar = new com.airbnb.lottie.compose.j(1.0f, 1.0f);
                    } else {
                        jVar = new com.airbnb.lottie.compose.j(0.01f, 0.1f);
                    }
                    h1Var5.setValue(jVar);
                    z8 = true;
                    i(com.airbnb.lottie.compose.c.g((s) h1Var3.getValue(), null, i0Var2, 0, 62).getValue(), ((Number) h1Var4.getValue()).floatValue(), (com.airbnb.lottie.compose.j) h1Var5.getValue(), aVar.f80250d, wVar.a(nVar, gVar), i0Var2, 0);
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    z8 = true;
                    i0Var.j0(-1521574925);
                    if (((Boolean) h1Var.getValue()).booleanValue() && !z6) {
                        i0Var.j0(-1521575297);
                        h1Var3.setValue(new com.airbnb.lottie.compose.q(i5));
                        h1Var4.setValue(fValueOf);
                        h1Var5.setValue(new com.airbnb.lottie.compose.j(0.01f, 0.1f));
                        z9 = false;
                        i(com.airbnb.lottie.compose.c.g((s) h1Var3.getValue(), null, i0Var, 0, 62).getValue(), ((Number) h1Var4.getValue()).floatValue(), (com.airbnb.lottie.compose.j) h1Var5.getValue(), aVar.f80250d, wVar.a(nVar, gVar), i0Var, 0);
                        i0Var.s(false);
                    } else if (!((Boolean) h1Var.getValue()).booleanValue() && !z6) {
                        i0Var.j0(-1521013980);
                        h1Var3.setValue(new com.airbnb.lottie.compose.q(i5));
                        h1Var4.setValue(fValueOf);
                        h1Var5.setValue(new com.airbnb.lottie.compose.j(1.0f, 1.0f));
                        z9 = false;
                        i(com.airbnb.lottie.compose.c.g((s) h1Var3.getValue(), null, i0Var, 0, 62).getValue(), ((Number) h1Var4.getValue()).floatValue(), (com.airbnb.lottie.compose.j) h1Var5.getValue(), aVar.f80250d, wVar.a(nVar, gVar), i0Var, 0);
                        i0Var.s(false);
                    } else if (((Boolean) h1Var.getValue()).booleanValue() && z6) {
                        i0Var.j0(-1520457468);
                        h1Var3.setValue(new com.airbnb.lottie.compose.q(i9));
                        h1Var4.setValue(fValueOf2);
                        h1Var5.setValue(new com.airbnb.lottie.compose.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                        z9 = false;
                        i(com.airbnb.lottie.compose.c.g((s) h1Var3.getValue(), null, i0Var, 0, 62).getValue(), ((Number) h1Var4.getValue()).floatValue(), (com.airbnb.lottie.compose.j) h1Var5.getValue(), aVar.f80250d, wVar.a(nVar, gVar), i0Var, 0);
                        i0Var.s(false);
                    } else {
                        if (((Boolean) h1Var.getValue()).booleanValue() || !z6) {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        } else {
                            i0Var.j0(-1519902010);
                            h1Var3.setValue(new com.airbnb.lottie.compose.q(i5));
                            h1Var4.setValue(fValueOf2);
                            h1Var5.setValue(new com.airbnb.lottie.compose.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                            z9 = false;
                            i(com.airbnb.lottie.compose.c.g((s) h1Var3.getValue(), null, i0Var, 0, 62).getValue(), ((Number) h1Var4.getValue()).floatValue(), (com.airbnb.lottie.compose.j) h1Var5.getValue(), aVar.f80250d, wVar.a(nVar, gVar), i0Var, 0);
                        }
                        i0Var.s(z9);
                    }
                    i0Var.s(z9);
                }
                i0Var.s(z8);
                z4 = z5;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.m(aVar, qVar, z4, i2, i3, 4);
            }
        }
        i7 |= 384;
        z2 = z;
        if ((i7 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i7 & 1, z3)) {
            if (i8 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            objU = i0Var2.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = com.airbnb.lottie.compose.a.c(z10, i0Var2);
            }
            h1Var = (h1) objU;
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU2;
            objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = t.p(Boolean.TRUE);
                i0Var2.t0(objU3);
            }
            h1Var2 = (h1) objU3;
            view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            view.setHapticFeedbackEnabled(true);
            if (z5) {
                i4 = in.swiggy.dls.componentkit.k.check20_im;
            } else {
                i4 = in.swiggy.dls.componentkit.k.check20;
            }
            i5 = i4;
            if (z5) {
                i6 = in.swiggy.dls.componentkit.k.uncheck20_im;
            } else {
                i6 = in.swiggy.dls.componentkit.k.uncheck20;
            }
            int i10 = i6;
            DlsCheckBoxSize dlsCheckBoxSize2 = aVar.f80250d;
            z6 = aVar.b;
            androidx.compose.ui.q qVarO2 = n2.o(qVar, t(dlsCheckBoxSize2, i0Var2));
            boolean z12 = aVar.b;
            if ((i7 & 14) == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zI = z7 | i0Var2.i(view);
            objU4 = i0Var2.U();
            if (zI) {
                g1 g1Var2 = new g1(aVar, view, h1Var, h1Var2, 17);
                i0Var2.t0(g1Var2);
                objU4 = g1Var2;
            } else {
                g1 g1Var3 = new g1(aVar, view, h1Var, h1Var2, 17);
                i0Var2.t0(g1Var3);
                objU4 = g1Var3;
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarO2, lVar2, null, z12, null, null, (Function0) objU4, 24);
            gVar = androidx.compose.ui.b.f6882e;
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarI2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, f.f7794d);
            objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = t.p(new com.airbnb.lottie.compose.q(i5));
                i0Var2.t0(objU5);
            }
            h1Var3 = (h1) objU5;
            objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = t.p(fValueOf2);
                i0Var2.t0(objU6);
            }
            h1Var4 = (h1) objU6;
            objU7 = i0Var2.U();
            if (objU7 == w0Var) {
                objU7 = t.p(new com.airbnb.lottie.compose.j(3));
                i0Var2.t0(objU7);
            }
            h1Var5 = (h1) objU7;
            zBooleanValue = ((Boolean) h1Var2.getValue()).booleanValue();
            nVar = androidx.compose.ui.n.b;
            wVar = androidx.compose.foundation.layout.w.f3660a;
            if (zBooleanValue) {
                i0Var2.j0(-1522243719);
                h1Var3.setValue(new com.airbnb.lottie.compose.q(i5));
                if (z6) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                h1Var4.setValue(Float.valueOf(f2));
                if (z10) {
                    jVar = new com.airbnb.lottie.compose.j(0.01f, 0.1f);
                } else {
                    jVar = new com.airbnb.lottie.compose.j(1.0f, 1.0f);
                }
                h1Var5.setValue(jVar);
                z8 = true;
                i(com.airbnb.lottie.compose.c.g((s) h1Var3.getValue(), null, i0Var2, 0, 62).getValue(), ((Number) h1Var4.getValue()).floatValue(), (com.airbnb.lottie.compose.j) h1Var5.getValue(), aVar.f80250d, wVar.a(nVar, gVar), i0Var2, 0);
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                z8 = true;
                i0Var.j0(-1521574925);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    if (!((Boolean) h1Var.getValue()).booleanValue()) {
                        if (((Boolean) h1Var.getValue()).booleanValue()) {
                            if (((Boolean) h1Var.getValue()).booleanValue()) {
                                z9 = false;
                                i0Var.j0(-1525249758);
                            } else {
                                z9 = false;
                                i0Var.j0(-1525249758);
                            }
                            i0Var.s(z9);
                        } else {
                            if (((Boolean) h1Var.getValue()).booleanValue()) {
                                z9 = false;
                                i0Var.j0(-1525249758);
                            } else {
                                z9 = false;
                                i0Var.j0(-1525249758);
                            }
                            i0Var.s(z9);
                        }
                    } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                        if (((Boolean) h1Var.getValue()).booleanValue()) {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        } else {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        }
                        i0Var.s(z9);
                    } else {
                        if (((Boolean) h1Var.getValue()).booleanValue()) {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        } else {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        }
                        i0Var.s(z9);
                    }
                } else if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        if (((Boolean) h1Var.getValue()).booleanValue()) {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        } else {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        }
                        i0Var.s(z9);
                    } else {
                        if (((Boolean) h1Var.getValue()).booleanValue()) {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        } else {
                            z9 = false;
                            i0Var.j0(-1525249758);
                        }
                        i0Var.s(z9);
                    }
                } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        z9 = false;
                        i0Var.j0(-1525249758);
                    } else {
                        z9 = false;
                        i0Var.j0(-1525249758);
                    }
                    i0Var.s(z9);
                } else {
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        z9 = false;
                        i0Var.j0(-1525249758);
                    } else {
                        z9 = false;
                        i0Var.j0(-1525249758);
                    }
                    i0Var.s(z9);
                }
                i0Var.s(z9);
            }
            i0Var.s(z8);
            z4 = z5;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z4 = z2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.m(aVar, qVar, z4, i2, i3, 4);
        }
    }

    public static final void b(in.swiggy.dls.componentkit.checkbox.a aVar, androidx.compose.ui.q qVar, in.swiggy.dls.componentkit.checkbox.c cVar, androidx.compose.runtime.m mVar, int i2) {
        long j2;
        DlsCheckBoxSize dlsCheckBoxSize = aVar.f80250d;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1660091828);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i4 = i3 | (i0Var.g(cVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            view.setHapticFeedbackEnabled(true);
            boolean z = aVar.f80248a;
            androidx.compose.ui.q qVarO = n2.o(qVar, u(dlsCheckBoxSize, i0Var));
            boolean z2 = aVar.b;
            boolean zI = ((i4 & 14) == 4) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.filter.badge.compose.b(27, aVar, view);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarO, lVar, null, z2, null, null, (Function0) objU2, 24);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.dls.componentkit.f.dls_ck_ic_checkbox_checked : in.swiggy.dls.componentkit.f.dls_ck_ic_dropdown_checkbox_unchecked, i0Var, 0);
            String str = z ? "Checked" : "Unchecked";
            androidx.compose.ui.q qVarO2 = n2.o(androidx.compose.ui.n.b, t(dlsCheckBoxSize, i0Var));
            if (aVar.b) {
                j2 = z ? cVar.f80253a : cVar.b;
            } else {
                j2 = cVar.f80254c;
            }
            k1.b(cVarA0, str, qVarO2, j2, i0Var, 8, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(aVar, qVar, cVar, i2, 5);
        }
    }

    public static final void c(in.swiggy.android.dls.compose.filterchip.model.d dVar, boolean z, androidx.compose.ui.q qVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        CardThemeColor cardThemeColor;
        CardThemeColor cardThemeColor2;
        androidx.compose.ui.q qVar3;
        Haptic haptic2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-457490443);
        int i5 = i2 | (i0Var.g(dVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i5 |= i0Var.h(z) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i5 | (i0Var.g(qVar2) ? 256 : 128);
        }
        int i7 = i4 | 1797120;
        if ((599187 & i7) == 599186 && i0Var.I()) {
            i0Var.c0();
            haptic2 = haptic;
            qVar3 = qVar2;
        } else {
            androidx.compose.ui.q qVar4 = i6 != 0 ? androidx.compose.ui.n.b : qVar2;
            Haptic haptic3 = Haptic.Weak;
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            i0Var.s(false);
            h1 h1VarB = androidx.compose.foundation.interaction.e.b((androidx.compose.foundation.interaction.l) objU, i0Var);
            androidx.compose.animation.core.i0 i0VarH = u1.h(null, i0Var, 1);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jM1 = wVar.m1();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.animation.f.f(i0VarH, jM1, wVar2.x1(), androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(800, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Reverse), i0Var);
            boolean zBooleanValue = ((Boolean) h1VarB.getValue()).booleanValue();
            i0Var.j0(-1633490746);
            int i8 = i7 & 112;
            boolean zH = i0Var.h(zBooleanValue) | (i8 == 32);
            Object objU2 = i0Var.U();
            if (zH || objU2 == w0Var) {
                if (z) {
                    cardThemeColor = CardThemeColor.COLOR_BORDER_SELECTED;
                } else {
                    cardThemeColor = ((Boolean) h1VarB.getValue()).booleanValue() ? CardThemeColor.COLOR_BORDER_SECONDARY : CardThemeColor.COLOR_BORDER_TERTIARY;
                }
                objU2 = cardThemeColor;
                i0Var.t0(objU2);
            }
            CardThemeColor cardThemeColor3 = (CardThemeColor) objU2;
            i0Var.s(false);
            boolean zBooleanValue2 = ((Boolean) h1VarB.getValue()).booleanValue();
            i0Var.j0(-1633490746);
            boolean zH2 = i0Var.h(zBooleanValue2) | (i8 == 32);
            Object objU3 = i0Var.U();
            if (zH2 || objU3 == w0Var) {
                if (((Boolean) h1VarB.getValue()).booleanValue()) {
                    cardThemeColor2 = CardThemeColor.COLOR_BACKGROUND_OVERLAY_LIGHT;
                } else {
                    cardThemeColor2 = z ? CardThemeColor.COLOR_BACKGROUND_SELECTED : CardThemeColor.COLOR_BACKGROUND_QUATERNARY;
                }
                objU3 = cardThemeColor2;
                i0Var.t0(objU3);
            }
            i0Var.s(false);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, h.filter_chip_corner_radius));
            float fJ = kotlin.jvm.internal.m.j(i0Var, h.card_stroke);
            i0Var.j0(-1561601129);
            long jI0 = u.i0(cardThemeColor3, i0Var);
            i0Var.s(false);
            i0Var = i0Var;
            androidx.compose.ui.q qVar5 = qVar4;
            u.b(qVar5, fVarB, u.i0((CardThemeColor) objU3, i0Var), 0L, com.facebook.appevents.j.a(jI0, fJ), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(1114673457, new in.swiggy.android.dls.compose.filterchip.i(z, dVar, view, haptic3, 0), i0Var), i0Var, ((i7 >> 6) & 14) | 1572864, 40);
            qVar3 = qVar5;
            haptic2 = haptic3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new x(dVar, z, qVar3, haptic2, i2, i3);
        }
    }

    public static final void d(in.swiggy.android.dls.compose.filterchip.model.e eVar, in.swiggy.android.dls.compose.filterchip.model.b bVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1729949873);
        if ((((i0Var.g(eVar) ? 32 : 16) | i2 | (i0Var.g(bVar) ? 256 : 128)) & 147) == 146 && i0Var.I()) {
            i0Var.c0();
        } else {
            androidx.compose.ui.graphics.i iVar = new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S((Drawable) eVar.b.invoke(kotlin.jvm.internal.m.s0((Context) i0Var.k(AndroidCompositionLocals_androidKt.b))), 0, 0, 7));
            float fJ = kotlin.jvm.internal.m.j(i0Var, h.spacing_small);
            i0Var.j0(329497000);
            String str = bVar.f44266d;
            float fJ2 = (str == null || StringsKt.T(str)) ? kotlin.jvm.internal.m.j(i0Var, h.spacing_small) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            k1.a(iVar, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(new v2(androidx.compose.ui.b.f6888k)), 0L, i0Var, 48, 8);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(eVar, bVar, i2, 1);
        }
    }

    public static final void e(String str, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        float fJ;
        float fJ2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-902760905);
        int i3 = (i0Var.g(str) ? 32 : 16) | i2 | (i0Var.h(z) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else if (str != null) {
            TextStyle textStyle = TextStyle.BODY2_MEDIUM;
            TextColor textColor = z2 ? TextColor.TEXT_COLOR_BUTTON_SELECTED : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            if (z) {
                i0Var.j0(1733365348);
                fJ = kotlin.jvm.internal.m.j(i0Var, h.spacing_x_small);
                i0Var.s(false);
            } else {
                i0Var.j0(1733368130);
                fJ = kotlin.jvm.internal.m.j(i0Var, h.spacing_small);
                i0Var.s(false);
            }
            float f2 = fJ;
            if (z2) {
                i0Var.j0(1733371396);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, h.spacing_x_small);
                i0Var.s(false);
            } else {
                i0Var.j0(1733374178);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, h.spacing_small);
                i0Var.s(false);
            }
            com.facebook.internal.x.f(str, textStyle, textColor, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(new v2(androidx.compose.ui.b.f6888k)), 0, null, 0, false, null, false, i0Var, 48, 1008);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.h(i2, 0, str, z, z2);
        }
    }

    public static final void f(in.swiggy.android.dls.compose.filterchip.model.d dVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        h1 h1Var;
        String str;
        boolean z2;
        in.swiggy.android.dls.compose.filterchip.model.b bVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-511526189);
        int i4 = i2 | (i0Var.g(dVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if ((i4 & 147) == 146 && i0Var.I()) {
            i0Var.c0();
        } else {
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            i0Var.s(false);
            in.swiggy.android.commons.utils.c cVar = dVar.f44273a;
            int i5 = 6;
            if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.a) {
                i0Var.j0(-332474477);
                in.swiggy.android.dls.compose.filterchip.model.a aVar = (in.swiggy.android.dls.compose.filterchip.model.a) cVar;
                aVar.getClass();
                i0Var.j0(-1950385465);
                i0Var.s(false);
                str = aVar.f44265d;
                i0Var.s(false);
                i3 = i4;
                h1Var = h1Var2;
                i5 = 6;
            } else if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.b) {
                i0Var.j0(-331820625);
                in.swiggy.android.dls.compose.filterchip.model.b bVar2 = (in.swiggy.android.dls.compose.filterchip.model.b) cVar;
                in.swiggy.android.widget.multisizemxn.item.n nVar = bVar2.f44267e;
                if (nVar instanceof in.swiggy.android.dls.compose.filterchip.model.e) {
                    i0Var.j0(-331793779);
                    d((in.swiggy.android.dls.compose.filterchip.model.e) bVar2.f44267e, bVar2, i0Var, 6);
                    h1Var2.setValue(Boolean.TRUE);
                    i0Var.s(false);
                    i3 = i4;
                    h1Var = h1Var2;
                    z2 = false;
                    bVar = bVar2;
                } else {
                    if (!(nVar instanceof in.swiggy.android.dls.compose.filterchip.model.f)) {
                        throw w.y(-1950366333, i0Var, false);
                    }
                    i0Var.j0(-331642406);
                    in.swiggy.android.widget.multisizemxn.item.n nVar2 = bVar2.f44267e;
                    float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).l0() * 24.0f;
                    coil.request.i iVar = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                    in.swiggy.android.dls.compose.filterchip.model.f fVar = (in.swiggy.android.dls.compose.filterchip.model.f) nVar2;
                    iVar.f13340c = fVar.f44277c.b(kotlin.math.c.b(fL0), 0, fVar.b);
                    iVar.d(true);
                    coil.request.k kVarB = iVar.b();
                    i0Var.j0(-1950347250);
                    i0Var.s(false);
                    i0Var.j0(-1950345138);
                    i0Var.s(false);
                    float fJ = kotlin.jvm.internal.m.j(i0Var, h.spacing_small);
                    i0Var.j0(-1950337172);
                    String str2 = bVar2.f44266d;
                    float fJ2 = (str2 == null || StringsKt.T(str2)) ? kotlin.jvm.internal.m.j(i0Var, h.spacing_small) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i0Var.s(false);
                    androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(new v2(androidx.compose.ui.b.f6888k));
                    i0Var.j0(5004770);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new androidx.compose.foundation.text.n(29, h1Var2);
                        i0Var.t0(objU2);
                    }
                    i0Var.s(false);
                    i3 = i4;
                    h1Var = h1Var2;
                    z2 = false;
                    bVar = bVar2;
                    coil.compose.l.b(kVarB, null, qVarThen, null, null, null, (Function1) objU2, null, null, null, null, i0Var, 12582960, 0, 16224);
                    i0Var.s(false);
                }
                str = bVar.f44266d;
                i0Var.s(z2);
            } else {
                i3 = i4;
                h1Var = h1Var2;
                i5 = 6;
                if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.model.c)) {
                    throw w.y(-1950387741, i0Var, false);
                }
                i0Var.j0(-330621297);
                i0Var.s(false);
                str = ((in.swiggy.android.dls.compose.filterchip.model.c) cVar).f44270d;
            }
            e(str, ((Boolean) h1Var.getValue()).booleanValue(), z, i0Var, i5 | ((i3 << 3) & 7168));
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.activeOrder.a(i2, z, dVar, 5);
        }
    }

    public static final void g(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(628771841);
        if ((i2 & 3) == 2 && i0Var.I()) {
            i0Var.c0();
        } else {
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                in.swiggy.android.accounts.utils.b.b = bVar;
            }
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, h.spacing_small), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11).then(new v2(androidx.compose.ui.b.f6888k)), IconColor.TEXT_COLOR_BUTTON_SELECTED, false, i0Var, 3120, 16);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 25);
        }
    }

    public static final void h(Function0 function0, f0 f0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1345880375);
        int i3 = i2 | (i0Var.i(function0) ? 4 : 2) | (i0Var.i(f0Var) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jR0 = wVar.r0();
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(3, h1Var);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarB = j1.b(qVar, (Function1) objU2);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(i4);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarB, (Function1) objU3);
            int i5 = (i0Var.f(jR0) ? 1 : 0) | (i0Var.i(f0Var) ? 1 : 0) | ((i3 & 14) != 4 ? 0 : 1);
            Object objU4 = i0Var.U();
            if (i5 != 0 || objU4 == w0Var) {
                androidx.compose.foundation.z zVar = new androidx.compose.foundation.z(jR0, f0Var, function0, h1Var, 4);
                i0Var.t0(zVar);
                objU4 = zVar;
            }
            r.a(androidx.compose.ui.draw.h.c(qVarH, (Function1) objU4), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(function0, f0Var, qVar, i2, 2);
        }
    }

    public static final void i(com.airbnb.lottie.j jVar, float f2, com.airbnb.lottie.compose.j jVar2, DlsCheckBoxSize dlsCheckBoxSize, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        DlsCheckBoxSize dlsCheckBoxSize2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-980033480);
        int i3 = i2 | (i0Var.i(jVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.g(jVar2) ? 256 : 128) | (i0Var.e(dlsCheckBoxSize.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            dlsCheckBoxSize2 = dlsCheckBoxSize;
            com.airbnb.lottie.compose.c.b(jVar, y.j(n2.o(qVar, u(dlsCheckBoxSize2, i0Var)), f2), false, jVar2, 1, true, null, false, i0Var, 102236160 | (i3 & 14) | ((i3 << 6) & 57344), 0, 4193964);
        } else {
            dlsCheckBoxSize2 = dlsCheckBoxSize;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.r(jVar, f2, jVar2, dlsCheckBoxSize2, qVar, i2, 4);
        }
    }

    public static final com.swiggy.android.dw.renderer.view.utils.i j(j2 j2Var) {
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        int i2 = (int) (j2Var.b * f2);
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setBounds(0, 0, i2, i2);
        return new com.swiggy.android.dw.renderer.view.utils.i(colorDrawable, j2Var.f26194c, (int) (j2Var.f26195d * f2));
    }

    public static void k(in.swiggy.android.dls.span.e eVar, in.swiggy.dls.do_component_kit.utils.b bVar) {
        eVar.i("\n");
        bVar.f83262a++;
    }

    public static void l(in.swiggy.android.dls.span.e eVar, in.swiggy.dls.do_component_kit.utils.b bVar, ArrayList arrayList) {
        int i2 = bVar.f83262a;
        eVar.i("\n");
        int i3 = bVar.f83262a + 1;
        bVar.f83262a = i3;
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(0.7f);
        if (i2 < i3) {
            arrayList.add(new in.swiggy.dls.do_component_kit.utils.c(relativeSizeSpan, i2, i3));
        }
    }

    public static final void m(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, GroupOrderCartItem groupOrderCartItem, ArrayList arrayList, MenuItem menuItem) {
        MenuComboItem menuComboItemD;
        menuItem.getClass();
        Integer numM = groupOrderCartItem.getQuantity();
        int iIntValue = numM != null ? numM.intValue() : 0;
        Iterator it = arrayList.iterator();
        MenuItemInCart menuItemInCart = null;
        while (it.hasNext()) {
            in.swiggy.android.tejas.commons.oldapi.models.menu.b bVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.b) it.next();
            MenuItemInCart menuItemInCart2 = new MenuItemInCart();
            ComboItemInCart comboItemInCart = (ComboItemInCart) linkedHashMap2.get(bVar.a());
            if (comboItemInCart == null || (menuComboItemD = comboItemInCart.getItem()) == null) {
                ComboItemInCart comboItemInCart2 = (ComboItemInCart) linkedHashMap.get(bVar.a());
                menuComboItemD = comboItemInCart2 != null ? comboItemInCart2.getItem() : null;
            }
            if (menuComboItemD != null) {
                MenuItem menuItem2 = new MenuItem();
                int i2 = 0;
                int i3 = 0;
                for (Object obj : menuComboItemD.getItems()) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    ListingMenuItem listingMenuItem = (ListingMenuItem) obj;
                    if (Intrinsics.e(listingMenuItem.getMenuItem().mId, String.valueOf(groupOrderCartItem.getMenuItemId()))) {
                        menuItem2 = listingMenuItem.getMenuItem();
                        i3 = i2;
                    }
                    i2 = i4;
                }
                menuItem2.mId = String.valueOf(groupOrderCartItem.getMenuItemId());
                menuItem2.mAddonGroups = menuItem.mAddonGroups;
                menuItem2.mVariants = menuItem.mVariants;
                menuItem2.mVariantsV2 = menuItem.mVariantsV2;
                menuItem2.mRewardType = menuItem.mRewardType;
                menuItem2.isStrikeThrough = menuItem.isStrikeThrough;
                menuItem2.defaultVariantCombinationFinalPrice = menuItem.defaultVariantCombinationFinalPrice;
                menuItem2.variantsV2PriceInRupees = menuItem.variantsV2PriceInRupees;
                if (groupOrderCartItem.getMBasePrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    menuItem2.D(groupOrderCartItem.getMBasePrice());
                }
                menuItemInCart2.A(groupOrderCartItem.getMSubtotal());
                menuItemInCart2.B(groupOrderCartItem.getMSubtotalDiscount());
                menuItemInCart2.v(menuItem2);
                menuItemInCart2.u(groupOrderCartItem.getMFinalPrice());
                menuItemInCart2.comboId = bVar.b();
                menuItemInCart2.comboHash = bVar.a();
                menuItemInCart2.x(bVar.c());
                menuItemInCart2.comboInfoContainer.add(bVar);
                menuItemInCart2.D(groupOrderCartItem.a(menuItem.mAddonGroups));
                menuItemInCart2.E(groupOrderCartItem.o(null, null));
                if (comboItemInCart == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(menuItemInCart2);
                    comboItemInCart = new ComboItemInCart(bVar.b(), Integer.MAX_VALUE, menuComboItemD, arrayList2);
                } else if (comboItemInCart.getComboItems().size() > i3) {
                    comboItemInCart.getComboItems().add(i3, menuItemInCart2);
                } else {
                    comboItemInCart.getComboItems().add(menuItemInCart2);
                }
                iIntValue -= menuItemInCart2.p();
                if (iIntValue < 0) {
                    menuItemInCart2.x(menuItemInCart2.p() + iIntValue);
                    iIntValue = 0;
                }
                if (comboItemInCart.getQuantity() > menuItemInCart2.p()) {
                    comboItemInCart.k(menuItemInCart2.p());
                }
                linkedHashMap2.put(bVar.a(), comboItemInCart);
                menuItemInCart = menuItemInCart2;
            }
        }
        if (iIntValue <= 0 || menuItemInCart == null) {
            return;
        }
        menuItemInCart.x(menuItemInCart.p() + iIntValue);
    }

    public static final long n(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        Resources resources = (Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c);
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
        return androidx.compose.ui.graphics.i0.b(resources.getColor(i2, theme));
    }

    public static final MenuItemInCart o(CartItem cartItem, LinkedHashMap linkedHashMap, in.swiggy.android.commons.utils.gson.b bVar) {
        MenuItem menuItem;
        MenuItemInCart menuItemInCart = new MenuItemInCart();
        MenuItem menuItem2 = new MenuItem();
        String str = cartItem.q;
        String str2 = cartItem.f65052e;
        menuItem2.mName = str;
        Long l2 = cartItem.b;
        String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(cartItem.a(menuItem2.mAddonGroups), String.valueOf(l2), cartItem.e(null, null));
        if (linkedHashMap.containsKey(strA)) {
            MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap.get(strA);
            if (menuItemInCart2 == null || (menuItem = menuItemInCart2.m()) == null) {
                menuItem = new MenuItem();
            }
            if (Intrinsics.e(menuItem.mRewardType, str2)) {
                menuItem2 = menuItem;
            }
        }
        List list = cartItem.f65059l;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((AddonGroup) bVar.a(((kotlinx.serialization.json.l) it.next()).toString(), AddonGroup.class));
            }
            menuItem2.mAddonGroups = arrayList;
        }
        kotlinx.serialization.json.l lVar = cartItem.f65060m;
        if (lVar != null) {
            String strValueOf = String.valueOf(lVar);
            if (strValueOf.length() > 0) {
                menuItem2.mVariants = (Variants) bVar.a(strValueOf, Variants.class);
            }
        }
        kotlinx.serialization.json.l lVar2 = cartItem.n;
        if (lVar2 != null) {
            String strValueOf2 = String.valueOf(lVar2);
            if (strValueOf2.length() > 0) {
                menuItem2.mVariantsV2 = (VariantsV2) bVar.a(strValueOf2, VariantsV2.class);
            }
        }
        menuItem2.offerIds = cartItem.s;
        String str3 = cartItem.r;
        if (str3 == null) {
            str3 = "";
        }
        menuItem2.cartContext = str3;
        menuItem2.mId = String.valueOf(l2);
        menuItem2.mRewardType = str2;
        menuItem2.mFreebieType = cartItem.f65053f;
        menuItem2.isStrikeThrough = Boolean.valueOf(cartItem.o);
        menuItem2.defaultVariantCombinationFinalPrice = Double.valueOf(cartItem.p);
        menuItem2.itemOfferCartMeta = cartItem.t;
        menuItemInCart.A(cartItem.f65057j);
        menuItemInCart.B(cartItem.f65058k);
        double d2 = cartItem.f65055h;
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            menuItem2.D(d2);
        }
        menuItemInCart.v(menuItem2);
        menuItemInCart.u(cartItem.f65056i);
        Integer num = cartItem.f65049a;
        menuItemInCart.x(num != null ? num.intValue() : 0);
        menuItemInCart.D(cartItem.a(menuItem2.mAddonGroups));
        menuItemInCart.E(cartItem.e(null, null));
        return menuItemInCart;
    }

    public static String p(String str, final in.swiggy.dls.do_component_kit.utils.e eVar) {
        final int i2 = 0;
        try {
            final int i3 = 1;
            return new Regex("&#[xX]([0-9a-fA-F]+);").g(new Regex("&#(\\d+);").g(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(kotlin.text.x.t(str, "&amp;", "&", false), "&lt;", "<", false), "&gt;", ">", false), "&quot;", "\"", false), "&#39;", "'", false), "&nbsp;", " ", false), new Function1() { // from class: in.swiggy.dls.do_component_kit.utils.a
                /* JADX WARN: Code duplicated, block: B:27:0x007e A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:19:0x004f, B:21:0x005f, B:24:0x006b, B:27:0x007e), top: B:35:0x004f }] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String value;
                    String value2;
                    int i4 = i2;
                    e eVar2 = eVar;
                    MatchResult matchResult = (MatchResult) obj;
                    switch (i4) {
                        case 0:
                            matchResult.getClass();
                            try {
                                Integer intOrNull = StringsKt.toIntOrNull((String) matchResult.a().get(1));
                                if (intOrNull != null) {
                                    int iIntValue = intOrNull.intValue();
                                    if (!Character.isValidCodePoint(iIntValue) || iIntValue == 0) {
                                        value = matchResult.getValue();
                                    } else {
                                        char[] chars = Character.toChars(intOrNull.intValue());
                                        chars.getClass();
                                        value = new String(chars);
                                    }
                                } else {
                                    value = matchResult.getValue();
                                }
                                return value;
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e2);
                                if (eVar2 != null) {
                                    eVar2.a(e2);
                                }
                                return matchResult.getValue();
                            }
                        default:
                            matchResult.getClass();
                            try {
                                int i5 = Integer.parseInt((String) matchResult.a().get(1), CharsKt.checkRadix(16));
                                if (!Character.isValidCodePoint(i5) || i5 == 0) {
                                    value2 = matchResult.getValue();
                                } else {
                                    char[] chars2 = Character.toChars(i5);
                                    chars2.getClass();
                                    value2 = new String(chars2);
                                }
                                return value2;
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e3);
                                if (eVar2 != null) {
                                    eVar2.a(e3);
                                }
                                return matchResult.getValue();
                            }
                    }
                }
            }), new Function1() { // from class: in.swiggy.dls.do_component_kit.utils.a
                /* JADX WARN: Code duplicated, block: B:27:0x007e A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:19:0x004f, B:21:0x005f, B:24:0x006b, B:27:0x007e), top: B:35:0x004f }] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String value;
                    String value2;
                    int i4 = i3;
                    e eVar2 = eVar;
                    MatchResult matchResult = (MatchResult) obj;
                    switch (i4) {
                        case 0:
                            matchResult.getClass();
                            try {
                                Integer intOrNull = StringsKt.toIntOrNull((String) matchResult.a().get(1));
                                if (intOrNull != null) {
                                    int iIntValue = intOrNull.intValue();
                                    if (!Character.isValidCodePoint(iIntValue) || iIntValue == 0) {
                                        value = matchResult.getValue();
                                    } else {
                                        char[] chars = Character.toChars(intOrNull.intValue());
                                        chars.getClass();
                                        value = new String(chars);
                                    }
                                } else {
                                    value = matchResult.getValue();
                                }
                                return value;
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e2);
                                if (eVar2 != null) {
                                    eVar2.a(e2);
                                }
                                return matchResult.getValue();
                            }
                        default:
                            matchResult.getClass();
                            try {
                                int i5 = Integer.parseInt((String) matchResult.a().get(1), CharsKt.checkRadix(16));
                                if (!Character.isValidCodePoint(i5) || i5 == 0) {
                                    value2 = matchResult.getValue();
                                } else {
                                    char[] chars2 = Character.toChars(i5);
                                    chars2.getClass();
                                    value2 = new String(chars2);
                                }
                                return value2;
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e3);
                                if (eVar2 != null) {
                                    eVar2.a(e3);
                                }
                                return matchResult.getValue();
                            }
                    }
                }
            });
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DineoutCustomHtmlParser", e2);
            if (eVar != null) {
                eVar.a(e2);
            }
            return String.valueOf(Html.fromHtml(str, 0));
        }
    }

    public static final int q(int i2, CharSequence charSequence) {
        int length = charSequence.length();
        while (i2 < length) {
            if (charSequence.charAt(i2) == '\n') {
                return i2;
            }
            i2++;
        }
        return charSequence.length();
    }

    public static final int r(int i2, CharSequence charSequence) {
        while (i2 > 0) {
            if (charSequence.charAt(i2 - 1) == '\n') {
                return i2;
            }
            i2--;
        }
        return 0;
    }

    public static in.swiggy.android.tejas.feature.order.model.network.serialized.a s(String str) {
        Object failure;
        str.getClass();
        Object objA = null;
        try {
            kotlin.k kVar = Result.b;
            objA = kotlin.jvm.internal.m.t().a(str, in.swiggy.android.tejas.feature.order.model.network.serialized.a.class);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            FirebaseCrashlytics.getInstance().recordException(thA);
        }
        return (in.swiggy.android.tejas.feature.order.model.network.serialized.a) objA;
    }

    public static final float t(DlsCheckBoxSize dlsCheckBoxSize, androidx.compose.runtime.m mVar) {
        int i2 = in.swiggy.dls.componentkit.checkbox.b.f80252a[dlsCheckBoxSize.ordinal()];
        if (i2 == 1) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(1993860559);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_size16_checkbox_parent_box_size);
            i0Var.s(false);
            return fJ;
        }
        if (i2 != 2) {
            throw w.y(1993859331, (i0) mVar, false);
        }
        i0 i0Var2 = (i0) mVar;
        i0Var2.j0(1993863791);
        float fJ2 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_size20_checkbox_parent_box_size);
        i0Var2.s(false);
        return fJ2;
    }

    public static final float u(DlsCheckBoxSize dlsCheckBoxSize, androidx.compose.runtime.m mVar) {
        int i2 = in.swiggy.dls.componentkit.checkbox.b.f80252a[dlsCheckBoxSize.ordinal()];
        if (i2 == 1) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(1818076215);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_size16_checkbox);
            i0Var.s(false);
            return fJ;
        }
        if (i2 != 2) {
            throw w.y(1818074971, (i0) mVar, false);
        }
        i0 i0Var2 = (i0) mVar;
        i0Var2.j0(1818078935);
        float fJ2 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_size20_checkbox);
        i0Var2.s(false);
        return fJ2;
    }

    public static final String v(MenuItemInCart menuItemInCart) {
        menuItemInCart.getClass();
        Map<String, Variation> map = menuItemInCart.mVariants;
        String strM = "";
        if (map != null) {
            for (Variation variation : map.values()) {
                if (com.bumptech.glide.d.e0(variation.mName)) {
                    strM = w.m(strM, variation.mName, ", ");
                }
            }
        }
        HashMap<String, List<Addon>> map2 = menuItemInCart.mAddons;
        if (map2 != null) {
            Iterator<List<Addon>> it = map2.values().iterator();
            while (it.hasNext()) {
                for (Addon addon : it.next()) {
                    if (com.bumptech.glide.d.e0(addon.mName)) {
                        strM = w.m(strM, addon.mName, ", ");
                    }
                }
            }
        }
        int iU = StringsKt.U(6, strM, ", ");
        return iU != -1 ? strM.substring(0, iU) : strM;
    }

    public static String w(long j2) {
        Calendar calendarE = b0.e();
        Calendar calendarF = b0.f(null);
        calendarF.setTimeInMillis(j2);
        return calendarE.get(1) == calendarF.get(1) ? C(j2, Locale.getDefault()) : F(j2, Locale.getDefault());
    }

    public static org.bouncycastle.asn1.x509.a x(String str) {
        boolean zEquals = str.equals("SHA-1");
        n0 n0Var = n0.f89329a;
        if (zEquals) {
            return new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.oiw.b.b, n0Var);
        }
        if (str.equals("SHA-224")) {
            return new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89333d, n0Var);
        }
        if (str.equals("SHA-256")) {
            return new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89331a, n0Var);
        }
        if (str.equals("SHA-384")) {
            return new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.b, n0Var);
        }
        if (str.equals("SHA-512")) {
            return new org.bouncycastle.asn1.x509.a(org.bouncycastle.asn1.nist.b.f89332c, n0Var);
        }
        com.google.gson.internal.c.t("unrecognised digest algorithm: ".concat(str));
        return null;
    }

    public static Digest y(org.bouncycastle.asn1.x509.a aVar) {
        org.bouncycastle.asn1.k kVar = aVar.f89453a;
        org.bouncycastle.asn1.k kVar2 = aVar.f89453a;
        if (kVar.k(org.bouncycastle.asn1.oiw.b.b)) {
            return DigestFactory.createSHA1();
        }
        if (kVar2.k(org.bouncycastle.asn1.nist.b.f89333d)) {
            return DigestFactory.createSHA224();
        }
        if (kVar2.k(org.bouncycastle.asn1.nist.b.f89331a)) {
            return DigestFactory.createSHA256();
        }
        if (kVar2.k(org.bouncycastle.asn1.nist.b.b)) {
            return DigestFactory.createSHA384();
        }
        if (kVar2.k(org.bouncycastle.asn1.nist.b.f89332c)) {
            return DigestFactory.createSHA512();
        }
        com.facebook.appevents.h.g(kVar2, "unrecognised OID in digest algorithm identifier: ");
        return null;
    }

    public static Set z() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }
}
