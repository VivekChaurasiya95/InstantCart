package in.swiggy.address.v5.analytics;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/address/v5/analytics/AddressFlowType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/address/v5/analytics/d", "EDIT", "ADD", "PICK_CURRENT_LOCATION", "PICK_SEARCH_LOCATION", "MODIFY_ADDRESS", "address"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum AddressFlowType {
    EDIT,
    ADD,
    PICK_CURRENT_LOCATION,
    PICK_SEARCH_LOCATION,
    MODIFY_ADDRESS;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final d Companion = new d();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.address.searchLocation.ui.addressComponent.e(3));

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return j1.c("in.swiggy.address.v5.analytics.AddressFlowType", values(), new String[]{"edit", "add", "pick_current_location", "pick_search_location", "modify_address"}, new Annotation[][]{null, null, null, null, null});
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
