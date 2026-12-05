package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import android.location.Address;
import android.text.TextUtils;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 _2\u00020\u0001:\u0001KR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR$\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\bR\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R$\u0010B\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0004\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\bR$\u0010E\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010\u0004\u001a\u0004\bF\u0010\u0006\"\u0004\bG\u0010\bR*\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010H8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bO\u0010\u0004R\u0018\u0010P\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bP\u0010\u0004R\u0018\u0010Q\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bQ\u0010\u0004R$\u0010R\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0004\u001a\u0004\bS\u0010\u0006\"\u0004\bT\u0010\bR$\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\\\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0004\u001a\u0004\b]\u0010\u0006\"\u0004\b^\u0010\b¨\u0006`"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/GeocodedAddress;", "Ljava/io/Serializable;", "", "featureName", "Ljava/lang/String;", "getFeatureName", "()Ljava/lang/String;", "setFeatureName", "(Ljava/lang/String;)V", "", "maxAddressLineIndex", "I", "getMaxAddressLineIndex", "()I", "setMaxAddressLineIndex", "(I)V", "adminArea", "getAdminArea", "setAdminArea", "subAdminArea", "getSubAdminArea", "setSubAdminArea", b.LOCALITY, "getLocality", "setLocality", "subLocality", "m", "setSubLocality", "thoroughfare", "getThoroughfare", "setThoroughfare", "subThoroughfare", "getSubThoroughfare", "setSubThoroughfare", "premises", "k", "setPremises", "postalCode", "j", "setPostalCode", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "getCountryCode", "setCountryCode", "countryName", "getCountryName", "setCountryName", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "D", "g", "()D", "setLatitude", "(D)V", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "h", "setLongitude", "", "hasLatitude", "Z", "getHasLatitude", "()Z", "setHasLatitude", "(Z)V", "hasLongitude", "getHasLongitude", "setHasLongitude", EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER, "getPhone", "setPhone", PaymentConstants.URL, "getUrl", "setUrl", "", "addressLines", "Ljava/util/List;", "a", "()Ljava/util/List;", "setAddressLines", "(Ljava/util/List;)V", "displayableAddress", EntityTileTextContainer.AREA, "areaAndState", b.CITY, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setCity", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "googlePlace", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "getGooglePlace", "()Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "setGooglePlace", "(Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;)V", "roofTopArea", "l", "setRoofTopArea", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GeocodedAddress implements Serializable {

    @NotNull
    public static final String TAG = "GeocodedAddress";

    @SerializedName("addressLines")
    private List<String> addressLines;

    @SerializedName("adminArea")
    private String adminArea;

    @SerializedName(EntityTileTextContainer.AREA)
    private String area;

    @SerializedName("areaAndState")
    private String areaAndState;

    @SerializedName(b.CITY)
    private String city;

    @SerializedName(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE)
    private String countryCode;

    @SerializedName("countryName")
    private String countryName;

    @SerializedName("displayableAddress")
    private String displayableAddress;

    @SerializedName("featureName")
    private String featureName;

    @SerializedName("googlePlace")
    private b googlePlace;

    @SerializedName("hasLatitude")
    private boolean hasLatitude;

    @SerializedName("hasLongitude")
    private boolean hasLongitude;

    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE)
    private double latitude;

    @SerializedName(b.LOCALITY)
    private String locality;

    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)
    private double longitude;

    @SerializedName("maxAddressLineIndex")
    private int maxAddressLineIndex;

    @SerializedName(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)
    private String phone;

    @SerializedName("postalCode")
    private String postalCode;

    @SerializedName("premises")
    private String premises;

    @SerializedName("roofTopArea")
    private String roofTopArea;

    @SerializedName("subAdminArea")
    private String subAdminArea;

    @SerializedName("subLocality")
    private String subLocality;

    @SerializedName("subThoroughfare")
    private String subThoroughfare;

    @SerializedName("thoroughfare")
    private String thoroughfare;

    @SerializedName(PaymentConstants.URL)
    private String url;

    public GeocodedAddress(Address address) {
        address.getClass();
        this.maxAddressLineIndex = -1;
        this.addressLines = new ArrayList(1);
        this.displayableAddress = "";
        this.area = "";
        this.areaAndState = "";
        this.city = "";
        this.roofTopArea = "";
        this.featureName = address.getFeatureName();
        this.adminArea = address.getAdminArea();
        this.countryCode = address.getCountryCode();
        this.countryName = address.getCountryName();
        this.hasLatitude = address.hasLatitude();
        this.hasLongitude = address.hasLongitude();
        this.locality = address.getLocality();
        this.latitude = address.getLatitude();
        this.longitude = address.getLongitude();
        this.maxAddressLineIndex = address.getMaxAddressLineIndex();
        this.addressLines = new ArrayList();
        int i2 = this.maxAddressLineIndex;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                List<String> list = this.addressLines;
                if (list != null) {
                    String addressLine = address.getAddressLine(i3);
                    addressLine.getClass();
                    list.add(addressLine);
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        this.areaAndState = c();
        this.phone = address.getPhone();
        this.postalCode = address.getPostalCode();
        this.premises = address.getPremises();
        this.subAdminArea = address.getSubAdminArea();
        this.subLocality = address.getSubLocality();
        this.subThoroughfare = address.getSubThoroughfare();
        this.thoroughfare = address.getThoroughfare();
        this.url = address.getUrl();
        this.city = address.getLocality();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddressLines() {
        return this.addressLines;
    }

    public final String b() {
        String strM;
        Collection collectionW0;
        if (com.bumptech.glide.d.a0(this.area)) {
            List<String> list = this.addressLines;
            String str = null;
            String strJoin = list != null ? TextUtils.join(",", list) : null;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            if (strJoin != null) {
                List listI = new Regex(",").i(strJoin);
                if (!listI.isEmpty()) {
                    ListIterator listIterator = listI.listIterator(listI.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            collectionW0 = EmptyList.f87280a;
                            break;
                        }
                        if (((String) listIterator.previous()).length() != 0) {
                            collectionW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    collectionW0 = EmptyList.f87280a;
                    break;
                }
                ref$ObjectRef.f87429a = collectionW0.toArray(new String[0]);
            }
            String[] strArr = (String[]) ref$ObjectRef.f87429a;
            int length = strArr != null ? strArr.length : 0;
            if (length > 3) {
                strM = w.m(strArr != null ? strArr[length - 3] : null, ", ", strArr != null ? strArr[length - 2] : null);
            } else {
                if (length == 3) {
                    if (strArr != null) {
                        str = strArr[length - 2];
                    }
                } else if (length <= 0) {
                    strM = "";
                } else if (strArr != null) {
                    str = strArr[0];
                }
                strM = str;
            }
            if (strM != null) {
                this.area = StringsKt.u0(strM).toString();
            }
        }
        return this.area;
    }

    public final String c() {
        String strM;
        Collection collectionW0;
        String str = this.areaAndState;
        if (str == null || str.length() == 0) {
            List<String> list = this.addressLines;
            String str2 = null;
            String strJoin = list != null ? TextUtils.join(",", list) : null;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            if (strJoin != null) {
                List listI = new Regex(",").i(strJoin);
                if (!listI.isEmpty()) {
                    ListIterator listIterator = listI.listIterator(listI.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            collectionW0 = EmptyList.f87280a;
                            break;
                        }
                        if (((String) listIterator.previous()).length() != 0) {
                            collectionW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    collectionW0 = EmptyList.f87280a;
                    break;
                }
                ref$ObjectRef.f87429a = collectionW0.toArray(new String[0]);
            }
            String[] strArr = (String[]) ref$ObjectRef.f87429a;
            int length = strArr != null ? strArr.length : 0;
            if (length > 3) {
                strM = w.m(strArr != null ? strArr[length - 3] : null, ", ", strArr != null ? strArr[length - 2] : null);
            } else {
                if (length == 3) {
                    if (strArr != null) {
                        str2 = strArr[length - 2];
                    }
                } else if (length <= 0) {
                    strM = "";
                } else if (strArr != null) {
                    str2 = strArr[0];
                }
                strM = str2;
            }
            if (strM != null) {
                this.areaAndState = StringsKt.u0(strM).toString();
            }
        }
        return this.areaAndState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    public final String e() {
        String string;
        String str = this.displayableAddress;
        if (str == null || str.length() == 0) {
            List<String> list = this.addressLines;
            if (list != null) {
                string = "";
                for (String str2 : list) {
                    if (StringsKt.u0(str2).toString().length() > 0) {
                        string = string.length() == 0 ? com.airbnb.lottie.compose.a.l(string, str2) : ((Object) string) + ", " + str2;
                    }
                }
            } else {
                string = "";
            }
            try {
                String str3 = this.featureName;
                if (str3 != null && new Regex(".*\\d+.*").f(str3)) {
                    string = StringsKt.u0(new Regex(this.featureName + ",").h(string, "")).toString();
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l(TAG, e2);
            }
            this.displayableAddress = StringsKt.u0(string).toString();
            if (com.bumptech.glide.d.e0(this.premises)) {
                String str4 = this.premises;
                boolean zE = false;
                if (str4 != null) {
                    String str5 = this.displayableAddress;
                    zE = Intrinsics.e(str5 != null ? Boolean.valueOf(StringsKt.K(str5, str4, false)) : null, Boolean.TRUE);
                }
                if (!zE) {
                    this.displayableAddress = w.m(this.premises, ", ", this.displayableAddress);
                }
            }
        }
        return this.displayableAddress;
    }

    public final String f() {
        String string;
        String str = this.displayableAddress;
        if (str != null && str.length() != 0) {
            return str;
        }
        List<String> list = this.addressLines;
        if (list == null || !(!list.isEmpty())) {
            string = "";
        } else {
            List<String> list2 = this.addressLines;
            string = w.k("", list2 != null ? (String) CollectionsKt.U(list2) : null);
        }
        try {
            String str2 = this.featureName;
            if (str2 != null && new Regex(".*\\d+.*").f(str2)) {
                string = StringsKt.u0(new Regex(this.featureName + ",").h(string, "")).toString();
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l(TAG, e2);
        }
        String string2 = StringsKt.u0(string).toString();
        if (!com.bumptech.glide.d.e0(this.premises)) {
            return string2;
        }
        String str3 = this.premises;
        boolean zE = false;
        if (str3 != null) {
            String str4 = this.displayableAddress;
            zE = Intrinsics.e(str4 != null ? Boolean.valueOf(StringsKt.K(str4, str3, false)) : null, Boolean.TRUE);
        }
        return !zE ? w.m(this.premises, ", ", string2) : string2;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final String i() {
        List<String> list;
        String str;
        List<String> list2 = this.addressLines;
        return (list2 == null || !(list2.isEmpty() ^ true) || (list = this.addressLines) == null || (str = list.get(0)) == null) ? "" : str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPremises() {
        return this.premises;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getRoofTopArea() {
        return this.roofTopArea;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSubLocality() {
        return this.subLocality;
    }

    public final b n() {
        b bVar = new b();
        g gVar = new g(0);
        e eVar = new e(null, null);
        gVar.c(this.latitude);
        gVar.d(this.longitude);
        eVar.b(gVar);
        bVar.u(this.subLocality);
        bVar.q(this.displayableAddress);
        bVar.s(this.areaAndState);
        bVar.t(this.featureName + ", " + this.premises);
        bVar.r(eVar);
        bVar.p(this.city);
        return bVar;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public GeocodedAddress(b bVar) {
        String strK;
        String strL;
        g location;
        g location2;
        this.maxAddressLineIndex = -1;
        this.addressLines = new ArrayList(1);
        this.displayableAddress = "";
        this.area = "";
        this.areaAndState = "";
        this.city = "";
        this.roofTopArea = "";
        e eVarF = bVar.getGeometry();
        double longitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.latitude = (eVarF == null || (location2 = eVarF.getLocation()) == null) ? 0.0d : location2.getLatitude();
        e eVarF2 = bVar.getGeometry();
        if (eVarF2 != null && (location = eVarF2.getLocation()) != null) {
            longitude = location.getLongitude();
        }
        this.longitude = longitude;
        this.premises = bVar.d();
        this.subLocality = bVar.k();
        this.displayableAddress = bVar.getFormattedAddress();
        String strK2 = bVar.k();
        if (strK2 != null && !StringsKt.T(strK2) && (strL = bVar.l()) != null && !StringsKt.T(strL)) {
            strK = w.m(bVar.k(), ", ", bVar.l());
        } else {
            String strL2 = bVar.l();
            if (strL2 != null && !StringsKt.T(strL2)) {
                strK = bVar.l();
            } else {
                strK = bVar.k();
            }
        }
        this.areaAndState = strK;
        this.city = bVar.c();
        this.area = bVar.getArea();
        this.roofTopArea = bVar.getRoofTopArea();
        this.googlePlace = bVar;
    }

    public GeocodedAddress(LatLng latLng, String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.maxAddressLineIndex = -1;
        this.addressLines = new ArrayList(1);
        this.areaAndState = "";
        this.roofTopArea = "";
        this.latitude = latLng.f21233a;
        this.longitude = latLng.b;
        this.postalCode = str4;
        this.displayableAddress = str;
        this.city = str2;
        this.area = str3;
    }
}
