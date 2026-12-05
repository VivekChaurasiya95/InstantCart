package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.k2;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.pager.f0;
import androidx.compose.material.v3;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodigitalmenu.deeplink.DineoutDigitalMenuResolver;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.instamart_base.product.SwitchStyleAttributes;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$FailureReason;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.instamart.item.grid.viewModel.SwitchStyleCache$styles$1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.i2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.j2;
import in.swiggy.android.widget.rig.compose.f1;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;
import in.swiggy.dls.im.componentkit.items.a1;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f78087a;
    public static in.swiggy.android.dls.icon.compose.b b;

    public static boolean B(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("rate_app_after_days", "90");
        if (string == null) {
            string = "";
        }
        int iS = com.facebook.appevents.j.S(-1, string);
        long jLongValue = Long.valueOf(sharedPreferences.getLong("app_last_rated_time_stamp", 0L)).longValue();
        int iIntValue = Integer.valueOf(sharedPreferences.getInt("last_food_rating", 0)).intValue();
        int iIntValue2 = Integer.valueOf(sharedPreferences.getInt("last_delivery_rating", 0)).intValue();
        if (iIntValue >= 4 || iIntValue2 >= 4) {
            if (jLongValue == 0) {
                return true;
            }
            if (((int) ((System.currentTimeMillis() - Long.valueOf(sharedPreferences.getLong("app_last_rated_time_stamp", 0L)).longValue()) / 86400000)) >= iS) {
                return true;
            }
        }
        return false;
    }

    public static boolean C(Context context, int i2) {
        if (e0(context, i2, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                com.google.android.gms.common.f fVarA = com.google.android.gms.common.f.a(context);
                fVarA.getClass();
                if (packageInfo != null) {
                    if (!com.google.android.gms.common.f.c(packageInfo, false)) {
                        if (com.google.android.gms.common.f.c(packageInfo, true)) {
                            if (!com.google.android.gms.common.e.a(fVarA.f20710a)) {
                                LogInstrumentation.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                            }
                        }
                    }
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    LogInstrumentation.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static boolean D(int i2, long j2) {
        if (j2 >= 0) {
            return j2 < (1 << i2);
        }
        defpackage.e.f("index must not be negative");
        return false;
    }

    public static final boolean E(Intent intent) {
        return intent != null && intent.hasExtra("live_category");
    }

    public static final boolean F(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("por_v2_changes_enabled"), com.facebook.appevents.j.O("true", false));
    }

    public static com.airbnb.lottie.model.animatable.a G(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        return new com.airbnb.lottie.model.animatable.a(com.airbnb.lottie.parser.r.a(cVar, jVar, 1.0f, com.airbnb.lottie.parser.f.b, false), 0);
    }

    public static com.airbnb.lottie.model.animatable.b H(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.j jVar, boolean z) {
        return new com.airbnb.lottie.model.animatable.b(com.airbnb.lottie.parser.r.a(aVar, jVar, z ? com.airbnb.lottie.utils.k.c() : 1.0f, com.airbnb.lottie.parser.f.f14473c, false), 1);
    }

    public static com.airbnb.lottie.model.animatable.a I(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar, int i2) {
        com.airbnb.lottie.parser.l lVar = new com.airbnb.lottie.parser.l(0);
        lVar.b = i2;
        ArrayList arrayListA = com.airbnb.lottie.parser.r.a(cVar, jVar, 1.0f, lVar, false);
        for (int i3 = 0; i3 < arrayListA.size(); i3++) {
            com.airbnb.lottie.value.a aVar = (com.airbnb.lottie.value.a) arrayListA.get(i3);
            com.airbnb.lottie.model.content.c cVar2 = (com.airbnb.lottie.model.content.c) aVar.b;
            com.airbnb.lottie.model.content.c cVar3 = (com.airbnb.lottie.model.content.c) aVar.f14576c;
            if (cVar2 != null && cVar3 != null) {
                float[] fArr = cVar2.f14351a;
                int length = fArr.length;
                float[] fArr2 = cVar3.f14351a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f2 = Float.NaN;
                    int i4 = 0;
                    for (int i5 = 0; i5 < length2; i5++) {
                        float f3 = fArr3[i5];
                        if (f3 != f2) {
                            fArr3[i4] = f3;
                            i4++;
                            f2 = fArr3[i5];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i4);
                    aVar = new com.airbnb.lottie.value.a(cVar2.b(fArrCopyOfRange), cVar3.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i3, aVar);
        }
        return new com.airbnb.lottie.model.animatable.a(arrayListA, 1);
    }

    public static com.airbnb.lottie.model.animatable.a J(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.j jVar) {
        return new com.airbnb.lottie.model.animatable.a(com.airbnb.lottie.parser.r.a(aVar, jVar, 1.0f, com.airbnb.lottie.parser.f.f14474d, false), 2);
    }

    public static com.airbnb.lottie.model.animatable.a K(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        return new com.airbnb.lottie.model.animatable.a(com.airbnb.lottie.parser.r.a(cVar, jVar, com.airbnb.lottie.utils.k.c(), com.airbnb.lottie.parser.f.f14476f, true), 3);
    }

    public static final void L(in.swiggy.koordinates.addressDefaulting.models.i iVar, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
            in.swiggy.koordinates.core.a aVar = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).f84788a;
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(aVar.b, aVar.f85041a);
            return;
        }
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) {
            ((in.swiggy.koordinates.compass.impl.c) bVar).f(((in.swiggy.koordinates.addressDefaulting.models.e) iVar).f84789a.f84808a);
            return;
        }
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
            in.swiggy.koordinates.core.a aVar2 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar).f84790a;
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(aVar2.b, aVar2.f85041a);
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
            in.swiggy.koordinates.core.a aVar3 = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar).f84792a;
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(aVar3.b, aVar3.f85041a);
        } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.h) {
            ((in.swiggy.koordinates.compass.impl.c) bVar).e();
        } else {
            if (Intrinsics.e(iVar, in.swiggy.koordinates.addressDefaulting.models.c.f84787a) || iVar == null) {
                return;
            }
            androidx.work.impl.model.p.j();
        }
    }

    public static byte[] M(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                defpackage.e.f(androidx.camera.camera2.internal.l.i(i2, "Not enough bytes to read: "));
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] N(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[Barcode.FORMAT_PDF417];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long O(InputStream inputStream, int i2) throws IOException {
        byte[] bArrM = M(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrM[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static final void P(View view, boolean z) {
        view.getClass();
        if (z) {
            view.requestFocus();
        } else {
            view.clearFocus();
        }
    }

    public static final a1 Q(boolean z, SwitchStyleAttributes switchStyleAttributes) {
        String string;
        String string2;
        a1 a1Var = null;
        if (!z) {
            return null;
        }
        i2 i2Var = i2.f74223a;
        String borderColor = switchStyleAttributes != null ? switchStyleAttributes.getBorderColor() : null;
        String offerPriceColor = switchStyleAttributes != null ? switchStyleAttributes.getOfferPriceColor() : null;
        synchronized (i2Var) {
            if (borderColor == null || (string = StringsKt.u0(borderColor).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (offerPriceColor == null || (string2 = StringsKt.u0(offerPriceColor).toString()) == null || string2.length() <= 0) {
                string2 = null;
            }
            j2 j2Var = new j2(string, string2);
            SwitchStyleCache$styles$1 switchStyleCache$styles$1 = i2.b;
            if (switchStyleCache$styles$1.containsKey(j2Var)) {
                return (a1) switchStyleCache$styles$1.get(j2Var);
            }
            Integer numD0 = d0(string);
            Integer numD1 = d0(string2);
            if (numD0 != null || numD1 != null) {
                a1Var = new a1(numD0, numD1);
            }
            switchStyleCache$styles$1.put(j2Var, a1Var);
            return a1Var;
        }
    }

    public static final void R(View view, Integer num) {
        if (num == null || view == null) {
            return;
        }
        view.setBackgroundColor(num.intValue());
    }

    public static final void S(AppCompatImageView appCompatImageView, TextColor textColor, ThemeType themeType) {
        int i2;
        appCompatImageView.getClass();
        if (textColor == null) {
            return;
        }
        if (themeType == null || !in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
            Resources.Theme theme = appCompatImageView.getContext().getTheme();
            theme.getClass();
            int iO = kotlin.jvm.internal.m.O(theme, textColor.getColorAttr());
            if (iO != 0) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(appCompatImageView.getContext().getColor(iO)));
                return;
            }
            return;
        }
        Context context = appCompatImageView.getContext();
        themeType.getClass();
        int i3 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
        if (i3 != 1) {
            i2 = i3 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, i2).obtainStyledAttributes(new int[]{textColor.getColorAttr()});
        typedArrayObtainStyledAttributes.getClass();
        appCompatImageView.setImageTintList(typedArrayObtainStyledAttributes.getColorStateList(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void T(DlsTextView dlsTextView, TextColor textColor, ThemeType themeType) {
        dlsTextView.getClass();
        if (themeType != null && in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
            dlsTextView.C(themeType);
        }
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
    }

    public static final void U(DlsTextView dlsTextView, TextStyleV2 textStyleV2) {
        dlsTextView.getClass();
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    public static final void V(int i2, DlsTextView dlsTextView, String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new LeadingMarginSpan.Standard(i2, 0), 0, spannableString.length(), 33);
        dlsTextView.setText(spannableString);
        dlsTextView.requestLayout();
        dlsTextView.invalidate();
    }

    public static final void W(View view) {
        View addressSelectorArea;
        view.getClass();
        BaseAddressSelectorItem baseAddressSelectorItem = view instanceof BaseAddressSelectorItem ? (BaseAddressSelectorItem) view : null;
        if (baseAddressSelectorItem == null || (addressSelectorArea = baseAddressSelectorItem.getAddressSelectorArea()) == null) {
            addressSelectorArea = view;
        }
        view.setTag(in.swiggy.android.commonapp.h.mixpanel_sensitive_target_tag, addressSelectorArea);
        Object tag = view.getTag(in.swiggy.android.commonapp.h.mixpanel_sensitive_detach_listener_tag);
        if ((tag instanceof View.OnAttachStateChangeListener ? (View.OnAttachStateChangeListener) tag : null) == null) {
            com.google.android.material.internal.m mVar = new com.google.android.material.internal.m(1);
            view.addOnAttachStateChangeListener(mVar);
            view.setTag(in.swiggy.android.commonapp.h.mixpanel_sensitive_detach_listener_tag, mVar);
        }
        addressSelectorArea.post(new com.swiggy.android.dw.renderer.view.utils.video.a(addressSelectorArea, 4));
    }

    public static final void X(ImageView imageView, int i2) {
        imageView.getClass();
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView.setColorFilter(i2, PorterDuff.Mode.DARKEN);
    }

    public static final boolean Y(IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar, boolean z) {
        iFeatureFlags.getClass();
        aVar.getClass();
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("android_instamart_wishlist_tooltip_enabled"), com.facebook.appevents.j.O("true", false)) && ((in.swiggy.android.repositories.saveablecontexts.f) aVar).T() && z;
    }

    public static String Z(List list, Map map, String str, Integer num, Integer num2, Integer num3, Integer num4) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        list.getClass();
        str.getClass();
        List list2 = list;
        int size = list2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            String strJ = androidx.camera.camera2.internal.l.j(i2, "{{encodedAssetId", "}}");
            String str2 = (String) CollectionsKt.W(i2, list);
            String strT = str2 != null ? str2 : "";
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    strT = kotlin.text.x.t(strT, (String) entry.getKey(), (String) entry.getValue(), false);
                }
            }
            str = kotlin.text.x.t(str, strJ, strT, false);
            i2++;
        }
        String strM = com.airbnb.lottie.compose.a.m("\\{\\{encodedAssetId\\d+\\}\\}", str, "");
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            String strJ2 = androidx.camera.camera2.internal.l.j(i3, "{{assetId", "}}");
            String str3 = (String) CollectionsKt.W(i3, list);
            if (str3 == null) {
                str3 = "";
            }
            strM = kotlin.text.x.t(strM, strJ2, str3, false);
        }
        String strM2 = com.airbnb.lottie.compose.a.m("\\{\\{assetId\\d+\\}\\}", strM, "");
        String str4 = "0";
        if (num == null || (strValueOf = String.valueOf(num.intValue())) == null) {
            strValueOf = "0";
        }
        String strT2 = kotlin.text.x.t(strM2, "{{overrideWidth}}", strValueOf, false);
        if (num2 == null || (strValueOf2 = String.valueOf(num2.intValue())) == null) {
            strValueOf2 = "0";
        }
        String strT3 = kotlin.text.x.t(strT2, "{{overrideHeight}}", strValueOf2, false);
        if (num3 == null || (strValueOf3 = String.valueOf(num3.intValue())) == null) {
            strValueOf3 = "0";
        }
        String strT4 = kotlin.text.x.t(strT3, "{{width}}", strValueOf3, false);
        if (num4 != null && (strValueOf4 = String.valueOf(num4.intValue())) != null) {
            str4 = strValueOf4;
        }
        return kotlin.text.x.t(strT4, "{{height}}", str4, false);
    }

    public static final void a(int i2, androidx.compose.runtime.m mVar, Function0 function0, boolean z, boolean z2) {
        int i3;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(288088981);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z2) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, function6, 1.0f, true);
            int i4 = i3;
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.choose_delivery_address), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), com.google.android.gms.dynamite.f.b0(i0Var).B(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).f44735d, i0Var), false, i0Var, 48, 0, 196600);
            i0Var = i0Var;
            if (z2) {
                i0Var.j0(-1755319666);
                in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.address_we_can_deliver), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(com.google.android.gms.dynamite.f.q0(i0Var).f44743l, i0Var), false, i0Var, 48, 0, 196600);
                i0Var = i0Var;
            } else {
                i0Var.j0(-1756628889);
            }
            i0Var.s(false);
            i0Var.s(true);
            if (z) {
                i0Var.j0(849283793);
            } else {
                i0Var.j0(850973324);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_address_half_card_cross, i0Var, 0);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean z3 = (i4 & 112) == 32;
                Object objU = i0Var.U();
                if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.accounts.components.ui.screen.d(19, function0);
                    i0Var.t0(objU);
                }
                androidx.compose.foundation.p.a(cVarA0, "", androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU, 15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.addressHalfCard.ui.a(z, function0, z2, i2);
        }
    }

    public static byte[] a0(int i2, long j2) {
        byte[] bArr = new byte[i2];
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            bArr[i3] = (byte) j2;
            j2 >>>= 8;
        }
        return bArr;
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, Function0 function0) {
        int i3;
        androidx.compose.ui.q qVar2;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1382197986);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            qVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(qVar2, 2.0f, fVar, false, 0L, 0L, 28);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.q qVarO = n2.o(qVar2, 28.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarO, wVar.Q1(), fVar);
            boolean z = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(15, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.composer.utils.a.c(qVarD2, (Function0) objU);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarC);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, i0Var, 0), "close", androidx.compose.foundation.layout.k.k(qVar2, 8.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.screen.host.composable.a(function0, qVar2, i2);
        }
    }

    public static final Integer b0(Context context, int i2, int i3) {
        if (i2 > 0) {
            return Integer.valueOf((int) androidx.compose.ui.contentcapture.b.d(context, i2));
        }
        if (i2 == -1) {
            return Integer.valueOf(i3);
        }
        return null;
    }

    public static final void c(in.swiggy.android.accounts.components.data.footer.f fVar, androidx.compose.ui.q qVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        Haptic haptic2;
        Haptic haptic3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1267940858);
        int i3 = i2 | (i0Var.g(fVar) ? 4 : 2) | 432;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Haptic haptic4 = Haptic.Weak;
            String str = fVar.f29287a;
            String str2 = fVar.b;
            String str3 = fVar.f29288c;
            int i4 = fVar.f29289d;
            Function0 function0 = fVar.f29290e;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 48.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, 16.0f, 2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.no_order_state_icon), null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 124);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 8.0f));
            a0 a0VarA2 = z.a(dVar, eVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            i0Var = i0Var;
            com.facebook.internal.x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.menu.header.s.l(nVar, str), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 2.0f));
            com.facebook.internal.x.g(str2, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.menu.header.s.l(nVar, str), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 12.0f));
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.action_text, new Object[]{str3}, i0Var);
            boolean zI = i0Var.i(view) | i0Var.g(function0);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                haptic3 = haptic4;
                objU = new defpackage.s(view, haptic3, function0, 2);
                i0Var.t0(objU);
            } else {
                haptic3 = haptic4;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, strZ, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1536), null, null, null, null, null, i0Var, 0, 62);
            i0Var.s(true);
            qVar2 = nVar;
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j((in.swiggy.android.accounts.dataModel.d) fVar, qVar2, haptic2, i2, 21);
        }
    }

    public static final in.swiggy.android.tejas.feature.home.launchconfig.model.d c0(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        return new in.swiggy.android.tejas.feature.home.launchconfig.model.d(eVar.f85061a, eVar.b);
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(576805857);
        int i3 = i2 | 6;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.f(n2.e(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.n(nVar, 16.0f, 8.0f, 16.0f, 8.0f), androidx.compose.foundation.shape.g.b(20.0f)), in.swiggy.dls.componentkit.orderitemcard.ui.a.f81403e, androidx.compose.ui.graphics.i0.b), 1.0f), 1.0f, in.swiggy.dls.componentkit.orderitemcard.ui.a.f81401c, androidx.compose.foundation.shape.g.b(20.0f)), 12.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            e(48.0f, 54, i0Var, n2.e(nVar, 0.9f));
            e(16.0f, 54, i0Var, com.swiggy.gandalf.widgets.v2.h.l(nVar, 12.0f, i0Var, nVar, 0.7f));
            e(16.0f, 54, i0Var, com.swiggy.gandalf.widgets.v2.h.l(nVar, 12.0f, i0Var, nVar, 0.5f));
            e(16.0f, 54, i0Var, com.swiggy.gandalf.widgets.v2.h.l(nVar, 12.0f, i0Var, nVar, 0.2f));
            n1.a(i0Var, n2.g(nVar, 12.0f));
            androidx.camera.core.impl.utils.executor.i.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 3, i0Var, null);
            n1.a(i0Var, n2.g(nVar, 12.0f));
            androidx.compose.foundation.layout.i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            e(29.0f, 6, i0Var, androidx.compose.foundation.layout.j2.a(nVar, 0.7f));
            n1.a(i0Var, n2.s(nVar, 8.0f));
            e(29.0f, 6, i0Var, androidx.compose.foundation.layout.j2.a(nVar, 0.3f));
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar2, i2, 22);
        }
    }

    public static final Integer d0(String str) {
        String string;
        if (str != null && (string = StringsKt.u0(str).toString()) != null) {
            if (!StringsKt.h0(string, '#')) {
                string = null;
            }
            if (string != null) {
                String strD = b0.D(1, string);
                for (int i2 = 0; i2 < strD.length(); i2++) {
                    if (kotlin.text.a.a(strD.charAt(i2)) != null) {
                    }
                }
                int length = strD.length();
                if (length == 3) {
                    strD = "FF".concat(x(strD));
                } else if (length == 4) {
                    strD = x(strD);
                } else if (length == 6) {
                    strD = "FF".concat(strD);
                } else if (length == 8) {
                }
                Long lS0 = StringsKt.s0(16, strD);
                if (lS0 != null) {
                    return Integer.valueOf((int) lS0.longValue());
                }
            }
        }
        return null;
    }

    public static final void e(float f2, int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(412147630);
        if ((i2 & 48) == 0) {
            i3 = (i0Var.g(qVar) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 4;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            h0 h0VarB = u1.b(u1.h(null, i0Var, 1), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1000.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(2000, 0, androidx.compose.animation.core.a0.f2462a, 2), RepeatMode.Restart), null, i0Var, 4536, 8);
            long j2 = in.swiggy.dls.componentkit.orderitemcard.ui.a.f81407i;
            List listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.5f, j2, 14)), new androidx.compose.ui.graphics.a0(j2));
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(n2.g(androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(40.0f)), f2), new m0(0, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) & 4294967295L), null, listJ), null, 6), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.toing.w(f2, qVar, i2, i4);
        }
    }

    public static boolean e0(Context context, int i2, String str) {
        androidx.compose.ui.autofill.t tVarA = com.google.android.gms.common.wrappers.c.a(context);
        tVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) ((Context) tVarA.f6878a).getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i2, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static final void f(in.swiggy.android.widget.stores.compose.kit.d dVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        dVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1110354356);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.k(qVar, false, null, null, null, function0, 15));
            androidx.compose.foundation.layout.i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            h(dVar.f78751d, dVar.f78756i, i0Var, 0);
            g(dVar, androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(new v2(androidx.compose.ui.b.f6888k), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), i0Var, i4 & 14);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(dVar, function0, qVar, i2);
        }
    }

    public static final void f0(MaterialCardView materialCardView, com.google.android.material.shape.o oVar) {
        materialCardView.getClass();
        if (oVar == null) {
            return;
        }
        materialCardView.post(new in.swiggy.android.widget.commons.bindingadapters.b(materialCardView, oVar, 0));
    }

    public static final void g(in.swiggy.android.widget.stores.compose.kit.d dVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        int i3;
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1327348228);
        int i4 = (i2 & 6) == 0 ? (i0Var.g(dVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = dVar.f78752e;
            List list = dVar.f78757j;
            com.facebook.internal.x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            j(dVar.f78753f, i0Var, 0);
            j(dVar.f78754g, i0Var, 0);
            boolean zT = StringsKt.T(dVar.f78755h);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (zT) {
                nVar = nVar2;
                i3 = 727370644;
                f2 = 6.0f;
                i0Var.j0(727370644);
            } else {
                i0Var.j0(733869143);
                n1.a(i0Var, n2.g(nVar2, 6.0f));
                nVar = nVar2;
                f2 = 6.0f;
                i3 = 727370644;
                com.facebook.internal.x.g(dVar.f78755h, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var = i0Var;
            }
            i0Var.s(false);
            if (list.isEmpty()) {
                i0Var.j0(i3);
            } else {
                i0Var.j0(734259464);
                androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b));
                int i5 = 0;
                for (Object obj : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    i((in.swiggy.android.widget.stores.compose.kit.a) obj, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i5 == 0 ? 9.0f : f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                    i5 = i6;
                }
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(dVar, qVar, i2, 18);
        }
    }

    public static final void g0(androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, com.moengage.core.internal.model.t tVar) {
        bVar.getClass();
        tVar.getClass();
        com.moengage.pushbase.model.action.a[] aVarArr = (com.moengage.pushbase.model.action.a[]) aVar.f11312e;
        if (aVarArr.length == 0) {
            defpackage.e.f("Default action cannot be empty.");
            return;
        }
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        Bundle bundle = (Bundle) dVar.f24754c;
        Bundle bundle2 = (Bundle) dVar.f24754c;
        bundle2.remove("gcm_notificationType");
        bundle2.remove("gcm_activityName");
        bundle2.remove("gcm_webUrl");
        bundle2.remove("moe_webUrl");
        bundle2.remove("gcm_show_dialog");
        bundle2.remove("gcm_coupon_code");
        for (com.moengage.pushbase.model.action.a aVar2 : aVarArr) {
            String str = aVar2.f24738a;
            if (!Intrinsics.e(str, "navigate")) {
                int i2 = 23;
                if (!Intrinsics.e(str, FirebaseAnalytics.Param.COUPON)) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(i2), 7);
                } else if (aVar2 instanceof com.moengage.pushbase.model.action.d) {
                    com.moengage.pushbase.model.action.d dVar2 = (com.moengage.pushbase.model.action.d) aVar2;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(dVar2, i2), 7);
                    bundle.putString("gcm_show_dialog", "true");
                    bundle.putString("gcm_coupon_code", dVar2.f24741c);
                }
            } else if (aVar2 instanceof com.moengage.pushbase.model.action.g) {
                com.moengage.pushbase.model.action.g gVar = (com.moengage.pushbase.model.action.g) aVar2;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(gVar, 22), 7);
                Bundle bundle3 = gVar.f24745e;
                String str2 = gVar.f24744d;
                if (StringsKt.T(str2)) {
                    defpackage.e.f("Navigation url cannot be null");
                    return;
                }
                String str3 = gVar.f24743c;
                int iHashCode = str3.hashCode();
                if (iHashCode != -417556201) {
                    if (iHashCode != 628280070) {
                        if (iHashCode == 1778710939 && str3.equals("richLanding")) {
                            bundle.putString("gcm_notificationType", "normal notification");
                            bundle.putString("gcm_webUrl", str2);
                            bundle.putString("gcm_activityName", "com.moe.pushlibrary.activities.MoEActivity");
                        }
                    } else if (str3.equals("deepLink")) {
                        bundle.putString("gcm_notificationType", "gcm_webNotification");
                        Uri.Builder builderBuildUpon = Uri.parse(com.moengage.core.internal.utils.d.e(str2)).buildUpon();
                        if (bundle3 != null) {
                            for (String str4 : bundle3.keySet()) {
                                Object obj = bundle3.get(str4);
                                if (obj != null) {
                                    builderBuildUpon.appendQueryParameter(str4, obj.toString());
                                }
                            }
                        }
                        bundle.putString("moe_webUrl", builderBuildUpon.build().toString());
                    }
                } else if (str3.equals("screenName")) {
                    bundle.putString("gcm_notificationType", "normal notification");
                    bundle.putString("gcm_activityName", str2);
                    if (bundle3 != null) {
                        bundle.putAll(bundle3);
                    }
                }
            } else {
                continue;
            }
        }
    }

    public static final void h(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1321359775);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16);
        int i4 = 8;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 92.0f), 96.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            z2.a(androidx.compose.ui.draw.n.a(n2.o(nVar, 92.0f), androidx.compose.foundation.shape.g.b(4.0f)), null, false, androidx.compose.runtime.internal.g.d(-1220808125, new v3(str, i4), i0Var), i0Var, 3072, 6);
            if (StringsKt.T(str2)) {
                i0Var = i0Var;
                z = false;
                z2 = true;
                i0Var.j0(-563712983);
            } else {
                i0Var.j0(-558715070);
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(3.0f);
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(n2.s(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), 80.0f), 24.0f), fVarB), androidx.compose.ui.graphics.i0.c(4292567046L), androidx.compose.ui.graphics.i0.b), 1.0f, androidx.compose.ui.graphics.i0.c(4294604047L), fVarB));
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                i0Var = i0Var;
                z2 = true;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 2, false, null, false, null, null, null, i0Var, ((i3 >> 3) & 14) | 1597872, 0, 8104);
                i0Var.s(true);
                z = false;
            }
            i0Var.s(z);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.ui.tooling.a(i2, 8, str, str2);
        }
    }

    public static void h0(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static final void i(in.swiggy.android.widget.stores.compose.kit.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(45369851);
        int i4 = (i0Var.g(aVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            androidx.compose.foundation.layout.i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i5 = in.swiggy.android.widget.stores.compose.a.f78731a[aVar.b.ordinal()];
            if (i5 == 1) {
                i3 = 81;
            } else {
                if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = 80;
            }
            long jC = androidx.compose.ui.graphics.i0.c(4292568898L);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            in.swiggy.android.compose.icontext.b.a(i3, jC, n2.o(nVar, 16.0f), 0L, i0Var, 25008);
            n1.a(i0Var, n2.s(nVar, 6.0f));
            com.facebook.internal.x.g(aVar.f78747a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(aVar, qVar, i2, 22);
        }
    }

    public static void i0(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        h0(byteArrayOutputStream, i2, 2);
    }

    public static final void j(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2132829598);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (!i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.c0();
        } else {
            if (StringsKt.T(str)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.f(str, i2, 5);
                    return;
                }
                return;
            }
            n1.a(i0Var, n2.g(androidx.compose.ui.n.b, 6.0f));
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597872, 0, 8104);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.widget.pagination.compose.f(str, i2, 6);
        }
    }

    public static final void k(in.swiggy.android.dlsutils.state.a aVar, androidx.compose.runtime.m mVar, int i2) {
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1213702060);
        int i3 = 2;
        int i4 = (i0Var.g(aVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(aVar.f45351m, aVar.o, aVar.p, 16), androidx.compose.runtime.internal.g.d(818437631, new in.swiggy.android.dlsutils.button.a(aVar, i3), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dlsutils.button.a(aVar, i2, 3);
        }
    }

    public static final void l(DlsTextView dlsTextView, LabelFont labelFont) {
        dlsTextView.getClass();
        if (labelFont == null) {
            return;
        }
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
        if (dlsFontZ != dlsFont) {
            dlsTextView.setTextStyle(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
            return;
        }
        DlsFontV2 dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null);
        int i2 = in.swiggy.android.widget.commons.bindingadapters.c.f69523a[dlsFontV2B0.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            dlsTextView.setAllCaps(true);
        } else {
            dlsTextView.setAllCaps(false);
        }
        dlsTextView.setTextStyleV2(androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0));
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0297  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:208:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:210:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:212:0x030f  */
    /* JADX WARN: Code duplicated, block: B:234:0x037c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0398  */
    /* JADX WARN: Code duplicated, block: B:238:0x039d  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:252:0x042e  */
    /* JADX WARN: Code duplicated, block: B:322:0x0537  */
    /* JADX WARN: Code duplicated, block: B:339:0x057b  */
    /* JADX WARN: Code duplicated, block: B:410:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:413:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:414:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:417:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:418:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:420:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:422:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:425:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:427:0x06d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:437:0x06f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    public static void m(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.core.c cVar, ArrayList arrayList, int i2) {
        int i3;
        androidx.constraintlayout.core.widgets.b[] bVarArr;
        int i4;
        int i5;
        androidx.constraintlayout.core.widgets.c[] cVarArr;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        int i6;
        androidx.constraintlayout.core.widgets.e eVar;
        androidx.constraintlayout.core.c cVar2;
        androidx.constraintlayout.core.widgets.e eVar2;
        androidx.constraintlayout.core.g gVar;
        androidx.constraintlayout.core.widgets.c cVar3;
        androidx.constraintlayout.core.g gVar2;
        int i7;
        androidx.constraintlayout.core.widgets.c[] cVarArr2;
        androidx.constraintlayout.core.widgets.c cVar4;
        androidx.constraintlayout.core.widgets.c cVar5;
        androidx.constraintlayout.core.g gVar3;
        androidx.constraintlayout.core.g gVar4;
        androidx.constraintlayout.core.widgets.e eVar3;
        int i8;
        androidx.constraintlayout.core.widgets.c[] cVarArr3;
        int i9;
        androidx.constraintlayout.core.widgets.c cVar6;
        androidx.constraintlayout.core.widgets.c cVar7;
        androidx.constraintlayout.core.g gVar5;
        androidx.constraintlayout.core.widgets.c cVar8;
        androidx.constraintlayout.core.g gVar6;
        int size;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i10;
        androidx.constraintlayout.core.g gVar7;
        androidx.constraintlayout.core.g gVar8;
        androidx.constraintlayout.core.g gVar9;
        androidx.constraintlayout.core.g gVar10;
        androidx.constraintlayout.core.b bVarL;
        float f5;
        androidx.constraintlayout.core.widgets.c cVar9;
        androidx.constraintlayout.core.widgets.e eVar4;
        int i11;
        int i12;
        int i13;
        androidx.constraintlayout.core.widgets.e eVar5;
        float f6;
        androidx.constraintlayout.core.widgets.f fVar2 = fVar;
        if (i2 == 0) {
            i3 = fVar2.D0;
            bVarArr = fVar2.G0;
            i4 = 0;
        } else {
            i3 = fVar2.E0;
            bVarArr = fVar2.F0;
            i4 = 2;
        }
        int i14 = i3;
        androidx.constraintlayout.core.widgets.b[] bVarArr2 = bVarArr;
        int i15 = 0;
        while (i15 < i14) {
            androidx.constraintlayout.core.widgets.b bVar = bVarArr2[i15];
            boolean z4 = bVar.q;
            androidx.constraintlayout.core.widgets.e eVar6 = bVar.f9152a;
            androidx.constraintlayout.core.widgets.c[] cVarArr4 = eVar6.R;
            int i16 = 8;
            if (z4) {
                i5 = i15;
                cVarArr = cVarArr4;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                int i17 = bVar.f9162l;
                int i18 = i17 * 2;
                androidx.constraintlayout.core.widgets.e eVar7 = eVar6;
                androidx.constraintlayout.core.widgets.e eVar8 = eVar7;
                boolean z5 = false;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                while (!z5) {
                    bVar.f9159i++;
                    androidx.constraintlayout.core.widgets.e[] eVarArr = eVar7.p0;
                    androidx.constraintlayout.core.widgets.c[] cVarArr5 = eVar7.R;
                    eVarArr[i17] = null;
                    eVar7.o0[i17] = null;
                    if (eVar7.i0 != i16) {
                        eVar7.l(i17);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        cVarArr5[i18].e();
                        int i19 = i18 + 1;
                        cVarArr5[i19].e();
                        cVarArr5[i18].e();
                        cVarArr5[i19].e();
                        if (bVar.b == null) {
                            bVar.b = eVar7;
                        }
                        bVar.f9154d = eVar7;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = eVar7.U[i17];
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                            i12 = i15;
                            int i20 = eVar7.u[i17];
                            i13 = i17;
                            if (i20 == 0 || i20 == 3 || i20 == 2) {
                                bVar.f9160j++;
                                float f7 = eVar7.n0[i13];
                                if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f6 = f7;
                                    bVar.f9161k += f6;
                                } else {
                                    f6 = f7;
                                }
                                if (eVar7.i0 != 8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour && (i20 == 0 || i20 == 3)) {
                                    if (f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        bVar.n = true;
                                    } else {
                                        bVar.o = true;
                                    }
                                    if (bVar.f9158h == null) {
                                        bVar.f9158h = new ArrayList();
                                    }
                                    bVar.f9158h.add(eVar7);
                                }
                                if (bVar.f9156f == null) {
                                    bVar.f9156f = eVar7;
                                }
                                androidx.constraintlayout.core.widgets.e eVar9 = bVar.f9157g;
                                if (eVar9 != null) {
                                    eVar9.o0[i13] = eVar7;
                                }
                                bVar.f9157g = eVar7;
                            }
                            if (i13 == 0) {
                                if (eVar7.s == 0 && eVar7.v == 0) {
                                    int i21 = eVar7.w;
                                }
                            } else if (eVar7.t == 0 && eVar7.y == 0) {
                                int i22 = eVar7.z;
                            }
                        } else {
                            i12 = i15;
                            i13 = i17;
                            cVarArr4 = cVarArr4;
                        }
                    } else {
                        i12 = i15;
                        i13 = i17;
                        cVarArr4 = cVarArr4;
                    }
                    if (eVar8 != eVar7) {
                        eVar8.p0[i13] = eVar7;
                    }
                    androidx.constraintlayout.core.widgets.c cVar10 = cVarArr5[i18 + 1].f9168f;
                    if (cVar10 != null) {
                        eVar5 = cVar10.f9166d;
                        androidx.constraintlayout.core.widgets.c cVar11 = eVar5.R[i18].f9168f;
                        if (cVar11 == null || cVar11.f9166d != eVar7) {
                            eVar5 = null;
                        }
                    } else {
                        eVar5 = null;
                    }
                    if (eVar5 == null) {
                        eVar5 = eVar7;
                        z5 = true;
                    }
                    eVar8 = eVar7;
                    i17 = i13;
                    cVarArr4 = cVarArr4;
                    i16 = 8;
                    eVar7 = eVar5;
                    i15 = i12;
                }
                i5 = i15;
                int i23 = i17;
                cVarArr = cVarArr4;
                androidx.constraintlayout.core.widgets.e eVar10 = bVar.b;
                if (eVar10 != null) {
                    eVar10.R[i18].e();
                }
                androidx.constraintlayout.core.widgets.e eVar11 = bVar.f9154d;
                if (eVar11 != null) {
                    eVar11.R[i18 + 1].e();
                }
                bVar.f9153c = eVar7;
                if (i23 == 0 && bVar.f9163m) {
                    bVar.f9155e = eVar7;
                } else {
                    bVar.f9155e = eVar6;
                }
                bVar.p = bVar.o && bVar.n;
            }
            bVar.q = true;
            if (arrayList == 0 || arrayList.contains(eVar6)) {
                androidx.constraintlayout.core.widgets.e eVar12 = bVar.f9153c;
                androidx.constraintlayout.core.widgets.e eVar13 = bVar.b;
                androidx.constraintlayout.core.widgets.e eVar14 = bVar.f9154d;
                androidx.constraintlayout.core.widgets.e eVar15 = bVar.f9155e;
                float f8 = bVar.f9161k;
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar2.U;
                androidx.constraintlayout.core.widgets.c[] cVarArr6 = fVar2.R;
                boolean z6 = constraintWidget$DimensionBehaviourArr[i2] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (i2 == 0) {
                    int i24 = eVar15.l0;
                    boolean z7 = i24 == 0;
                    z = i24 == 1;
                    z2 = i24 == 2;
                    z3 = z7;
                } else {
                    int i25 = eVar15.m0;
                    boolean z8 = i25 == 0;
                    z = i25 == 1;
                    z2 = i25 == 2;
                    z3 = z8;
                }
                boolean z9 = false;
                while (!z9) {
                    androidx.constraintlayout.core.widgets.c[] cVarArr7 = eVar6.R;
                    androidx.constraintlayout.core.widgets.c cVar12 = cVarArr7[i4];
                    int i26 = z2 ? 1 : 4;
                    int iE = cVar12.e();
                    androidx.constraintlayout.core.widgets.c[] cVarArr8 = cVarArr6;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = eVar6.U[i2];
                    boolean z10 = z2;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z11 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar6.u[i2] == 0;
                    androidx.constraintlayout.core.widgets.c cVar13 = cVar12.f9168f;
                    if (cVar13 != null && eVar6 != eVar6) {
                        iE = cVar13.e() + iE;
                    }
                    int i27 = iE;
                    if (z10 && eVar6 != eVar6 && eVar6 != eVar13) {
                        i26 = 8;
                    }
                    androidx.constraintlayout.core.widgets.e eVar16 = eVar6;
                    androidx.constraintlayout.core.widgets.c cVar14 = cVar12.f9168f;
                    if (cVar14 != null) {
                        androidx.constraintlayout.core.g gVar11 = cVar12.f9171i;
                        androidx.constraintlayout.core.g gVar12 = cVar14.f9171i;
                        if (eVar6 == eVar13) {
                            cVar.f(gVar11, gVar12, i27, 6);
                        } else {
                            cVar.f(gVar11, gVar12, i27, 8);
                        }
                        if (z11 && !z10) {
                            i26 = 5;
                        }
                        cVar.e(cVar12.f9171i, cVar12.f9168f.f9171i, i27, (eVar6 == eVar13 && z10 && eVar6.T[i2]) ? 5 : i26);
                    } else {
                        i14 = i14;
                    }
                    if (z6) {
                        if (eVar6.i0 == 8 || eVar6.U[i2] != constraintWidget$DimensionBehaviour4) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                            cVar.f(cVarArr7[i4 + 1].f9171i, cVarArr7[i4].f9171i, 0, 5);
                        }
                        cVar.f(cVarArr7[i4].f9171i, cVarArr8[i4].f9171i, i11, 8);
                    }
                    androidx.constraintlayout.core.widgets.c cVar15 = cVarArr7[i4 + 1].f9168f;
                    if (cVar15 != null) {
                        eVar4 = cVar15.f9166d;
                        androidx.constraintlayout.core.widgets.c cVar16 = eVar4.R[i4].f9168f;
                        if (cVar16 == null || cVar16.f9166d != eVar6) {
                            eVar4 = null;
                        }
                    } else {
                        eVar4 = null;
                    }
                    if (eVar4 != null) {
                        eVar6 = eVar4;
                    } else {
                        z9 = true;
                    }
                    eVar6 = eVar16;
                    cVarArr6 = cVarArr8;
                    z2 = z10;
                    i14 = i14;
                }
                androidx.constraintlayout.core.widgets.c[] cVarArr9 = cVarArr6;
                boolean z12 = z2;
                i6 = i14;
                if (eVar14 != null) {
                    int i28 = i4 + 1;
                    if (eVar12.R[i28].f9168f != null) {
                        androidx.constraintlayout.core.widgets.c cVar17 = eVar14.R[i28];
                        if (eVar14.U[i2] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar14.u[i2] == 0 && !z12) {
                            androidx.constraintlayout.core.widgets.c cVar18 = cVar17.f9168f;
                            if (cVar18.f9166d == fVar2) {
                                cVar.e(cVar17.f9171i, cVar18.f9171i, -cVar17.e(), 5);
                            } else if (z12) {
                                cVar9 = cVar17.f9168f;
                                if (cVar9.f9166d == fVar2) {
                                    cVar.e(cVar17.f9171i, cVar9.f9171i, -cVar17.e(), 4);
                                }
                            }
                        } else if (z12) {
                            cVar9 = cVar17.f9168f;
                            if (cVar9.f9166d == fVar2) {
                                cVar.e(cVar17.f9171i, cVar9.f9171i, -cVar17.e(), 4);
                            }
                        }
                        cVar.g(cVar17.f9171i, eVar12.R[i28].f9168f.f9171i, -cVar17.e(), 6);
                    }
                }
                if (z6 != 0) {
                    int i29 = i4 + 1;
                    androidx.constraintlayout.core.g gVar13 = cVarArr9[i29].f9171i;
                    androidx.constraintlayout.core.widgets.c cVar19 = eVar12.R[i29];
                    cVar.f(gVar13, cVar19.f9171i, cVar19.e(), 8);
                }
                ArrayList arrayList3 = bVar.f9158h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (bVar.n && !bVar.p) {
                        f8 = bVar.f9160j;
                    }
                    androidx.constraintlayout.core.widgets.e eVar17 = null;
                    float f9 = f2;
                    int i30 = 0;
                    while (i30 < size) {
                        androidx.constraintlayout.core.widgets.e eVar18 = (androidx.constraintlayout.core.widgets.e) arrayList3.get(i30);
                        float[] fArr = eVar18.n0;
                        androidx.constraintlayout.core.widgets.c[] cVarArr10 = eVar18.R;
                        float f10 = fArr[i2];
                        if (f10 >= f2) {
                            arrayList2 = arrayList3;
                            if (f10 == f2) {
                                cVar.e(cVarArr10[i4 + 1].f9171i, cVarArr10[i4].f9171i, 0, 8);
                                size = size;
                                f4 = f2;
                                f9 = f9;
                                i10 = i30;
                            } else {
                                float f11 = f9;
                                if (eVar17 != null) {
                                    androidx.constraintlayout.core.widgets.c[] cVarArr11 = eVar17.R;
                                    gVar7 = cVarArr11[i4].f9171i;
                                    int i31 = i4 + 1;
                                    gVar8 = cVarArr11[i31].f9171i;
                                    gVar9 = cVarArr10[i4].f9171i;
                                    gVar10 = cVarArr10[i31].f9171i;
                                    bVarL = cVar.l();
                                    f5 = f2;
                                    bVarL.b = f5;
                                    f4 = f5;
                                    if (f8 != f5 || f11 == f10) {
                                        i10 = i30;
                                        f3 = f10;
                                        bVarL.f8974d.g(gVar7, 1.0f);
                                        bVarL.f8974d.g(gVar8, -1.0f);
                                        bVarL.f8974d.g(gVar10, 1.0f);
                                        bVarL.f8974d.g(gVar9, -1.0f);
                                    } else {
                                        androidx.constraintlayout.core.a aVar = bVarL.f8974d;
                                        if (f11 == f4) {
                                            i10 = i30;
                                            aVar.g(gVar7, 1.0f);
                                            bVarL.f8974d.g(gVar8, -1.0f);
                                            f3 = f10;
                                        } else {
                                            i10 = i30;
                                            f3 = f10;
                                            if (f10 == f2) {
                                                aVar.g(gVar9, 1.0f);
                                                bVarL.f8974d.g(gVar10, -1.0f);
                                            } else {
                                                float f12 = (f11 / f8) / (f3 / f8);
                                                aVar.g(gVar7, 1.0f);
                                                bVarL.f8974d.g(gVar8, -1.0f);
                                                bVarL.f8974d.g(gVar10, f12);
                                                bVarL.f8974d.g(gVar9, -f12);
                                            }
                                        }
                                    }
                                    cVar.c(bVarL);
                                } else {
                                    f3 = f10;
                                    f4 = f2;
                                    i10 = i30;
                                }
                                eVar17 = eVar18;
                                f9 = f3;
                            }
                        } else {
                            if (bVar.p) {
                                arrayList2 = arrayList3;
                                cVar.e(cVarArr10[i4 + 1].f9171i, cVarArr10[i4].f9171i, 0, 4);
                            } else {
                                f10 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f10 == f2) {
                                    cVar.e(cVarArr10[i4 + 1].f9171i, cVarArr10[i4].f9171i, 0, 8);
                                } else {
                                    float f13 = f9;
                                    if (eVar17 != null) {
                                        androidx.constraintlayout.core.widgets.c[] cVarArr12 = eVar17.R;
                                        gVar7 = cVarArr12[i4].f9171i;
                                        int i32 = i4 + 1;
                                        gVar8 = cVarArr12[i32].f9171i;
                                        gVar9 = cVarArr10[i4].f9171i;
                                        gVar10 = cVarArr10[i32].f9171i;
                                        bVarL = cVar.l();
                                        f5 = f2;
                                        bVarL.b = f5;
                                        f4 = f5;
                                        if (f8 != f5) {
                                            i10 = i30;
                                            f3 = f10;
                                            bVarL.f8974d.g(gVar7, 1.0f);
                                            bVarL.f8974d.g(gVar8, -1.0f);
                                            bVarL.f8974d.g(gVar10, 1.0f);
                                            bVarL.f8974d.g(gVar9, -1.0f);
                                        } else {
                                            i10 = i30;
                                            f3 = f10;
                                            bVarL.f8974d.g(gVar7, 1.0f);
                                            bVarL.f8974d.g(gVar8, -1.0f);
                                            bVarL.f8974d.g(gVar10, 1.0f);
                                            bVarL.f8974d.g(gVar9, -1.0f);
                                        }
                                        cVar.c(bVarL);
                                    } else {
                                        f3 = f10;
                                        f4 = f2;
                                        i10 = i30;
                                    }
                                    eVar17 = eVar18;
                                    f9 = f3;
                                }
                            }
                            size = size;
                            f4 = f2;
                            f9 = f9;
                            i10 = i30;
                        }
                        i30 = i10 + 1;
                        arrayList3 = arrayList2;
                        size = size;
                        f2 = f4;
                    }
                }
                if (eVar13 == null || !(eVar13 == eVar14 || z12)) {
                    eVar = eVar14;
                    if (z3 && eVar13 != null) {
                        int i33 = bVar.f9160j;
                        boolean z13 = i33 > 0 && bVar.f9159i == i33;
                        androidx.constraintlayout.core.widgets.e eVar19 = eVar13;
                        androidx.constraintlayout.core.widgets.e eVar20 = eVar19;
                        while (true) {
                            androidx.constraintlayout.core.widgets.c[] cVarArr13 = eVar20.R;
                            if (eVar19 == null) {
                                break;
                            }
                            androidx.constraintlayout.core.widgets.c[] cVarArr14 = eVar19.R;
                            androidx.constraintlayout.core.widgets.e eVar21 = eVar19.p0[i2];
                            while (true) {
                                if (eVar21 == null) {
                                    i7 = 8;
                                    break;
                                }
                                i7 = 8;
                                if (eVar21.i0 != 8) {
                                    break;
                                } else {
                                    eVar21 = eVar21.p0[i2];
                                }
                            }
                            if (eVar21 != null || eVar19 == eVar) {
                                androidx.constraintlayout.core.widgets.c cVar20 = cVarArr14[i4];
                                androidx.constraintlayout.core.g gVar14 = cVar20.f9171i;
                                androidx.constraintlayout.core.widgets.c cVar21 = cVar20.f9168f;
                                androidx.constraintlayout.core.g gVar15 = cVar21 != null ? cVar21.f9171i : null;
                                if (eVar20 != eVar19) {
                                    gVar15 = cVarArr13[i4 + 1].f9171i;
                                } else if (eVar19 == eVar13) {
                                    androidx.constraintlayout.core.widgets.c cVar22 = cVarArr[i4].f9168f;
                                    gVar15 = cVar22 != null ? cVar22.f9171i : null;
                                }
                                int iE2 = cVar20.e();
                                int i34 = i4 + 1;
                                int iE3 = cVarArr14[i34].e();
                                if (eVar21 != null) {
                                    cVar4 = eVar21.R[i4];
                                    cVarArr2 = cVarArr13;
                                    gVar4 = cVar4.f9171i;
                                } else {
                                    cVarArr2 = cVarArr13;
                                    cVar4 = eVar12.R[i34].f9168f;
                                    if (cVar4 != null) {
                                        gVar4 = cVar4.f9171i;
                                    } else {
                                        cVar5 = cVar4;
                                        gVar3 = null;
                                    }
                                    androidx.constraintlayout.core.g gVar16 = cVarArr14[i34].f9171i;
                                    if (cVar5 != null) {
                                        iE3 += cVar5.e();
                                    }
                                    int iE4 = cVarArr2[i34].e() + iE2;
                                    if (gVar14 != null || gVar15 == null || gVar3 == null || gVar16 == null) {
                                        eVar3 = eVar21;
                                        i8 = 8;
                                    } else {
                                        if (eVar19 == eVar13) {
                                            iE4 = eVar13.R[i4].e();
                                        }
                                        int i35 = iE4;
                                        if (eVar19 == eVar) {
                                            iE3 = eVar.R[i34].e();
                                        }
                                        eVar3 = eVar21;
                                        i8 = 8;
                                        cVar.b(gVar14, gVar15, i35, 0.5f, gVar3, gVar16, iE3, z13 ? 8 : 5);
                                    }
                                }
                                androidx.constraintlayout.core.widgets.c cVar23 = cVar4;
                                gVar3 = gVar4;
                                cVar5 = cVar23;
                                androidx.constraintlayout.core.g gVar17 = cVarArr14[i34].f9171i;
                                if (cVar5 != null) {
                                    iE3 += cVar5.e();
                                }
                                int iE5 = cVarArr2[i34].e() + iE2;
                                if (gVar14 != null) {
                                    eVar3 = eVar21;
                                    i8 = 8;
                                } else {
                                    eVar3 = eVar21;
                                    i8 = 8;
                                }
                            } else {
                                eVar3 = eVar21;
                                i8 = i7;
                            }
                            if (eVar19.i0 != i8) {
                                eVar20 = eVar19;
                            }
                            eVar19 = eVar3;
                            eVar20 = eVar20;
                        }
                    } else {
                        int i36 = 8;
                        if (z && eVar13 != null) {
                            int i37 = bVar.f9160j;
                            boolean z14 = i37 > 0 && bVar.f9159i == i37;
                            androidx.constraintlayout.core.widgets.e eVar22 = eVar13;
                            androidx.constraintlayout.core.widgets.e eVar23 = eVar22;
                            while (true) {
                                androidx.constraintlayout.core.widgets.c[] cVarArr15 = eVar22.R;
                                if (eVar23 == null) {
                                    break;
                                }
                                androidx.constraintlayout.core.widgets.c[] cVarArr16 = eVar23.R;
                                androidx.constraintlayout.core.widgets.e eVar24 = eVar23.p0[i2];
                                while (eVar24 != null && eVar24.i0 == i36) {
                                    eVar24 = eVar24.p0[i2];
                                }
                                if (eVar23 == eVar13 || eVar23 == eVar || eVar24 == null) {
                                    eVar2 = eVar22;
                                } else {
                                    if (eVar24 == eVar) {
                                        eVar24 = null;
                                    }
                                    androidx.constraintlayout.core.widgets.c cVar24 = cVarArr16[i4];
                                    androidx.constraintlayout.core.g gVar18 = cVar24.f9171i;
                                    int i38 = i4 + 1;
                                    androidx.constraintlayout.core.g gVar19 = cVarArr15[i38].f9171i;
                                    int iE6 = cVar24.e();
                                    int iE7 = cVarArr16[i38].e();
                                    if (eVar24 != null) {
                                        cVar3 = eVar24.R[i4];
                                        gVar = cVar3.f9171i;
                                        eVar2 = eVar22;
                                        androidx.constraintlayout.core.widgets.c cVar25 = cVar3.f9168f;
                                        gVar2 = cVar25 != null ? cVar25.f9171i : null;
                                    } else {
                                        eVar2 = eVar22;
                                        androidx.constraintlayout.core.widgets.c cVar26 = eVar.R[i4];
                                        gVar = cVar26 != null ? cVar26.f9171i : null;
                                        androidx.constraintlayout.core.g gVar20 = cVarArr16[i38].f9171i;
                                        cVar3 = cVar26;
                                        gVar2 = gVar20;
                                    }
                                    if (cVar3 != null) {
                                        iE7 += cVar3.e();
                                    }
                                    int iE8 = cVarArr15[i38].e() + iE6;
                                    int i39 = z14 ? 8 : 4;
                                    if (gVar18 != null && gVar19 != null && gVar != null && gVar2 != null) {
                                        cVar.b(gVar18, gVar19, iE8, 0.5f, gVar, gVar2, iE7, i39);
                                    }
                                    eVar24 = eVar24;
                                }
                                i36 = 8;
                                if (eVar23.i0 != 8) {
                                    eVar2 = eVar23;
                                }
                                eVar23 = eVar24;
                                eVar22 = eVar2;
                            }
                            cVar2 = cVar;
                            androidx.constraintlayout.core.widgets.c cVar27 = eVar13.R[i4];
                            androidx.constraintlayout.core.widgets.c cVar28 = cVarArr[i4].f9168f;
                            int i40 = i4 + 1;
                            androidx.constraintlayout.core.widgets.c cVar29 = eVar.R[i40];
                            androidx.constraintlayout.core.widgets.c cVar30 = eVar12.R[i40].f9168f;
                            if (cVar28 != null) {
                                if (eVar13 != eVar) {
                                    cVar2.e(cVar27.f9171i, cVar28.f9171i, cVar27.e(), 5);
                                } else if (cVar30 != null) {
                                    cVar2.b(cVar27.f9171i, cVar28.f9171i, cVar27.e(), 0.5f, cVar29.f9171i, cVar30.f9171i, cVar29.e(), 5);
                                }
                            }
                            if (cVar30 != null && eVar13 != eVar) {
                                cVar2.e(cVar29.f9171i, cVar30.f9171i, -cVar29.e(), 5);
                            }
                        }
                        if ((z3 || z) && eVar13 != null && eVar13 != eVar) {
                            cVarArr3 = eVar13.R;
                            androidx.constraintlayout.core.widgets.c cVar31 = cVarArr3[i4];
                            if (eVar == null) {
                                eVar = eVar13;
                            }
                            androidx.constraintlayout.core.widgets.c[] cVarArr17 = eVar.R;
                            i9 = i4 + 1;
                            cVar6 = cVarArr17[i9];
                            cVar7 = cVar31.f9168f;
                            if (cVar7 != null) {
                                gVar5 = cVar7.f9171i;
                            } else {
                                gVar5 = null;
                            }
                            cVar8 = cVar6.f9168f;
                            if (cVar8 != null) {
                                gVar6 = cVar8.f9171i;
                            } else {
                                gVar6 = null;
                            }
                            if (eVar12 != eVar) {
                                androidx.constraintlayout.core.widgets.c cVar32 = eVar12.R[i9].f9168f;
                                gVar6 = cVar32 != null ? cVar32.f9171i : null;
                            }
                            if (eVar13 == eVar) {
                                cVar6 = cVarArr3[i9];
                            }
                            if (gVar5 == null && gVar6 != null) {
                                cVar2.b(cVar31.f9171i, gVar5, cVar31.e(), 0.5f, gVar6, cVar6.f9171i, cVarArr17[i9].e(), 5);
                            }
                        }
                    }
                } else {
                    androidx.constraintlayout.core.widgets.c cVar33 = cVarArr[i4];
                    int i41 = i4 + 1;
                    androidx.constraintlayout.core.widgets.c cVar34 = eVar12.R[i41];
                    androidx.constraintlayout.core.widgets.c cVar35 = cVar33.f9168f;
                    androidx.constraintlayout.core.g gVar21 = cVar35 != null ? cVar35.f9171i : null;
                    androidx.constraintlayout.core.widgets.c cVar36 = cVar34.f9168f;
                    androidx.constraintlayout.core.g gVar22 = cVar36 != null ? cVar36.f9171i : null;
                    androidx.constraintlayout.core.widgets.c cVar37 = eVar13.R[i4];
                    if (eVar14 != null) {
                        cVar34 = eVar14.R[i41];
                    }
                    if (gVar21 == null || gVar22 == null) {
                        eVar = eVar14;
                    } else {
                        float f14 = i2 == 0 ? eVar15.f0 : eVar15.g0;
                        int iE9 = cVar37.e();
                        int iE10 = cVar34.e();
                        androidx.constraintlayout.core.g gVar23 = cVar37.f9171i;
                        androidx.constraintlayout.core.g gVar24 = cVar34.f9171i;
                        androidx.constraintlayout.core.g gVar25 = gVar21;
                        eVar = eVar14;
                        cVar.b(gVar23, gVar25, iE9, f14, gVar22, gVar24, iE10, 7);
                    }
                }
                cVar2 = cVar;
                if (z3) {
                    cVarArr3 = eVar13.R;
                    androidx.constraintlayout.core.widgets.c cVar38 = cVarArr3[i4];
                    if (eVar == null) {
                        eVar = eVar13;
                    }
                    androidx.constraintlayout.core.widgets.c[] cVarArr18 = eVar.R;
                    i9 = i4 + 1;
                    cVar6 = cVarArr18[i9];
                    cVar7 = cVar38.f9168f;
                    if (cVar7 != null) {
                        gVar5 = cVar7.f9171i;
                    } else {
                        gVar5 = null;
                    }
                    cVar8 = cVar6.f9168f;
                    if (cVar8 != null) {
                        gVar6 = cVar8.f9171i;
                    } else {
                        gVar6 = null;
                    }
                    if (eVar12 != eVar) {
                        androidx.constraintlayout.core.widgets.c cVar39 = eVar12.R[i9].f9168f;
                        gVar6 = cVar39 != null ? cVar39.f9171i : null;
                    }
                    if (eVar13 == eVar) {
                        cVar6 = cVarArr3[i9];
                    }
                    if (gVar5 == null) {
                    }
                } else {
                    cVarArr3 = eVar13.R;
                    androidx.constraintlayout.core.widgets.c cVar310 = cVarArr3[i4];
                    if (eVar == null) {
                        eVar = eVar13;
                    }
                    androidx.constraintlayout.core.widgets.c[] cVarArr19 = eVar.R;
                    i9 = i4 + 1;
                    cVar6 = cVarArr19[i9];
                    cVar7 = cVar310.f9168f;
                    if (cVar7 != null) {
                        gVar5 = cVar7.f9171i;
                    } else {
                        gVar5 = null;
                    }
                    cVar8 = cVar6.f9168f;
                    if (cVar8 != null) {
                        gVar6 = cVar8.f9171i;
                    } else {
                        gVar6 = null;
                    }
                    if (eVar12 != eVar) {
                        androidx.constraintlayout.core.widgets.c cVar311 = eVar12.R[i9].f9168f;
                        gVar6 = cVar311 != null ? cVar311.f9171i : null;
                    }
                    if (eVar13 == eVar) {
                        cVar6 = cVarArr3[i9];
                    }
                    if (gVar5 == null) {
                    }
                }
            } else {
                i6 = i14;
            }
            i15 = i5 + 1;
            fVar2 = fVar;
            i14 = i6;
        }
    }

    public static final void n(DineoutMediaContainerView dineoutMediaContainerView, in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar, Integer num, Integer num2) {
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar2 = cVar;
        dineoutMediaContainerView.getClass();
        if (cVar2 == null) {
            return;
        }
        if (num != null && num.intValue() > 0 && num2 != null && num2.intValue() > 0) {
            List list = cVar2.f82814a;
            ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = cVar2.b;
            ObservableField observableField = cVar2.f82815c;
            Float f2 = cVar2.f82816d;
            in.swiggy.android.dls.c cVar3 = cVar2.f82819g;
            boolean z = cVar2.f82820h;
            boolean z2 = cVar2.f82821i;
            boolean z3 = cVar2.f82822j;
            Function0 function0 = cVar2.f82823k;
            Float f3 = cVar2.f82824l;
            long j2 = cVar2.f82825m;
            ObservableBoolean observableBoolean = cVar2.n;
            boolean z4 = cVar2.o;
            list.getClass();
            cVar2 = new in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c(list, exoPlayerCustomVideoModel, observableField, f2, num, num2, cVar3, z, z2, z3, function0, f3, j2, observableBoolean, z4);
        }
        dineoutMediaContainerView.setDataModel(cVar2);
    }

    public static final void o(DlsTextView dlsTextView, DoTextInfoV2 doTextInfoV2) {
        dlsTextView.getClass();
        if (doTextInfoV2 == null || !doTextInfoV2.f79603d) {
            dlsTextView.setVisibility(8);
        } else {
            dlsTextView.setVisibility(0);
            androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
        }
    }

    public static long p(int i2, byte[] bArr) {
        long j2 = 0;
        if (bArr == null) {
            com.google.gson.internal.c.s("in == null");
            return 0L;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | ((long) (bArr[i3] & 255));
        }
        return j2;
    }

    public static byte[] q(byte[] bArr) {
        if (bArr == null) {
            com.google.gson.internal.c.s("in == null");
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static byte[][] r(byte[][] bArr) {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                if (bArr2 != null) {
                }
            }
            byte[][] bArr3 = new byte[bArr.length][];
            for (int i2 = 0; i2 < bArr.length; i2++) {
                byte[] bArr4 = new byte[bArr[i2].length];
                bArr3[i2] = bArr4;
                byte[] bArr5 = bArr[i2];
                System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            }
            return bArr3;
        }
        com.google.gson.internal.c.s("in has null pointers");
        return null;
    }

    public static byte[] s(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static void u(int i2, byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            com.google.gson.internal.c.s("src == null");
            return;
        }
        if (i2 < 0) {
            com.google.gson.internal.c.t("offset hast to be >= 0");
            return;
        }
        if (bArr2.length + i2 > bArr.length) {
            com.google.gson.internal.c.t("src length + offset must not be greater than size of destination");
            return;
        }
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            bArr[i2 + i3] = bArr2[i3];
        }
    }

    public static Object v(byte[] bArr, Class cls) throws ClassNotFoundException, IOException {
        String str;
        org.bouncycastle.pqc.crypto.xmss.t tVar = new org.bouncycastle.pqc.crypto.xmss.t(cls, new ByteArrayInputStream(bArr));
        Object object = tVar.readObject();
        if (tVar.available() != 0) {
            str = "unexpected data found at end of ObjectInputStream";
        } else {
            if (cls.isInstance(object)) {
                return object;
            }
            str = "unexpected class found in ObjectInputStream";
        }
        kotlinx.io.a.B(str);
        return null;
    }

    public static final boolean w(Activity activity, Intent intent) {
        Object failure;
        Object failure2;
        Object failure3;
        SwiggyLynxWebView swiggyLynxWebView;
        SwiggyLynxWebView swiggyLynxWebView2;
        String url;
        String url2;
        intent.getClass();
        String stringExtra = intent.getStringExtra("live_update_channel_id");
        String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = intent.getStringExtra("live_category");
        String str2 = stringExtra2 == null ? "" : stringExtra2;
        String stringExtra3 = intent.getStringExtra("action_key");
        String str3 = stringExtra3 == null ? "" : stringExtra3;
        String stringExtra4 = intent.getStringExtra("deeplink");
        String str4 = stringExtra4 == null ? "" : stringExtra4;
        int intExtra = intent.getIntExtra("live_update_id", 0);
        String str5 = str;
        String str6 = str2;
        com.bumptech.glide.d.H(activity, new in.swiggy.android.notificationkit.pushnotification.n(intExtra, str6, str5, str3, str4, intent.getStringExtra("live_object_value"), intent.getStringExtra("live_widget_variant")));
        String stringExtra5 = intent.getStringExtra("landingActivity");
        String stringExtra6 = intent.getStringExtra("landing_activity");
        if (stringExtra5 == null || StringsKt.T(stringExtra5)) {
            stringExtra5 = null;
        }
        if (stringExtra5 == null) {
            if (stringExtra6 == null || StringsKt.T(stringExtra6)) {
                stringExtra6 = null;
            }
            stringExtra5 = stringExtra6;
        }
        if (stringExtra5 != null) {
            return false;
        }
        if (StringsKt.T(str4)) {
            com.bumptech.glide.d.H(activity, new in.swiggy.android.notificationkit.pushnotification.m(str6, str5, intExtra, str3, str4, LiveUpdateTracker$FailureReason.BLANK_DEEPLINK));
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(str4);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        if (failure == null) {
            com.bumptech.glide.d.H(activity, new in.swiggy.android.notificationkit.pushnotification.m(str6, str5, intExtra, str3, str4, LiveUpdateTracker$FailureReason.UNPARSEABLE_URI));
            return false;
        }
        if ((in.swiggy.android.notificationkit.router.b.a(str5) != null ? in.swiggy.android.dodigitalmenu.liveupdate.b.f45931a : null) == null) {
            com.bumptech.glide.d.H(activity, new in.swiggy.android.notificationkit.pushnotification.m(str6, str5, intExtra, str3, str4, LiveUpdateTracker$FailureReason.NO_HANDLER));
            return false;
        }
        Context applicationContext = activity.getApplicationContext();
        applicationContext.getClass();
        if (StringsKt.T(str4)) {
            return false;
        }
        try {
            failure2 = Uri.parse(str4);
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        if (failure2 instanceof Result.Failure) {
            failure2 = null;
        }
        Uri uri = (Uri) failure2;
        if (uri == null || !kotlin.text.x.q(uri.getScheme(), "swiggydiners", true) || !kotlin.text.x.q(uri.getHost(), "digital-menu", true)) {
            return false;
        }
        String strC = in.swiggy.android.dodigitalmenu.liveupdate.b.c(str3, str4);
        try {
            failure3 = Uri.parse(str4);
        } catch (Throwable th3) {
            kotlin.k kVar4 = Result.b;
            failure3 = new Result.Failure(th3);
        }
        if (failure3 instanceof Result.Failure) {
            failure3 = null;
        }
        Uri uri2 = (Uri) failure3;
        if (uri2 == null) {
            return false;
        }
        WeakReference weakReference = in.swiggy.android.dodigitalmenu.liveupdate.f.b;
        Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
        DoDigitalMenuActivity doDigitalMenuActivity = activity2 instanceof DoDigitalMenuActivity ? (DoDigitalMenuActivity) activity2 : null;
        if (doDigitalMenuActivity == null || !in.swiggy.android.dodigitalmenu.liveupdate.f.a(doDigitalMenuActivity)) {
            doDigitalMenuActivity = null;
        }
        if (doDigitalMenuActivity != null) {
            in.swiggy.android.dodigitalmenu.liveupdate.b.a(doDigitalMenuActivity, uri2, strC);
            return true;
        }
        WeakReference weakReference2 = in.swiggy.android.dodigitalmenu.liveupdate.f.b;
        Activity activity3 = weakReference2 != null ? (Activity) weakReference2.get() : null;
        in.swiggy.android.swiggylynx.liveupdate.a aVar = com.facebook.appevents.f.f16030c;
        if (activity3 == null || aVar == null || !in.swiggy.android.dodigitalmenu.liveupdate.f.a(activity3) || !(activity3 instanceof LynxActivity) || (swiggyLynxWebView = ((LynxActivity) activity3).C0) == null || (url2 = swiggyLynxWebView.getUrl()) == null || (!StringsKt.K(url2, DineoutDigitalMenuResolver.DINEOUT_MENU_WEB_PATH, true) && !StringsKt.K(url2, "dineout/qr", true))) {
            swiggyLynxWebView = null;
        }
        if (swiggyLynxWebView != null) {
            return in.swiggy.android.dodigitalmenu.liveupdate.b.b(applicationContext, swiggyLynxWebView, strC, str4);
        }
        WeakReference weakReference3 = in.swiggy.android.dodigitalmenu.liveupdate.f.b;
        Activity activity4 = weakReference3 != null ? (Activity) weakReference3.get() : null;
        SwiggyLynxWebView swiggyLynxWebView3 = (activity4 == null || in.swiggy.android.dodigitalmenu.liveupdate.f.a(activity4) || com.facebook.appevents.f.f16030c == null || !(activity4 instanceof LynxActivity) || (swiggyLynxWebView2 = ((LynxActivity) activity4).C0) == null || (url = swiggyLynxWebView2.getUrl()) == null || (!StringsKt.K(url, DineoutDigitalMenuResolver.DINEOUT_MENU_WEB_PATH, true) && !StringsKt.K(url, "dineout/qr", true))) ? null : swiggyLynxWebView2;
        if (swiggyLynxWebView3 == null) {
            return false;
        }
        WeakReference weakReference4 = in.swiggy.android.dodigitalmenu.liveupdate.f.b;
        Activity activity5 = weakReference4 != null ? (Activity) weakReference4.get() : null;
        if (activity5 != null && com.facebook.appevents.f.f16030c != null && (activity5 instanceof LynxActivity)) {
            try {
                activity5.startActivity(new Intent(activity5, activity5.getClass()).addFlags(131072));
            } catch (Throwable th4) {
                kotlin.k kVar5 = Result.b;
                new Result.Failure(th4);
            }
        }
        return in.swiggy.android.dodigitalmenu.liveupdate.b.b(applicationContext, swiggyLynxWebView3, strC, str4);
    }

    public static final String x(String str) {
        StringBuilder sb = new StringBuilder(str.length() * 2);
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            sb.append(cCharAt);
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static byte[] y(int i2, byte[] bArr, int i3) {
        if (bArr == null) {
            com.google.gson.internal.c.s("src == null");
            return null;
        }
        if (i2 < 0) {
            com.google.gson.internal.c.t("offset hast to be >= 0");
            return null;
        }
        if (i3 < 0) {
            com.google.gson.internal.c.t("length hast to be >= 0");
            return null;
        }
        if (i2 + i3 > bArr.length) {
            com.google.gson.internal.c.t("offset + length must not be greater then size of source array");
            return null;
        }
        byte[] bArr2 = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr2[i4] = bArr[i2 + i4];
        }
        return bArr2;
    }

    public static androidx.compose.foundation.gestures.snapping.f z(f0 f0Var, androidx.compose.foundation.pager.b0 b0Var, w1 w1Var, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            b0Var = new androidx.compose.foundation.pager.b0();
        }
        androidx.compose.animation.core.u uVarA = androidx.compose.animation.w1.a(mVar);
        boolean z = true;
        androidx.compose.animation.core.i iVarH = w1Var;
        if ((i3 & 8) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            iVarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, Float.valueOf(1.0f), 1);
        }
        i0 i0Var = (i0) mVar;
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
        boolean zG = ((((i2 & 14) ^ 6) > 4 && i0Var.g(f0Var)) || (i2 & 6) == 4) | i0Var.g(uVarA) | i0Var.g(iVarH);
        if ((((i2 & 112) ^ 48) <= 32 || !i0Var.g(b0Var)) && (i2 & 48) != 32) {
            z = false;
        }
        boolean zG2 = zG | z | i0Var.g(dVar) | i0Var.e(layoutDirection.ordinal());
        Object objU = i0Var.U();
        if (zG2 || objU == androidx.compose.runtime.l.f6605a) {
            androidx.compose.foundation.gestures.snapping.f fVar = new androidx.compose.foundation.gestures.snapping.f(new androidx.compose.foundation.gestures.snapping.d(f0Var, new androidx.compose.foundation.pager.q(f0Var, layoutDirection, 0.5f), b0Var), uVarA, iVarH);
            i0Var.t0(fVar);
            objU = fVar;
        }
        return (androidx.compose.foundation.gestures.snapping.f) objU;
    }

    public abstract Object A(androidx.compose.ui.modifier.b bVar);

    public abstract boolean t(androidx.compose.ui.modifier.b bVar);
}
