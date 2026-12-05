package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/GsonJsonObjectSerializer;", "Lkotlinx/serialization/KSerializer;", "Lcom/google/gson/JsonObject;", "<init>", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GsonJsonObjectSerializer implements KSerializer {

    @NotNull
    public static final GsonJsonObjectSerializer INSTANCE = new GsonJsonObjectSerializer();

    @NotNull
    private static final SerialDescriptor descriptor = l.Companion.serializer().getDescriptor();

    private GsonJsonObjectSerializer() {
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public JsonObject deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        try {
            JsonObject asJsonObject = JsonParser.parseString(((l) decoder.D(l.Companion.serializer())).toString()).getAsJsonObject();
            asJsonObject.getClass();
            return asJsonObject;
        } catch (Exception unused) {
            return new JsonObject();
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public void serialize(@NotNull Encoder encoder, @NotNull JsonObject value) {
        encoder.getClass();
        value.getClass();
        kotlinx.serialization.json.a aVar = b.f88604d;
        String string = value.toString();
        string.getClass();
        encoder.e(l.Companion.serializer(), aVar.e(string));
    }
}
