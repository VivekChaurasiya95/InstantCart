package in.swiggy.android.commons.utils;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements JsonDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f31970a = new g();

    private g() {
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object failure;
        JsonPrimitive asJsonPrimitive;
        Number asNumber;
        if (jsonElement == null || !jsonElement.isJsonObject()) {
            jsonElement = null;
        }
        JsonObject asJsonObject = jsonElement != null ? jsonElement.getAsJsonObject() : null;
        if (asJsonObject == null) {
            return new androidx.collection.g(0);
        }
        androidx.collection.g gVar = new androidx.collection.g(0);
        Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject.entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((JsonElement) entry.getValue()).isJsonObject()) {
                Object key = entry.getKey();
                key.getClass();
                Integer intOrNull = StringsKt.toIntOrNull((String) key);
                if (intOrNull != null) {
                    JsonObject asJsonObject2 = ((JsonElement) entry.getValue()).getAsJsonObject();
                    asJsonObject2.getClass();
                    f31970a.getClass();
                    androidx.collection.g gVar2 = new androidx.collection.g(0);
                    Set<Map.Entry<String, JsonElement>> setEntrySet2 = asJsonObject2.entrySet();
                    setEntrySet2.getClass();
                    Iterator<T> it2 = setEntrySet2.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        JsonElement jsonElement2 = (JsonElement) entry2.getValue();
                        try {
                            kotlin.k kVar = Result.b;
                            if (jsonElement2 == null || !jsonElement2.isJsonPrimitive()) {
                                jsonElement2 = null;
                            }
                            failure = (jsonElement2 == null || (asJsonPrimitive = jsonElement2.getAsJsonPrimitive()) == null || (asNumber = asJsonPrimitive.getAsNumber()) == null) ? null : Integer.valueOf(asNumber.intValue());
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        Integer num = (Integer) failure;
                        if (num != null) {
                            gVar2.put(entry2.getKey(), Integer.valueOf(num.intValue()));
                        }
                    }
                    if (!gVar2.isEmpty()) {
                        gVar.put(intOrNull, gVar2);
                    }
                }
            }
        }
        return gVar;
    }
}
