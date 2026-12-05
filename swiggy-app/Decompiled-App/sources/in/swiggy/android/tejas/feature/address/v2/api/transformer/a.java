package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.locationplatform.centraladdressservice.v1.Address;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressAccuracy;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressComponent;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressDefaulting;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressDormancy;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressIntelligence;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressMedia;
import com.swiggy.locationplatform.centraladdressservice.v1.ClientCtx;
import com.swiggy.locationplatform.centraladdressservice.v1.EnrichedAddress;
import com.swiggy.locationplatform.centraladdressservice.v1.EntityCtx;
import com.swiggy.locationplatform.centraladdressservice.v1.EntityType;
import com.swiggy.locationplatform.centraladdressservice.v1.Image;
import com.swiggy.locationplatform.centraladdressservice.v1.RequestCtx;
import com.swiggy.locationplatform.centraladdressservice.v1.SuggestedAddress;
import com.swiggy.locationplatform.centraladdressservice.v1.UserIntent;
import com.swiggy.locationplatform.centraladdressservice.v1.VoiceDirections;
import com.swiggy.locationplatform.shared.v1.Location;
import com.swiggy.platform.shared.marketplace.v1.MarketPlaceId;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:78:0x012d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    public static final Address a(in.swiggy.android.tejas.feature.address.model.d dVar) {
        ?? arrayList;
        Object obj;
        String id;
        String name;
        String addressString = dVar.getAddressString();
        String str = addressString == null ? "" : addressString;
        String flatNo = dVar.getFlatNo();
        String str2 = flatNo == null ? "" : flatNo;
        String addressLine2 = dVar.getAddressLine2();
        String str3 = addressLine2 == null ? "" : addressLine2;
        String city = dVar.getCity();
        String str4 = city == null ? "" : city;
        String area = dVar.getArea();
        String str5 = area == null ? "" : area;
        Location location = new Location(dVar.getLatitude(), dVar.getLongitude(), null, 4, null);
        String directionsToReach = dVar.getDirectionsToReach();
        String str6 = directionsToReach == null ? "" : directionsToReach;
        String name2 = dVar.getName();
        String str7 = name2 == null ? "" : name2;
        String number = dVar.getNumber();
        String str8 = number == null ? "" : number;
        String voiceDirectionsUri = dVar.getVoiceDirectionsUri();
        String str9 = voiceDirectionsUri == null ? "" : voiceDirectionsUri;
        List imageS3Uris = dVar.getImageS3Uris();
        if (imageS3Uris != null) {
            List list = imageS3Uris;
            arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Image((String) it.next(), null, null, null, null, 30, null));
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        ?? r13 = arrayList;
        String voiceDirectionsUri2 = dVar.getVoiceDirectionsUri();
        AddressMedia addressMedia = new AddressMedia(r13, new VoiceDirections(voiceDirectionsUri2 == null ? "" : voiceDirectionsUri2, 0, null, 6, null), null, null, 12, null);
        String postalCode = dVar.getPostalCode();
        String str10 = postalCode == null ? "" : postalCode;
        String alternateNumber = dVar.getAlternateNumber();
        String str11 = alternateNumber == null ? "" : alternateNumber;
        MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN market_place_id_swiggy_in = MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN.INSTANCE;
        String addressAnnotation = dVar.getAddressAnnotation();
        if (addressAnnotation == null) {
            obj = AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE;
        } else {
            int iHashCode = addressAnnotation.hashCode();
            if (iHashCode != -524144264) {
                if (iHashCode != 2255103) {
                    if (iHashCode == 2702129 && addressAnnotation.equals("Work")) {
                        obj = AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE;
                    } else {
                        obj = AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE;
                    }
                } else if (addressAnnotation.equals("Home")) {
                    obj = AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE;
                } else {
                    obj = AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE;
                }
            } else if (addressAnnotation.equals("Friends and Family")) {
                obj = AddressCategory.ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE;
            } else {
                obj = AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE;
            }
        }
        List listC = z.c(obj);
        String annotationString = dVar.getAnnotationString();
        if (annotationString == null) {
            annotationString = "";
        }
        List listC2 = z.c(annotationString);
        List type = dVar.getType();
        if (type == null) {
            type = EmptyList.f87280a;
        }
        List list2 = type;
        String floor = dVar.getFloor();
        String str12 = floor == null ? "" : floor;
        TowerInfo towerInfo = dVar.getTowerInfo();
        com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo towerInfo2 = null;
        if (towerInfo != null && (id = towerInfo.getId()) != null && id.length() != 0 && (name = towerInfo.getName()) != null && name.length() != 0) {
            towerInfo2 = new com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo(towerInfo.getId(), towerInfo.getName(), null, 4, null);
        }
        return new Address(str, str2, null, null, null, null, str5, "", str4, null, null, str10, null, location, list2, null, listC2, str6, 0L, 0L, str7, market_place_id_swiggy_in, null, str8, str11, listC, null, null, str3, null, null, str9, null, null, null, addressMedia, null, str12, towerInfo2, null, 1816958524, 151, null);
    }

    public static final String b(AddressCategory addressCategory) {
        if (Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE)) {
            return "Home";
        }
        if (Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE)) {
            return "Work";
        }
        return (!Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE) && Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE)) ? "Friends and Family" : "Other";
    }

    public static final EntityCtx c(String str) {
        if (str == null) {
            str = "";
        }
        return new EntityCtx(EntityType.ENTITY_TYPE_CUSTOMER.INSTANCE, str, null, null, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024d  */
    /* JADX WARN: Code duplicated, block: B:34:0x012b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0131  */
    /* JADX WARN: Code duplicated, block: B:37:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x017c  */
    public static final in.swiggy.android.tejas.feature.address.model.Address d(EnrichedAddress enrichedAddress) {
        Address actual_address;
        String voice_directions_s3_uri;
        List list;
        AddressDormancy addressDormancyIs_6m_dormant;
        String short_name;
        List<AddressComponent> address_components;
        Object next;
        AddressAccuracy address_accuracy;
        AddressMedia address_media;
        List<Image> images;
        AddressMedia address_media2;
        VoiceDirections voice_directions;
        int iValueOf = 0;
        enrichedAddress.getClass();
        in.swiggy.android.tejas.feature.address.model.Address address = new in.swiggy.android.tejas.feature.address.model.Address();
        address.Q0(enrichedAddress.getId());
        Address actual_address2 = enrichedAddress.getActual_address();
        if (actual_address2 == null) {
            actual_address2 = new Address(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 255, null);
        }
        address.v0(actual_address2.getFormatted_address());
        address.S0(actual_address2.getLandmark());
        address.N0(actual_address2.getAddress_line());
        address.t0(actual_address2.getAddress_line_2());
        address.z0(actual_address2.getLocality());
        Location location = actual_address2.getLocation();
        double weighted_order_share_score = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        address.T0(location != null ? location.getLat() : 0.0d);
        Location location2 = actual_address2.getLocation();
        address.U0(location2 != null ? location2.getLng() : 0.0d);
        if (!actual_address2.getAddress_category().isEmpty()) {
            address.q0(b(actual_address2.getAddress_category().get(0)));
        }
        address.A0(actual_address2.getCity());
        address.K0(actual_address2.getInstructions());
        address.Z0(actual_address2.getContact_name());
        address.B0(actual_address2.getPhone());
        address.x0(actual_address2.getTags().get(0));
        AddressIntelligence intelligence_block = enrichedAddress.getIntelligence_block();
        address.f1(intelligence_block != null ? Integer.valueOf(intelligence_block.getAddress_recency()) : 0);
        Address actual_address3 = enrichedAddress.getActual_address();
        if (actual_address3 == null || (address_media2 = actual_address3.getAddress_media()) == null || (voice_directions = address_media2.getVoice_directions()) == null || (voice_directions_s3_uri = voice_directions.getUri()) == null) {
            actual_address = enrichedAddress.getActual_address();
            if (actual_address != null) {
                voice_directions_s3_uri = actual_address.getVoice_directions_s3_uri();
            } else {
                voice_directions_s3_uri = null;
            }
        } else {
            if (voice_directions_s3_uri.length() <= 0) {
                voice_directions_s3_uri = null;
            }
            if (voice_directions_s3_uri == null) {
                actual_address = enrichedAddress.getActual_address();
                if (actual_address != null) {
                    voice_directions_s3_uri = actual_address.getVoice_directions_s3_uri();
                } else {
                    voice_directions_s3_uri = null;
                }
            }
        }
        address.p1(voice_directions_s3_uri);
        Address actual_address4 = enrichedAddress.getActual_address();
        if (actual_address4 == null || (address_media = actual_address4.getAddress_media()) == null || (images = address_media.getImages()) == null) {
            list = EmptyList.f87280a;
        } else {
            List<Image> list2 = images;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Image) it.next()).getUri());
            }
            boolean zIsEmpty = arrayList.isEmpty();
            list = arrayList;
            if (zIsEmpty) {
                list = null;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
        }
        address.R0(list);
        Address actual_address5 = enrichedAddress.getActual_address();
        String postal_code = actual_address5 != null ? actual_address5.getPostal_code() : null;
        if (postal_code == null) {
            postal_code = "";
        }
        address.b1(postal_code);
        AddressDefaulting defaulting_info = enrichedAddress.getDefaulting_info();
        if (defaulting_info != null) {
            weighted_order_share_score = defaulting_info.getWeighted_order_share_score();
        }
        address.s1(weighted_order_share_score);
        AddressIntelligence intelligence_block2 = enrichedAddress.getIntelligence_block();
        if (intelligence_block2 != null && (address_accuracy = intelligence_block2.getAddress_accuracy()) != null) {
            iValueOf = Integer.valueOf(address_accuracy.getF26884a());
        }
        address.p0(iValueOf);
        address.G0(Long.valueOf(enrichedAddress.getCreated_at()));
        address.m1(Long.valueOf(enrichedAddress.getUpdated_at()));
        AddressIntelligence intelligence_block3 = enrichedAddress.getIntelligence_block();
        if (intelligence_block3 == null || (addressDormancyIs_6m_dormant = intelligence_block3.getIs_6m_dormant()) == null) {
            addressDormancyIs_6m_dormant = AddressDormancy.ADDRESS_DORMANCY_INVALID.INSTANCE;
        }
        address.L0(Intrinsics.e(addressDormancyIs_6m_dormant, AddressDormancy.ADDRESS_DORMANCY_VALID.INSTANCE));
        String alternate_phone = actual_address2.getAlternate_phone();
        address.w0(alternate_phone != null ? alternate_phone : "");
        String floor = actual_address2.getFloor();
        if (floor.length() == 0) {
            floor = null;
        }
        address.O0(floor);
        com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo tower_info = actual_address2.getTower_info();
        address.k1(tower_info != null ? new TowerInfo(tower_info.getId(), tower_info.getName()) : null);
        SuggestedAddress suggested_address = enrichedAddress.getSuggested_address();
        if (suggested_address == null || (address_components = suggested_address.getAddress_components()) == null) {
            short_name = null;
        } else {
            Iterator<T> it2 = address_components.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String short_name2 = ((AddressComponent) next).getShort_name();
                if (short_name2 != null && short_name2.length() != 0) {
                    break;
                }
            }
            AddressComponent addressComponent = (AddressComponent) next;
            if (addressComponent != null) {
                short_name = addressComponent.getShort_name();
            } else {
                short_name = null;
            }
        }
        address.a1(short_name);
        UserIntent user_intent = actual_address2.getUser_intent();
        if ((user_intent != null ? user_intent.getAddress_category() : null) != null) {
            UserIntent user_intent2 = actual_address2.getUser_intent();
            user_intent2.getClass();
            address.o1(b(user_intent2.getAddress_category()));
        }
        return address;
    }

    public static final RequestCtx e(String str) {
        MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN market_place_id_swiggy_in = MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN.INSTANCE;
        if (str == null) {
            str = "";
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        ByteString byteString = null;
        return new RequestCtx(market_place_id_swiggy_in, null, new ClientCtx(str, "android-consumer-app", byteString, 4, defaultConstructorMarker), null, byteString, 26, defaultConstructorMarker);
    }
}
