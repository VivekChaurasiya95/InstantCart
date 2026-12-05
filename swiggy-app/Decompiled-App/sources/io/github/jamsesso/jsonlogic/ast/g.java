package io.github.jamsesso.jsonlogic.ast;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonParser f85737a = new JsonParser();

    public static c a(String str, JsonElement jsonElement) throws JsonLogicParseException {
        boolean zIsJsonNull = jsonElement.isJsonNull();
        c cVar = d.f85734a;
        if (zIsJsonNull) {
            return cVar;
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isString()) {
                return new i(asJsonPrimitive.getAsString());
            }
            if (asJsonPrimitive.isNumber()) {
                return new e(asJsonPrimitive.getAsNumber());
            }
            return (asJsonPrimitive.isBoolean() && asJsonPrimitive.getAsBoolean()) ? b.b : b.f85732c;
        }
        int i2 = 0;
        if (jsonElement.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            ArrayList arrayList = new ArrayList(asJsonArray.size());
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(a(String.format("%s[%d]", str, Integer.valueOf(i2)), it.next()));
                i2++;
            }
            return new a(arrayList);
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (asJsonObject.keySet().size() != 1) {
            throw new JsonLogicParseException("objects must have exactly 1 key defined, found " + asJsonObject.keySet().size());
        }
        String str2 = asJsonObject.keySet().stream().findAny().get();
        c cVarA = a(str + CLConstants.DOT_SALT_DELIMETER + str2, asJsonObject.get(str2));
        a aVar = cVarA instanceof a ? (a) cVarA : new a(Collections.singletonList(cVarA));
        List list = aVar.f85731a;
        if (!"var".equals(str2)) {
            return new f(str2, aVar);
        }
        c cVar2 = list.size() > 1 ? aVar.get(1) : cVar;
        if (list.size() >= 1) {
            cVar = aVar.get(0);
        }
        return new j(cVar, cVar2);
    }
}
