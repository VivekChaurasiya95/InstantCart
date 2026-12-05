package in.swiggy.android.tejas.commons.feature.listing.base;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0083D¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/base/CroutonData;", "Ljava/io/Serializable;", "<init>", "()V", "", "mBackgroundColor", "Ljava/lang/String;", "mIconId", "mTextColor", "mTitle", "mMessage", "", "mDuration", "I", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CroutonData implements Serializable {
    private static final int LENGTH_LONG = 0;

    @SerializedName("bgColor")
    public String mBackgroundColor;

    @SerializedName("duration")
    private final int mDuration = -1;

    @SerializedName("icon")
    public String mIconId;

    @SerializedName("message")
    public String mMessage;

    @SerializedName("textColor")
    public String mTextColor;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mTitle;
    private static final int LENGTH_INDEFINITE = -2;
    private static final int LENGTH_SHORT = -1;

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
