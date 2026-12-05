package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DealTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bH\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bõ\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010)\u001a\u00020(\u0012\b\b\u0002\u0010*\u001a\u00020(\u0012\b\b\u0002\u0010+\u001a\u00020(\u0012\b\b\u0002\u0010,\u001a\u00020(\u0012\b\b\u0002\u0010-\u001a\u00020(\u0012\b\b\u0002\u0010.\u001a\u00020(\u0012\b\b\u0002\u0010/\u001a\u00020(\u0012\b\b\u0002\u00100\u001a\u00020(\u0012\b\b\u0002\u00101\u001a\u00020(\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0003\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0003\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0003\u0012\b\b\u0002\u00109\u001a\u00020\u0003\u0012\b\b\u0002\u0010:\u001a\u00020\u0005\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\f\u0012\b\b\u0002\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010B\u001a\u0004\bH\u0010DR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010B\u001a\u0004\bL\u0010DR\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bM\u0010DR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bN\u0010DR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bO\u0010DR\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\b\u0011\u0010DR\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010B\u001a\u0004\bP\u0010DR\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010B\u001a\u0004\bQ\u0010DR\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010B\u001a\u0004\bR\u0010DR\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010B\u001a\u0004\bS\u0010DR\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010B\u001a\u0004\bT\u0010DR\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010B\u001a\u0004\bU\u0010DR\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010B\u001a\u0004\bV\u0010DR\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010B\u001a\u0004\bW\u0010DR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010B\u001a\u0004\bX\u0010DR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010B\u001a\u0004\b\\\u0010DR\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010B\u001a\u0004\b]\u0010DR\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010^\u001a\u0004\b_\u0010`R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010)\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010d\u001a\u0004\be\u0010fR\u001a\u0010*\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010d\u001a\u0004\bg\u0010fR\u001a\u0010+\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010d\u001a\u0004\bh\u0010fR\u001a\u0010,\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010d\u001a\u0004\bi\u0010fR\u001a\u0010-\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010d\u001a\u0004\bj\u0010fR\u001a\u0010.\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010d\u001a\u0004\bk\u0010fR\u001a\u0010/\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010d\u001a\u0004\bl\u0010fR\u001a\u00100\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010d\u001a\u0004\bm\u0010fR\u001a\u00101\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010d\u001a\u0004\bn\u0010fR\u001c\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010o\u001a\u0004\bp\u0010qR\u001a\u00104\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010B\u001a\u0004\br\u0010DR\u001a\u00105\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010B\u001a\u0004\bs\u0010DR\u001a\u00106\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010B\u001a\u0004\bt\u0010DR\u001a\u00107\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010B\u001a\u0004\bu\u0010DR\u001a\u00108\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010B\u001a\u0004\bv\u0010DR\u001a\u00109\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\bw\u0010DR\u001a\u0010:\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010E\u001a\u0004\bx\u0010GR\u001c\u0010<\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010y\u001a\u0004\bz\u0010{R\u001a\u0010=\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010|\u001a\u0004\b}\u0010~R(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0004\b\r\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0014\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0016\u0010\u0082\u0001\u001a\u0006\b\u0085\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OrderItem;", "Lcom/squareup/wire/Message;", "", "", "item_key", "", "has_variant_v2", "item_group_tag_id", "", "added_by_user_id", "added_by_username", "", "", "group_user_item_map", "item_id", "external_item_id", "name", "is_veg", "", "Lcom/swiggy/gandalf/widgets/v2/CartItemVariant;", "variants", "Lcom/swiggy/gandalf/widgets/v2/CartItemAddon;", "addons", "image_id", "quantity", "free_item_quantity", "total", "subtotal", "final_price", "base_price", "effective_item_price", "packing_charges", "Lcom/swiggy/gandalf/widgets/v2/CategoryDetails;", "category_details", "global_main_category", "global_sub_category", "Lcom/swiggy/gandalf/widgets/v2/EntityCharges;", "item_charges", "Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "item_tax_expressions", "", "item_total_discount", "item_swiggy_discount_hit", "item_swiggy_discount_hit_effective", "item_restaurant_discount_hit", "item_swiggy_offers_discount", "item_swiggy_offers_discount_effective", "item_restaurant_offers_discount", "item_alliance_offers_discount", "item_delivery_fee_reversal", "Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "gst_details", "reward_type", "commission_expression", "item_type", "meal_id", "meal_name", "meal_quantity", "single_variant", "Lcom/swiggy/gandalf/widgets/v2/Attributes;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "in_stock", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLjava/lang/String;JLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CategoryDetails;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/EntityCharges;Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;FFFFFFFFFLcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Attributes;ILokio/ByteString;)V", "Ljava/lang/String;", "getItem_key", "()Ljava/lang/String;", "Z", "getHas_variant_v2", "()Z", "getItem_group_tag_id", "J", "getAdded_by_user_id", "()J", "getAdded_by_username", "getItem_id", "getExternal_item_id", "getName", "getImage_id", "getQuantity", "getFree_item_quantity", "getTotal", "getSubtotal", "getFinal_price", "getBase_price", "getEffective_item_price", "getPacking_charges", "Lcom/swiggy/gandalf/widgets/v2/CategoryDetails;", "getCategory_details", "()Lcom/swiggy/gandalf/widgets/v2/CategoryDetails;", "getGlobal_main_category", "getGlobal_sub_category", "Lcom/swiggy/gandalf/widgets/v2/EntityCharges;", "getItem_charges", "()Lcom/swiggy/gandalf/widgets/v2/EntityCharges;", "Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "getItem_tax_expressions", "()Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "F", "getItem_total_discount", "()F", "getItem_swiggy_discount_hit", "getItem_swiggy_discount_hit_effective", "getItem_restaurant_discount_hit", "getItem_swiggy_offers_discount", "getItem_swiggy_offers_discount_effective", "getItem_restaurant_offers_discount", "getItem_alliance_offers_discount", "getItem_delivery_fee_reversal", "Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "getGst_details", "()Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "getReward_type", "getCommission_expression", "getItem_type", "getMeal_id", "getMeal_name", "getMeal_quantity", "getSingle_variant", "Lcom/swiggy/gandalf/widgets/v2/Attributes;", "getAttributes", "()Lcom/swiggy/gandalf/widgets/v2/Attributes;", "I", "getIn_stock", "()I", "Ljava/util/Map;", "getGroup_user_item_map", "()Ljava/util/Map;", "Ljava/util/List;", "getVariants", "()Ljava/util/List;", "getAddons", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderItem extends Message {

    @NotNull
    public static final ProtoAdapter<OrderItem> ADAPTER = new rg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderItem.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "addedByUserId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long added_by_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "addedByUsername", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String added_by_username;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CartItemAddon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<CartItemAddon> addons;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Attributes#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 43, tag = 44)
    private final Attributes attributes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = DealTransformer.BASE_PRICE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String base_price;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CategoryDetails#ADAPTER", jsonName = "categoryDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final CategoryDetails category_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "commissionExpression", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    @NotNull
    private final String commission_expression;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "effectiveItemPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String effective_item_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "externalItemId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String external_item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "finalPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String final_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "freeItemQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String free_item_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "globalMainCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final String global_main_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "globalSubCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String global_sub_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupUserItemMap", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", schemaIndex = 5, tag = 6)
    @NotNull
    private final Map<Long, Integer> group_user_item_map;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EntityGSTDetails#ADAPTER", jsonName = "gstDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    private final EntityGSTDetails gst_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasVariantV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean has_variant_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 44, tag = 45)
    private final int in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String is_veg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemAllianceOffersDiscount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    private final float item_alliance_offers_discount;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EntityCharges#ADAPTER", jsonName = "itemCharges", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    private final EntityCharges item_charges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemDeliveryFeeReversal", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    private final float item_delivery_fee_reversal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemGroupTagId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String item_group_tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemKey", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String item_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemRestaurantDiscountHit", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    private final float item_restaurant_discount_hit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemRestaurantOffersDiscount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    private final float item_restaurant_offers_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSwiggyDiscountHit", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final float item_swiggy_discount_hit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSwiggyDiscountHitEffective", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
    private final float item_swiggy_discount_hit_effective;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSwiggyOffersDiscount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    private final float item_swiggy_offers_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSwiggyOffersDiscountEffective", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    private final float item_swiggy_offers_discount_effective;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EntityTaxDefinition#ADAPTER", jsonName = "itemTaxExpressions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    private final EntityTaxDefinition item_tax_expressions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemTotalDiscount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final float item_total_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    @NotNull
    private final String item_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mealId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    @NotNull
    private final String meal_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mealName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    @NotNull
    private final String meal_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mealQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    @NotNull
    private final String meal_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "packingCharges", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String packing_charges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rewardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    @NotNull
    private final String reward_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "singleVariant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 43)
    private final boolean single_variant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String subtotal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String total;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CartItemVariant#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<CartItemVariant> variants;

    /* JADX WARN: Illegal instructions before constructor call */
    public OrderItem(String str, boolean z, String str2, long j2, String str3, Map map, String str4, String str5, String str6, String str7, List list, List list2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, CategoryDetails categoryDetails, String str17, String str18, EntityCharges entityCharges, EntityTaxDefinition entityTaxDefinition, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, EntityGSTDetails entityGSTDetails, String str19, String str20, String str21, String str22, String str23, String str24, boolean z2, Attributes attributes, int i2, ByteString byteString, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String str25 = (i3 & 1) != 0 ? "" : str;
        boolean z3 = (i3 & 2) != 0 ? false : z;
        String str26 = (i3 & 4) != 0 ? "" : str2;
        long j3 = (i3 & 8) != 0 ? 0L : j2;
        String str27 = (i3 & 16) != 0 ? "" : str3;
        Map mapC = (i3 & 32) != 0 ? kotlin.collections.p0.c() : map;
        String str28 = (i3 & 64) != 0 ? "" : str4;
        String str29 = (i3 & 128) != 0 ? "" : str5;
        String str30 = (i3 & 256) != 0 ? "" : str6;
        String str31 = (i3 & 512) != 0 ? "" : str7;
        List list3 = (i3 & 1024) != 0 ? EmptyList.f87280a : list;
        List list4 = (i3 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list2;
        String str32 = str25;
        String str33 = (i3 & 4096) != 0 ? "" : str8;
        String str34 = (i3 & 8192) != 0 ? "" : str9;
        String str35 = (i3 & 16384) != 0 ? "" : str10;
        String str36 = (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str11;
        String str37 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str12;
        String str38 = (i3 & 131072) != 0 ? "" : str13;
        String str39 = (i3 & 262144) != 0 ? "" : str14;
        String str40 = (i3 & 524288) != 0 ? "" : str15;
        String str41 = (i3 & 1048576) != 0 ? "" : str16;
        CategoryDetails categoryDetails2 = (i3 & 2097152) != 0 ? null : categoryDetails;
        String str42 = (i3 & 4194304) != 0 ? "" : str17;
        String str43 = (i3 & 8388608) != 0 ? "" : str18;
        EntityCharges entityCharges2 = (i3 & 16777216) != 0 ? null : entityCharges;
        EntityTaxDefinition entityTaxDefinition2 = (i3 & 33554432) != 0 ? null : entityTaxDefinition;
        int i5 = i3 & 67108864;
        float f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this(str32, z3, str26, j3, str27, mapC, str28, str29, str30, str31, list3, list4, str33, str34, str35, str36, str37, str38, str39, str40, str41, categoryDetails2, str42, str43, entityCharges2, entityTaxDefinition2, i5 != 0 ? 0.0f : f2, (i3 & 134217728) != 0 ? 0.0f : f3, (i3 & 268435456) != 0 ? 0.0f : f4, (i3 & 536870912) != 0 ? 0.0f : f5, (i3 & 1073741824) != 0 ? 0.0f : f6, (i3 & Integer.MIN_VALUE) != 0 ? 0.0f : f7, (i4 & 1) != 0 ? 0.0f : f8, (i4 & 2) != 0 ? 0.0f : f9, (i4 & 4) == 0 ? f10 : f11, (i4 & 8) != 0 ? null : entityGSTDetails, (i4 & 16) != 0 ? "" : str19, (i4 & 32) != 0 ? "" : str20, (i4 & 64) != 0 ? "" : str21, (i4 & 128) != 0 ? "" : str22, (i4 & 256) != 0 ? "" : str23, (i4 & 512) == 0 ? str24 : "", (i4 & 1024) != 0 ? false : z2, (i4 & Barcode.FORMAT_PDF417) == 0 ? attributes : null, (i4 & 4096) != 0 ? 0 : i2, (i4 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderItem a(OrderItem orderItem, List list, List list2, CategoryDetails categoryDetails, EntityCharges entityCharges, EntityTaxDefinition entityTaxDefinition, EntityGSTDetails entityGSTDetails, Attributes attributes, ByteString byteString) {
        String str = orderItem.item_key;
        boolean z = orderItem.has_variant_v2;
        String str2 = orderItem.item_group_tag_id;
        long j2 = orderItem.added_by_user_id;
        String str3 = orderItem.added_by_username;
        Map<Long, Integer> map = orderItem.group_user_item_map;
        String str4 = orderItem.item_id;
        String str5 = orderItem.external_item_id;
        String str6 = orderItem.name;
        String str7 = orderItem.is_veg;
        String str8 = orderItem.image_id;
        String str9 = orderItem.quantity;
        String str10 = orderItem.free_item_quantity;
        String str11 = orderItem.total;
        String str12 = orderItem.subtotal;
        String str13 = orderItem.final_price;
        String str14 = orderItem.base_price;
        String str15 = orderItem.effective_item_price;
        String str16 = orderItem.packing_charges;
        String str17 = orderItem.global_main_category;
        String str18 = orderItem.global_sub_category;
        float f2 = orderItem.item_total_discount;
        float f3 = orderItem.item_swiggy_discount_hit;
        float f4 = orderItem.item_swiggy_discount_hit_effective;
        float f5 = orderItem.item_restaurant_discount_hit;
        float f6 = orderItem.item_swiggy_offers_discount;
        float f7 = orderItem.item_swiggy_offers_discount_effective;
        float f8 = orderItem.item_restaurant_offers_discount;
        float f9 = orderItem.item_alliance_offers_discount;
        float f10 = orderItem.item_delivery_fee_reversal;
        String str19 = orderItem.reward_type;
        String str20 = orderItem.commission_expression;
        String str21 = orderItem.item_type;
        String str22 = orderItem.meal_id;
        String str23 = orderItem.meal_name;
        String str24 = orderItem.meal_quantity;
        boolean z2 = orderItem.single_variant;
        int i2 = orderItem.in_stock;
        orderItem.getClass();
        return new OrderItem(str, z, str2, j2, str3, map, str4, str5, str6, str7, list, list2, str8, str9, str10, str11, str12, str13, str14, str15, str16, categoryDetails, str17, str18, entityCharges, entityTaxDefinition, f2, f3, f4, f5, f6, f7, f8, f9, f10, entityGSTDetails, str19, str20, str21, str22, str23, str24, z2, attributes, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderItem)) {
            return false;
        }
        OrderItem orderItem = (OrderItem) obj;
        return Intrinsics.e(unknownFields(), orderItem.unknownFields()) && Intrinsics.e(this.item_key, orderItem.item_key) && this.has_variant_v2 == orderItem.has_variant_v2 && Intrinsics.e(this.item_group_tag_id, orderItem.item_group_tag_id) && this.added_by_user_id == orderItem.added_by_user_id && Intrinsics.e(this.added_by_username, orderItem.added_by_username) && Intrinsics.e(this.group_user_item_map, orderItem.group_user_item_map) && Intrinsics.e(this.item_id, orderItem.item_id) && Intrinsics.e(this.external_item_id, orderItem.external_item_id) && Intrinsics.e(this.name, orderItem.name) && Intrinsics.e(this.is_veg, orderItem.is_veg) && Intrinsics.e(this.variants, orderItem.variants) && Intrinsics.e(this.addons, orderItem.addons) && Intrinsics.e(this.image_id, orderItem.image_id) && Intrinsics.e(this.quantity, orderItem.quantity) && Intrinsics.e(this.free_item_quantity, orderItem.free_item_quantity) && Intrinsics.e(this.total, orderItem.total) && Intrinsics.e(this.subtotal, orderItem.subtotal) && Intrinsics.e(this.final_price, orderItem.final_price) && Intrinsics.e(this.base_price, orderItem.base_price) && Intrinsics.e(this.effective_item_price, orderItem.effective_item_price) && Intrinsics.e(this.packing_charges, orderItem.packing_charges) && Intrinsics.e(this.category_details, orderItem.category_details) && Intrinsics.e(this.global_main_category, orderItem.global_main_category) && Intrinsics.e(this.global_sub_category, orderItem.global_sub_category) && Intrinsics.e(this.item_charges, orderItem.item_charges) && Intrinsics.e(this.item_tax_expressions, orderItem.item_tax_expressions) && this.item_total_discount == orderItem.item_total_discount && this.item_swiggy_discount_hit == orderItem.item_swiggy_discount_hit && this.item_swiggy_discount_hit_effective == orderItem.item_swiggy_discount_hit_effective && this.item_restaurant_discount_hit == orderItem.item_restaurant_discount_hit && this.item_swiggy_offers_discount == orderItem.item_swiggy_offers_discount && this.item_swiggy_offers_discount_effective == orderItem.item_swiggy_offers_discount_effective && this.item_restaurant_offers_discount == orderItem.item_restaurant_offers_discount && this.item_alliance_offers_discount == orderItem.item_alliance_offers_discount && this.item_delivery_fee_reversal == orderItem.item_delivery_fee_reversal && Intrinsics.e(this.gst_details, orderItem.gst_details) && Intrinsics.e(this.reward_type, orderItem.reward_type) && Intrinsics.e(this.commission_expression, orderItem.commission_expression) && Intrinsics.e(this.item_type, orderItem.item_type) && Intrinsics.e(this.meal_id, orderItem.meal_id) && Intrinsics.e(this.meal_name, orderItem.meal_name) && Intrinsics.e(this.meal_quantity, orderItem.meal_quantity) && this.single_variant == orderItem.single_variant && Intrinsics.e(this.attributes, orderItem.attributes) && this.in_stock == orderItem.in_stock;
    }

    public final long getAdded_by_user_id() {
        return this.added_by_user_id;
    }

    @NotNull
    public final String getAdded_by_username() {
        return this.added_by_username;
    }

    @NotNull
    public final List<CartItemAddon> getAddons() {
        return this.addons;
    }

    public final Attributes getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getBase_price() {
        return this.base_price;
    }

    public final CategoryDetails getCategory_details() {
        return this.category_details;
    }

    @NotNull
    public final String getCommission_expression() {
        return this.commission_expression;
    }

    @NotNull
    public final String getEffective_item_price() {
        return this.effective_item_price;
    }

    @NotNull
    public final String getExternal_item_id() {
        return this.external_item_id;
    }

    @NotNull
    public final String getFinal_price() {
        return this.final_price;
    }

    @NotNull
    public final String getFree_item_quantity() {
        return this.free_item_quantity;
    }

    @NotNull
    public final String getGlobal_main_category() {
        return this.global_main_category;
    }

    @NotNull
    public final String getGlobal_sub_category() {
        return this.global_sub_category;
    }

    @NotNull
    public final Map<Long, Integer> getGroup_user_item_map() {
        return this.group_user_item_map;
    }

    public final EntityGSTDetails getGst_details() {
        return this.gst_details;
    }

    public final boolean getHas_variant_v2() {
        return this.has_variant_v2;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final int getIn_stock() {
        return this.in_stock;
    }

    public final float getItem_alliance_offers_discount() {
        return this.item_alliance_offers_discount;
    }

    public final EntityCharges getItem_charges() {
        return this.item_charges;
    }

    public final float getItem_delivery_fee_reversal() {
        return this.item_delivery_fee_reversal;
    }

    @NotNull
    public final String getItem_group_tag_id() {
        return this.item_group_tag_id;
    }

    @NotNull
    public final String getItem_id() {
        return this.item_id;
    }

    @NotNull
    public final String getItem_key() {
        return this.item_key;
    }

    public final float getItem_restaurant_discount_hit() {
        return this.item_restaurant_discount_hit;
    }

    public final float getItem_restaurant_offers_discount() {
        return this.item_restaurant_offers_discount;
    }

    public final float getItem_swiggy_discount_hit() {
        return this.item_swiggy_discount_hit;
    }

    public final float getItem_swiggy_discount_hit_effective() {
        return this.item_swiggy_discount_hit_effective;
    }

    public final float getItem_swiggy_offers_discount() {
        return this.item_swiggy_offers_discount;
    }

    public final float getItem_swiggy_offers_discount_effective() {
        return this.item_swiggy_offers_discount_effective;
    }

    public final EntityTaxDefinition getItem_tax_expressions() {
        return this.item_tax_expressions;
    }

    public final float getItem_total_discount() {
        return this.item_total_discount;
    }

    @NotNull
    public final String getItem_type() {
        return this.item_type;
    }

    @NotNull
    public final String getMeal_id() {
        return this.meal_id;
    }

    @NotNull
    public final String getMeal_name() {
        return this.meal_name;
    }

    @NotNull
    public final String getMeal_quantity() {
        return this.meal_quantity;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPacking_charges() {
        return this.packing_charges;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getReward_type() {
        return this.reward_type;
    }

    public final boolean getSingle_variant() {
        return this.single_variant;
    }

    @NotNull
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final String getTotal() {
        return this.total;
    }

    @NotNull
    public final List<CartItemVariant> getVariants() {
        return this.variants;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.activity.a.d(this.group_user_item_map, defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.item_key), 37, this.has_variant_v2), 37, this.item_group_tag_id), 37, this.added_by_user_id), 37, this.added_by_username), 37), 37, this.item_id), 37, this.external_item_id), 37, this.name), 37, this.is_veg), 37, this.variants), 37, this.addons), 37, this.image_id), 37, this.quantity), 37, this.free_item_quantity), 37, this.total), 37, this.subtotal), 37, this.final_price), 37, this.base_price), 37, this.effective_item_price), 37, this.packing_charges);
        CategoryDetails categoryDetails = this.category_details;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (categoryDetails != null ? categoryDetails.hashCode() : 0)) * 37, 37, this.global_main_category), 37, this.global_sub_category);
        EntityCharges entityCharges = this.item_charges;
        int iHashCode = (iB2 + (entityCharges != null ? entityCharges.hashCode() : 0)) * 37;
        EntityTaxDefinition entityTaxDefinition = this.item_tax_expressions;
        int iC = androidx.appcompat.widget.a1.c(this.item_delivery_fee_reversal, androidx.appcompat.widget.a1.c(this.item_alliance_offers_discount, androidx.appcompat.widget.a1.c(this.item_restaurant_offers_discount, androidx.appcompat.widget.a1.c(this.item_swiggy_offers_discount_effective, androidx.appcompat.widget.a1.c(this.item_swiggy_offers_discount, androidx.appcompat.widget.a1.c(this.item_restaurant_discount_hit, androidx.appcompat.widget.a1.c(this.item_swiggy_discount_hit_effective, androidx.appcompat.widget.a1.c(this.item_swiggy_discount_hit, androidx.appcompat.widget.a1.c(this.item_total_discount, (iHashCode + (entityTaxDefinition != null ? entityTaxDefinition.hashCode() : 0)) * 37, 37), 37), 37), 37), 37), 37), 37), 37), 37);
        EntityGSTDetails entityGSTDetails = this.gst_details;
        int iC2 = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iC + (entityGSTDetails != null ? entityGSTDetails.hashCode() : 0)) * 37, 37, this.reward_type), 37, this.commission_expression), 37, this.item_type), 37, this.meal_id), 37, this.meal_name), 37, this.meal_quantity), 37, this.single_variant);
        Attributes attributes = this.attributes;
        int iHashCode2 = Integer.hashCode(this.in_stock) + ((iC2 + (attributes != null ? attributes.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @NotNull
    /* JADX INFO: renamed from: is_veg, reason: from getter */
    public final String getIs_veg() {
        return this.is_veg;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("item_key=", Internal.sanitize(this.item_key), arrayList);
        com.appsflyer.internal.k.y("has_variant_v2=", arrayList, this.has_variant_v2);
        com.google.android.gms.internal.ads.a.v("item_group_tag_id=", Internal.sanitize(this.item_group_tag_id), arrayList);
        com.google.android.gms.internal.ads.a.o(this.added_by_user_id, "added_by_user_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("added_by_username=", Internal.sanitize(this.added_by_username), arrayList);
        if (!this.group_user_item_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("group_user_item_map=", this.group_user_item_map, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("item_id=", Internal.sanitize(this.item_id), arrayList);
        com.google.android.gms.internal.ads.a.v("external_item_id=", Internal.sanitize(this.external_item_id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("is_veg=", Internal.sanitize(this.is_veg), arrayList);
        if (!this.variants.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variants=", arrayList, this.variants);
        }
        if (!this.addons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("addons=", arrayList, this.addons);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("quantity=", Internal.sanitize(this.quantity), arrayList);
        com.google.android.gms.internal.ads.a.v("free_item_quantity=", Internal.sanitize(this.free_item_quantity), arrayList);
        com.google.android.gms.internal.ads.a.v("total=", Internal.sanitize(this.total), arrayList);
        com.google.android.gms.internal.ads.a.v("subtotal=", Internal.sanitize(this.subtotal), arrayList);
        com.google.android.gms.internal.ads.a.v("final_price=", Internal.sanitize(this.final_price), arrayList);
        com.google.android.gms.internal.ads.a.v("base_price=", Internal.sanitize(this.base_price), arrayList);
        com.google.android.gms.internal.ads.a.v("effective_item_price=", Internal.sanitize(this.effective_item_price), arrayList);
        com.google.android.gms.internal.ads.a.v("packing_charges=", Internal.sanitize(this.packing_charges), arrayList);
        CategoryDetails categoryDetails = this.category_details;
        if (categoryDetails != null) {
            arrayList.add("category_details=" + categoryDetails);
        }
        com.google.android.gms.internal.ads.a.v("global_main_category=", Internal.sanitize(this.global_main_category), arrayList);
        com.google.android.gms.internal.ads.a.v("global_sub_category=", Internal.sanitize(this.global_sub_category), arrayList);
        EntityCharges entityCharges = this.item_charges;
        if (entityCharges != null) {
            arrayList.add("item_charges=" + entityCharges);
        }
        EntityTaxDefinition entityTaxDefinition = this.item_tax_expressions;
        if (entityTaxDefinition != null) {
            arrayList.add("item_tax_expressions=" + entityTaxDefinition);
        }
        com.google.android.gms.internal.ads.a.p("item_total_discount=", this.item_total_discount, arrayList);
        com.google.android.gms.internal.ads.a.p("item_swiggy_discount_hit=", this.item_swiggy_discount_hit, arrayList);
        com.google.android.gms.internal.ads.a.p("item_swiggy_discount_hit_effective=", this.item_swiggy_discount_hit_effective, arrayList);
        com.google.android.gms.internal.ads.a.p("item_restaurant_discount_hit=", this.item_restaurant_discount_hit, arrayList);
        com.google.android.gms.internal.ads.a.p("item_swiggy_offers_discount=", this.item_swiggy_offers_discount, arrayList);
        com.google.android.gms.internal.ads.a.p("item_swiggy_offers_discount_effective=", this.item_swiggy_offers_discount_effective, arrayList);
        com.google.android.gms.internal.ads.a.p("item_restaurant_offers_discount=", this.item_restaurant_offers_discount, arrayList);
        com.google.android.gms.internal.ads.a.p("item_alliance_offers_discount=", this.item_alliance_offers_discount, arrayList);
        com.google.android.gms.internal.ads.a.p("item_delivery_fee_reversal=", this.item_delivery_fee_reversal, arrayList);
        EntityGSTDetails entityGSTDetails = this.gst_details;
        if (entityGSTDetails != null) {
            arrayList.add("gst_details=" + entityGSTDetails);
        }
        com.google.android.gms.internal.ads.a.v("reward_type=", Internal.sanitize(this.reward_type), arrayList);
        com.google.android.gms.internal.ads.a.v("commission_expression=", Internal.sanitize(this.commission_expression), arrayList);
        com.google.android.gms.internal.ads.a.v("item_type=", Internal.sanitize(this.item_type), arrayList);
        com.google.android.gms.internal.ads.a.v("meal_id=", Internal.sanitize(this.meal_id), arrayList);
        com.google.android.gms.internal.ads.a.v("meal_name=", Internal.sanitize(this.meal_name), arrayList);
        com.google.android.gms.internal.ads.a.v("meal_quantity=", Internal.sanitize(this.meal_quantity), arrayList);
        com.appsflyer.internal.k.y("single_variant=", arrayList, this.single_variant);
        Attributes attributes = this.attributes;
        if (attributes != null) {
            arrayList.add(Constants.SessionReplay.URL_ATTRIBUTES_PARAM + attributes);
        }
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OrderItem{", "}", null, 56);
    }

    public OrderItem() {
        this(null, false, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, false, null, 0, null, -1, 16383, null);
    }

    public OrderItem(@NotNull String str, boolean z, @NotNull String str2, long j2, @NotNull String str3, @NotNull Map<Long, Integer> map, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull List<CartItemVariant> list, @NotNull List<CartItemAddon> list2, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, CategoryDetails categoryDetails, @NotNull String str17, @NotNull String str18, EntityCharges entityCharges, EntityTaxDefinition entityTaxDefinition, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, EntityGSTDetails entityGSTDetails, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @NotNull String str24, boolean z2, Attributes attributes, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_key = str;
        this.has_variant_v2 = z;
        this.item_group_tag_id = str2;
        this.added_by_user_id = j2;
        this.added_by_username = str3;
        this.item_id = str4;
        this.external_item_id = str5;
        this.name = str6;
        this.is_veg = str7;
        this.image_id = str8;
        this.quantity = str9;
        this.free_item_quantity = str10;
        this.total = str11;
        this.subtotal = str12;
        this.final_price = str13;
        this.base_price = str14;
        this.effective_item_price = str15;
        this.packing_charges = str16;
        this.category_details = categoryDetails;
        this.global_main_category = str17;
        this.global_sub_category = str18;
        this.item_charges = entityCharges;
        this.item_tax_expressions = entityTaxDefinition;
        this.item_total_discount = f2;
        this.item_swiggy_discount_hit = f3;
        this.item_swiggy_discount_hit_effective = f4;
        this.item_restaurant_discount_hit = f5;
        this.item_swiggy_offers_discount = f6;
        this.item_swiggy_offers_discount_effective = f7;
        this.item_restaurant_offers_discount = f8;
        this.item_alliance_offers_discount = f9;
        this.item_delivery_fee_reversal = f10;
        this.gst_details = entityGSTDetails;
        this.reward_type = str19;
        this.commission_expression = str20;
        this.item_type = str21;
        this.meal_id = str22;
        this.meal_name = str23;
        this.meal_quantity = str24;
        this.single_variant = z2;
        this.attributes = attributes;
        this.in_stock = i2;
        this.group_user_item_map = Internal.immutableCopyOf("group_user_item_map", map);
        this.variants = Internal.immutableCopyOf("variants", list);
        this.addons = Internal.immutableCopyOf("addons", list2);
    }
}
