package in.swiggy.android.swiggylynx.model.address.edit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.searchresults.aisearchloader.b;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/LynxAddressData;", "", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LynxAddressData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] t = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(18))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64896a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f64898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f64899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f64901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f64902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f64903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f64904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f64905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f64906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TowerInfo f64907m;
    public final String n;
    public final String o;
    public final double p;
    public final double q;
    public final String r;
    public final List s;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/LynxAddressData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/address/edit/LynxAddressData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return LynxAddressData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LynxAddressData(int i2, String str, String str2, String str3, int i3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, TowerInfo towerInfo, String str11, String str12, double d2, double d3, String str13, List list) {
        if (108527 != (i2 & 108527)) {
            a2.b(i2, 108527, LynxAddressData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64896a = str;
        this.b = str2;
        this.f64897c = str3;
        this.f64898d = i3;
        if ((i2 & 16) == 0) {
            this.f64899e = null;
        } else {
            this.f64899e = num;
        }
        this.f64900f = str4;
        this.f64901g = str5;
        this.f64902h = str6;
        this.f64903i = str7;
        this.f64904j = str8;
        this.f64905k = str9;
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f64906l = null;
        } else {
            this.f64906l = str10;
        }
        if ((i2 & 4096) == 0) {
            this.f64907m = null;
        } else {
            this.f64907m = towerInfo;
        }
        this.n = str11;
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str12;
        }
        this.p = d2;
        this.q = d3;
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = str13;
        }
        if ((i2 & 262144) == 0) {
            this.s = null;
        } else {
            this.s = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxAddressData)) {
            return false;
        }
        LynxAddressData lynxAddressData = (LynxAddressData) obj;
        return Intrinsics.e(this.f64896a, lynxAddressData.f64896a) && Intrinsics.e(this.b, lynxAddressData.b) && Intrinsics.e(this.f64897c, lynxAddressData.f64897c) && this.f64898d == lynxAddressData.f64898d && Intrinsics.e(this.f64899e, lynxAddressData.f64899e) && Intrinsics.e(this.f64900f, lynxAddressData.f64900f) && Intrinsics.e(this.f64901g, lynxAddressData.f64901g) && Intrinsics.e(this.f64902h, lynxAddressData.f64902h) && Intrinsics.e(this.f64903i, lynxAddressData.f64903i) && Intrinsics.e(this.f64904j, lynxAddressData.f64904j) && Intrinsics.e(this.f64905k, lynxAddressData.f64905k) && Intrinsics.e(this.f64906l, lynxAddressData.f64906l) && Intrinsics.e(this.f64907m, lynxAddressData.f64907m) && Intrinsics.e(this.n, lynxAddressData.n) && Intrinsics.e(this.o, lynxAddressData.o) && Double.compare(this.p, lynxAddressData.p) == 0 && Double.compare(this.q, lynxAddressData.q) == 0 && Intrinsics.e(this.r, lynxAddressData.r) && Intrinsics.e(this.s, lynxAddressData.s);
    }

    public final int hashCode() {
        String str = this.f64896a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f64897c;
        int iB = l.b(this.f64898d, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        Integer num = this.f64899e;
        int iHashCode3 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f64900f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f64901g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f64902h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f64903i;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f64904j;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f64905k;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f64906l;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        TowerInfo towerInfo = this.f64907m;
        int iB2 = w.b((iHashCode10 + (towerInfo == null ? 0 : towerInfo.hashCode())) * 31, 31, this.n);
        String str11 = this.o;
        int iB3 = a1.b(this.q, a1.b(this.p, (iB2 + (str11 == null ? 0 : str11.hashCode())) * 31, 31), 31);
        String str12 = this.r;
        int iHashCode11 = (iB3 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List list = this.s;
        return iHashCode11 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LynxAddressData(addressLine2=", this.f64896a, ", address=", this.b, ", annotation=");
        a.y(sbW, this.f64897c, ", annotationTag=", this.f64898d, ", userIntentAnnotationTag=");
        a1.y(this.f64899e, ", area=", this.f64900f, ", city=", sbW);
        a.z(sbW, this.f64901g, ", mobile=", this.f64902h, ", name=");
        a.z(sbW, this.f64903i, ", instructions=", this.f64904j, ", flatNumber=");
        a.z(sbW, this.f64905k, ", floor=", this.f64906l, ", towerInfo=");
        sbW.append(this.f64907m);
        sbW.append(", id=");
        sbW.append(this.n);
        sbW.append(", landmark=");
        sbW.append(this.o);
        sbW.append(", lat=");
        sbW.append(this.p);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", lng=", this.q, ", voiceDirectionsUri=");
        return h.q(sbW, this.r, ", imageUris=", this.s, ")");
    }
}
