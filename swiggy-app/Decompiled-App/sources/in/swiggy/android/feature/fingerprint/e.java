package in.swiggy.android.feature.fingerprint;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.style.SuperscriptSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.s0;
import androidx.core.view.d2;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import com.facebook.internal.x;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.play.core.splitinstall.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.expression.o;
import com.swiggy.android.dw.expression.p;
import com.swiggy.android.dw.expression.q;
import com.swiggy.android.dw.expression.t;
import com.swiggy.android.dw.expression.u;
import com.swiggy.android.dw.expression.v;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.common.d0;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.compose.theme.y;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t0;
import in.swiggy.android.nux.loginsignup.j;
import in.swiggy.android.services.devicedetails.DeviceDetailsWorker;
import in.swiggy.android.smart_filters.f;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import io.ktor.http.r;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f48837a;

    public static Bitmap A(Bitmap bitmap, int i2) {
        int i3;
        int i4 = i2;
        if (i4 < 1) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i5 = width * height;
        int[] iArr = new int[i5];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = iArr;
        int i6 = width - 1;
        int i7 = height - 1;
        int i8 = i4 + i4;
        int i9 = i8 + 1;
        int[] iArr3 = new int[i5];
        int[] iArr4 = new int[i5];
        int[] iArr5 = new int[i5];
        int[] iArr6 = new int[Math.max(width, height)];
        char c2 = 2;
        int i10 = (i8 + 2) >> 1;
        int i11 = i10 * i10;
        int i12 = i11 * 256;
        int[] iArr7 = new int[i12];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            iArr7[i14] = i14 / i11;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i9, 3);
        int i15 = i4 + 1;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < height) {
            char c3 = c2;
            int i19 = -i4;
            int i20 = i13;
            int i21 = i20;
            int i22 = i21;
            int i23 = i22;
            int i24 = i23;
            int i25 = i24;
            int i26 = i25;
            int i27 = i26;
            int i28 = i27;
            while (i19 <= i4) {
                int[][] iArr9 = iArr8;
                int[] iArr10 = iArr2;
                int i29 = i13;
                int i30 = iArr10[Math.min(i6, Math.max(i19, i29)) + i17];
                int[] iArr11 = iArr9[i19 + i4];
                iArr11[i29] = (i30 & 16711680) >> 16;
                iArr11[1] = (i30 & 65280) >> 8;
                iArr11[c3] = i30 & 255;
                int iAbs = i15 - Math.abs(i19);
                int i31 = iArr11[i29];
                i20 = (i31 * iAbs) + i20;
                int i32 = iArr11[1];
                i21 = (i32 * iAbs) + i21;
                int i33 = iArr11[c3];
                i22 = (iAbs * i33) + i22;
                if (i19 > 0) {
                    i26 += i31;
                    i27 += i32;
                    i28 += i33;
                } else {
                    i23 += i31;
                    i24 += i32;
                    i25 += i33;
                }
                i19++;
                iArr8 = iArr9;
                iArr2 = iArr10;
                i13 = 0;
            }
            int[][] iArr12 = iArr8;
            int[] iArr13 = iArr2;
            int i34 = i4;
            int i35 = 0;
            while (i35 < width) {
                iArr3[i17] = iArr7[i20];
                iArr4[i17] = iArr7[i21];
                iArr5[i17] = iArr7[i22];
                int i36 = i20 - i23;
                int i37 = i21 - i24;
                int i38 = i22 - i25;
                int[] iArr14 = iArr12[((i34 - i4) + i9) % i9];
                int i39 = i23 - iArr14[0];
                int i40 = i24 - iArr14[1];
                int i41 = i25 - iArr14[c3];
                if (i16 == 0) {
                    i3 = i35;
                    iArr6[i3] = Math.min(i35 + i4 + 1, i6);
                } else {
                    i3 = i35;
                }
                int i42 = iArr13[i18 + iArr6[i3]];
                int i43 = (i42 & 16711680) >> 16;
                iArr14[0] = i43;
                int i44 = (i42 & 65280) >> 8;
                iArr14[1] = i44;
                int i45 = i42 & 255;
                iArr14[c3] = i45;
                int i46 = i26 + i43;
                int i47 = i27 + i44;
                int i48 = i28 + i45;
                i20 = i36 + i46;
                i21 = i37 + i47;
                i22 = i38 + i48;
                i34 = (i34 + 1) % i9;
                int[] iArr15 = iArr12[i34 % i9];
                int i49 = iArr15[0];
                i23 = i39 + i49;
                int i50 = iArr15[1];
                i24 = i40 + i50;
                int i51 = iArr15[c3];
                i25 = i41 + i51;
                i26 = i46 - i49;
                i27 = i47 - i50;
                i28 = i48 - i51;
                i17++;
                i35 = i3 + 1;
            }
            i18 += width;
            i16++;
            c2 = c3;
            iArr8 = iArr12;
            iArr2 = iArr13;
            i13 = 0;
        }
        int[][] iArr16 = iArr8;
        int[] iArr17 = iArr2;
        char c4 = c2;
        int i52 = 0;
        while (i52 < width) {
            int i53 = -i4;
            int i54 = i53 * width;
            int i55 = 0;
            int i56 = 0;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = 0;
            while (i53 <= i4) {
                int iMax = Math.max(0, i54) + i52;
                int[] iArr18 = iArr16[i53 + i2];
                iArr18[0] = iArr3[iMax];
                iArr18[1] = iArr4[iMax];
                iArr18[c4] = iArr5[iMax];
                int iAbs2 = i15 - Math.abs(i53);
                i55 = (iArr3[iMax] * iAbs2) + i55;
                i56 = (iArr4[iMax] * iAbs2) + i56;
                i57 = (iArr5[iMax] * iAbs2) + i57;
                if (i53 > 0) {
                    i61 += iArr18[0];
                    i62 += iArr18[1];
                    i63 += iArr18[c4];
                } else {
                    i58 += iArr18[0];
                    i59 += iArr18[1];
                    i60 += iArr18[c4];
                }
                if (i53 < i7) {
                    i54 += width;
                }
                i53++;
                i4 = i2;
            }
            int i64 = i2;
            int i65 = i52;
            int i66 = 0;
            while (i66 < height) {
                iArr17[i65] = (iArr17[i65] & (-16777216)) | (iArr7[i55] << 16) | (iArr7[i56] << 8) | iArr7[i57];
                int i67 = i55 - i58;
                int i68 = i56 - i59;
                int i69 = i57 - i60;
                int[] iArr19 = iArr16[((i64 - i2) + i9) % i9];
                int i70 = i58 - iArr19[0];
                int i71 = i59 - iArr19[1];
                int i72 = i60 - iArr19[c4];
                int i73 = i66;
                if (i52 == 0) {
                    iArr6[i73] = Math.min(i73 + i15, i7) * width;
                }
                int i74 = iArr6[i73] + i52;
                int i75 = iArr3[i74];
                iArr19[0] = i75;
                int i76 = iArr4[i74];
                iArr19[1] = i76;
                int i77 = iArr5[i74];
                iArr19[c4] = i77;
                int i78 = i61 + i75;
                int i79 = i62 + i76;
                int i80 = i63 + i77;
                i55 = i67 + i78;
                i56 = i68 + i79;
                i57 = i69 + i80;
                i64 = (i64 + 1) % i9;
                int[] iArr20 = iArr16[i64];
                int i81 = iArr20[0];
                i58 = i70 + i81;
                int i82 = iArr20[1];
                i59 = i71 + i82;
                int i83 = iArr20[c4];
                i60 = i72 + i83;
                i61 = i78 - i81;
                i62 = i79 - i82;
                i63 = i80 - i83;
                i65 += width;
                i66 = i73 + 1;
            }
            i52++;
            i4 = i2;
        }
        bitmap.setPixels(iArr17, 0, width, 0, 0, width, height);
        return bitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (r6.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0073, code lost:
    
        if (r6.equals("0") != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean B(u uVar, boolean z) {
        uVar.getClass();
        if (uVar instanceof o) {
            return ((o) uVar).f25452a;
        }
        if (z) {
            if (uVar instanceof q) {
                long j2 = ((q) uVar).f25454a;
                if (j2 == 0 || j2 == 1) {
                    return j2 == 1;
                }
            } else if (uVar instanceof t) {
                String lowerCase = ((t) uVar).f25457a.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode == 97196323) {
                            }
                        } else if (lowerCase.equals("true")) {
                            return true;
                        }
                    } else if (lowerCase.equals("1")) {
                        return true;
                    }
                }
            }
        }
        com.google.gson.internal.c.t("Expected boolean but found ".concat(x0(uVar)));
        return false;
    }

    public static PostableMenuRequest C(PostableMenuRequest postableMenuRequest, String str, String str2, boolean z, String str3, Bundle bundle, f fVar, in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        Object failure;
        String strS;
        postableMenuRequest.getClass();
        fVar.getClass();
        postableMenuRequest.Z(str);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!Intrinsics.e(str, "faster-outlet") && !Intrinsics.e(str, "store-selector")) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        l.c0(postableMenuRequest, str2, boolValueOf, str, str3);
        try {
            k kVar = Result.b;
            Map map = (Map) (bundle != null ? bundle.get("nav_search_meta_map") : null);
            if (map == null || map.isEmpty()) {
                map = null;
            }
            postableMenuRequest.T(map);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("PostableMenuRequest", thA);
        }
        HashMap map2 = fVar.f64441a;
        if (!fVar.f64445f) {
            map2 = null;
        }
        l.e0(postableMenuRequest, map2);
        HashMap map3 = fVar.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map3.size()));
        for (Map.Entry entry : map3.entrySet()) {
            linkedHashMap.put(entry.getKey(), CollectionsKt.E0((List) entry.getValue()));
        }
        l.d0(postableMenuRequest, linkedHashMap);
        PostableMenuRequest postableMenuRequestI = l.i(postableMenuRequest);
        if (aVar != null) {
            String strH = postableMenuRequest.getOfferIds();
            if (strH != null && strH.length() != 0 && aVar.S() <= 0) {
                aVar.F(null);
                aVar.R(null);
            }
            String strH0 = aVar.h0();
            if (strH0 != null && strH0.length() != 0 && (strS = aVar.s()) != null && strS.length() != 0 && aVar.S() > 0) {
                postableMenuRequestI.L(aVar.h0());
                postableMenuRequestI.J(aVar.s());
            }
        }
        return postableMenuRequestI;
    }

    public static final void D(Long l2, long j2, r rVar) {
        rVar.getClass();
        if (l2 == null || l2.longValue() < 0 || Intrinsics.e(rVar, r.f86208g) || l2.longValue() == j2) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l2.longValue() + " bytes, but received " + j2 + " bytes").toString());
    }

    public static final int E(u uVar, u uVar2) {
        Object failure;
        Object failure2;
        uVar.getClass();
        uVar2.getClass();
        try {
            k kVar = Result.b;
            failure = g0(uVar);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        v vVar = (v) failure;
        try {
            failure2 = g0(uVar2);
        } catch (Throwable th2) {
            k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        v vVar2 = (v) (failure2 instanceof Result.Failure ? null : failure2);
        if (vVar != null && vVar2 != null) {
            Long l2 = vVar2.b;
            Long l3 = vVar.b;
            return (l3 == null || l2 == null) ? Double.compare(vVar.f25458a, vVar2.f25458a) : Intrinsics.g(l3.longValue(), l2.longValue());
        }
        if ((uVar instanceof t) && (uVar2 instanceof t)) {
            return ((t) uVar).f25457a.compareTo(((t) uVar2).f25457a);
        }
        com.google.gson.internal.c.t("Comparison requires two numbers or two strings");
        return 0;
    }

    public static void F(int i2, int[] iArr, int[] iArr2) {
        iArr2[i2] = iArr[0];
        iArr2[i2 + 1] = iArr[1];
        iArr2[i2 + 2] = iArr[2];
        iArr2[i2 + 3] = iArr[3];
        iArr2[i2 + 4] = iArr[4];
    }

    public static Map G(String str, boolean z) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return p0.g(new Pair("source-widget-id", str), new Pair("is-cached", String.valueOf(z)));
            }
        }
        return p0.c();
    }

    public static in.swiggy.android.menupage.prefetch.a H(String str, double d2, double d3, PostableMenuRequest postableMenuRequest, String str2, Map map) {
        return new in.swiggy.android.menupage.prefetch.a(str, true, d2, d3, postableMenuRequest, str2, map);
    }

    public static boolean I(int[] iArr, int[] iArr2) {
        for (int i2 = 4; i2 >= 0; i2--) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static int[] J(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            kotlinx.io.a.w();
            return null;
        }
        int[] iArr = new int[5];
        for (int i2 = 0; i2 < 5; i2++) {
            iArr[i2] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static int K(int[] iArr) {
        return iArr[0] & 1;
    }

    public static in.swiggy.android.discovery.viewmodels.l L(int i2, int i3, int i4) {
        if (i2 == -2) {
            return coil.size.b.f13398c;
        }
        int i5 = i2 - i4;
        if (i5 > 0) {
            return new coil.size.a(i5);
        }
        int i6 = i3 - i4;
        if (i6 > 0) {
            return new coil.size.a(i6);
        }
        return null;
    }

    public static final long M(KeyEvent keyEvent) {
        return in.swiggy.android.feature.home.bookinghud.f.b(keyEvent.getKeyCode());
    }

    public static final j N(IFeatureFlags iFeatureFlags) {
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        String value = iFeatureFlags.getValue("login_signup_screen_configuration");
        if (value == null) {
            value = "{\n  \"phoneNumberScreen\": {\n    \"progressText\": \"Your gift is just a few steps away\",\n    \"countryCode\": \"+91\",\n    \"title\": \"Enter your number\",\n    \"button\": \"Continue\",\n    \"error\": {\n      \"invalidMobileNumber\": \"Oh No! The mobile number is invalid.\"\n    },\n    \"phoneNumberField\": \"Mobile Number\"\n  },\n  \"otpScreen\": {\n    \"progressText\": \"Almost there!\",\n    \"title\": \"Enter verification code\",\n    \"subtitlePrefix\": \"Sent to \",\n    \"timerPrefix\": \"Retry again in \",\n    \"callVerificationProgressMessage\": \"Verification via call in progress.\",\n    \"smsButton\": \"Get via SMS\",\n    \"callButton\": \"Get via Call\",\n    \"smsSentMessage\": \"Yay! Code was sent successfully via SMS!\",\n    \"callInitiatedMessage\": \"Yay! Call initiated!\",\n    \"errorMessages\": {\n      \"verificationLimitExceeded\": \"Number of login attempts exceeded. Please try again after some time.\",\n      \"invalidMobileNumber\": \"Oh No! The mobile number is invalid.\",\n      \"somethingWentWrong\": \"Oops! Something went wrong. Please try again later!\"\n    },\n    \"otpVerifyProgress\": {\n      \"mainText\": \"Hold on...\",\n      \"subText\": \"We are validating the OTP\"\n    },\n    \"smsRetryProgress\": {\n      \"mainText\": \"Hold on...\",\n      \"subText\": \"We are sending the OTP again\"\n    },\n    \"callRetryProgress\": {\n      \"mainText\": \"Hold on...\",\n      \"subText\": \"We are initiating the call\"\n    }\n  },\n  \"userNameScreen\": {\n    \"progressText\": \"Ready to claim your gift?\",\n    \"title\": \"What's your name?\",\n    \"nameHint\": \"Enter Full Name\",\n    \"buttonText\": \"Claim your gift\",\n    \"nameCharacterLimit\": 25,\n    \"trailingSpaceError\": \"Oops! First character of the name should not be a space.\",\n    \"characterLimitError\": \"Uh-oh! Maximum character limit reached!\"\n  },\n  \"locationRationaleBottomSheet\": {\n    \"title\": \"Giving location access will help us show you the best restaurants and products!\",\n    \"positiveButton\": \"Allow location access\",\n    \"negativeButton\": \"Enter location manually\"\n  },\n  \"genericErrorDialog\": {\n    \"title\": \"Oops! Something went wrong\",\n    \"description\": \"Please try again later\",\n    \"button\": \"OK\"\n  },\n  \"sessionExpiredDialog\": {\n    \"title\": \"Uh Oh! Session Expired\",\n    \"description\": \"Your session expired, please login again.\",\n    \"button\": \"Login Again\"\n  },\n  \"noNetworkDialog\": {\n    \"title\": \"Connection error\",\n    \"description\": \"Please check your internet connection and try again.\",\n    \"button\": \"OK\"\n  }\n}";
        }
        aVar.getClass();
        return (j) aVar.b(value, j.Companion.serializer());
    }

    public static final in.swiggy.android.tejas.feature.listing.searchbar.model.a O(String str) {
        try {
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(str, in.swiggy.android.tejas.feature.listing.searchbar.model.a.class);
            objA.getClass();
            return (in.swiggy.android.tejas.feature.listing.searchbar.model.a) objA;
        } catch (Exception e2) {
            w.l("DiscoverySearchViewModel", e2);
            return new in.swiggy.android.tejas.feature.listing.searchbar.model.a(new in.swiggy.android.tejas.feature.listing.searchbar.model.b(0));
        }
    }

    public static coil.size.f P(coil.size.e eVar) {
        View view = eVar.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        in.swiggy.android.discovery.viewmodels.l lVarL = L(layoutParams == null ? -1 : layoutParams.width, view.getWidth(), view.getPaddingRight() + view.getPaddingLeft());
        if (lVarL == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        in.swiggy.android.discovery.viewmodels.l lVarL2 = L(layoutParams2 != null ? layoutParams2.height : -1, view.getHeight(), view.getPaddingBottom() + view.getPaddingTop());
        if (lVarL2 == null) {
            return null;
        }
        return new coil.size.f(lVarL, lVarL2);
    }

    public static final int Q(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final int R(KeyEvent keyEvent) {
        return keyEvent.getUnicodeChar();
    }

    public static boolean S(int[] iArr, int[] iArr2) {
        for (int i2 = 4; i2 >= 0; i2--) {
            int i3 = iArr[i2] ^ Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE ^ iArr2[i2];
            if (i3 < i4) {
                return false;
            }
            if (i3 > i4) {
                return true;
            }
        }
        return true;
    }

    public static final boolean T(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar) {
        List<String> listJ = a0.j(kVar.f75016h, kVar.f75017i, kVar.f75018j);
        if ((listJ instanceof Collection) && listJ.isEmpty()) {
            return false;
        }
        for (String str : listJ) {
            if (!(str == null || StringsKt.T(str))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean U(KeyEvent keyEvent) {
        return keyEvent.isCtrlPressed();
    }

    public static final boolean V(Uri uri) {
        return (Intrinsics.e(uri.getScheme(), "swiggydiners") && Intrinsics.e(uri.getHost(), "cart") && !uri.getPathSegments().isEmpty()) ? false : true;
    }

    public static final boolean W(String str) {
        String str2;
        if (str == null || (str2 = (String) StringsKt__StringsKt.split$default(str, new String[]{"?"}, false, 0, 6, null).get(0)) == null) {
            return false;
        }
        return StringsKt.K(str2, "swiggydiners", true);
    }

    public static final boolean X(u uVar, u uVar2) {
        Object failure;
        Object failure2;
        Long l2;
        uVar.getClass();
        uVar2.getClass();
        try {
            k kVar = Result.b;
            failure = g0(uVar);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        v vVar = (v) failure;
        try {
            failure2 = g0(uVar2);
        } catch (Throwable th2) {
            k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        v vVar2 = (v) (failure2 instanceof Result.Failure ? null : failure2);
        if (vVar == null || vVar2 == null) {
            return Intrinsics.e(uVar, uVar2);
        }
        Long l3 = vVar.b;
        if (l3 == null || (l2 = vVar2.b) == null) {
            return vVar.f25458a == vVar2.f25458a;
        }
        return Intrinsics.e(l3, l2);
    }

    public static boolean Y(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean Z(KeyEvent keyEvent) {
        return keyEvent.isShiftPressed();
    }

    public static final void a(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1249274641);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(kVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            androidx.compose.ui.q qVarC = androidx.compose.ui.draw.n.c(n2.b(35.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(nVar, 19.0f)), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.bg_actual_price, i0Var, 0), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            g(kVar, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, false, androidx.compose.foundation.layout.k.m(4.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), i0Var, (i3 & 14) | 221616, 8);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.d(kVar, i2, i4);
        }
    }

    public static boolean a0(int[] iArr) {
        for (int i2 = 0; i2 < 5; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final void b(int i2, int i3, Function1 function1, m mVar, int i4) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1933721766);
        int i5 = (i0Var.e(i2) ? 4 : 2) | i4 | (i0Var.e(i3) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1146242351, new in.swiggy.android.composer.feature.smartNudges.ui.a(i2, i3, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.smartNudges.ui.a(i2, i3, i4, function1);
        }
    }

    public static in.swiggy.android.track.c b0(String str) {
        return new in.swiggy.android.track.c(str);
    }

    public static final void c(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, in.swiggy.android.widget.menu.combo.item.compose.g gVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, m mVar, int i2) {
        Function0 function5;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1773214121);
        int i3 = i2 | (i0Var.g(kVar) ? 4 : 2) | (i0Var.g(gVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function4) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            boolean zT = T(kVar);
            boolean z = (!kVar.y || (str = kVar.z) == null || StringsKt.T(str)) ? false : true;
            boolean z2 = kVar.x && !kVar.s;
            n nVar = n.b;
            boolean z3 = z;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 16.0f, 20.0f, 8.0f, 20.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            if (zT) {
                i0Var.j0(-1964689057);
                m(kVar, gVar, function4, i0Var, (i3 & 126) | ((i3 >> 12) & 896));
                h.D(nVar, 12.0f, i0Var, false);
            } else {
                i0Var.j0(-1975343261);
                i0Var.s(false);
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            boolean z4 = z2;
            if (i0Var.S) {
                function5 = function6;
                i0Var.l(function5);
            } else {
                function5 = function6;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var, function9, i0Var, function10);
            r1 r1VarH = h.h(i0Var, qVarD2, function11, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function8);
            androidx.activity.a.u(iHashCode3, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function11);
            h(0, i0Var, kVar.C, kVar.b);
            n1.a(i0Var, n2.g(nVar, 4.0f));
            f(48, i0Var, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), kVar.f75010a);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            d(kVar, i0Var, i3 & 14);
            n1.a(i0Var, n2.g(nVar, 12.0f));
            j(kVar.f75015g, true, function3, i0Var, ((i3 >> 9) & 896) | 48);
            i0Var.s(true);
            if (z3 || z4) {
                i0Var.j0(-92134059);
                androidx.compose.ui.q qVarO = nVar;
                if (z3) {
                    qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                }
                k(kVar, z3, function0, function1, function2, qVarO, i0Var, i3 & 65422);
            } else {
                i0Var.j0(-103783425);
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.e(kVar, gVar, function0, function1, function2, function3, function4, i2, 0);
        }
    }

    public static in.swiggy.android.track.d c0(String str, boolean z) {
        return new in.swiggy.android.track.d(str, z);
    }

    public static final void d(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, m mVar, int i2) {
        androidx.compose.ui.q qVarA;
        boolean z;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1426255931);
        int i3 = (i0Var.g(kVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = kVar.D;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            n nVar = n.b;
            if (str == null) {
                i0Var.j0(-520861767);
                i0Var.s(false);
                qVarA = null;
            } else {
                i0Var.j0(-520861766);
                boolean zG = i0Var.g(str);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.header_widget.c(str, 24);
                    i0Var.t0(objU);
                }
                qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
                i0Var.s(false);
            }
            if (qVarA == null) {
                qVarA = nVar;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            g(kVar, TextStyleV2.BODY1_NEUTRAL_MEDIUM, null, false, false, null, i0Var, (i3 & 14) | 48, 60);
            String str2 = kVar.f75013e;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var.j0(-572193738);
                z = false;
            } else {
                z = false;
                x0.t(i0Var, -572193737, nVar, 8.0f, i0Var);
                s(48, i0Var, str2, false);
            }
            i0Var.s(z);
            i0Var.s(true);
            String str3 = kVar.f75014f;
            String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            if (str4 == null) {
                i0Var.j0(1203501814);
                z2 = false;
            } else {
                z2 = false;
                x0.t(i0Var, 1203501815, nVar, 4.0f, i0Var);
                r(str4, i0Var, 0);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(kVar, i2, 7);
        }
    }

    public static void d0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr[0]) & 4294967295L;
        int i2 = 1;
        long j8 = j7 * j2;
        iArr3[0] = (int) j8;
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        long j9 = (j8 >>> 32) + (j7 * j3);
        iArr3[1] = (int) j9;
        long j10 = (j9 >>> 32) + (j7 * j4);
        iArr3[2] = (int) j10;
        long j11 = (j10 >>> 32) + (j7 * j5);
        iArr3[3] = (int) j11;
        long j12 = (j7 * j6) + (j11 >>> 32);
        iArr3[4] = (int) j12;
        int i3 = 5;
        iArr3[5] = (int) (j12 >>> 32);
        while (true) {
            int i4 = i2;
            if (i4 >= i3) {
                return;
            }
            long j13 = ((long) iArr[i4]) & 4294967295L;
            long j14 = (j13 * j2) + (((long) iArr3[i4]) & 4294967295L);
            iArr3[i4] = (int) j14;
            i2 = i4 + 1;
            char c3 = c2;
            long j15 = (j13 * j3) + (((long) iArr3[i2]) & 4294967295L) + (j14 >>> c2);
            iArr3[i2] = (int) j15;
            int i5 = i4 + 2;
            long j16 = j6;
            long j17 = (j13 * j4) + (((long) iArr3[i5]) & 4294967295L) + (j15 >>> c3);
            iArr3[i5] = (int) j17;
            long j18 = j17 >>> c3;
            int i6 = i4 + 3;
            long j19 = (j13 * j5) + (((long) iArr3[i6]) & 4294967295L) + j18;
            iArr3[i6] = (int) j19;
            long j20 = j19 >>> c3;
            int i7 = i4 + 4;
            long j21 = (j13 * j16) + (((long) iArr3[i7]) & 4294967295L) + j20;
            iArr3[i7] = (int) j21;
            iArr3[i4 + 5] = (int) (j21 >>> c3);
            c2 = c3;
            j6 = j16;
            i3 = 5;
        }
    }

    public static final void e(String str, int i2, int i3, androidx.compose.ui.q qVar, boolean z, m mVar, int i4) {
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1432556894);
        int i5 = (i0Var2.g(str) ? 4 : 2) | i4 | (i0Var2.e(i2) ? 32 : 16) | (i0Var2.e(i3) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            qVar2 = qVar;
            i5 |= i0Var2.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            qVar2 = qVar;
        }
        int i6 = i5 | (i0Var2.h(z) ? 16384 : 8192);
        if (i0Var2.Z(i6 & 1, (i6 & 9363) != 9362)) {
            i0Var2.j0(1866375751);
            b0 b0Var = (b0) i0Var2.k(c0.f44682a);
            i0Var2.s(false);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var2, 0);
            i0Var = i0Var2;
            coil.compose.l.b(in.swiggy.android.widget.compose.kit.r.a(i2, i3, 200, null, str, true, z, false, false), null, qVar2, cVarA0, cVarA0, cVarA0, null, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, ((i6 >> 3) & 896) | 299056, 6, 15296);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.c(str, i2, i3, qVar, z, i4);
        }
    }

    public static int e0(int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = 0;
        long j2 = 4294967295L;
        long j3 = ((long) iArr2[0]) & 4294967295L;
        long j4 = ((long) iArr2[1]) & 4294967295L;
        long j5 = ((long) iArr2[2]) & 4294967295L;
        long j6 = ((long) iArr2[3]) & 4294967295L;
        long j7 = ((long) iArr2[4]) & 4294967295L;
        long j8 = 0;
        while (i2 < 5) {
            long j9 = j2;
            long j10 = ((long) iArr[i2]) & j9;
            int i3 = i2;
            long j11 = (j10 * j3) + (((long) iArr3[i2]) & j9);
            iArr3[i3] = (int) j11;
            int i4 = i3 + 1;
            long j12 = (j10 * j4) + (((long) iArr3[i4]) & j9) + (j11 >>> 32);
            iArr3[i4] = (int) j12;
            int i5 = i3 + 2;
            long j13 = (j10 * j5) + (((long) iArr3[i5]) & j9) + (j12 >>> 32);
            iArr3[i5] = (int) j13;
            int i6 = i3 + 3;
            long j14 = (j10 * j6) + (((long) iArr3[i6]) & j9) + (j13 >>> 32);
            iArr3[i6] = (int) j14;
            int i7 = i3 + 4;
            long j15 = (j10 * j7) + (((long) iArr3[i7]) & j9) + (j14 >>> 32);
            iArr3[i7] = (int) j15;
            int i8 = i3 + 5;
            long j16 = (j15 >>> 32) + (((long) iArr3[i8]) & j9) + j8;
            iArr3[i8] = (int) j16;
            j8 = j16 >>> 32;
            j2 = j9;
            j3 = j3;
            i2 = i4;
        }
        return (int) j8;
    }

    public static final void f(int i2, m mVar, androidx.compose.ui.q qVar, String str) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1680566600);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVar, 4, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 11);
        }
    }

    public static MiniMxnFragment f0(Bundle bundle) {
        MiniMxnFragment miniMxnFragment = new MiniMxnFragment();
        miniMxnFragment.setArguments(bundle);
        return miniMxnFragment;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:120:0x021e A[LOOP:1: B:119:0x021c->B:120:0x021e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0265  */
    /* JADX WARN: Code duplicated, block: B:127:0x0276  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x010b  */
    public static final void g(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, TextStyleV2 textStyleV2, TextColor textColor, boolean z, boolean z2, androidx.compose.ui.q qVar, m mVar, int i2, int i3) {
        boolean z3;
        int i4;
        int i5;
        int i6;
        androidx.compose.ui.q qVar2;
        int i7;
        boolean z4;
        i0 i0Var;
        TextColor textColor2;
        boolean z5;
        boolean z6;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        TextColor textColor3;
        boolean z7;
        androidx.compose.ui.q qVar4;
        String str;
        boolean z8;
        boolean z9;
        Object objU;
        String str2;
        androidx.compose.ui.text.style.k kVar2;
        StringBuilder sb;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i8;
        androidx.compose.ui.text.h hVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1633227778);
        int i9 = (i2 & 6) == 0 ? (i0Var2.g(kVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i9 |= i0Var2.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 != 0) {
            i9 |= 384;
        } else if ((i2 & 384) == 0) {
            i9 |= i0Var2.e(textColor == null ? -1 : textColor.ordinal()) ? 256 : 128;
        }
        int i11 = i3 & 8;
        if (i11 == 0) {
            if ((i2 & 3072) == 0) {
                z3 = z;
                i9 |= i0Var2.h(z3) ? 2048 : 1024;
            }
            i4 = i3 & 16;
            if (i4 != 0) {
                if ((i2 & 24576) == 0) {
                    if (i0Var2.h(z2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i9 |= i5;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    if ((196608 & i2) == 0) {
                        qVar2 = qVar;
                        if (i0Var2.g(qVar2)) {
                            i7 = 131072;
                        } else {
                            i7 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i9 |= i7;
                    }
                    if ((74899 & i9) != 74898) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i0Var2.Z(i9 & 1, z4)) {
                        if (i10 != 0) {
                            textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        } else {
                            textColor3 = textColor;
                        }
                        if (i11 != 0) {
                            z7 = false;
                        } else {
                            z7 = z3;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            qVar4 = n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        String str3 = kVar.f75011c;
                        str = kVar.f75012d;
                        boolean zG = i0Var2.g(str3) | i0Var2.g(str);
                        if ((i9 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z8 | zG | ((57344 & i9) == 16384);
                        objU = i0Var2.U();
                        if (z9 || objU == androidx.compose.runtime.l.f6605a) {
                            if (!z5) {
                                str = null;
                            }
                            str2 = kVar.f75011c;
                            kVar2 = androidx.compose.ui.text.style.k.f8661d;
                            if (str != null || StringsKt.T(str)) {
                                sb = new StringBuilder(16);
                                new ArrayList();
                                arrayList = new ArrayList();
                                new ArrayList();
                                sb.append(str2);
                                if (z7) {
                                    arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                                }
                                String string = sb.toString();
                                arrayList2 = new ArrayList(arrayList.size());
                                size = arrayList.size();
                                for (i8 = 0; i8 < size; i8++) {
                                    arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                                }
                                hVar = new androidx.compose.ui.text.h(string, arrayList2);
                            } else {
                                Spanned spannedFromHtml = Html.fromHtml(str, 63);
                                spannedFromHtml.getClass();
                                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
                                dVar.c(spannedFromHtml.toString());
                                if (z7) {
                                    dVar.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439), 0, spannedFromHtml.length());
                                }
                                Object[] spans = spannedFromHtml.getSpans(0, spannedFromHtml.length(), SuperscriptSpan.class);
                                spans.getClass();
                                for (Object obj : spans) {
                                    SuperscriptSpan superscriptSpan = (SuperscriptSpan) obj;
                                    s0 s0Var = new s0(0L, com.google.android.gms.dynamite.f.o0(10), null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65277);
                                    int spanStart = spannedFromHtml.getSpanStart(superscriptSpan);
                                    if (spanStart < 0) {
                                        spanStart = 0;
                                    }
                                    int spanEnd = spannedFromHtml.getSpanEnd(superscriptSpan);
                                    int length = spannedFromHtml.length();
                                    if (spanEnd > length) {
                                        spanEnd = length;
                                    }
                                    dVar.a(s0Var, spanStart, spanEnd);
                                }
                                hVar = dVar.j();
                            }
                            objU = hVar;
                            i0Var2.t0(objU);
                        }
                        int i12 = ((i9 >> 15) & 14) | 1597440;
                        int i13 = i9 << 3;
                        i0Var = i0Var2;
                        x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i12 | (i13 & 896) | (i13 & 7168), 1952);
                        z6 = z7;
                        qVar3 = qVar4;
                        textColor2 = textColor3;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        textColor2 = textColor;
                        z5 = z2;
                        z6 = z3;
                        qVar3 = qVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
                    }
                }
                i9 |= 196608;
                qVar2 = qVar;
                if ((74899 & i9) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i0Var2.Z(i9 & 1, z4)) {
                    if (i10 != 0) {
                        textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } else {
                        textColor3 = textColor;
                    }
                    if (i11 != 0) {
                        z7 = false;
                    } else {
                        z7 = z3;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    String str4 = kVar.f75011c;
                    str = kVar.f75012d;
                    boolean zG2 = i0Var2.g(str4) | i0Var2.g(str);
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | zG2 | ((57344 & i9) == 16384);
                    objU = i0Var2.U();
                    if (z9) {
                        if (!z5) {
                            str = null;
                        }
                        str2 = kVar.f75011c;
                        kVar2 = androidx.compose.ui.text.style.k.f8661d;
                        if (str != null) {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string2 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string2, arrayList2);
                        } else {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string3 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string3, arrayList2);
                        }
                        objU = hVar;
                        i0Var2.t0(objU);
                    } else {
                        if (!z5) {
                            str = null;
                        }
                        str2 = kVar.f75011c;
                        kVar2 = androidx.compose.ui.text.style.k.f8661d;
                        if (str != null) {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string4 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string4, arrayList2);
                        } else {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string5 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string5, arrayList2);
                        }
                        objU = hVar;
                        i0Var2.t0(objU);
                    }
                    int i14 = ((i9 >> 15) & 14) | 1597440;
                    int i15 = i9 << 3;
                    i0Var = i0Var2;
                    x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i14 | (i15 & 896) | (i15 & 7168), 1952);
                    z6 = z7;
                    qVar3 = qVar4;
                    textColor2 = textColor3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    textColor2 = textColor;
                    z5 = z2;
                    z6 = z3;
                    qVar3 = qVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
                }
            }
            i9 |= 24576;
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    qVar2 = qVar;
                    if (i0Var2.g(qVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i9 |= i7;
                }
                if ((74899 & i9) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i0Var2.Z(i9 & 1, z4)) {
                    if (i10 != 0) {
                        textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } else {
                        textColor3 = textColor;
                    }
                    if (i11 != 0) {
                        z7 = false;
                    } else {
                        z7 = z3;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    String str5 = kVar.f75011c;
                    str = kVar.f75012d;
                    boolean zG3 = i0Var2.g(str5) | i0Var2.g(str);
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | zG3 | ((57344 & i9) == 16384);
                    objU = i0Var2.U();
                    if (z9) {
                        if (!z5) {
                            str = null;
                        }
                        str2 = kVar.f75011c;
                        kVar2 = androidx.compose.ui.text.style.k.f8661d;
                        if (str != null) {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string6 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string6, arrayList2);
                        } else {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string7 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string7, arrayList2);
                        }
                        objU = hVar;
                        i0Var2.t0(objU);
                    } else {
                        if (!z5) {
                            str = null;
                        }
                        str2 = kVar.f75011c;
                        kVar2 = androidx.compose.ui.text.style.k.f8661d;
                        if (str != null) {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string8 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string8, arrayList2);
                        } else {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string9 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string9, arrayList2);
                        }
                        objU = hVar;
                        i0Var2.t0(objU);
                    }
                    int i16 = ((i9 >> 15) & 14) | 1597440;
                    int i17 = i9 << 3;
                    i0Var = i0Var2;
                    x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i16 | (i17 & 896) | (i17 & 7168), 1952);
                    z6 = z7;
                    qVar3 = qVar4;
                    textColor2 = textColor3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    textColor2 = textColor;
                    z5 = z2;
                    z6 = z3;
                    qVar3 = qVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
                }
            }
            i9 |= 196608;
            qVar2 = qVar;
            if ((74899 & i9) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i0Var2.Z(i9 & 1, z4)) {
                if (i10 != 0) {
                    textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                } else {
                    textColor3 = textColor;
                }
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    qVar4 = n.b;
                } else {
                    qVar4 = qVar2;
                }
                String str6 = kVar.f75011c;
                str = kVar.f75012d;
                boolean zG4 = i0Var2.g(str6) | i0Var2.g(str);
                if ((i9 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | zG4 | ((57344 & i9) == 16384);
                objU = i0Var2.U();
                if (z9) {
                    if (!z5) {
                        str = null;
                    }
                    str2 = kVar.f75011c;
                    kVar2 = androidx.compose.ui.text.style.k.f8661d;
                    if (str != null) {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string10 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string10, arrayList2);
                    } else {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string11 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string11, arrayList2);
                    }
                    objU = hVar;
                    i0Var2.t0(objU);
                } else {
                    if (!z5) {
                        str = null;
                    }
                    str2 = kVar.f75011c;
                    kVar2 = androidx.compose.ui.text.style.k.f8661d;
                    if (str != null) {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string12 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string12, arrayList2);
                    } else {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string13 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string13, arrayList2);
                    }
                    objU = hVar;
                    i0Var2.t0(objU);
                }
                int i18 = ((i9 >> 15) & 14) | 1597440;
                int i19 = i9 << 3;
                i0Var = i0Var2;
                x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i18 | (i19 & 896) | (i19 & 7168), 1952);
                z6 = z7;
                qVar3 = qVar4;
                textColor2 = textColor3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                textColor2 = textColor;
                z5 = z2;
                z6 = z3;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
            }
        }
        i9 |= 3072;
        z3 = z;
        i4 = i3 & 16;
        if (i4 != 0) {
            if ((i2 & 24576) == 0) {
                if (i0Var2.h(z2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i9 |= i5;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    qVar2 = qVar;
                    if (i0Var2.g(qVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i9 |= i7;
                }
                if ((74899 & i9) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i0Var2.Z(i9 & 1, z4)) {
                    if (i10 != 0) {
                        textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } else {
                        textColor3 = textColor;
                    }
                    if (i11 != 0) {
                        z7 = false;
                    } else {
                        z7 = z3;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        qVar4 = n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    String str7 = kVar.f75011c;
                    str = kVar.f75012d;
                    boolean zG5 = i0Var2.g(str7) | i0Var2.g(str);
                    if ((i9 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | zG5 | ((57344 & i9) == 16384);
                    objU = i0Var2.U();
                    if (z9) {
                        if (!z5) {
                            str = null;
                        }
                        str2 = kVar.f75011c;
                        kVar2 = androidx.compose.ui.text.style.k.f8661d;
                        if (str != null) {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string14 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string14, arrayList2);
                        } else {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string15 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string15, arrayList2);
                        }
                        objU = hVar;
                        i0Var2.t0(objU);
                    } else {
                        if (!z5) {
                            str = null;
                        }
                        str2 = kVar.f75011c;
                        kVar2 = androidx.compose.ui.text.style.k.f8661d;
                        if (str != null) {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string16 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string16, arrayList2);
                        } else {
                            sb = new StringBuilder(16);
                            new ArrayList();
                            arrayList = new ArrayList();
                            new ArrayList();
                            sb.append(str2);
                            if (z7) {
                                arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                            }
                            String string17 = sb.toString();
                            arrayList2 = new ArrayList(arrayList.size());
                            size = arrayList.size();
                            while (i8 < size) {
                                arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                            }
                            hVar = new androidx.compose.ui.text.h(string17, arrayList2);
                        }
                        objU = hVar;
                        i0Var2.t0(objU);
                    }
                    int i110 = ((i9 >> 15) & 14) | 1597440;
                    int i111 = i9 << 3;
                    i0Var = i0Var2;
                    x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i110 | (i111 & 896) | (i111 & 7168), 1952);
                    z6 = z7;
                    qVar3 = qVar4;
                    textColor2 = textColor3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    textColor2 = textColor;
                    z5 = z2;
                    z6 = z3;
                    qVar3 = qVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
                }
            }
            i9 |= 196608;
            qVar2 = qVar;
            if ((74899 & i9) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i0Var2.Z(i9 & 1, z4)) {
                if (i10 != 0) {
                    textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                } else {
                    textColor3 = textColor;
                }
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    qVar4 = n.b;
                } else {
                    qVar4 = qVar2;
                }
                String str8 = kVar.f75011c;
                str = kVar.f75012d;
                boolean zG6 = i0Var2.g(str8) | i0Var2.g(str);
                if ((i9 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | zG6 | ((57344 & i9) == 16384);
                objU = i0Var2.U();
                if (z9) {
                    if (!z5) {
                        str = null;
                    }
                    str2 = kVar.f75011c;
                    kVar2 = androidx.compose.ui.text.style.k.f8661d;
                    if (str != null) {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string18 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string18, arrayList2);
                    } else {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string19 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string19, arrayList2);
                    }
                    objU = hVar;
                    i0Var2.t0(objU);
                } else {
                    if (!z5) {
                        str = null;
                    }
                    str2 = kVar.f75011c;
                    kVar2 = androidx.compose.ui.text.style.k.f8661d;
                    if (str != null) {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string110 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string110, arrayList2);
                    } else {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string111 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string111, arrayList2);
                    }
                    objU = hVar;
                    i0Var2.t0(objU);
                }
                int i112 = ((i9 >> 15) & 14) | 1597440;
                int i113 = i9 << 3;
                i0Var = i0Var2;
                x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i112 | (i113 & 896) | (i113 & 7168), 1952);
                z6 = z7;
                qVar3 = qVar4;
                textColor2 = textColor3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                textColor2 = textColor;
                z5 = z2;
                z6 = z3;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
            }
        }
        i9 |= 24576;
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                qVar2 = qVar;
                if (i0Var2.g(qVar2)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i9 |= i7;
            }
            if ((74899 & i9) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i0Var2.Z(i9 & 1, z4)) {
                if (i10 != 0) {
                    textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                } else {
                    textColor3 = textColor;
                }
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    qVar4 = n.b;
                } else {
                    qVar4 = qVar2;
                }
                String str9 = kVar.f75011c;
                str = kVar.f75012d;
                boolean zG7 = i0Var2.g(str9) | i0Var2.g(str);
                if ((i9 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | zG7 | ((57344 & i9) == 16384);
                objU = i0Var2.U();
                if (z9) {
                    if (!z5) {
                        str = null;
                    }
                    str2 = kVar.f75011c;
                    kVar2 = androidx.compose.ui.text.style.k.f8661d;
                    if (str != null) {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string112 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string112, arrayList2);
                    } else {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string113 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string113, arrayList2);
                    }
                    objU = hVar;
                    i0Var2.t0(objU);
                } else {
                    if (!z5) {
                        str = null;
                    }
                    str2 = kVar.f75011c;
                    kVar2 = androidx.compose.ui.text.style.k.f8661d;
                    if (str != null) {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string114 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string114, arrayList2);
                    } else {
                        sb = new StringBuilder(16);
                        new ArrayList();
                        arrayList = new ArrayList();
                        new ArrayList();
                        sb.append(str2);
                        if (z7) {
                            arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                        }
                        String string115 = sb.toString();
                        arrayList2 = new ArrayList(arrayList.size());
                        size = arrayList.size();
                        while (i8 < size) {
                            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                        }
                        hVar = new androidx.compose.ui.text.h(string115, arrayList2);
                    }
                    objU = hVar;
                    i0Var2.t0(objU);
                }
                int i114 = ((i9 >> 15) & 14) | 1597440;
                int i115 = i9 << 3;
                i0Var = i0Var2;
                x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i114 | (i115 & 896) | (i115 & 7168), 1952);
                z6 = z7;
                qVar3 = qVar4;
                textColor2 = textColor3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                textColor2 = textColor;
                z5 = z2;
                z6 = z3;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
            }
        }
        i9 |= 196608;
        qVar2 = qVar;
        if ((74899 & i9) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (i0Var2.Z(i9 & 1, z4)) {
            if (i10 != 0) {
                textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            } else {
                textColor3 = textColor;
            }
            if (i11 != 0) {
                z7 = false;
            } else {
                z7 = z3;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i6 != 0) {
                qVar4 = n.b;
            } else {
                qVar4 = qVar2;
            }
            String str10 = kVar.f75011c;
            str = kVar.f75012d;
            boolean zG8 = i0Var2.g(str10) | i0Var2.g(str);
            if ((i9 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z8 | zG8 | ((57344 & i9) == 16384);
            objU = i0Var2.U();
            if (z9) {
                if (!z5) {
                    str = null;
                }
                str2 = kVar.f75011c;
                kVar2 = androidx.compose.ui.text.style.k.f8661d;
                if (str != null) {
                    sb = new StringBuilder(16);
                    new ArrayList();
                    arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(str2);
                    if (z7) {
                        arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                    }
                    String string116 = sb.toString();
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    while (i8 < size) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                    }
                    hVar = new androidx.compose.ui.text.h(string116, arrayList2);
                } else {
                    sb = new StringBuilder(16);
                    new ArrayList();
                    arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(str2);
                    if (z7) {
                        arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                    }
                    String string117 = sb.toString();
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    while (i8 < size) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                    }
                    hVar = new androidx.compose.ui.text.h(string117, arrayList2);
                }
                objU = hVar;
                i0Var2.t0(objU);
            } else {
                if (!z5) {
                    str = null;
                }
                str2 = kVar.f75011c;
                kVar2 = androidx.compose.ui.text.style.k.f8661d;
                if (str != null) {
                    sb = new StringBuilder(16);
                    new ArrayList();
                    arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(str2);
                    if (z7) {
                        arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                    }
                    String string118 = sb.toString();
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    while (i8 < size) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                    }
                    hVar = new androidx.compose.ui.text.h(string118, arrayList2);
                } else {
                    sb = new StringBuilder(16);
                    new ArrayList();
                    arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(str2);
                    if (z7) {
                        arrayList.add(new androidx.compose.ui.text.c(null, 0, str2.length(), 8, new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, kVar2, null, 61439)));
                    }
                    String string119 = sb.toString();
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    while (i8 < size) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                    }
                    hVar = new androidx.compose.ui.text.h(string119, arrayList2);
                }
                objU = hVar;
                i0Var2.t0(objU);
            }
            int i116 = ((i9 >> 15) & 14) | 1597440;
            int i117 = i9 << 3;
            i0Var = i0Var2;
            x.d(qVar4, (androidx.compose.ui.text.h) objU, textStyleV2, textColor3, 1, null, 1, false, null, null, false, i0Var, i116 | (i117 & 896) | (i117 & 7168), 1952);
            z6 = z7;
            qVar3 = qVar4;
            textColor2 = textColor3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            textColor2 = textColor;
            z5 = z2;
            z6 = z3;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(kVar, textStyleV2, textColor2, z6, z5, qVar3, i2, i3);
        }
    }

    public static final v g0(u uVar) {
        Long lT0;
        Double dF;
        uVar.getClass();
        boolean z = uVar instanceof q;
        if (z) {
            lT0 = Long.valueOf(((q) uVar).f25454a);
        } else {
            lT0 = uVar instanceof t ? StringsKt.t0(((t) uVar).f25457a) : null;
        }
        if (z) {
            dF = Double.valueOf(((q) uVar).f25454a);
        } else if (uVar instanceof p) {
            dF = Double.valueOf(((p) uVar).f25453a);
        } else {
            dF = uVar instanceof t ? kotlin.text.w.f(((t) uVar).f25457a) : null;
        }
        if (dF != null && Math.abs(dF.doubleValue()) <= Double.MAX_VALUE) {
            return new v(dF.doubleValue(), lT0);
        }
        d2.h(uVar, "Cannot cast '", "' to number");
        return null;
    }

    public static final void h(int i2, m mVar, String str, boolean z) {
        String str2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(209100983);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.g(str) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            str2 = str;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(z ? i.dls_ic_veg_16dp : i.dls_ic_non_veg_16dp, i0Var, 0), str2, n2.o(n.b, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 392 | (i3 & 112), 120);
        } else {
            str2 = str;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(z, str2, i2);
        }
    }

    public static boolean h0(ViewParent viewParent, ViewGroup viewGroup, float f2, float f3, boolean z) {
        try {
            return viewParent.onNestedFling(viewGroup, f2, f3, z);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e2);
            return false;
        }
    }

    public static final void i(androidx.compose.ui.q qVar, ItemBackground itemBackground, androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        int i3;
        androidx.compose.foundation.shape.f fVarB;
        long jA;
        itemBackground.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-430425925);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(itemBackground.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = in.swiggy.address.searchLocation.ui.common.i.f28735a[itemBackground.ordinal()];
            if (i4 == 1) {
                i0Var.j0(-1322446194);
                i0Var.j0(49132942);
                in.swiggy.android.dls.compose.theme.x xVar = (in.swiggy.android.dls.compose.theme.x) i0Var.k(y.f44895a);
                i0Var.s(false);
                xVar.getClass();
                fVarB = androidx.compose.foundation.shape.g.b(16.0f);
                i0Var.s(false);
            } else if (i4 == 2) {
                i0Var.j0(1953936087);
                i0Var.j0(49132942);
                z2 z2Var = y.f44895a;
                in.swiggy.android.dls.compose.theme.x xVar2 = (in.swiggy.android.dls.compose.theme.x) i0Var.k(z2Var);
                i0Var.s(false);
                xVar2.getClass();
                i0Var.j0(49132942);
                in.swiggy.android.dls.compose.theme.x xVar3 = (in.swiggy.android.dls.compose.theme.x) i0Var.k(z2Var);
                i0Var.s(false);
                xVar3.getClass();
                fVarB = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 3);
                i0Var.s(false);
            } else if (i4 == 3) {
                i0Var.j0(-1322437275);
                i0Var.j0(49132942);
                z2 z2Var2 = y.f44895a;
                in.swiggy.android.dls.compose.theme.x xVar4 = (in.swiggy.android.dls.compose.theme.x) i0Var.k(z2Var2);
                i0Var.s(false);
                xVar4.getClass();
                i0Var.j0(49132942);
                in.swiggy.android.dls.compose.theme.x xVar5 = (in.swiggy.android.dls.compose.theme.x) i0Var.k(z2Var2);
                i0Var.s(false);
                xVar5.getClass();
                fVarB = androidx.compose.foundation.shape.g.d(16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                i0Var.s(false);
            } else {
                if (i4 != 4) {
                    throw defpackage.w.y(-1322447689, i0Var, false);
                }
                i0Var.j0(-1322431885);
                i0Var.s(false);
                fVarB = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar, fVarB);
            if (in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(s.f37745a))) {
                i0Var.j0(1954471643);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(1954552212);
                i0Var.s(false);
                jA = androidx.compose.ui.graphics.a0.f7009e;
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, jA, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            fVar.invoke(androidx.compose.foundation.layout.w.f3660a, i0Var, Integer.valueOf(((i3 >> 3) & 112) | 6));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(qVar, itemBackground, fVar, i2, 19);
        }
    }

    public static boolean i0(ViewParent viewParent, ViewGroup viewGroup, float f2, float f3) {
        try {
            return viewParent.onNestedPreFling(viewGroup, f2, f3);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e2);
            return false;
        }
    }

    public static final void j(String str, boolean z, Function0 function0, m mVar, int i2) {
        int i3;
        Function0 function1;
        androidx.compose.ui.q qVar;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1410389635);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(6.0f);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.menu.combo.item.compose.f.menu_combo_item_details_content_description);
            androidx.compose.ui.q qVarO = n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarO, fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarA, 1.0f, wVar.X1(), fVarB);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarF, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
            int i4 = i3 & 14;
            boolean zG = (i4 == 4) | i0Var.g(strA);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.android.cappingsdk.data.dao.a(str, strA, 3);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU2), z ? 4.0f : 12.0f, 4.0f, z ? 6.0f : 12.0f, 4.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = z ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
            if (z) {
                qVarO = androidx.compose.foundation.layout.k.o(qVarO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                qVar = qVarO;
            } else {
                qVar = qVarO;
            }
            x.g(str, textStyleV2, textColor, qVarO, 1, null, 2, false, null, false, null, null, null, i0Var, i4 | 1597488, 0, 8096);
            if (z) {
                i0Var.j0(-1384070686);
                z2 = false;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i.dls_ic_chevron_right_12dp, i0Var, 0), null, n2.p(androidx.compose.foundation.layout.k.o(qVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 11.0f, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_MED_EMPHASIS, i0Var), 5), i0Var, 440, 56);
            } else {
                z2 = false;
                i0Var.j0(-1404792357);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.k(str, z, function0, i2, 1);
        }
    }

    public static void j0(ViewParent viewParent, ViewGroup viewGroup, int i2, int i3, int[] iArr, int i4) {
        if (viewParent instanceof androidx.core.view.v) {
            ((androidx.core.view.v) viewParent).e(viewGroup, i2, i3, iArr, i4);
            return;
        }
        if (i4 == 0) {
            try {
                viewParent.onNestedPreScroll(viewGroup, i2, i3, iArr);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e2);
            }
        }
    }

    public static final void k(final in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, final boolean z, final Function0 function0, final Function0 function1, final Function0 function2, final androidx.compose.ui.q qVar, m mVar, final int i2) {
        in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(377166300);
        int i3 = i2 | (i0Var.g(kVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (!i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            kVar2 = kVar;
            i0Var.c0();
        } else {
            if (z) {
                i0Var.j0(527047260);
                ItemButtonSize itemButtonSize = ItemButtonSize.NORMAL;
                String str = kVar.z;
                if (str == null) {
                    str = "";
                }
                in.swiggy.android.dls.compose.addbutton.p.d(qVar, itemButtonSize, str, i0Var, ((i3 >> 15) & 14) | 48, 248);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(kVar, z, function0, function1, function2, qVar, i2, i4) { // from class: in.swiggy.android.widget.menu.combo.item.compose.b

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f74911a;
                        public final /* synthetic */ in.swiggy.android.widget.menu.combo.item.compose.kit.k b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f74912c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f74913d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function0 f74914e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ Function0 f74915f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f74916g;

                        {
                            this.f74911a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f74911a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(1);
                                    in.swiggy.android.feature.fingerprint.e.k(this.b, this.f74912c, this.f74913d, this.f74914e, this.f74915f, this.f74916g, (m) obj, iT);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(1);
                                    in.swiggy.android.feature.fingerprint.e.k(this.b, this.f74912c, this.f74913d, this.f74914e, this.f74915f, this.f74916g, (m) obj, iT2);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(496913958);
            i0Var.s(false);
            String str2 = kVar.u;
            boolean z2 = kVar.s;
            in.swiggy.android.dls.compose.addbutton.a aVar = new in.swiggy.android.dls.compose.addbutton.a(function1, function0, function2, (str2 == null || StringsKt.T(str2)) ? null : str2, kVar.v, null, z2 ? ThemeColorMode.TOING : null, false, 160);
            if (z2) {
                i0Var.j0(527637655);
                kVar2 = kVar;
                in.swiggy.android.dls.compose.addbutton.n.b(aVar, kVar.v, qVar, ItemButtonSize.NORMAL, null, false, i0Var, ((i3 >> 9) & 896) | 3072, 48);
                i0Var.s(false);
            } else {
                kVar2 = kVar;
                i0Var.j0(527833265);
                in.swiggy.android.dls.compose.addbutton.p.a(aVar, kVar2.v, qVar, ItemButtonSize.NORMAL, null, false, i0Var, ((i3 >> 9) & 896) | 3072, 48);
                i0Var.s(false);
            }
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            final in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar3 = kVar2;
            y1VarW2.f6839d = new Function2(kVar3, z, function0, function1, function2, qVar, i2, i5) { // from class: in.swiggy.android.widget.menu.combo.item.compose.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f74911a;
                public final /* synthetic */ in.swiggy.android.widget.menu.combo.item.compose.kit.k b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f74912c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f74913d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f74914e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f74915f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f74916g;

                {
                    this.f74911a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f74911a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            in.swiggy.android.feature.fingerprint.e.k(this.b, this.f74912c, this.f74913d, this.f74914e, this.f74915f, this.f74916g, (m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            in.swiggy.android.feature.fingerprint.e.k(this.b, this.f74912c, this.f74913d, this.f74914e, this.f74915f, this.f74916g, (m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static void k0(ViewParent viewParent, ViewGroup viewGroup, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (viewParent instanceof androidx.core.view.w) {
            ((androidx.core.view.w) viewParent).f(viewGroup, i2, i3, i4, i5, i6, iArr);
            return;
        }
        iArr[0] = iArr[0] + i4;
        iArr[1] = iArr[1] + i5;
        if (viewParent instanceof androidx.core.view.v) {
            ((androidx.core.view.v) viewParent).j(viewGroup, i2, i3, i4, i5, i6);
            return;
        }
        if (i6 == 0) {
            try {
                viewParent.onNestedScroll(viewGroup, i2, i3, i4, i5);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e2);
            }
        }
    }

    public static final void l(in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar, m mVar, int i2) {
        Object failure;
        long jE;
        String str = cVar.f74986g;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1127338854);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            TextColor textColor = cVar.f74985f;
            boolean zG = i0Var.g(str) | i0Var.e(textColor.ordinal());
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                Object obj = null;
                if (str != null) {
                    try {
                        k kVar = Result.b;
                        failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    obj = (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
                }
                objU = obj;
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) objU;
            if (a0Var == null) {
                i0Var.j0(-1040870365);
                jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-1040877309);
                i0Var.s(false);
                jE = a0Var.f7017a;
            }
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(androidx.compose.foundation.layout.k.n(n2.e(n.b, 1.0f), cVar.b, cVar.f74982c, cVar.f74983d, cVar.f74984e), cVar.f74981a), jE, androidx.compose.ui.graphics.i0.b));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.a(cVar, i2, i4);
        }
    }

    public static void l0(ViewParent viewParent, View view, ViewGroup viewGroup, int i2, int i3) {
        if (viewParent instanceof androidx.core.view.v) {
            ((androidx.core.view.v) viewParent).c(view, viewGroup, i2, i3);
            return;
        }
        if (i3 == 0) {
            try {
                viewParent.onNestedScrollAccepted(view, viewGroup, i2);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e2);
            }
        }
    }

    public static final void m(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, in.swiggy.android.widget.menu.combo.item.compose.g gVar, Function0 function0, m mVar, int i2) {
        Function0 function1;
        boolean z;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-380536080);
        int i3 = (i0Var.g(kVar) ? 4 : 2) | i2 | (i0Var.g(gVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            float f2 = gVar.f74976a;
            float f3 = gVar.b;
            int i4 = gVar.f74977c;
            int i5 = gVar.f74978d;
            String str2 = kVar.f75016h;
            String str3 = kVar.f75017i;
            String str4 = kVar.f75018j;
            boolean z2 = str2 == null || StringsKt.T(str2);
            boolean z3 = str3 == null || StringsKt.T(str3);
            boolean z4 = str4 == null || StringsKt.T(str4);
            boolean z5 = !kVar.x;
            n nVar = n.b;
            androidx.compose.ui.q qVarC = n2.c(nVar, 1.0f);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.widget.menu.combo.item.compose.f.menu_combo_view_details_content_description, new Object[]{kVar.f75010a}, i0Var);
            androidx.compose.ui.q qVarI = h.i(16.0f, n2.p(nVar, f2, f3), i0Var, 468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarI, 1.0f, wVar.m1(), androidx.compose.foundation.shape.g.b(16.0f));
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarF, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function1, 28);
            boolean zG = i0Var.g(strZ);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.android.header_widget.c(strZ, 22);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarI2, (Function1) objU2);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(qVarA, wVar2.Q1(), androidx.compose.ui.graphics.i0.b), 4.0f), androidx.compose.foundation.shape.g.b(16.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA2);
            g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            if (z2 || z3 || z4) {
                z = true;
                if (z2 || z4) {
                    i0Var.j0(-1233324317);
                    if (str2 == null) {
                        str = str3 == null ? str4 : str3;
                    } else {
                        str = str2;
                    }
                    e(str == null ? "" : str, i4, i5, n2.c(n2.e(nVar, 1.0f), 1.0f), z5, i0Var, 3072);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1233916820);
                    e(str2 == null ? "" : str2, i4, i5, j2.a(qVarC, 1.0f), z5, i0Var, 0);
                    n1.a(i0Var, n2.s(nVar, 4.0f));
                    e(str4 == null ? "" : str4, i4, i5, j2.a(qVarC, 1.0f), z5, i0Var, 0);
                    i0Var.s(false);
                }
            } else {
                i0Var.j0(-1235070981);
                e(str2 == null ? "" : str2, i4, i5, j2.a(qVarC, 1.0f), z5, i0Var, 0);
                n1.a(i0Var, n2.s(nVar, 4.0f));
                androidx.compose.ui.q qVarA3 = j2.a(qVarC, 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
                e(str3 == null ? "" : str3, i4, i5, androidx.compose.foundation.layout.b0.a(n2.e(nVar, 1.0f)), z5, i0Var, 0);
                n1.a(i0Var, n2.g(nVar, 4.0f));
                e(str4 == null ? "" : str4, i4, i5, androidx.compose.foundation.layout.b0.a(n2.e(nVar, 1.0f)), z5, i0Var, 0);
                z = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(kVar, gVar, function0, i2, 3);
        }
    }

    public static boolean m0(ViewParent viewParent, View view, ViewGroup viewGroup, int i2, int i3) {
        if (viewParent instanceof androidx.core.view.v) {
            return ((androidx.core.view.v) viewParent).k(view, viewGroup, i2, i3);
        }
        if (i3 != 0) {
            return false;
        }
        try {
            return viewParent.onStartNestedScroll(view, viewGroup, i2);
        } catch (AbstractMethodError e2) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e2);
            return false;
        }
    }

    public static final void n(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        kVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1524288508);
        int i3 = i2 | (i0Var.g(kVar) ? 4 : 2) | 48 | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function4) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            n nVar = n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(901938650, new androidx.navigation3.runtime.a(kVar, function0, function1, function2, function3, function4, 1), i0Var), i0Var, 3072, 6);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(kVar, qVar2, function0, function1, function2, function3, function4, i2);
        }
    }

    public static void n0(ViewParent viewParent, ViewGroup viewGroup, int i2) {
        if (viewParent instanceof androidx.core.view.v) {
            ((androidx.core.view.v) viewParent).d(viewGroup, i2);
            return;
        }
        if (i2 == 0) {
            try {
                viewParent.onStopNestedScroll(viewGroup);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e2);
            }
        }
    }

    public static final void o(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, Function0 function0, androidx.compose.ui.q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-377719885);
        int i4 = i2 | (i0Var.g(kVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        int i5 = i4 | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z = kVar.b;
            in.swiggy.android.widget.menu.combo.item.compose.kit.m mVar2 = kVar.A;
            h(0, i0Var, kVar.C, z);
            n nVar = n.b;
            n1.a(i0Var, n2.g(nVar, 4.0f));
            f(48, i0Var, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), kVar.f75010a);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            q(kVar, i0Var, i5 & 14);
            if (mVar2 == null) {
                i0Var.j0(-367669660);
                i0Var.s(false);
                i3 = 48;
            } else {
                i0Var.j0(-367669659);
                i3 = 48;
                u(mVar2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 48);
                i0Var.s(false);
            }
            String str = kVar.f75014f;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(-367499532);
            } else {
                i0Var.j0(-367499531);
                n1.a(i0Var, n2.g(nVar, mVar2 == null ? 10.0f : 6.0f));
                r(str, i0Var, 0);
            }
            i0Var.s(false);
            n1.a(i0Var, n2.g(nVar, 12.0f));
            j(kVar.f75015g, false, function0, i0Var, ((i5 << 3) & 896) | i3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(kVar, function0, qVar, i2, 4);
        }
    }

    public static final String o0(u uVar) {
        uVar.getClass();
        if (uVar instanceof t) {
            return ((t) uVar).f25457a;
        }
        if (uVar instanceof q) {
            return String.valueOf(((q) uVar).f25454a);
        }
        if (uVar instanceof p) {
            return String.valueOf(((p) uVar).f25453a);
        }
        if (uVar instanceof o) {
            return String.valueOf(((o) uVar).f25452a);
        }
        com.google.gson.internal.c.t(defpackage.w.D("Cannot cast ", x0(uVar), " to string"));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    public static final void p(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, in.swiggy.android.widget.menu.combo.item.compose.g gVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, m mVar, int i2) {
        float f2;
        boolean z;
        boolean z2;
        String str;
        in.swiggy.android.widget.menu.combo.item.compose.g gVar2 = gVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-82998203);
        int i3 = i2 | (i0Var.g(kVar) ? 4 : 2) | (i0Var.g(gVar2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function4) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            float f3 = gVar2.f74976a;
            float f4 = gVar2.b;
            boolean zT = T(kVar);
            boolean z3 = kVar.t;
            boolean z4 = (!kVar.y || (str = kVar.z) == null || StringsKt.T(str)) ? false : true;
            boolean z5 = z4 || kVar.x;
            boolean z6 = kVar.o != null;
            if (zT && z6) {
                f2 = f4;
            } else if (zT && z3) {
                f2 = 144.0f;
            } else if (zT) {
                f2 = 140.0f;
            } else {
                f2 = z3 ? 36.0f : 40.0f;
            }
            float f5 = f2 + 28.0f;
            boolean z7 = z4;
            if (zT && z5 && androidx.compose.ui.unit.g.b(f5, f4) > 0) {
                f4 = f5;
            } else if (!zT) {
                if (z5) {
                    f4 = f5;
                } else {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            n nVar = n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 16.0f, 20.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            boolean z8 = z5;
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            float f6 = f2;
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            int i4 = i3 >> 12;
            o(kVar, function3, h.h(i0Var, qVarD, function10, 1.0f, true), i0Var, (i3 & 14) | (i4 & 112));
            androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, f3), f4);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.b, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function6);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
            androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function10);
            if (zT) {
                i0Var.j0(741012029);
                gVar2 = gVar;
                m(kVar, gVar2, function4, i0Var, (i3 & 126) | (i4 & 896));
                z = false;
            } else {
                gVar2 = gVar;
                z = false;
                i0Var.j0(731752019);
            }
            i0Var.s(z);
            if (z8) {
                i0Var.j0(741167153);
                z2 = true;
                k(kVar, z7, function0, function1, function2, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6 - 28.0f, 1, nVar), i0Var, i3 & 65422);
            } else {
                z2 = true;
                i0Var.j0(731752019);
            }
            i0Var.s(z);
            i0Var.s(z2);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.e(kVar, gVar2, function0, function1, function2, function3, function4, i2, 1);
        }
    }

    public static void p0(String str) {
        in.swiggy.android.feature.featureFlags.v2.usecase.b.q = str;
    }

    public static final void q(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar2 = kVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-452673030);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(kVar2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = kVar2.f75013e;
            boolean z = kVar2.s;
            boolean z2 = str == null || StringsKt.T(str);
            in.swiggy.android.widget.menu.combo.item.compose.kit.m mVar2 = kVar2.A;
            String str2 = kVar2.D;
            androidx.compose.ui.q qVarA = null;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            n nVar = n.b;
            if (str2 == null) {
                i0Var.j0(615327066);
            } else {
                i0Var.j0(615327067);
                boolean zG = i0Var.g(str2);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.header_widget.c(str2, 23);
                    i0Var.t0(objU);
                }
                qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
            }
            i0Var.s(false);
            if (qVarA == null) {
                qVarA = nVar;
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            g.N0.getClass();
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
            if (z2) {
                i0Var.j0(1142883990);
                g(kVar2, TextStyleV2.BODY1_NEUTRAL_MEDIUM, null, mVar2 != null && mVar2.f75026a, false, null, i0Var, (i3 & 14) | 48, 52);
                i0Var.s(false);
                kVar2 = kVar;
            } else {
                int i5 = i3;
                if (mVar2 != null) {
                    i0Var.j0(1069888896);
                    kVar2 = kVar;
                    g(kVar2, TextStyleV2.BODY1_NEUTRAL_MEDIUM, null, mVar2.f75026a, false, null, i0Var, (i5 & 14) | 48, 52);
                    if (z) {
                        i0Var.j0(1055636708);
                    } else {
                        x0.t(i0Var, 1142898789, nVar, 8.0f, i0Var);
                    }
                    i0Var.s(false);
                    if (str == null) {
                        str = "";
                    }
                    s(0, i0Var, str, z);
                    i0Var.s(false);
                } else {
                    kVar2 = kVar;
                    if (z) {
                        i0Var.j0(1070299274);
                        if (str == null) {
                            str = "";
                        }
                        s(48, i0Var, str, true);
                        n1.a(i0Var, n2.s(nVar, 4.0f));
                        t(kVar2, i0Var, i5 & 14);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1070504649);
                        a(kVar2, i0Var, i5 & 14);
                        n1.a(i0Var, n2.s(nVar, 8.0f));
                        if (str == null) {
                            str = "";
                        }
                        s(48, i0Var, str, false);
                        i0Var.s(false);
                    }
                }
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.d(kVar2, i2, i4);
        }
    }

    public static final void q0(ViewGroup viewGroup, boolean z) {
        viewGroup.getClass();
        if (z) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.getClass();
            layoutParams.height = -2;
            viewGroup.setLayoutParams(layoutParams);
            viewGroup.setVisibility(0);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        layoutParams2.getClass();
        layoutParams2.height = 0;
        viewGroup.setLayoutParams(layoutParams2);
        viewGroup.setVisibility(8);
    }

    public static final void r(String str, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-693814073);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            n nVar = n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            g.N0.getClass();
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_sild_offer, i0Var, 0), null, n2.o(nVar, 15.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            x.g(upperCase, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 22);
        }
    }

    public static void r0(String str) {
        in.swiggy.android.feature.featureFlags.v2.usecase.b.p = str;
    }

    public static final void s(int i2, m mVar, String str, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1925539230);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            x.g(str, z ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, (i3 & 14) | 1597824, 384, 4008);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.o(str, z, i2);
        }
    }

    public static void s0(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        int i2 = 10;
        int i3 = 0;
        int i4 = 4;
        while (true) {
            int i5 = i4 - 1;
            long j3 = ((long) iArr[i4]) & 4294967295L;
            long j4 = j3 * j3;
            iArr2[i2 - 1] = (i3 << 31) | ((int) (j4 >>> 33));
            i2 -= 2;
            iArr2[i2] = (int) (j4 >>> 1);
            i3 = (int) j4;
            if (i5 <= 0) {
                long j5 = j2 * j2;
                long j6 = (j5 >>> 33) | (((long) (i3 << 31)) & 4294967295L);
                iArr2[0] = (int) j5;
                int i6 = ((int) (j5 >>> 32)) & 1;
                long j7 = ((long) iArr[1]) & 4294967295L;
                long j8 = ((long) iArr2[2]) & 4294967295L;
                long j9 = (j7 * j2) + j6;
                int i7 = (int) j9;
                iArr2[1] = i6 | (i7 << 1);
                long j10 = ((long) iArr[2]) & 4294967295L;
                long j11 = ((long) iArr2[3]) & 4294967295L;
                long j12 = ((long) iArr2[4]) & 4294967295L;
                long j13 = (j10 * j2) + j8 + (j9 >>> 32);
                int i8 = (int) j13;
                iArr2[2] = (i8 << 1) | (i7 >>> 31);
                long jB = j4.b(j10, j7, j13 >>> 32, j11);
                long j14 = j12 + (jB >>> 32);
                long j15 = ((long) iArr[3]) & 4294967295L;
                long j16 = (((long) iArr2[5]) & 4294967295L) + (j14 >>> 32);
                long j17 = j14 & 4294967295L;
                long j18 = (((long) iArr2[6]) & 4294967295L) + (j16 >>> 32);
                long j19 = j16 & 4294967295L;
                long j20 = (j15 * j2) + (jB & 4294967295L);
                int i9 = (int) j20;
                iArr2[3] = (i8 >>> 31) | (i9 << 1);
                int i10 = i9 >>> 31;
                long jB2 = j4.b(j15, j7, j20 >>> 32, j17);
                long jB3 = j4.b(j15, j10, jB2 >>> 32, j19);
                long j21 = j18 + (jB3 >>> 32);
                long j22 = ((long) iArr[4]) & 4294967295L;
                long j23 = (((long) iArr2[7]) & 4294967295L) + (j21 >>> 32);
                long j24 = j21 & 4294967295L;
                long j25 = (((long) iArr2[8]) & 4294967295L) + (j23 >>> 32);
                long j26 = (j22 * j2) + (jB2 & 4294967295L);
                int i11 = (int) j26;
                iArr2[4] = i10 | (i11 << 1);
                int i12 = i11 >>> 31;
                long jB4 = j4.b(j22, j7, j26 >>> 32, jB3 & 4294967295L);
                long jB5 = j4.b(j22, j10, jB4 >>> 32, j24);
                long jB6 = j4.b(j22, j15, jB5 >>> 32, j23 & 4294967295L);
                long j27 = j25 + (jB6 >>> 32);
                int i13 = (int) jB4;
                iArr2[5] = (i13 << 1) | i12;
                int i14 = (int) jB5;
                iArr2[6] = (i13 >>> 31) | (i14 << 1);
                int i15 = i14 >>> 31;
                int i16 = (int) jB6;
                iArr2[7] = i15 | (i16 << 1);
                int i17 = i16 >>> 31;
                int i18 = (int) j27;
                iArr2[8] = i17 | (i18 << 1);
                iArr2[9] = ((iArr2[9] + ((int) (j27 >>> 32))) << 1) | (i18 >>> 31);
                return;
            }
            i4 = i5;
        }
    }

    public static final void t(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2127505245);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(kVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = TextColor.SPECIAL_PRICE_TEXT;
            kVar2 = kVar;
            g(kVar2, textStyleV2, textColor, false, false, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n.b, androidx.compose.foundation.shape.g.b(16.0f)), androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_BACKGROUND, i0Var), androidx.compose.ui.graphics.i0.b), 1.0f, androidx.compose.ui.graphics.a0.c(0.15f, androidx.compose.ui.text.android.k.e(textColor, i0Var), 14), androidx.compose.foundation.shape.g.b(16.0f)), 6.0f, 1.0f), i0Var, (i3 & 14) | 25008, 8);
        } else {
            kVar2 = kVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.d(kVar2, i2, i4);
        }
    }

    public static void t0(AppCompatActivity appCompatActivity, IFeatureFlags iFeatureFlags) {
        appCompatActivity.getClass();
        iFeatureFlags.getClass();
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        androidx.work.t tVar = (androidx.work.t) new androidx.work.t(DeviceDetailsWorker.class).f(com.facebook.appevents.j.U(Long.parseLong("5000"), iFeatureFlags.getValue("android_launch_delay_non_config")), TimeUnit.MILLISECONDS);
        tVar.f12388c.f12662j = eVar;
        androidx.work.u uVar = (androidx.work.u) tVar.b();
        Context applicationContext = appCompatActivity.getApplicationContext();
        applicationContext.getClass();
        kotlin.jvm.internal.m.m(kotlin.jvm.internal.m.y(applicationContext, kotlin.jvm.internal.m.o0(iFeatureFlags)), "DeviceDetailsWorker", ExistingWorkPolicy.REPLACE, uVar);
    }

    public static final void u(in.swiggy.android.widget.menu.combo.item.compose.kit.m mVar, androidx.compose.ui.q qVar, m mVar2, int i2) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(-2111007063);
        int i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            qVar2 = qVar;
            l.d(mVar.b, mVar.f75027c, mVar.f75028d, mVar.f75026a, qVar2, false, mVar.f75033i, i0Var, 24576, 32);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(mVar, qVar2, i2, 16);
        }
    }

    public static int u0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j2 >> 32);
        iArr3[1] = (int) j3;
        long j4 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j3 >> 32);
        iArr3[2] = (int) j4;
        long j5 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j4 >> 32);
        iArr3[3] = (int) j5;
        long j6 = ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L)) + (j5 >> 32);
        iArr3[4] = (int) j6;
        return (int) (j6 >> 32);
    }

    public static int v(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j4 >>> 32);
        iArr3[3] = (int) j5;
        long j6 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (j5 >>> 32);
        iArr3[4] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static void v0(int[] iArr, int[] iArr2) {
        long j2 = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j2;
        long j3 = ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j2 >> 32);
        iArr2[1] = (int) j3;
        long j4 = ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j3 >> 32);
        iArr2[2] = (int) j4;
        long j5 = ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j4 >> 32);
        iArr2[3] = (int) j5;
        iArr2[4] = (int) (((((long) iArr2[4]) & 4294967295L) - (4294967295L & ((long) iArr[4]))) + (j5 >> 32));
    }

    public static int w(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j4 >>> 32);
        iArr3[3] = (int) j5;
        long j6 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L) + (j5 >>> 32);
        iArr3[4] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static BigInteger w0(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 != 0) {
                kotlin.jvm.internal.u.B(i3, bArr, (4 - i2) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0015, code lost:
    
        return r2 - r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int x(int i2, int i3, int i4, boolean z) {
        if (i3 >= i4) {
            if (z) {
                return 0;
            }
            return i4 - i3;
        }
        if (z) {
            if (z) {
                if (z) {
                    return i4 - i3;
                }
                return 0;
            }
            if (z) {
                return 0;
            }
            return i4 - i3;
        }
        if (z ? i4 - i3 <= i2 : i3 > i2) {
            if (z) {
                return 0;
            }
            return i4 - i3;
        }
        if (z) {
            return i2 - i3;
        }
        return i2;
    }

    public static final String x0(u uVar) {
        uVar.getClass();
        if (Intrinsics.e(uVar, com.swiggy.android.dw.expression.r.f25455a)) {
            return "null";
        }
        if (uVar instanceof com.swiggy.android.dw.expression.s) {
            return "object";
        }
        if (uVar instanceof com.swiggy.android.dw.expression.n) {
            return "array";
        }
        if (uVar instanceof t) {
            return "string";
        }
        if (uVar instanceof o) {
            return "boolean";
        }
        if ((uVar instanceof q) || (uVar instanceof p)) {
            return "number";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static String y(String str, String str2) {
        str.getClass();
        return (StringsKt.T(str) || StringsKt.K(str2, "-ad", false)) ? str2 : str2.concat("-ad");
    }

    public static Object y0(Context context, String str, com.google.android.gms.ads.internal.util.client.f fVar) throws zzr {
        try {
            try {
                return fVar.zza(com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, "com.google.android.gms.ads.dynamite").b(str));
            } catch (Exception e2) {
                throw new zzr(e2);
            }
        } catch (Exception e3) {
            throw new zzr(e3);
        }
    }

    public static String z(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (StringsKt.T(str)) {
            return str2;
        }
        if (!in.swiggy.android.widget.instamart.item.kit.marker.c.u(str2)) {
            return !str2.equals("-") ? defpackage.w.m(str, "~", str2) : str;
        }
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        Map map = (Map) rVar.b(str2, new r0(z1Var, z1Var));
        map.put("adTrackingId", str);
        return rVar.d(new r0(z1Var, z1Var), map);
    }
}
