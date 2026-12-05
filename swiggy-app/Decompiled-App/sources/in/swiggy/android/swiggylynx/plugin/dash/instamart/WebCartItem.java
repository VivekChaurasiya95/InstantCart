package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class WebCartItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65215a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Double f65216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f65218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InstamartItemVariation f65221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f65222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f65223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f65224k;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return WebCartItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WebCartItem(int i2, String str, Integer num, Double d2, String str2, Integer num2, String str3, String str4, InstamartItemVariation instamartItemVariation, Boolean bool, String str5, String str6) {
        if ((i2 & 1) == 0) {
            this.f65215a = null;
        } else {
            this.f65215a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i2 & 4) == 0) {
            this.f65216c = null;
        } else {
            this.f65216c = d2;
        }
        if ((i2 & 8) == 0) {
            this.f65217d = null;
        } else {
            this.f65217d = str2;
        }
        if ((i2 & 16) == 0) {
            this.f65218e = null;
        } else {
            this.f65218e = num2;
        }
        if ((i2 & 32) == 0) {
            this.f65219f = null;
        } else {
            this.f65219f = str3;
        }
        if ((i2 & 64) == 0) {
            this.f65220g = null;
        } else {
            this.f65220g = str4;
        }
        if ((i2 & 128) == 0) {
            this.f65221h = null;
        } else {
            this.f65221h = instamartItemVariation;
        }
        if ((i2 & 256) == 0) {
            this.f65222i = null;
        } else {
            this.f65222i = bool;
        }
        if ((i2 & 512) == 0) {
            this.f65223j = null;
        } else {
            this.f65223j = str5;
        }
        if ((i2 & 1024) == 0) {
            this.f65224k = null;
        } else {
            this.f65224k = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebCartItem)) {
            return false;
        }
        WebCartItem webCartItem = (WebCartItem) obj;
        return Intrinsics.e(this.f65215a, webCartItem.f65215a) && Intrinsics.e(this.b, webCartItem.b) && Intrinsics.e(this.f65216c, webCartItem.f65216c) && Intrinsics.e(this.f65217d, webCartItem.f65217d) && Intrinsics.e(this.f65218e, webCartItem.f65218e) && Intrinsics.e(this.f65219f, webCartItem.f65219f) && Intrinsics.e(this.f65220g, webCartItem.f65220g) && Intrinsics.e(this.f65221h, webCartItem.f65221h) && Intrinsics.e(this.f65222i, webCartItem.f65222i) && Intrinsics.e(this.f65223j, webCartItem.f65223j) && Intrinsics.e(this.f65224k, webCartItem.f65224k);
    }

    public final int hashCode() {
        String str = this.f65215a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d2 = this.f65216c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str2 = this.f65217d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f65218e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.f65219f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65220g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InstamartItemVariation instamartItemVariation = this.f65221h;
        int iHashCode8 = (iHashCode7 + (instamartItemVariation == null ? 0 : instamartItemVariation.hashCode())) * 31;
        Boolean bool = this.f65222i;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f65223j;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f65224k;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = k.m("WebCartItem(itemId=", this.f65215a, ", storeId=", ", price=", this.b);
        sbM.append(this.f65216c);
        sbM.append(", productId=");
        sbM.append(this.f65217d);
        sbM.append(", quantity=");
        a1.y(this.f65218e, ", spin=", this.f65219f, ", type=", sbM);
        sbM.append(this.f65220g);
        sbM.append(", variation=");
        sbM.append(this.f65221h);
        sbM.append(", freebie=");
        k.A(sbM, this.f65222i, ", shipmentIdV2=", this.f65223j, ", itemType=");
        return l.v(sbM, this.f65224k, ")");
    }
}
