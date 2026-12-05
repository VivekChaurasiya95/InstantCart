package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import android.app.Dialog;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Path;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.s0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import app.rive.runtime.kotlin.core.Loop;
import com.facebook.internal.x;
import com.google.android.exoplayer2.upstream.cache.p;
import com.google.android.play.core.splitinstall.internal.o;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.internal.zzbl;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonObject;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.b6;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.w5;
import com.swiggy.android.dw.schema.properties.x5;
import defpackage.v;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dovoucher.models.VoucherCartMetaData;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuAddon;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuVariant;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItemMeta;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartLocation;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartMetaData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.PosContext;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.RewardsWidget;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.print.data.FileInfo;
import in.swiggy.android.utils.TejasToApiConverter$getOldOrder$$inlined$toClass$1;
import in.swiggy.android.utils.TejasToApiConverter$getOldOrder$$inlined$toClass$2;
import in.swiggy.android.widget.compose.kit.c2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.r;
import kotlin.sequences.q;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h implements androidx.compose.ui.text.android.selection.d, com.google.android.play.core.splitinstall.internal.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f78017a;
    public static p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f78018c;

    public static final in.swiggy.android.feature.landing.analytics.c C(g0 g0Var) {
        String str;
        g0Var.getClass();
        SearchEntryPoint searchEntryPoint = g0Var.n;
        searchEntryPoint.getClass();
        int i2 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
        if (i2 == 1) {
            str = "DO-presearch";
        } else if (i2 == 2) {
            str = "DO-Event-presearch";
        } else if (i2 == 3) {
            str = "store-menu-pre-search-instamart";
        } else if (i2 != 4) {
            str = i2 != 5 ? "presearch" : "presearch-gifting";
        } else {
            str = "irctc_food_screen";
        }
        return new in.swiggy.android.feature.landing.analytics.c(str, 4);
    }

    public static byte[] D(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i2 = inputStream.read(bArr, 0, 4096);
            if (i2 < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public static int E(InputStream inputStream, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 < i3) {
            int i5 = inputStream.read(bArr, i2 + i4, i3 - i4);
            if (i5 < 0) {
                break;
            }
            i4 += i5;
        }
        return i4;
    }

    public static final void F(ConstraintLayout constraintLayout) {
        if (constraintLayout.getRotationY() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && constraintLayout.getPivotX() == constraintLayout.getWidth() / 2 && constraintLayout.getPivotY() == constraintLayout.getHeight() / 2) {
            return;
        }
        constraintLayout.post(new in.swiggy.android.widget.multisizemxn.item.e(constraintLayout, 22));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1 A[PHI: r5
  0x00d1: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v14 java.lang.String), (r5v16 java.lang.String) binds: [B:47:0x00b9, B:51:0x00c3, B:55:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00da  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6 A[PHI: r5
  0x00e6: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v11 java.lang.String) binds: [B:59:0x00d6, B:63:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    public static DineoutMenuCartData G(DinersCartPayLoad dinersCartPayLoad, DinersCartStorageData dinersCartStorageData) {
        List<DigitalMenuCartItem> cartItems;
        List list;
        String restaurantId;
        String restaurantId2;
        String tableId;
        String str;
        String parentOrderId;
        String str2;
        long jCurrentTimeMillis;
        String specialInstructions;
        String specialInstructions2;
        dinersCartPayLoad.getClass();
        CartMetaData cartMetaData = dinersCartPayLoad.getCartMetaData();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        DineoutMenuCartData dineoutMenuCartData = dinersCartStorageData instanceof DineoutMenuCartData ? (DineoutMenuCartData) dinersCartStorageData : null;
        List<DigitalMenuCartItem> cartItems2 = dinersCartPayLoad.getCartItems();
        if (cartItems2 == null || cartItems2.isEmpty()) {
            List<CartItem> items = dinersCartPayLoad.getItems();
            if (items != null) {
                ArrayList arrayList = new ArrayList();
                for (CartItem cartItem : items) {
                    String menuItemId = cartItem.getMenuItemId();
                    String str3 = menuItemId == null ? "" : menuItemId;
                    String menuItemUuid = cartItem.getMenuItemUuid();
                    String str4 = menuItemUuid == null ? "" : menuItemUuid;
                    List<DigitalMenuAddon> addons = cartItem.getAddons();
                    List<DigitalMenuVariant> variants = cartItem.getVariants();
                    Integer quantity = cartItem.getQuantity();
                    arrayList.add(new DigitalMenuCartItem(str3, str4, addons, variants, quantity != null ? quantity.intValue() : 0, cartItem.getInstructions(), (String) null, 64, (DefaultConstructorMarker) null));
                }
                list = arrayList;
            } else {
                cartItems = EmptyList.f87280a;
            }
            if (dinersCartPayLoad.getRestaurantId() != null) {
                restaurantId2 = String.valueOf(dinersCartPayLoad.getRestaurantId().longValue());
            } else {
                if (cartMetaData != null) {
                    restaurantId = cartMetaData.getRestaurantId();
                } else {
                    restaurantId = null;
                }
                if (restaurantId != null) {
                    restaurantId2 = cartMetaData.getRestaurantId();
                } else if (dineoutMenuCartData != null || (restaurantId2 = dineoutMenuCartData.getRestaurantId()) == null) {
                    restaurantId2 = "";
                }
            }
            tableId = dinersCartPayLoad.getTableId();
            if (tableId != null) {
                str = tableId;
            } else {
                if (cartMetaData != null) {
                    tableId = cartMetaData.getTableId();
                } else {
                    tableId = null;
                }
                if (tableId != null) {
                    str = tableId;
                } else {
                    if (dineoutMenuCartData != null) {
                        tableId = dineoutMenuCartData.getTableId();
                    } else {
                        tableId = null;
                    }
                    if (tableId == null) {
                        str = "";
                    } else {
                        str = tableId;
                    }
                }
            }
            parentOrderId = dinersCartPayLoad.getParentOrderId();
            if (parentOrderId != null) {
                str2 = parentOrderId;
            } else {
                if (dineoutMenuCartData != null) {
                    parentOrderId = dineoutMenuCartData.getParentOrderId();
                } else {
                    parentOrderId = null;
                }
                if (parentOrderId == null) {
                    str2 = "";
                } else {
                    str2 = parentOrderId;
                }
            }
            String str5 = restaurantId2;
            if (cartMetaData != null) {
                jCurrentTimeMillis = cartMetaData.getRequestTimestamp();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            }
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            specialInstructions = dinersCartPayLoad.getSpecialInstructions();
            if (specialInstructions == null) {
                specialInstructions2 = specialInstructions;
            } else if (dineoutMenuCartData != null) {
                specialInstructions2 = dineoutMenuCartData.getSpecialInstructions();
            } else {
                specialInstructions2 = null;
            }
            return new DineoutMenuCartData(str5, "DIGITAL_MENU", (String) null, (Map) null, list, jCurrentTimeMillis2, lValueOf, str, (String) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (String) null, str2, specialInstructions2, 1804, (DefaultConstructorMarker) null);
        }
        cartItems = dinersCartPayLoad.getCartItems();
        list = cartItems;
        if (dinersCartPayLoad.getRestaurantId() != null) {
            restaurantId2 = String.valueOf(dinersCartPayLoad.getRestaurantId().longValue());
        } else {
            if (cartMetaData != null) {
                restaurantId = cartMetaData.getRestaurantId();
            } else {
                restaurantId = null;
            }
            if (restaurantId != null) {
                restaurantId2 = cartMetaData.getRestaurantId();
            } else if (dineoutMenuCartData != null) {
                restaurantId2 = "";
            } else {
                restaurantId2 = "";
            }
        }
        tableId = dinersCartPayLoad.getTableId();
        if (tableId != null) {
            str = tableId;
        } else {
            if (cartMetaData != null) {
                tableId = cartMetaData.getTableId();
            } else {
                tableId = null;
            }
            if (tableId != null) {
                str = tableId;
            } else {
                if (dineoutMenuCartData != null) {
                    tableId = dineoutMenuCartData.getTableId();
                } else {
                    tableId = null;
                }
                if (tableId == null) {
                    str = "";
                } else {
                    str = tableId;
                }
            }
        }
        parentOrderId = dinersCartPayLoad.getParentOrderId();
        if (parentOrderId != null) {
            str2 = parentOrderId;
        } else {
            if (dineoutMenuCartData != null) {
                parentOrderId = dineoutMenuCartData.getParentOrderId();
            } else {
                parentOrderId = null;
            }
            if (parentOrderId == null) {
                str2 = "";
            } else {
                str2 = parentOrderId;
            }
        }
        String str6 = restaurantId2;
        if (cartMetaData != null) {
            jCurrentTimeMillis = cartMetaData.getRequestTimestamp();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        }
        Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
        specialInstructions = dinersCartPayLoad.getSpecialInstructions();
        if (specialInstructions == null) {
            specialInstructions2 = specialInstructions;
        } else if (dineoutMenuCartData != null) {
            specialInstructions2 = dineoutMenuCartData.getSpecialInstructions();
        } else {
            specialInstructions2 = null;
        }
        return new DineoutMenuCartData(str6, "DIGITAL_MENU", (String) null, (Map) null, list, jCurrentTimeMillis2, lValueOf2, str, (String) null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (String) null, str2, specialInstructions2, 1804, (DefaultConstructorMarker) null);
    }

    public static DinersCartPayLoad H(EventsTicketCartData eventsTicketCartData, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        Long requestTimeStamp = eventsTicketCartData.getRequestTimeStamp();
        CartMetaData cartMetaData = new CartMetaData(requestTimeStamp != null ? requestTimeStamp.longValue() : System.currentTimeMillis() / 1000, eventsTicketCartData.getRestaurantId(), eventsTicketCartData.getMetaType(), eventsTicketCartData.getDealCategory(), eventsTicketCartData.getTicketCtx(), (PosContext) null, eventsTicketCartData.getCouponCode(), eventsTicketCartData.getTableId(), (String) null, (String) null, Float.valueOf(eventsTicketCartData.getTotalBillAmount()), (String) null, (Float) null, (RewardsWidget) null, (String) null, (String) null, (String) null, (String) null, (String) null, (in.swiggy.android.tejas.feature.common.a) null, 1047328, (DefaultConstructorMarker) null);
        String strM = w.m(eventsTicketCartData.getRestaurantId(), "-", eventsTicketCartData.getEventId());
        String requestType = eventsTicketCartData.getRequestType();
        Map<String, EventsCartItem> selectedTicketInfo = eventsTicketCartData.getSelectedTicketInfo();
        ArrayList arrayList = new ArrayList(selectedTicketInfo.size());
        for (Map.Entry<String, EventsCartItem> entry : selectedTicketInfo.entrySet()) {
            String key = entry.getKey();
            EventsCartItem value = entry.getValue();
            arrayList.add(new CartItem((String) null, eventsTicketCartData.isNativeScreen() ? strM : value.getItemId(), new CartItemMeta(Integer.valueOf(Integer.parseInt(key)), value.getSlot(), (String) null, (Integer) null, (String) null, 28, (DefaultConstructorMarker) null), value.getQuantity(), value.getMin(), value.getMax(), (Boolean) null, eventsTicketCartData.getServiceLine(), (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, (Double) null, (String) null, 130881, (DefaultConstructorMarker) null));
        }
        return new DinersCartPayLoad((String) null, (Boolean) null, cartMetaData, requestType, arrayList, new CartLocation(com.bumptech.glide.e.t(bVar), com.bumptech.glide.e.u(bVar)), (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 262083, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[Catch: all -> 0x005f, TryCatch #2 {all -> 0x005f, blocks: (B:3:0x0006, B:7:0x0032, B:20:0x004b, B:23:0x0057, B:17:0x0042, B:15:0x003e, B:16:0x0041, B:6:0x0025, B:13:0x003c), top: B:36:0x0006, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public static final FileInfo I(Context context, Uri uri) {
        Object failure;
        String string;
        context.getClass();
        uri.getClass();
        try {
            kotlin.k kVar = Result.b;
            String string2 = UUID.randomUUID().toString();
            string2.getClass();
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(columnIndex);
                    cursorQuery.close();
                    if (string == null) {
                        string = uri.getLastPathSegment();
                        if (string == null) {
                            string = "unknown";
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                string = uri.getLastPathSegment();
                if (string == null) {
                    string = "unknown";
                }
            }
            String str = string;
            String type = context.getContentResolver().getType(uri);
            if (type == null) {
                type = Constants.Network.ContentType.OCTET_STREAM;
            }
            failure = new FileInfo(string2, uri, str, type, null, null, null);
        } catch (Throwable th3) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th3);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (FileInfo) failure;
    }

    public static final ArrayList J(Context context, Intent intent) {
        FileInfo fileInfoI;
        FileInfo fileInfoI2;
        context.getClass();
        intent.getClass();
        ArrayList arrayList = new ArrayList();
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            int itemCount = clipData.getItemCount();
            for (int i2 = 0; i2 < itemCount; i2++) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null && (fileInfoI2 = I(context, uri)) != null) {
                    arrayList.add(fileInfoI2);
                }
            }
        } else {
            Uri data = intent.getData();
            if (data != null && (fileInfoI = I(context, data)) != null) {
                arrayList.add(fileInfoI);
            }
        }
        return arrayList;
    }

    public static Loop K(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1321248128) {
                if (iHashCode != -428309366) {
                    if (iHashCode == 3327652 && str.equals("loop")) {
                        return Loop.LOOP;
                    }
                } else if (str.equals("pingPong")) {
                    return Loop.PINGPONG;
                }
            } else if (str.equals("oneShot")) {
                return Loop.ONESHOT;
            }
        }
        return Loop.AUTO;
    }

    public static final LinkedHashMap L(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        kotlin.sequences.a aVarB = q.b(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : aVarB) {
            Object objL = jSONObject.get((String) obj);
            if (objL instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objL;
                IntRange intRangeK = r.k(0, jSONArray.length());
                int iA = o0.a(b0.q(intRangeK, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                Iterator it = intRangeK.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    int iNextInt = ((k0) it).nextInt();
                    linkedHashMap2.put(String.valueOf(iNextInt), jSONArray.get(iNextInt));
                }
                objL = CollectionsKt.E0(L(new JSONObject(linkedHashMap2)).values());
            } else if (objL instanceof JSONObject) {
                objL = L((JSONObject) objL);
            } else if (Intrinsics.e(objL, JSONObject.NULL)) {
                objL = null;
            }
            linkedHashMap.put(obj, objL);
        }
        return linkedHashMap;
    }

    public static EventsTicketCartData M(DinersCartPayLoad dinersCartPayLoad, DinersCartStorageData dinersCartStorageData) {
        String distanceFromRx;
        Float totalBillAmount;
        String tableId;
        String eventId;
        String restaurantId;
        dinersCartPayLoad.getClass();
        CartMetaData cartMetaData = dinersCartPayLoad.getCartMetaData();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<CartItem> items = dinersCartPayLoad.getItems();
        if (items != null) {
            for (CartItem cartItem : items) {
                CartItemMeta meta = cartItem.getMeta();
                String strValueOf = String.valueOf(meta != null ? meta.getVariantId() : null);
                Integer quantity = cartItem.getQuantity();
                Integer min = cartItem.getMin();
                Integer max = cartItem.getMax();
                boolean zE = Intrinsics.e(cartItem.getOutOfStock(), Boolean.TRUE);
                CartItemMeta meta2 = cartItem.getMeta();
                linkedHashMap.put(strValueOf, new EventsCartItem(quantity, min, max, zE, meta2 != null ? meta2.getSlot() : null, cartItem.getItemId()));
            }
        }
        String str = (cartMetaData == null || (restaurantId = cartMetaData.getRestaurantId()) == null) ? "" : restaurantId;
        EventsTicketCartData eventsTicketCartData = dinersCartStorageData instanceof EventsTicketCartData ? (EventsTicketCartData) dinersCartStorageData : null;
        return new EventsTicketCartData(str, (String) null, (String) null, (String) null, cartMetaData != null ? cartMetaData.getTicketCtx() : null, (eventsTicketCartData == null || (eventId = eventsTicketCartData.getEventId()) == null) ? "" : eventId, (String) null, (Map) linkedHashMap, jCurrentTimeMillis, cartMetaData != null ? Long.valueOf(cartMetaData.getRequestTimestamp()) : null, (cartMetaData == null || (tableId = cartMetaData.getTableId()) == null) ? "" : tableId, cartMetaData != null ? cartMetaData.getCouponCode() : null, (cartMetaData == null || (totalBillAmount = cartMetaData.getTotalBillAmount()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : totalBillAmount.floatValue(), (cartMetaData == null || (distanceFromRx = cartMetaData.getDistanceFromRx()) == null) ? "" : distanceFromRx, false, 16462, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StealDealCartData N(DinersCartPayLoad dinersCartPayLoad, DinersCartStorageData dinersCartStorageData, IFeatureFlags iFeatureFlags) {
        ArrayList arrayList;
        String restaurantId;
        dinersCartPayLoad.getClass();
        iFeatureFlags.getClass();
        CartMetaData cartMetaData = dinersCartPayLoad.getCartMetaData();
        List<CartItem> items = dinersCartPayLoad.getItems();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (items != null) {
            List<CartItem> list = items;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            for (CartItem cartItem : list) {
                String voucherId = cartItem.getVoucherId();
                String str = voucherId == null ? "" : voucherId;
                String itemId = cartItem.getItemId();
                String str2 = itemId == null ? "" : itemId;
                String name = cartItem.getName();
                Integer quantity = cartItem.getQuantity();
                int iIntValue = quantity != null ? quantity.intValue() : 0;
                Double saving = cartItem.getSaving();
                arrayList2.add(new VoucherItem(str, str2, name, iIntValue, saving != null ? saving.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, VoucherItemKt.DINEOUT, new VoucherCartMetaData((String) (objArr2 == true ? 1 : 0), 1, (DefaultConstructorMarker) (objArr == true ? 1 : 0))));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        String couponCode = cartMetaData != null ? cartMetaData.getCouponCode() : null;
        Long lValueOf = cartMetaData != null ? Long.valueOf(cartMetaData.getRequestTimestamp()) : null;
        StealDealCartData stealDealCartData = dinersCartStorageData instanceof StealDealCartData ? (StealDealCartData) dinersCartStorageData : null;
        String str3 = (stealDealCartData == null || (restaurantId = stealDealCartData.getRestaurantId()) == null) ? "" : restaurantId;
        Long latestCartCallTimestamp = dinersCartPayLoad.getLatestCartCallTimestamp();
        long jLongValue = latestCartCallTimestamp != null ? latestCartCallTimestamp.longValue() : 0L;
        JsonObject latestCartResponse = dinersCartPayLoad.getLatestCartResponse();
        if (latestCartResponse == null) {
            latestCartResponse = new JsonObject();
        }
        JsonObject jsonObject = latestCartResponse;
        String value = iFeatureFlags.getValue("steal_deal_threshold_ms");
        if (value == null) {
            value = "5000";
        }
        return new StealDealCartData(couponCode, lValueOf, str3, (String) null, (String) null, (String) null, arrayList, jsonObject, Long.valueOf(Long.parseLong(value)), Long.valueOf(jLongValue), (StealDealLocalCartV2) null, 1080, (DefaultConstructorMarker) null);
    }

    public static DinersCartPayLoad O(StealDealCartData stealDealCartData, in.swiggy.koordinates.compass.core.b bVar) {
        ArrayList arrayList;
        bVar.getClass();
        Long requestTimeStamp = stealDealCartData.getRequestTimeStamp();
        CartMetaData cartMetaData = new CartMetaData(requestTimeStamp != null ? requestTimeStamp.longValue() : System.currentTimeMillis() / 1000, "", (String) null, stealDealCartData.getDealCategory(), (TicketContext) null, (PosContext) null, stealDealCartData.getCouponCode(), (String) null, (String) null, (String) null, (Float) null, (String) null, (Float) null, (RewardsWidget) null, (String) null, (String) null, (String) null, (String) null, (String) null, (in.swiggy.android.tejas.feature.common.a) null, 1048500, (DefaultConstructorMarker) null);
        String requestType = stealDealCartData.getRequestType();
        List<VoucherItem> items = stealDealCartData.getItems();
        if (items != null) {
            List<VoucherItem> list = items;
            arrayList = new ArrayList(b0.q(list, 10));
            for (VoucherItem voucherItem : list) {
                String voucherId = voucherItem.getVoucherId();
                double saving = voucherItem.getSaving();
                arrayList.add(new CartItem(voucherId, voucherItem.getItemId(), new CartItemMeta((Integer) null, (Slot) null, (String) null, (Integer) null, (String) null, 31, (DefaultConstructorMarker) null), Integer.valueOf(voucherItem.getQuantity()), (Integer) null, (Integer) null, (Boolean) null, voucherItem.getServiceLine(), (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, Double.valueOf(saving), (String) null, 98160, (DefaultConstructorMarker) null));
            }
        } else {
            arrayList = null;
        }
        return new DinersCartPayLoad("STEAL_DEAL_CART", (Boolean) null, cartMetaData, requestType, arrayList, new CartLocation(com.bumptech.glide.e.t(bVar), com.bumptech.glide.e.u(bVar)), (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 262082, (DefaultConstructorMarker) null);
    }

    public static void P(ClassLoader classLoader, HashSet hashSet, com.google.android.gms.measurement.internal.w wVar) {
        Object[] objArr;
        if (hashSet.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            hashSet2.add(((File) it.next()).getParentFile());
        }
        Field fieldP = o.p(classLoader, "pathList");
        try {
            Object objCast = Object.class.cast(fieldP.get(classLoader));
            int i2 = 13;
            io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(i2, objCast, o.p(objCast, "nativeLibraryDirectories"), List.class);
            synchronized (com.google.android.play.core.splitinstall.l.class) {
                ArrayList arrayList = new ArrayList((Collection) cVar.e0());
                hashSet2.removeAll(arrayList);
                arrayList.addAll(hashSet2);
                cVar.f0(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(hashSet2);
            switch (wVar.f21693a) {
                case 18:
                    objArr = (Object[]) o.k(objCast, "makePathElements", List.class, arrayList3, null, List.class, arrayList2);
                    break;
                default:
                    objArr = (Object[]) o.i(objCast, "makePathElements", Object[].class, List.class, arrayList3);
                    break;
            }
            if (arrayList2.isEmpty()) {
                synchronized (com.google.android.play.core.splitinstall.l.class) {
                    o.a(objCast, Object.class, "nativeLibraryPathElements").h0(Arrays.asList(objArr));
                }
                return;
            }
            zzbh zzbhVar = new zzbh("Error in makePathElements");
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, (IOException) arrayList2.get(i3));
                } catch (Exception unused) {
                }
            }
            throw zzbhVar;
        } catch (Exception e2) {
            String name = fieldP.getName();
            String name2 = classLoader.getClass().getName();
            String name3 = Object.class.getName();
            StringBuilder sbW = w.w("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbW.append(name3);
            throw new zzbl(sbW.toString(), e2);
        }
    }

    public static final void a(in.swiggy.android.accounts.components.data.footer.b bVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-606195457);
        int i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean z = (i3 & 14) == 4;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new com.moengage.richnotification.internal.builder.e(bVar, 28);
                i0Var.t0(objU2);
            }
            x.g(bVar.f29280a, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(androidx.compose.ui.n.b, lVar, null, false, null, null, (Function0) objU2, 28), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(16.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.g0(bVar, i2, 22);
        }
    }

    public static final void b(in.swiggy.android.dls.compose.inputfield.model.a aVar, androidx.compose.ui.q qVar, Function1 function1, Function1 function2, h1 h1Var, androidx.compose.ui.focus.r rVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.focus.r rVar2;
        boolean z2;
        qVar.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(395956200);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | 14352384;
        if ((4793491 & i3) == 4793490 && i0Var.I()) {
            i0Var.c0();
            rVar2 = rVar;
            z2 = z;
        } else {
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = w.d(i0Var);
            }
            rVar2 = (androidx.compose.ui.focus.r) objU;
            i0Var.s(false);
            in.swiggy.android.dls.compose.inputfield.core.o.b(new in.swiggy.android.dls.compose.inputfield.model.n(aVar), qVar, function1, function2, rVar2, h1Var, null, null, i0Var, (i3 & 8176) | 906190848);
            z2 = true;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(aVar, qVar, function1, function2, h1Var, rVar2, z2, i2);
        }
    }

    public static final void d(in.swiggy.android.widget.explore.full.menu.v2.compose.kit.e eVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        eVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1690269616);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            int i5 = i4 & 1022;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            e(eVar, function1, nVar, i0Var, i5);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.explore.full.menu.v2.compose.a(eVar, function1, qVar2, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0309  */
    /* JADX WARN: Code duplicated, block: B:79:0x030d  */
    /* JADX WARN: Code duplicated, block: B:83:0x032a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0342  */
    public static final void e(in.swiggy.android.widget.explore.full.menu.v2.compose.kit.e eVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.explore.full.menu.v2.compose.kit.e eVar2;
        Function0 function0;
        boolean z;
        androidx.compose.ui.n nVar;
        w0 w0Var;
        in.swiggy.android.dls.icon.compose.b bVar;
        Object objU;
        eVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1986714100);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            Object objU2 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var2) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jI = wVar.I();
            androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
            androidx.compose.ui.q qVarG = h2.g(androidx.compose.ui.draw.n.b(qVar.then(in.swiggy.android.widget.compose.kit.e.m(eVar.f71407f, eVar.f71408g, i0Var))), "explore_full_menu_v2:" + eVar.f71404c);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var2) {
                objU3 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(20);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU3);
            String str = eVar.f71405d;
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
            boolean z2 = (i4 & 112) == 32;
            Object objU4 = i0Var.U();
            if (z2 || objU4 == w0Var2) {
                objU4 = new in.swiggy.android.widget.entity.masthead.compose.e(11, function1);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarB, lVar, null, false, str, kVar, (Function0) objU4, 4);
            boolean z3 = (i4 & 14) == 4;
            Object objU5 = i0Var.U();
            if (z3 || objU5 == w0Var2) {
                objU5 = new in.swiggy.android.swiggylynx.webchromeclient.a(eVar, 29);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarI, true, (Function1) objU5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB2);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.explore.full.menu.v2.compose.b.widget_explore_full_menu_v2_background, i0Var, 0);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.foundation.p.a(cVarA0, null, k0Var, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.e eVar3 = androidx.compose.ui.b.n;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarS = n2.s(nVar2, 147.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar3, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarS);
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
            androidx.compose.ui.q qVarG2 = n2.g(n2.s(nVar2, 129.0f), 148.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            in.swiggy.android.widget.explore.full.menu.v2.compose.kit.d dVar = eVar.f71406e;
            if (dVar == null) {
                i0Var.j0(1558556503);
                i0Var.s(false);
                eVar2 = eVar;
                nVar = nVar2;
                z = false;
                function0 = function2;
            } else {
                i0Var.j0(1558556504);
                i0Var.j0(-308830310);
                String str2 = dVar.f71403a;
                in.swiggy.android.dls.imageloading.a aVar = dVar.b;
                i0Var.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var.k(c0.f44682a);
                i0Var.s(false);
                function0 = function2;
                z = false;
                eVar2 = eVar;
                nVar = nVar2;
                in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, k0Var, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 1773952, 16256);
                i0Var = i0Var;
                i0Var.s(false);
                i0Var.s(false);
            }
            i0Var.s(true);
            i0 i0Var2 = i0Var;
            x.g(eVar2.f71405d, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 10.0f, 8.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8064);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.n nVar3 = nVar;
            androidx.compose.ui.q qVarG3 = n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 34.0f), 24.0f);
            boolean zF = i0Var2.f(jI);
            Object objU6 = i0Var2.U();
            if (zF) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU6 == w0Var) {
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarG3, (Function1) objU6);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, z);
                int iHashCode4 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarA);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function6);
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function7);
                bVar = androidx.camera.core.impl.utils.p.f1630d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp);
                    androidx.camera.core.impl.utils.p.f1630d = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                IconColor iconColor = IconColor.COLOR_BACKGROUND_PRIMARY;
                androidx.compose.ui.q qVarO = n2.o(nVar3, 12.0f);
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(21);
                    i0Var2.t0(objU);
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU), iconColor, false, i0Var2, 3504, 16);
                i0Var = i0Var2;
                i0Var.s(true);
                i0Var.s(true);
                n1.a(i0Var, n2.g(n2.s(n1.h(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.f6880c)), 16.0f), 2.0f));
                i0Var.s(true);
            }
            objU6 = new androidx.compose.foundation.text.c(jI, 28);
            i0Var2.t0(objU6);
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.h.a(qVarG3, (Function1) objU6);
            z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar2, z);
            int iHashCode5 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarA2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD4, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM5, function4);
            androidx.activity.a.u(iHashCode5, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function7);
            bVar = androidx.camera.core.impl.utils.p.f1630d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp);
                androidx.camera.core.impl.utils.p.f1630d = bVar;
            }
            in.swiggy.android.dls.icon.compose.b bVar3 = bVar;
            IconColor iconColor2 = IconColor.COLOR_BACKGROUND_PRIMARY;
            androidx.compose.ui.q qVarO2 = n2.o(nVar3, 12.0f);
            objU = i0Var2.U();
            if (objU == w0Var) {
                objU = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(21);
                i0Var2.t0(objU);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU), iconColor2, false, i0Var2, 3504, 16);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
            n1.a(i0Var, n2.g(n2.s(n1.h(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.f6880c)), 16.0f), 2.0f));
            i0Var.s(true);
        } else {
            eVar2 = eVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.explore.full.menu.v2.compose.a(eVar2, function1, qVar, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0276  */
    /* JADX WARN: Code duplicated, block: B:75:0x0281  */
    /* JADX WARN: Code duplicated, block: B:78:0x0293  */
    public static final void f(in.swiggy.android.widget.removefilter.v3.compose.kit.b bVar, androidx.compose.ui.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        w0 w0Var;
        String str;
        boolean zG;
        Object objU;
        bVar.getClass();
        int i3 = bVar.f76762j;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(262571364);
        int i4 = ((i2 & 6) == 0 ? (i0Var2.g(bVar) ? 4 : 2) | i2 : i2) | 48;
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.i(function0) ? 256 : 128;
        }
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int i5 = bVar.o;
            int i6 = bVar.n;
            int i7 = bVar.f76765m;
            int i8 = bVar.f76764l;
            int i9 = bVar.f76763k;
            boolean zE = i0Var2.e(i3) | i0Var2.g(dVar);
            Object objU2 = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zE || objU2 == w0Var2) {
                objU2 = new androidx.compose.ui.unit.g(dVar.n0(i3));
                i0Var2.t0(objU2);
            }
            float f2 = ((androidx.compose.ui.unit.g) objU2).f8729a;
            boolean zE2 = i0Var2.e(i9) | i0Var2.g(dVar);
            Object objU3 = i0Var2.U();
            if (zE2 || objU3 == w0Var2) {
                objU3 = new androidx.compose.ui.unit.g(dVar.n0(i9));
                i0Var2.t0(objU3);
            }
            float f3 = ((androidx.compose.ui.unit.g) objU3).f8729a;
            boolean zE3 = i0Var2.e(i8) | i0Var2.g(dVar);
            Object objU4 = i0Var2.U();
            if (zE3 || objU4 == w0Var2) {
                objU4 = new androidx.compose.ui.unit.g(dVar.n0(i8));
                i0Var2.t0(objU4);
            }
            float f4 = ((androidx.compose.ui.unit.g) objU4).f8729a;
            boolean zE4 = i0Var2.e(i7) | i0Var2.g(dVar);
            Object objU5 = i0Var2.U();
            if (zE4 || objU5 == w0Var2) {
                objU5 = new androidx.compose.ui.unit.g(dVar.n0(i7));
                i0Var2.t0(objU5);
            }
            float f5 = ((androidx.compose.ui.unit.g) objU5).f8729a;
            boolean zE5 = i0Var2.e(i6) | i0Var2.g(dVar);
            Object objU6 = i0Var2.U();
            if (zE5 || objU6 == w0Var2) {
                objU6 = new androidx.compose.ui.unit.g(dVar.n0(i6));
                i0Var2.t0(objU6);
            }
            float f6 = ((androidx.compose.ui.unit.g) objU6).f8729a;
            boolean zE6 = i0Var2.e(i5) | i0Var2.g(dVar);
            Object objU7 = i0Var2.U();
            if (zE6 || objU7 == w0Var2) {
                objU7 = new androidx.compose.ui.unit.g(dVar.n0(i5));
                i0Var2.t0(objU7);
            }
            float f7 = ((androidx.compose.ui.unit.g) objU7).f8729a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "layout_remove_filter_v2"), 1.0f);
            i0Var2.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            long jR0 = wVar.r0();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(qVarE, jR0, u0Var), f2, f3, f4, f5);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 1.0f);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVarG, wVar2.X1(), u0Var), "line_divider"), i0Var2, 0);
            ArrayList<in.swiggy.android.widget.removefilter.v3.compose.kit.a> arrayList = bVar.f76756d;
            boolean zG2 = i0Var2.g(arrayList);
            Object objU8 = i0Var2.U();
            if (zG2) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU8 == w0Var) {
                }
                w0 w0Var3 = w0Var;
                x.d(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "title_text_view"), (androidx.compose.ui.text.h) objU8, bVar.f76758f, bVar.f76760h, 0, null, 0, false, null, null, false, i0Var2, 0, 2032);
                i0Var = i0Var2;
                str = bVar.f76757e;
                if (str == null) {
                    i0Var.j0(1159142320);
                } else {
                    i0Var.j0(1159142321);
                    zG = i0Var.g(str);
                    objU = i0Var.U();
                    if (zG || objU == w0Var3) {
                        objU = new androidx.compose.ui.text.h(str);
                        i0Var.t0(objU);
                    }
                    x.d(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, new androidx.compose.ui.semantics.k(0), null, function0, 11), "cta_text_view"), (androidx.compose.ui.text.h) objU, bVar.f76759g, bVar.f76761i, 0, null, 0, false, null, null, false, i0Var, 0, 2032);
                    i0Var = i0Var;
                }
                i0Var.s(false);
                i0Var.s(true);
                qVar2 = nVar;
            }
            androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
            for (in.swiggy.android.widget.removefilter.v3.compose.kit.a aVar : arrayList) {
                boolean z = aVar.b;
                String str2 = aVar.f76754a;
                if (z) {
                    int i10 = dVar2.i(new s0(0L, 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
                    try {
                        dVar2.c(str2);
                        dVar2.f(i10);
                    } catch (Throwable th) {
                        dVar2.f(i10);
                        throw th;
                    }
                } else {
                    dVar2.c(str2);
                }
            }
            objU8 = dVar2.j();
            i0Var2.t0(objU8);
            w0 w0Var4 = w0Var;
            x.d(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "title_text_view"), (androidx.compose.ui.text.h) objU8, bVar.f76758f, bVar.f76760h, 0, null, 0, false, null, null, false, i0Var2, 0, 2032);
            i0Var = i0Var2;
            str = bVar.f76757e;
            if (str == null) {
                i0Var.j0(1159142320);
            } else {
                i0Var.j0(1159142321);
                zG = i0Var.g(str);
                objU = i0Var.U();
                if (zG) {
                    objU = new androidx.compose.ui.text.h(str);
                    i0Var.t0(objU);
                } else {
                    objU = new androidx.compose.ui.text.h(str);
                    i0Var.t0(objU);
                }
                x.d(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, new androidx.compose.ui.semantics.k(0), null, function0, 11), "cta_text_view"), (androidx.compose.ui.text.h) objU, bVar.f76759g, bVar.f76761i, 0, null, 0, false, null, null, false, i0Var, 0, 2032);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a((c2) bVar, qVar2, (kotlin.f) function0, i2, 17);
        }
    }

    public static final void j(androidx.compose.foundation.text.contextmenu.builder.a aVar, Context context, boolean z, String str, long j2) {
        if (a1.c(j2) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) androidx.compose.foundation.text.contextmenu.b.f4582a.invoke(context);
        if (list.isEmpty()) {
            return;
        }
        aVar.a();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ResolveInfo resolveInfo = (ResolveInfo) list.get(i2);
            org.slf4j.helpers.g.G(aVar, new androidx.compose.foundation.text.contextmenu.data.a(i2), resolveInfo.loadLabel(packageManager).toString(), 0, new androidx.compose.foundation.lazy.staggeredgrid.m(context, resolveInfo, z, str, j2));
        }
        aVar.a();
    }

    public static final void l(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    public static final String m(c6 c6Var) {
        if (c6Var instanceof b6) {
            return ((b6) c6Var).b;
        }
        if (c6Var == null) {
            return null;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static final String o(c3 c3Var) {
        if (c3Var instanceof b3) {
            return ((b3) c3Var).b;
        }
        if (c3Var == null) {
            return null;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static final String p(x5 x5Var) {
        x5Var.getClass();
        if (x5Var instanceof w5) {
            return ((w5) x5Var).b;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static StealDealCartData q(IFeatureFlags iFeatureFlags, String str) {
        iFeatureFlags.getClass();
        if (!Intrinsics.e(str, "STEAL_DEAL_CART")) {
            return null;
        }
        return N(new DinersCartPayLoad((String) null, (Boolean) null, (CartMetaData) null, (String) null, EmptyList.f87280a, (CartLocation) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 262127, (DefaultConstructorMarker) null), null, iFeatureFlags);
    }

    public static final Method r(kotlin.reflect.e eVar, String str) {
        str.getClass();
        if (!(eVar instanceof kotlin.jvm.internal.d)) {
            return null;
        }
        String strN0 = StringsKt.n0(str, '(');
        if (strN0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + eVar + IOUtils.DIR_SEPARATOR_UNIX + str);
        }
        Method[] declaredMethods = ((kotlin.jvm.internal.d) eVar).d().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (Intrinsics.e(method.getName(), strN0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    l(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                l(sb, returnType);
                if (sb.toString().equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    public static final androidx.navigation.q s(Fragment fragment) {
        Dialog dialog;
        Window window;
        fragment.getClass();
        for (Fragment parentFragment = fragment; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof NavHostFragment) {
                return ((NavHostFragment) parentFragment).t1();
            }
            Fragment primaryNavigationFragment = parentFragment.getParentFragmentManager().getPrimaryNavigationFragment();
            if (primaryNavigationFragment instanceof NavHostFragment) {
                return ((NavHostFragment) primaryNavigationFragment).t1();
            }
        }
        View view = fragment.getView();
        if (view != null) {
            return com.google.android.play.core.appupdate.b.V(view);
        }
        DialogFragment dialogFragment = fragment instanceof DialogFragment ? (DialogFragment) fragment : null;
        View decorView = (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null || (window = dialog.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            return com.google.android.play.core.appupdate.b.V(decorView);
        }
        defpackage.e.f(androidx.compose.ui.unit.a.l(fragment, "Fragment ", " does not have a NavController set"));
        return null;
    }

    public static final float t(in.swiggy.android.perfkit.perfprofiling.utils.a aVar) {
        aVar.getClass();
        float fMaxMemory = (Runtime.getRuntime().maxMemory() * 1.0f) / 1048576.0f;
        aVar.c("APPROXIMATE HEAP LIMIT: " + fMaxMemory + " MB");
        return fMaxMemory;
    }

    public static Path u(float f2, float f3, float f4, float f5, float f6, float f7) {
        Path path = new Path();
        path.reset();
        path.arcTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, f4, 180.0f, 90.0f, false);
        float f8 = f3 - f5;
        path.lineTo(f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        path.arcTo(f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f5, 270.0f, 90.0f, false);
        path.lineTo(f3, f2);
        path.arcTo(f3 - f7, f2 - f7, f3, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f, false);
        path.lineTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
        path.arcTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2 - f6, f6, f2, 90.0f, 90.0f, false);
        path.lineTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4);
        path.close();
        return path;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Integer v(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2075644740:
                    if (str.equals("share_v2_size_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_share_variant_2_12dp);
                    }
                    break;
                case -2075644736:
                    if (str.equals("share_v2_size_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_share_variant_2_16dp);
                    }
                    break;
                case -2075644711:
                    if (str.equals("share_v2_size_20")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_share_variant_2_20dp);
                    }
                    break;
                case -2075644707:
                    if (str.equals("share_v2_size_24")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_share_variant_2_24dp);
                    }
                    break;
                case -1650628118:
                    if (str.equals("edit_size_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_outlined_edit_12dp);
                    }
                    break;
                case -1650628114:
                    if (str.equals("edit_size_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_outlined_edit_16dp);
                    }
                    break;
                case -1650628089:
                    if (str.equals("edit_size_20")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_outlined_edit_20dp);
                    }
                    break;
                case -1650628085:
                    if (str.equals("edit_size_24")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_outlined_edit_24dp);
                    }
                    break;
                case -963521028:
                    if (str.equals("tick_filled_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_tick_filled_12dp);
                    }
                    break;
                case -963521024:
                    if (str.equals("tick_filled_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_tick_filled_16dp);
                    }
                    break;
                case -887063406:
                    if (str.equals("info_size_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_ic_info_16dp);
                    }
                    break;
                case -715021275:
                    if (str.equals("help_size_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_help_16dp);
                    }
                    break;
                case -389452601:
                    if (str.equals("clear_dark_filled_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_clear_filled_12dp);
                    }
                    break;
                case -389452597:
                    if (str.equals("clear_dark_filled_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_clear_filled_16dp);
                    }
                    break;
                case -291293348:
                    if (str.equals("undo_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_undo_12dp);
                    }
                    break;
                case -291293344:
                    if (str.equals("undo_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_undo_16dp);
                    }
                    break;
                case -291293319:
                    if (str.equals("undo_20")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_undo_20dp);
                    }
                    break;
                case -291293315:
                    if (str.equals("undo_24")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_undo_24dp);
                    }
                    break;
                case -133085348:
                    if (str.equals("offer_plus_expand_icon")) {
                        return Integer.valueOf(in.swiggy.android.dlsutils.h.dls_ck_expand_icon);
                    }
                    break;
                case 289944794:
                    if (str.equals("chevron_down_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                    }
                    break;
                case 289944798:
                    if (str.equals("chevron_down_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_down_16dp);
                    }
                    break;
                case 289944823:
                    if (str.equals("chevron_down_20")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_down_20dp);
                    }
                    break;
                case 289944827:
                    if (str.equals("chevron_down_24")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_down_24dp);
                    }
                    break;
                case 699804481:
                    if (str.equals("chevron_up_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_up_12dp);
                    }
                    break;
                case 699804485:
                    if (str.equals("chevron_up_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_up_16dp);
                    }
                    break;
                case 699804510:
                    if (str.equals("chevron_up_20")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_chevron_up_20dp);
                    }
                    break;
                case 2002714939:
                    if (str.equals("warning_filled_12")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_12dp);
                    }
                    break;
                case 2002714943:
                    if (str.equals("warning_filled_16")) {
                        return Integer.valueOf(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_16dp);
                    }
                    break;
            }
        }
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1958462421) {
            if (str.equals("new_badge_blck_icon")) {
                return Integer.valueOf(in.swiggy.android.commonsui.ui.h.new_badge_one_blck);
            }
            return null;
        }
        if (iHashCode == 753058202) {
            if (str.equals("call_filled_20")) {
                return Integer.valueOf(in.swiggy.android.commonsui.ui.h.call_filled_high_emphasis_20dp);
            }
            return null;
        }
        if (iHashCode == 1004048276 && str.equals("new_badge_icon")) {
            return Integer.valueOf(in.swiggy.android.commonsui.ui.h.new_badge_v4);
        }
        return null;
    }

    public static final long w(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_size");
                    cursorQuery.moveToFirst();
                    long j2 = cursorQuery.getLong(columnIndex);
                    cursorQuery.close();
                    return j2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(cursorQuery, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public static final Order x(String str) {
        Object objB;
        Object objB2;
        str.getClass();
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
            cVarU.getClass();
            objB = cVarU.b(str, new TejasToApiConverter$getOldOrder$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("Extension", th);
            objB = null;
        }
        in.swiggy.android.tejas.feature.order.legacy.model.Order order = (in.swiggy.android.tejas.feature.order.legacy.model.Order) objB;
        if (order == null) {
            return null;
        }
        try {
            String strJ = order.j();
            try {
                in.swiggy.android.commons.utils.gson.c cVarU2 = kotlin.jvm.internal.m.u();
                cVarU2.getClass();
                objB2 = cVarU2.b(strJ, new TejasToApiConverter$getOldOrder$$inlined$toClass$2().getType());
            } catch (Throwable th2) {
                in.swiggy.android.commons.utils.w.l("Extension", th2);
                objB2 = null;
            }
            return (Order) objB2;
        } catch (Throwable th3) {
            in.swiggy.android.commons.utils.w.l("TejasToApiConverter", th3);
            return null;
        }
    }

    public static final void y(View view, int i2, boolean z) {
        if (z) {
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setListener(new in.swiggy.android.searchcommons.b(view, i2, 4)).getClass();
        } else {
            view.setVisibility(i2);
        }
    }

    public static com.android.volley.i z(Context context) {
        com.android.volley.i iVar = new com.android.volley.i(new com.android.volley.toolbox.d(new com.airbnb.lottie.network.f(context.getApplicationContext(), 6)), new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(new in.swiggy.android.commonsui.ui.fragment.e(16)));
        com.android.volley.b bVar = iVar.f14910i;
        if (bVar != null) {
            bVar.f14890e = true;
            bVar.interrupt();
        }
        for (com.android.volley.d dVar : iVar.f14909h) {
            if (dVar != null) {
                dVar.f14896e = true;
                dVar.interrupt();
            }
        }
        com.android.volley.b bVar2 = new com.android.volley.b(iVar.f14904c, iVar.f14905d, iVar.f14906e, iVar.f14908g);
        iVar.f14910i = bVar2;
        bVar2.start();
        for (int i2 = 0; i2 < iVar.f14909h.length; i2++) {
            com.android.volley.d dVar2 = new com.android.volley.d(iVar.f14905d, iVar.f14907f, iVar.f14906e, iVar.f14908g);
            iVar.f14909h[i2] = dVar2;
            dVar2.start();
        }
        return iVar;
    }

    public abstract int A(int i2);

    public abstract int B(int i2);

    @Override // androidx.compose.ui.text.android.selection.d
    public int g(int i2) {
        int iA = A(i2);
        if (iA == -1 || A(iA) == -1) {
            return -1;
        }
        return iA;
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int i(int i2) {
        return B(i2);
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int k(int i2) {
        return A(i2);
    }

    @Override // androidx.compose.ui.text.android.selection.d
    public int n(int i2) {
        int iB = B(i2);
        if (iB == -1 || B(iB) == -1) {
            return -1;
        }
        return iB;
    }
}
