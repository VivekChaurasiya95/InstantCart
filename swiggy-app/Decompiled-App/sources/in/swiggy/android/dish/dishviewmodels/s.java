package in.swiggy.android.dish.dishviewmodels;

import android.content.Context;
import android.database.DataSetObserver;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.Layout;
import android.view.LayoutInflater;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.material.y2;
import androidx.compose.material.z2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.dls.componentkit.icon.Icon;
import in.swiggy.koordinates.core.AddressAnnotations;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Spliterator;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f43684a = 5;
    public static boolean b;

    public static TextStyleV2 A(int i2) {
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody1Regular) {
            return TextStyleV2.BODY1_NEUTRAL_REGULAR;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody1Medium) {
            return TextStyleV2.BODY1_NEUTRAL_MEDIUM;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody1Bold) {
            return TextStyleV2.BODY1_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody2Regular) {
            return TextStyleV2.BODY2_NEUTRAL_REGULAR;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody2Medium) {
            return TextStyleV2.BODY2_NEUTRAL_MEDIUM;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody2Bold) {
            return TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody3Regular) {
            return TextStyleV2.BODY3_NEUTRAL_REGULAR;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceBody3Bold) {
            return TextStyleV2.BODY3_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceDiscountSubheader1) {
            return TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceTagText) {
            return TextStyleV2.CAPTION_NEUTRAL_BLACK;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceButton3) {
            return TextStyleV2.BODY1_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceHeader1) {
            return TextStyleV2.HERO_NEUTRAL_BLACK;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceHeader4) {
            return TextStyleV2.HEADER2_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceHeader5) {
            return TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceHeader5Black) {
            return TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceDiscountSubheader2) {
            return TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceButton4Bold) {
            return TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceDiscountSubtext) {
            return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceButton2) {
            return TextStyleV2.BODY1_NEUTRAL_BOLD;
        }
        if (i2 == in.swiggy.android.dls.f.textAppearanceButton5) {
            return TextStyleV2.BODY2_NEUTRAL_BOLD;
        }
        return null;
    }

    public static String B() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String methodName = stackTrace[2].getMethodName();
        String className = stackTrace[2].getClassName();
        int lineNumber = stackTrace[2].getLineNumber();
        return className.substring(className.lastIndexOf(46) + 1) + ComposeSessionReplayConstants.Formats.COLON_SPACE + methodName + "() [" + lineNumber + "] - ";
    }

    public static final boolean C(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART && !qVar.w();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Spliterator$OfInt] */
    public static com.google.common.collect.z D(int i2, int i3, IntFunction intFunction, Comparator comparator) {
        if (comparator != null) {
            com.google.android.gms.dynamite.f.K((i3 & 4) != 0);
        }
        return new com.google.common.collect.z(IntStream.range(0, i2).spliterator(), intFunction, i3, comparator);
    }

    public static com.google.common.collect.z E(int i2, com.google.common.collect.j0 j0Var) {
        return D(i2, 1296, j0Var, null);
    }

    public static boolean F(androidx.camera.camera2.internal.compat.r rVar, String str) throws InitializationException {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) rVar.b(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i2 : iArr) {
                    if (i2 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (CameraAccessExceptionCompat e2) {
            throw new InitializationException(new CameraUnavailableException(e2));
        }
    }

    public static final boolean G(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.k() == DiscoveryType.COLLECTION && qVar.o() == LayoutType.DINEOUT;
    }

    public static final boolean H(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.k() == DiscoveryType.LANDING && qVar.o() == LayoutType.DINEOUT;
    }

    public static final boolean I(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.EVENTS && qVar.k() == DiscoveryType.COLLECTION;
    }

    public static final boolean J(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.EVENTS && qVar.k() == DiscoveryType.LANDING;
    }

    public static final boolean K(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.GIFTING && qVar.k() == DiscoveryType.LANDING;
    }

    public static final boolean L(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.GIFTING;
    }

    public static final boolean M(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART && qVar.j().equals("split_page") && Intrinsics.e(qVar.r("horizontalSplit"), "true");
    }

    public static final boolean N(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART && qVar.j().equals("im_category");
    }

    public static final boolean O(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART && qVar.k() == DiscoveryType.LANDING;
    }

    public static final boolean P(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART && Q(qVar.u());
    }

    public static final boolean Q(String str) {
        return str.equals("category-listing") || str.equals("campaign-collection") || str.equals("instamart/collection-listing-subpage") || str.equals("instamart/wishlist-collection-subpage") || str.equals("instamart/campaign-collection/mxn-subpage") || str.equals("instamart/ep/ymal") || str.equals("instamart/ep/recently-browsed") || str.equals("instamart/item-pass-selection-page") || str.equals("instamart/item-pass-store-page");
    }

    public static final boolean R(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART;
    }

    public static final boolean S(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.j().equals(CollectionType.QUICKS.getValue());
    }

    public static final boolean T(in.swiggy.android.discovery.usecases.q qVar) {
        qVar.getClass();
        return qVar.o() == LayoutType.INSTAMART && qVar.j().equals("split_page");
    }

    public static com.google.common.collect.w U(Spliterator spliterator, Function function) {
        spliterator.getClass();
        return new com.google.common.collect.w(spliterator, function);
    }

    public static final Integer V(String str) {
        String string = StringsKt.u0(str).toString();
        if (!kotlin.text.x.x(string, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
            return null;
        }
        String strX = StringsKt.X(string, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
        int length = strX.length();
        if (length == 6) {
            strX = "FF".concat(strX);
        } else if (length != 8) {
            return null;
        }
        for (int i2 = 0; i2 < strX.length(); i2++) {
            if (kotlin.text.a.a(strX.charAt(i2)) == null) {
                return null;
            }
        }
        Long lS0 = StringsKt.s0(16, strX);
        if (lS0 == null) {
            return null;
        }
        int iLongValue = (int) lS0.longValue();
        Integer numValueOf = Integer.valueOf(iLongValue);
        if ((iLongValue >>> 24) == 255) {
            return numValueOf;
        }
        return null;
    }

    public static Map W() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.perfkit.perfprofiling.a aVar = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
            failure = in.swiggy.android.perfkit.perfprofiling.a.b(1);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = PerformanceLevel.UNKNOWN;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return androidx.compose.ui.unit.a.q("framePerformanceLevel", ((PerformanceLevel) failure).name());
    }

    public static final void X(androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.b bVar, int i2) {
        while (true) {
            int i3 = kVar.v;
            if (i2 > i3 && i2 < kVar.u) {
                return;
            }
            if (i3 == 0 && i2 == 0) {
                return;
            }
            kVar.O();
            if (kVar.y(kVar.v)) {
                bVar.l();
            }
            kVar.j();
        }
    }

    public static final void Y(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, HashMap map) {
        String str;
        if (aVar.j0() != null) {
            String str2 = aVar.j0().originalCartId;
            if (map == null || (str = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) {
                str = "null";
            }
            String str3 = "checkout";
            String str4 = "restaurant";
            aVar2.k(new in.swiggy.android.analytics.attribution.b(str3, str4, aVar.g0(), (String) null, new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str2, null, null, null, "null", str, null, null, null, 14815), 40));
        }
    }

    public static androidx.emoji2.text.flatbuffer.b Z(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            kotlinx.io.a.B("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    androidx.emoji2.text.flatbuffer.b bVar = new androidx.emoji2.text.flatbuffer.b();
                    int iPosition = byteBufferDuplicate.position() + androidx.compose.ui.unit.a.b(byteBufferDuplicate, ByteOrder.LITTLE_ENDIAN);
                    bVar.b = byteBufferDuplicate;
                    bVar.f10567a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f10568c = i7;
                    bVar.f10569d = bVar.b.getShort(i7);
                    return bVar;
                }
            }
        }
        kotlinx.io.a.B("Cannot read metadata.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    public static final void a(String str, Integer num, androidx.compose.runtime.m mVar, int i2) {
        ?? r0;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        Context context;
        androidx.compose.ui.n nVar;
        String str2 = str;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(628608116);
        int i3 = (i0Var2.g(str2) ? 4 : 2) | i2 | (i0Var2.g(num) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (str2 != null) {
                i0Var2.j0(807084984);
                Context context2 = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(76.0f);
                boolean zE = ((i3 & 14) == 4) | i0Var2.e(iS);
                Object objU = i0Var2.U();
                if (zE || objU == androidx.compose.runtime.l.f6605a) {
                    context = context2;
                    nVar = nVar2;
                    objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str2, iS, iS, false, false, false, null, false, false, 1984);
                    i0Var2.t0(objU);
                } else {
                    nVar = nVar2;
                    context = context2;
                }
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = (String) objU;
                iVar.d(true);
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                coil.compose.l.a(iVar.b(), null, n2.o(nVar, 76.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var3, 1572912, 952);
                r0 = 0;
                i0Var3.s(false);
                i0Var = i0Var3;
            } else {
                str2 = str2;
                androidx.compose.runtime.i0 i0Var4 = i0Var2;
                if (num != null) {
                    i0Var4.j0(807848080);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var4, (i3 >> 3) & 14), null, n2.o(nVar2, 76.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, in.swiggy.android.dls.g.red1), 5), i0Var4, 56, 56);
                    z = false;
                } else {
                    z = false;
                    i0Var4.j0(802033038);
                }
                i0Var4.s(z);
                r0 = z;
                i0Var = i0Var4;
            }
        } else {
            str2 = str2;
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            r0 = 0;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.track.v4.ui.orderinfo.widgets.j(i2, r0, num, str2);
        }
    }

    public static double a0(double d2) {
        return new BigDecimal(d2).setScale(2, 4).doubleValue();
    }

    public static final void b(in.swiggy.android.composer.feature.manageAddress.state.a aVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.foundation.shape.f fVarB;
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(711481331);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.v2_address__add_new_address_lable);
            in.swiggy.android.dls.compose.theme.j0 j0Var = (in.swiggy.android.dls.compose.theme.j0) i0Var.k(in.swiggy.android.dls.compose.theme.k0.f44780a);
            ThemeType themeType = (ThemeType) i0Var.k(in.swiggy.android.composer.common.s.f37745a);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.w(n2.e(nVar, 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white), androidx.compose.ui.graphics.i0.b);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            in.swiggy.android.composer.common.g.d(in.swiggy.android.commonsui.ui.f.blackGrape10, 6, 4, i0Var, null);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(n2.w(n2.e(androidx.compose.ui.layout.f0.g(nVar, "button_add_new_address"), 1.0f), null, 3), 16.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.ui.q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
            androidx.compose.foundation.c0 c0VarA = com.facebook.appevents.j.a(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.guavaGreen100), 1.3f);
            if (themeType == ThemeType.TOING) {
                i0Var.j0(-1009770744);
                fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d));
                i0Var.s(false);
            } else {
                i0Var.j0(-1009764793);
                i0Var.s(false);
                fVarB = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarW, c0VarA.f2969a, c0VarA.b, fVarB);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean z = (i3 & 14) == 4;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.cartcrouton.f(aVar, 13);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.i(qVarG, lVar, z2VarA, false, null, null, (Function0) objU2, 28), 16.0f, 10.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            String upperCase = strA.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            in.swiggy.android.commons.utils.c.p(upperCase, null, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.guavaGreen100), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var.k(s5.b)).f5928e, 0L, com.google.android.gms.dynamite.f.o0(15), null, null, 0L, 0, 0L, null, null, 16777213), i0Var), false, i0Var, 0, 0, 196090);
            i0Var = i0Var;
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(aVar, i2, 16);
        }
    }

    public static void b0(ViewPager viewPager, List list) {
        in.swiggy.android.mvvm.viewpager.b bVar = (in.swiggy.android.mvvm.viewpager.b) viewPager.getAdapter();
        if (bVar == null) {
            viewPager.setTag(-201, list);
            return;
        }
        bVar.f58248f = list;
        synchronized (bVar) {
            try {
                DataSetObserver dataSetObserver = bVar.b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.f12244a.notifyChanged();
    }

    public static final void c(final int i2, final Function0 function0, final Function0 function1, final Function0 function2, androidx.compose.ui.q qVar, final in.swiggy.android.dls.addbutton.w wVar, ItemEmphasis itemEmphasis, ThemeType themeType, AddItemButtonV2Variant addItemButtonV2Variant, Integer num, String str, Integer num2, Integer num3, String str2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        Integer num4;
        int i6;
        int i7;
        int i8;
        int i9;
        androidx.compose.runtime.i0 i0Var;
        final androidx.compose.ui.q qVar2;
        final ItemEmphasis itemEmphasis2;
        final ThemeType themeType2;
        final AddItemButtonV2Variant addItemButtonV2Variant2;
        final Integer num5;
        final Integer num6;
        final String str3;
        final Integer num7;
        final String str4;
        AddItemButtonV2Variant addItemButtonV2Variant3;
        String str5;
        ItemEmphasis itemEmphasis3;
        Integer num8;
        String str6;
        Integer num9;
        ThemeType themeType3;
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1045211508);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.e(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.i(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.i(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.g(qVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= (262144 & i3) == 0 ? i0Var2.g(wVar) : i0Var2.i(wVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i5 |= i0Var2.e(itemEmphasis == null ? -1 : itemEmphasis.ordinal()) ? 1048576 : 524288;
        }
        int i11 = i4 & 128;
        if (i11 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i5 |= i0Var2.e(themeType == null ? -1 : themeType.ordinal()) ? 8388608 : 4194304;
        }
        int i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            i5 |= i0Var2.e(addItemButtonV2Variant != null ? addItemButtonV2Variant.ordinal() : -1) ? 67108864 : 33554432;
        }
        int i13 = i4 & 512;
        if (i13 != 0) {
            i5 |= 805306368;
            num4 = num;
        } else {
            num4 = num;
            if ((i3 & 805306368) == 0) {
                i5 |= i0Var2.g(num4) ? 536870912 : 268435456;
            }
        }
        int i14 = i5;
        int i15 = i4 & 1024;
        String str7 = str;
        if (i15 != 0) {
            i6 = 6;
        } else {
            i6 = i0Var2.g(str7) ? 4 : 2;
        }
        int i16 = i4 & Barcode.FORMAT_PDF417;
        if (i16 != 0) {
            i7 = i6 | 48;
        } else {
            i7 = i6 | (i0Var2.g(num2) ? 32 : 16);
        }
        int i17 = i7;
        int i18 = i4 & 4096;
        if (i18 != 0) {
            i8 = i17 | 384;
        } else {
            i8 = i17 | (i0Var2.g(num3) ? 256 : 128);
        }
        int i19 = i4 & 8192;
        if (i19 != 0) {
            i9 = i8 | 3072;
        } else {
            i9 = i8 | (i0Var2.g(str2) ? 2048 : 1024);
        }
        if (i0Var2.Z(i14 & 1, ((i14 & 306783379) == 306783378 && (i9 & 1171) == 1170) ? false : true)) {
            i0Var2.e0();
            if ((i3 & 1) == 0 || i0Var2.F()) {
                ItemEmphasis itemEmphasis4 = i10 != 0 ? ItemEmphasis.LOW : itemEmphasis;
                ThemeType themeType4 = i11 != 0 ? ThemeType.DEFAULT : themeType;
                addItemButtonV2Variant3 = i12 != 0 ? AddItemButtonV2Variant.DEFAULT : addItemButtonV2Variant;
                if (i13 != 0) {
                    num4 = null;
                }
                if (i15 != 0) {
                    str7 = null;
                }
                Integer num10 = i16 != 0 ? null : num2;
                Integer num11 = i18 == 0 ? num3 : null;
                str5 = i19 != 0 ? "" : str2;
                itemEmphasis3 = itemEmphasis4;
                num8 = num10;
                str6 = str7;
                num9 = num11;
                themeType3 = themeType4;
            } else {
                i0Var2.c0();
                itemEmphasis3 = itemEmphasis;
                themeType3 = themeType;
                addItemButtonV2Variant3 = addItemButtonV2Variant;
                str5 = str2;
                num4 = num4;
                str6 = str7;
                num8 = num2;
                num9 = num3;
            }
            i0Var2.t();
            int i20 = i9;
            in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(wVar, function0, function1, function2, "", i2, null, itemEmphasis3, null, addItemButtonV2Variant3, themeType3, str6, num8, num9, num4, null, null, 197440);
            qVar2 = qVar;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar2, "add_item_button");
            androidx.compose.ui.q qVarD = androidx.compose.ui.n.b;
            if (i2 == 0) {
                qVarD = in.swiggy.android.widget.compose.kit.e.d(qVarD, function0, true);
            }
            String str8 = str5;
            in.swiggy.android.dls.compose.addbutton.n.d(gVar, i2, qVarJ.then(qVarD), null, str8, i0Var2, ((i14 << 3) & 112) | 24584 | (458752 & (i20 << 6)), 8);
            i0Var = i0Var2;
            itemEmphasis2 = itemEmphasis3;
            addItemButtonV2Variant2 = addItemButtonV2Variant3;
            themeType2 = themeType3;
            str3 = str6;
            num5 = num8;
            num7 = num9;
            num6 = num4;
            str4 = str8;
        } else {
            i0Var = i0Var2;
            qVar2 = qVar;
            i0Var.c0();
            itemEmphasis2 = itemEmphasis;
            themeType2 = themeType;
            addItemButtonV2Variant2 = addItemButtonV2Variant;
            num5 = num2;
            num6 = num4;
            str3 = str7;
            num7 = num3;
            str4 = str2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    in.swiggy.android.dish.dishviewmodels.s.c(i2, function0, function1, function2, qVar2, wVar, itemEmphasis2, themeType2, addItemButtonV2Variant2, num6, str3, num5, num7, str4, (androidx.compose.runtime.m) obj, iT, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static void c0(ViewPager viewPager, HashMap map) {
        List list = (List) viewPager.getTag(-201);
        in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) viewPager.getTag(-202);
        Context context = viewPager.getContext();
        in.swiggy.android.mvvm.viewpager.b bVar = new in.swiggy.android.mvvm.viewpager.b();
        bVar.f58248f = list;
        bVar.f58245c = map;
        bVar.f58247e = LayoutInflater.from(context);
        if (dVar != null) {
            bVar.f58246d = dVar;
        }
        viewPager.setAdapter(bVar);
    }

    public static final void d(float f2, float f3, int i2, androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1029362026);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.d(f2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.d(f3) ? 32 : 16;
        }
        int i5 = i4 | (i0Var.e(i2) ? 2048 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i5 & 1, (74899 & i5) != 74898)) {
            LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(qVar);
            boolean zE = ((i5 & 14) == 4) | ((i5 & 112) == 32) | i0Var.e(layoutDirection.ordinal()) | ((i5 & 7168) == 2048);
            Object objU = i0Var.U();
            if (zE || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.presearchquery.compose.q(f2, f3, layoutDirection, i2);
                i0Var.t0(objU);
            }
            z0 z0Var = (z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(f2, f3, i2, qVar, fVar, i3);
        }
    }

    public static void d0(FragmentActivity fragmentActivity, in.swiggy.android.feature.cart.callbacks.a aVar, AppType appType) {
        appType.getClass();
        String string = fragmentActivity != null ? fragmentActivity.getString(in.swiggy.android.foodcartcommons.f.clear_cart_title) : null;
        String string2 = fragmentActivity != null ? fragmentActivity.getString(in.swiggy.android.foodcartcommons.f.clear_cart_message, aVar.b()) : null;
        in.swiggy.android.feature.cart.clear.c cVar = new in.swiggy.android.feature.cart.clear.c(string2);
        CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, string2, fragmentActivity != null ? fragmentActivity.getString(in.swiggy.android.foodcartcommons.f.yes_capitalize) : null, fragmentActivity != null ? fragmentActivity.getString(in.swiggy.android.foodcartcommons.f.no_capitalize) : null, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(appType), 768);
        if (fragmentActivity != null) {
            try {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                if (supportFragmentManager != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, supportFragmentManager, "ClearCartPopUp", false);
                    aVar.c(cVar);
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("ClearCartPopUp", e2);
                return;
            }
        }
        customDialogV4N.Q = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(18, aVar, cVar);
    }

    public static final void e(androidx.compose.ui.q qVar, in.swiggy.address.requestAddress.data.b bVar, androidx.compose.runtime.m mVar, int i2) {
        String str = bVar.f28386c;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(388158192);
        int i3 = (i0Var.g(bVar) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int iS = dVar.S(160.0f);
            int iS2 = dVar.S(170.0f);
            boolean zG = i0Var.g(context) | i0Var.g(str) | i0Var.e(iS) | i0Var.e(iS2);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = in.swiggy.android.menupage.fragment.g.g(iS, iS2, context, str);
                i0Var.t0(objU);
            }
            coil.request.k kVar = (coil.request.k) objU;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, k0Var);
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
            coil.compose.j jVarH = coil.compose.b.h(kVar, i0Var, 0);
            String str2 = bVar.f28387d;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.p.a(jVarH, str2, androidx.compose.foundation.layout.k.o(n2.p(nVar, 160.0f, 170.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), androidx.compose.ui.b.b, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 3456, 112);
            com.facebook.internal.x.g(bVar.f28388e, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(nVar, 1.0f), 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            com.facebook.internal.x.g(bVar.f28389f, TextStyleV2.SUBHEADING1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(qVar, bVar, i2, 12);
        }
    }

    public static final Throwable e0(Throwable th) {
        th.getClass();
        Throwable cause = th;
        while (cause instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) cause;
            if (!cause.equals(cancellationException.getCause())) {
                cause = cancellationException.getCause();
            }
        }
        return cause == null ? th : cause;
    }

    public static final void f(final in.swiggy.android.compose.search.result.f0 f0Var, final Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        Object obj;
        f0Var.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1135316854);
        int i3 = (i2 & 6) == 0 ? (i0Var.i(f0Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.foundation.lazy.staggeredgrid.t tVar = f0Var.f36596g;
            String str = f0Var.f36597h;
            if (tVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.c0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i6 = i5;
                            int i7 = i2;
                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                            Function1 function2 = function1;
                            in.swiggy.android.compose.search.result.f0 f0Var2 = f0Var;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.dish.dishviewmodels.s.f(f0Var2, function2, nVar, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                    break;
                                default:
                                    in.swiggy.android.dish.dishviewmodels.s.f(f0Var2, function2, nVar, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            if (tVar.f4233a || (f0Var.f36595f && StringsKt.T(str))) {
                final int i6 = 1;
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.c0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i7 = i6;
                            int i8 = i2;
                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                            Function1 function2 = function1;
                            in.swiggy.android.compose.search.result.f0 f0Var2 = f0Var;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (i7) {
                                case 0:
                                    in.swiggy.android.dish.dishviewmodels.s.f(f0Var2, function2, nVar, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                                default:
                                    in.swiggy.android.dish.dishviewmodels.s.f(f0Var2, function2, nVar, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.g0(-117793228, tVar);
            boolean zG = i0Var.g(tVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                ArrayList<in.swiggy.android.compose.search.result.h0> arrayList = (ArrayList) tVar.b;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                for (in.swiggy.android.compose.search.result.h0 h0Var : arrayList) {
                    arrayList2.add(new in.swiggy.android.search.navigation.tabs.compose.c(h0Var.f36880a, h0Var.b, h0Var.f36881c, h0Var.f36882d));
                }
                objU = org.slf4j.helpers.g.j0(arrayList2);
                i0Var.t0(objU);
            }
            kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) objU;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "search_tab_bar");
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarJ, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1043118094);
            n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar, 8.0f));
            in.swiggy.android.search.navigation.tabs.compose.p pVar = new in.swiggy.android.search.navigation.tabs.compose.p(str, bVar);
            boolean zI = i0Var.i(tVar) | ((i4 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.result.l0(11, function1, tVar);
                i0Var.t0(objU2);
            }
            in.swiggy.android.search.navigation.tabs.compose.o.c(pVar, (Function1) objU2, null, i0Var, 0);
            i0Var.s(true);
            i0Var.s(false);
            obj = nVar;
        } else {
            i0Var.c0();
            obj = qVar;
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            y1VarW3.f6839d = new je(f0Var, function1, obj, i2, 2);
        }
    }

    public static void f0(String str) {
        if (f43684a > 4) {
            LogInstrumentation.v("RootBeer", B().concat(str));
        }
    }

    public static final void g(in.swiggy.android.track.v4.data.trackactions.n nVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        nVar.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1747372352);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(nVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, com.google.android.gms.dynamite.f.b0(i0Var).Q1(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            n1.a(i0Var, androidx.compose.foundation.layout.z2.o(qVarE, com.moengage.core.internal.utils.a.q(i0Var).f3697f));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(nVar2, 16.0f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean z = (i4 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(0, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarK, lVar, null, false, null, null, (Function0) objU2, 28);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, qVarI, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 16);
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k0Var);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarM);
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
            a(nVar.f66780a, nVar.b, i0Var, 384);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar2, 8.0f));
            com.facebook.internal.x.g(nVar.f66781c, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar2, 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            n1.a(i0Var, n2.g(nVar2, 28.0f));
            androidx.compose.ui.q qVarS = n2.s(nVar2, 144.0f);
            long jD1 = com.google.android.gms.dynamite.f.b0(i0Var).d1();
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(qVarS, jD1, androidx.compose.foundation.shape.g.b(12.0f));
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU3;
            boolean z2 = (i4 & 14) == 4;
            Object objU4 = i0Var.U();
            if (z2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.searchresults.shimmer.a(nVar, 23);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13.0f, 1, androidx.compose.foundation.p.i(qVarD5, lVar2, null, false, null, null, (Function0) objU4, 28));
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarM2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function6);
            com.facebook.internal.x.g(nVar.f66782d, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(nVar, function0, i2, 12);
        }
    }

    public static final Throwable h(Throwable th, androidx.compose.runtime.composer.gapbuffer.changelist.l0 l0Var, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.composer.gapbuffer.b bVar) {
        if (l0Var == null) {
            return th;
        }
        in.swiggy.android.instamart_widgets.di.b.g0(th, new androidx.compose.foundation.gestures.h(3, bVar, kVar, l0Var));
        return th;
    }

    public static final in.swiggy.android.mndutils.m i(androidx.compose.runtime.composer.gapbuffer.changelist.l0 l0Var, androidx.compose.runtime.composer.gapbuffer.k kVar) {
        return new in.swiggy.android.mndutils.m(3, l0Var, kVar);
    }

    public static final in.swiggy.android.widget.presearchquery.compose.d j(ArrayList arrayList, int i2, int i3, int i4, int i5, int i6) {
        ArrayList arrayListL = kotlin.collections.a0.l(0);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i7 = 0;
        int iMax = 0;
        int i8 = 0;
        int iA = 0;
        int i9 = 0;
        for (Object obj : arrayList) {
            int i10 = i8 + 1;
            if (i8 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.widget.presearchquery.compose.c cVar = (in.swiggy.android.widget.presearchquery.compose.c) obj;
            int i11 = cVar.f76147a;
            if (iA + i5 + i11 > i2) {
                i9 = i7 + i4;
                iA = 0;
            }
            int i12 = iA + i5;
            int i13 = i11 + i12;
            int i14 = cVar.b + i9;
            if (i14 > ((Number) CollectionsKt.c0(arrayListL)).intValue()) {
                arrayListL.add(Integer.valueOf(i14));
            }
            iMax = Math.max(iMax, i13);
            arrayList2.add(new in.swiggy.android.widget.presearchquery.compose.e(i8, i12, i9));
            iA = androidx.activity.a.a(i5 + i6, cVar.f76147a, i3, iA);
            i8 = i10;
            i7 = i14;
        }
        return new in.swiggy.android.widget.presearchquery.compose.d(arrayList2, arrayListL, i7, iMax);
    }

    public static void k(float f2, float f3, float f4) {
        if (f2 >= f3) {
            com.google.gson.internal.c.t("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else {
            if (f3 < f4) {
                return;
            }
            com.google.gson.internal.c.t("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    public static final Address l(List list, in.swiggy.koordinates.core.a aVar) {
        aVar.getClass();
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.e(((Address) obj2).getId(), aVar.f85041a)) {
                obj = obj2;
                break;
            }
        }
        return (Address) obj;
    }

    public static final in.swiggy.koordinates.core.a m(Address address) {
        AddressAnnotations addressAnnotations;
        address.getClass();
        String id = address.getId();
        if (id == null) {
            return null;
        }
        Long createdAt = address.getCreatedAt();
        long jLongValue = createdAt != null ? createdAt.longValue() : 1L;
        Long updatedAt = address.getUpdatedAt();
        long jLongValue2 = updatedAt != null ? updatedAt.longValue() : jLongValue;
        in.swiggy.koordinates.core.e eVar = new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude());
        Integer sortScore = address.getSortScore();
        Float fValueOf = sortScore != null ? Float.valueOf(sortScore.intValue()) : null;
        int iP = address.p();
        if (iP == 1) {
            addressAnnotations = AddressAnnotations.HOME;
        } else if (iP != 2) {
            addressAnnotations = iP != 4 ? AddressAnnotations.OTHERS : AddressAnnotations.FNF;
        } else {
            addressAnnotations = AddressAnnotations.WORK;
        }
        return new in.swiggy.koordinates.core.a(id, eVar, fValueOf, jLongValue2, jLongValue, addressAnnotations);
    }

    public static final ArrayList n(List list) {
        ArrayList arrayListS = androidx.activity.a.s(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.koordinates.core.a aVarM = m((Address) it.next());
            if (aVarM != null) {
                arrayListS.add(aVarM);
            }
        }
        return arrayListS;
    }

    public static final void o(okio.o oVar, okio.e0 e0Var) throws IOException {
        try {
            IOException iOException = null;
            for (okio.e0 e0Var2 : oVar.list(e0Var)) {
                try {
                    if (oVar.metadata(e0Var2).b) {
                        o(oVar, e0Var2);
                    }
                    oVar.delete(e0Var2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static void p(Serializable serializable) {
        if (f43684a > 0) {
            LogInstrumentation.e("RootBeer", B().concat(String.valueOf(serializable)));
            LogInstrumentation.e("QLog", B().concat(String.valueOf(serializable)));
        }
    }

    public static String q(double d2) {
        return d2 % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? String.format("₹%d", Integer.valueOf((int) d2)) : String.format("₹%.2f", Double.valueOf(d2));
    }

    public static String r(String str) {
        return defpackage.w.k("₹", str);
    }

    public static String s(double d2) {
        return d2 % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? String.format("<sup><small><small>₹</sup></small></small>%d", Integer.valueOf((int) d2)) : String.format("<sup><small><small>₹</sup></small></small>%.2f", Double.valueOf(d2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Integer t(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1134580950:
                if (str.equals("one_black_share_size_16")) {
                    return Integer.valueOf(Icon.DLS_CK_SHARE_ONE_BLCK_16_DP.getResId());
                }
                return null;
            case -552366607:
                if (str.equals("delivery_size_20")) {
                    return Integer.valueOf(Icon.DLS_CK_DELIVERY_EXECUTIVE_20_DP.getResId());
                }
                return null;
            case -175049628:
                if (str.equals("info_one_blck_12")) {
                    return Integer.valueOf(Icon.DLS_CK_INFO_ONE_BLCK_12_DP.getResId());
                }
                return null;
            case -175049624:
                if (str.equals("info_one_blck_16")) {
                    return Integer.valueOf(Icon.DLS_CK_INFO_ONE_BLCK_16_DP.getResId());
                }
                return null;
            case -175049599:
                if (str.equals("info_one_blck_20")) {
                    return Integer.valueOf(Icon.DLS_CK_INFO_ONE_BLCK_20_DP.getResId());
                }
                return null;
            case -175049595:
                if (str.equals("info_one_blck_24")) {
                    return Integer.valueOf(Icon.DLS_CK_INFO_ONE_BLCK_24_DP.getResId());
                }
                return null;
            case 1038444037:
                if (str.equals("support_one_blck_12")) {
                    return Integer.valueOf(Icon.DLS_CK_SUPPORT_ONE_BLCK_12_DP.getResId());
                }
                return null;
            case 1038444041:
                if (str.equals("support_one_blck_16")) {
                    return Integer.valueOf(Icon.DLS_CK_SUPPORT_ONE_BLCK_16_DP.getResId());
                }
                return null;
            case 1038444066:
                if (str.equals("support_one_blck_20")) {
                    return Integer.valueOf(Icon.DLS_CK_SUPPORT_ONE_BLCK_20_DP.getResId());
                }
                return null;
            case 1038444070:
                if (str.equals("support_one_blck_24")) {
                    return Integer.valueOf(Icon.DLS_CK_SUPPORT_ONE_BLCK_24_DP.getResId());
                }
                return null;
            case 2052766887:
                if (str.equals("one_black_edit_size_16")) {
                    return Integer.valueOf(Icon.DLS_CK_EDIT_ONE_BLCK_16_DP.getResId());
                }
                return null;
            default:
                return null;
        }
    }

    public static final InitialSplashPage u(in.swiggy.android.discovery.usecases.q qVar) {
        if (O(qVar)) {
            return InitialSplashPage.Instamart;
        }
        if (H(qVar)) {
            return InitialSplashPage.Dineout;
        }
        if (J(qVar)) {
            return InitialSplashPage.Scenes;
        }
        return K(qVar) ? InitialSplashPage.Gifting : InitialSplashPage.Discovery;
    }

    public static final int v(Layout layout, int i2, boolean z) {
        if (i2 <= 0) {
            return 0;
        }
        if (i2 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i2 || lineEnd == i2) {
            if (lineStart == i2) {
                if (z) {
                    return lineForOffset - 1;
                }
            } else if (!z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static String w(double d2) {
        return d2 % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? String.format("₹%.1f", Double.valueOf(d2)) : String.format("₹%.2f", Double.valueOf(d2));
    }

    public static final Restaurant x(Restaurant restaurant) {
        restaurant.getClass();
        Restaurant restaurant2 = new Restaurant();
        restaurant2.mId = restaurant.mId;
        restaurant2.parentId = restaurant.parentId;
        restaurant2.mName = restaurant.mName;
        restaurant2.isCafe = restaurant.isCafe;
        restaurant2.isSld = restaurant.isSld;
        restaurant2.nudgeBanners = restaurant.nudgeBanners;
        restaurant2.mImagePath = restaurant.mImagePath;
        restaurant2.enableBulkEditQuantity = restaurant.enableBulkEditQuantity;
        restaurant2.occasionDate = restaurant.occasionDate;
        restaurant2.pocketHeroMenuPopup = restaurant.pocketHeroMenuPopup;
        restaurant2.mAggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        restaurant2.requestContexts = restaurant.requestContexts;
        restaurant2.dishStyle = restaurant.dishStyle;
        return restaurant2;
    }

    public static String y(double d2) {
        return q(a0(d2));
    }

    public static String z(double d2) {
        return s(a0(d2));
    }
}
