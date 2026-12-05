package in.swiggy.android.nux.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.PathMeasure;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.ExtractedText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.grid.f;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import coil.request.i;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.header_widget.h;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuPrice;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemInventory;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMeta;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMetadata;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemPrice;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartPrice;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartVariation;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.SkuSlotInfo;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.grid.dish.first.compose.r;
import in.swiggy.android.widget.grid.restaurant.collection.item.compose.o;
import in.swiggy.android.widget.restaurant.highlights.compose.kit.e;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.io.File;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.d;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.z;
import okio.k0;
import org.jose4j.jwe.k;
import org.jose4j.jws.g;
import org.jose4j.jwx.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f60594a;

    public static String A(String str, String str2, String str3) throws InvalidKeySpecException {
        str.getClass();
        byte[] bArrDecode = Base64.decode(str2, 0);
        bArrDecode.getClass();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, CLConstants.AES_KEY_VAULT_KEY);
        byte[] bArrDecode2 = Base64.decode(str3, 0);
        bArrDecode2.getClass();
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArrDecode2));
        publicKeyGeneratePublic.getClass();
        k kVar = (k) c.c(str);
        kVar.i(secretKeySpec);
        String strN = kVar.n();
        strN.getClass();
        g gVar = (g) c.c(strN);
        gVar.i(publicKeyGeneratePublic);
        String strJ = gVar.j();
        strJ.getClass();
        return strJ;
    }

    public static boolean B(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int i2 = 5;
        while (true) {
            z = true;
            if (i2 < 0) {
                break;
            }
            int i3 = iArr[6 + i2] ^ Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE ^ iArr2[i2];
            if (i3 < i4) {
                z = false;
                break;
            }
            if (i3 > i4) {
                break;
            }
            i2--;
        }
        if (z) {
            i0(6, 0, iArr, iArr2, iArr3);
            return z;
        }
        i0(0, 6, iArr2, iArr, iArr3);
        return z;
    }

    public static boolean C(int[] iArr, int[] iArr2) {
        for (int i2 = 5; i2 >= 0; i2--) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static final Activity D(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return D(baseContext);
    }

    public static int[] E(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            kotlinx.io.a.w();
            return null;
        }
        int[] iArr = new int[6];
        for (int i2 = 0; i2 < 6; i2++) {
            iArr[i2] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static int F(int[] iArr) {
        return iArr[0] & 1;
    }

    public static String G(GetIMCartData getIMCartData) {
        InstamartCoupon coupon = getIMCartData.getCoupon();
        if (coupon != null) {
            return coupon.getCoupon();
        }
        return null;
    }

    public static TooltipHighlightFragment H(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        TooltipHighlightFragment tooltipHighlightFragment = new TooltipHighlightFragment();
        tooltipHighlightFragment.S = toolTipTargetData;
        return tooltipHighlightFragment;
    }

    public static LocalInstamartItem J(MartMenuItem martMenuItem, MartMenuVariation martMenuVariation, int i2) {
        boolean z = false;
        LocalInstamartVariation localInstamartVariation = new LocalInstamartVariation(z, martMenuVariation.getId(), martMenuVariation.getDisplayName(), martMenuVariation.getSpin(), new LocalInstamartPrice(martMenuVariation.getPrice()), martMenuVariation.getQuantity(), new InstamartItemInventory(martMenuVariation.getInventory()), new InstamartItemCartAllowedQty(martMenuVariation.getCartAllowedQuantity()), Integer.valueOf(martMenuVariation.getMaxAllowedQuantity()), Integer.valueOf(martMenuVariation.getWeightInGrams()), martMenuVariation.getSubCategoryType(), new InstamartItemDimension(martMenuVariation.getDimensions()), new InstamartItemMeta(martMenuVariation.getMeta()), martMenuVariation.getImages(), new SkuSlotInfo(martMenuVariation.getSkuSlotInfo()), (Boolean) null, (Boolean) null, (List) null, (InstamartPrintAttributes) null, (List) null, 1015808, (DefaultConstructorMarker) null);
        String id = martMenuVariation.getId();
        String productId = martMenuItem.getProductId();
        String spin = martMenuVariation.getSpin();
        String storeId = martMenuItem.getStoreInfo().getStoreId();
        MartMenuPrice price = martMenuVariation.getPrice();
        return new LocalInstamartItem("structure", i2, id, productId, spin, storeId, price.getOfferPrice() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? price.getStorePrice() : price.getOfferPrice(), localInstamartVariation, false, false, (String) null, (String) null, 1024, (DefaultConstructorMarker) null);
    }

    public static HashMap K(GetIMCartData getIMCartData) {
        double d2;
        Boolean boolIsGiftBag;
        List<InstamartItemVariation> variations;
        Double offerPrice;
        Double offerPrice2;
        InstamartItemVariation instamartItemVariation;
        HashMap map = new HashMap();
        for (InstamartItem instamartItem : getIMCartData.getItems()) {
            InstamartItemMetadata metadata = instamartItem.getMetadata();
            if (metadata != null) {
                InstamartItemMetadata metadata2 = instamartItem.getMetadata();
                InstamartItemVariation instamartItemVariation2 = null;
                Object obj = null;
                instamartItemVariation2 = null;
                boolean zBooleanValue = false;
                if (metadata2 != null) {
                    List<InstamartItemVariation> variations2 = metadata2.getVariations();
                    InstamartItemPrice price = (variations2 == null || (instamartItemVariation = variations2.get(0)) == null) ? null : instamartItemVariation.getPrice();
                    double dDoubleValue = ((price != null ? price.getOfferPrice() : null) != null ? (offerPrice = price.getOfferPrice()) == null : price == null || (offerPrice = price.getStorePrice()) == null) ? 0.0d : offerPrice.doubleValue();
                    List<InstamartItemVariation> variations3 = metadata2.getVariations();
                    if (variations3 == null) {
                        variations3 = EmptyList.f87280a;
                    }
                    for (InstamartItemVariation instamartItemVariation3 : variations3) {
                        if (Intrinsics.e(instamartItemVariation3.getId(), instamartItem.getItemId())) {
                            InstamartItemPrice price2 = instamartItemVariation3.getPrice();
                            if ((price2 != null ? price2.getOfferPrice() : null) == null) {
                                InstamartItemPrice price3 = instamartItemVariation3.getPrice();
                                dDoubleValue = (price3 == null || (offerPrice2 = price3.getStorePrice()) == null) ? 0.0d : offerPrice2.doubleValue();
                            } else {
                                InstamartItemPrice price4 = instamartItemVariation3.getPrice();
                                if (price4 == null || (offerPrice2 = price4.getOfferPrice()) == null) {
                                }
                            }
                        }
                    }
                    d2 = dDoubleValue;
                } else {
                    d2 = 0.0d;
                }
                InstamartItemMetadata metadata3 = instamartItem.getMetadata();
                if (metadata3 != null && (variations = metadata3.getVariations()) != null) {
                    for (Object obj2 : variations) {
                        if (Intrinsics.e(((InstamartItemVariation) obj2).getId(), instamartItem.getItemId())) {
                            obj = obj2;
                            break;
                        }
                    }
                    instamartItemVariation2 = (InstamartItemVariation) obj;
                }
                if (instamartItemVariation2 != null) {
                    LocalInstamartPrice localInstamartPrice = new LocalInstamartPrice(instamartItemVariation2.getPrice());
                    Boolean bool = instamartItemVariation2.getDefault();
                    boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
                    String id = instamartItemVariation2.getId();
                    String str = id == null ? "" : id;
                    String displayName = instamartItemVariation2.getDisplayName();
                    String str2 = displayName == null ? "" : displayName;
                    String spin = instamartItemVariation2.getSpin();
                    LocalInstamartVariation localInstamartVariation = new LocalInstamartVariation(zBooleanValue2, str, str2, spin == null ? "" : spin, localInstamartPrice, instamartItemVariation2.getQuantity(), instamartItemVariation2.getInventory(), instamartItemVariation2.getCartAllowedQuantity(), instamartItemVariation2.getMaxAllowedQuantity(), instamartItemVariation2.getWeightInGrams(), instamartItemVariation2.getSubCategoryType(), instamartItemVariation2.getDimensions(), instamartItemVariation2.getMeta(), instamartItemVariation2.getImages(), instamartItemVariation2.getSkuSlotInfo(), instamartItemVariation2.isRxRequired(), instamartItemVariation2.getExternalPharmacyItem(), instamartItemVariation2.getVariationTags(), (InstamartPrintAttributes) null, instamartItemVariation2.getCustomisationDetails(), 262144, (DefaultConstructorMarker) null);
                    Integer quantity = instamartItem.getQuantity();
                    int iIntValue = quantity != null ? quantity.intValue() : 0;
                    String itemId = instamartItem.getItemId();
                    String str3 = itemId == null ? "" : itemId;
                    String productId = metadata.getProductId();
                    String str4 = productId == null ? "" : productId;
                    String spin2 = localInstamartVariation.getSpin();
                    String str5 = spin2 == null ? "" : spin2;
                    String strValueOf = String.valueOf(instamartItem.getStoreId());
                    Boolean freebie = instamartItem.getFreebie();
                    boolean zBooleanValue3 = freebie != null ? freebie.booleanValue() : false;
                    InstamartItemMetadata metadata4 = instamartItem.getMetadata();
                    if (metadata4 != null && (boolIsGiftBag = metadata4.isGiftBag()) != null) {
                        zBooleanValue = boolIsGiftBag.booleanValue();
                    }
                    LocalInstamartItem localInstamartItem = new LocalInstamartItem("structure", iIntValue, str3, str4, str5, strValueOf, d2, localInstamartVariation, zBooleanValue3, zBooleanValue, (String) null, (String) null, 1024, (DefaultConstructorMarker) null);
                }
            }
        }
        return map;
    }

    public static final long L(RatingAssetBracket ratingAssetBracket, m mVar) {
        int i2 = o.f72909a[ratingAssetBracket.ordinal()];
        if (i2 == 2 || i2 == 3) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(-18197895);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jK = wVar.k();
            i0Var.s(false);
            return jK;
        }
        if (i2 != 4) {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-18194240);
            i0Var2.j0(468356887);
            w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jM1 = wVar2.M1();
            i0Var2.s(false);
            return jM1;
        }
        i0 i0Var3 = (i0) mVar;
        i0Var3.j0(-18195872);
        i0Var3.j0(468356887);
        w wVar3 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var3.s(false);
        long jD0 = wVar3.D0();
        i0Var3.s(false);
        return jD0;
    }

    public static String M(GetIMCartData getIMCartData) {
        InstamartStoresInfo instamartStoresInfo;
        try {
            List<InstamartStoresInfo> storesInfo = getIMCartData.getStoresInfo();
            return String.valueOf((storesInfo == null || (instamartStoresInfo = (InstamartStoresInfo) CollectionsKt.U(storesInfo)) == null) ? null : Integer.valueOf(instamartStoresInfo.getId()));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("InstamartCartUtils", e2);
            return "";
        }
    }

    public static String N(GetIMCartData getIMCartData) {
        InstamartStoresInfo instamartStoresInfo;
        String imageId;
        try {
            List<InstamartStoresInfo> storesInfo = getIMCartData.getStoresInfo();
            return (storesInfo == null || (instamartStoresInfo = (InstamartStoresInfo) CollectionsKt.U(storesInfo)) == null || (imageId = instamartStoresInfo.getImageId()) == null) ? "" : imageId;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("InstamartCartUtils", e2);
            return "";
        }
    }

    public static final void P(View view, boolean z) {
        view.getClass();
        if (z) {
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setListener(new in.swiggy.android.food.utils.c(view, 8)).getClass();
        } else {
            view.setVisibility(8);
        }
    }

    public static boolean Q(int[] iArr, int[] iArr2) {
        for (int i2 = 5; i2 >= 0; i2--) {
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

    public static boolean R() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static boolean S(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i2 = 1; i2 < 6; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean T(int[] iArr) {
        for (int i2 = 0; i2 < 6; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean U(long[] jArr) {
        for (int i2 = 0; i2 < 3; i2++) {
            if (jArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static JSONArray V(d dVar) {
        JSONArray jSONArray = new JSONArray();
        for (l lVar : dVar.f88608a) {
            if (lVar instanceof d0) {
                Object objF = kotlinx.serialization.json.m.f((d0) lVar);
                if (objF == null) {
                    objF = JSONObject.NULL;
                }
                jSONArray.put(objF);
            } else if (lVar instanceof z) {
                jSONArray.put(W((z) lVar));
            } else {
                if (!(lVar instanceof d)) {
                    p.j();
                    return null;
                }
                jSONArray.put(V((d) lVar));
            }
        }
        return jSONArray;
    }

    public static JSONObject W(z zVar) throws JSONException {
        zVar.getClass();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : zVar.f88705a.entrySet()) {
            String str = (String) entry.getKey();
            Object obj = (l) entry.getValue();
            if (obj instanceof d0) {
                Object objF = kotlinx.serialization.json.m.f((d0) obj);
                if (objF == null) {
                    objF = JSONObject.NULL;
                }
                jSONObject.put(str, objF);
            } else if (obj instanceof z) {
                jSONObject.put(str, W((z) obj));
            } else {
                if (!(obj instanceof d)) {
                    p.j();
                    return null;
                }
                JSONArray jSONArray = new JSONArray();
                for (l lVar : (Iterable) obj) {
                    if (lVar instanceof d0) {
                        Object objF2 = kotlinx.serialization.json.m.f((d0) lVar);
                        if (objF2 == null) {
                            objF2 = JSONObject.NULL;
                        }
                        jSONArray.put(objF2);
                    } else if (lVar instanceof z) {
                        jSONArray.put(W((z) lVar));
                    } else {
                        if (!(lVar instanceof d)) {
                            p.j();
                            return null;
                        }
                        jSONArray.put(V((d) lVar));
                    }
                }
                jSONObject.put(str, jSONArray);
            }
        }
        return jSONObject;
    }

    public static void X(AppCompatActivity appCompatActivity, Bundle bundle) {
        appCompatActivity.getClass();
        Intent intent = new Intent(appCompatActivity, (Class<?>) IrctcActivity.class);
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        appCompatActivity.startActivity(intent);
    }

    public static void Y(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr2[5]) & 4294967295L;
        int i2 = 1;
        long j8 = ((long) iArr[0]) & 4294967295L;
        long j9 = j8 * j2;
        iArr3[0] = (int) j9;
        long j10 = (j8 * j3) + (j9 >>> 32);
        iArr3[1] = (int) j10;
        long j11 = (j8 * j4) + (j10 >>> 32);
        iArr3[2] = (int) j11;
        long j12 = (j8 * j5) + (j11 >>> 32);
        iArr3[3] = (int) j12;
        long j13 = (j8 * j6) + (j12 >>> 32);
        iArr3[4] = (int) j13;
        long j14 = (j8 * j7) + (j13 >>> 32);
        iArr3[5] = (int) j14;
        int i3 = 6;
        iArr3[6] = (int) (j14 >>> 32);
        while (true) {
            int i4 = i2;
            if (i4 >= i3) {
                return;
            }
            long j15 = ((long) iArr[i4]) & 4294967295L;
            long j16 = (j15 * j2) + (((long) iArr3[i4]) & 4294967295L);
            iArr3[i4] = (int) j16;
            i2 = i4 + 1;
            long j17 = j6;
            long j18 = (j15 * j3) + (((long) iArr3[i2]) & 4294967295L) + (j16 >>> 32);
            iArr3[i2] = (int) j18;
            int i5 = i4 + 2;
            long j19 = (j15 * j4) + (((long) iArr3[i5]) & 4294967295L) + (j18 >>> 32);
            iArr3[i5] = (int) j19;
            int i6 = i4 + 3;
            long j20 = (j15 * j5) + (((long) iArr3[i6]) & 4294967295L) + (j19 >>> 32);
            iArr3[i6] = (int) j20;
            int i7 = i4 + 4;
            long j21 = (j15 * j17) + (((long) iArr3[i7]) & 4294967295L) + (j20 >>> 32);
            iArr3[i7] = (int) j21;
            int i8 = i4 + 5;
            long j22 = (j15 * j7) + (((long) iArr3[i8]) & 4294967295L) + (j21 >>> 32);
            iArr3[i8] = (int) j22;
            iArr3[i4 + 6] = (int) (j22 >>> 32);
            j6 = j17;
            i3 = 6;
        }
    }

    public static int Z(int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = 0;
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr2[5]) & 4294967295L;
        long j8 = 0;
        while (i2 < 6) {
            long j9 = j2;
            int i3 = i2;
            long j10 = ((long) iArr[i2]) & 4294967295L;
            long j11 = (((long) iArr3[i3]) & 4294967295L) + (j10 * j9);
            iArr3[i3] = (int) j11;
            int i4 = i3 + 1;
            long j12 = (j10 * j3) + (((long) iArr3[i4]) & 4294967295L) + (j11 >>> 32);
            iArr3[i4] = (int) j12;
            int i5 = i3 + 2;
            long j13 = (j10 * j4) + (((long) iArr3[i5]) & 4294967295L) + (j12 >>> 32);
            iArr3[i5] = (int) j13;
            int i6 = i3 + 3;
            long j14 = (j10 * j5) + (((long) iArr3[i6]) & 4294967295L) + (j13 >>> 32);
            iArr3[i6] = (int) j14;
            int i7 = i3 + 4;
            long j15 = (j10 * j6) + (((long) iArr3[i7]) & 4294967295L) + (j14 >>> 32);
            iArr3[i7] = (int) j15;
            int i8 = i3 + 5;
            long j16 = (j10 * j7) + (((long) iArr3[i8]) & 4294967295L) + (j15 >>> 32);
            iArr3[i8] = (int) j16;
            int i9 = i3 + 6;
            long j17 = (j16 >>> 32) + (((long) iArr3[i9]) & 4294967295L) + j8;
            iArr3[i9] = (int) j17;
            j8 = j17 >>> 32;
            i2 = i4;
            j2 = j9;
        }
        return (int) j8;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x0148  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e  */
    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x016c  */
    /* JADX WARN: Code duplicated, block: B:121:0x019d  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0127 A[DONT_INVERT] */
    public static final void a(String str, String str2, String str3, String str4, Function0 function0, Function0 function1, boolean z, Function0 function2, Function0 function3, q qVar, m mVar, int i2, int i3) {
        int i4;
        String str5;
        String str6;
        Function0 function4;
        Function0 function5;
        boolean z2;
        int i5;
        Function0 function6;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z3;
        Function0 function7;
        boolean z4;
        Function0 function8;
        q qVar2;
        y1 y1VarW;
        w0 w0Var;
        Function0 function9;
        Function0 function10;
        q qVar3;
        Object objU;
        Object objU2;
        Object objU3;
        str3.getClass();
        str4.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(27353086);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            str5 = str3;
            i4 |= i0Var.g(str5) ? 256 : 128;
        } else {
            str5 = str3;
        }
        if ((i2 & 3072) == 0) {
            str6 = str4;
            i4 |= i0Var.g(str6) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            str6 = str4;
        }
        if ((i2 & 24576) == 0) {
            function4 = function0;
            i4 |= i0Var.i(function4) ? 16384 : 8192;
        } else {
            function4 = function0;
        }
        if ((196608 & i2) == 0) {
            function5 = function1;
            i4 |= i0Var.i(function5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            function5 = function1;
        }
        int i11 = i3 & 64;
        if (i11 == 0) {
            if ((1572864 & i2) == 0) {
                z2 = z;
                i4 |= i0Var.h(z2) ? 1048576 : 524288;
            }
            i5 = i3 & 128;
            if (i5 != 0) {
                if ((12582912 & i2) == 0) {
                    function6 = function2;
                    if (i0Var.i(function6)) {
                        i6 = 8388608;
                    } else {
                        i6 = 4194304;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 256;
                if (i7 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (i0Var.i(function3)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 512;
                if (i9 != 0) {
                    if ((i2 & 805306368) == 0) {
                        if (i0Var.g(qVar)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var.Z(i4 & 1, z3)) {
                        boolean z5 = i11 == 0 ? z2 : false;
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i5 != 0) {
                            objU3 = i0Var.U();
                            if (objU3 == w0Var) {
                                objU3 = new in.swiggy.android.compose.search.screen.m(2);
                                i0Var.t0(objU3);
                            }
                            function9 = (Function0) objU3;
                        } else {
                            function9 = function6;
                        }
                        if (i7 != 0) {
                            objU2 = i0Var.U();
                            if (objU2 == w0Var) {
                                objU2 = new in.swiggy.android.compose.search.screen.m(3);
                                i0Var.t0(objU2);
                            }
                            function10 = (Function0) objU2;
                        } else {
                            function10 = function3;
                        }
                        if (i9 != 0) {
                            qVar3 = n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.compose.search.screen.m(4);
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                        function7 = function10;
                        qVar2 = qVar3;
                        z4 = z5;
                        function8 = function9;
                    } else {
                        i0Var.c0();
                        function7 = function3;
                        z4 = z2;
                        function8 = function6;
                        qVar2 = qVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
                    }
                }
                i4 |= 805306368;
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var.Z(i4 & 1, z3)) {
                    if (i11 == 0) {
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = new in.swiggy.android.compose.search.screen.m(2);
                            i0Var.t0(objU3);
                        }
                        function9 = (Function0) objU3;
                    } else {
                        function9 = function6;
                    }
                    if (i7 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.compose.search.screen.m(3);
                            i0Var.t0(objU2);
                        }
                        function10 = (Function0) objU2;
                    } else {
                        function10 = function3;
                    }
                    if (i9 != 0) {
                        qVar3 = n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.compose.search.screen.m(4);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                    function7 = function10;
                    qVar2 = qVar3;
                    z4 = z5;
                    function8 = function9;
                } else {
                    i0Var.c0();
                    function7 = function3;
                    z4 = z2;
                    function8 = function6;
                    qVar2 = qVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
                }
            }
            i4 |= 12582912;
            function6 = function2;
            i7 = i3 & 256;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (i0Var.i(function3)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (i0Var.g(qVar)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var.Z(i4 & 1, z3)) {
                    if (i11 == 0) {
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = new in.swiggy.android.compose.search.screen.m(2);
                            i0Var.t0(objU3);
                        }
                        function9 = (Function0) objU3;
                    } else {
                        function9 = function6;
                    }
                    if (i7 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.compose.search.screen.m(3);
                            i0Var.t0(objU2);
                        }
                        function10 = (Function0) objU2;
                    } else {
                        function10 = function3;
                    }
                    if (i9 != 0) {
                        qVar3 = n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.compose.search.screen.m(4);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                    function7 = function10;
                    qVar2 = qVar3;
                    z4 = z5;
                    function8 = function9;
                } else {
                    i0Var.c0();
                    function7 = function3;
                    z4 = z2;
                    function8 = function6;
                    qVar2 = qVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i4 & 1, z3)) {
                if (i11 == 0) {
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.android.compose.search.screen.m(2);
                        i0Var.t0(objU3);
                    }
                    function9 = (Function0) objU3;
                } else {
                    function9 = function6;
                }
                if (i7 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.compose.search.screen.m(3);
                        i0Var.t0(objU2);
                    }
                    function10 = (Function0) objU2;
                } else {
                    function10 = function3;
                }
                if (i9 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.compose.search.screen.m(4);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                function7 = function10;
                qVar2 = qVar3;
                z4 = z5;
                function8 = function9;
            } else {
                i0Var.c0();
                function7 = function3;
                z4 = z2;
                function8 = function6;
                qVar2 = qVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
            }
        }
        i4 |= 1572864;
        z2 = z;
        i5 = i3 & 128;
        if (i5 != 0) {
            if ((12582912 & i2) == 0) {
                function6 = function2;
                if (i0Var.i(function6)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i4 |= i6;
            }
            i7 = i3 & 256;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (i0Var.i(function3)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (i0Var.g(qVar)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var.Z(i4 & 1, z3)) {
                    if (i11 == 0) {
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i5 != 0) {
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = new in.swiggy.android.compose.search.screen.m(2);
                            i0Var.t0(objU3);
                        }
                        function9 = (Function0) objU3;
                    } else {
                        function9 = function6;
                    }
                    if (i7 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.compose.search.screen.m(3);
                            i0Var.t0(objU2);
                        }
                        function10 = (Function0) objU2;
                    } else {
                        function10 = function3;
                    }
                    if (i9 != 0) {
                        qVar3 = n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.compose.search.screen.m(4);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                    function7 = function10;
                    qVar2 = qVar3;
                    z4 = z5;
                    function8 = function9;
                } else {
                    i0Var.c0();
                    function7 = function3;
                    z4 = z2;
                    function8 = function6;
                    qVar2 = qVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
                }
            }
            i4 |= 805306368;
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i4 & 1, z3)) {
                if (i11 == 0) {
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.android.compose.search.screen.m(2);
                        i0Var.t0(objU3);
                    }
                    function9 = (Function0) objU3;
                } else {
                    function9 = function6;
                }
                if (i7 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.compose.search.screen.m(3);
                        i0Var.t0(objU2);
                    }
                    function10 = (Function0) objU2;
                } else {
                    function10 = function3;
                }
                if (i9 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.compose.search.screen.m(4);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                function7 = function10;
                qVar2 = qVar3;
                z4 = z5;
                function8 = function9;
            } else {
                i0Var.c0();
                function7 = function3;
                z4 = z2;
                function8 = function6;
                qVar2 = qVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
            }
        }
        i4 |= 12582912;
        function6 = function2;
        i7 = i3 & 256;
        if (i7 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (i0Var.i(function3)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i4 |= i8;
        }
        i9 = i3 & 512;
        if (i9 != 0) {
            if ((i2 & 805306368) == 0) {
                if (i0Var.g(qVar)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i4 & 1, z3)) {
                if (i11 == 0) {
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.android.compose.search.screen.m(2);
                        i0Var.t0(objU3);
                    }
                    function9 = (Function0) objU3;
                } else {
                    function9 = function6;
                }
                if (i7 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.compose.search.screen.m(3);
                        i0Var.t0(objU2);
                    }
                    function10 = (Function0) objU2;
                } else {
                    function10 = function3;
                }
                if (i9 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar;
                }
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.compose.search.screen.m(4);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
                function7 = function10;
                qVar2 = qVar3;
                z4 = z5;
                function8 = function9;
            } else {
                i0Var.c0();
                function7 = function3;
                z4 = z2;
                function8 = function6;
                qVar2 = qVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
            }
        }
        i4 |= 805306368;
        if ((i4 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var.Z(i4 & 1, z3)) {
            if (i11 == 0) {
            }
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i5 != 0) {
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new in.swiggy.android.compose.search.screen.m(2);
                    i0Var.t0(objU3);
                }
                function9 = (Function0) objU3;
            } else {
                function9 = function6;
            }
            if (i7 != 0) {
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.compose.search.screen.m(3);
                    i0Var.t0(objU2);
                }
                function10 = (Function0) objU2;
            } else {
                function10 = function3;
            }
            if (i9 != 0) {
                qVar3 = n.b;
            } else {
                qVar3 = qVar;
            }
            objU = i0Var.U();
            if (objU == w0Var) {
                objU = new in.swiggy.android.compose.search.screen.m(4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(600951253, new r(function10, str2, qVar3, str, z5, function9, str6, function5, str5, function4), i0Var), i0Var, 390, 2);
            function7 = function10;
            qVar2 = qVar3;
            z4 = z5;
            function8 = function9;
        } else {
            i0Var.c0();
            function7 = function3;
            z4 = z2;
            function8 = function6;
            qVar2 = qVar;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(str, str2, str3, str4, function0, function1, z4, function8, function7, qVar2, i2, i3);
        }
    }

    public static final h1 a0(ObservableField observableField, m mVar) {
        Object objE = observableField.e();
        if (objE == null) {
            objE = "";
        }
        i0 i0Var = (i0) mVar;
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = t.p(objE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        boolean zI = i0Var.i(observableField);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new h(observableField, h1Var, 0);
            i0Var.t0(objU2);
        }
        j.e(observableField, (Function1) objU2, i0Var);
        return h1Var;
    }

    public static final void b(in.swiggy.android.widget.restaurant.highlights.compose.kit.c cVar, e eVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1847548012);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(eVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(12.0f);
            n nVar = n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(n2.s(nVar, 160.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i iVar = new i(context);
            iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.b, false, false, false, false);
            in.swiggy.android.utils.toolargetool.d.V(iVar, ImageBucket.MODERATE_HIGH);
            iVar.d(true);
            coil.compose.l.a(iVar.b(), null, n2.o(nVar, 12.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
            n1.a(i0Var, n2.s(nVar, 8.0f));
            x.g(cVar.f77277a, eVar.f77296k, eVar.f77295j, n2.s(nVar, 128.0f), 3, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(cVar, eVar, i2, 12);
        }
    }

    public static coil3.network.m b0(k0 k0Var) {
        int i2 = Integer.parseInt(k0Var.z(Long.MAX_VALUE));
        long j2 = Long.parseLong(k0Var.z(Long.MAX_VALUE));
        long j3 = Long.parseLong(k0Var.z(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i3 = Integer.parseInt(k0Var.z(Long.MAX_VALUE));
        for (int i4 = 0; i4 < i3; i4++) {
            String strZ = k0Var.z(Long.MAX_VALUE);
            int iQ = StringsKt.Q(strZ, ':', 0, 6);
            if (iQ == -1) {
                kotlinx.io.a.q("Unexpected header: ".concat(strZ));
                return null;
            }
            String string = StringsKt.u0(strZ.substring(0, iQ)).toString();
            String strSubstring = strZ.substring(iQ + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new coil3.network.m(i2, j2, j3, new coil3.network.k(p0.o(linkedHashMap)), null, null);
    }

    public static final Uri c(String str) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        return uri;
    }

    public static void c0(File file) {
        File[] fileArrListFiles;
        try {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    c0(file2);
                }
            }
            if (file.getName().contains("MixpanelAPI.Images.") || file.getName().contains("MP_IMG_")) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static final androidx.compose.ui.graphics.n d() {
        return new androidx.compose.ui.graphics.n(new PathMeasure());
    }

    public static void d0(Runnable runnable) {
        if (R()) {
            runnable.run();
        } else {
            in.swiggy.android.feature.logout.a.o(new Handler(Looper.getMainLooper()).post(runnable), "Unable to post to main thread");
        }
    }

    public static final void e(in.swiggy.android.widget.grid.restaurant.collection.item.compose.p pVar, m mVar, int i2) {
        int i3;
        long jL;
        ConfigurableRatingType configurableRatingType = pVar.f72912d;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-54764510);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(pVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i2 & 48;
        n nVar = n.b;
        if (i4 == 0) {
            i3 |= i0Var.g(nVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            RatingAssetBracket ratingAssetBracket = pVar.b;
            int[] iArr = o.b;
            if (iArr[configurableRatingType.ordinal()] == 1) {
                i0Var.j0(-1089079116);
                jL = a0.c(0.1f, L(ratingAssetBracket, i0Var), 14);
                i0Var.s(false);
            } else {
                i0Var.j0(-1089077974);
                jL = L(ratingAssetBracket, i0Var);
                i0Var.s(false);
            }
            TextColor textColor = iArr[configurableRatingType.ordinal()] == 1 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.b(4.0f)), jL, androidx.compose.ui.graphics.i0.b), 8.0f, 3.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            x.g("★", textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 54, 0, 8184);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            x.g(pVar.f72910a, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.n(pVar, i2, 0);
        }
    }

    public static final void e0(PopupWindow popupWindow, View view, int i2, int i3) {
        popupWindow.getClass();
        view.getClass();
        if (!view.isAttachedToWindow() || view.getWindowToken() == null) {
            return;
        }
        try {
            popupWindow.showAsDropDown(view, i2, i3);
        } catch (WindowManager.BadTokenException unused) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        } catch (IllegalStateException unused2) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        }
    }

    public static final void f(in.swiggy.android.widget.grid.restaurant.collection.item.compose.p pVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(762024596);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i2 & 48;
        n nVar = n.b;
        if (i5 == 0) {
            i3 |= i0Var.g(nVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            float f2 = pVar.f72913e;
            RatingAssetBracket ratingAssetBracket = pVar.b;
            q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(nVar, f2), androidx.compose.foundation.shape.g.f4514a), in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracket, i0Var), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.instamart_widgets.di.b.H(ratingAssetBracket), i0Var, 0), null, androidx.compose.foundation.layout.k.j(n2.o(nVar, 16.0f), in.swiggy.android.instamart_widgets.di.b.J(ratingAssetBracket)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.n(pVar, i2, i4);
        }
    }

    public static final void f0(PopupWindow popupWindow, View view, int i2, int i3) {
        popupWindow.getClass();
        view.getClass();
        if (!view.isAttachedToWindow() || view.getWindowToken() == null) {
            return;
        }
        try {
            popupWindow.showAtLocation(view, 0, i2, i3);
        } catch (WindowManager.BadTokenException unused) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        } catch (IllegalStateException unused2) {
            if (popupWindow.isShowing()) {
                popupWindow.dismiss();
            }
        }
    }

    public static final void g(in.swiggy.android.widget.grid.restaurant.collection.item.compose.p pVar, m mVar, int i2) {
        int i3;
        int i4;
        float f2 = pVar.f72913e;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1896077447);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i2 & 48;
        n nVar = n.b;
        if (i5 == 0) {
            i3 |= i0Var.g(nVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.o(nVar, f2), androidx.compose.foundation.shape.g.b(f2 / 2.0f)), L(pVar.b, i0Var), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i4 = 1;
            x.g("★", TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8184);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.n(pVar, i2, i4);
        }
    }

    public static void g0(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        int i2 = 12;
        int i3 = 0;
        int i4 = 5;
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
                long jB10 = j4.b(j29, j22, jB9 >>> 32, j33);
                long j35 = j32 + (jB10 >>> 32);
                int i15 = (int) jB7;
                iArr2[6] = (i15 << 1) | i14;
                int i16 = (int) jB8;
                iArr2[7] = (i15 >>> 31) | (i16 << 1);
                int i17 = i16 >>> 31;
                int i18 = (int) jB9;
                iArr2[8] = i17 | (i18 << 1);
                int i19 = i18 >>> 31;
                int i20 = (int) jB10;
                iArr2[9] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                int i22 = (int) j35;
                iArr2[10] = i21 | (i22 << 1);
                iArr2[11] = ((iArr2[11] + ((int) (j35 >>> 32))) << 1) | (i22 >>> 31);
                return;
            }
            i4 = i5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public static final void h(e eVar, q qVar, m mVar, int i2) {
        e eVar2;
        int i3;
        Object obj;
        i0 i0Var;
        l2 l2Var;
        float f2;
        n nVar;
        androidx.compose.foundation.layout.d dVar;
        Function2 function2;
        Function1 function1;
        Function2 function3;
        Function2 function4;
        ?? r1;
        i0 i0Var2;
        androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1109122378);
        int i4 = i2 | (i0Var3.g(eVar) ? 4 : 2) | 48;
        if (i0Var3.Z(i4 & 1, (i4 & 19) != 18)) {
            l2 l2VarF = f2.f(i0Var3);
            int i5 = eVar.f77293h;
            if (i5 <= 0) {
                i5 = 1;
            }
            n nVar2 = n.b;
            q qVarE = n2.e(nVar2, 1.0f);
            i0Var3.j0(468356887);
            w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var3.s(false);
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar3, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var3, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var3, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var3, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var3, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var3, qVarD, function9);
            if (eVar.f77292g) {
                i0Var3.j0(-1261689660);
                l2Var = l2VarF;
                f2 = 16.0f;
                n nVar3 = nVar2;
                dVar = dVar2;
                function2 = function6;
                function1 = function8;
                function3 = function7;
                function4 = function9;
                r1 = 0;
                x.g(eVar.f77289d, eVar.f77291f, eVar.f77290e, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar2, 1.0f)), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600512, 0, 8096);
                i0 i0Var4 = i0Var3;
                com.swiggy.gandalf.widgets.v2.h.D(nVar3, 16.0f, i0Var4, false);
                nVar = nVar3;
                i0Var2 = i0Var4;
            } else {
                l2Var = l2VarF;
                f2 = 16.0f;
                nVar = nVar2;
                dVar = dVar2;
                function2 = function6;
                function1 = function8;
                function3 = function7;
                function4 = function9;
                r1 = 0;
                i0Var3.j0(-1264767774);
                i0Var3.s(false);
                i0Var2 = i0Var3;
            }
            l2 l2Var2 = l2Var;
            q qVarM = androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, f2.g(nVar, l2Var2, r1));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, r1);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, i2VarA, function5);
            j.r(i0Var2, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var2, function3, i0Var2, function1);
            j.r(i0Var2, qVarD2, function4);
            i0Var2.j0(1853775948);
            eVar2 = eVar;
            for (List list : CollectionsKt.M(eVar2.f77294i, i5)) {
                q qVarS = n2.s(nVar, 160.0f);
                androidx.compose.ui.e eVar4 = eVar3;
                androidx.compose.foundation.layout.d dVar3 = dVar;
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar3, eVar4, i0Var2, r1);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarS);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function10 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function10);
                } else {
                    i0Var2.w0();
                }
                j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                i0Var2.j0(206399269);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b((in.swiggy.android.widget.restaurant.highlights.compose.kit.c) it.next(), eVar2, i0Var2, (i4 << 3) & 112);
                }
                i0Var2.s(r1);
                i0Var2.s(true);
                eVar3 = eVar4;
                dVar = dVar3;
            }
            i3 = 1;
            i0Var2.s(r1);
            i0Var2.s(true);
            n1.a(i0Var2, n2.g(nVar, 4.0f));
            j(l2Var2, i0Var2, r1);
            i0Var2.s(true);
            obj = nVar;
            i0Var = i0Var2;
        } else {
            eVar2 = eVar;
            i3 = 1;
            i0Var3.c0();
            obj = qVar;
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(eVar2, obj, i2, i3);
        }
    }

    public static int h0(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j7 >> 32);
    }

    public static final void i(in.swiggy.android.widget.grid.restaurant.collection.item.compose.p pVar, q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1104530940);
        int i3 = (i0Var.g(pVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = o.f72909a[pVar.f72911c.ordinal()];
            if (i4 == 1) {
                i0Var.j0(1336974093);
                f(pVar, i0Var, i3 & 126);
                i0Var.s(false);
            } else if (i4 != 2) {
                i0Var.j0(1337136719);
                e(pVar, i0Var, i3 & 126);
                i0Var.s(false);
            } else {
                i0Var.j0(1337066225);
                g(pVar, i0Var, i3 & 126);
                i0Var.s(false);
            }
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(pVar, qVar, i2, 11);
        }
    }

    public static void i0(int i2, int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[i2]) & 4294967295L) - (((long) iArr2[i3]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr[i2 + 1]) & 4294967295L) - (((long) iArr2[i3 + 1]) & 4294967295L)) + (j2 >> 32);
        iArr3[1] = (int) j3;
        long j4 = ((((long) iArr[i2 + 2]) & 4294967295L) - (((long) iArr2[i3 + 2]) & 4294967295L)) + (j3 >> 32);
        iArr3[2] = (int) j4;
        long j5 = ((((long) iArr[i2 + 3]) & 4294967295L) - (((long) iArr2[i3 + 3]) & 4294967295L)) + (j4 >> 32);
        iArr3[3] = (int) j5;
        long j6 = ((((long) iArr[i2 + 4]) & 4294967295L) - (((long) iArr2[i3 + 4]) & 4294967295L)) + (j5 >> 32);
        iArr3[4] = (int) j6;
        iArr3[5] = (int) (((((long) iArr[i2 + 5]) & 4294967295L) - (((long) iArr2[i3 + 5]) & 4294967295L)) + (j6 >> 32));
    }

    public static final void j(l2 l2Var, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(376502245);
        int i3 = (i0Var.g(l2Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            z2.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(n.b, 1.0f)), null, false, androidx.compose.runtime.internal.g.d(158115407, new in.swiggy.android.dogallery.ui.gallery.tab.a(l2Var, 23), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(l2Var, i2, 20);
        }
    }

    public static void j0(int[] iArr, int[] iArr2) {
        long j2 = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j2;
        long j3 = ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j2 >> 32);
        iArr2[1] = (int) j3;
        long j4 = ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j3 >> 32);
        iArr2[2] = (int) j4;
        long j5 = ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j4 >> 32);
        iArr2[3] = (int) j5;
        long j6 = ((((long) iArr2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) + (j5 >> 32);
        iArr2[4] = (int) j6;
        iArr2[5] = (int) (((((long) iArr2[5]) & 4294967295L) - (4294967295L & ((long) iArr[5]))) + (j6 >> 32));
    }

    public static final void k(q qVar, in.swiggy.address.searchLocation.sources.data.k kVar, ItemBackground itemBackground, Function1 function1, m mVar, int i2) {
        int i3;
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2013786794);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(kVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(itemBackground == null ? -1 : itemBackground.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? 2048 : 1024;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(s.f37745a));
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = ((i3 & 7168) == 2048) | i0Var.i(view) | ((i3 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.gestures.h(15, view, function1, kVar);
                i0Var.t0(objU2);
            }
            in.swiggy.android.feature.fingerprint.e.i(androidx.compose.foundation.p.i(qVar, lVar, null, false, null, null, (Function0) objU2, 28), itemBackground, androidx.compose.runtime.internal.g.d(-546716450, new in.swiggy.address.searchLocation.ui.k(zF, i4), i0Var), i0Var, ((i3 >> 3) & 112) | 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 4, qVar, kVar, itemBackground, function1);
        }
    }

    public static BigInteger k0(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            if (i3 != 0) {
                u.B(i3, bArr, (5 - i2) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int l(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j7 >>> 32);
    }

    public static BigInteger l0(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i2 = 0; i2 < 3; i2++) {
            long j2 = jArr[i2];
            if (j2 != 0) {
                u.T(j2, bArr, (2 - i2) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int m(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j7 >>> 32);
    }

    public static final ExtractedText m0(y yVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = yVar.f8540a.b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j2 = yVar.b;
        extractedText.selectionStart = a1.f(j2);
        extractedText.selectionEnd = a1.e(j2);
        extractedText.flags = !StringsKt.L(yVar.f8540a.b, '\n') ? 1 : 0;
        return extractedText;
    }

    public static void n(SpannableStringBuilder spannableStringBuilder, Object obj, int i2, int i3) {
        for (Object obj2 : spannableStringBuilder.getSpans(i2, i3, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i2 && spannableStringBuilder.getSpanEnd(obj2) == i3 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i2, i3, 33);
    }

    public static final void n0(View view, boolean z) {
        view.getClass();
        if (z) {
            view.animate().alpha(1.0f).setDuration(300L).setListener(new in.swiggy.android.food.utils.c(view, 9)).getClass();
        } else {
            view.setVisibility(0);
        }
    }

    public static int o(int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        long j2 = (((long) iArr[i2]) & 4294967295L) + (((long) iArr2[i3]) & 4294967295L) + (((long) i4) & 4294967295L);
        iArr2[i3] = (int) j2;
        int i5 = i3 + 1;
        long j3 = (((long) iArr[i2 + 1]) & 4294967295L) + (((long) iArr2[i5]) & 4294967295L) + (j2 >>> 32);
        iArr2[i5] = (int) j3;
        int i6 = i3 + 2;
        long j4 = (((long) iArr[i2 + 2]) & 4294967295L) + (((long) iArr2[i6]) & 4294967295L) + (j3 >>> 32);
        iArr2[i6] = (int) j4;
        int i7 = i3 + 3;
        long j5 = (((long) iArr[i2 + 3]) & 4294967295L) + (((long) iArr2[i7]) & 4294967295L) + (j4 >>> 32);
        iArr2[i7] = (int) j5;
        int i8 = i3 + 4;
        long j6 = (((long) iArr[i2 + 4]) & 4294967295L) + (((long) iArr2[i8]) & 4294967295L) + (j5 >>> 32);
        iArr2[i8] = (int) j6;
        int i9 = i3 + 5;
        long j7 = (((long) iArr[i2 + 5]) & 4294967295L) + (4294967295L & ((long) iArr2[i9])) + (j6 >>> 32);
        iArr2[i9] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static void o0(coil3.network.m mVar, okio.i0 i0Var) {
        i0Var.e0(mVar.f13760a);
        i0Var.writeByte(10);
        i0Var.e0(mVar.b);
        i0Var.writeByte(10);
        i0Var.e0(mVar.f13761c);
        i0Var.writeByte(10);
        Set<Map.Entry> setEntrySet = mVar.f13762d.f13737a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        i0Var.e0(size);
        i0Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                i0Var.L((String) entry.getKey());
                i0Var.L(":");
                i0Var.L(str);
                i0Var.writeByte(10);
            }
        }
    }

    public static int p(int[] iArr, int[] iArr2) {
        long j2 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[12]) & 4294967295L);
        int i2 = (int) j2;
        iArr[6] = i2;
        iArr2[12] = i2;
        long j3 = (((long) iArr[7]) & 4294967295L) + (((long) iArr2[13]) & 4294967295L) + (j2 >>> 32);
        int i3 = (int) j3;
        iArr[7] = i3;
        iArr2[13] = i3;
        long j4 = (((long) iArr[8]) & 4294967295L) + (((long) iArr2[14]) & 4294967295L) + (j3 >>> 32);
        int i4 = (int) j4;
        iArr[8] = i4;
        iArr2[14] = i4;
        long j5 = (((long) iArr[9]) & 4294967295L) + (((long) iArr2[15]) & 4294967295L) + (j4 >>> 32);
        int i5 = (int) j5;
        iArr[9] = i5;
        iArr2[15] = i5;
        long j6 = (((long) iArr[10]) & 4294967295L) + (((long) iArr2[16]) & 4294967295L) + (j5 >>> 32);
        int i6 = (int) j6;
        iArr[10] = i6;
        iArr2[16] = i6;
        long j7 = (((long) iArr[11]) & 4294967295L) + (4294967295L & ((long) iArr2[17])) + (j6 >>> 32);
        int i7 = (int) j7;
        iArr[11] = i7;
        iArr2[17] = i7;
        return (int) (j7 >>> 32);
    }

    public static final void q(io.ktor.util.i iVar, io.ktor.util.i iVar2) {
        iVar.getClass();
        iVar2.getClass();
        for (Map.Entry entry : iVar2.a()) {
            iVar.b((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static final q r(q qVar, ArrowPosition arrowPosition, ArrowDirection arrowDirection, boolean z, long j2, long j3, float f2, float f3) {
        qVar.getClass();
        arrowPosition.getClass();
        arrowDirection.getClass();
        ArrowDirection arrowDirection2 = ArrowDirection.WEST;
        float fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fA2 = arrowDirection == arrowDirection2 ? androidx.compose.ui.unit.i.a(j2) : 0.0f;
        float fA3 = arrowDirection == ArrowDirection.NORTH ? androidx.compose.ui.unit.i.a(j2) : 0.0f;
        float fA4 = arrowDirection == ArrowDirection.EAST ? androidx.compose.ui.unit.i.a(j2) : 0.0f;
        if (arrowDirection == ArrowDirection.SOUTH) {
            fA = androidx.compose.ui.unit.i.a(j2);
        }
        return z ? androidx.compose.ui.draw.h.b(androidx.compose.foundation.layout.k.n(qVar, fA2, fA3, fA4, fA), new in.swiggy.android.dls.compose.tooltip.f(j3, f2, arrowPosition, arrowDirection, j2, f3, 0)) : androidx.compose.ui.draw.h.b(qVar, new in.swiggy.android.dls.compose.tooltip.g(j3, f2, 0));
    }

    public static q s(q qVar, ArrowPosition arrowPosition, ArrowDirection arrowDirection, long j2, long j3, float f2) {
        return r(qVar, arrowPosition, arrowDirection, true, j2, j3, f2, 16.0f);
    }

    public static final void t(SwiggyCommonRecyclerView swiggyCommonRecyclerView, in.swiggy.android.discovery.pageviewmodels.i0 i0Var, boolean z, boolean z2) {
        Object next;
        Object next2;
        View view;
        swiggyCommonRecyclerView.getClass();
        i0Var.getClass();
        View viewFindViewWithTag = swiggyCommonRecyclerView.getRootView().findViewWithTag(i0Var.f42227c);
        LinearLayout linearLayout = viewFindViewWithTag instanceof LinearLayout ? (LinearLayout) viewFindViewWithTag : null;
        if (z && linearLayout != null) {
            linearLayout.removeAllViews();
            linearLayout.requestLayout();
        }
        if (z2 && linearLayout != null) {
            ArrayList arrayList = i0Var.n;
            int childCount = linearLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                Object tag = linearLayout.getChildAt(i2).getTag();
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        in.swiggy.android.discovery.pageviewmodels.j0 j0Var = (in.swiggy.android.discovery.pageviewmodels.j0) next;
                        Integer numM = i0Var.m(j0Var.f42240a, j0Var.b, j0Var.f42241c);
                        if (numM != null && numM.intValue() == iIntValue) {
                            break;
                        }
                    }
                    in.swiggy.android.discovery.pageviewmodels.j0 j0Var2 = (in.swiggy.android.discovery.pageviewmodels.j0) next;
                    if (j0Var2 != null) {
                        int i3 = j0Var2.f42240a;
                        in.swiggy.android.discovery.pageviewmodels.k0 k0Var = (in.swiggy.android.discovery.pageviewmodels.k0) i0Var.b.invoke(Integer.valueOf(i3));
                        if (k0Var != null) {
                            in.swiggy.android.mvvm.base.a aVar = k0Var.b;
                            in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = k0Var.f42252a;
                            if (aVar2 != null) {
                                int i4 = aVar2.b;
                                Integer num2 = j0Var2.b;
                                if (num2 != null && num2.intValue() == i4 && CollectionsKt.N(in.swiggy.android.discovery.pageviewmodels.i0.t, aVar.getClass())) {
                                    Iterator it2 = arrayList.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = it2.next();
                                    } while (((in.swiggy.android.discovery.pageviewmodels.j0) next2).f42240a != i3);
                                    in.swiggy.android.discovery.pageviewmodels.j0 j0Var3 = (in.swiggy.android.discovery.pageviewmodels.j0) next2;
                                    if (j0Var3 != null) {
                                        j0Var3.f42241c = aVar;
                                    }
                                    ViewGroup viewGroup = (ViewGroup) linearLayout.findViewWithTag(num);
                                    if (viewGroup != null) {
                                        androidx.databinding.z zVarA = androidx.databinding.h.a(viewGroup);
                                        if (aVar instanceof in.swiggy.android.widget.primaryfilters.b) {
                                            ((in.swiggy.android.widget.primaryfilters.b) aVar).M0(i0Var.f42235k);
                                        }
                                        if (zVarA != null) {
                                            zVarA.N(aVar2.f57892a, aVar);
                                        }
                                        if (zVarA != null && (view = zVarA.f10142e) != null) {
                                            view.setTag(i0Var.m(i3, Integer.valueOf(i4), aVar));
                                        }
                                        if (zVarA != null) {
                                            zVarA.j();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        i0Var.p.f(false);
    }

    public static in.swiggy.android.analytics.gtm.c u(in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, String str, in.swiggy.android.docamerapaybill.analytics.a aVar2, String str2) throws JSONException {
        JSONObject jSONObject;
        String str3;
        String screenName = analyticsData.getScreenName();
        String str4 = StringsKt.T(screenName) ? str2 : screenName;
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String context = analyticsData.getContext();
        if (context != null) {
            try {
                jSONObject = StringsKt.T(context) ? new JSONObject() : new JSONObject(context);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
        }
        jSONObject.put("is_v2_config", aVar2.f45379a);
        try {
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str3 = string;
        } catch (Throwable unused2) {
            if (context == null) {
                context = "{}";
            }
            str3 = context;
        }
        Map<String, String> extraData = analyticsData.getExtraData();
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str4, str, value, iIntValue, str3, (extraData == null || extraData.isEmpty()) ? null : extraData);
        cVarS.getClass();
        return cVarS;
    }

    public static void v() {
        in.swiggy.android.feature.logout.a.o(R(), "Not in application's main thread");
    }

    public static final void w(in.swiggy.android.blpathways.viewmodel.c cVar) {
        HashMap map;
        HashMap map2;
        cVar.getClass();
        in.swiggy.android.discovery.utils.j jVar = cVar.q;
        if (jVar != null && (map2 = jVar.f43203h) != null) {
            map2.clear();
        }
        in.swiggy.android.discovery.utils.j jVar2 = cVar.q;
        if (jVar2 != null) {
            jVar2.f43197a.g();
        }
        in.swiggy.android.discovery.utils.j jVar3 = cVar.q;
        if (jVar3 != null && (map = jVar3.f43200e) != null) {
            map.clear();
        }
        in.swiggy.android.discovery.utils.j jVar4 = cVar.q;
        if (jVar4 != null) {
            jVar4.f43208m = null;
        }
        if (jVar4 != null) {
            jVar4.f43205j = null;
        }
        cVar.t = null;
        cVar.s = null;
        cVar.r = true;
        cVar.u = null;
    }

    public static void x(int i2, int[] iArr, int[] iArr2) {
        iArr2[i2] = iArr[0];
        iArr2[i2 + 1] = iArr[1];
        iArr2[i2 + 2] = iArr[2];
        iArr2[i2 + 3] = iArr[3];
        iArr2[i2 + 4] = iArr[4];
        iArr2[i2 + 5] = iArr[5];
    }

    public static void y(int i2, long[] jArr, long[] jArr2) {
        jArr2[i2] = jArr[0];
        jArr2[i2 + 1] = jArr[1];
        jArr2[i2 + 2] = jArr[2];
    }

    public static AnalyticsData z(String str, LinkedHashMap linkedHashMap, in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar, Integer num) {
        String id;
        String strName;
        VegModeSelectType vegModeSelectTypeD;
        str.getClass();
        if (hVar == null || (id = hVar.getId()) == null) {
            id = "";
        }
        String str2 = id;
        int iIntValue = num != null ? num.intValue() : 9999;
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        if (hVar == null || (vegModeSelectTypeD = hVar.d()) == null || (strName = vegModeSelectTypeD.name()) == null) {
            strName = "VEG_MODE_TYPE_INVALID";
        }
        in.swiggy.android.vegmode.c cVar = new in.swiggy.android.vegmode.c(strName);
        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
        rVar2.getClass();
        return new AnalyticsData(str, str2, rVar2.d(in.swiggy.android.vegmode.c.Companion.serializer(), cVar), "impression-global-toggle-filter", "click-global-toggle-filter", Integer.valueOf(iIntValue), null, linkedHashMap, 64, null);
    }

    public abstract String I();

    public abstract String O();
}
