package in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response;

import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartMetaData;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartMetaData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65291a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TicketContext f65294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PostContext f65295f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartMetaData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartMetaData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartMetaData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CartMetaData(int i2, long j2, String str, String str2, String str3, TicketContext ticketContext, PostContext postContext) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, CartMetaData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65291a = j2;
        this.b = str;
        this.f65292c = str2;
        this.f65293d = str3;
        if ((i2 & 16) == 0) {
            this.f65294e = null;
        } else {
            this.f65294e = ticketContext;
        }
        if ((i2 & 32) == 0) {
            this.f65295f = null;
        } else {
            this.f65295f = postContext;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartMetaData)) {
            return false;
        }
        CartMetaData cartMetaData = (CartMetaData) obj;
        return this.f65291a == cartMetaData.f65291a && Intrinsics.e(this.b, cartMetaData.b) && Intrinsics.e(this.f65292c, cartMetaData.f65292c) && Intrinsics.e(this.f65293d, cartMetaData.f65293d) && Intrinsics.e(this.f65294e, cartMetaData.f65294e) && Intrinsics.e(this.f65295f, cartMetaData.f65295f);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(Long.hashCode(this.f65291a) * 31, 31, this.b), 31, this.f65292c), 31, this.f65293d);
        TicketContext ticketContext = this.f65294e;
        int iHashCode = (iB + (ticketContext == null ? 0 : ticketContext.f65303a.hashCode())) * 31;
        PostContext postContext = this.f65295f;
        return iHashCode + (postContext != null ? postContext.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartMetaData(requestTimestamp=");
        sb.append(this.f65291a);
        sb.append(", restaurantId=");
        sb.append(this.b);
        a.z(sb, ", type=", this.f65292c, ", dealCategory=", this.f65293d);
        sb.append(", ticketCtx=");
        sb.append(this.f65294e);
        sb.append(", postCtx=");
        sb.append(this.f65295f);
        sb.append(")");
        return sb.toString();
    }
}
