package in.swiggy.android.tejas.commons.oldapi.models.menu;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/CustomisationCategory;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/DishCustomisation;", "data", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CustomisationCategory implements Serializable {

    @NotNull
    private final List<DishCustomisation> data;

    @NotNull
    private final String title;

    public CustomisationCategory(String str, ArrayList arrayList) {
        str.getClass();
        this.title = str;
        this.data = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomisationCategory)) {
            return false;
        }
        CustomisationCategory customisationCategory = (CustomisationCategory) obj;
        return Intrinsics.e(this.title, customisationCategory.title) && Intrinsics.e(this.data, customisationCategory.data);
    }

    public final int hashCode() {
        return this.data.hashCode() + (this.title.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("CustomisationCategory(title=", this.title, ", data=", this.data, ")");
    }
}
