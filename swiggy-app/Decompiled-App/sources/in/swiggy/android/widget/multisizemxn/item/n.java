package in.swiggy.android.widget.multisizemxn.item;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Log;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.u0;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.k0;
import com.amazon.android.apay.commonlibrary.browsinglib.model.BrowsingRequest;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import com.facebook.internal.x;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.properties.b1;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.p7;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.t7;
import com.swiggy.android.dw.schema.properties.u7;
import com.swiggy.android.dw.schema.properties.v0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.ActionButton;
import in.swiggy.android.compose.screen.host.ActionType;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.TextInput;
import in.swiggy.android.compose.screen.host.ThemeMap;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.instamart_base.product.PrintAttributes;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.CartStoreConfig;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCustomisationDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemInventory;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartVariationIcon;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartVariationTags;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartOfferApplied;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartPrice;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartVariation;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.SkuSlotInfo;
import in.swiggy.android.widget.dish.compose.kit.u;
import in.swiggy.dls.im.componentkit.items.o0;
import io.reactivex.internal.operators.flowable.h0;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f75965a;

    public static int A(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i2 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i2;
            }
            i2 = (i2 * 257) ^ (sArr[length] & 255);
        }
    }

    public static int B(short[][] sArr) {
        int iA = 0;
        for (int i2 = 0; i2 != sArr.length; i2++) {
            iA = (iA * 257) + A(sArr[i2]);
        }
        return iA;
    }

    public static final boolean C(Context context) {
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        String packageName = context.getPackageName();
        packageName.getClass();
        packageManager.getClass();
        packageName.getClass();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            return packageInfo.firstInstallTime == packageInfo.lastUpdateTime;
        } catch (Exception e2) {
            w.h("GeneralUtils", e2.getMessage());
            return false;
        }
    }

    public static RatingSampleHalfCardFragment D(Bundle bundle) {
        RatingSampleHalfCardFragment ratingSampleHalfCardFragment = new RatingSampleHalfCardFragment();
        ratingSampleHalfCardFragment.setArguments(bundle);
        return ratingSampleHalfCardFragment;
    }

    public static byte[] E(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i2 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return bArr2;
            }
            bArr2[length] = bArr[i2];
            i2++;
        }
    }

    public static h0 F(Object obj, io.reactivex.functions.c cVar) {
        return new h0(obj, cVar);
    }

    public static final void G(Bundle bundle, String str, Fragment fragment) {
        fragment.getParentFragmentManager().setFragmentResult(str, bundle);
    }

    public static final void H(DialogFragment dialogFragment, String str, Function2 function2) {
        dialogFragment.getParentFragmentManager().setFragmentResultListener(str, dialogFragment, new k0(function2));
    }

    public static final void I(ShimmerFrameLayout shimmerFrameLayout, ObservableBoolean observableBoolean) {
        if (observableBoolean != null ? observableBoolean.b : false) {
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.startShimmer();
            }
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(0);
                return;
            }
            return;
        }
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.stopShimmer();
        }
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(8);
        }
    }

    public static final void J(ComposeView composeView, c0 c0Var) {
        composeView.getClass();
        c0Var.getClass();
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dlsutils.d(c0Var, 0), true, -157573642));
    }

    public static final void K(androidx.metrics.performance.e eVar, boolean z) {
        eVar.getClass();
        androidx.metrics.performance.g gVar = eVar.b;
        boolean z2 = eVar.f10922c;
        if (z == z2) {
            return;
        }
        boolean z3 = true;
        char c2 = 1;
        char c3 = 1;
        if (z) {
            if (true != z2) {
                gVar.f10929e.getDecorView().post(new androidx.camera.camera2.interop.a(z3, gVar, c3 == true ? 1 : 0));
                eVar.f10922c = true;
                return;
            }
            return;
        }
        if (z2) {
            gVar.f10929e.getDecorView().post(new androidx.camera.camera2.interop.a(false, (Object) gVar, (int) (c2 == true ? 1 : 0)));
            eVar.f10922c = false;
        }
    }

    public static boolean L(IFeatureFlags iFeatureFlags, List list) {
        iFeatureFlags.getClass();
        list.getClass();
        String value = iFeatureFlags.getValue("enable_tilt_in_grid_widget");
        if (value == null) {
            value = "true";
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.mvvm.base.a) it.next()).getClass());
        }
        return zO && EmptySet.f87282a.containsAll(CollectionsKt.I0(arrayList));
    }

    public static final Address M(in.swiggy.android.tejas.feature.order.model.network.c cVar) {
        if (cVar == null) {
            return null;
        }
        Address address = new Address();
        address.Z0(cVar.getName());
        address.v0(cVar.getAddressLine());
        address.S0(cVar.getLandmark());
        address.z0(cVar.getArea());
        address.B0(cVar.getMobile());
        address.x0(cVar.getAnnotation());
        address.A0(cVar.getCity());
        Double dH = cVar.getLatitude();
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        address.T0(dH != null ? dH.doubleValue() : 0.0d);
        Double dI = cVar.getLongitude();
        if (dI != null) {
            dDoubleValue = dI.doubleValue();
        }
        address.U0(dDoubleValue);
        address.Q0(cVar.getAddressId());
        address.N0(cVar.getFlatNo());
        return address;
    }

    public static final in.swiggy.android.widget.dish.compose.kit.d N(u uVar, int i2, int i3) {
        uVar.getClass();
        return new in.swiggy.android.widget.dish.compose.kit.d(uVar.f70960a, uVar.b, i2, i3, uVar.f70961c, uVar.f70962d, uVar.f70963e, uVar.f70964f, uVar.f70965g, uVar.f70966h, true);
    }

    public static InstamartGetLocalCartPayload O(in.swiggy.android.imCart.data.i iVar, List list, NudgeComms nudgeComms, Boolean bool, Boolean bool2) {
        ArrayList arrayList;
        InstamartPrintAttributes instamartPrintAttributes;
        String icon;
        String description;
        List list2 = iVar.b;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) it.next();
            int i2 = lVar.b;
            Variation variation = lVar.f52274c;
            String itemId = variation.getItemId();
            String str = lVar.f52276e;
            String str2 = lVar.f52273a;
            String spinId = variation.getSpinId();
            double discounted = variation.getPrice().getDiscounted();
            List list3 = lVar.p;
            ArrayList arrayList3 = new ArrayList();
            RxTag rxTag = variation.getRxTag();
            if (rxTag != null && (icon = rxTag.getIcon()) != null && icon.length() != 0 && (description = rxTag.getDescription()) != null && description.length() != 0) {
                arrayList3.add(new InstamartVariationTags("RX", rxTag.getDescription(), new InstamartVariationIcon(rxTag.getIcon())));
            }
            String itemId2 = variation.getItemId();
            String name = variation.getName();
            String spinId2 = variation.getSpinId();
            LocalInstamartPrice localInstamartPrice = new LocalInstamartPrice(variation.getPrice().getActual(), variation.getPrice().getDiscountValue(), variation.getPrice().getDiscountValue(), new LocalInstamartOfferApplied("", variation.getPrice().getOffer().getDescription(), variation.getPrice().getOffer().getDescription()));
            String quantityPrimaryDescription = variation.getQuantityPrimaryDescription();
            InstamartItemInventory instamartItemInventory = new InstamartItemInventory(Boolean.valueOf(variation.getInStock()), (Integer) null, (Integer) null, (String) null, 14, (DefaultConstructorMarker) null);
            InstamartItemCartAllowedQty instamartItemCartAllowedQty = new InstamartItemCartAllowedQty(Integer.valueOf(variation.getCartConstraintsInfo().getMaxAllowedQuantity()), variation.getCartConstraintsInfo().getQuantityBreachMessage());
            Integer numValueOf = Integer.valueOf(variation.getCartConstraintsInfo().getMaxAllowedQuantity());
            Integer numValueOf2 = Integer.valueOf(variation.getWeightInfo().getWeight());
            String subCategoryType = variation.getSubCategoryType();
            InstamartItemDimension instamartItemDimension = new InstamartItemDimension(Integer.valueOf(variation.getDimension().getLength()), Integer.valueOf(variation.getDimension().getWidth()), Integer.valueOf(variation.getDimension().getHeight()), Integer.valueOf(variation.getDimension().getVolume()));
            List<String> images = variation.getImages();
            SkuSlotInfo skuSlotInfo = new SkuSlotInfo(Boolean.valueOf(variation.getSlotInfo().isAvailable()), variation.getSlotInfo().getAvailabilityMessage());
            Boolean boolValueOf = Boolean.valueOf(variation.isRxRequired());
            Boolean boolValueOf2 = Boolean.valueOf(variation.getExternalPharmacyItem());
            PrintAttributes printAttributes = variation.getPrintAttributes();
            if (printAttributes != null) {
                String docId = printAttributes.getDocId();
                String category = printAttributes.getCategory();
                if (category == null) {
                    category = "PRINT";
                }
                instamartPrintAttributes = new InstamartPrintAttributes(docId, category, printAttributes.getNoOfPagesPerCopy(), printAttributes.getNoOfCopies(), printAttributes.getPrintIcon(), printAttributes.getItemId(), printAttributes.getSubText(), printAttributes.getOrientation(), printAttributes.getSides(), printAttributes.getColor());
            } else {
                instamartPrintAttributes = null;
            }
            List list4 = list3;
            ArrayList arrayList4 = new ArrayList(b0.q(list4, 10));
            for (Iterator it2 = list4.iterator(); it2.hasNext(); it2 = it2) {
                in.swiggy.android.imCart.data.o oVar = (in.swiggy.android.imCart.data.o) it2.next();
                arrayList4.add(new InstamartItemCustomisationDetails(oVar.f52316a, oVar.f52317c, oVar.f52318d, oVar.f52319e, oVar.f52321g, oVar.f52322h));
            }
            arrayList2.add(new LocalInstamartItem("structure", i2, itemId, str2, spinId, str, discounted, new LocalInstamartVariation(false, itemId2, name, spinId2, localInstamartPrice, quantityPrimaryDescription, instamartItemInventory, instamartItemCartAllowedQty, numValueOf, numValueOf2, subCategoryType, instamartItemDimension, null, images, skuSlotInfo, boolValueOf, boolValueOf2, arrayList3, instamartPrintAttributes, !arrayList4.isEmpty() ? arrayList4 : null), lVar.f52275d, lVar.f52277f != null, lVar.f52278g, lVar.f52284m));
        }
        String strValueOf = String.valueOf(in.swiggy.android.discovery.viewmodels.l.L(iVar.f52260a).c(StoreType.PRIMARY));
        String str3 = iVar.f52261c;
        String str4 = iVar.f52262d;
        Boolean bool3 = iVar.f52263e;
        String str5 = iVar.f52264f;
        String str6 = iVar.f52265g;
        if (str6 == null || str6.length() == 0) {
            str6 = "INSTANT";
        }
        String str7 = str6;
        if (list != null) {
            List<in.swiggy.android.instamart_base.store.l> list5 = list;
            ArrayList arrayList5 = new ArrayList(b0.q(list5, 10));
            for (in.swiggy.android.instamart_base.store.l lVar2 : list5) {
                arrayList5.add(new CartStoreConfig(lVar2.f54244a, lVar2.f54250h.name()));
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        return new InstamartGetLocalCartPayload(arrayList2, strValueOf, str3, str4, bool3, str5, str7, null, arrayList, nudgeComms, bool, bool2, Barcode.FORMAT_PDF417);
    }

    public static final o0 P(in.swiggy.dls.im.componentkit.items.w wVar) {
        wVar.getClass();
        return new o0(wVar.f84182a, wVar.f84187g, wVar.f84186f);
    }

    public static final void a(in.swiggy.android.accounts.components.data.activeOrder.a aVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1699912149);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            in.swiggy.dls.componentkit.orderitemcard.models.k kVar = aVar.E;
            i0Var.j0(123603406);
            com.bumptech.glide.f.b(kVar, null, themeType, i0Var, 8);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g0(aVar, i2, 21);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        androidx.compose.ui.q qVar2;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-615734373);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.foundation.shape.g.d(16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 3504, 0, 8176);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar2, i2, 14);
        }
    }

    public static Bundle c(BrowsingRequest browsingRequest) {
        Bundle bundleB = com.airbnb.lottie.compose.a.b("x-amz-sdk-version", "L.1.3.8");
        bundleB.putString("x-amz-sdk-stitching-id", browsingRequest.getStitchingId());
        bundleB.putString("x-amz-sdk-request-id", browsingRequest.getStitchingId());
        bundleB.putString("x-amz-sdk-client-id", browsingRequest.getMerchantId());
        return bundleB;
    }

    public static void d(BrowsingRequest browsingRequest, Context context) {
        String str;
        List listSingletonList = Collections.singletonList("com.android.chrome");
        PackageManager packageManager = context.getPackageManager();
        List arrayList = listSingletonList == null ? new ArrayList() : listSingletonList;
        boolean z = false;
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity != null) {
            String str2 = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str2);
            if (listSingletonList != null) {
                arrayList2.addAll(listSingletonList);
            }
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
                }
                str = null;
                break;
            }
            str = (String) it.next();
            intent.setPackage(str);
        } while (packageManager.resolveService(intent, 0) == null);
        com.amazon.android.apay.commonlibrary.browsinglib.browsing.a bVar = str != null ? new com.amazon.android.apay.commonlibrary.browsinglib.browsing.b(context) : new com.amazon.android.apay.commonlibrary.browsinglib.browsing.c(context, z);
        try {
            bVar.a(browsingRequest);
        } catch (AmazonPayError e2) {
            if (!(bVar instanceof com.amazon.android.apay.commonlibrary.browsinglib.browsing.b)) {
                throw e2;
            }
            InstrumentUtil.addMetricEvent("ExternalBrowserFallback", "BrowsingExperience", browsingRequest.getStitchingId());
            InstrumentUtil.addMetricEvent("ExternalBrowserInvoked", "BrowsingManager", browsingRequest.getStitchingId());
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(browsingRequest.getPayUrl()));
                intent2.addFlags(268435456);
                intent2.putExtra("com.android.browser.application_id", context.getPackageName() + ".amazon.apay");
                intent2.putExtra("com.android.browser.headers", c(browsingRequest));
                context.startActivity(intent2);
            } catch (Exception e3) {
                InstrumentUtil.addMetricEvent("ExternalBrowserInvokedError", "BrowsingManager", browsingRequest.getStitchingId());
                throw new AmazonPayError(MerchantConstants.BROWSING_EXPERIENCE_ERROR, "Unable to launch url on external browser", e3);
            }
        }
    }

    public static final long e(long j2, androidx.compose.ui.geometry.c cVar) {
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        float fIntBitsToFloat2 = cVar.f6993a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
            fIntBitsToFloat2 = cVar.f6994c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i2);
            }
        }
        int i3 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i3);
        float fIntBitsToFloat5 = cVar.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i3);
            fIntBitsToFloat5 = cVar.f6995d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i3);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public static void f(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public static byte[] g(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static long[] h(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return (long[]) jArr.clone();
    }

    public static long[] i(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            return null;
        }
        if (jArr2 == null || jArr2.length != jArr.length) {
            return h(jArr);
        }
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        return jArr2;
    }

    public static short[] j(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static byte[] k(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return g(bArr2);
        }
        if (bArr2 == null) {
            return g(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] l(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return k(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return k(bArr, bArr3);
        }
        if (bArr3 == null) {
            return k(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static boolean m(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (bArr == bArr2) {
                return true;
            }
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            int length2 = bArr.length ^ bArr2.length;
            for (int i2 = 0; i2 != length; i2++) {
                length2 |= bArr[i2] ^ bArr2[i2];
            }
            while (length < bArr2.length) {
                byte b = bArr2[length];
                length2 |= b ^ (~b);
                length++;
            }
            if (length2 == 0) {
                return true;
            }
        }
        return false;
    }

    public static byte[] n(int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i2));
        return bArr2;
    }

    public static BigInteger[] o(BigInteger[] bigIntegerArr, int i2) {
        BigInteger[] bigIntegerArr2 = new BigInteger[i2];
        System.arraycopy(bigIntegerArr, 0, bigIntegerArr2, 0, Math.min(bigIntegerArr.length, i2));
        return bigIntegerArr2;
    }

    public static byte[] p(int i2, byte[] bArr, int i3) {
        int i4 = i3 - i2;
        if (i4 >= 0) {
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArr, i2, bArr2, 0, Math.min(bArr.length - i2, i4));
            return bArr2;
        }
        StringBuffer stringBuffer = new StringBuffer(i2);
        stringBuffer.append(" > ");
        stringBuffer.append(i3);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static final boolean q(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar) {
        ActionButton actionButtonT;
        Object failure;
        bVar.getClass();
        CustomizeItemWidget customizeItemWidget = bVar.f33346a;
        boolean z = bVar.q;
        String str = bVar.f33352h;
        String str2 = bVar.f33355k;
        if (z || ((actionButtonT = t(bVar)) != null && !actionButtonT.f33851a)) {
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(new Regex("^[6-9]\\d{9}$").f(bVar.f33349e));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        if (!((Boolean) failure).booleanValue()) {
            return false;
        }
        List listC = customizeItemWidget.c(bVar.f33347c);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listC) {
            if (!((TextInput) obj2).f34602d) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int i2 = in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.f.f33360a[((TextInput) it.next()).f34601c.ordinal()];
                if (i2 == 1) {
                    if (StringsKt.T(str)) {
                        return false;
                    }
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        androidx.work.impl.model.p.j();
                        return false;
                    }
                } else if (StringsKt.T(str2)) {
                    return false;
                }
            }
        }
        if (str.length() > 40 || str2.length() > 40) {
            return false;
        }
        int i3 = customizeItemWidget.f33903e.f34549a.b;
        return i3 <= 0 || bVar.n.length() <= i3;
    }

    public static final Rect r(TextPaint textPaint, CharSequence charSequence, int i2, int i3) {
        int i4 = i2;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i4 - 1, i3, MetricAffectingSpan.class) != i3) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i4 < i3) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i4, i3, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i4, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        u0.e(textPaint2, charSequence, i4, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i4, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i4 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            u0.e(textPaint, charSequence, i4, i3, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i4, i3, rect3);
        return rect3;
    }

    public static final String s(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar) {
        Object next;
        bVar.getClass();
        CustomizeItemWidget customizeItemWidget = bVar.f33346a;
        String str = bVar.b;
        customizeItemWidget.getClass();
        ArrayList arrayList = customizeItemWidget.f33905g;
        if (StringsKt.T(str)) {
            str = customizeItemWidget.b.f34611c;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((ThemeMap) next).f34605a, str));
        ThemeMap themeMap = (ThemeMap) next;
        if (themeMap == null) {
            themeMap = (ThemeMap) CollectionsKt.firstOrNull(arrayList);
        }
        String str2 = themeMap != null ? themeMap.b : null;
        if (str2 == null) {
            str2 = "";
        }
        return StringsKt.T(str2) ? customizeItemWidget.f33900a.f33931c : str2;
    }

    public static final ActionButton t(in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar) {
        Object next;
        bVar.getClass();
        Iterator it = bVar.f33346a.f33904f.f33850a.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((ActionButton) next).b == ActionType.SAVE) {
                return (ActionButton) next;
            }
        }
        next = null;
        return (ActionButton) next;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0256  */
    /* JADX WARN: Code duplicated, block: B:55:0x0259 A[SYNTHETIC] */
    public static final k1 u(k1 k1Var, k1 k1Var2, k1 k1Var3) {
        List list;
        Map map;
        c8 c8Var;
        u7 t7Var;
        k1Var.getClass();
        k1Var2.getClass();
        k1Var3.getClass();
        float fFloatValue = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(k1Var.f26051a), Float.valueOf(k1Var2.f26051a), Float.valueOf(k1Var3.f26051a))).floatValue();
        float fFloatValue2 = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(k1Var.b), Float.valueOf(k1Var2.b), Float.valueOf(k1Var3.b))).floatValue();
        c8 c8Var2 = (c8) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.f26052c, k1Var2.f26052c, k1Var3.f26052c);
        c8 c8Var3 = (c8) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.f26053d, k1Var2.f26053d, k1Var3.f26053d);
        float fFloatValue3 = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(k1Var.f26054e), Float.valueOf(k1Var2.f26054e), Float.valueOf(k1Var3.f26054e))).floatValue();
        float fFloatValue4 = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(k1Var.f26055f), Float.valueOf(k1Var2.f26055f), Float.valueOf(k1Var3.f26055f))).floatValue();
        float fFloatValue5 = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(k1Var.f26056g), Float.valueOf(k1Var2.f26056g), Float.valueOf(k1Var3.f26056g))).floatValue();
        Boolean boolValueOf = Boolean.valueOf(k1Var.f26057h);
        Boolean bool = k1Var2.v;
        if (bool != null) {
            boolValueOf = bool;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        e5 e5Var = (e5) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.f26058i, k1Var2.f26058i, k1Var3.f26058i);
        e5 e5Var2 = (e5) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.f26059j, k1Var2.f26059j, k1Var3.f26059j);
        b1 b1Var = (b1) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.f26060k, k1Var2.f26060k, k1Var3.f26060k);
        int i2 = ((s1) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new s1(k1Var.f26061l), new s1(k1Var2.f26061l), new s1(k1Var3.f26061l))).f26253a;
        float fFloatValue6 = ((Number) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(Float.valueOf(k1Var.f26062m), Float.valueOf(k1Var2.f26062m), Float.valueOf(k1Var3.f26062m))).floatValue();
        com.swiggy.android.dw.schema.properties.b0 b0Var = (com.swiggy.android.dw.schema.properties.b0) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.n, k1Var2.n, k1Var3.n);
        com.swiggy.android.dw.schema.model.v2.properties.h hVar = (com.swiggy.android.dw.schema.model.v2.properties.h) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.o, k1Var2.o, k1Var3.o);
        v0 v0Var = (v0) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.p, k1Var2.p, k1Var3.p);
        com.swiggy.android.dw.schema.properties.c cVar = (com.swiggy.android.dw.schema.properties.c) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.q, k1Var2.q, k1Var3.q);
        List list2 = (List) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.r, k1Var2.r, k1Var3.r);
        List list3 = (List) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.t, k1Var2.t, k1Var3.t);
        List list4 = (List) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k1Var.u, k1Var2.u, k1Var3.u);
        Map map2 = k1Var.s;
        Map map3 = k1Var2.s;
        if ((map2 == null || map2.isEmpty()) && (map3 == null || map3.isEmpty())) {
            c8Var2 = c8Var2;
            list = list3;
            map = null;
        } else if (map3 == null || map3.isEmpty()) {
            c8Var2 = c8Var2;
            list = list3;
            map = map2;
        } else if (map2 == null || map2.isEmpty()) {
            c8Var2 = c8Var2;
            list = list3;
            map = map3;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(map2.keySet());
            linkedHashSet.addAll(map3.keySet());
            LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashSet.size());
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                String str = (String) it.next();
                Map map4 = map2;
                u7 u7Var = (u7) map2.get(str);
                Map map5 = map3;
                u7 u7Var2 = (u7) map3.get(str);
                if (u7Var == null) {
                    c8Var = c8Var2;
                } else {
                    if (u7Var2 == null) {
                        c8Var = c8Var2;
                    } else {
                        c8Var = c8Var2;
                        if ((u7Var instanceof p7) && (u7Var2 instanceof p7)) {
                            t7Var = new p7(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.z(((p7) u7Var).b, ((p7) u7Var2).b));
                        } else if ((u7Var instanceof t7) && (u7Var2 instanceof t7)) {
                            t7Var = new t7(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.z(((t7) u7Var).b, ((t7) u7Var2).b));
                        }
                        u7Var = t7Var;
                    }
                    if (u7Var != null) {
                        linkedHashMap.put(str, u7Var);
                    }
                    it = it2;
                    c8Var2 = c8Var;
                    map2 = map4;
                    map3 = map5;
                }
                u7Var = u7Var2;
                if (u7Var != null) {
                    linkedHashMap.put(str, u7Var);
                }
                it = it2;
                c8Var2 = c8Var;
                map2 = map4;
                map3 = map5;
            }
            list = list3;
            map = linkedHashMap;
        }
        k1 k1VarA = k1.a(fFloatValue, fFloatValue2, c8Var2, c8Var3, fFloatValue3, fFloatValue4, fFloatValue5, zBooleanValue, e5Var, e5Var2, b1Var, i2, fFloatValue6, b0Var, hVar, v0Var, cVar, list2, map, list, list4);
        Boolean bool2 = k1Var2.v;
        if (bool2 == null) {
            bool2 = k1Var.v;
        }
        k1VarA.v = bool2;
        return k1VarA;
    }

    public static final void v(in.swiggy.android.mvvm.viewmodels.k kVar) {
        in.swiggy.android.analytics.interfaces.a aVarB4 = kVar.b4();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarN4 = kVar.n4();
        kVar.b4().d(aVarB4.f(9999, "menu", "click-cart-button", aVarN4 != null ? aVarN4.g0() : null, "bottom_bar"));
    }

    public static int w(int i2, int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int i3 = i2 + 1;
        while (true) {
            i2--;
            if (i2 < 0) {
                return i3;
            }
            i3 = (i3 * 257) ^ iArr[i2];
        }
    }

    public static int x(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i2 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i2;
            }
            i2 = (i2 * 257) ^ bArr[length];
        }
    }

    public static int y(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i2 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i2;
            }
            i2 = (i2 * 257) ^ iArr[length];
        }
    }

    public static int z(long[] jArr, int i2) {
        if (jArr == null) {
            return 0;
        }
        int i3 = i2 + 1;
        while (true) {
            i2--;
            if (i2 < 0) {
                return i3;
            }
            long j2 = jArr[i2];
            i3 = (((i3 * 257) ^ ((int) j2)) * 257) ^ ((int) (j2 >>> 32));
        }
    }
}
