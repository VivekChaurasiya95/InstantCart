package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.locationplatform.centraladdressservice.v1.AccountDetails;
import com.swiggy.locationplatform.centraladdressservice.v1.Address;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressCategory;
import com.swiggy.locationplatform.centraladdressservice.v1.AddressMedia;
import com.swiggy.locationplatform.centraladdressservice.v1.Image;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r43v1, types: [com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.jvm.internal.DefaultConstructorMarker, okio.ByteString] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final Address a(in.swiggy.android.tejas.feature.address.model.d dVar, in.swiggy.android.tejas.feature.address.model.b bVar) {
        ?? arrayList;
        String id;
        String name;
        String addressString = dVar.getAddressString();
        String str = addressString == null ? "" : addressString;
        String flatNo = dVar.getFlatNo();
        String str2 = flatNo == null ? "" : flatNo;
        String addressLine2 = dVar.getAddressLine2();
        String str3 = addressLine2 == null ? "" : addressLine2;
        String landmark = dVar.getLandmark();
        String str4 = landmark == null ? "" : landmark;
        String city = dVar.getCity();
        String str5 = city == null ? "" : city;
        String area = dVar.getArea();
        String str6 = area == null ? "" : area;
        Location location = new Location(dVar.getLatitude(), dVar.getLongitude(), null, 4, null);
        String directionsToReach = dVar.getDirectionsToReach();
        String str7 = directionsToReach == null ? "" : directionsToReach;
        String name2 = dVar.getName();
        String str8 = name2 == null ? "" : name2;
        String number = dVar.getNumber();
        String str9 = number == null ? "" : number;
        String voiceDirectionsUri = dVar.getVoiceDirectionsUri();
        String str10 = voiceDirectionsUri == null ? "" : voiceDirectionsUri;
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
        ?? r14 = arrayList;
        String voiceDirectionsUri2 = dVar.getVoiceDirectionsUri();
        AddressMedia addressMedia = new AddressMedia(r14, new VoiceDirections(voiceDirectionsUri2 == null ? "" : voiceDirectionsUri2, 0, null, 6, null), null, null, 12, null);
        String postalCode = dVar.getPostalCode();
        String str11 = postalCode == null ? "" : postalCode;
        String alternateNumber = dVar.getAlternateNumber();
        String str12 = alternateNumber == null ? "" : alternateNumber;
        MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN market_place_id_swiggy_in = MarketPlaceId.MARKET_PLACE_ID_SWIGGY_IN.INSTANCE;
        List listC = z.c(b(dVar));
        String annotationString = dVar.getAnnotationString();
        if (annotationString == null) {
            annotationString = "";
        }
        List listC2 = z.c(annotationString);
        ?? towerInfo = 0;
        towerInfo = 0;
        towerInfo = 0;
        towerInfo = 0;
        towerInfo = 0;
        UserIntent userIntent = new UserIntent(b(dVar), towerInfo, 2, towerInfo);
        AccountDetails accountDetails = new AccountDetails(bVar.a(), bVar.b(), null, 4, null);
        List type = dVar.getType();
        if (type == null) {
            type = EmptyList.f87280a;
        }
        List list2 = type;
        String floor = dVar.getFloor();
        String str13 = floor == null ? "" : floor;
        TowerInfo towerInfo2 = dVar.getTowerInfo();
        if (towerInfo2 != null && (id = towerInfo2.getId()) != null && id.length() != 0 && (name = towerInfo2.getName()) != null && name.length() != 0) {
            towerInfo = new com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo(towerInfo2.getId(), towerInfo2.getName(), null, 4, null);
        }
        return new Address(str, str2, null, null, null, null, str6, str4, str5, null, null, str11, null, location, list2, null, listC2, str7, 0L, 0L, str8, market_place_id_swiggy_in, null, str9, str12, listC, null, null, str3, null, null, str10, userIntent, accountDetails, null, addressMedia, null, str13, towerInfo, null, 1816958524, 148, null);
    }

    public static final AddressCategory b(in.swiggy.android.tejas.feature.address.model.d dVar) {
        String addressAnnotation = dVar.getAddressAnnotation();
        if (addressAnnotation != null) {
            int iHashCode = addressAnnotation.hashCode();
            if (iHashCode != -524144264) {
                if (iHashCode != 2255103) {
                    if (iHashCode == 2702129 && addressAnnotation.equals("Work")) {
                        return AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE;
                    }
                } else if (addressAnnotation.equals("Home")) {
                    return AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE;
                }
            } else if (addressAnnotation.equals("Friends and Family")) {
                return AddressCategory.ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE;
            }
        }
        return AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE;
    }

    public static final String c(AddressCategory addressCategory) {
        if (Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_HOME.INSTANCE)) {
            return "Home";
        }
        if (Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_WORK.INSTANCE)) {
            return "Work";
        }
        if (Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_FRIENDS_AND_FAMILY.INSTANCE)) {
            return "Friends and Family";
        }
        if (Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_OTHER.INSTANCE) || Intrinsics.e(addressCategory, AddressCategory.ADDRESS_CATEGORY_INVALID.INSTANCE) || (addressCategory instanceof AddressCategory.Unrecognized) || addressCategory == null) {
            return "Other";
        }
        p.j();
        return null;
    }

    public static final in.swiggy.android.tejas.feature.address.model.Address d(Address address, String str) {
        String voice_directions_s3_uri;
        ArrayList arrayList;
        String str2;
        AddressCategory address_category;
        List<Image> images;
        VoiceDirections voice_directions;
        str.getClass();
        in.swiggy.android.tejas.feature.address.model.Address address2 = new in.swiggy.android.tejas.feature.address.model.Address();
        address2.Q0(str);
        address2.v0(address.getFormatted_address());
        address2.z0(address.getLocality());
        address2.N0(address.getAddress_line());
        address2.A0(address.getCity());
        address2.Z0(address.getContact_name());
        address2.B0(address.getPhone());
        address2.S0(address.getLandmark());
        Location location = address.getLocation();
        double lng = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        address2.T0(location != null ? location.getLat() : 0.0d);
        Location location2 = address.getLocation();
        if (location2 != null) {
            lng = location2.getLng();
        }
        address2.U0(lng);
        address2.e1(Boolean.FALSE);
        address2.t0(address.getAddress_line_2());
        address2.K0(address.getInstructions());
        AddressMedia address_media = address.getAddress_media();
        if (address_media == null || (voice_directions = address_media.getVoice_directions()) == null || (voice_directions_s3_uri = voice_directions.getUri()) == null) {
            voice_directions_s3_uri = address.getVoice_directions_s3_uri();
        }
        address2.p1(voice_directions_s3_uri);
        AddressMedia address_media2 = address.getAddress_media();
        if (address_media2 == null || (images = address_media2.getImages()) == null) {
            arrayList = null;
        } else {
            List<Image> list = images;
            arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Image) it.next()).getUri());
            }
        }
        address2.R0(arrayList);
        address2.b1(address.getPostal_code());
        address2.w0(address.getAlternate_phone());
        if (address.getTags().isEmpty()) {
            str2 = null;
        } else {
            String str3 = address.getTags().get(0);
            if (str3.length() == 0) {
                str3 = null;
            }
            str2 = str3;
        }
        address2.x0(str2);
        address2.q0(c((address.getAddress_category().isEmpty() || str2 == null) ? null : address.getAddress_category().get(0)));
        if (address.getUser_intent() == null || str2 == null) {
            address_category = null;
        } else {
            UserIntent user_intent = address.getUser_intent();
            user_intent.getClass();
            address_category = user_intent.getAddress_category();
        }
        address2.o1(c(address_category));
        String floor = address.getFloor();
        if (floor.length() == 0) {
            floor = null;
        }
        address2.O0(floor);
        com.swiggy.locationplatform.centraladdressservice.v1.TowerInfo tower_info = address.getTower_info();
        address2.k1(tower_info != null ? new TowerInfo(tower_info.getId(), tower_info.getName()) : null);
        return address2;
    }
}
