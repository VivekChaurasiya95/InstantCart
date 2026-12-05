package in.swiggy.android.tejas.feature.irctc;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.c;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b.\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002\u0014\u0018R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\u0004\u0012\u0004\b\u000e\u0010\n\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR*\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR*\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0004\u0012\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR*\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0004\u0012\u0004\b\u001a\u0010\n\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR*\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u0004\u0012\u0004\b\u001e\u0010\n\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR*\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010\u0004\u0012\u0004\b\"\u0010\n\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR*\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010\u0004\u0012\u0004\b&\u0010\n\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR*\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010\u0004\u0012\u0004\b*\u0010\n\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR*\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010\u0004\u0012\u0004\b.\u0010\n\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\b¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/b;", "", "", "encodedIrctcData", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "getEncodedIrctcData$annotations", "()V", "phoneNo", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "n", "getPhoneNo$annotations", "platformNo", "e", "o", "getPlatformNo$annotations", "berth", "a", "k", "getBerth$annotations", "coach", "b", "l", "getCoach$annotations", "stationName", "g", "p", "getStationName$annotations", "trainStartDate", "j", "setTrainStartDate", "getTrainStartDate$annotations", "sourceStationCode", "f", "setSourceStationCode", "getSourceStationCode$annotations", "trainNumber", "i", "setTrainNumber", "getTrainNumber$annotations", "trainName", "h", "setTrainName", "getTrainName$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("berth")
    private String berth;

    @SerializedName("coach")
    private String coach;

    @SerializedName("encoded_payload")
    private String encodedIrctcData;

    @SerializedName("mobile_number")
    private String phoneNo;

    @SerializedName("platform_number")
    private String platformNo;

    @SerializedName("source_station_code")
    private String sourceStationCode;

    @SerializedName("station_name")
    private String stationName;

    @SerializedName("train_name")
    private String trainName;

    @SerializedName("train_number")
    private String trainNumber;

    @SerializedName("train_start_date")
    private String trainStartDate;

    /* JADX INFO: loaded from: classes7.dex */
    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.irctc.IrctcPayload", aVar, 10);
            l1Var.k("encoded_payload", true);
            l1Var.k("mobile_number", true);
            l1Var.k("platform_number", true);
            l1Var.k("berth", true);
            l1Var.k("coach", true);
            l1Var.k("station_name", true);
            l1Var.k("train_start_date", true);
            l1Var.k("source_station_code", true);
            l1Var.k("train_number", true);
            l1Var.k("train_name", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            String str = null;
            boolean z = true;
            String str2 = null;
            int i2 = 0;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            String str10 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                switch (iO) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str3 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str3);
                        i2 |= 1;
                        break;
                    case 1:
                        str4 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str4);
                        i2 |= 2;
                        break;
                    case 2:
                        str5 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str5);
                        i2 |= 4;
                        break;
                    case 3:
                        str6 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str6);
                        i2 |= 8;
                        break;
                    case 4:
                        str7 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str7);
                        i2 |= 16;
                        break;
                    case 5:
                        str8 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str8);
                        i2 |= 32;
                        break;
                    case 6:
                        str9 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str9);
                        i2 |= 64;
                        break;
                    case 7:
                        str10 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str10);
                        i2 |= 128;
                        break;
                    case 8:
                        str2 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str2);
                        i2 |= 256;
                        break;
                    case 9:
                        str = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str);
                        i2 |= 512;
                        break;
                    default:
                        c.f(iO);
                        return null;
                }
            }
            aVarB.c(serialDescriptor);
            return new b(i2, str3, str4, str5, str6, str7, str8, str9, str10, str2, str);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            bVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            b.q(bVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ b(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        if ((i2 & 1) == 0) {
            this.encodedIrctcData = null;
        } else {
            this.encodedIrctcData = str;
        }
        if ((i2 & 2) == 0) {
            this.phoneNo = null;
        } else {
            this.phoneNo = str2;
        }
        if ((i2 & 4) == 0) {
            this.platformNo = null;
        } else {
            this.platformNo = str3;
        }
        if ((i2 & 8) == 0) {
            this.berth = null;
        } else {
            this.berth = str4;
        }
        if ((i2 & 16) == 0) {
            this.coach = null;
        } else {
            this.coach = str5;
        }
        if ((i2 & 32) == 0) {
            this.stationName = null;
        } else {
            this.stationName = str6;
        }
        if ((i2 & 64) == 0) {
            this.trainStartDate = null;
        } else {
            this.trainStartDate = str7;
        }
        if ((i2 & 128) == 0) {
            this.sourceStationCode = null;
        } else {
            this.sourceStationCode = str8;
        }
        if ((i2 & 256) == 0) {
            this.trainNumber = null;
        } else {
            this.trainNumber = str9;
        }
        if ((i2 & 512) == 0) {
            this.trainName = null;
        } else {
            this.trainName = str10;
        }
    }

    public static final /* synthetic */ void q(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        if (bVar2.o(serialDescriptor) || bVar.encodedIrctcData != null) {
            bVar2.i(serialDescriptor, 0, z1.f88597a, bVar.encodedIrctcData);
        }
        if (bVar2.o(serialDescriptor) || bVar.phoneNo != null) {
            bVar2.i(serialDescriptor, 1, z1.f88597a, bVar.phoneNo);
        }
        if (bVar2.o(serialDescriptor) || bVar.platformNo != null) {
            bVar2.i(serialDescriptor, 2, z1.f88597a, bVar.platformNo);
        }
        if (bVar2.o(serialDescriptor) || bVar.berth != null) {
            bVar2.i(serialDescriptor, 3, z1.f88597a, bVar.berth);
        }
        if (bVar2.o(serialDescriptor) || bVar.coach != null) {
            bVar2.i(serialDescriptor, 4, z1.f88597a, bVar.coach);
        }
        if (bVar2.o(serialDescriptor) || bVar.stationName != null) {
            bVar2.i(serialDescriptor, 5, z1.f88597a, bVar.stationName);
        }
        if (bVar2.o(serialDescriptor) || bVar.trainStartDate != null) {
            bVar2.i(serialDescriptor, 6, z1.f88597a, bVar.trainStartDate);
        }
        if (bVar2.o(serialDescriptor) || bVar.sourceStationCode != null) {
            bVar2.i(serialDescriptor, 7, z1.f88597a, bVar.sourceStationCode);
        }
        if (bVar2.o(serialDescriptor) || bVar.trainNumber != null) {
            bVar2.i(serialDescriptor, 8, z1.f88597a, bVar.trainNumber);
        }
        if (!bVar2.o(serialDescriptor) && bVar.trainName == null) {
            return;
        }
        bVar2.i(serialDescriptor, 9, z1.f88597a, bVar.trainName);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBerth() {
        return this.berth;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCoach() {
        return this.coach;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEncodedIrctcData() {
        return this.encodedIrctcData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPhoneNo() {
        return this.phoneNo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPlatformNo() {
        return this.platformNo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.encodedIrctcData, bVar.encodedIrctcData) && Intrinsics.e(this.phoneNo, bVar.phoneNo) && Intrinsics.e(this.platformNo, bVar.platformNo) && Intrinsics.e(this.berth, bVar.berth) && Intrinsics.e(this.coach, bVar.coach) && Intrinsics.e(this.stationName, bVar.stationName) && Intrinsics.e(this.trainStartDate, bVar.trainStartDate) && Intrinsics.e(this.sourceStationCode, bVar.sourceStationCode) && Intrinsics.e(this.trainNumber, bVar.trainNumber) && Intrinsics.e(this.trainName, bVar.trainName);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSourceStationCode() {
        return this.sourceStationCode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTrainName() {
        return this.trainName;
    }

    public final int hashCode() {
        String str = this.encodedIrctcData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.platformNo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.berth;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coach;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.stationName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.trainStartDate;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sourceStationCode;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.trainNumber;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.trainName;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTrainNumber() {
        return this.trainNumber;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTrainStartDate() {
        return this.trainStartDate;
    }

    public final void k(String str) {
        this.berth = str;
    }

    public final void l(String str) {
        this.coach = str;
    }

    public final void m(String str) {
        this.encodedIrctcData = str;
    }

    public final void n(String str) {
        this.phoneNo = str;
    }

    public final void o(String str) {
        this.platformNo = str;
    }

    public final void p(String str) {
        this.stationName = str;
    }

    public final String toString() {
        String str = this.encodedIrctcData;
        String str2 = this.phoneNo;
        String str3 = this.platformNo;
        String str4 = this.berth;
        String str5 = this.coach;
        String str6 = this.stationName;
        String str7 = this.trainStartDate;
        String str8 = this.sourceStationCode;
        String str9 = this.trainNumber;
        String str10 = this.trainName;
        StringBuilder sbW = w.w("IrctcPayload(encodedIrctcData=", str, ", phoneNo=", str2, ", platformNo=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", berth=", str4, ", coach=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", stationName=", str6, ", trainStartDate=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", sourceStationCode=", str8, ", trainNumber=");
        return l.w(sbW, str9, ", trainName=", str10, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.irctc.b$b, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public b(int i2) {
        this.encodedIrctcData = null;
        this.phoneNo = null;
        this.platformNo = null;
        this.berth = null;
        this.coach = null;
        this.stationName = null;
        this.trainStartDate = null;
        this.sourceStationCode = null;
        this.trainNumber = null;
        this.trainName = null;
    }

    public b() {
        this(0);
    }
}
