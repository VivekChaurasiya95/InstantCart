package com.swiggy.locationplatform.centraladdressservice.v1;

import com.appsflyer.AdRevenueScheme;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.shared.v1.Location;
import com.swiggy.platform.shared.iso.v1.InSubdivision;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import com.swiggy.platform.shared.marketplace.v1.MarketPlaceId;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import java.util.ArrayList;
import java.util.List;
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
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bL\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¹\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0013\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00102\u001a\u000201\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0003\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b@\u0010?R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\bA\u0010?R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010=\u001a\u0004\bB\u0010?R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\bC\u0010?R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bD\u0010?R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\bE\u0010?R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010=\u001a\u0004\bF\u0010?R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\bG\u0010?R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\bH\u0010?R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\bI\u0010?R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\bJ\u0010?R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\bK\u0010?R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010L\u001a\u0004\bM\u0010NR \u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010=\u0012\u0004\bP\u0010Q\u001a\u0004\bO\u0010?R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\bR\u0010?R \u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010S\u0012\u0004\bV\u0010Q\u001a\u0004\bT\u0010UR \u0010\u001a\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010S\u0012\u0004\bX\u0010Q\u001a\u0004\bW\u0010UR\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010=\u001a\u0004\bY\u0010?R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010=\u001a\u0004\b`\u0010?R\u001a\u0010!\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010=\u001a\u0004\ba\u0010?R\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010b\u001a\u0004\bc\u0010dR\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010(\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010=\u001a\u0004\bh\u0010?R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010+\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010=\u001a\u0004\bl\u0010?R \u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010=\u0012\u0004\bn\u0010Q\u001a\u0004\bm\u0010?R\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010o\u001a\u0004\bp\u0010qR\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010r\u001a\u0004\bs\u0010tR\u001a\u00102\u001a\u0002018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010u\u001a\u0004\bv\u0010wR\u001c\u00104\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010x\u001a\u0004\by\u0010zR\u001a\u00105\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010=\u001a\u0004\b{\u0010?R\u001a\u00106\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010=\u001a\u0004\b|\u0010?R\u001c\u00108\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010}\u001a\u0004\b~\u0010\u007fR#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00138\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0014\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00138\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0016\u0010\u0080\u0001\u001a\u0006\b\u0083\u0001\u0010\u0082\u0001R#\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00138\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b#\u0010\u0080\u0001\u001a\u0006\b\u0084\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "Lcom/squareup/wire/Message;", "", "", "formatted_address", "address_line", "subpremise", "premise", "street", "sublocality", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, "landmark", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "district", "state", "postal_code", AdRevenueScheme.COUNTRY, "Lcom/swiggy/locationplatform/shared/v1/Location;", FirebaseAnalytics.Param.LOCATION, "", "type", "category", "tags", "instructions", "", "phone_number", "alternative_number", "contact_name", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "market_place_id", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "marketplace_business_line", EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, "alternate_phone", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressCategory;", "address_category", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMeta;", "meta", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CompatibilityFields;", "compatibility_fields", "address_line_2", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityMeta;", "entity_meta", "rg_edited_address", "voice_directions_s3_uri", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserIntent;", "user_intent", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AccountDetails;", "account_details", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "state_code", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMedia;", "address_media", "geo_hash", "floor", "Lcom/swiggy/locationplatform/centraladdressservice/v1/TowerInfo;", "tower_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/shared/v1/Location;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JJLjava/lang/String;Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMeta;Lcom/swiggy/locationplatform/centraladdressservice/v1/CompatibilityFields;Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityMeta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/UserIntent;Lcom/swiggy/locationplatform/centraladdressservice/v1/AccountDetails;Lcom/swiggy/platform/shared/iso/v1/InSubdivision;Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMedia;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/TowerInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getFormatted_address", "()Ljava/lang/String;", "getAddress_line", "getSubpremise", "getPremise", "getStreet", "getSublocality", "getLocality", "getLandmark", "getCity", "getDistrict", "getState", "getPostal_code", "getCountry", "Lcom/swiggy/locationplatform/shared/v1/Location;", "getLocation", "()Lcom/swiggy/locationplatform/shared/v1/Location;", "getCategory", "getCategory$annotations", "()V", "getInstructions", "J", "getPhone_number", "()J", "getPhone_number$annotations", "getAlternative_number", "getAlternative_number$annotations", "getContact_name", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "getMarket_place_id", "()Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getMarketplace_business_line", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getPhone", "getAlternate_phone", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMeta;", "getMeta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMeta;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CompatibilityFields;", "getCompatibility_fields", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/CompatibilityFields;", "getAddress_line_2", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityMeta;", "getEntity_meta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityMeta;", "getRg_edited_address", "getVoice_directions_s3_uri", "getVoice_directions_s3_uri$annotations", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserIntent;", "getUser_intent", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/UserIntent;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AccountDetails;", "getAccount_details", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AccountDetails;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "getState_code", "()Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMedia;", "getAddress_media", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressMedia;", "getGeo_hash", "getFloor", "Lcom/swiggy/locationplatform/centraladdressservice/v1/TowerInfo;", "getTower_info", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/TowerInfo;", "Ljava/util/List;", "getType", "()Ljava/util/List;", "getTags", "getAddress_category", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Address extends Message {

    @NotNull
    public static final ProtoAdapter<Address> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Address.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.Address", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AccountDetails#ADAPTER", jsonName = "accountDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    private final AccountDetails account_details;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory#ADAPTER", jsonName = "addressCategory", label = WireField.Label.PACKED, schemaIndex = 25, tag = 26)
    @NotNull
    private final List<AddressCategory> address_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "addressLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String address_line;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "addressLine2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
    @NotNull
    private final String address_line_2;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressMedia#ADAPTER", jsonName = "addressMedia", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    private final AddressMedia address_media;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "alternatePhone", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final String alternate_phone;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "alternativeNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final long alternative_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String city;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.CompatibilityFields#ADAPTER", jsonName = "compatibilityFields", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final CompatibilityFields compatibility_fields;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "contactName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String contact_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String district;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EntityMeta#ADAPTER", jsonName = "entityMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    private final EntityMeta entity_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    @NotNull
    private final String floor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "formattedAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String formatted_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "geoHash", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    @NotNull
    private final String geo_hash;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String instructions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String landmark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String locality;

    @WireField(adapter = "com.swiggy.locationplatform.shared.v1.Location#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Location location;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.MarketPlaceId#ADAPTER", jsonName = "marketPlaceId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final MarketPlaceId market_place_id;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = SubscriptionPurchaseResolver.QUERY_PARAM_BL, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final BusinessLine marketplace_business_line;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressMeta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final AddressMeta meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String phone;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "phoneNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final long phone_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "postalCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String postal_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String premise;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rgEditedAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    @NotNull
    private final String rg_edited_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String state;

    @WireField(adapter = "com.swiggy.platform.shared.iso.v1.InSubdivision#ADAPTER", jsonName = "stateCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final InSubdivision state_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String street;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sublocality;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subpremise;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 16, tag = 17)
    @NotNull
    private final List<String> tags;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo#ADAPTER", jsonName = "towerInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    private final TowerInfo tower_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 14, tag = 15)
    @NotNull
    private final List<String> type;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.UserIntent#ADAPTER", jsonName = "userIntent", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    private final UserIntent user_intent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "voiceDirectionsS3Uri", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    @NotNull
    private final String voice_directions_s3_uri;

    public Address(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Location location, List list, String str14, List list2, String str15, long j2, long j3, String str16, MarketPlaceId marketPlaceId, BusinessLine businessLine, String str17, String str18, List list3, AddressMeta addressMeta, CompatibilityFields compatibilityFields, String str19, EntityMeta entityMeta, String str20, String str21, UserIntent userIntent, AccountDetails accountDetails, InSubdivision inSubdivision, AddressMedia addressMedia, String str22, String str23, TowerInfo towerInfo, ByteString byteString, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? "" : str9, (i2 & 512) != 0 ? "" : str10, (i2 & 1024) != 0 ? "" : str11, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str12, (i2 & 4096) != 0 ? "" : str13, (i2 & 8192) != 0 ? null : location, (i2 & 16384) != 0 ? EmptyList.f87280a : list, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str14, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? EmptyList.f87280a : list2, (i2 & 131072) != 0 ? "" : str15, (i2 & 262144) != 0 ? 0L : j2, (i2 & 524288) == 0 ? j3 : 0L, (i2 & 1048576) != 0 ? "" : str16, (i2 & 2097152) != 0 ? MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE : marketPlaceId, (i2 & 4194304) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine, (i2 & 8388608) != 0 ? "" : str17, (i2 & 16777216) != 0 ? "" : str18, (i2 & 33554432) != 0 ? EmptyList.f87280a : list3, (i2 & 67108864) != 0 ? null : addressMeta, (i2 & 134217728) != 0 ? null : compatibilityFields, (i2 & 268435456) != 0 ? "" : str19, (i2 & 536870912) != 0 ? null : entityMeta, (i2 & 1073741824) != 0 ? "" : str20, (i2 & Integer.MIN_VALUE) != 0 ? "" : str21, (i3 & 1) != 0 ? null : userIntent, (i3 & 2) != 0 ? null : accountDetails, (i3 & 4) != 0 ? InSubdivision.IN_SUBDIVISION_INVALID.INSTANCE : inSubdivision, (i3 & 8) != 0 ? null : addressMedia, (i3 & 16) != 0 ? "" : str22, (i3 & 32) == 0 ? str23 : "", (i3 & 64) == 0 ? towerInfo : null, (i3 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static Address a(Address address, Location location, AddressMeta addressMeta, CompatibilityFields compatibilityFields, EntityMeta entityMeta, UserIntent userIntent, AccountDetails accountDetails, AddressMedia addressMedia, TowerInfo towerInfo, ByteString byteString) {
        String str = address.formatted_address;
        String str2 = address.address_line;
        String str3 = address.subpremise;
        String str4 = address.premise;
        String str5 = address.street;
        String str6 = address.sublocality;
        String str7 = address.locality;
        String str8 = address.landmark;
        String str9 = address.city;
        String str10 = address.district;
        String str11 = address.state;
        String str12 = address.postal_code;
        String str13 = address.country;
        List<String> list = address.type;
        String str14 = address.category;
        List<String> list2 = address.tags;
        String str15 = address.instructions;
        long j2 = address.phone_number;
        long j3 = address.alternative_number;
        String str16 = address.contact_name;
        MarketPlaceId marketPlaceId = address.market_place_id;
        BusinessLine businessLine = address.marketplace_business_line;
        String str17 = address.phone;
        String str18 = address.alternate_phone;
        List<AddressCategory> list3 = address.address_category;
        String str19 = address.address_line_2;
        String str20 = address.rg_edited_address;
        String str21 = address.voice_directions_s3_uri;
        InSubdivision inSubdivision = address.state_code;
        String str22 = address.geo_hash;
        String str23 = address.floor;
        address.getClass();
        return new Address(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, location, list, str14, list2, str15, j2, j3, str16, marketPlaceId, businessLine, str17, str18, list3, addressMeta, compatibilityFields, str19, entityMeta, str20, str21, userIntent, accountDetails, inSubdivision, addressMedia, str22, str23, towerInfo, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAlternative_number$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getCategory$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getPhone_number$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getVoice_directions_s3_uri$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Address)) {
            return false;
        }
        Address address = (Address) obj;
        return Intrinsics.e(unknownFields(), address.unknownFields()) && Intrinsics.e(this.formatted_address, address.formatted_address) && Intrinsics.e(this.address_line, address.address_line) && Intrinsics.e(this.subpremise, address.subpremise) && Intrinsics.e(this.premise, address.premise) && Intrinsics.e(this.street, address.street) && Intrinsics.e(this.sublocality, address.sublocality) && Intrinsics.e(this.locality, address.locality) && Intrinsics.e(this.landmark, address.landmark) && Intrinsics.e(this.city, address.city) && Intrinsics.e(this.district, address.district) && Intrinsics.e(this.state, address.state) && Intrinsics.e(this.postal_code, address.postal_code) && Intrinsics.e(this.country, address.country) && Intrinsics.e(this.location, address.location) && Intrinsics.e(this.type, address.type) && Intrinsics.e(this.category, address.category) && Intrinsics.e(this.tags, address.tags) && Intrinsics.e(this.instructions, address.instructions) && this.phone_number == address.phone_number && this.alternative_number == address.alternative_number && Intrinsics.e(this.contact_name, address.contact_name) && Intrinsics.e(this.market_place_id, address.market_place_id) && Intrinsics.e(this.marketplace_business_line, address.marketplace_business_line) && Intrinsics.e(this.phone, address.phone) && Intrinsics.e(this.alternate_phone, address.alternate_phone) && Intrinsics.e(this.address_category, address.address_category) && Intrinsics.e(this.meta, address.meta) && Intrinsics.e(this.compatibility_fields, address.compatibility_fields) && Intrinsics.e(this.address_line_2, address.address_line_2) && Intrinsics.e(this.entity_meta, address.entity_meta) && Intrinsics.e(this.rg_edited_address, address.rg_edited_address) && Intrinsics.e(this.voice_directions_s3_uri, address.voice_directions_s3_uri) && Intrinsics.e(this.user_intent, address.user_intent) && Intrinsics.e(this.account_details, address.account_details) && Intrinsics.e(this.state_code, address.state_code) && Intrinsics.e(this.address_media, address.address_media) && Intrinsics.e(this.geo_hash, address.geo_hash) && Intrinsics.e(this.floor, address.floor) && Intrinsics.e(this.tower_info, address.tower_info);
    }

    public final AccountDetails getAccount_details() {
        return this.account_details;
    }

    @NotNull
    public final List<AddressCategory> getAddress_category() {
        return this.address_category;
    }

    @NotNull
    public final String getAddress_line() {
        return this.address_line;
    }

    @NotNull
    public final String getAddress_line_2() {
        return this.address_line_2;
    }

    public final AddressMedia getAddress_media() {
        return this.address_media;
    }

    @NotNull
    public final String getAlternate_phone() {
        return this.alternate_phone;
    }

    public final long getAlternative_number() {
        return this.alternative_number;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    public final CompatibilityFields getCompatibility_fields() {
        return this.compatibility_fields;
    }

    @NotNull
    public final String getContact_name() {
        return this.contact_name;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getDistrict() {
        return this.district;
    }

    public final EntityMeta getEntity_meta() {
        return this.entity_meta;
    }

    @NotNull
    public final String getFloor() {
        return this.floor;
    }

    @NotNull
    public final String getFormatted_address() {
        return this.formatted_address;
    }

    @NotNull
    public final String getGeo_hash() {
        return this.geo_hash;
    }

    @NotNull
    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    public final String getLandmark() {
        return this.landmark;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    public final Location getLocation() {
        return this.location;
    }

    @NotNull
    public final MarketPlaceId getMarket_place_id() {
        return this.market_place_id;
    }

    @NotNull
    public final BusinessLine getMarketplace_business_line() {
        return this.marketplace_business_line;
    }

    public final AddressMeta getMeta() {
        return this.meta;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    public final long getPhone_number() {
        return this.phone_number;
    }

    @NotNull
    public final String getPostal_code() {
        return this.postal_code;
    }

    @NotNull
    public final String getPremise() {
        return this.premise;
    }

    @NotNull
    public final String getRg_edited_address() {
        return this.rg_edited_address;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final InSubdivision getState_code() {
        return this.state_code;
    }

    @NotNull
    public final String getStreet() {
        return this.street;
    }

    @NotNull
    public final String getSublocality() {
        return this.sublocality;
    }

    @NotNull
    public final String getSubpremise() {
        return this.subpremise;
    }

    @NotNull
    public final List<String> getTags() {
        return this.tags;
    }

    public final TowerInfo getTower_info() {
        return this.tower_info;
    }

    @NotNull
    public final List<String> getType() {
        return this.type;
    }

    public final UserIntent getUser_intent() {
        return this.user_intent;
    }

    @NotNull
    public final String getVoice_directions_s3_uri() {
        return this.voice_directions_s3_uri;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.formatted_address), 37, this.address_line), 37, this.subpremise), 37, this.premise), 37, this.street), 37, this.sublocality), 37, this.locality), 37, this.landmark), 37, this.city), 37, this.district), 37, this.state), 37, this.postal_code), 37, this.country);
        Location location = this.location;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b((this.marketplace_business_line.hashCode() + ((this.market_place_id.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(androidx.camera.camera2.internal.l.d((iB + (location != null ? location.hashCode() : 0)) * 37, 37, this.type), 37, this.category), 37, this.tags), 37, this.instructions), 37, this.phone_number), 37, this.alternative_number), 37, this.contact_name)) * 37)) * 37, 37, this.phone), 37, this.alternate_phone), 37, this.address_category);
        AddressMeta addressMeta = this.meta;
        int iHashCode = (iD + (addressMeta != null ? addressMeta.hashCode() : 0)) * 37;
        CompatibilityFields compatibilityFields = this.compatibility_fields;
        int iB2 = defpackage.w.b((iHashCode + (compatibilityFields != null ? compatibilityFields.hashCode() : 0)) * 37, 37, this.address_line_2);
        EntityMeta entityMeta = this.entity_meta;
        int iB3 = defpackage.w.b(defpackage.w.b((iB2 + (entityMeta != null ? entityMeta.hashCode() : 0)) * 37, 37, this.rg_edited_address), 37, this.voice_directions_s3_uri);
        UserIntent userIntent = this.user_intent;
        int iHashCode2 = (iB3 + (userIntent != null ? userIntent.hashCode() : 0)) * 37;
        AccountDetails accountDetails = this.account_details;
        int iHashCode3 = (this.state_code.hashCode() + ((iHashCode2 + (accountDetails != null ? accountDetails.hashCode() : 0)) * 37)) * 37;
        AddressMedia addressMedia = this.address_media;
        int iB4 = defpackage.w.b(defpackage.w.b((iHashCode3 + (addressMedia != null ? addressMedia.hashCode() : 0)) * 37, 37, this.geo_hash), 37, this.floor);
        TowerInfo towerInfo = this.tower_info;
        int iHashCode4 = iB4 + (towerInfo != null ? towerInfo.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("formatted_address=", Internal.sanitize(this.formatted_address), arrayList);
        com.google.android.gms.internal.ads.a.v("address_line=", Internal.sanitize(this.address_line), arrayList);
        com.google.android.gms.internal.ads.a.v("subpremise=", Internal.sanitize(this.subpremise), arrayList);
        com.google.android.gms.internal.ads.a.v("premise=", Internal.sanitize(this.premise), arrayList);
        com.google.android.gms.internal.ads.a.v("street=", Internal.sanitize(this.street), arrayList);
        com.google.android.gms.internal.ads.a.v("sublocality=", Internal.sanitize(this.sublocality), arrayList);
        com.google.android.gms.internal.ads.a.v("locality=", Internal.sanitize(this.locality), arrayList);
        com.google.android.gms.internal.ads.a.v("landmark=", Internal.sanitize(this.landmark), arrayList);
        com.google.android.gms.internal.ads.a.v("city=", Internal.sanitize(this.city), arrayList);
        com.google.android.gms.internal.ads.a.v("district=", Internal.sanitize(this.district), arrayList);
        com.google.android.gms.internal.ads.a.v("state=", Internal.sanitize(this.state), arrayList);
        com.google.android.gms.internal.ads.a.v("postal_code=", Internal.sanitize(this.postal_code), arrayList);
        com.google.android.gms.internal.ads.a.v("country=", Internal.sanitize(this.country), arrayList);
        Location location = this.location;
        if (location != null) {
            arrayList.add("location=" + location);
        }
        if (!this.type.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        if (!this.tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("tags=", Internal.sanitize(this.tags), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("instructions=", Internal.sanitize(this.instructions), arrayList);
        com.google.android.gms.internal.ads.a.o(this.phone_number, "phone_number=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.alternative_number, "alternative_number=", arrayList);
        com.google.android.gms.internal.ads.a.v("contact_name=", Internal.sanitize(this.contact_name), arrayList);
        arrayList.add("market_place_id=" + this.market_place_id);
        arrayList.add("marketplace_business_line=" + this.marketplace_business_line);
        com.google.android.gms.internal.ads.a.v("phone=", Internal.sanitize(this.phone), arrayList);
        com.google.android.gms.internal.ads.a.v("alternate_phone=", Internal.sanitize(this.alternate_phone), arrayList);
        if (!this.address_category.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("address_category=", arrayList, this.address_category);
        }
        AddressMeta addressMeta = this.meta;
        if (addressMeta != null) {
            arrayList.add("meta=" + addressMeta);
        }
        CompatibilityFields compatibilityFields = this.compatibility_fields;
        if (compatibilityFields != null) {
            arrayList.add("compatibility_fields=" + compatibilityFields);
        }
        com.google.android.gms.internal.ads.a.v("address_line_2=", Internal.sanitize(this.address_line_2), arrayList);
        EntityMeta entityMeta = this.entity_meta;
        if (entityMeta != null) {
            arrayList.add("entity_meta=" + entityMeta);
        }
        com.google.android.gms.internal.ads.a.v("rg_edited_address=", Internal.sanitize(this.rg_edited_address), arrayList);
        com.google.android.gms.internal.ads.a.v("voice_directions_s3_uri=", Internal.sanitize(this.voice_directions_s3_uri), arrayList);
        UserIntent userIntent = this.user_intent;
        if (userIntent != null) {
            arrayList.add("user_intent=" + userIntent);
        }
        AccountDetails accountDetails = this.account_details;
        if (accountDetails != null) {
            arrayList.add("account_details=" + accountDetails);
        }
        arrayList.add("state_code=" + this.state_code);
        AddressMedia addressMedia = this.address_media;
        if (addressMedia != null) {
            arrayList.add("address_media=" + addressMedia);
        }
        com.google.android.gms.internal.ads.a.v("geo_hash=", Internal.sanitize(this.geo_hash), arrayList);
        com.google.android.gms.internal.ads.a.v("floor=", Internal.sanitize(this.floor), arrayList);
        TowerInfo towerInfo = this.tower_info;
        if (towerInfo != null) {
            arrayList.add("tower_info=" + towerInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "Address{", "}", null, 56);
    }

    public Address() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 255, null);
    }

    public Address(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, Location location, @NotNull List<String> list, @NotNull String str14, @NotNull List<String> list2, @NotNull String str15, long j2, long j3, @NotNull String str16, @NotNull MarketPlaceId marketPlaceId, @NotNull BusinessLine businessLine, @NotNull String str17, @NotNull String str18, @NotNull List<? extends AddressCategory> list3, AddressMeta addressMeta, CompatibilityFields compatibilityFields, @NotNull String str19, EntityMeta entityMeta, @NotNull String str20, @NotNull String str21, UserIntent userIntent, AccountDetails accountDetails, @NotNull InSubdivision inSubdivision, AddressMedia addressMedia, @NotNull String str22, @NotNull String str23, TowerInfo towerInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.formatted_address = str;
        this.address_line = str2;
        this.subpremise = str3;
        this.premise = str4;
        this.street = str5;
        this.sublocality = str6;
        this.locality = str7;
        this.landmark = str8;
        this.city = str9;
        this.district = str10;
        this.state = str11;
        this.postal_code = str12;
        this.country = str13;
        this.location = location;
        this.category = str14;
        this.instructions = str15;
        this.phone_number = j2;
        this.alternative_number = j3;
        this.contact_name = str16;
        this.market_place_id = marketPlaceId;
        this.marketplace_business_line = businessLine;
        this.phone = str17;
        this.alternate_phone = str18;
        this.meta = addressMeta;
        this.compatibility_fields = compatibilityFields;
        this.address_line_2 = str19;
        this.entity_meta = entityMeta;
        this.rg_edited_address = str20;
        this.voice_directions_s3_uri = str21;
        this.user_intent = userIntent;
        this.account_details = accountDetails;
        this.state_code = inSubdivision;
        this.address_media = addressMedia;
        this.geo_hash = str22;
        this.floor = str23;
        this.tower_info = towerInfo;
        this.type = Internal.immutableCopyOf("type", list);
        this.tags = Internal.immutableCopyOf("tags", list2);
        this.address_category = Internal.immutableCopyOf("address_category", list3);
    }
}
