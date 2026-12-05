package in.swiggy.android.swiggylynx.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.renderscript.Allocation;
import android.renderscript.BaseObj;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.core.view.a1;
import androidx.databinding.z;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.Direction;
import app.rive.runtime.kotlin.core.Loop;
import app.rive.runtime.kotlin.core.SMIInput;
import app.rive.runtime.kotlin.core.SMINumber;
import app.rive.runtime.kotlin.core.StateMachineInstance;
import coil3.size.Scale;
import com.appsflyer.attribution.RequestError;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.swiggy.android.dw.schema.properties.Typography;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.blpathways.view.BlPathwaysIndicatorView;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.imCart.v;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.android.widget.compose.kit.o0;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static void A(int[] iArr, int[] iArr2, int[] iArr3) {
        in.swiggy.android.nux.fragments.b.Y(iArr, iArr2, iArr3);
        long j2 = ((long) iArr2[6]) & 4294967295L;
        long j3 = ((long) iArr2[7]) & 4294967295L;
        long j4 = ((long) iArr2[8]) & 4294967295L;
        long j5 = ((long) iArr2[9]) & 4294967295L;
        long j6 = ((long) iArr2[10]) & 4294967295L;
        long j7 = ((long) iArr2[11]) & 4294967295L;
        long j8 = ((long) iArr[6]) & 4294967295L;
        long j9 = j8 * j2;
        iArr3[12] = (int) j9;
        long j10 = (j8 * j3) + (j9 >>> 32);
        iArr3[13] = (int) j10;
        long j11 = (j8 * j4) + (j10 >>> 32);
        iArr3[14] = (int) j11;
        long j12 = (j8 * j5) + (j11 >>> 32);
        iArr3[15] = (int) j12;
        long j13 = (j8 * j6) + (j12 >>> 32);
        iArr3[16] = (int) j13;
        long j14 = (j8 * j7) + (j13 >>> 32);
        iArr3[17] = (int) j14;
        iArr3[18] = (int) (j14 >>> 32);
        int i2 = 12;
        int i3 = 1;
        while (i3 < 6) {
            int i4 = i2 + 1;
            int i5 = i3;
            long j15 = ((long) iArr[6 + i3]) & 4294967295L;
            long j16 = j4;
            long j17 = (j15 * j2) + (((long) iArr3[i4]) & 4294967295L);
            iArr3[i4] = (int) j17;
            int i6 = i2 + 2;
            long j18 = (j15 * j3) + (((long) iArr3[i6]) & 4294967295L) + (j17 >>> 32);
            iArr3[i6] = (int) j18;
            int i7 = i2 + 3;
            long j19 = (j15 * j16) + (((long) iArr3[i7]) & 4294967295L) + (j18 >>> 32);
            iArr3[i7] = (int) j19;
            int i8 = i2 + 4;
            long j20 = (j15 * j5) + (((long) iArr3[i8]) & 4294967295L) + (j19 >>> 32);
            iArr3[i8] = (int) j20;
            int i9 = i2 + 5;
            long j21 = (j15 * j6) + (((long) iArr3[i9]) & 4294967295L) + (j20 >>> 32);
            iArr3[i9] = (int) j21;
            int i10 = i2 + 6;
            long j22 = (j15 * j7) + (((long) iArr3[i10]) & 4294967295L) + (j21 >>> 32);
            iArr3[i10] = (int) j22;
            iArr3[i2 + 7] = (int) (j22 >>> 32);
            i3 = i5 + 1;
            i2 = i4;
            j4 = j16;
        }
        int iP = in.swiggy.android.nux.fragments.b.p(iArr3, iArr3);
        int iO = in.swiggy.android.nux.fragments.b.o(18, iArr3, 12, iArr3, in.swiggy.android.nux.fragments.b.o(0, iArr3, 6, iArr3, 0) + iP) + iP;
        int[] iArr4 = new int[6];
        int[] iArr5 = new int[6];
        boolean z = in.swiggy.android.nux.fragments.b.B(iArr, iArr, iArr4) != in.swiggy.android.nux.fragments.b.B(iArr2, iArr2, iArr5);
        int[] iArr6 = new int[12];
        in.swiggy.android.nux.fragments.b.Y(iArr4, iArr5, iArr6);
        in.swiggy.android.orderdetails.utils.b.k(24, iO + (z ? in.swiggy.android.orderdetails.utils.b.i(12, 6, iArr6, iArr3) : in.swiggy.android.orderdetails.utils.b.f0(12, 6, iArr6, iArr3)), 18, iArr3);
    }

    public static void B(String str, IFeatureFlags iFeatureFlags, Function1 function1) {
        String name;
        boolean z = false;
        try {
            List list = u(iFeatureFlags).f66050a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.K(str, (String) it.next(), true)) {
                        z = true;
                        break;
                    }
                }
            }
            z = !z;
        } catch (Exception e2) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
        function1.invoke(Boolean.valueOf(z));
    }

    public static final v C(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            if (str == null) {
                str = "";
            }
            failure = Uri.parse(str);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri != null) {
            String queryParameter = uri.getQueryParameter("spinId");
            String str2 = queryParameter != null ? queryParameter : "";
            if (!StringsKt.T(str2)) {
                return new v(str2);
            }
        }
        return null;
    }

    public static Integer D(String str) {
        String name;
        try {
            return Integer.valueOf(x.x(str, "0x", false) ? (int) Long.parseLong(StringsKt.X(str, "0x"), CharsKt.checkRadix(16)) : Integer.parseInt(str));
        } catch (Exception e2) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return null;
        }
    }

    public static final float E(in.swiggy.android.blpathways.view.s sVar, BlPathwaysIndicatorView blPathwaysIndicatorView, boolean z) {
        int[] iArr = new int[2];
        sVar.getRowView().getLocationInWindow(iArr);
        int i2 = iArr[0];
        int[] iArr2 = new int[2];
        blPathwaysIndicatorView.getLocationInWindow(iArr2);
        float f2 = i2 - iArr2[0];
        float dimension = blPathwaysIndicatorView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp) - blPathwaysIndicatorView.getResources().getDimension(in.swiggy.android.blpathways.h.bl_pathways_indicator_edge_overhang);
        return z ? f2 + dimension : (f2 + sVar.getViewportWidth()) - dimension;
    }

    public static void F(HomeActivity homeActivity, in.swiggy.android.commonapp.databinding.f fVar, boolean z, InitialSplashPage initialSplashPage) {
        fVar.getClass();
        initialSplashPage.getClass();
        int[] iArr = new int[2];
        z zVar = (z) fVar.p0.b;
        Object obj = null;
        a5 a5Var = zVar instanceof a5 ? (a5) zVar : null;
        if (a5Var == null) {
            homeActivity.G1(iArr, initialSplashPage);
            return;
        }
        FrameLayout frameLayout = a5Var.w;
        frameLayout.getClass();
        List listO = kotlin.sequences.s.o(new a1(frameLayout));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listO) {
            if (((View) obj2).getVisibility() == 0) {
                arrayList.add(obj2);
            }
        }
        for (Object obj3 : arrayList) {
            View view = (View) obj3;
            if ((view instanceof AddressSelectorItem) || (view instanceof ImAddressSelectorItem)) {
                obj = obj3;
                break;
            }
        }
        View view2 = (View) obj;
        if (view2 != null) {
            view2.post(new in.swiggy.android.discovery.splash.a(view2, iArr, homeActivity, initialSplashPage, z));
        } else {
            homeActivity.G1(iArr, initialSplashPage);
        }
    }

    public static final ArrayList G(List list, List list2, o1 o1Var, androidx.compose.runtime.m mVar, int i2) {
        List list3 = list;
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(CollectionsKt.E0(list3));
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            if (list instanceof RandomAccess) {
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add((androidx.navigation3.runtime.g) o1Var.invoke(list.get(i3)));
                }
                objU = arrayList;
            } else {
                ArrayList arrayList2 = new ArrayList(b0.q(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList2.add((androidx.navigation3.runtime.g) o1Var.invoke(it.next()));
                }
                objU = arrayList2;
            }
            i0Var.t0(objU);
        }
        return H((List) objU, list2, i0Var, i2 & 112);
    }

    public static final ArrayList H(List list, List list2, androidx.compose.runtime.m mVar, int i2) {
        List list3;
        ArrayList arrayList;
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new LinkedHashSet();
            i0Var.t0(objU);
        }
        Set set = (Set) objU;
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new LinkedHashSet();
            i0Var.t0(objU2);
        }
        Set set2 = (Set) objU2;
        i0Var.j0(110758886);
        if (list instanceof RandomAccess) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                List list4 = list2;
                arrayList.add(k((androidx.navigation3.runtime.g) list.get(i3), list4, set, set2, i0Var, i2 & 112));
                i3++;
                list2 = list4;
            }
            list3 = list2;
        } else {
            list3 = list2;
            List list5 = list;
            arrayList = new ArrayList(b0.q(list5, 10));
            Iterator it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(k((androidx.navigation3.runtime.g) it.next(), list3, set, set2, i0Var, i2 & 112));
            }
        }
        ArrayList arrayList2 = arrayList;
        i0Var.s(false);
        b(arrayList2, list3, set, set2, i0Var, i2 & 112);
        return arrayList2;
    }

    public static String I(RiveAnimationView riveAnimationView, String str) {
        String name;
        riveAnimationView.getClass();
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        StateMachineInstance stateMachineInstance = (StateMachineInstance) CollectionsKt.firstOrNull(riveAnimationView.getController().getStateMachines());
        return (stateMachineInstance == null || (name = stateMachineInstance.getName()) == null) ? "State Machine 1" : name;
    }

    public static final int J(in.swiggy.android.commons.utils.contextservice.c cVar, Float f2) {
        cVar.getClass();
        if (f2 == null) {
            return 0;
        }
        float fFloatValue = f2.floatValue();
        if (fFloatValue >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return com.google.android.play.core.appupdate.b.Q(fFloatValue, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        }
        return -1;
    }

    public static final float K(View view, BlPathwaysIndicatorView blPathwaysIndicatorView, boolean z) {
        View viewFindViewById;
        int id = view.getId();
        int i2 = in.swiggy.android.blpathways.j.separator;
        if (id == i2) {
            viewFindViewById = view;
        } else if (!(view instanceof ViewGroup) || (viewFindViewById = view.findViewById(i2)) == null) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            view = viewFindViewById;
        }
        return m(view, blPathwaysIndicatorView, z);
    }

    public static final void L(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255.0f));
    }

    public static final void M(MaterialCardView materialCardView, int i2) {
        materialCardView.getClass();
        materialCardView.setStrokeWidth(i2);
    }

    public static final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k N(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k kVar) {
        AnalyticsData analyticsDataCopy$default;
        AnalyticsData analyticsDataCopy$default2;
        AnalyticsData analyticsData = kVar.f73294d;
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, extraData != null ? p0.o(extraData) : null, 127, null);
        } else {
            analyticsDataCopy$default = null;
        }
        AnalyticsData analyticsData2 = kVar.f73295e;
        if (analyticsData2 != null) {
            Map<String, String> extraData2 = analyticsData2.getExtraData();
            analyticsDataCopy$default2 = AnalyticsData.copy$default(analyticsData2, null, null, null, null, null, null, null, extraData2 != null ? p0.o(extraData2) : null, 127, null);
        } else {
            analyticsDataCopy$default2 = null;
        }
        Map map = kVar.f73298h;
        return in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k.a(kVar, analyticsDataCopy$default, analyticsDataCopy$default2, map != null ? p0.o(map) : null, false, 130919);
    }

    public static void O(int[] iArr, int[] iArr2) {
        in.swiggy.android.nux.fragments.b.g0(iArr, iArr2);
        long j2 = 4294967295L;
        long j3 = ((long) iArr[6]) & 4294967295L;
        int i2 = 5;
        int i3 = 12;
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            long j4 = ((long) iArr[i2 + 6]) & j2;
            long j5 = j4 * j4;
            long j6 = j2;
            iArr2[i3 + 11] = ((int) (j5 >>> 33)) | (i4 << 31);
            int i6 = i3 - 2;
            iArr2[i3 + 10] = (int) (j5 >>> 1);
            i4 = (int) j5;
            if (i5 <= 0) {
                long j7 = j3 * j3;
                iArr2[12] = (int) j7;
                long j8 = ((long) iArr[7]) & j6;
                long j9 = ((long) iArr2[14]) & j6;
                long j10 = (j8 * j3) + ((((long) (i4 << 31)) & j6) | (j7 >>> 33));
                int i7 = (int) j10;
                iArr2[13] = (i7 << 1) | (((int) (j7 >>> 32)) & 1);
                long j11 = ((long) iArr[8]) & j6;
                long j12 = ((long) iArr2[15]) & j6;
                long j13 = ((long) iArr2[16]) & j6;
                long j14 = (j11 * j3) + j9 + (j10 >>> 32);
                int i8 = (int) j14;
                iArr2[14] = (i8 << 1) | (i7 >>> 31);
                long jB = j4.b(j11, j8, j14 >>> 32, j12);
                long j15 = j13 + (jB >>> 32);
                long j16 = ((long) iArr[9]) & j6;
                long j17 = (((long) iArr2[17]) & j6) + (j15 >>> 32);
                long j18 = (((long) iArr2[18]) & j6) + (j17 >>> 32);
                long j19 = (j16 * j3) + (jB & j6);
                int i9 = (int) j19;
                iArr2[15] = (i8 >>> 31) | (i9 << 1);
                long jB2 = j4.b(j16, j8, j19 >>> 32, j15 & j6);
                long jB3 = j4.b(j16, j11, jB2 >>> 32, j17 & j6);
                long j20 = j18 + (jB3 >>> 32);
                long j21 = jB3 & j6;
                long j22 = ((long) iArr[10]) & j6;
                long j23 = (((long) iArr2[19]) & j6) + (j20 >>> 32);
                long j24 = j20 & j6;
                long j25 = (((long) iArr2[20]) & j6) + (j23 >>> 32);
                long j26 = j23 & j6;
                long j27 = (j22 * j3) + (jB2 & j6);
                int i10 = (int) j27;
                iArr2[16] = (i10 << 1) | (i9 >>> 31);
                long jB4 = j4.b(j22, j8, j27 >>> 32, j21);
                long jB5 = j4.b(j22, j11, jB4 >>> 32, j24);
                long jB6 = j4.b(j22, j16, jB5 >>> 32, j26);
                long j28 = jB5 & j6;
                long j29 = j25 + (jB6 >>> 32);
                long j30 = jB6 & j6;
                long j31 = ((long) iArr[11]) & j6;
                long j32 = (((long) iArr2[21]) & j6) + (j29 >>> 32);
                long j33 = j29 & j6;
                long j34 = (((long) iArr2[22]) & j6) + (j32 >>> 32);
                long j35 = j32 & j6;
                long j36 = (j31 * j3) + (jB4 & j6);
                int i11 = (int) j36;
                iArr2[17] = (i10 >>> 31) | (i11 << 1);
                int i12 = i11 >>> 31;
                long jB7 = j4.b(j31, j8, j36 >>> 32, j28);
                long jB8 = j4.b(j31, j11, jB7 >>> 32, j30);
                long jB9 = j4.b(j31, j16, jB8 >>> 32, j33);
                long jB10 = j4.b(j31, j22, jB9 >>> 32, j35);
                long j37 = j34 + (jB10 >>> 32);
                int i13 = (int) jB7;
                iArr2[18] = i12 | (i13 << 1);
                int i14 = i13 >>> 31;
                int i15 = (int) jB8;
                iArr2[19] = i14 | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) jB9;
                iArr2[20] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) jB10;
                iArr2[21] = i18 | (i19 << 1);
                int i20 = i19 >>> 31;
                int i21 = (int) j37;
                iArr2[22] = i20 | (i21 << 1);
                iArr2[23] = ((iArr2[23] + ((int) (j37 >>> 32))) << 1) | (i21 >>> 31);
                int iP = in.swiggy.android.nux.fragments.b.p(iArr2, iArr2);
                int iO = in.swiggy.android.nux.fragments.b.o(18, iArr2, 12, iArr2, in.swiggy.android.nux.fragments.b.o(0, iArr2, 6, iArr2, 0) + iP) + iP;
                int[] iArr3 = new int[6];
                in.swiggy.android.nux.fragments.b.B(iArr, iArr, iArr3);
                int[] iArr4 = new int[12];
                in.swiggy.android.nux.fragments.b.g0(iArr3, iArr4);
                in.swiggy.android.orderdetails.utils.b.k(24, in.swiggy.android.orderdetails.utils.b.f0(12, 6, iArr4, iArr2) + iO, 18, iArr2);
                return;
            }
            i3 = i6;
            i2 = i5;
            j2 = j6;
        }
    }

    public static final void P(SwiggyEditText swiggyEditText, boolean z) {
        swiggyEditText.getClass();
        if (!z) {
            swiggyEditText.setVisibility(8);
            swiggyEditText.clearFocus();
            return;
        }
        swiggyEditText.setVisibility(0);
        swiggyEditText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) swiggyEditText.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(swiggyEditText, 2);
        }
    }

    public static final void Q(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void R(String str) {
        throw new IllegalStateException(str);
    }

    public static final void S(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void T(String str) {
        throw new NoSuchElementException(str);
    }

    public static final TextStyle U(Typography typography) {
        typography.getClass();
        switch (com.swiggy.android.dw.renderer.view.ui.extensions.c.f25733a[typography.ordinal()]) {
            case 1:
                return TextStyle.HEADER1;
            case 2:
                return TextStyle.HEADER2;
            case 3:
                return TextStyle.HEADER3;
            case 4:
                return TextStyle.HEADER4;
            case 5:
                return TextStyle.HEADER4_MEDIUM;
            case 6:
                return TextStyle.HEADER5_BLACK;
            case 7:
                return TextStyle.HEADER5;
            case 8:
                return TextStyle.HEADER3_REGULAR;
            case 9:
                return TextStyle.HEADER3_MEDIUM;
            case 10:
                return TextStyle.SUBHEADER1_REGULAR;
            case 11:
                return TextStyle.SUBHEADER1_BOLD;
            case 12:
                return TextStyle.BODY1_REGULAR;
            case 13:
                return TextStyle.BODY1_MEDIUM;
            case 14:
                return TextStyle.BODY1_BOLD;
            case 15:
                return TextStyle.BODY2_REGULAR;
            case 16:
                return TextStyle.BODY2_MEDIUM;
            case 17:
                return TextStyle.BODY2_BOLD;
            case 18:
                return TextStyle.BODY3_REGULAR;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return TextStyle.BODY3_MEDIUM;
            case 20:
                return TextStyle.BODY3_BOLD;
            case 21:
                return TextStyle.ALL_CAPS1;
            case 22:
                return TextStyle.BUTTON1;
            case 23:
                return TextStyle.BUTTON2;
            case 24:
                return TextStyle.BUTTON3;
            case 25:
                return TextStyle.BUTTON3_BLACK;
            case 26:
                return TextStyle.BUTTON4;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return TextStyle.BUTTON4_BOLD;
            case 28:
                return TextStyle.BUTTON5;
            case 29:
                return TextStyle.DISCOUNT_HEADER1;
            case 30:
                return TextStyle.DISCOUNT_HEADER2;
            case 31:
                return TextStyle.DISCOUNT_HEADER3;
            case 32:
                return TextStyle.DISCOUNT_HEADER3_5;
            case 33:
                return TextStyle.DISCOUNT_HEADER4;
            case 34:
                return TextStyle.DISCOUNT_SUBHEADER1;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return TextStyle.DISCOUNT_SUBHEADER2;
            case 36:
                return TextStyle.DISCOUNT_BODY1;
            case 37:
                return TextStyle.TAG_TEXT;
            case 38:
                return TextStyle.CAPTION_TEXT;
            case 39:
                return TextStyle.BODY1_MEDIUM;
            case 40:
                return TextStyle.BODY1_MEDIUM;
            case RequestError.NO_DEV_KEY /* 41 */:
                return TextStyle.BODY1_MEDIUM;
            case 42:
                return TextStyle.BODY1_MEDIUM;
            case 43:
                return TextStyle.BODY1_MEDIUM;
            case 44:
                return TextStyle.BODY1_MEDIUM;
            case 45:
                return TextStyle.BODY1_MEDIUM;
            case 46:
                return TextStyle.BODY1_MEDIUM;
            case 47:
                return TextStyle.BODY1_MEDIUM;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return TextStyle.BODY1_MEDIUM;
            case 49:
                return TextStyle.BODY1_MEDIUM;
            case 50:
                return TextStyle.BODY1_MEDIUM;
            case 51:
                return TextStyle.BODY1_MEDIUM;
            case 52:
                return TextStyle.BODY1_MEDIUM;
            case 53:
                return TextStyle.BODY1_MEDIUM;
            case 54:
                return TextStyle.BODY1_MEDIUM;
            case 55:
                return TextStyle.BODY1_MEDIUM;
            case 56:
                return TextStyle.BODY1_MEDIUM;
            case 57:
                return TextStyle.BODY1_MEDIUM;
            case 58:
                return TextStyle.BODY1_MEDIUM;
            case 59:
                return TextStyle.BODY1_MEDIUM;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return TextStyle.BODY1_MEDIUM;
            case 61:
                return TextStyle.BODY1_MEDIUM;
            case 62:
                return TextStyle.BODY1_MEDIUM;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return TextStyle.BODY1_MEDIUM;
            case 64:
                return TextStyle.BODY1_MEDIUM;
            case 65:
                return TextStyle.BODY1_MEDIUM;
            case 66:
                return TextStyle.BODY1_MEDIUM;
            case 67:
                return TextStyle.BODY1_MEDIUM;
            case 68:
                return TextStyle.BODY1_MEDIUM;
            case 69:
                return TextStyle.BODY1_MEDIUM;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return TextStyle.BODY1_MEDIUM;
            case 71:
                return TextStyle.BODY1_MEDIUM;
            case 72:
                return TextStyle.BODY1_MEDIUM;
            case 73:
                return TextStyle.BODY1_MEDIUM;
            case 74:
                return TextStyle.BODY1_MEDIUM;
            case 75:
                return TextStyle.BODY1_MEDIUM;
            case 76:
                return TextStyle.BODY1_MEDIUM;
            case 77:
                return TextStyle.BODY1_MEDIUM;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final TextStyleV2 V(Typography typography) {
        typography.getClass();
        switch (com.swiggy.android.dw.renderer.view.ui.extensions.c.f25733a[typography.ordinal()]) {
            case 1:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 2:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 3:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 4:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 5:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 6:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 7:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 8:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 9:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 10:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 11:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 12:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 13:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 14:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 15:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 16:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 17:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 18:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 20:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 21:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 22:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 23:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 24:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 25:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 26:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 28:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 29:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 30:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 31:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 32:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 33:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 34:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 36:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 37:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 38:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 39:
                return TextStyleV2.HERO_NEUTRAL_BLACK;
            case 40:
                return TextStyleV2.HERO_NEUTRAL_BOLD;
            case RequestError.NO_DEV_KEY /* 41 */:
                return TextStyleV2.HEADER1_NEUTRAL_BLACK;
            case 42:
                return TextStyleV2.HEADER1_NEUTRAL_BOLD;
            case 43:
                return TextStyleV2.HEADER2_NEUTRAL_BLACK;
            case 44:
                return TextStyleV2.HEADER2_NEUTRAL_BOLD;
            case 45:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            case 46:
                return TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
            case 47:
                return TextStyleV2.SUBHEADING2_NEUTRAL_BOLD;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM;
            case 49:
                return TextStyleV2.SUBHEADING2_NEUTRAL_BLACK;
            case 50:
                return TextStyleV2.BODY1_NEUTRAL_BLACK;
            case 51:
                return TextStyleV2.BODY1_NEUTRAL_BOLD;
            case 52:
                return TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            case 53:
                return TextStyleV2.BODY1_NEUTRAL_REGULAR;
            case 54:
                return TextStyleV2.BODY2_NEUTRAL_BOLD;
            case 55:
                return TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            case 56:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 57:
                return TextStyleV2.BODY2_NEUTRAL_BLACK;
            case 58:
                return TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            case 59:
                return TextStyleV2.BODY3_NEUTRAL_REGULAR;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return TextStyleV2.BODY3_NEUTRAL_BOLD;
            case 61:
                return TextStyleV2.OVERLINE_NEUTRAL_BLACK;
            case 62:
                return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            case 64:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK;
            case 65:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM;
            case 66:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;
            case 67:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD;
            case 68:
                return TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR;
            case 69:
                return TextStyleV2.CAPTION_NEUTRAL_BLACK;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return TextStyleV2.CAPTION_NEUTRAL_BOLD;
            case 71:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            case 72:
                return TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            case 73:
                return TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
            case 74:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
            case 75:
                return TextStyleV2.HEADER_H2_BIGGER;
            case 76:
                return TextStyleV2.HEADER_H3_BIGGER;
            case 77:
                return TextStyleV2.HEADER_H4_BIGGER;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static boolean W(Bundle bundle, Bundle bundle2) {
        if (bundle != null && bundle2 != null) {
            if (bundle.size() != bundle2.size()) {
                return false;
            }
            for (String str : bundle.keySet()) {
                if (!bundle2.containsKey(str)) {
                    return false;
                }
                Object obj = bundle.get(str);
                Object obj2 = bundle2.get(str);
                if (obj == null || obj2 == null) {
                    bundle2 = obj2;
                    bundle = obj;
                } else if (obj instanceof Bundle) {
                    if (!(obj2 instanceof Bundle) || !W((Bundle) obj, (Bundle) obj2)) {
                        return false;
                    }
                } else if (obj.getClass().isArray()) {
                    int length = Array.getLength(obj);
                    if (!obj2.getClass().isArray() || length != Array.getLength(obj2)) {
                        return false;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        if (!com.facebook.appevents.j.t(Array.get(obj, i2), Array.get(obj2, i2))) {
                            return false;
                        }
                    }
                } else if (!obj.equals(obj2)) {
                    return false;
                }
            }
            return true;
        }
        return bundle == null && bundle2 == null;
    }

    public static final void a(List list, androidx.compose.runtime.m mVar, int i2) {
        list.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-867403109);
        int i3 = 2;
        int i4 = (i0Var.i(list) ? 4 : 2) | i2;
        boolean z = false;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).l0();
            int iB = kotlin.math.c.b(16.0f * fL0);
            int iB2 = kotlin.math.c.b(15.0f * fL0);
            d0 d0VarA = g0.a(0, 0, i0Var, 3);
            androidx.compose.ui.q qVarH = n2.h(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(12.0f, true, new c0(z));
            boolean zI = i0Var.i(list) | i0Var.i(context) | i0Var.e(iB) | i0Var.e(iB2);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.composer.feature.remindNudge.d(list, iB, context, iB2);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.lazy.s.a(qVarH, d0VarA, null, hVar, null, null, false, null, (Function1) objU, i0Var, 6, 492);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.n(i2, i3, list);
        }
    }

    public static final void b(ArrayList arrayList, List list, Set set, Set set2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-720826424);
        int i3 = (i2 & 6) == 0 ? (i0Var.i(arrayList) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(set) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(set2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            h1 h1VarW = t.w(arrayList, i0Var);
            h1 h1VarW2 = t.w(list, i0Var);
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                Object obj = ((androidx.navigation3.runtime.g) arrayList.get(i4)).b;
                set.add(obj);
                List listE0 = CollectionsKt.E0(arrayList);
                boolean zG = i0Var.g(h1VarW) | i0Var.i(obj) | i0Var.i(set) | i0Var.i(set2) | i0Var.g(h1VarW2);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    androidx.activity.compose.c cVar = new androidx.activity.compose.c(obj, set, set2, h1VarW, h1VarW2);
                    i0Var.t0(cVar);
                    objU = cVar;
                }
                androidx.compose.runtime.j.d(obj, listE0, (Function1) objU, i0Var);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 1, arrayList, list, set, set2);
        }
    }

    public static final void c(in.swiggy.android.composer.feature.remindNudge.data.a aVar, Function0 function0, Function1 function1, ThemeColorMode themeColorMode, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        HalfCardSectionInfo halfCardSectionInfo;
        HalfCardSectionInfo halfCardSectionInfo2;
        function0.getClass();
        function1.getClass();
        themeColorMode.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(285731951);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.e(themeColorMode.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = 0;
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            int iB = kotlin.math.c.b(((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).l0() * 60.0f);
            String strA = null;
            String strA2 = (aVar == null || (halfCardSectionInfo2 = aVar.f38828a) == null) ? null : halfCardSectionInfo2.getImageId();
            if (strA2 == null) {
                strA2 = "";
            }
            boolean zG = i0Var2.g(strA2);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (aVar != null && (halfCardSectionInfo = aVar.f38828a) != null) {
                    strA = halfCardSectionInfo.getImageId();
                }
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, strA != null ? strA : "", iB, iB, false, true, false, null, false, false, 1920);
                i0Var2.t0(objU);
            }
            String str = (String) objU;
            boolean zE = com.facebook.appevents.c.E(context);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jJ0 = wVar.j0();
            boolean zI = i0Var2.i(aVar) | ((i3 & 112) == 32);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.composer.feature.remindNudge.b(aVar, function0, i4);
                i0Var2.t0(objU2);
            }
            i0Var = i0Var2;
            in.swiggy.android.dls.bottomhalfcards.h.a(null, 0.6f, jJ0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, (Function0) objU2, false, zE, androidx.compose.runtime.internal.g.d(-386338197, new in.swiggy.android.composer.feature.appBlocking.ui.a(aVar, themeColorMode, str, function0, function1), i0Var2), i0Var, 100666416, 81);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 21, aVar, function0, function1, themeColorMode);
        }
    }

    public static final androidx.compose.ui.graphics.x d(Shader shader) {
        return new androidx.compose.ui.graphics.x(shader);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    public static void e(Context context, Bitmap bitmap, int i2) throws Throwable {
        BaseObj baseObj;
        Allocation allocationCreateFromBitmap;
        Allocation allocationCreateTyped;
        RenderScript renderScript = null;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = null;
        try {
            RenderScript renderScriptCreate = RenderScript.create(context);
            try {
                renderScriptCreate.setMessageHandler(new RenderScript.RSMessageHandler());
                allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                try {
                    allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                    try {
                        scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                        scriptIntrinsicBlurCreate.setRadius(i2);
                        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                        allocationCreateTyped.copyTo(bitmap);
                        RenderScript.releaseAllContexts();
                        allocationCreateFromBitmap.destroy();
                        allocationCreateTyped.destroy();
                        scriptIntrinsicBlurCreate.destroy();
                    } catch (Throwable th) {
                        th = th;
                        BaseObj baseObj2 = scriptIntrinsicBlurCreate;
                        renderScript = renderScriptCreate;
                        baseObj = baseObj2;
                        if (renderScript != null) {
                            RenderScript.releaseAllContexts();
                        }
                        if (allocationCreateFromBitmap != null) {
                            allocationCreateFromBitmap.destroy();
                        }
                        if (allocationCreateTyped != null) {
                            allocationCreateTyped.destroy();
                        }
                        if (baseObj != null) {
                            baseObj.destroy();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    allocationCreateTyped = null;
                    renderScript = renderScriptCreate;
                    baseObj = allocationCreateTyped;
                    if (renderScript != null) {
                        RenderScript.releaseAllContexts();
                    }
                    if (allocationCreateFromBitmap != null) {
                        allocationCreateFromBitmap.destroy();
                    }
                    if (allocationCreateTyped != null) {
                        allocationCreateTyped.destroy();
                    }
                    if (baseObj != null) {
                        baseObj.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                allocationCreateFromBitmap = null;
                allocationCreateTyped = null;
            }
        } catch (Throwable th4) {
            th = th4;
            baseObj = null;
            allocationCreateFromBitmap = null;
            allocationCreateTyped = null;
        }
    }

    public static androidx.compose.ui.q f(androidx.compose.ui.q qVar, androidx.compose.ui.semantics.k kVar, Function0 function0, int i2) {
        if ((i2 & 8) != 0) {
            kVar = null;
        }
        qVar.getClass();
        function0.getClass();
        return androidx.compose.foundation.p.i(qVar, null, new o0(), true, null, kVar, function0, 8);
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, Function1 function1) {
        qVar.getClass();
        function1.getClass();
        return androidx.compose.ui.j.a(qVar, t1.a(), new in.swiggy.android.composer.common.t(0, function1));
    }

    public static final Triple h(in.swiggy.android.blpathways.view.s sVar, int i2, BlPathwaysIndicatorView blPathwaysIndicatorView) {
        int tabCount;
        float fK;
        float fE;
        sVar.getClass();
        blPathwaysIndicatorView.getClass();
        View viewJ = sVar.j(i2);
        if (viewJ == null || (tabCount = sVar.getTabCount()) == 0) {
            return null;
        }
        int iN = sVar.n(i2);
        if (tabCount == 2) {
            View viewL = sVar.l(i2);
            if (viewL == null && (viewL = sVar.f(i2)) == null) {
                return null;
            }
            if (iN == 0) {
                fK = E(sVar, blPathwaysIndicatorView, true);
                fE = K(viewL, blPathwaysIndicatorView, true);
            } else {
                fK = K(viewL, blPathwaysIndicatorView, false);
                fE = E(sVar, blPathwaysIndicatorView, false);
            }
            return w(sVar, fK, fE, viewJ, blPathwaysIndicatorView);
        }
        View viewL2 = sVar.l(i2);
        View viewF = sVar.f(i2);
        float fMin = Math.min(E(sVar, blPathwaysIndicatorView, true), m(viewJ, blPathwaysIndicatorView, true));
        float fMax = Math.max(E(sVar, blPathwaysIndicatorView, false), m(viewJ, blPathwaysIndicatorView, false));
        float fK2 = viewL2 != null ? K(viewL2, blPathwaysIndicatorView, true) : m(viewJ, blPathwaysIndicatorView, false);
        float fK3 = viewF != null ? K(viewF, blPathwaysIndicatorView, false) : m(viewJ, blPathwaysIndicatorView, true);
        if (tabCount != 1) {
            if (iN == 0) {
                fMax = fK2;
            } else if (iN == tabCount - 1) {
                fMin = fK3;
            } else {
                fMin = fK3;
                fMax = fK2;
            }
        }
        return w(sVar, fMin, fMax, viewJ, blPathwaysIndicatorView);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (r2 == 1.0d) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap i(Drawable drawable, Bitmap.Config config, coil3.size.f fVar, Scale scale, coil3.size.f fVar2, boolean z) {
        Scale scale2 = scale;
        coil3.size.f fVar3 = fVar2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap.getConfig() == ((config == null || androidx.appcompat.app.d0.y(config)) ? Bitmap.Config.ARGB_8888 : config)) {
                if (!z) {
                    long jI = in.swiggy.android.menu.header.s.i(bitmap.getWidth(), bitmap.getHeight(), fVar, scale2, fVar3);
                    double dJ = in.swiggy.android.menu.header.s.j(bitmap.getWidth(), bitmap.getHeight(), (int) (jI >> 32), (int) (jI & 4294967295L), scale2, fVar2);
                    scale2 = scale2;
                    fVar3 = fVar2;
                }
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iB = coil3.util.l.b(drawableMutate);
        if (iB <= 0) {
            iB = 512;
        }
        int iA = coil3.util.l.a(drawableMutate);
        int i2 = iA > 0 ? iA : 512;
        long jI2 = in.swiggy.android.menu.header.s.i(iB, i2, fVar, scale2, fVar3);
        int i3 = i2;
        double dJ2 = in.swiggy.android.menu.header.s.j(iB, i3, (int) (jI2 >> 32), (int) (jI2 & 4294967295L), scale2, fVar3);
        int iA2 = kotlin.math.c.a(((double) iB) * dJ2);
        int iA3 = kotlin.math.c.a(dJ2 * ((double) i3));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA2, iA3, (config == null || androidx.appcompat.app.d0.y(config)) ? Bitmap.Config.ARGB_8888 : config);
        Rect bounds = drawableMutate.getBounds();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iA2, iA3);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }

    public static in.swiggy.android.rive.n j(Context context, RiveAnimationView riveAnimationView, String str, Function1 function1) {
        context.getClass();
        riveAnimationView.getClass();
        String strI = I(riveAnimationView, str);
        if (v(riveAnimationView, strI)) {
            Object systemService = context.getSystemService("sensor");
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            if ((sensorManager == null ? null : sensorManager.getDefaultSensor(1)) != null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                return new in.swiggy.android.rive.n(applicationContext, riveAnimationView, strI, function1);
            }
        }
        return null;
    }

    public static final androidx.navigation3.runtime.g k(androidx.navigation3.runtime.g gVar, List list, Set set, Set set2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1239021605);
        h1 h1VarW = t.w(list, i0Var);
        Object obj = gVar.b;
        i0Var.g0(-993800456, obj);
        androidx.navigation3.runtime.g gVar2 = new androidx.navigation3.runtime.g(gVar, androidx.compose.runtime.internal.g.d(-1349345695, new androidx.navigation3.runtime.a(set2, obj, set, h1VarW, list, gVar), i0Var));
        i0Var.s(false);
        i0Var.s(false);
        return gVar2;
    }

    public static final void l(kotlinx.io.k kVar, long j2) {
        kVar.getClass();
        kVar.request(j2);
        kVar.c().skip(Math.min(j2, kVar.c().f88432c));
    }

    public static final float m(View view, BlPathwaysIndicatorView blPathwaysIndicatorView, boolean z) {
        int width;
        if (z) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            width = iArr[0];
        } else {
            int[] iArr2 = new int[2];
            view.getLocationInWindow(iArr2);
            width = view.getWidth() + iArr2[0];
        }
        int[] iArr3 = new int[2];
        blPathwaysIndicatorView.getLocationInWindow(iArr3);
        return width - iArr3[0];
    }

    public static final File n(Context context, com.moengage.core.internal.model.t tVar, String str, String str2, String str3) {
        context.getClass();
        str.getClass();
        int i2 = 4;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 3), 7);
            String strQ0 = com.google.android.play.core.appupdate.b.q0(tVar.b.d().f23938d, str);
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(strQ0, i2), 7);
            InputStream inputStreamOpenStream = new URL(strQ0).openStream();
            if (inputStreamOpenStream == null) {
                return null;
            }
            try {
                File fileV = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(context, tVar).V(str2, str3, inputStreamOpenStream);
                inputStreamOpenStream.close();
                return fileV;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(inputStreamOpenStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th3, null, new com.moengage.campaigns.core.internal.utils.a(str, 5), 4);
            return null;
        }
    }

    public static final Bitmap o(com.moengage.core.config.i iVar, String str) {
        iVar.getClass();
        str.getClass();
        int i2 = 1;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 0), 7);
            String strQ0 = com.google.android.play.core.appupdate.b.q0(iVar, str);
            com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(strQ0, i2), 7);
            InputStream inputStreamOpenStream = new URL(strQ0).openStream();
            if (inputStreamOpenStream == null) {
                return null;
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenStream);
                inputStreamOpenStream.close();
                return bitmapDecodeStream;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(inputStreamOpenStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th3, null, new com.moengage.campaigns.core.internal.utils.a(str, 2), 4);
            return null;
        }
    }

    public static int p(IFeatureFlags iFeatureFlags) {
        String name;
        try {
            String value = iFeatureFlags.getValue("full_screen_scrim_config");
            if (value == null) {
                value = "{\"lightScrim\": \"0\", \"darkScrim\": \"0\"}";
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            Integer numD = D(((FullScreenScrimConfig) aVar.b(value, FullScreenScrimConfig.INSTANCE.serializer())).b);
            if (numD != null) {
                return numD.intValue();
            }
            return 0;
        } catch (Exception e2) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return 0;
        }
    }

    public static FloatingVideoFragment q(in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar, BusinessLine businessLine, String str) {
        hVar.getClass();
        businessLine.getClass();
        str.getClass();
        FloatingVideoFragment floatingVideoFragment = new FloatingVideoFragment();
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "video_data", kotlin.jvm.internal.m.t().c(hVar));
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "arg_bl", businessLine.name());
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "arg_screen_name", str);
        floatingVideoFragment.setArguments(bundle);
        return floatingVideoFragment;
    }

    public static int r(IFeatureFlags iFeatureFlags) {
        String name;
        try {
            String value = iFeatureFlags.getValue("full_screen_scrim_config");
            if (value == null) {
                value = "{\"lightScrim\": \"0\", \"darkScrim\": \"0\"}";
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            Integer numD = D(((FullScreenScrimConfig) aVar.b(value, FullScreenScrimConfig.INSTANCE.serializer())).f66044a);
            if (numD != null) {
                return numD.intValue();
            }
            return 0;
        } catch (Exception e2) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return 0;
        }
    }

    public static final long s(kotlinx.io.k kVar) {
        kVar.getClass();
        return kVar.c().f88432c;
    }

    public static String t(String str, String str2) {
        String strD = (str == null || StringsKt.T(str)) ? "" : defpackage.w.D("t=", str, "~");
        return (str2 == null || StringsKt.T(str2)) ? strD : defpackage.w.m(strD, "collid=", str2);
    }

    public static SwiggyDomainsConfig u(IFeatureFlags iFeatureFlags) {
        String name;
        try {
            String value = iFeatureFlags.getValue("full_screen_webview_swiggy_domains");
            if (value == null) {
                value = "{\"domains\": [\"swiggy.com\",\"swig.gy\", \"swiggyops.de\", \"instamart.in\"]}";
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            return (SwiggyDomainsConfig) aVar.b(value, SwiggyDomainsConfig.INSTANCE.serializer());
        } catch (Exception e2) {
            if (f.class.isAnonymousClass()) {
                name = f.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = f.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return new SwiggyDomainsConfig(a0.j("swiggy.com", "swig.gy"));
        }
    }

    public static boolean v(RiveAnimationView riveAnimationView, String str) {
        riveAnimationView.getClass();
        String strI = I(riveAnimationView, str);
        try {
            RiveFileController.play$default(riveAnimationView.getController(), strI, (Loop) null, (Direction) null, true, false, 22, (Object) null);
            List<StateMachineInstance> stateMachines = riveAnimationView.getController().getStateMachines();
            ArrayList<StateMachineInstance> arrayList = new ArrayList();
            for (Object obj : stateMachines) {
                if (Intrinsics.e(((StateMachineInstance) obj).getName(), strI)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            for (StateMachineInstance stateMachineInstance : arrayList) {
                if (stateMachineInstance.getInputNames().contains("tilt_input")) {
                    List<SMIInput> inputs = stateMachineInstance.getInputs();
                    if (!(inputs instanceof Collection) || !inputs.isEmpty()) {
                        for (SMIInput sMIInput : inputs) {
                            if (Intrinsics.e(sMIInput.getName(), "tilt_input") && sMIInput.isNumber() && (sMIInput instanceof SMINumber)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final Triple w(in.swiggy.android.blpathways.view.s sVar, float f2, float f3, View view, BlPathwaysIndicatorView blPathwaysIndicatorView) {
        if (f3 <= f2) {
            return null;
        }
        float f4 = f3 - f2;
        if (sVar.getCenterIndicatorOnTab()) {
            f2 = ((m(view, blPathwaysIndicatorView, false) + m(view, blPathwaysIndicatorView, true)) - f4) / 2.0f;
        }
        return new Triple(Float.valueOf(f2), Float.valueOf(f4), Integer.valueOf(view.getHeight()));
    }

    public static boolean x(IFeatureFlags iFeatureFlags, in.swiggy.android.commoninterfaces.e eVar) {
        iFeatureFlags.getClass();
        eVar.getClass();
        return ((in.swiggy.android.config.c) eVar).c("launch_settings_proto_enabled").equals("true") && Intrinsics.e(iFeatureFlags.getValue("enable_launch_settings_proto_migration"), "true");
    }

    public static final boolean y(String str) {
        str.getClass();
        Long lT0 = StringsKt.t0(str);
        if (lT0 == null) {
            return false;
        }
        long jLongValue = lT0.longValue();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jLongValue * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return calendar.before(calendar2);
    }

    public static final void z(final float f2, final float f3, final View view, final ImageView imageView, final in.swiggy.android.dls.imageloading.g gVar, final in.swiggy.android.dls.imageloading.h hVar, final in.swiggy.dls.common_component_kit.model.l lVar, final String str) {
        imageView.getClass();
        view.getClass();
        lVar.getClass();
        gVar.getClass();
        hVar.getClass();
        str.getClass();
        if (str.length() == 0) {
            imageView.setTag(imageView.getId(), null);
        } else {
            view.post(new Runnable() { // from class: in.swiggy.dls.componentkit.menuitem.dishtagitem.a
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public final void run() {
                    int iB = kotlin.math.c.b(view.getWidth() * f2);
                    int iB2 = kotlin.math.c.b(f3 * iB);
                    String strB = hVar.b(iB2, iB, str);
                    ImageView imageView2 = imageView;
                    imageView2.setTag(imageView2.getId(), strB);
                    gVar.a(strB, imageView2, new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(imageView2, strB, false, 24));
                    ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                    if (layoutParams == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    l lVar2 = lVar;
                    marginLayoutParams.setMargins((int) g.j(lVar2.f79671a, imageView2.getContext()), (int) g.j(lVar2.b, imageView2.getContext()), (int) g.j(lVar2.f79672c, imageView2.getContext()), (int) g.j(lVar2.f79673d, imageView2.getContext()));
                    marginLayoutParams.width = iB;
                    marginLayoutParams.height = iB2;
                    imageView2.setLayoutParams(marginLayoutParams);
                }
            });
        }
    }
}
