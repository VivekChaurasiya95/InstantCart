package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardPopUpInfoData;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardSectionInfoData;", "halfCardPopUpHeader", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardSectionInfoData;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardSectionInfoData;", "setHalfCardPopUpHeader", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardSectionInfoData;)V", "", "halfCardPopUpDescription", "Ljava/util/List;", "a", "()Ljava/util/List;", "setHalfCardPopUpDescription", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HalfCardPopUpInfoData implements Serializable {

    @SerializedName("half_card_popup_description")
    private List<HalfCardSectionInfoData> halfCardPopUpDescription;

    @SerializedName("half_card_popup_header")
    private HalfCardSectionInfoData halfCardPopUpHeader;

    public HalfCardPopUpInfoData(HalfCardSectionInfoData halfCardSectionInfoData, ArrayList arrayList) {
        this.halfCardPopUpHeader = halfCardSectionInfoData;
        this.halfCardPopUpDescription = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getHalfCardPopUpDescription() {
        return this.halfCardPopUpDescription;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HalfCardSectionInfoData getHalfCardPopUpHeader() {
        return this.halfCardPopUpHeader;
    }

    public HalfCardPopUpInfoData() {
        this(null, null);
    }
}
