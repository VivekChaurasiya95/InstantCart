package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.collections.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScope;", "", "scopeValue", "", "configKey", "defaultAllowsMultiCart", "", "defaultMaxActiveCarts", "", "aliases", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZILjava/util/Set;)V", "getScopeValue", "()Ljava/lang/String;", "getConfigKey", "getDefaultAllowsMultiCart", "()Z", "getDefaultMaxActiveCarts", "()I", "MRO", "AIP", "IRCTC", "PREORDER", "Companion", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum MroCartScope {
    MRO(CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE, CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE, true, 5, x0.b("global")),
    AIP("aip", "aip", true, 5, null, 16, null),
    IRCTC("irctc", "irctc", false, 1, null, 16, null),
    PREORDER(CTAData.TYPE_PREORDER, CTAData.TYPE_PREORDER, false, 1, null, 16, null);


    @NotNull
    private final Set<String> aliases;

    @NotNull
    private final String configKey;
    private final boolean defaultAllowsMultiCart;
    private final int defaultMaxActiveCarts;

    @NotNull
    private final String scopeValue;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScope$Companion;", "", "<init>", "()V", "fromScopeValue", "Lin/swiggy/android/repositories/cart/services/MroCartScope;", AuthorizationResponseParser.SCOPE, "", "normalizeScopeValue", "normalizeScopeValueOrNull", "configKeyFor", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String configKeyFor(String scope) {
            String configKey;
            String strNormalizeScopeValue = normalizeScopeValue(scope);
            MroCartScope mroCartScopeFromScopeValue = fromScopeValue(strNormalizeScopeValue);
            if (mroCartScopeFromScopeValue != null && (configKey = mroCartScopeFromScopeValue.getConfigKey()) != null) {
                return configKey;
            }
            String lowerCase = strNormalizeScopeValue.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return lowerCase;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0017  */
        public final MroCartScope fromScopeValue(String scope) {
            String string;
            Object obj = null;
            if (scope == null || (string = StringsKt.u0(scope).toString()) == null) {
                string = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
            } else {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string == null) {
                    string = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
                }
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            for (Object obj2 : MroCartScope.getEntries()) {
                MroCartScope mroCartScope = (MroCartScope) obj2;
                if (Intrinsics.e(mroCartScope.getScopeValue(), string) || Intrinsics.e(mroCartScope.getConfigKey(), lowerCase) || mroCartScope.aliases.contains(lowerCase)) {
                    obj = obj2;
                    break;
                }
            }
            return (MroCartScope) obj;
        }

        @NotNull
        public final String normalizeScopeValue(String scope) {
            String strNormalizeScopeValueOrNull = normalizeScopeValueOrNull(scope);
            return strNormalizeScopeValueOrNull == null ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : strNormalizeScopeValueOrNull;
        }

        public final String normalizeScopeValueOrNull(String scope) {
            String string;
            String scopeValue;
            if (scope != null && (string = StringsKt.u0(scope).toString()) != null) {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string != null) {
                    MroCartScope mroCartScopeFromScopeValue = fromScopeValue(string);
                    return (mroCartScopeFromScopeValue == null || (scopeValue = mroCartScopeFromScopeValue.getScopeValue()) == null) ? string : scopeValue;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    MroCartScope(String str, String str2, boolean z, int i2, Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, i2, (i3 & 16) != 0 ? EmptySet.f87282a : set);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getConfigKey() {
        return this.configKey;
    }

    public final boolean getDefaultAllowsMultiCart() {
        return this.defaultAllowsMultiCart;
    }

    public final int getDefaultMaxActiveCarts() {
        return this.defaultMaxActiveCarts;
    }

    @NotNull
    public final String getScopeValue() {
        return this.scopeValue;
    }

    MroCartScope(String str, String str2, boolean z, int i2, Set set) {
        this.scopeValue = str;
        this.configKey = str2;
        this.defaultAllowsMultiCart = z;
        this.defaultMaxActiveCarts = i2;
        this.aliases = set;
    }
}
