package in.swiggy.android.listingkit.model.im;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/listingkit/model/im/EventType;", "", "objName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getObjName", "()Ljava/lang/String;", "IMPRESSION", "CLICK", "CLICK_ADD", "CLICK_REMOVE", "CLICK_ITEM_SELECT", "CLICK_ITEM_DESELECT", "CLICK_INCR", "CLICK_DEC", "CLICK_ITEM_ADD_CUSTOMIZABLE", "CLICK_ITEM_ADD_VARIANT_SELECTOR", "ATTRIBUTE_GUIDE_CLICK", "ATTRIBUTE_GUIDE_IMPRESSION", "IMPRESSION_ITEM_VARIATE_ATTRIBUTE", "CLICK_ITEM_VARIATE_ATTRIBUTE", "listing-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum EventType {
    IMPRESSION("item-impression"),
    CLICK(""),
    CLICK_ADD("click-item-add"),
    CLICK_REMOVE("click-item-remove"),
    CLICK_ITEM_SELECT("click-item-select"),
    CLICK_ITEM_DESELECT("click-item-deselect"),
    CLICK_INCR("click-incr-item"),
    CLICK_DEC("click-decr-item"),
    CLICK_ITEM_ADD_CUSTOMIZABLE("click-item-add-customizable"),
    CLICK_ITEM_ADD_VARIANT_SELECTOR("click-item-add-variant-selector"),
    ATTRIBUTE_GUIDE_CLICK("attribute-guide-click"),
    ATTRIBUTE_GUIDE_IMPRESSION("attribute-guide-impression"),
    IMPRESSION_ITEM_VARIATE_ATTRIBUTE("impression-item-variate-attribute"),
    CLICK_ITEM_VARIATE_ATTRIBUTE("click-item-variate-attribute");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String objName;

    EventType(String str) {
        this.objName = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getObjName() {
        return this.objName;
    }
}
