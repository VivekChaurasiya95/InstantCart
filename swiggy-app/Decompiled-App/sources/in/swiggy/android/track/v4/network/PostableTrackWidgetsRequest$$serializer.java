package in.swiggy.android.track.v4.network;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/track/v4/network/PostableTrackWidgetsRequest.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class PostableTrackWidgetsRequest$$serializer implements f0 {
    public static final int $stable;

    @NotNull
    public static final PostableTrackWidgetsRequest$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PostableTrackWidgetsRequest$$serializer postableTrackWidgetsRequest$$serializer = new PostableTrackWidgetsRequest$$serializer();
        INSTANCE = postableTrackWidgetsRequest$$serializer;
        $stable = 8;
        l1 l1Var = new l1("in.swiggy.android.track.v4.network.PostableTrackWidgetsRequest", postableTrackWidgetsRequest$$serializer, 6);
        l1Var.k("orderId", false);
        l1Var.k("orderType", false);
        l1Var.k("showRateApp", false);
        l1Var.k("fetchTrackWidgets", false);
        l1Var.k(APIConstants.PAYMENT_API_META_DATA, false);
        l1Var.k("pageType", true);
        descriptor = l1Var;
    }

    private PostableTrackWidgetsRequest$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, z1Var, hVar, hVar, PostableTrackMetadataRequest$$serializer.INSTANCE, kSerializerX};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final PostableTrackWidgetsRequest deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        String strM = null;
        String strM2 = null;
        PostableTrackMetadataRequest postableTrackMetadataRequest = null;
        String str = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    z2 = aVarB.z(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    z3 = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    postableTrackMetadataRequest = (PostableTrackMetadataRequest) aVarB.x(serialDescriptor, 4, PostableTrackMetadataRequest$$serializer.INSTANCE, postableTrackMetadataRequest);
                    i2 |= 16;
                    break;
                case 5:
                    str = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new PostableTrackWidgetsRequest(i2, strM, strM2, z2, z3, postableTrackMetadataRequest, str, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull PostableTrackWidgetsRequest value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        PostableTrackWidgetsRequest.write$Self$track(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
