package in.swiggy.android.instamart.imapplauncher;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/instamart/imapplauncher/b;", "", "", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "b", "descriptionPartOne", "c", "descriptionPartTwo", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "e", "positiveCtaText", "negativeCtaText", "Lin/swiggy/android/instamart/imapplauncher/b$a;", "Lin/swiggy/android/instamart/imapplauncher/b$a;", "()Lin/swiggy/android/instamart/imapplauncher/b$a;", "lottieInfo", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("descriptionPartOne")
    private final String descriptionPartOne;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("descriptionPartTwo")
    private final String descriptionPartTwo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("positiveCtaText")
    private final String positiveCtaText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("negativeCtaText")
    private final String negativeCtaText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lottieInfo")
    private final a lottieInfo;

    public b(String str, String str2, String str3, String str4, String str5, a aVar) {
        this.title = str;
        this.descriptionPartOne = str2;
        this.descriptionPartTwo = str3;
        this.positiveCtaText = str4;
        this.negativeCtaText = str5;
        this.lottieInfo = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescriptionPartOne() {
        return this.descriptionPartOne;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescriptionPartTwo() {
        return this.descriptionPartTwo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getLottieInfo() {
        return this.lottieInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getNegativeCtaText() {
        return this.negativeCtaText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPositiveCtaText() {
        return this.positiveCtaText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.descriptionPartOne, bVar.descriptionPartOne) && Intrinsics.e(this.descriptionPartTwo, bVar.descriptionPartTwo) && Intrinsics.e(this.positiveCtaText, bVar.positiveCtaText) && Intrinsics.e(this.negativeCtaText, bVar.negativeCtaText) && Intrinsics.e(this.lottieInfo, bVar.lottieInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionPartOne;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descriptionPartTwo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.positiveCtaText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.negativeCtaText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        a aVar = this.lottieInfo;
        return iHashCode5 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.descriptionPartOne;
        String str3 = this.descriptionPartTwo;
        String str4 = this.positiveCtaText;
        String str5 = this.negativeCtaText;
        a aVar = this.lottieInfo;
        StringBuilder sbW = w.w("ImAppLauncherConfig(title=", str, ", descriptionPartOne=", str2, ", descriptionPartTwo=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", positiveCtaText=", str4, ", negativeCtaText=");
        sbW.append(str5);
        sbW.append(", lottieInfo=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/instamart/imapplauncher/b$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setLottieUrl", "(Ljava/lang/String;)V", "lottieUrl", "b", "setRepeatCount", "repeatCount", "c", "setRepeatMode", "repeatMode", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @SerializedName("lottieUrl")
        private String lottieUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("repeatCount")
        private String repeatCount;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @SerializedName("repeatMode")
        private String repeatMode;

        public a(String str, String str2, String str3) {
            this.lottieUrl = str;
            this.repeatCount = str2;
            this.repeatMode = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLottieUrl() {
            return this.lottieUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRepeatCount() {
            return this.repeatCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getRepeatMode() {
            return this.repeatMode;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.lottieUrl, aVar.lottieUrl) && Intrinsics.e(this.repeatCount, aVar.repeatCount) && Intrinsics.e(this.repeatMode, aVar.repeatMode);
        }

        public final int hashCode() {
            String str = this.lottieUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.repeatCount;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.repeatMode;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            String str = this.lottieUrl;
            String str2 = this.repeatCount;
            return l.v(w.w("LottieInfo(lottieUrl=", str, ", repeatCount=", str2, ", repeatMode="), this.repeatMode, ")");
        }

        public a() {
            this(null, null, null);
        }
    }

    public b() {
        this(null, null, null, null, null, null);
    }
}
