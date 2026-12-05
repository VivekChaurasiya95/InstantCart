package in.swiggy.android.cappingsdk.periodic.data.models;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements JsonDeserializer, JsonSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.core.d f30975a;

    public b(in.swiggy.android.cappingsdk.core.d dVar) {
        this.f30975a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073 A[PHI: r3
  0x0073: PHI (r3v1 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v0 boolean), (r3v0 boolean), (r3v0 boolean), (r3v3 boolean) binds: [B:23:0x004f, B:25:0x0056, B:37:0x0075, B:39:0x007b, B:41:0x0081, B:35:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    public final a a(JsonObject jsonObject) {
        String asString;
        JsonElement jsonElement;
        String asString2;
        JsonElement jsonElement2;
        String asString3;
        JsonElement jsonElement3;
        boolean z;
        try {
            JsonElement jsonElement4 = jsonObject.get("a");
            if (jsonElement4 != null && (asString = jsonElement4.getAsString()) != null && (jsonElement = jsonObject.get("b")) != null && (asString2 = jsonElement.getAsString()) != null && (jsonElement2 = jsonObject.get("c")) != null && (asString3 = jsonElement2.getAsString()) != null && (jsonElement3 = jsonObject.get("e")) != null) {
                int asInt = jsonElement3.getAsInt();
                JsonElement jsonElement5 = jsonObject.get("f");
                if (jsonElement5 != null) {
                    long asLong = jsonElement5.getAsLong();
                    JsonElement jsonElement6 = jsonObject.get(PayUAnalyticsConstant.PA_CT_DATA_PARAM);
                    boolean asBoolean = false;
                    if (jsonElement6 != null) {
                        z = true;
                        if (!jsonElement6.isJsonPrimitive()) {
                            z = asBoolean;
                        } else {
                            JsonElement jsonElement7 = jsonObject.get(PayUAnalyticsConstant.PA_CT_DATA_PARAM);
                            JsonPrimitive asJsonPrimitive = jsonElement7 != null ? jsonElement7.getAsJsonPrimitive() : null;
                            if (asJsonPrimitive != null && asJsonPrimitive.isBoolean()) {
                                asBoolean = asJsonPrimitive.getAsBoolean();
                            } else if (asJsonPrimitive == null || !asJsonPrimitive.isNumber() || asJsonPrimitive.getAsInt() != 1) {
                            }
                            z = asBoolean;
                        }
                    } else {
                        z = asBoolean;
                    }
                    return new a(asInt, asLong, asString, asString2, asString3, z);
                }
            }
            return null;
        } catch (Exception e2) {
            in.swiggy.android.cappingsdk.core.d dVar = this.f30975a;
            if (dVar != null) {
                dVar.b("PeriodicCappingDetailsWrapper: Error deserializing PeriodicCappingDetailStore: " + e2.getMessage());
            }
            return null;
        }
    }

    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        in.swiggy.android.cappingsdk.core.d dVar = this.f30975a;
        if (jsonElement == null || !jsonElement.isJsonObject()) {
            if (dVar != null) {
                dVar.a("PeriodicCappingDetailsWrapper: JSON is null or not an object");
            }
            return new c(p0.c());
        }
        JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("a");
        if (jsonElement2 == null || !jsonElement2.isJsonObject()) {
            if (dVar != null) {
                dVar.a("PeriodicCappingDetailsWrapper: periodicCappingDetailsStore is null or not an object");
            }
            return new c(p0.c());
        }
        JsonObject asJsonObject = jsonElement2.getAsJsonObject();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
            entry.getClass();
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (value.isJsonObject()) {
                try {
                    JsonObject asJsonObject2 = value.getAsJsonObject();
                    asJsonObject2.getClass();
                    a aVarA = a(asJsonObject2);
                    if (aVarA != null) {
                        linkedHashMap.put(key, aVarA);
                    } else if (dVar != null) {
                        dVar.d("PeriodicCappingDetailsWrapper: Failed to deserialize detailStore for key: " + key + " - result is null");
                    }
                } catch (Exception e2) {
                    if (dVar != null) {
                        dVar.b("PeriodicCappingDetailsWrapper: Error deserializing detailStore for key: " + key + " - " + e2.getMessage());
                    }
                }
            } else if (dVar != null) {
                dVar.d("PeriodicCappingDetailsWrapper: Value for key: " + key + " is not a JSON object");
            }
        }
        if (dVar != null) {
            dVar.a("PeriodicCappingDetailsWrapper: Successfully deserialized " + linkedHashMap.size() + " entries");
        }
        return new c(linkedHashMap);
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        c cVar = (c) obj;
        if (cVar == null) {
            JsonNull jsonNull = JsonNull.INSTANCE;
            jsonNull.getClass();
            return jsonNull;
        }
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry entry : cVar.getPeriodicCappingDetailsStore().entrySet()) {
            String str = (String) entry.getKey();
            a aVar = (a) entry.getValue();
            try {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.add("a", new JsonPrimitive(aVar.getWidgetId()));
                jsonObject3.add("b", new JsonPrimitive(aVar.getJid()));
                jsonObject3.add("c", new JsonPrimitive(aVar.getEntityId()));
                jsonObject3.add(PayUAnalyticsConstant.PA_CT_DATA_PARAM, new JsonPrimitive(Boolean.valueOf(aVar.getIsSoftDismissed())));
                jsonObject3.add("e", new JsonPrimitive(Integer.valueOf(aVar.getCurrentCount())));
                jsonObject3.add("f", new JsonPrimitive(Long.valueOf(aVar.getLastUpdatedTime())));
                jsonObject2.add(str, jsonObject3);
            } catch (Exception e2) {
                in.swiggy.android.cappingsdk.core.d dVar = this.f30975a;
                if (dVar != null) {
                    dVar.b("PeriodicCappingDetailsWrapper: Error serializing detailStore for key: " + str + " - " + e2.getMessage());
                }
            }
        }
        jsonObject.add("a", jsonObject2);
        return jsonObject;
    }

    public b() {
        this(null);
    }
}
