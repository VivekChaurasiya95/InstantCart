package in.swiggy.android.tejas.feature.edm.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/EdmRatingType;", "", "<init>", "(Ljava/lang/String;I)V", "", "sourceValue", "Ljava/lang/String;", "getSourceValue", "()Ljava/lang/String;", "setSourceValue", "(Ljava/lang/String;)V", "Companion", "a", "delivery", "restaurant", "instamart", "spin", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum EdmRatingType {
    delivery,
    restaurant,
    instamart,
    spin;


    @NotNull
    private String sourceValue = RatingSource.NONE.getValue();
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    EdmRatingType() {
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getSourceValue() {
        return this.sourceValue;
    }

    public final void setSourceValue(@NotNull String str) {
        str.getClass();
        this.sourceValue = str;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.edm.model.EdmRatingType$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static void a(EdmRatingType edmRatingType, RatingSource ratingSource) {
            edmRatingType.getClass();
            ratingSource.getClass();
            edmRatingType.setSourceValue(ratingSource.getValue());
        }

        private Companion() {
        }
    }
}
