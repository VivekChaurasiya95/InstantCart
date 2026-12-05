package com.newrelic.agent.android.harvest.crash;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadInfo extends HarvestableObject {
    protected boolean crashed;
    protected StackTraceElement[] stackTrace;
    protected String state;
    protected long threadId;
    protected String threadName;
    protected int threadPriority;

    public ThreadInfo(Thread thread, StackTraceElement[] stackTraceElementArr) {
        this.crashed = false;
        this.threadId = thread.getId();
        this.threadName = thread.getName();
        this.threadPriority = thread.getPriority();
        this.state = thread.getState().toString();
        this.stackTrace = stackTraceElementArr;
    }

    public static List<ThreadInfo> extractThreads(Throwable th) {
        return new ThreadInfo(th).allThreads();
    }

    private JsonArray getStackAsJson() {
        JsonArray jsonArray = new JsonArray();
        for (StackTraceElement stackTraceElement : this.stackTrace) {
            JsonObject jsonObject = new JsonObject();
            if (stackTraceElement.getFileName() != null) {
                jsonObject.add(HexAttribute.HEX_ATTR_FILENAME, SafeJsonPrimitive.factory(stackTraceElement.getFileName()));
            }
            jsonObject.add(HexAttribute.HEX_ATTR_CLASS_NAME, SafeJsonPrimitive.factory(stackTraceElement.getClassName()));
            jsonObject.add(HexAttribute.HEX_ATTR_METHOD_NAME, SafeJsonPrimitive.factory(stackTraceElement.getMethodName()));
            jsonObject.add(HexAttribute.HEX_ATTR_LINE_NUMBER, SafeJsonPrimitive.factory(Integer.valueOf(stackTraceElement.getLineNumber())));
            jsonArray.add(jsonObject);
        }
        return jsonArray;
    }

    public static ThreadInfo newFromJson(JsonObject jsonObject) {
        ThreadInfo threadInfo = new ThreadInfo();
        threadInfo.crashed = jsonObject.get(HexAttribute.HEX_ATTR_THREAD_CRASHED).getAsBoolean();
        threadInfo.state = jsonObject.get("state").getAsString();
        threadInfo.threadId = jsonObject.get(HexAttribute.HEX_ATTR_THREAD_NUMBER).getAsLong();
        threadInfo.threadName = jsonObject.get(HexAttribute.HEX_ATTR_THREAD_ID).getAsString();
        threadInfo.threadPriority = jsonObject.get(HexAttribute.HEX_ATTR_THREAD_PRI).getAsInt();
        threadInfo.stackTrace = threadInfo.stackTraceFromJson(jsonObject.get("stack").getAsJsonArray());
        return threadInfo;
    }

    public List<ThreadInfo> allThreads() {
        ArrayList arrayList = new ArrayList();
        long threadId = getThreadId();
        arrayList.add(this);
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (key.getId() != threadId) {
                arrayList.add(new ThreadInfo(key, value));
            }
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(HexAttribute.HEX_ATTR_THREAD_CRASHED, SafeJsonPrimitive.factory(Boolean.valueOf(this.crashed)));
        jsonObject.add("state", SafeJsonPrimitive.factory(this.state));
        jsonObject.add(HexAttribute.HEX_ATTR_THREAD_NUMBER, SafeJsonPrimitive.factory(Long.valueOf(this.threadId)));
        jsonObject.add(HexAttribute.HEX_ATTR_THREAD_ID, SafeJsonPrimitive.factory(this.threadName));
        jsonObject.add(HexAttribute.HEX_ATTR_THREAD_PRI, SafeJsonPrimitive.factory(Integer.valueOf(this.threadPriority)));
        jsonObject.add("stack", getStackAsJson());
        return jsonObject;
    }

    public long getThreadId() {
        return this.threadId;
    }

    public List<ThreadInfo> newListFromJson(JsonArray jsonArray) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(newFromJson(it.next().getAsJsonObject()));
        }
        return arrayList;
    }

    public StackTraceElement[] stackTraceFromJson(JsonArray jsonArray) {
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[jsonArray.size()];
        int i2 = 0;
        for (JsonElement jsonElement : jsonArray) {
            stackTraceElementArr[i2] = new StackTraceElement(jsonElement.getAsJsonObject().get(HexAttribute.HEX_ATTR_CLASS_NAME).getAsString(), jsonElement.getAsJsonObject().get(HexAttribute.HEX_ATTR_METHOD_NAME).getAsString(), jsonElement.getAsJsonObject().get(HexAttribute.HEX_ATTR_FILENAME) != null ? jsonElement.getAsJsonObject().get(HexAttribute.HEX_ATTR_FILENAME).getAsString() : "unknown", jsonElement.getAsJsonObject().get(HexAttribute.HEX_ATTR_LINE_NUMBER).getAsInt());
            i2++;
        }
        return stackTraceElementArr;
    }

    public ThreadInfo(Throwable th) {
        this(Thread.currentThread(), th.getStackTrace());
        this.crashed = true;
    }

    public ThreadInfo() {
    }
}
