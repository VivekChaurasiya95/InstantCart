package com.newrelic.agent.android.sessionReplay.models;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSerializationContext;
import com.newrelic.com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AttributesSerializer implements JsonSerializer<Attributes> {
    @Override // com.newrelic.com.google.gson.JsonSerializer
    public JsonElement serialize(Attributes attributes, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, String> entry : attributes.getMetadata().entrySet()) {
            if (ComposeSessionReplayConstants.CSS.STYLE.equals(entry.getKey())) {
                jsonObject.addProperty(entry.getKey(), entry.getValue());
            } else {
                jsonObject2.addProperty(entry.getKey(), entry.getValue());
            }
        }
        if (jsonObject2.size() > 0) {
            jsonObject.add(ComposeSessionReplayConstants.CSS.STYLE, jsonObject2);
        }
        if (attributes.getId() != null) {
            jsonObject.addProperty("id", attributes.getId());
        }
        if (attributes.getType() != null) {
            jsonObject.addProperty("type", attributes.getType());
        }
        String str = attributes.inputType;
        if (str != null) {
            jsonObject.addProperty("inputType", str);
        }
        if (attributes.getValue() != null) {
            jsonObject.addProperty("value", attributes.getValue());
        }
        Boolean bool = attributes.checked;
        if (bool != null && bool.booleanValue()) {
            jsonObject.addProperty("checked", Boolean.TRUE);
        }
        String str2 = attributes.dataNrMasked;
        if (str2 != null) {
            jsonObject.addProperty("data-nr-masked", str2);
        }
        String str3 = attributes.dataNrType;
        if (str3 != null) {
            jsonObject.addProperty("data-nr-type", str3);
        }
        String str4 = attributes.min;
        if (str4 != null) {
            jsonObject.addProperty("min", str4);
        }
        String str5 = attributes.max;
        if (str5 != null) {
            jsonObject.addProperty("max", str5);
        }
        String str6 = attributes.step;
        if (str6 != null) {
            jsonObject.addProperty("step", str6);
        }
        return jsonObject;
    }
}
