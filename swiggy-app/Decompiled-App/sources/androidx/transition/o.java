package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.compat.quirk.AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.CameraNoResponseWhenEnablingFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashTooSlowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFlashNotFireQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWashedOutImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureWithFlashUnderexposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegCaptureDownsizingQuirk;
import androidx.camera.camera2.internal.compat.quirk.JpegHalCorruptImageQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewDelayWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewStretchWhenVideoCaptureIsBoundQuirk;
import androidx.camera.camera2.internal.compat.quirk.TemporalNoiseQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.camera2.internal.compat.quirk.YuvImageOnePixelShiftQuirk;
import androidx.camera.core.impl.f1;
import androidx.compose.animation.b1;
import androidx.compose.animation.c0;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.d1;
import androidx.compose.animation.e1;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.animation.g1;
import androidx.compose.animation.t0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.pager.a0;
import androidx.compose.material.b2;
import androidx.compose.material.k1;
import androidx.compose.material.v1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.recyclerview.widget.RecyclerView;
import coil.memory.MemoryCache$Key;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.nimbusds.jose.util.IntegerOverflowException;
import defpackage.w;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements q {
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f12124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f12125d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12126a;

    public static final boolean A(String str) {
        String string;
        if (str != null && (string = StringsKt.u0(str).toString()) != null) {
            if (!(string.length() == 0)) {
                return true;
            }
        }
        return false;
    }

    public static final void B(AppCompatImageView appCompatImageView, String str, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar) {
        appCompatImageView.getClass();
        if (str == null || hVar == null || gVar == null || !com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str)))) {
            return;
        }
        gVar.a(hVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, str), appCompatImageView, new in.swiggy.android.commonapp.navigator.e(21));
    }

    public static void C(in.swiggy.android.analytics.interfaces.a aVar, Bundle bundle) {
        String string = bundle.getString("orderId", "");
        String string2 = bundle.getString("notificationSubType");
        if (string2 == null) {
            string2 = "-";
        }
        aVar.d(aVar.f(9999, "notification", "restaurant_rating_note", string, string2));
    }

    public static final boolean D(in.swiggy.android.lottieloader.e eVar, String str) {
        String str2;
        str.getClass();
        List list = eVar.f55604a;
        in.swiggy.android.lottieloader.h hVar = null;
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (Intrinsics.e(((in.swiggy.android.lottieloader.h) obj2).f55607a, str)) {
                    obj = obj2;
                    break;
                }
            }
            hVar = (in.swiggy.android.lottieloader.h) obj;
        }
        return (hVar == null || (str2 = hVar.b) == null || StringsKt.T(str2) || !hVar.f55610e) ? false : true;
    }

    public static f.b E(byte[] bArr) {
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(bArr);
        if (aVar.f15603c >= 32) {
            aVar.A(0);
            if (aVar.d() == aVar.a() + 4 && aVar.d() == 1886614376) {
                int iD = com.google.android.exoplayer2.decoder.a.d(aVar.d());
                if (iD > 1) {
                    a1.s(37, iD, "Unsupported pssh version: ", "PsshAtomUtil");
                    return null;
                }
                UUID uuid = new UUID(aVar.k(), aVar.k());
                if (iD == 1) {
                    aVar.B(aVar.t() * 16);
                }
                int iT = aVar.t();
                if (iT == aVar.a()) {
                    aVar.c(0, new byte[iT], iT);
                    f.b bVar = new f.b();
                    bVar.f27420a = uuid;
                    return bVar;
                }
            }
        }
        return null;
    }

    public static final String F(kotlinx.io.k kVar) {
        kVar.getClass();
        kVar.request(Long.MAX_VALUE);
        return m(kVar.c(), kVar.c().f88432c);
    }

    public static final AnalyticsData G(AnalyticsData analyticsData, ListingCardEntity listingCardEntity, String str, HashMap map) {
        String requestId;
        RequestContextMetadata contextMetadata;
        Map<String, String> metaData;
        String str2;
        listingCardEntity.getClass();
        str.getClass();
        AnalyticsData analyticsData2 = analyticsData == null ? new AnalyticsData(str, null, null, null, null, null, null, null, 254, null) : analyticsData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData2.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        Map<String, String> extraData2 = analyticsData2.getExtraData();
        String widgetId = "null";
        if (extraData2 == null || (requestId = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) {
            GridEntity gridEntity = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
            requestId = (gridEntity == null || (contextMetadata = gridEntity.getContextMetadata()) == null) ? "null" : contextMetadata.getRequestId();
        }
        Map<String, String> extraData3 = analyticsData2.getExtraData();
        if (extraData3 == null || (str2 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) {
            GridEntity gridEntity2 = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
            if (gridEntity2 != null) {
                widgetId = gridEntity2.getWidgetId();
            }
        } else {
            widgetId = str2;
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, widgetId);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        RequestContextMetadata contextMetadata2 = listingCardEntity.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            linkedHashMap.putAll(metaData);
        }
        return AnalyticsData.copy$default(analyticsData2, null, null, null, null, null, null, null, linkedHashMap, 127, null);
    }

    public static int H(byte[] bArr) throws IntegerOverflowException {
        if (bArr == null) {
            return 0;
        }
        long length = ((long) bArr.length) * 8;
        int i2 = (int) length;
        if (i2 == length) {
            return i2;
        }
        throw new IntegerOverflowException("Integer overflow");
    }

    public static final androidx.compose.ui.q I(androidx.compose.ui.q qVar, float f2) {
        return (f2 == 1.0f && f2 == 1.0f) ? qVar : androidx.compose.ui.graphics.i0.j(qVar, f2, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524284);
    }

    public static final void J(RecyclerView recyclerView, Float f2, Float f3) {
        recyclerView.getClass();
        if (f2 != null) {
            recyclerView.h(new in.swiggy.android.imCart.crouton.m((int) f2.floatValue(), false));
        } else if (f3 != null) {
            recyclerView.h(new in.swiggy.android.imCart.crouton.m((int) f3.floatValue(), true));
        }
    }

    public static final in.swiggy.dls.im.componentkit.models.j K(in.swiggy.dls.im.componentkit.models.j jVar, in.swiggy.dls.common_component_kit.model.l lVar) {
        lVar.getClass();
        List<Object> list = jVar.f84229a;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
        for (Object objA : list) {
            if (objA instanceof in.swiggy.dls.im.componentkit.models.h) {
                objA = in.swiggy.dls.im.componentkit.models.h.a((in.swiggy.dls.im.componentkit.models.h) objA, null, lVar, null, 27);
            } else if (objA instanceof in.swiggy.dls.im.componentkit.models.f) {
                objA = in.swiggy.dls.im.componentkit.models.f.a((in.swiggy.dls.im.componentkit.models.f) objA, null, lVar, null, 29);
            } else if (!(objA instanceof in.swiggy.dls.im.componentkit.models.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            arrayList.add(objA);
        }
        return in.swiggy.dls.im.componentkit.models.j.a(jVar, arrayList, null);
    }

    public static Parcelable L(Bundle bundle, String str) {
        ClassLoader classLoader = o.class.getClassLoader();
        com.google.android.gms.common.internal.c0.i(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static void M(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable parcelableL = L(bundle, "MapOptions");
        if (parcelableL != null) {
            N(bundle2, "MapOptions", parcelableL);
        }
        Parcelable parcelableL2 = L(bundle, "StreetViewPanoramaOptions");
        if (parcelableL2 != null) {
            N(bundle2, "StreetViewPanoramaOptions", parcelableL2);
        }
        Parcelable parcelableL3 = L(bundle, "camera");
        if (parcelableL3 != null) {
            N(bundle2, "camera", parcelableL3);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static void N(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = o.class.getClassLoader();
        com.google.android.gms.common.internal.c0.i(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean] */
    public static final void c(in.swiggy.dls.componentkit.orderitemcard.models.e eVar, float f2, androidx.compose.ui.q qVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        Haptic haptic2;
        View view;
        boolean z;
        int i3;
        boolean z2;
        in.swiggy.dls.componentkit.orderitemcard.models.e eVar2 = eVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2112768006);
        int i4 = i2 | (i0Var.g(eVar2) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | 3456;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            Haptic haptic3 = Haptic.Weak;
            View view2 = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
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
            String str = eVar2.f81374a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7);
            int i5 = i4 & 14;
            boolean z3 = i5 == 4;
            Object objU = i0Var.U();
            int i6 = 3;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z3 || objU == w0Var) {
                objU = new in.swiggy.dls.componentkit.orderitemcard.ui.c(eVar2, i6);
                i0Var.t0(objU);
            }
            w0 w0Var2 = w0Var;
            boolean z4 = false;
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) objU), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            i0Var = i0Var;
            boolean z5 = true;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(z4)), androidx.compose.ui.b.f6888k, i0Var, 54);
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
            i0Var.j0(1255206703);
            IntRange intRangeK = kotlin.ranges.r.k(0, 5);
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(intRangeK, 10));
            Iterator it = intRangeK.iterator();
            int i7 = 0;
            ?? r2 = z4;
            while (((kotlin.ranges.j) it).f87490c) {
                ((kotlin.collections.k0) it).nextInt();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                Object objU2 = i0Var.U();
                w0 w0Var3 = w0Var2;
                if (objU2 == w0Var3) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_rating_star_bordered, i0Var, r2);
                String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.star, new Object[]{eVar2.f81374a, Integer.valueOf(i8)}, i0Var);
                long j2 = ((Boolean) h1VarB.getValue()).booleanValue() ? in.swiggy.dls.componentkit.orderitemcard.ui.a.f81402d : androidx.compose.ui.graphics.a0.f7015k;
                androidx.compose.ui.q qVarO2 = n2.o(nVar, f2);
                boolean zI = (i5 == 4) | i0Var.i(view2) | i0Var.e(i7);
                Object objU3 = i0Var.U();
                if (zI || objU3 == w0Var3) {
                    view = view2;
                    z = false;
                    i3 = i5;
                    z2 = true;
                    com.moengage.richnotification.internal.b bVar = new com.moengage.richnotification.internal.b(eVar2, view, haptic3, i7, 11);
                    i0Var.t0(bVar);
                    objU3 = bVar;
                } else {
                    i3 = i5;
                    view = view2;
                    z2 = true;
                    z = false;
                }
                ArrayList arrayList2 = arrayList;
                k1.b(cVarA0, strZ, androidx.compose.foundation.p.i(qVarO2, lVar, null, false, null, null, (Function0) objU3, 28), j2, i0Var, 8, 0);
                arrayList2.add(Unit.f87273a);
                view2 = view;
                r2 = z;
                z5 = z2;
                arrayList = arrayList2;
                i7 = i8;
                i5 = i3;
                w0Var2 = w0Var3;
                eVar2 = eVar;
            }
            boolean z6 = z5;
            a1.x(i0Var, r2, z6, z6);
            haptic2 = haptic3;
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.g(eVar, f2, qVar2, haptic2, i2, 4);
        }
    }

    public static final void d(final in.swiggy.android.widget.cart.crouton.compose.a aVar, in.swiggy.android.widget.cart.crouton.compose.kit.f fVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.dls.imageloading.h hVar;
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(818171306);
        int i4 = i2 | (i0Var.i(aVar) ? 4 : 2) | (i0Var.g(fVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            float f2 = in.swiggy.android.widget.cart.crouton.compose.d.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar, 53.0f);
            int i6 = i4 & 14;
            boolean z = i6 == 4 || i0Var.i(aVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new Function1() { // from class: in.swiggy.android.widget.cart.crouton.compose.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i7 = i5;
                        a aVar2 = aVar;
                        androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                        w0Var2.getClass();
                        switch (i7) {
                            case 0:
                                w0Var2.b(((Number) aVar2.f69115a.d()).floatValue());
                                androidx.compose.animation.core.b bVar = aVar2.f69116c;
                                w0Var2.o(((Number) bVar.d()).floatValue());
                                w0Var2.t(((Number) bVar.d()).floatValue());
                                w0Var2.G(((Number) aVar2.f69117d.d()).floatValue() + ((Number) aVar2.b.d()).floatValue());
                                break;
                            default:
                                w0Var2.o(((Number) aVar2.f69118e.d()).floatValue());
                                w0Var2.t(((Number) aVar2.f69118e.d()).floatValue());
                                w0Var2.G(((Number) aVar2.f69119f.d()).floatValue());
                                w0Var2.m(((Number) aVar2.f69120g.d()).floatValue());
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_basket_back, i0Var, 0), null, qVarH, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            androidx.compose.ui.q qVarO2 = n2.o(nVar, 28.0f);
            boolean z2 = i6 == 4 || i0Var.i(aVar);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                final int i7 = 1;
                objU2 = new Function1() { // from class: in.swiggy.android.widget.cart.crouton.compose.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i8 = i7;
                        a aVar2 = aVar;
                        androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                        w0Var2.getClass();
                        switch (i8) {
                            case 0:
                                w0Var2.b(((Number) aVar2.f69115a.d()).floatValue());
                                androidx.compose.animation.core.b bVar = aVar2.f69116c;
                                w0Var2.o(((Number) bVar.d()).floatValue());
                                w0Var2.t(((Number) bVar.d()).floatValue());
                                w0Var2.G(((Number) aVar2.f69117d.d()).floatValue() + ((Number) aVar2.b.d()).floatValue());
                                break;
                            default:
                                w0Var2.o(((Number) aVar2.f69118e.d()).floatValue());
                                w0Var2.t(((Number) aVar2.f69118e.d()).floatValue());
                                w0Var2.G(((Number) aVar2.f69119f.d()).floatValue());
                                w0Var2.m(((Number) aVar2.f69120g.d()).floatValue());
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU2), androidx.compose.foundation.shape.g.b(in.swiggy.android.widget.cart.crouton.compose.d.f69129c));
            if (fVar instanceof in.swiggy.android.widget.cart.crouton.compose.kit.f) {
                i0Var.j0(-645384580);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(28.0f);
                in.swiggy.android.dls.imageloading.a aVar2 = fVar.b;
                coil.compose.l.a((aVar2 == null || (hVar = aVar2.f45171a) == null) ? null : hVar.b(iS, iS, fVar.f69178a), null, qVarA, null, null, null, null, i0Var, 48, 1016);
                i3 = 0;
                i0Var.s(false);
            } else {
                i3 = 0;
                if (fVar != null) {
                    throw defpackage.w.y(-575016458, i0Var, false);
                }
                i0Var.j0(-574991544);
                i0Var.s(false);
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_basket_front, i0Var, i3), null, qVarH, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.c(i2, 0, qVar, aVar, fVar);
        }
    }

    public static final void e(final in.swiggy.address.formV2.data.j jVar, String str, Function0 function0, final Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1456033255);
        int i3 = i2 | (i0Var.i(jVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var.U();
            int i5 = 3;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new v1(i5, function0);
                i0Var.t0(objU);
            }
            coil3.svg.internal.a.a(false, (Function0) objU, i0Var, 0, 1);
            final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            final g1 g1Var = (g1) i0Var.k(in.swiggy.address.formV2.ui.f0.f28251a);
            final androidx.compose.animation.p pVar = (androidx.compose.animation.p) i0Var.k(in.swiggy.address.formV2.ui.f0.b);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jD1 = wVar.d1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, jD1, u0Var);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            int i6 = jVar.f27849c;
            boolean zI = i0Var.i(jVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new com.moengage.richnotification.internal.builder.e(jVar, 20);
                i0Var.t0(objU2);
            }
            final androidx.compose.foundation.pager.c cVarB = androidx.compose.foundation.pager.k0.b(i6, (Function0) objU2, i0Var, 0, 2);
            androidx.compose.foundation.pager.g.a(cVarB, k0Var, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(266811680, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.formV2.ui.buildingPhoto.r
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    androidx.compose.ui.q qVarF;
                    Object obj5;
                    g1 g1Var2;
                    androidx.compose.animation.p pVar2;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    ((Integer) obj4).getClass();
                    ((a0) obj).getClass();
                    in.swiggy.address.formV2.data.j jVar2 = jVar;
                    in.swiggy.address.formV2.statemanagers.buildingPhoto.j jVar3 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.j) jVar2.f27848a.get(iIntValue);
                    String strK = (String) CollectionsKt.W(iIntValue, jVar2.b);
                    if (strK == null) {
                        jVar3.getClass();
                        if (jVar3 instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.h) {
                            strK = "addr_img_" + ((in.swiggy.address.formV2.statemanagers.buildingPhoto.h) jVar3).f27954a;
                        } else {
                            if (!(jVar3 instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.i)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            strK = w.k("addr_img_", ((in.swiggy.address.formV2.statemanagers.buildingPhoto.i) jVar3).f27955a);
                        }
                    }
                    int iIntValue2 = ((Number) cVarB.t.getValue()).intValue();
                    w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    if (iIntValue != iIntValue2 || (g1Var2 = g1Var) == null || (pVar2 = pVar) == null) {
                        i0 i0Var2 = (i0) mVar2;
                        i0Var2.j0(-1291972536);
                        i0Var2.s(false);
                        qVarF = androidx.compose.ui.n.b;
                    } else {
                        i0 i0Var3 = (i0) mVar2;
                        i0Var3.j0(-1397012296);
                        e1 e1VarD = g1.d(strK, i0Var3);
                        f0 f0VarE = c0.e(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2);
                        g0 g0VarF = c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2);
                        Object objU3 = i0Var3.U();
                        if (objU3 == w0Var2) {
                            objU3 = new t0(2);
                            i0Var3.t0(objU3);
                        }
                        d1.f2703a.getClass();
                        qVarF = g1.f(g1Var2, e1VarD, pVar2, f0VarE, g0VarF, (t0) objU3, b1.f2377c);
                        i0Var3.s(false);
                    }
                    i0 i0Var4 = (i0) mVar2;
                    boolean zG = i0Var4.g(strK);
                    Object objU4 = i0Var4.U();
                    if (zG || objU4 == w0Var2) {
                        if (jVar3 instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.h) {
                            obj5 = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.h) jVar3).f27954a;
                        } else {
                            if (!(jVar3 instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.i)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            obj5 = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.i) jVar3).f27955a;
                        }
                        coil.request.i iVar = new coil.request.i(context);
                        iVar.f13340c = obj5;
                        iVar.s = new MemoryCache$Key(strK);
                        iVar.f(strK);
                        objU4 = iVar.b();
                        i0Var4.t0(objU4);
                    }
                    coil.request.k kVar = (coil.request.k) objU4;
                    String strI = androidx.camera.camera2.internal.l.i(iIntValue + 1, "Building photo ");
                    androidx.compose.ui.q qVarThen = n2.f3607c.then(qVarF);
                    Function0 function8 = function1;
                    boolean zG2 = i0Var4.g(function8);
                    Object objU5 = i0Var4.U();
                    if (zG2 || objU5 == w0Var2) {
                        objU5 = new b2(2, function8);
                        i0Var4.t0(objU5);
                    }
                    coil.compose.l.a(kVar, strI, androidx.compose.ui.layout.i0.h(qVarThen, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Function1) objU5, 7), null, null, androidx.compose.ui.layout.o.b, null, i0Var4, 1572864, 952);
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 48, 16380);
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = wVar2.a(nVar, gVar);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.z2.m(n2.e(androidx.compose.foundation.p.d(qVarA, wVar3.X0(), u0Var), 1.0f)), 16.0f, 16.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            boolean zI2 = (i4 == 256) | i0Var.i(view);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new in.swiggy.address.formV2.ui.buildingPhoto.f(5, view, function0);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarV = in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU3);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Back", qVarV, IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var, 3120, 16);
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, ((i3 >> 3) & 14) | 432, 0, 8184);
            i0Var.s(true);
            int iD = cVarB.f4370d.d() + 1;
            int size = jVar.f27848a.size();
            androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.z2.k(wVar2.a(nVar, androidx.compose.ui.b.f6885h)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7), androidx.compose.ui.graphics.a0.c(0.7f, androidx.compose.ui.graphics.a0.b, 14), androidx.compose.foundation.shape.g.a(50));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarL2 = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(qVarD4, 1.0f, wVar4.d(), androidx.compose.foundation.shape.g.a(50)), 14.0f, 6.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarL2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function7);
            com.facebook.internal.x.g(iD + RemoteSettings.FORWARD_SLASH_STRING + size, TextStyleV2.BODY1_NEUTRAL_BOLD, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 3, jVar, str, function0, function1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(final in.swiggy.android.widget.stacked.widget.compose.kit.a aVar, androidx.compose.runtime.m mVar, final int i2) {
        Function2 function2;
        y1 y1VarW;
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-781071367);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        final int i4 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h("im-stacked-item-shimmer", i0Var, 0), -1.0f, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, new androidx.compose.animation.core.s(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f), 2), RepeatMode.Restart), "im-stacked-item-shimmer-progress", i0Var, 29064, 0);
            int i5 = aVar.f78420a;
            if (i5 > 0) {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(f2.g(n2.e(nVar, 1.0f), f2.f(i0Var), false), new c2(aVar.f78422d, aVar.f78423e, aVar.f78424f, aVar.f78425g));
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(aVar.b, true, new androidx.appcompat.app.c0(z)), androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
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
                i0Var.j0(1906201975);
                int i6 = 0;
                for (int i7 = 4; i6 < i7; i7 = 4) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(aVar.f78421c, true, new androidx.appcompat.app.c0((boolean) (objArr2 == true ? 1 : 0))), androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(1437695708);
                    for (int i8 = 0; i8 < i5; i8++) {
                        int i9 = in.swiggy.android.widget.stacked.widget.compose.c.f78343a[aVar.f78426h.ordinal()];
                        if (i9 == 1) {
                            i0Var.j0(-21912918);
                            g(((Number) h0VarB.getValue()).floatValue(), i0Var, 0);
                            i0Var.s(false);
                        } else {
                            if (i9 != 2) {
                                throw defpackage.w.y(-21916809, i0Var, false);
                            }
                            i0Var.j0(-21908213);
                            k(i0Var, 0);
                            i0Var.s(false);
                        }
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    i6++;
                }
                i0Var.s(false);
                i0Var.s(true);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final Object[] objArr3 = objArr == true ? 1 : 0;
                function2 = new Function2(aVar, i2, objArr3) { // from class: in.swiggy.android.widget.stacked.widget.compose.a

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f78338a;
                    public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.a b;

                    {
                        this.f78338a = objArr3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i10 = this.f78338a;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i10) {
                            case 0:
                                androidx.transition.o.f(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                androidx.transition.o.f(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(aVar, i2, i4) { // from class: in.swiggy.android.widget.stacked.widget.compose.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f78338a;
                public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.a b;

                {
                    this.f78338a = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i10 = this.f78338a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i10) {
                        case 0:
                            androidx.transition.o.f(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            androidx.transition.o.f(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void g(float f2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1429075216);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jS = wVar.S();
            androidx.compose.ui.q qVarP = n2.p(androidx.compose.ui.n.b, 101.0f, 270.0f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(7);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarP, (Function1) objU);
            boolean z = (i3 & 14) == 4;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new com.swiggy.android.dw.renderer.compose.view.u(f2, 16);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarC = androidx.compose.ui.draw.h.c(qVarH, (Function1) objU2);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            j(101.0f, 119.0f, 4.0f, 438, jS, i0Var);
            j(96.0f, 17.0f, 8.0f, 438, jS, i0Var);
            j(80.0f, 17.0f, 8.0f, 438, jS, i0Var);
            j(45.0f, 17.0f, 12.0f, 438, jS, i0Var);
            j(80.0f, 17.0f, 8.0f, 438, jS, i0Var);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.p(f2, i2, 5);
        }
    }

    public static final void h(in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1721056301);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.a0.f7014j, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, false, com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)), androidx.compose.runtime.internal.g.d(-1966986455, new in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a(i4, aVar, function0), i0Var), i0Var, 100663680, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(aVar, function0, i2, 7);
        }
    }

    public static final void i(in.swiggy.android.discovery.offer.halfcard.d dVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1408819603);
        int i3 = i2 | (i0Var.i(dVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            boolean zE = com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar.j0(), 40.0f, false, function1, false, zE, androidx.compose.runtime.internal.g.d(-24541847, new in.swiggy.address.v5.ui.common.b(3, dVar, function0, (h1) objU), i0Var), i0Var, ((i3 << 9) & 458752) | 100666368, 83);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(dVar, function0, function1, i2, 15);
        }
    }

    public static final void j(final float f2, final float f3, final float f4, final int i2, final long j2, androidx.compose.runtime.m mVar) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-921076665);
        if ((i2 & 3072) == 0) {
            i3 = (i0Var.f(j2) ? Barcode.FORMAT_PDF417 : 1024) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.p(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), f2, f3), androidx.compose.foundation.shape.g.b(12.0f)), j2, androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.stacked.widget.compose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    androidx.transition.o.j(f2, f3, f4, iT, j2, (androidx.compose.runtime.m) obj);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void k(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1645175368);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            long j2 = androidx.compose.ui.graphics.a0.f7009e;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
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
            j(100.0f, 120.0f, 4.0f, 3510, j2, i0Var);
            j(58.0f, 12.0f, 8.0f, 3510, j2, i0Var);
            j(100.0f, 12.0f, 8.0f, 3510, j2, i0Var);
            j(100.0f, 12.0f, 8.0f, 3510, j2, i0Var);
            j(58.0f, 12.0f, 8.0f, 3510, j2, i0Var);
            j(30.0f, 12.0f, 20.0f, 3510, j2, i0Var);
            j(58.0f, 12.0f, 8.0f, 3510, j2, i0Var);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 23);
        }
    }

    public static byte[] l(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length = androidx.compose.ui.unit.a.a(uuidArr.length, 16, 4, length);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static final String m(kotlinx.io.b bVar, long j2) {
        if (j2 == 0) {
            return "";
        }
        kotlinx.io.i iVar = bVar.f88431a;
        if (iVar == null) {
            defpackage.e.f("Unreacheable");
            return null;
        }
        if (iVar.b() < j2) {
            byte[] bArrC = kotlinx.io.l.c(bVar, (int) j2);
            return h.w(0, bArrC, bArrC.length);
        }
        byte[] bArr = iVar.f88446a;
        int i2 = iVar.b;
        String strW = h.w(i2, bArr, Math.min(iVar.f88447c, ((int) j2) + i2));
        bVar.skip(j2);
        return strW;
    }

    public static byte[] n(byte[]... bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (byte[] bArr2 : bArr) {
                if (bArr2 != null) {
                    byteArrayOutputStream.write(bArr2);
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            kotlinx.io.a.l(e2.getMessage(), e2);
            return null;
        }
    }

    public static float[] o(int i2, float[] fArr) {
        if (i2 < 0) {
            kotlinx.io.a.w();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6 A[SYNTHETIC] */
    public static androidx.core.graphics.e[] p(String str) {
        int i2;
        String strTrim;
        float[] fArrO;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i4, i5).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i3) != 'z' || strTrim.charAt(i3) == 'Z') {
                                fArrO = new float[i3];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i6 = i3;
                                    int i7 = 1;
                                    while (i7 < length) {
                                        int i8 = i3;
                                        int i9 = i8;
                                        int i10 = i9;
                                        int i11 = i10;
                                        for (int i12 = i7; i12 < strTrim.length(); i12++) {
                                            char cCharAt2 = strTrim.charAt(i12);
                                            if (cCharAt2 == ' ') {
                                                i8 = 0;
                                                i10 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i8 = 0;
                                                        i10 = 1;
                                                        break;
                                                    case '-':
                                                        if (i12 == i7 || i8 != 0) {
                                                            i8 = 0;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 != 0) {
                                                if (i7 < i12) {
                                                    fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                                    i6++;
                                                }
                                                if (i11 != 0) {
                                                    i7 = i12;
                                                } else {
                                                    i7 = i12 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        if (i7 < i12) {
                                            fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                            i6++;
                                        }
                                        if (i11 != 0) {
                                            i7 = i12;
                                        } else {
                                            i7 = i12 + 1;
                                        }
                                        i3 = 0;
                                    }
                                    fArrO = o(i6, fArr);
                                    i3 = 0;
                                } catch (NumberFormatException e2) {
                                    retrofit2.b.c(defpackage.w.D("error in parsing \"", strTrim, "\""), e2);
                                    return null;
                                }
                            }
                            arrayList.add(new androidx.core.graphics.e(strTrim.charAt(i3), fArrO));
                        }
                        i4 = i5;
                        i5++;
                        i3 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i5++;
            }
            strTrim = str.substring(i4, i5).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i3) != 'z') {
                    fArrO = new float[i3];
                } else {
                    fArrO = new float[i3];
                }
                arrayList.add(new androidx.core.graphics.e(strTrim.charAt(i3), fArrO));
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i2 = 0;
        } else {
            i2 = 0;
            arrayList.add(new androidx.core.graphics.e(str.charAt(i4), new float[0]));
        }
        return (androidx.core.graphics.e[]) arrayList.toArray(new androidx.core.graphics.e[i2]);
    }

    public static Path q(String str) {
        Path path = new Path();
        try {
            androidx.core.graphics.e.b(p(str), path);
            return path;
        } catch (RuntimeException e2) {
            retrofit2.b.c("Error in parsing ".concat(str), e2);
            return null;
        }
    }

    public static in.swiggy.android.searchpagecommons.gifting.i r(String str) {
        Object objB;
        try {
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            if (StringsKt.T(str)) {
                objB = null;
            } else {
                try {
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    objB = rVar2.b(str, in.swiggy.android.searchpagecommons.gifting.i.Companion.serializer());
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception("Something wrong while decoding : " + th.getMessage()));
                    objB = null;
                }
            }
            return (in.swiggy.android.searchpagecommons.gifting.i) objB;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("o", e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:302:0x0510  */
    /* JADX WARN: Multi-variable type inference failed */
    public static f1 s(androidx.camera.camera2.internal.compat.l lVar) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        androidx.camera.core.impl.e1 e1Var = androidx.camera.core.impl.e1.f1445c;
        e1Var.getClass();
        try {
            try {
                Object obj = ((AtomicReference) e1Var.f1446a.f1639d).get();
                androidx.camera.core.impl.d1 d1Var = (androidx.camera.core.impl.d1) (obj instanceof androidx.camera.core.impl.f ? new androidx.camera.core.impl.utils.futures.m(null, 1 == true ? 1 : 0) : androidx.camera.core.impl.utils.futures.k.c(obj)).get();
                ArrayList arrayList = new ArrayList();
                CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Integer num2 = (Integer) lVar.a(key);
                if (d1Var.a(AeFpsRangeLegacyQuirk.class, num2 != null && num2.intValue() == 2)) {
                    arrayList.add(new AeFpsRangeLegacyQuirk(lVar));
                }
                if (d1Var.a(AspectRatioLegacyApi21Quirk.class, false)) {
                    arrayList.add(new AspectRatioLegacyApi21Quirk());
                }
                HashSet hashSet = JpegHalCorruptImageQuirk.f1020a;
                String str = Build.DEVICE;
                Locale locale = Locale.US;
                if (d1Var.a(JpegHalCorruptImageQuirk.class, hashSet.contains(str.toLowerCase(locale)))) {
                    arrayList.add(new JpegHalCorruptImageQuirk());
                }
                HashSet hashSet2 = JpegCaptureDownsizingQuirk.f1019a;
                String str2 = Build.MODEL;
                if (d1Var.a(JpegCaptureDownsizingQuirk.class, hashSet2.contains(str2.toLowerCase(locale)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new JpegCaptureDownsizingQuirk());
                }
                Integer num3 = (Integer) lVar.a(key);
                if (d1Var.a(CamcorderProfileResolutionQuirk.class, num3 != null && num3.intValue() == 2)) {
                    CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = new CamcorderProfileResolutionQuirk();
                    lVar.b();
                    arrayList.add(camcorderProfileResolutionQuirk);
                }
                String str3 = Build.HARDWARE;
                if (d1Var.a(CaptureNoResponseQuirk.class, ("samsungexynos7420".equalsIgnoreCase(str3) || "universal7420".equalsIgnoreCase(str3)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new CaptureNoResponseQuirk());
                }
                Integer num4 = (Integer) lVar.a(key);
                if (d1Var.a(LegacyCameraOutputConfigNullPointerQuirk.class, num4 != null && num4.intValue() == 2)) {
                    arrayList.add(new LegacyCameraOutputConfigNullPointerQuirk());
                }
                if (d1Var.a(LegacyCameraSurfaceCleanupQuirk.class, Build.VERSION.SDK_INT < 29 && (num = (Integer) lVar.a(key)) != null && num.intValue() == 2)) {
                    arrayList.add(new LegacyCameraSurfaceCleanupQuirk());
                }
                if (d1Var.a(ImageCaptureWashedOutImageQuirk.class, ImageCaptureWashedOutImageQuirk.f1015a.contains(str2.toUpperCase(locale)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new ImageCaptureWashedOutImageQuirk());
                }
                if (d1Var.a(CameraNoResponseWhenEnablingFlashQuirk.class, CameraNoResponseWhenEnablingFlashQuirk.f1003a.contains(str2.toUpperCase(locale)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new CameraNoResponseWhenEnablingFlashQuirk());
                }
                String str4 = Build.BRAND;
                if (d1Var.a(YuvImageOnePixelShiftQuirk.class, ("motorola".equalsIgnoreCase(str4) && "MotoG3".equalsIgnoreCase(str2)) || ("samsung".equalsIgnoreCase(str4) && "SM-G532F".equalsIgnoreCase(str2)) || (("samsung".equalsIgnoreCase(str4) && "SM-J700F".equalsIgnoreCase(str2)) || (("samsung".equalsIgnoreCase(str4) && "SM-A920F".equalsIgnoreCase(str2)) || (("samsung".equalsIgnoreCase(str4) && "SM-J415F".equalsIgnoreCase(str2)) || ("xiaomi".equalsIgnoreCase(str4) && "Mi A1".equalsIgnoreCase(str2))))))) {
                    arrayList.add(new YuvImageOnePixelShiftQuirk());
                }
                Iterator it = FlashTooSlowQuirk.f1010a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                            if (((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    break;
                }
                if (d1Var.a(FlashTooSlowQuirk.class, z)) {
                    arrayList.add(new FlashTooSlowQuirk());
                }
                if (d1Var.a(AfRegionFlipHorizontallyQuirk.class, Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new AfRegionFlipHorizontallyQuirk());
                }
                CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                Integer num5 = (Integer) lVar.a(key2);
                if (d1Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class, num5 != null && num5.intValue() == 2)) {
                    arrayList.add(new ConfigureSurfaceToSecondarySessionFailQuirk());
                }
                Integer num6 = (Integer) lVar.a(key2);
                if (d1Var.a(PreviewOrientationIncorrectQuirk.class, num6 != null && num6.intValue() == 2)) {
                    arrayList.add(new PreviewOrientationIncorrectQuirk());
                }
                Integer num7 = (Integer) lVar.a(key2);
                if (d1Var.a(CaptureSessionStuckQuirk.class, num7 != null && num7.intValue() == 2)) {
                    arrayList.add(new CaptureSessionStuckQuirk());
                }
                List list = ImageCaptureFlashNotFireQuirk.b;
                String str5 = Build.MODEL;
                Locale locale2 = Locale.US;
                if (d1Var.a(ImageCaptureFlashNotFireQuirk.class, (list.contains(str5.toLowerCase(locale2)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) == true || ImageCaptureFlashNotFireQuirk.f1013a.contains(str5.toLowerCase(locale2)))) {
                    arrayList.add(new ImageCaptureFlashNotFireQuirk());
                }
                if (d1Var.a(ImageCaptureWithFlashUnderexposureQuirk.class, ImageCaptureWithFlashUnderexposureQuirk.f1016a.contains(str5.toLowerCase(locale2)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1)) {
                    arrayList.add(new ImageCaptureWithFlashUnderexposureQuirk());
                }
                if (d1Var.a(ImageCaptureFailWithAutoFlashQuirk.class, ImageCaptureFailWithAutoFlashQuirk.f1011a.contains(str5.toLowerCase(locale2)) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new ImageCaptureFailWithAutoFlashQuirk());
                }
                Integer num8 = (Integer) lVar.a(key2);
                if (d1Var.a(IncorrectCaptureStateQuirk.class, num8 != null && num8.intValue() == 2)) {
                    arrayList.add(new IncorrectCaptureStateQuirk());
                }
                Iterator it2 = TorchFlashRequiredFor3aUpdateQuirk.b.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Build.MODEL.toUpperCase(Locale.US).equals((String) it2.next())) {
                            if (((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
                if (d1Var.a(TorchFlashRequiredFor3aUpdateQuirk.class, z2)) {
                    arrayList.add(new TorchFlashRequiredFor3aUpdateQuirk(lVar));
                }
                String str6 = Build.MANUFACTURER;
                if (d1Var.a(PreviewStretchWhenVideoCaptureIsBoundQuirk.class, ("HUAWEI".equalsIgnoreCase(str6) && "HUAWEI ALE-L04".equalsIgnoreCase(Build.MODEL)) || ("Samsung".equalsIgnoreCase(str6) && "sm-j320f".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str6) && "sm-j700f".equalsIgnoreCase(Build.MODEL)) || (("Samsung".equalsIgnoreCase(str6) && "sm-j111f".equalsIgnoreCase(Build.MODEL)) || (("OPPO".equalsIgnoreCase(str6) && "A37F".equalsIgnoreCase(Build.MODEL)) || ("Samsung".equalsIgnoreCase(str6) && "sm-j510fn".equalsIgnoreCase(Build.MODEL))))))) {
                    arrayList.add(new PreviewStretchWhenVideoCaptureIsBoundQuirk());
                }
                if (d1Var.a(PreviewDelayWhenVideoCaptureIsBoundQuirk.class, "Huawei".equalsIgnoreCase(str6))) {
                    arrayList.add(new PreviewDelayWhenVideoCaptureIsBoundQuirk());
                }
                String str7 = Build.BRAND;
                if (("blu".equalsIgnoreCase(str7) && "studio x10".equalsIgnoreCase(Build.MODEL)) || (("itel".equalsIgnoreCase(str7) && "itel w6004".equalsIgnoreCase(Build.MODEL)) || (("vivo".equalsIgnoreCase(str7) && "vivo 1805".equalsIgnoreCase(Build.MODEL)) || ("positivo".equalsIgnoreCase(str7) && "twist 2 pro".equalsIgnoreCase(Build.MODEL))))) {
                    z3 = true;
                } else {
                    String str8 = Build.MODEL;
                    if (("pixel 4 xl".equalsIgnoreCase(str8) && Build.VERSION.SDK_INT == 29) || ("motorola".equalsIgnoreCase(str7) && "moto e13".equalsIgnoreCase(str8))) {
                        z3 = true;
                    } else {
                        if ("samsung".equalsIgnoreCase(str7)) {
                            String str9 = Build.DEVICE;
                            if ("gta8".equalsIgnoreCase(str9) || "gta8wifi".equalsIgnoreCase(str9)) {
                                z3 = true;
                            }
                        }
                        z3 = false;
                    }
                }
                if (d1Var.a(ImageCaptureFailedWhenVideoCaptureIsBoundQuirk.class, z3)) {
                    arrayList.add(new ImageCaptureFailedWhenVideoCaptureIsBoundQuirk());
                }
                String str10 = Build.MODEL;
                if (d1Var.a(TemporalNoiseQuirk.class, "Pixel 8".equalsIgnoreCase(str10) && ((Integer) lVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0)) {
                    arrayList.add(new TemporalNoiseQuirk());
                }
                if (d1Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class, ImageCaptureFailedForVideoSnapshotQuirk.b())) {
                    arrayList.add(new ImageCaptureFailedForVideoSnapshotQuirk());
                }
                if (d1Var.a(AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk.class, "samsung".equalsIgnoreCase(str7) && str10.toLowerCase(Locale.US).startsWith("sm-m556"))) {
                    arrayList.add(new AbnormalStreamWhenImageAnalysisBindWithTemplateRecordQuirk());
                }
                f1 f1Var = new f1(arrayList);
                in.swiggy.android.instamart_widgets.di.b.s("CameraQuirks", "camera2 CameraQuirks = ".concat(f1.c(f1Var)));
                return f1Var;
            } catch (InterruptedException e2) {
                e = e2;
                throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e);
            }
        } catch (InterruptedException | ExecutionException e3) {
            e = e3;
        }
    }

    public static DineoutGalleryFragment t() {
        return new DineoutGalleryFragment();
    }

    public static String u(String str) {
        str.getClass();
        return "bad_food_order_data_".concat(str);
    }

    public static void v() {
        int i2 = DineoutGalleryFragment.c1;
    }

    public static final void w(in.swiggy.android.repositories.interfaces.b bVar) {
        b = Boolean.parseBoolean(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("ads_tag_new", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
    }

    public static boolean x(Bundle bundle) {
        return Intrinsics.e(bundle.getString("notificationType"), "RATING_RESOLUTION");
    }

    public static boolean y(Context context) {
        context.getClass();
        return androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public static boolean z(Context context) {
        context.getClass();
        return androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    @Override // androidx.transition.q
    public float a(ViewGroup viewGroup, View view) {
        return view.getTranslationY();
    }

    @Override // androidx.transition.q
    public final float b(ViewGroup viewGroup, View view) {
        switch (this.f12126a) {
            case 0:
                return view.getTranslationX() - viewGroup.getWidth();
            case 1:
                return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
            case 2:
                return view.getTranslationX() + viewGroup.getWidth();
            default:
                return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }
}
