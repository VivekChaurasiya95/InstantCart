package in.swiggy.android.tejas.commons.feature.listing.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonInfo;", "Ljava/io/Serializable;", "<init>", "()V", "", "mType", "Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonData;", "mCroutonData", "Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CroutonInfo implements Serializable {

    @SerializedName("metaInfo")
    public CroutonData mCroutonData;

    @SerializedName("type")
    public String mType;

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
