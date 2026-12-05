package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.serializers.a;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.irctc.b;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0011\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload;", "", "", "h", "Ljava/lang/String;", "getOrderComments", "()Ljava/lang/String;", "orderComments", "Lin/swiggy/android/tejas/feature/irctc/b;", "i", "Lin/swiggy/android/tejas/feature/irctc/b;", "getIrctcPayload", "()Lin/swiggy/android/tejas/feature/irctc/b;", "getIrctcPayload$annotations", "()V", "irctcPayload", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class GetCheckoutInfoResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f65563a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f65564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Address f65566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("orderComments")
    private final String orderComments;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("irctc_data")
    private final b irctcPayload;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GetCheckoutInfoResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetCheckoutInfoResponsePayload(int i2, Restaurant restaurant, int i3, Integer num, String str, Address address, String str2, String str3, String str4, b bVar) {
        if (255 != (i2 & 255)) {
            a2.b(i2, 255, GetCheckoutInfoResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65563a = restaurant;
        this.b = i3;
        this.f65564c = num;
        this.f65565d = str;
        this.f65566e = address;
        this.f65567f = str2;
        this.f65568g = str3;
        this.orderComments = str4;
        if ((i2 & 256) == 0) {
            this.irctcPayload = null;
        } else {
            this.irctcPayload = bVar;
        }
    }

    public static final /* synthetic */ void a(GetCheckoutInfoResponsePayload getCheckoutInfoResponsePayload, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.C(serialDescriptor, 0, in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.serializers.b.f65574a, getCheckoutInfoResponsePayload.f65563a);
        bVar.u(1, getCheckoutInfoResponsePayload.b, serialDescriptor);
        bVar.i(serialDescriptor, 2, o0.f88561a, getCheckoutInfoResponsePayload.f65564c);
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 3, z1Var, getCheckoutInfoResponsePayload.f65565d);
        bVar.i(serialDescriptor, 4, a.f65573a, getCheckoutInfoResponsePayload.f65566e);
        bVar.i(serialDescriptor, 5, z1Var, getCheckoutInfoResponsePayload.f65567f);
        bVar.i(serialDescriptor, 6, z1Var, getCheckoutInfoResponsePayload.f65568g);
        bVar.i(serialDescriptor, 7, z1Var, getCheckoutInfoResponsePayload.orderComments);
        if (!bVar.o(serialDescriptor) && getCheckoutInfoResponsePayload.irctcPayload == null) {
            return;
        }
        bVar.i(serialDescriptor, 8, b.a.INSTANCE, getCheckoutInfoResponsePayload.irctcPayload);
    }

    public GetCheckoutInfoResponsePayload(Restaurant restaurant, int i2, Integer num, String str, Address address, String str2, String str3, String str4, b bVar) {
        this.f65563a = restaurant;
        this.b = i2;
        this.f65564c = num;
        this.f65565d = str;
        this.f65566e = address;
        this.f65567f = str2;
        this.f65568g = str3;
        this.orderComments = str4;
        this.irctcPayload = bVar;
    }
}
