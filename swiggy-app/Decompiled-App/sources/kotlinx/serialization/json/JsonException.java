package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlinx.serialization.SerializationException;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/json/JsonException;", "Lkotlinx/serialization/SerializationException;", "Lkotlinx/serialization/json/JsonDecodingException;", "Lkotlinx/serialization/json/JsonEncodingException;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class JsonException extends SerializationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88601a;

    public JsonException(String str) {
        super(str);
        this.f88601a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f88601a;
    }
}
