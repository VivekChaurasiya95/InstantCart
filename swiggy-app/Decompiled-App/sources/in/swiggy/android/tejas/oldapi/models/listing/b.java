package in.swiggy.android.tejas.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 &2\u00020\u0001:\u0001'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/listing/b;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "k", "()Ljava/lang/String;", PayU3DS2Constants.KEY, "h", "", "Lin/swiggy/android/tejas/oldapi/models/listing/c;", "optionList", "Ljava/util/List;", "i", "()Ljava/util/List;", "type", "l", "", "visibility", "I", "m", "()I", "heading", "g", "", "applicable", "Ljava/lang/Boolean;", "getApplicable", "()Ljava/lang/Boolean;", "canSearch", "f", "Lin/swiggy/android/tejas/feature/listing/facets/model/l;", "range", "Lin/swiggy/android/tejas/feature/listing/facets/model/l;", "j", "()Lin/swiggy/android/tejas/feature/listing/facets/model/l;", "n", "(Lin/swiggy/android/tejas/feature/listing/facets/model/l;)V", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {
    private static final int INVISIBLE = 0;

    @SerializedName("applicable")
    private final Boolean applicable;

    @SerializedName("canSearch")
    private final Boolean canSearch;

    @SerializedName("heading")
    private final String heading;

    @SerializedName(PayU3DS2Constants.KEY)
    private final String key;

    @SerializedName("options")
    @NotNull
    private final List<c> optionList;

    @SerializedName("range")
    private l range;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("configType")
    @NotNull
    private final String type;

    @SerializedName("visible")
    private final int visibility;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private static final String TYPE_CHECKBOX = "checkbox";

    @NotNull
    private static final String TYPE_RADIO = "radio";

    @NotNull
    private static final String TYPE_RANGE = "range";
    private static final int VISIBLE = 1;

    public b(String str, String str2, List list, String str3, int i2, String str4, Boolean bool, Boolean bool2, l lVar) {
        str3.getClass();
        this.title = str;
        this.key = str2;
        this.optionList = list;
        this.type = str3;
        this.visibility = i2;
        this.heading = str4;
        this.applicable = bool;
        this.canSearch = bool2;
        this.range = lVar;
    }

    public static b e(b bVar, l lVar, int i2) {
        String str = bVar.title;
        String str2 = bVar.key;
        List listE0 = CollectionsKt.E0(bVar.optionList);
        String str3 = bVar.type;
        int i3 = bVar.visibility;
        String str4 = bVar.heading;
        Boolean bool = bVar.applicable;
        Boolean bool2 = bVar.canSearch;
        if ((i2 & 256) != 0) {
            lVar = bVar.range;
        }
        l lVar2 = lVar;
        bVar.getClass();
        listE0.getClass();
        str3.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            arrayList.add(c.d((c) it.next()));
        }
        return new b(str, str2, arrayList, str3, i3, str4, bool, bool2, lVar2);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getCanSearch() {
        return this.canSearch;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getOptionList() {
        return this.optionList;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final l getRange() {
        return this.range;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getVisibility() {
        return this.visibility;
    }

    public final void n(l lVar) {
        this.range = lVar;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.listing.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
