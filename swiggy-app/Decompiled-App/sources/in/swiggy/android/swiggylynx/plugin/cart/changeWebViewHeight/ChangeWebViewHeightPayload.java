package in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.searchresults.aisearchloader.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/changeWebViewHeight/ChangeWebViewHeightPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class ChangeWebViewHeightPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f65015c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(27))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65016a;
    public final ChangeWebViewHeightType b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/changeWebViewHeight/ChangeWebViewHeightPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/changeWebViewHeight/ChangeWebViewHeightPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return ChangeWebViewHeightPayload$$serializer.INSTANCE;
        }
    }

    public ChangeWebViewHeightPayload(int i2, int i3, ChangeWebViewHeightType changeWebViewHeightType) {
        this.f65016a = (i2 & 1) == 0 ? 100 : i3;
        if ((i2 & 2) == 0) {
            this.b = ChangeWebViewHeightType.PERCENT;
        } else {
            this.b = changeWebViewHeightType;
        }
    }
}
