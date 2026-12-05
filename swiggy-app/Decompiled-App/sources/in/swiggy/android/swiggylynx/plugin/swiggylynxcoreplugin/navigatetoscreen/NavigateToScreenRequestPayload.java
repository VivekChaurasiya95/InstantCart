package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.navigatetoscreen;

import com.swiggy.lynx.model.request.f;
import defpackage.w;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.d;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class NavigateToScreenRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65786a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f65787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f65788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f65789e;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\bR\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\bR\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\bR\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\bR\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\bR\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\bR\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\bR\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\b¨\u0006 "}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/navigatetoscreen/NavigateToScreenRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "TYPE_SCREEN", "Ljava/lang/String;", "TYPE_DEEPLINK", "SCREEN_TRACK", "SCREEN_ORDER_DETAIL", "SCREEN_CART", "SCREEN_CHAT", "SCREEN_HOME", "SCREEN_MENU", "SCREEN_REFUND_HISTORY", "SCREEN_COLLECTIONS", "PARAM_ID", "PARAM_TENANT", "PARAM_REFRESH", "PARAM_OVERRIDE_JS_BRIDGE_HEADERS_WITH_PASSED_VALUE", "PARAM_HTTP_HEADERS", "PARAM_URL", "PARAM_COLLECTION_ID", "PARAM_RESTAURANT_ID", "PARAM_ORDER_ID", "PARAM_HIDE_MAKE_PAYMENT", "PARAM_QUERY", "PARAM_SOURCE", "PARAM_SHOULD_REFRESH", "PARAM_IS_IM_ORDER", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return NavigateToScreenRequestPayload$$serializer.INSTANCE;
        }
    }

    public NavigateToScreenRequestPayload(int i2, String str, String str2, l lVar, l lVar2, d dVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, NavigateToScreenRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65786a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f65787c = new z(new HashMap());
        } else {
            this.f65787c = lVar;
        }
        if ((i2 & 8) == 0) {
            this.f65788d = new z(new HashMap());
        } else {
            this.f65788d = lVar2;
        }
        if ((i2 & 16) == 0) {
            this.f65789e = new d(EmptyList.f87280a);
        } else {
            this.f65789e = dVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigateToScreenRequestPayload)) {
            return false;
        }
        NavigateToScreenRequestPayload navigateToScreenRequestPayload = (NavigateToScreenRequestPayload) obj;
        return Intrinsics.e(this.f65786a, navigateToScreenRequestPayload.f65786a) && Intrinsics.e(this.b, navigateToScreenRequestPayload.b) && Intrinsics.e(this.f65787c, navigateToScreenRequestPayload.f65787c) && Intrinsics.e(this.f65788d, navigateToScreenRequestPayload.f65788d) && Intrinsics.e(this.f65789e, navigateToScreenRequestPayload.f65789e);
    }

    public final int hashCode() {
        int iHashCode = (this.f65787c.hashCode() + w.b(this.f65786a.hashCode() * 31, 31, this.b)) * 31;
        l lVar = this.f65788d;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        d dVar = this.f65789e;
        return iHashCode2 + (dVar != null ? dVar.f88608a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NavigateToScreenRequestPayload(type=", this.f65786a, ", link=", this.b, ", params=");
        sbW.append(this.f65787c);
        sbW.append(", httpHeaders=");
        sbW.append(this.f65788d);
        sbW.append(", analyticsFunnel=");
        sbW.append(this.f65789e);
        sbW.append(")");
        return sbW.toString();
    }
}
