package in.swiggy.android.tejas.commons.feature.listing.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/base/BaseCard;", "Ljava/io/Serializable;", "<init>", "()V", "", "type", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonInfo;", "croutonInfo", "Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonInfo;", "getCroutonInfo", "()Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonInfo;", "subtype", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class BaseCard implements Serializable {

    @SerializedName("crouton")
    private final CroutonInfo croutonInfo;

    @SerializedName("subtype")
    private final String subtype;

    @SerializedName("type")
    @NotNull
    private String type = "";

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSubtype() {
        return this.subtype;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final void c(String str) {
        str.getClass();
        this.type = str;
    }

    public String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
