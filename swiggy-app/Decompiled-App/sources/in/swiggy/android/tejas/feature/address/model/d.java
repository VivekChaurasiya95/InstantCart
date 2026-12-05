package in.swiggy.android.tejas.feature.address.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R$\u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0006\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010\nR$\u00103\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\nR$\u00106\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\b\"\u0004\b8\u0010\nR$\u00109\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\b\"\u0004\b;\u0010\nR*\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010C\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\b\"\u0004\bE\u0010\nR$\u0010F\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0006\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010\nR$\u0010I\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\b\"\u0004\bK\u0010\nR*\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010>\u001a\u0004\bM\u0010@\"\u0004\bN\u0010BR$\u0010O\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\b\"\u0004\bQ\u0010\nR$\u0010S\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X\u0082\u0001\u0002YZ¨\u0006["}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/d;", "", "<init>", "()V", "", "name", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "K", "(Ljava/lang/String;)V", "number", "q", "L", "addressString", "c", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "landmark", "l", "G", EntityTileTextContainer.AREA, "f", "A", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "g", "B", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "D", "m", "()D", "H", "(D)V", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "o", "J", "flatNo", "i", "addressAnnotation", "a", "v", "", "reverseGeoCodeFailed", "Z", "getReverseGeoCodeFailed", "()Z", "N", "(Z)V", "addressLine2", "b", "w", "directionsToReach", "h", "C", "annotationString", "e", "z", "voiceDirectionsUri", "u", "Q", "", "imageS3Uris", "Ljava/util/List;", "k", "()Ljava/util/List;", "F", "(Ljava/util/List;)V", "postalCode", "r", "M", "launchSource", "n", "I", "alternateNumber", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "y", "type", "t", "P", "floor", "j", "E", "Lin/swiggy/android/tejas/feature/address/model/TowerInfo;", "towerInfo", "Lin/swiggy/android/tejas/feature/address/model/TowerInfo;", "s", "()Lin/swiggy/android/tejas/feature/address/model/TowerInfo;", "O", "(Lin/swiggy/android/tejas/feature/address/model/TowerInfo;)V", "Lin/swiggy/android/tejas/feature/address/model/i;", "Lin/swiggy/android/tejas/feature/address/model/k;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class d {

    @SerializedName("annotation")
    private String addressAnnotation;

    @SerializedName("address_line_2")
    private String addressLine2;

    @SerializedName("address")
    private String addressString;

    @SerializedName("alternate_number")
    private String alternateNumber;
    private String annotationString;

    @SerializedName(EntityTileTextContainer.AREA)
    private String area;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private String city;

    @SerializedName("instructions")
    private String directionsToReach;

    @SerializedName("flat_no")
    private String flatNo;

    @SerializedName("floor")
    private String floor;

    @SerializedName("image_s3_uris")
    private List<String> imageS3Uris;

    @SerializedName("landmark")
    private String landmark;

    @SerializedName("lat")
    private double latitude;
    private String launchSource;

    @SerializedName("lng")
    private double longitude;

    @SerializedName("name")
    private String name;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    private String number;

    @SerializedName("postal_code")
    private String postalCode;

    @SerializedName("reverse_geo_code_failed")
    private boolean reverseGeoCodeFailed;

    @SerializedName("tower_info")
    private TowerInfo towerInfo;

    @SerializedName("type")
    private List<String> type;

    @SerializedName("voice_directions_s3_uri")
    private String voiceDirectionsUri;

    private d() {
        this.alternateNumber = "";
    }

    public final void A(String str) {
        this.area = str;
    }

    public final void B(String str) {
        this.city = str;
    }

    public final void C(String str) {
        this.directionsToReach = str;
    }

    public final void D(String str) {
        this.flatNo = str;
    }

    public final void E(String str) {
        this.floor = str;
    }

    public final void F(List list) {
        this.imageS3Uris = list;
    }

    public final void G(String str) {
        this.landmark = str;
    }

    public final void H(double d2) {
        this.latitude = d2;
    }

    public final void I(String str) {
        this.launchSource = str;
    }

    public final void J(double d2) {
        this.longitude = d2;
    }

    public final void K(String str) {
        this.name = str;
    }

    public final void L(String str) {
        this.number = str;
    }

    public final void M(String str) {
        this.postalCode = str;
    }

    public final void N(boolean z) {
        this.reverseGeoCodeFailed = z;
    }

    public final void O(TowerInfo towerInfo) {
        this.towerInfo = towerInfo;
    }

    public final void P(List list) {
        this.type = list;
    }

    public final void Q(String str) {
        this.voiceDirectionsUri = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddressAnnotation() {
        return this.addressAnnotation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAddressString() {
        return this.addressString;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAlternateNumber() {
        return this.alternateNumber;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAnnotationString() {
        return this.annotationString;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDirectionsToReach() {
        return this.directionsToReach;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getFlatNo() {
        return this.flatNo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getFloor() {
        return this.floor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final List getImageS3Uris() {
        return this.imageS3Uris;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getLandmark() {
        return this.landmark;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getLaunchSource() {
        return this.launchSource;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final TowerInfo getTowerInfo() {
        return this.towerInfo;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final List getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getVoiceDirectionsUri() {
        return this.voiceDirectionsUri;
    }

    public final void v(String str) {
        this.addressAnnotation = str;
    }

    public final void w(String str) {
        this.addressLine2 = str;
    }

    public final void x(String str) {
        this.addressString = str;
    }

    public final void y(String str) {
        this.alternateNumber = str;
    }

    public final void z(String str) {
        this.annotationString = str;
    }

    public /* synthetic */ d(int i2) {
        this();
    }
}
