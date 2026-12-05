package in.swiggy.android.instamart.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart/models/e;", "", "Lin/swiggy/android/instamart/models/a;", "a", "Lin/swiggy/android/instamart/models/a;", "()Lin/swiggy/android/instamart/models/a;", "clickItem", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("click_item")
    @NotNull
    private final a clickItem;

    public e(int i2) {
        this.clickItem = new a(0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getClickItem() {
        return this.clickItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.clickItem, ((e) obj).clickItem);
    }

    public final int hashCode() {
        return this.clickItem.hashCode();
    }

    public final String toString() {
        return "InstamartDebounceConfig(clickItem=" + this.clickItem + ")";
    }

    public e() {
        this(0);
    }
}
