package in.swiggy.dls.common_component_kit.model;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/common_component_kit/model/ExpiryTimerDataModel;", "Ljava/io/Serializable;", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExpiryTimerDataModel implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79604a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f79605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f79606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f79607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f79608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function0 f79609g;

    public ExpiryTimerDataModel(in.swiggy.android.dls.imageloading.e eVar, String str, Long l2, TextColor textColor, TextStyleV2 textStyleV2, Boolean bool) {
        textColor.getClass();
        this.f79604a = eVar;
        this.b = str;
        this.f79605c = l2;
        this.f79606d = textColor;
        this.f79607e = textStyleV2;
        this.f79608f = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpiryTimerDataModel)) {
            return false;
        }
        ExpiryTimerDataModel expiryTimerDataModel = (ExpiryTimerDataModel) obj;
        return Intrinsics.e(this.f79604a, expiryTimerDataModel.f79604a) && Intrinsics.e(this.b, expiryTimerDataModel.b) && this.f79605c.equals(expiryTimerDataModel.f79605c) && this.f79606d == expiryTimerDataModel.f79606d && this.f79607e == expiryTimerDataModel.f79607e && Intrinsics.e(this.f79608f, expiryTimerDataModel.f79608f);
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f79604a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        String str = this.b;
        int iC = x0.c(this.f79606d, (this.f79605c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31);
        TextStyleV2 textStyleV2 = this.f79607e;
        int iHashCode2 = (iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        Boolean bool = this.f79608f;
        return (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "ExpiryTimerDataModel(timerImage=" + this.f79604a + ", timerLabel=" + this.b + ", timeStamp=" + this.f79605c + ", textColor=" + this.f79606d + ", textFont=" + this.f79607e + ", isTimerEnabled=" + this.f79608f + ", backgroundColor=null)";
    }
}
