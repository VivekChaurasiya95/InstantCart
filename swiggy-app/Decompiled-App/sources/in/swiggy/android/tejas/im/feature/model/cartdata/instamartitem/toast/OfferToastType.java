package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast;

import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID", "RE_X_TOAST", "STEAL_DEAL_TOAST", "SHOPPING_LIST_TOAST", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum OfferToastType {
    INVALID,
    RE_X_TOAST,
    STEAL_DEAL_TOAST,
    SHOPPING_LIST_TOAST;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType$Companion;", "", "<init>", "()V", Constants.MessagePayloadKeys.FROM, "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType;", "value", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OfferToastType from(String value) {
            Object next;
            Iterator<E> it = OfferToastType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((OfferToastType) next).name(), value));
            OfferToastType offerToastType = (OfferToastType) next;
            return offerToastType == null ? OfferToastType.INVALID : offerToastType;
        }

        private Companion() {
        }
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
