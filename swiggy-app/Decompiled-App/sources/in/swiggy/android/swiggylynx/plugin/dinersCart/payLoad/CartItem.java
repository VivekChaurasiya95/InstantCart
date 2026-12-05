package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuAddon;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuAddon$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuVariant;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuVariant$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions$$serializer;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b/\b\u0087\b\u0018\u0000 t2\u00020\u0001:\u0002utBÛ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001c\u0010\u001dBÑ\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001c\u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b*\u0010(J\u0012\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003¢\u0006\u0004\b0\u00101J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010HÆ\u0003¢\u0006\u0004\b2\u00101J\u0012\u00103\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010#J\u0012\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b6\u0010(J\u0012\u00107\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010#Jä\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b<\u0010#J\u0010\u0010=\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010@\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b@\u0010AJ'\u0010J\u001a\u00020G2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0001¢\u0006\u0004\bH\u0010IR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010K\u0012\u0004\bM\u0010N\u001a\u0004\bL\u0010#R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010K\u0012\u0004\bP\u0010N\u001a\u0004\bO\u0010#R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010Q\u0012\u0004\bS\u0010N\u001a\u0004\bR\u0010&R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010T\u0012\u0004\bV\u0010N\u001a\u0004\bU\u0010(R\"\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010T\u0012\u0004\bX\u0010N\u001a\u0004\bW\u0010(R\"\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010T\u0012\u0004\bZ\u0010N\u001a\u0004\bY\u0010(R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010[\u0012\u0004\b]\u0010N\u001a\u0004\b\\\u0010,R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010K\u0012\u0004\b_\u0010N\u001a\u0004\b^\u0010#R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010K\u0012\u0004\ba\u0010N\u001a\u0004\b`\u0010#R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010K\u0012\u0004\bc\u0010N\u001a\u0004\bb\u0010#R&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010d\u0012\u0004\bf\u0010N\u001a\u0004\be\u00101R&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010d\u0012\u0004\bh\u0010N\u001a\u0004\bg\u00101R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010i\u0012\u0004\bk\u0010N\u001a\u0004\bj\u00104R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010K\u0012\u0004\bm\u0010N\u001a\u0004\bl\u0010#R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010T\u0012\u0004\bn\u0010N\u001a\u0004\b\u0018\u0010(R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010o\u0012\u0004\bq\u0010N\u001a\u0004\bp\u00108R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010K\u0012\u0004\bs\u0010N\u001a\u0004\br\u0010#¨\u0006v"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", "", "", "voucherId", "itemId", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;", "meta", "", "quantity", "min", "max", "", "outOfStock", "serviceLine", "menuItemId", "menuItemUuid", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuAddon;", "addons", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant;", "variants", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;", "instructions", "name", "isVeg", "", "saving", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "component9", "component10", "component11", "()Ljava/util/List;", "component12", "component13", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;", "component14", "component15", "component16", "()Ljava/lang/Double;", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getVoucherId", "getVoucherId$annotations", "()V", "getItemId", "getItemId$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;", "getMeta", "getMeta$annotations", "Ljava/lang/Integer;", "getQuantity", "getQuantity$annotations", "getMin", "getMin$annotations", "getMax", "getMax$annotations", "Ljava/lang/Boolean;", "getOutOfStock", "getOutOfStock$annotations", "getServiceLine", "getServiceLine$annotations", "getMenuItemId", "getMenuItemId$annotations", "getMenuItemUuid", "getMenuItemUuid$annotations", "Ljava/util/List;", "getAddons", "getAddons$annotations", "getVariants", "getVariants$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;", "getInstructions", "getInstructions$annotations", "getName", "getName$annotations", "isVeg$annotations", "Ljava/lang/Double;", "getSaving", "getSaving$annotations", "getType", "getType$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartItem {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<DigitalMenuAddon> addons;
    private final Instructions instructions;
    private final Integer isVeg;
    private final String itemId;
    private final Integer max;
    private final String menuItemId;
    private final String menuItemUuid;
    private final CartItemMeta meta;
    private final Integer min;
    private final String name;
    private final Boolean outOfStock;
    private final Integer quantity;
    private final Double saving;
    private final String serviceLine;
    private final String type;

    @NotNull
    private final List<DigitalMenuVariant> variants;
    private final String voucherId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CartItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(8)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(9)), null, null, null, null, null};
    }

    public CartItem(String str, String str2, CartItemMeta cartItemMeta, Integer num, Integer num2, Integer num3, Boolean bool, String str3, String str4, String str5, List list, List list2, Instructions instructions, String str6, Integer num4, Double d2, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : cartItemMeta, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : num3, (i2 & 64) != 0 ? null : bool, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? EmptyList.f87280a : list, (i2 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list2, (i2 & 4096) != 0 ? null : instructions, (i2 & 8192) != 0 ? null : str6, (i2 & 16384) != 0 ? null : num4, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : d2, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(DigitalMenuAddon$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(DigitalMenuVariant$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartItem copy$default(CartItem cartItem, String str, String str2, CartItemMeta cartItemMeta, Integer num, Integer num2, Integer num3, Boolean bool, String str3, String str4, String str5, List list, List list2, Instructions instructions, String str6, Integer num4, Double d2, String str7, int i2, Object obj) {
        String str8;
        Double d3;
        String str9 = (i2 & 1) != 0 ? cartItem.voucherId : str;
        String str10 = (i2 & 2) != 0 ? cartItem.itemId : str2;
        CartItemMeta cartItemMeta2 = (i2 & 4) != 0 ? cartItem.meta : cartItemMeta;
        Integer num5 = (i2 & 8) != 0 ? cartItem.quantity : num;
        Integer num6 = (i2 & 16) != 0 ? cartItem.min : num2;
        Integer num7 = (i2 & 32) != 0 ? cartItem.max : num3;
        Boolean bool2 = (i2 & 64) != 0 ? cartItem.outOfStock : bool;
        String str11 = (i2 & 128) != 0 ? cartItem.serviceLine : str3;
        String str12 = (i2 & 256) != 0 ? cartItem.menuItemId : str4;
        String str13 = (i2 & 512) != 0 ? cartItem.menuItemUuid : str5;
        List list3 = (i2 & 1024) != 0 ? cartItem.addons : list;
        List list4 = (i2 & Barcode.FORMAT_PDF417) != 0 ? cartItem.variants : list2;
        Instructions instructions2 = (i2 & 4096) != 0 ? cartItem.instructions : instructions;
        String str14 = (i2 & 8192) != 0 ? cartItem.name : str6;
        String str15 = str9;
        Integer num8 = (i2 & 16384) != 0 ? cartItem.isVeg : num4;
        Double d4 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? cartItem.saving : d2;
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            d3 = d4;
            str8 = cartItem.type;
        } else {
            str8 = str7;
            d3 = d4;
        }
        return cartItem.copy(str15, str10, cartItemMeta2, num5, num6, num7, bool2, str11, str12, str13, list3, list4, instructions2, str14, num8, d3, str8);
    }

    public static /* synthetic */ void getAddons$annotations() {
    }

    public static /* synthetic */ void getInstructions$annotations() {
    }

    public static /* synthetic */ void getItemId$annotations() {
    }

    public static /* synthetic */ void getMax$annotations() {
    }

    public static /* synthetic */ void getMenuItemId$annotations() {
    }

    public static /* synthetic */ void getMenuItemUuid$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getMin$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getOutOfStock$annotations() {
    }

    public static /* synthetic */ void getQuantity$annotations() {
    }

    public static /* synthetic */ void getSaving$annotations() {
    }

    public static /* synthetic */ void getServiceLine$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getVariants$annotations() {
    }

    public static /* synthetic */ void getVoucherId$annotations() {
    }

    public static /* synthetic */ void isVeg$annotations() {
    }

    public static final void write$Self$swiggylynx(CartItem self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.voucherId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.voucherId);
        }
        if (output.o(serialDesc) || self.itemId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.itemId);
        }
        if (output.o(serialDesc) || self.meta != null) {
            output.i(serialDesc, 2, CartItemMeta$$serializer.INSTANCE, self.meta);
        }
        if (output.o(serialDesc) || self.quantity != null) {
            output.i(serialDesc, 3, o0.f88561a, self.quantity);
        }
        if (output.o(serialDesc) || self.min != null) {
            output.i(serialDesc, 4, o0.f88561a, self.min);
        }
        if (output.o(serialDesc) || self.max != null) {
            output.i(serialDesc, 5, o0.f88561a, self.max);
        }
        if (output.o(serialDesc) || self.outOfStock != null) {
            output.i(serialDesc, 6, h.f88527a, self.outOfStock);
        }
        if (output.o(serialDesc) || self.serviceLine != null) {
            output.i(serialDesc, 7, z1.f88597a, self.serviceLine);
        }
        if (output.o(serialDesc) || self.menuItemId != null) {
            output.i(serialDesc, 8, z1.f88597a, self.menuItemId);
        }
        if (output.o(serialDesc) || self.menuItemUuid != null) {
            output.i(serialDesc, 9, z1.f88597a, self.menuItemUuid);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.addons, EmptyList.f87280a)) {
            output.C(serialDesc, 10, lazyArr[10].getF87262a(), self.addons);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.variants, EmptyList.f87280a)) {
            output.C(serialDesc, 11, lazyArr[11].getF87262a(), self.variants);
        }
        if (output.o(serialDesc) || self.instructions != null) {
            output.i(serialDesc, 12, Instructions$$serializer.INSTANCE, self.instructions);
        }
        if (output.o(serialDesc) || self.name != null) {
            output.i(serialDesc, 13, z1.f88597a, self.name);
        }
        if (output.o(serialDesc) || self.isVeg != null) {
            output.i(serialDesc, 14, o0.f88561a, self.isVeg);
        }
        if (output.o(serialDesc) || self.saving != null) {
            output.i(serialDesc, 15, x.f88583a, self.saving);
        }
        if (!output.o(serialDesc) && self.type == null) {
            return;
        }
        output.i(serialDesc, 16, z1.f88597a, self.type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoucherId() {
        return this.voucherId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMenuItemUuid() {
        return this.menuItemUuid;
    }

    @NotNull
    public final List<DigitalMenuAddon> component11() {
        return this.addons;
    }

    @NotNull
    public final List<DigitalMenuVariant> component12() {
        return this.variants;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Instructions getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getIsVeg() {
        return this.isVeg;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getSaving() {
        return this.saving;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CartItemMeta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getOutOfStock() {
        return this.outOfStock;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getServiceLine() {
        return this.serviceLine;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMenuItemId() {
        return this.menuItemId;
    }

    @NotNull
    public final CartItem copy(String voucherId, String itemId, CartItemMeta meta, Integer quantity, Integer min, Integer max, Boolean outOfStock, String serviceLine, String menuItemId, String menuItemUuid, @NotNull List<DigitalMenuAddon> addons, @NotNull List<DigitalMenuVariant> variants, Instructions instructions, String name, Integer isVeg, Double saving, String type) {
        addons.getClass();
        variants.getClass();
        return new CartItem(voucherId, itemId, meta, quantity, min, max, outOfStock, serviceLine, menuItemId, menuItemUuid, addons, variants, instructions, name, isVeg, saving, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartItem)) {
            return false;
        }
        CartItem cartItem = (CartItem) other;
        return Intrinsics.e(this.voucherId, cartItem.voucherId) && Intrinsics.e(this.itemId, cartItem.itemId) && Intrinsics.e(this.meta, cartItem.meta) && Intrinsics.e(this.quantity, cartItem.quantity) && Intrinsics.e(this.min, cartItem.min) && Intrinsics.e(this.max, cartItem.max) && Intrinsics.e(this.outOfStock, cartItem.outOfStock) && Intrinsics.e(this.serviceLine, cartItem.serviceLine) && Intrinsics.e(this.menuItemId, cartItem.menuItemId) && Intrinsics.e(this.menuItemUuid, cartItem.menuItemUuid) && Intrinsics.e(this.addons, cartItem.addons) && Intrinsics.e(this.variants, cartItem.variants) && Intrinsics.e(this.instructions, cartItem.instructions) && Intrinsics.e(this.name, cartItem.name) && Intrinsics.e(this.isVeg, cartItem.isVeg) && Intrinsics.e(this.saving, cartItem.saving) && Intrinsics.e(this.type, cartItem.type);
    }

    @NotNull
    public final List<DigitalMenuAddon> getAddons() {
        return this.addons;
    }

    public final Instructions getInstructions() {
        return this.instructions;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getMax() {
        return this.max;
    }

    public final String getMenuItemId() {
        return this.menuItemId;
    }

    public final String getMenuItemUuid() {
        return this.menuItemUuid;
    }

    public final CartItemMeta getMeta() {
        return this.meta;
    }

    public final Integer getMin() {
        return this.min;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getOutOfStock() {
        return this.outOfStock;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final Double getSaving() {
        return this.saving;
    }

    public final String getServiceLine() {
        return this.serviceLine;
    }

    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<DigitalMenuVariant> getVariants() {
        return this.variants;
    }

    public final String getVoucherId() {
        return this.voucherId;
    }

    public int hashCode() {
        String str = this.voucherId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CartItemMeta cartItemMeta = this.meta;
        int iHashCode3 = (iHashCode2 + (cartItemMeta == null ? 0 : cartItemMeta.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.min;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.max;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.outOfStock;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.serviceLine;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.menuItemId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.menuItemUuid;
        int iD = l.d(l.d((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.addons), 31, this.variants);
        Instructions instructions = this.instructions;
        int iHashCode10 = (iD + (instructions == null ? 0 : instructions.hashCode())) * 31;
        String str6 = this.name;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.isVeg;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d2 = this.saving;
        int iHashCode13 = (iHashCode12 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str7 = this.type;
        return iHashCode13 + (str7 != null ? str7.hashCode() : 0);
    }

    public final Integer isVeg() {
        return this.isVeg;
    }

    @NotNull
    public String toString() {
        String str = this.voucherId;
        String str2 = this.itemId;
        CartItemMeta cartItemMeta = this.meta;
        Integer num = this.quantity;
        Integer num2 = this.min;
        Integer num3 = this.max;
        Boolean bool = this.outOfStock;
        String str3 = this.serviceLine;
        String str4 = this.menuItemId;
        String str5 = this.menuItemUuid;
        List<DigitalMenuAddon> list = this.addons;
        List<DigitalMenuVariant> list2 = this.variants;
        Instructions instructions = this.instructions;
        String str6 = this.name;
        Integer num4 = this.isVeg;
        Double d2 = this.saving;
        String str7 = this.type;
        StringBuilder sbW = w.w("CartItem(voucherId=", str, ", itemId=", str2, ", meta=");
        sbW.append(cartItemMeta);
        sbW.append(", quantity=");
        sbW.append(num);
        sbW.append(", min=");
        a1.A(sbW, num2, ", max=", num3, ", outOfStock=");
        k.A(sbW, bool, ", serviceLine=", str3, ", menuItemId=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", menuItemUuid=", str5, ", addons=");
        com.google.android.gms.internal.ads.a.y(sbW, list, ", variants=", list2, ", instructions=");
        sbW.append(instructions);
        sbW.append(", name=");
        sbW.append(str6);
        sbW.append(", isVeg=");
        sbW.append(num4);
        sbW.append(", saving=");
        sbW.append(d2);
        sbW.append(", type=");
        return l.v(sbW, str7, ")");
    }

    public CartItem() {
        this((String) null, (String) null, (CartItemMeta) null, (Integer) null, (Integer) null, (Integer) null, (Boolean) null, (String) null, (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, (Double) null, (String) null, 131071, (DefaultConstructorMarker) null);
    }

    public CartItem(int i2, String str, String str2, CartItemMeta cartItemMeta, Integer num, Integer num2, Integer num3, Boolean bool, String str3, String str4, String str5, List list, List list2, Instructions instructions, String str6, Integer num4, Double d2, String str7, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.voucherId = null;
        } else {
            this.voucherId = str;
        }
        if ((i2 & 2) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str2;
        }
        if ((i2 & 4) == 0) {
            this.meta = null;
        } else {
            this.meta = cartItemMeta;
        }
        if ((i2 & 8) == 0) {
            this.quantity = null;
        } else {
            this.quantity = num;
        }
        if ((i2 & 16) == 0) {
            this.min = null;
        } else {
            this.min = num2;
        }
        if ((i2 & 32) == 0) {
            this.max = null;
        } else {
            this.max = num3;
        }
        if ((i2 & 64) == 0) {
            this.outOfStock = null;
        } else {
            this.outOfStock = bool;
        }
        if ((i2 & 128) == 0) {
            this.serviceLine = null;
        } else {
            this.serviceLine = str3;
        }
        if ((i2 & 256) == 0) {
            this.menuItemId = null;
        } else {
            this.menuItemId = str4;
        }
        if ((i2 & 512) == 0) {
            this.menuItemUuid = null;
        } else {
            this.menuItemUuid = str5;
        }
        if ((i2 & 1024) == 0) {
            this.addons = EmptyList.f87280a;
        } else {
            this.addons = list;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.variants = EmptyList.f87280a;
        } else {
            this.variants = list2;
        }
        if ((i2 & 4096) == 0) {
            this.instructions = null;
        } else {
            this.instructions = instructions;
        }
        if ((i2 & 8192) == 0) {
            this.name = null;
        } else {
            this.name = str6;
        }
        if ((i2 & 16384) == 0) {
            this.isVeg = null;
        } else {
            this.isVeg = num4;
        }
        if ((32768 & i2) == 0) {
            this.saving = null;
        } else {
            this.saving = d2;
        }
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
            this.type = null;
        } else {
            this.type = str7;
        }
    }

    public CartItem(String str, String str2, CartItemMeta cartItemMeta, Integer num, Integer num2, Integer num3, Boolean bool, String str3, String str4, String str5, @NotNull List<DigitalMenuAddon> list, @NotNull List<DigitalMenuVariant> list2, Instructions instructions, String str6, Integer num4, Double d2, String str7) {
        list.getClass();
        list2.getClass();
        this.voucherId = str;
        this.itemId = str2;
        this.meta = cartItemMeta;
        this.quantity = num;
        this.min = num2;
        this.max = num3;
        this.outOfStock = bool;
        this.serviceLine = str3;
        this.menuItemId = str4;
        this.menuItemUuid = str5;
        this.addons = list;
        this.variants = list2;
        this.instructions = instructions;
        this.name = str6;
        this.isVeg = num4;
        this.saving = d2;
        this.type = str7;
    }
}
