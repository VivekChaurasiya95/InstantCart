package in.swiggy.android.feature.home.bookinghud;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.camera.view.n;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.grid.q;
import androidx.compose.material.i1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.s0;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.work.ExistingWorkPolicy;
import androidx.work.e0;
import androidx.work.impl.model.p;
import androidx.work.u;
import com.facebook.internal.x;
import com.google.android.gms.internal.gtm.zzfc;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.n0;
import com.swiggy.android.dw.schema.model.v2.r;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w0;
import com.swiggy.android.dw.schema.properties.l5;
import com.swiggy.android.dw.schema.properties.o5;
import com.swiggy.android.dw.schema.properties.q2;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s5;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.x2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.customisationsheets.sheets.ui.DlsCustomEllipsisTextView;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dish.badge.DigitalMenuDishBadgeSlotProvider$BadgePosition;
import in.swiggy.android.dish.badge.HalfCardDishBadgeSlotProvider$BadgePosition;
import in.swiggy.android.dish.badge.OneColDishBadgeSlotProvider$BadgePosition;
import in.swiggy.android.dish.views.CustomClockView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.fingerprint.FingerprintEventWorker;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.nux.loginsignup.notificationpermission.model.DialogOptions;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import io.ktor.http.BadContentTypeFormatException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f48997a;
    public static boolean b;

    public static boolean A(int[] iArr, int[] iArr2) {
        for (int i2 = 6; i2 >= 0; i2--) {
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

    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[RETURN] */
    public static final boolean B(m1 m1Var) {
        if (m1Var instanceof a1) {
            String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(((a1) m1Var).f25993d);
            return (strM == null || StringsKt.T(strM)) ? false : true;
        }
        if (m1Var instanceof r) {
            x2 x2Var = ((r) m1Var).f26094d;
            return !(x2Var instanceof q2) ? !(x2Var instanceof t2) || ((t2) x2Var).b.length() <= 0 : ((q2) x2Var).b.length() <= 0;
        }
        if (m1Var instanceof w0) {
            s5 s5Var = ((w0) m1Var).f26122d;
            if (s5Var instanceof l5) {
                if (((l5) s5Var).b.length() > 0) {
                    return true;
                }
                return false;
            }
            if (s5Var instanceof r5) {
                if (((r5) s5Var).b.length() > 0) {
                    return true;
                }
                return false;
            }
            if (s5Var instanceof o5) {
                if (((o5) s5Var).b.length() > 0) {
                    return true;
                }
            } else if (s5Var != null) {
                p.j();
                return false;
            }
            return false;
        }
        if (m1Var instanceof t0) {
            List list = ((t0) m1Var).f26114e;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (B(((n0) it.next()).b)) {
                    return true;
                }
            }
            return false;
        }
        if (!(m1Var instanceof com.swiggy.android.dw.schema.model.v2.i)) {
            return true;
        }
        List list2 = ((com.swiggy.android.dw.schema.model.v2.i) m1Var).f26045e;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (B(((com.swiggy.android.dw.schema.model.v2.c) it2.next()).b)) {
                return true;
            }
        }
        return false;
    }

    public static boolean C(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i2 = 1; i2 < 7; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean D(int[] iArr) {
        for (int i2 = 0; i2 < 7; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final void E(BadgeSlotView badgeSlotView, in.swiggy.android.dish.badge.c cVar, DigitalMenuDishBadgeSlotProvider$BadgePosition digitalMenuDishBadgeSlotProvider$BadgePosition) {
        badgeSlotView.getClass();
        digitalMenuDishBadgeSlotProvider$BadgePosition.getClass();
        if (cVar != null) {
            cVar.l(badgeSlotView, digitalMenuDishBadgeSlotProvider$BadgePosition);
        } else {
            badgeSlotView.setVisibility(8);
        }
    }

    public static final void F(BadgeSlotView badgeSlotView, in.swiggy.dls.componentkit.slot.b bVar, HalfCardDishBadgeSlotProvider$BadgePosition halfCardDishBadgeSlotProvider$BadgePosition) {
        badgeSlotView.getClass();
        halfCardDishBadgeSlotProvider$BadgePosition.getClass();
        if (bVar != null) {
            bVar.l(badgeSlotView, halfCardDishBadgeSlotProvider$BadgePosition);
        } else {
            badgeSlotView.setVisibility(8);
        }
    }

    public static final void G(BadgeSlotView badgeSlotView, in.swiggy.dls.componentkit.slot.b bVar, OneColDishBadgeSlotProvider$BadgePosition oneColDishBadgeSlotProvider$BadgePosition) {
        badgeSlotView.getClass();
        oneColDishBadgeSlotProvider$BadgePosition.getClass();
        if (bVar != null) {
            bVar.l(badgeSlotView, oneColDishBadgeSlotProvider$BadgePosition);
        } else {
            badgeSlotView.setVisibility(8);
        }
    }

    public static void H(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr2[5]) & 4294967295L;
        long j8 = ((long) iArr2[6]) & 4294967295L;
        long j9 = ((long) iArr[0]) & 4294967295L;
        long j10 = j9 * j2;
        iArr3[0] = (int) j10;
        long j11 = (j9 * j3) + (j10 >>> 32);
        iArr3[1] = (int) j11;
        long j12 = (j9 * j4) + (j11 >>> 32);
        iArr3[2] = (int) j12;
        long j13 = (j9 * j5) + (j12 >>> 32);
        iArr3[3] = (int) j13;
        long j14 = (j9 * j6) + (j13 >>> 32);
        iArr3[4] = (int) j14;
        long j15 = (j9 * j7) + (j14 >>> 32);
        iArr3[5] = (int) j15;
        long j16 = (j9 * j8) + (j15 >>> 32);
        iArr3[6] = (int) j16;
        iArr3[7] = (int) (j16 >>> 32);
        int i2 = 1;
        for (int i3 = 7; i2 < i3; i3 = 7) {
            long j17 = ((long) iArr[i2]) & 4294967295L;
            long j18 = (j17 * j2) + (((long) iArr3[i2]) & 4294967295L);
            iArr3[i2] = (int) j18;
            int i4 = i2 + 1;
            long j19 = j6;
            long j20 = (j17 * j3) + (((long) iArr3[i4]) & 4294967295L) + (j18 >>> 32);
            iArr3[i4] = (int) j20;
            int i5 = i2 + 2;
            long j21 = (j17 * j4) + (((long) iArr3[i5]) & 4294967295L) + (j20 >>> 32);
            iArr3[i5] = (int) j21;
            int i6 = i2 + 3;
            long j22 = (j17 * j5) + (((long) iArr3[i6]) & 4294967295L) + (j21 >>> 32);
            iArr3[i6] = (int) j22;
            int i7 = i2 + 4;
            long j23 = (j17 * j19) + (((long) iArr3[i7]) & 4294967295L) + (j22 >>> 32);
            iArr3[i7] = (int) j23;
            int i8 = i2 + 5;
            long j24 = (j17 * j7) + (((long) iArr3[i8]) & 4294967295L) + (j23 >>> 32);
            iArr3[i8] = (int) j24;
            int i9 = i2 + 6;
            long j25 = (j17 * j8) + (((long) iArr3[i9]) & 4294967295L) + (j24 >>> 32);
            iArr3[i9] = (int) j25;
            iArr3[i2 + 7] = (int) (j25 >>> 32);
            i2 = i4;
            j6 = j19;
        }
    }

    public static int I(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr2[5]) & 4294967295L;
        long j8 = ((long) iArr2[6]) & 4294967295L;
        long j9 = 0;
        int i2 = 0;
        while (i2 < 7) {
            long j10 = j8;
            long j11 = ((long) iArr[i2]) & 4294967295L;
            long j12 = (((long) iArr3[i2]) & 4294967295L) + (j11 * j2);
            iArr3[i2] = (int) j12;
            int i3 = i2 + 1;
            long j13 = (j11 * j3) + (((long) iArr3[i3]) & 4294967295L) + (j12 >>> 32);
            iArr3[i3] = (int) j13;
            int i4 = i2 + 2;
            long j14 = (j11 * j4) + (((long) iArr3[i4]) & 4294967295L) + (j13 >>> 32);
            int i5 = i2;
            iArr3[i4] = (int) j14;
            int i6 = i5 + 3;
            long j15 = (j11 * j5) + (((long) iArr3[i6]) & 4294967295L) + (j14 >>> 32);
            iArr3[i6] = (int) j15;
            int i7 = i5 + 4;
            long j16 = (j11 * j6) + (((long) iArr3[i7]) & 4294967295L) + (j15 >>> 32);
            iArr3[i7] = (int) j16;
            int i8 = i5 + 5;
            long j17 = (j11 * j7) + (((long) iArr3[i8]) & 4294967295L) + (j16 >>> 32);
            iArr3[i8] = (int) j17;
            int i9 = i5 + 6;
            long j18 = (j11 * j10) + (((long) iArr3[i9]) & 4294967295L) + (j17 >>> 32);
            iArr3[i9] = (int) j18;
            int i10 = i5 + 7;
            long j19 = (j18 >>> 32) + (((long) iArr3[i10]) & 4294967295L) + j9;
            iArr3[i10] = (int) j19;
            j9 = j19 >>> 32;
            i2 = i3;
            j8 = j10;
        }
        return (int) j9;
    }

    public static void J(Activity activity, Bundle bundle) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) MiniOverlayWrapperActivity.class);
        intent.putExtras(bundle);
        intent.putExtra("screen_type", "mini-overlay");
        activity.startActivity(intent);
    }

    public static final int K(q qVar, Orientation orientation) {
        return (int) (orientation == Orientation.Vertical ? qVar.t & 4294967295L : qVar.t >> 32);
    }

    public static io.ktor.http.e L(String str) {
        int i2;
        Pair pair;
        if (StringsKt.T(str)) {
            return io.ktor.http.e.f86190e;
        }
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.klytics.transformer.b(26));
        for (int i3 = 0; i3 <= str.length() - 1; i3 = i2) {
            Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.klytics.transformer.b(27));
            Integer numValueOf = null;
            i2 = i3;
            while (true) {
                if (i2 > str.length() - 1) {
                    ((ArrayList) lazy.getF87262a()).add(new io.ktor.http.i(StringsKt.u0(str.substring(i3, numValueOf != null ? numValueOf.intValue() : i2)).toString(), lazy2.isInitialized() ? (List) lazy2.getF87262a() : EmptyList.f87280a));
                    break;
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt == ',') {
                    ((ArrayList) lazy.getF87262a()).add(new io.ktor.http.i(StringsKt.u0(str.substring(i3, numValueOf != null ? numValueOf.intValue() : i2)).toString(), lazy2.isInitialized() ? (List) lazy2.getF87262a() : EmptyList.f87280a));
                    i2++;
                    break;
                }
                if (cCharAt == ';') {
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i2);
                    }
                    int i4 = i2 + 1;
                    int i5 = i4;
                    while (true) {
                        if (i5 <= str.length() - 1) {
                            char cCharAt2 = str.charAt(i5);
                            if (cCharAt2 == ',' || cCharAt2 == ';') {
                                in.swiggy.android.foodcartcommons.services.c.M(lazy2, str, i4, i5, "");
                            } else {
                                if (cCharAt2 == '=') {
                                    int i6 = i5 + 1;
                                    if (str.length() != i6) {
                                        char c2 = '\"';
                                        if (str.charAt(i6) != '\"') {
                                            int i7 = i6;
                                            while (true) {
                                                if (i7 > str.length() - 1) {
                                                    pair = new Pair(Integer.valueOf(i7), StringsKt.u0(str.substring(i6, i7)).toString());
                                                    break;
                                                }
                                                char cCharAt3 = str.charAt(i7);
                                                if (cCharAt3 == ',' || cCharAt3 == ';') {
                                                    pair = new Pair(Integer.valueOf(i7), StringsKt.u0(str.substring(i6, i7)).toString());
                                                    break;
                                                }
                                                i7++;
                                            }
                                        } else {
                                            int i8 = i5 + 2;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                if (i8 > str.length() - 1) {
                                                    pair = new Pair(Integer.valueOf(i8), "\"".concat(sb.toString()));
                                                    break;
                                                }
                                                char cCharAt4 = str.charAt(i8);
                                                if (cCharAt4 == c2) {
                                                    int i9 = i8 + 1;
                                                    int i10 = i9;
                                                    while (i10 < str.length() && str.charAt(i10) == ' ') {
                                                        i10++;
                                                    }
                                                    if (i10 == str.length() || str.charAt(i10) == ';' || str.charAt(i10) == ',') {
                                                        pair = new Pair(Integer.valueOf(i9), sb.toString());
                                                        break;
                                                    }
                                                }
                                                if (cCharAt4 != '\\' || i8 >= str.length() - 3) {
                                                    sb.append(cCharAt4);
                                                    i8++;
                                                } else {
                                                    sb.append(str.charAt(i8 + 1));
                                                    i8 += 2;
                                                }
                                                c2 = '\"';
                                            }
                                        }
                                    } else {
                                        pair = new Pair(Integer.valueOf(i6), "");
                                    }
                                    int iIntValue = ((Number) pair.f87263a).intValue();
                                    in.swiggy.android.foodcartcommons.services.c.M(lazy2, str, i4, i5, (String) pair.b);
                                    i2 = iIntValue;
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            in.swiggy.android.foodcartcommons.services.c.M(lazy2, str, i4, i5, "");
                        }
                        i2 = i5;
                        break;
                    }
                }
                i2++;
            }
        }
        io.ktor.http.i iVar = (io.ktor.http.i) CollectionsKt.c0(lazy.isInitialized() ? (List) lazy.getF87262a() : EmptyList.f87280a);
        String str2 = iVar.f86197a;
        List list = iVar.b;
        int iQ = StringsKt.Q(str2, IOUtils.DIR_SEPARATOR_UNIX, 0, 6);
        if (iQ == -1) {
            if (Intrinsics.e(StringsKt.u0(str2).toString(), ComposeSessionReplayConstants.Masking.MASK_CHARACTER)) {
                return io.ktor.http.e.f86190e;
            }
            throw new BadContentTypeFormatException("Bad Content-Type format: ".concat(str));
        }
        String string = StringsKt.u0(b0.I(iQ, str2)).toString();
        if (string.length() == 0) {
            throw new BadContentTypeFormatException("Bad Content-Type format: ".concat(str));
        }
        String string2 = StringsKt.u0(str2.substring(iQ + 1)).toString();
        if (StringsKt.L(string, SafeJsonPrimitive.NULL_CHAR) || StringsKt.L(string2, SafeJsonPrimitive.NULL_CHAR)) {
            throw new BadContentTypeFormatException("Bad Content-Type format: ".concat(str));
        }
        if (string2.length() == 0 || StringsKt.L(string2, IOUtils.DIR_SEPARATOR_UNIX)) {
            throw new BadContentTypeFormatException("Bad Content-Type format: ".concat(str));
        }
        return new io.ktor.http.e(string, string2, list);
    }

    public static in.swiggy.android.services.precache.model.a M(String str) {
        try {
            return new in.swiggy.android.services.precache.model.a(N(str));
        } catch (JSONException e2) {
            w.l("AssetPreCacheWorker", e2);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ArrayList N(String str) throws JSONException {
        String string;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            jSONObject.getClass();
            String string2 = jSONObject.getString("id");
            if (!com.facebook.appevents.j.C(Boolean.valueOf((string2 == null || (string = jSONObject.getString("type")) == null || StringsKt.T(string2) || StringsKt.T(string)) ? false : true))) {
                String string3 = jSONObject.getString("id");
                String string4 = jSONObject.getString("type");
                if (string4 != null) {
                    switch (string4.hashCode()) {
                        case -2013070401:
                            if (string4.equals("Lottie")) {
                                string3.getClass();
                                arrayList.add(new in.swiggy.android.apputils.services.model.a(new in.swiggy.android.apputils.services.model.d(string3)));
                            }
                            break;
                        case -1956270131:
                            if (string4.equals("CloudinaryImage")) {
                                BusinessLine businessLineValueOf = BusinessLine.Food;
                                try {
                                    k kVar = Result.b;
                                    i2 = jSONObject.getInt(ComposeSessionReplayConstants.CSS.WIDTH);
                                } catch (Throwable th) {
                                    k kVar2 = Result.b;
                                    new Result.Failure(th);
                                    i2 = 0;
                                }
                                try {
                                    i3 = jSONObject.getInt(ComposeSessionReplayConstants.CSS.HEIGHT);
                                } catch (Throwable th2) {
                                    k kVar3 = Result.b;
                                    new Result.Failure(th2);
                                    i3 = 0;
                                }
                                try {
                                    String string5 = jSONObject.getString("businessLine");
                                    string5.getClass();
                                    businessLineValueOf = BusinessLine.valueOf(string5);
                                } catch (Throwable th3) {
                                    k kVar4 = Result.b;
                                    new Result.Failure(th3);
                                }
                                string3.getClass();
                                arrayList.add(new in.swiggy.android.apputils.services.model.a(new in.swiggy.android.apputils.services.model.b(string3, i2, i3, businessLineValueOf)));
                                break;
                            }
                            break;
                        case -512468560:
                            if (string4.equals("EndCardImage")) {
                                string3.getClass();
                                arrayList.add(new in.swiggy.android.apputils.services.model.a(new in.swiggy.android.apputils.services.model.c()));
                            }
                            break;
                        case -421223275:
                            if (string4.equals("RemoteImage")) {
                                string3.getClass();
                                arrayList.add(new in.swiggy.android.apputils.services.model.a(new in.swiggy.android.apputils.services.model.e(string3)));
                            }
                            break;
                    }
                }
            }
        }
        return arrayList;
    }

    public static final void O(View view, boolean z) {
        view.getClass();
        if (z) {
            view.setBackground(new ColorDrawable(0));
        }
    }

    public static final void P(RecyclerView recyclerView, int i2) {
        recyclerView.getClass();
        d1 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            int iQ = layoutManager.Q();
            if (i2 < 0 || i2 >= iQ || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            linearLayoutManager.getClass();
            linearLayoutManager.t1(i2, 0);
        }
    }

    public static void Q(AccessibilityEvent accessibilityEvent, boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            androidx.camera.camera2.internal.compat.params.a.d(accessibilityEvent, z);
        }
    }

    public static final void R(NormalButton normalButton, in.swiggy.android.dls.button.a aVar, Boolean bool) {
        normalButton.getClass();
        if (!Intrinsics.e(bool, Boolean.TRUE)) {
            normalButton.setBorder(aVar);
            return;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) normalButton.getContext().getSystemService(AccessibilityManager.class);
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            normalButton.setBorder(aVar);
            return;
        }
        normalButton.setBorder(aVar);
        x0.o(normalButton, new androidx.compose.ui.platform.q(2, normalButton, new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_10dp, TextColor.SPECIAL_BUTTON_TEXT), aVar));
    }

    public static final void S(Guideline guideline, float f2) {
        guideline.getClass();
        ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
        layoutParams.getClass();
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.f9446a = (int) f2;
        guideline.setLayoutParams(eVar);
    }

    public static final void T(Guideline guideline, float f2) {
        guideline.getClass();
        ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
        layoutParams.getClass();
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.b = (int) f2;
        guideline.setLayoutParams(eVar);
    }

    public static void U(AccessibilityEvent accessibilityEvent, int i2) {
        accessibilityEvent.setContentChangeTypes(i2);
    }

    public static final void V(DlsCustomEllipsisTextView dlsCustomEllipsisTextView, String str) {
        dlsCustomEllipsisTextView.getClass();
        if (str != null) {
            dlsCustomEllipsisTextView.setOriginalText(str.toString());
            dlsCustomEllipsisTextView.setText(str);
        }
        if (com.bumptech.glide.d.a0(str)) {
            dlsCustomEllipsisTextView.setNumberOfLines(0);
        }
    }

    public static final void W(DlsCustomEllipsisTextView dlsCustomEllipsisTextView, String str) {
        dlsCustomEllipsisTextView.getClass();
        dlsCustomEllipsisTextView.setOriginalText(str);
        dlsCustomEllipsisTextView.setText(str);
        if (com.bumptech.glide.d.a0(str)) {
            dlsCustomEllipsisTextView.setNumberOfLines(0);
        }
    }

    public static final void X(View view, boolean z) {
        view.getClass();
        if (z && view.getStateListAnimator() == null) {
            view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(view.getContext(), in.swiggy.android.dish.c.dls_ck_radio_button_state_animator));
        }
    }

    public static final void Y(CustomClockView customClockView, boolean z) {
        customClockView.getClass();
        if (z) {
            ViewParent parent = customClockView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            AppCompatRadioButton appCompatRadioButton = viewGroup != null ? (AppCompatRadioButton) viewGroup.findViewById(in.swiggy.android.dish.g.radio_button_swiggy) : null;
            if (appCompatRadioButton != null) {
                int width = appCompatRadioButton.getWidth();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.dish.views.a(customClockView, width, 0));
                valueAnimatorOfFloat.start();
                valueAnimatorOfFloat.addListener(new n(customClockView, 6));
            }
        }
    }

    public static final void Z(MaterialCardView materialCardView, CardThemeColor cardThemeColor, int i2) {
        materialCardView.getClass();
        if (cardThemeColor == null) {
            materialCardView.setStrokeWidth(0);
            return;
        }
        Context context = materialCardView.getContext();
        context.getClass();
        materialCardView.setStrokeColor(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.i0(context, cardThemeColor)));
        materialCardView.setStrokeWidth(i2);
    }

    public static final void a(int i2, m mVar, androidx.compose.ui.q qVar, String str) {
        androidx.compose.ui.q qVar2;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(415764227);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.remindNudge.c(5);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            boolean z = (i3 & 14) == 4;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new i1(str, 21);
                i0Var.t0(objU2);
            }
            qVar2 = qVar;
            androidx.compose.ui.viewinterop.g.a(function1, qVar2, (Function1) objU2, i0Var, (i3 & 112) | 6, 0);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar2, i2, 3);
        }
    }

    public static final long b(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = androidx.compose.ui.input.key.a.O;
        return j2;
    }

    public static final void b0(View view, boolean z, Function0 function0, boolean z2) {
        view.getClass();
        function0.getClass();
        if (z) {
            Drawable background = view.getBackground();
            InsetDrawable insetDrawable = background instanceof InsetDrawable ? (InsetDrawable) background : null;
            if (insetDrawable == null) {
                return;
            }
            Drawable drawable = insetDrawable.getDrawable();
            final GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
            if (gradientDrawable == null) {
                return;
            }
            int color = z2 ? view.getContext().getColor(in.swiggy.android.dls.g.porcelain_green) : view.getContext().getColor(in.swiggy.android.dish.d.orange_10_alpha);
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            final int i2 = 0;
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(argbEvaluator, 0, Integer.valueOf(color));
            valueAnimatorOfObject.setDuration(250L);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.dish.adapter.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i3 = i2;
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    Object objF = com.appsflyer.internal.k.f(valueAnimator);
                    switch (i3) {
                        case 0:
                            gradientDrawable2.setColor(((Integer) objF).intValue());
                            break;
                        default:
                            gradientDrawable2.setColor(((Integer) objF).intValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(argbEvaluator, Integer.valueOf(color), 0);
            valueAnimatorOfObject2.setDuration(z2 ? 0L : 250L);
            final int i3 = 1;
            valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.dish.adapter.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i4 = i3;
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    Object objF = com.appsflyer.internal.k.f(valueAnimator);
                    switch (i4) {
                        case 0:
                            gradientDrawable2.setColor(((Integer) objF).intValue());
                            break;
                        default:
                            gradientDrawable2.setColor(((Integer) objF).intValue());
                            break;
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2);
            animatorSet.addListener(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(4, function0));
            animatorSet.start();
        }
    }

    public static final void c(final in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a aVar, androidx.compose.ui.q qVar, AppType appType, m mVar, int i2) {
        final in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a aVar2;
        androidx.compose.ui.q qVar2;
        String strA;
        Function0 function0;
        String str;
        String strA2;
        String str2;
        String str3 = aVar.f38970h;
        String str4 = aVar.f38967e;
        String str5 = aVar.f38964a;
        String str6 = aVar.f38969g;
        appType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1637709718);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | 48 | (i0Var.e(appType.ordinal()) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(1512535263);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            dVar.c(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.login_limit_exceeded_message_part1));
            String strO = androidx.camera.camera2.internal.l.o(str5, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.login_limit_exceeded_message_part2));
            int i4 = dVar.i(new s0(0L, 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
            try {
                dVar.c(strO);
                dVar.f(i4);
                dVar.c(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.login_limit_exceeded_message_part3));
                androidx.compose.ui.text.h hVarJ = dVar.j();
                i0Var.s(false);
                String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.fup_content_desc);
                String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.manage_device_content_desc);
                String str7 = String.format(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.login_main_content_disc), Arrays.copyOf(new Object[]{str5}, 1));
                String strA5 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.logout_content_desc);
                k0 k0Var = n2.f3607c;
                long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.shadow_start_color);
                u0 u0Var = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(k0Var, jN, u0Var));
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
                a0 a0VarA = z.a(dVar2, eVar, i0Var, 0);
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
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                n1.a(i0Var, n2.g(nVar, 20.0f));
                boolean zG = i0Var.g(str7);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = l.f6605a;
                if (zG || objU == w0Var) {
                    objU = new i1(str7, 19);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.w(n2.e(androidx.compose.ui.semantics.r.b(nVar, true, (Function1) objU), 1.0f), null, 3), androidx.compose.foundation.shape.g.b(16.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white), u0Var);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                androidx.compose.ui.q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
                a0 a0VarA2 = z.a(dVar2, eVar, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarW);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.w(n2.e(nVar, 1.0f), null, 3), 16.78f, 24.0f, 37.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 54);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.limit_error_icon, i0Var, 0), null, n2.g(n2.s(nVar, 29.0f), 42.96f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                n1.a(i0Var, n2.s(nVar, 16.0f));
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.composer.feature.remindNudge.c(6);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2);
                if (str4 == null || str4.length() == 0) {
                    i0Var.j0(-2075301880);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.login_limit_exceeded_heading);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-2075396182);
                    i0Var.s(false);
                    strA = str4;
                }
                in.swiggy.android.commons.utils.c.p(strA, qVarA, com.google.android.gms.dynamite.f.b0(i0Var).B(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.q0(i0Var).f44735d, false, i0Var, 0, 0, 196600);
                i0Var.s(true);
                g(aVar.f38968f, hVarJ, i0Var, 0);
                i0Var.s(true);
                i0Var.s(true);
                androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.k.o(n2.w(nVar, null, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13).then(new b1(androidx.compose.ui.b.n));
                i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarThen);
                i0Var.n0();
                if (i0Var.S) {
                    function0 = function1;
                    i0Var.l(function0);
                } else {
                    function0 = function1;
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
                androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function6);
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.runtime.t.p(null);
                    i0Var.t0(objU3);
                }
                h1 h1Var = (h1) objU3;
                boolean zG2 = i0Var.g(strA3);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    objU4 = new i1(strA3, 23);
                    i0Var.t0(objU4);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU4);
                String strA6 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.fup_label);
                int i5 = i3 & 14;
                boolean z = i5 == 4;
                Object objU5 = i0Var.U();
                if (z || objU5 == w0Var) {
                    final int i6 = 2;
                    objU5 = new Function0() { // from class: in.swiggy.android.composer.feature.swiggyOneDeviceLimit.ui.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i7 = i6;
                            in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a aVar3 = aVar;
                            switch (i7) {
                                case 0:
                                    aVar3.f38965c.invoke();
                                    break;
                                case 1:
                                    aVar3.f38966d.invoke();
                                    break;
                                default:
                                    aVar3.b.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU5);
                }
                androidx.compose.ui.q qVarW2 = n2.w(n2.z(androidx.compose.foundation.p.k(qVarB, false, strA6, null, null, (Function0) objU5, 13), null, 3), null, 3);
                Object objU6 = i0Var.U();
                if (objU6 == w0Var) {
                    objU6 = new androidx.compose.foundation.text.n(27, h1Var);
                    i0Var.t0(objU6);
                }
                androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.h.a(qVarW2, (Function1) objU6);
                String strA7 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.fair_usage_policy);
                long j2 = com.google.android.gms.dynamite.f.b0(i0Var).j();
                androidx.compose.ui.text.b1 b1Var = com.google.android.gms.dynamite.f.q0(i0Var).B;
                Object objU7 = i0Var.U();
                if (objU7 == w0Var) {
                    objU7 = new androidx.compose.foundation.text.n(28, h1Var);
                    i0Var.t0(objU7);
                }
                Function0 function7 = function0;
                in.swiggy.android.commons.utils.c.p(strA7, qVarA2, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, (Function1) objU7, b1Var, false, i0Var, 0, 196608, 163832);
                Object objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.composer.feature.remindNudge.c(7);
                    i0Var.t0(objU8);
                }
                in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.click_to_know_more_about), n2.w(n2.z(androidx.compose.foundation.p.n(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU8), false, 2), null, 3), null, 3), com.google.android.gms.dynamite.f.b0(i0Var).M1(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.q0(i0Var).r, false, i0Var, 0, 0, 196600);
                i0Var.s(true);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6885h, false);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, k0Var);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function3);
                androidx.activity.a.u(iHashCode6, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function6);
                androidx.compose.ui.q qVarW3 = n2.w(n2.e(nVar, 1.0f), null, 3);
                a0 a0VarA3 = z.a(dVar2, eVar, i0Var, 0);
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarW3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM7, function3);
                androidx.activity.a.u(iHashCode7, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD8, function6);
                boolean zG3 = i0Var.g(strA4);
                Object objU9 = i0Var.U();
                if (zG3 || objU9 == w0Var) {
                    objU9 = new i1(strA4, 20);
                    i0Var.t0(objU9);
                }
                androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU9), 1.0f);
                if (str6 == null || str6.length() == 0) {
                    i0Var.j0(742272214);
                    String strA8 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.manage_device_label);
                    i0Var.s(false);
                    str = strA8;
                } else {
                    i0Var.j0(742161606);
                    i0Var.s(false);
                    str = str6;
                }
                boolean z2 = i5 == 4;
                Object objU10 = i0Var.U();
                if (z2 || objU10 == w0Var) {
                    final int i7 = 0;
                    objU10 = new Function0() { // from class: in.swiggy.android.composer.feature.swiggyOneDeviceLimit.ui.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i7;
                            in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a aVar3 = aVar;
                            switch (i8) {
                                case 0:
                                    aVar3.f38965c.invoke();
                                    break;
                                case 1:
                                    aVar3.f38966d.invoke();
                                    break;
                                default:
                                    aVar3.b.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU10);
                }
                androidx.compose.ui.q qVarA3 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.k(qVarE, false, str, null, null, (Function0) objU10, 13), androidx.compose.foundation.shape.g.b(12.0f));
                long jI = com.google.android.gms.dynamite.f.b0(i0Var).I();
                long j3 = in.swiggy.android.dls.compose.theme.a.f44644a;
                if (!com.bumptech.glide.d.c0(appType) && !com.bumptech.glide.d.g0(appType) && !com.bumptech.glide.d.h0(appType)) {
                    jI = j3;
                }
                androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 17.0f, 1, androidx.compose.foundation.p.d(qVarA3, jI, u0Var));
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode8 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarM2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM8, function3);
                androidx.activity.a.u(iHashCode8, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD9, function6);
                Object objU11 = i0Var.U();
                if (objU11 == w0Var) {
                    objU11 = new in.swiggy.android.composer.feature.remindNudge.c(2);
                    i0Var.t0(objU11);
                }
                androidx.compose.ui.q qVarW4 = n2.w(n2.z(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU11), null, 3), null, 3);
                if (str6 == null || str6.length() == 0) {
                    i0Var.j0(-1450191875);
                    strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.manage_devices);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1450294392);
                    i0Var.s(false);
                    strA2 = str6;
                }
                in.swiggy.android.commons.utils.c.p(strA2, qVarW4, com.google.android.gms.dynamite.f.b0(i0Var).C1(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.q0(i0Var).w, false, i0Var, 0, 0, 196600);
                com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 20.0f, i0Var);
                androidx.compose.ui.q qVarW5 = n2.w(n2.e(nVar, 1.0f), null, 3);
                z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode9 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM9 = i0Var.m();
                androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarW5);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM9, function3);
                androidx.activity.a.u(iHashCode9, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD10, function6);
                boolean zG4 = i0Var.g(strA5);
                Object objU12 = i0Var.U();
                if (zG4 || objU12 == w0Var) {
                    objU12 = new i1(strA5, 22);
                    i0Var.t0(objU12);
                }
                androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU12);
                String strA9 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.logout_label);
                boolean z3 = i5 == 4;
                Object objU13 = i0Var.U();
                if (z3 || objU13 == w0Var) {
                    final int i8 = 1;
                    aVar2 = aVar;
                    objU13 = new Function0() { // from class: in.swiggy.android.composer.feature.swiggyOneDeviceLimit.ui.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i8;
                            in.swiggy.android.composer.feature.swiggyOneDeviceLimit.state.a aVar3 = aVar2;
                            switch (i9) {
                                case 0:
                                    aVar3.f38965c.invoke();
                                    break;
                                case 1:
                                    aVar3.f38966d.invoke();
                                    break;
                                default:
                                    aVar3.b.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU13);
                } else {
                    aVar2 = aVar;
                }
                androidx.compose.ui.q qVarW6 = n2.w(n2.z(androidx.compose.foundation.p.k(qVarB2, false, strA9, null, null, (Function0) objU13, 13), null, 3), null, 3);
                if (str3 == null || str3.length() == 0) {
                    i0Var.j0(-621352867);
                    String strA10 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.logout_from_this_device);
                    i0Var.s(false);
                    str2 = strA10;
                } else {
                    i0Var.j0(-621456593);
                    i0Var.s(false);
                    str2 = str3;
                }
                in.swiggy.android.commons.utils.c.p(str2, qVarW6, (com.bumptech.glide.d.c0(appType) || com.bumptech.glide.d.g0(appType) || com.bumptech.glide.d.h0(appType)) ? com.google.android.gms.dynamite.f.b0(i0Var).I() : j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.q0(i0Var).w, false, i0Var, 0, 0, 196600);
                i0Var = i0Var;
                com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 38.0f, i0Var);
                androidx.appcompat.widget.a1.x(i0Var, true, true, true);
                qVar2 = nVar;
            } catch (Throwable th) {
                dVar.f(i4);
                throw th;
            }
        } else {
            aVar2 = aVar;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(i2, 13, qVar2, aVar2, appType);
        }
    }

    public static final int c0(q qVar, Orientation orientation) {
        return (int) (orientation == Orientation.Vertical ? qVar.s & 4294967295L : qVar.s >> 32);
    }

    public static final void d(in.swiggy.android.widget.menu.error.state.compose.b bVar, Function0 function0, androidx.compose.ui.q qVar, m mVar, int i2) {
        int i3;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1424113431);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.q qVarThen = qVar.then(n2.f3607c);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            z2.a(androidx.compose.foundation.p.d(qVarThen, wVar.Q1(), androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(-834330541, new in.swiggy.android.widget.entity.masthead.compose.i(i4, bVar, function0), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(bVar, function0, qVar, i2, 6);
        }
    }

    public static void d0(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        int i2 = 14;
        int i3 = 0;
        int i4 = 6;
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
                long j26 = j23 & 4294967295L;
                long j27 = (j22 * j2) + (jB2 & 4294967295L);
                int i11 = (int) j27;
                iArr2[4] = i10 | (i11 << 1);
                int i12 = i11 >>> 31;
                long jB4 = j4.b(j22, j7, j27 >>> 32, jB3 & 4294967295L);
                long jB5 = j4.b(j22, j10, jB4 >>> 32, j24);
                long jB6 = j4.b(j22, j15, jB5 >>> 32, j26);
                long j28 = j25 + (jB6 >>> 32);
                long j29 = ((long) iArr[5]) & 4294967295L;
                long j30 = (((long) iArr2[9]) & 4294967295L) + (j28 >>> 32);
                long j31 = j28 & 4294967295L;
                long j32 = (((long) iArr2[10]) & 4294967295L) + (j30 >>> 32);
                long j33 = j30 & 4294967295L;
                long j34 = (j29 * j2) + (jB4 & 4294967295L);
                int i13 = (int) j34;
                iArr2[5] = i12 | (i13 << 1);
                int i14 = i13 >>> 31;
                long jB7 = j4.b(j29, j7, j34 >>> 32, jB5 & 4294967295L);
                long jB8 = j4.b(j29, j10, jB7 >>> 32, jB6 & 4294967295L);
                long jB9 = j4.b(j29, j15, jB8 >>> 32, j31);
                long j35 = jB8 & 4294967295L;
                long jB10 = j4.b(j29, j22, jB9 >>> 32, j33);
                long j36 = j32 + (jB10 >>> 32);
                long j37 = jB10 & 4294967295L;
                long j38 = ((long) iArr[6]) & 4294967295L;
                long j39 = (((long) iArr2[11]) & 4294967295L) + (j36 >>> 32);
                long j40 = j36 & 4294967295L;
                long j41 = (((long) iArr2[12]) & 4294967295L) + (j39 >>> 32);
                long j42 = j39 & 4294967295L;
                long j43 = (j38 * j2) + (jB7 & 4294967295L);
                int i15 = (int) j43;
                iArr2[6] = i14 | (i15 << 1);
                int i16 = i15 >>> 31;
                long jB11 = j4.b(j38, j7, j43 >>> 32, j35);
                long jB12 = j4.b(j38, j10, jB11 >>> 32, jB9 & 4294967295L);
                long jB13 = j4.b(j38, j15, jB12 >>> 32, j37);
                long jB14 = j4.b(j38, j22, jB13 >>> 32, j40);
                long jB15 = j4.b(j38, j29, jB14 >>> 32, j42);
                long j44 = j41 + (jB15 >>> 32);
                int i17 = (int) jB11;
                iArr2[7] = (i17 << 1) | i16;
                int i18 = (int) jB12;
                iArr2[8] = (i17 >>> 31) | (i18 << 1);
                int i19 = i18 >>> 31;
                int i20 = (int) jB13;
                iArr2[9] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                int i22 = (int) jB14;
                iArr2[10] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                int i24 = (int) jB15;
                iArr2[11] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j44;
                iArr2[12] = i25 | (i26 << 1);
                iArr2[13] = ((iArr2[13] + ((int) (j44 >>> 32))) << 1) | (i26 >>> 31);
                return;
            }
            i4 = i5;
        }
    }

    public static final void e(in.swiggy.address.searchLocation.ui.dialog.c cVar, in.swiggy.address.searchLocation.actionHandler.a aVar, m mVar, int i2) {
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1808841969);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.i(aVar) ? 32 : 16);
        boolean z = false;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (cVar != null) {
                i0Var.j0(1743736206);
                int i5 = 14;
                boolean zI = ((i3 & 14) == 4) | i0Var.i(aVar);
                Object objU = i0Var.U();
                if (zI || objU == l.f6605a) {
                    objU = new com.moengage.pushbase.internal.action.b(aVar, cVar, z, i5);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(1868796353, new in.swiggy.address.searchLocation.ui.dialog.a(cVar, aVar), i0Var), i0Var, 384, 2);
            } else {
                i0Var.j0(1741293747);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.dialog.a(cVar, aVar, i2, i4);
        }
    }

    public static void e0(Object obj, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("get_play_integrity_response", Boolean.TRUE);
        linkedHashMap.put("integrity_decrypt_key", str);
        linkedHashMap.put("integrity_verify_key", str2);
        androidx.work.g gVar = new androidx.work.g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        androidx.work.t tVar = new androidx.work.t(FingerprintEventWorker.class);
        tVar.f12388c.f12657e = gVar;
        u uVar = (u) tVar.b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        existingWorkPolicy.getClass();
        if (obj instanceof androidx.work.multiprocess.p) {
            ((androidx.work.multiprocess.p) obj).b("FingerprintEventWorker", existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c("FingerprintEventWorker", existingWorkPolicy, uVar);
        }
    }

    public static final void f(final in.swiggy.address.searchLocation.ui.dialog.c cVar, final in.swiggy.address.searchLocation.actionHandler.a aVar, m mVar, int i2) {
        long jA;
        final int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-665612196);
        int i4 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.runtime.z2 z2Var = s.f37745a;
            if (in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(z2Var))) {
                i0Var.j0(611431098);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(611511667);
                i0Var.s(false);
                jA = androidx.compose.ui.graphics.a0.f7009e;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(nVar, jA, fVarB)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            cVar.getClass();
            x.g("Are you sure you want to delete this address?", TextStyleV2.SUBHEADING1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarE, 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var.j0(46437486);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            dVar.b(androidx.compose.ui.text.i.a(cVar.f28745a, new s0(com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530), null));
            dVar.b(androidx.compose.ui.text.i.a(cVar.b, new s0(com.google.android.gms.dynamite.f.b0(i0Var).M1(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), null));
            androidx.compose.ui.text.h hVarJ = dVar.j();
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.q(hVarJ, n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, null, null, com.google.android.gms.dynamite.f.r0(i0Var).o, false, i0Var, 48, 3120, 382972);
            i0Var = i0Var;
            n1.a(i0Var, n2.o(nVar, 20.0f));
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            o oVar = new o(null);
            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            ((ThemeType) i0Var.k(z2Var)).getClass();
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            int i5 = i4 & 14;
            boolean zI = i0Var.i(view) | i0Var.i(aVar) | (i5 == 4);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = l.f6605a;
            if (zI || objU == w0Var) {
                i3 = 0;
                objU = new Function0() { // from class: in.swiggy.address.searchLocation.ui.dialog.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i3;
                        c cVar2 = cVar;
                        in.swiggy.address.searchLocation.actionHandler.a aVar2 = aVar;
                        View view2 = view;
                        switch (i6) {
                            case 0:
                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                aVar2.b(cVar2.f28747d);
                                break;
                            default:
                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                aVar2.b(cVar2.f28746c);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            } else {
                i3 = 0;
            }
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            in.swiggy.android.dls.compose.superbutton.w wVar = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            int i6 = i3;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar, bVar, eVar, wVar, rVar, buttonElevationConfig, "No", (String) null, hVar, (Function0) objU, 1280), j2.a(nVar, 0.5f), null, null, null, null, i0Var, 0, 60);
            o oVar2 = new o(null);
            ((ThemeType) i0Var.k(z2Var)).getClass();
            ((ThemeType) i0Var.k(z2Var)).getClass();
            int i7 = (i0Var.i(view) ? 1 : 0) | (i0Var.i(aVar) ? 1 : 0) | (i5 == 4 ? 1 : i6);
            Object objU2 = i0Var.U();
            if (i7 != 0 || objU2 == w0Var) {
                final int i8 = 1;
                objU2 = new Function0() { // from class: in.swiggy.address.searchLocation.ui.dialog.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i9 = i8;
                        c cVar2 = cVar;
                        in.swiggy.address.searchLocation.actionHandler.a aVar2 = aVar;
                        View view2 = view;
                        switch (i9) {
                            case 0:
                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                aVar2.b(cVar2.f28747d);
                                break;
                            default:
                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                aVar2.b(cVar2.f28746c);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU2);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar, rVar, buttonElevationConfig, "Yes", (String) null, hVar, (Function0) objU2, 1280), j2.a(nVar, 0.5f), null, null, null, null, i0Var, 0, 60);
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.dialog.a(cVar, aVar, i2, 2);
        }
    }

    public static int f0(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j7 = ((((long) iArr[5]) & 4294967295L) - (((long) iArr2[5]) & 4294967295L)) + (j6 >> 32);
        iArr3[5] = (int) j7;
        long j8 = ((((long) iArr[6]) & 4294967295L) - (((long) iArr2[6]) & 4294967295L)) + (j7 >> 32);
        iArr3[6] = (int) j8;
        return (int) (j8 >> 32);
    }

    public static final void g(String str, androidx.compose.ui.text.h hVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2028913603);
        int i3 = 4;
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(hVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.runtime.w0 w0Var = l.f6605a;
            int i5 = 3;
            if (str == null || str.length() == 0) {
                i0Var.j0(290826785);
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.composer.feature.remindNudge.c(i3);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.w(n2.e(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU), 1.0f), null, 3), 16.0f, 16.0f, 20.0f, 20.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jF = wVar.f();
                i0Var.j0(1076531830);
                g0 g0Var = (g0) i0Var.k(l0.f44793a);
                i0Var.s(false);
                in.swiggy.android.commons.utils.c.q(hVar, qVarN, jF, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, g0Var.o, false, i0Var, (i4 >> 3) & 14, 0, 393208);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var.j0(290491458);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.composer.feature.remindNudge.c(i5);
                    i0Var.t0(objU2);
                }
                a(i4 & 14, i0Var, androidx.compose.foundation.layout.k.n(n2.w(n2.e(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2), 1.0f), null, 3), 16.0f, 16.0f, 20.0f, 20.0f), str);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(str, hVar, i2, 25);
        }
    }

    public static androidx.appcompat.view.d g0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.themeComponentOverlay});
        typedArrayObtainStyledAttributes.getClass();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return new androidx.appcompat.view.d(context, resourceId);
    }

    public static int h(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j7 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (j6 >>> 32);
        iArr3[5] = (int) j7;
        long j8 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (j7 >>> 32);
        iArr3[6] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static BigInteger h0(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i2 = 0; i2 < 7; i2++) {
            int i3 = iArr[i2];
            if (i3 != 0) {
                kotlin.jvm.internal.u.B(i3, bArr, (6 - i2) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int i(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j7 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (((long) iArr3[5]) & 4294967295L) + (j6 >>> 32);
        iArr3[5] = (int) j7;
        long j8 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (((long) iArr3[6]) & 4294967295L) + (j7 >>> 32);
        iArr3[6] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static final void i0(AddItemButtonV2 addItemButtonV2, ThemeType themeType) {
        addItemButtonV2.getClass();
        themeType.getClass();
        Context context = addItemButtonV2.getContext();
        context.getClass();
        Drawable drawable = kotlin.jvm.internal.u.k0(themeType, context).getDrawable(in.swiggy.android.dls.i.add_button_background_selector);
        drawable.getClass();
        addItemButtonV2.getButtonContainer$lib_release().setBackground(drawable);
    }

    public static final void j(View view, boolean z) {
        view.getClass();
        if (z) {
            int paddingStart = view.getPaddingStart();
            int paddingEnd = view.getPaddingEnd();
            int paddingTop = view.getPaddingTop();
            int paddingBottom = view.getPaddingBottom();
            view.setBackground(view.getContext().getDrawable(in.swiggy.android.dish.f.dls_ck_bkgd_menu_customization));
            view.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
    }

    public static String j0(int i2, String str) {
        if (i2 <= 0) {
            zzfc.zzb("index out of range for prefix", str);
            return "";
        }
        return str + i2;
    }

    public static final void k(Uri.Builder builder, Uri uri, String str, String str2) {
        str2.getClass();
        if (uri.getQueryParameter(str) == null) {
            builder.appendQueryParameter(str, str2);
        }
    }

    public static void l(int i2, int[] iArr, int[] iArr2) {
        iArr2[i2] = iArr[0];
        iArr2[i2 + 1] = iArr[1];
        iArr2[i2 + 2] = iArr[2];
        iArr2[i2 + 3] = iArr[3];
        iArr2[i2 + 4] = iArr[4];
        iArr2[i2 + 5] = iArr[5];
        iArr2[i2 + 6] = iArr[6];
    }

    public static void m(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static boolean n(int[] iArr, int[] iArr2) {
        for (int i2 = 6; i2 >= 0; i2--) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static int[] o(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            kotlinx.io.a.w();
            return null;
        }
        int[] iArr = new int[7];
        for (int i2 = 0; i2 < 7; i2++) {
            iArr[i2] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static AnalyticsData p(MenuItem menuItem, Restaurant restaurant, String str) {
        restaurant.getClass();
        menuItem.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        List<ItemLevelOfferTags> list = menuItem.itemLevelOfferTag;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String id = ((ItemLevelOfferTags) it.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
        }
        List<MenuSpecialItemCategoryTags> list2 = menuItem.specialCategoryTags;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                String id2 = ((MenuSpecialItemCategoryTags) it2.next()).getId();
                if (id2 != null) {
                    arrayList.add(id2);
                }
            }
        }
        HashMap mapE = p0.e(new Pair("Badge_id", CollectionsKt.b0(arrayList, null, null, null, new in.swiggy.android.menupage.viewmodel.q(6), 31)), new Pair("Restaurant_id", restaurant.mId));
        if (restaurant.isPromoted) {
            String str2 = restaurant.adTrackingID;
            String string = str2 != null ? StringsKt.u0(str2).toString() : null;
            if (string != null && string.length() != 0) {
                String str3 = restaurant.adTrackingID;
                if (str3 == null) {
                    str3 = "";
                }
                mapE.put("adTrackingId", Uri.parse(str3).toString());
            }
        }
        String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.o(mapE)));
        string2.getClass();
        return new AnalyticsData(str, defpackage.w.m(restaurant.mId, "~", menuItem.mId), string2, null, "click-item", null, null, null, 192, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    public static final in.swiggy.android.widget.commons.mediapolicy.c q(IFeatureFlags iFeatureFlags) {
        PerformanceLevel performanceLevelB;
        in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
        PerformanceLevel performanceLevelB2 = in.swiggy.android.perfkit.perfprofiling.a.b(1);
        PerformanceLevel performanceLevel = PerformanceLevel.LOW;
        if (performanceLevelB2 != performanceLevel || ((performanceLevelB = in.swiggy.android.perfkit.perfprofiling.a.b(2)) != performanceLevel && performanceLevelB != PerformanceLevel.AVERAGE)) {
            return new in.swiggy.android.widget.commons.mediapolicy.c();
        }
        if (iFeatureFlags == null) {
            return new in.swiggy.android.widget.commons.mediapolicy.c();
        }
        String value = iFeatureFlags.getValue("xp_gd_mobile_app_enabled");
        if (value == null) {
            value = "";
        }
        if (StringsKt.T(value)) {
            value = "true";
        }
        if (!com.facebook.appevents.j.O(value, false)) {
            return new in.swiggy.android.widget.commons.mediapolicy.c();
        }
        String value2 = iFeatureFlags.getValue("gd_policy_config");
        Object objB = null;
        if (value2 == null) {
            value2 = "{\"video_autoplay_im_home_inline_reels_enabled\":false,\"video_autoplay_im_pdp_enabled\":false,\"video_autoplay_oic_listing_enabled\":false,\"video_autoplay_mxn_home_enabled\":false,\"im_shimmer_optmization_enabled\":false,\"im_contextual_list_optmization_enabled\":false,\"im_crouton_optimization_enabled\":false,\"im_browsable_pdp_optimization_enabled\":false}";
        } else {
            if (StringsKt.T(value2)) {
                value2 = null;
            }
            if (value2 == null) {
                value2 = "{\"video_autoplay_im_home_inline_reels_enabled\":false,\"video_autoplay_im_pdp_enabled\":false,\"video_autoplay_oic_listing_enabled\":false,\"video_autoplay_mxn_home_enabled\":false,\"im_shimmer_optmization_enabled\":false,\"im_contextual_list_optmization_enabled\":false,\"im_crouton_optimization_enabled\":false,\"im_browsable_pdp_optimization_enabled\":false}";
            }
        }
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        if (!StringsKt.T(value2)) {
            try {
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(value2, in.swiggy.android.widget.commons.mediapolicy.c.Companion.serializer());
            } catch (Throwable th) {
                w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
            }
        }
        in.swiggy.android.widget.commons.mediapolicy.c cVar = (in.swiggy.android.widget.commons.mediapolicy.c) objB;
        return cVar == null ? new in.swiggy.android.widget.commons.mediapolicy.c() : cVar;
    }

    public static int r(int[] iArr) {
        return iArr[0] & 1;
    }

    public static int s(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    public static final String t(DialogOptions dialogOptions) throws JSONException {
        String str;
        dialogOptions.getClass();
        JSONObject jSONObject = new JSONObject();
        int i2 = in.swiggy.android.nux.loginsignup.notificationpermission.model.a.f60734a[dialogOptions.ordinal()];
        if (i2 == 1) {
            str = "allow";
        } else if (i2 == 2) {
            str = "deny";
        } else if (i2 == 3) {
            str = "dismiss";
        } else if (i2 == 4) {
            str = "not_now";
        } else {
            if (i2 != 5) {
                p.j();
                return null;
            }
            str = "-";
        }
        JSONObject jSONObjectPut = jSONObject.put("pn_permission", str);
        String string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
        string.getClass();
        return string;
    }

    public static final Object u(coil3.request.f fVar, androidx.core.view.accessibility.d dVar) {
        Object obj = fVar.s.f13608a.get(dVar);
        if (obj != null) {
            return obj;
        }
        Object obj2 = fVar.u.n.f13608a.get(dVar);
        return obj2 == null ? dVar.f9881a : obj2;
    }

    public static final Object v(coil3.request.l lVar, androidx.core.view.accessibility.d dVar) {
        Object obj = lVar.f13838j.f13608a.get(dVar);
        return obj == null ? dVar.f9881a : obj;
    }

    public static final int w(long j2) {
        return (int) (j2 >> 32);
    }

    public static int x(PreSearchQueryWidgetType preSearchQueryWidgetType, boolean z) {
        preSearchQueryWidgetType.getClass();
        int i2 = preSearchQueryWidgetType == PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES ? 11 : 10;
        int i3 = i2 + 8;
        if (preSearchQueryWidgetType != PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES) {
            i3 = i2 + 27;
        }
        return i3 + 12 + (z ? 4 : 6) + 3;
    }

    public static ArrayList y(int i2, ArrayList arrayList) {
        int i3;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = arrayList;
        while (true) {
            ArrayList arrayList4 = arrayList3;
            if (arrayList4.isEmpty()) {
                return arrayList2;
            }
            int size = arrayList3.size();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = arrayList3;
            ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(arrayList6, 10));
            Iterator it = arrayList6.iterator();
            while (true) {
                int i4 = 0;
                if (!it.hasNext()) {
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar = aVar instanceof in.swiggy.android.widgetviewmodels.search.presearchquery.b ? (in.swiggy.android.widgetviewmodels.search.presearchquery.b) aVar : null;
                if (bVar != null) {
                    i4 = bVar.D;
                }
                arrayList7.add(Integer.valueOf(i4));
            }
            ArrayList arrayList8 = new ArrayList(arrayList4);
            int i5 = size + 1;
            Boolean[][] boolArr = new Boolean[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = i2 + 1;
                Boolean[] boolArr2 = new Boolean[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    boolArr2[i8] = Boolean.FALSE;
                }
                boolArr[i6] = boolArr2;
            }
            if (size >= 0) {
                int i9 = 0;
                while (true) {
                    if (i2 >= 0) {
                        int i10 = 0;
                        while (true) {
                            if (i9 != 0 && i10 != 0) {
                                int i11 = i9 - 1;
                                if (((Number) arrayList7.get(i11)).intValue() <= i10) {
                                    boolArr[i9][i10] = Boolean.valueOf(boolArr[i11][i10 - ((Number) arrayList7.get(i11)).intValue()].booleanValue() || boolArr[i11][i10].booleanValue());
                                } else {
                                    boolArr[i9][i10] = boolArr[i11][i10];
                                }
                            } else if (i10 == 0) {
                                boolArr[i9][i10] = Boolean.TRUE;
                            }
                            if (i10 == i2) {
                                break;
                            }
                            i10++;
                        }
                    }
                    if (i9 == size) {
                        break;
                    }
                    i9++;
                }
            }
            int iIntValue = i2;
            while (!boolArr[size][iIntValue].booleanValue()) {
                iIntValue--;
            }
            if (1 <= size) {
                while (true) {
                    int i12 = size - i3;
                    if (iIntValue >= ((Number) arrayList7.get(i12)).intValue() && boolArr[i5 - i3][iIntValue - ((Number) arrayList7.get(i12)).intValue()].booleanValue()) {
                        arrayList5.add(arrayList3.get(i12));
                        arrayList8.remove(i12);
                        iIntValue -= ((Number) arrayList7.get(i12)).intValue();
                    }
                    i3 = i3 != size ? i3 + 1 : 1;
                }
            }
            arrayList2.addAll(arrayList5);
            arrayList3 = arrayList8;
        }
    }

    public static int z(String str, float f2, Typeface typeface, float f3) {
        str.getClass();
        typeface.getClass();
        Rect rect = new Rect();
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(f2);
        textPaint.setLetterSpacing(f3);
        textPaint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }
}
