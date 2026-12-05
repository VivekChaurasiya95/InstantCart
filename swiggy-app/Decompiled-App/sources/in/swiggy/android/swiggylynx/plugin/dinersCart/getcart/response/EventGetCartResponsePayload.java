package in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/EventGetCartResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class EventGetCartResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f65296e = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(7)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CartMetaData f65297a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f65298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CartLocation f65299d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/EventGetCartResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/EventGetCartResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return EventGetCartResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EventGetCartResponsePayload(int i2, CartMetaData cartMetaData, String str, List list, CartLocation cartLocation) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, EventGetCartResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65297a = cartMetaData;
        this.b = str;
        this.f65298c = list;
        this.f65299d = cartLocation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventGetCartResponsePayload)) {
            return false;
        }
        EventGetCartResponsePayload eventGetCartResponsePayload = (EventGetCartResponsePayload) obj;
        return Intrinsics.e(this.f65297a, eventGetCartResponsePayload.f65297a) && Intrinsics.e(this.b, eventGetCartResponsePayload.b) && Intrinsics.e(this.f65298c, eventGetCartResponsePayload.f65298c) && Intrinsics.e(this.f65299d, eventGetCartResponsePayload.f65299d);
    }

    public final int hashCode() {
        return this.f65299d.hashCode() + l.d(w.b(this.f65297a.hashCode() * 31, 31, this.b), 31, this.f65298c);
    }

    public final String toString() {
        return "EventGetCartResponsePayload(cartMetaData=" + this.f65297a + ", cartType=" + this.b + ", items=" + this.f65298c + ", location=" + this.f65299d + ")";
    }
}
