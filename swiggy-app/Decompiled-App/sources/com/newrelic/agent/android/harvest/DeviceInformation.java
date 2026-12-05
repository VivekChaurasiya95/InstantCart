package com.newrelic.agent.android.harvest;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.harvest.type.BaseHarvestable;
import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonPrimitive;
import defpackage.w;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DeviceInformation extends HarvestableArray {
    private String agentName;
    private String agentVersion;
    private ApplicationFramework applicationFramework;
    private String applicationFrameworkVersion;
    private String architecture;
    private String countryCode;
    private String deviceId;
    private String manufacturer;
    private Map<String, String> misc = new HashMap();
    private String model;
    private String osBuild;
    private String osName;
    private String osVersion;
    private String regionCode;
    private String runTime;
    private String size;

    public void addMisc(String str, String str2) {
        this.misc.put(str, str2);
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        notEmpty(this.osName);
        jsonArray.add(new JsonPrimitive(this.osName));
        notEmpty(this.osVersion);
        jsonArray.add(new JsonPrimitive(this.osVersion));
        notEmpty(this.model);
        jsonArray.add(new JsonPrimitive(this.model));
        notEmpty(this.agentName);
        jsonArray.add(new JsonPrimitive(this.agentName));
        notEmpty(this.agentVersion);
        jsonArray.add(new JsonPrimitive(this.agentVersion));
        notEmpty(this.deviceId);
        jsonArray.add(new JsonPrimitive(this.deviceId));
        jsonArray.add(new JsonPrimitive(optional(this.countryCode)));
        jsonArray.add(new JsonPrimitive(optional(this.regionCode)));
        notEmpty(this.manufacturer);
        jsonArray.add(new JsonPrimitive(this.manufacturer));
        HashMap map = new HashMap();
        Map<String, String> map2 = this.misc;
        if (map2 != null && !map2.isEmpty()) {
            map.putAll(this.misc);
        }
        ApplicationFramework applicationFramework = this.applicationFramework;
        if (applicationFramework != null) {
            map.put("platform", applicationFramework.toString());
            String str = this.applicationFrameworkVersion;
            if (str != null) {
                map.put("platformVersion", str);
            }
        }
        jsonArray.add(new Gson().toJsonTree(map, BaseHarvestable.GSON_STRING_MAP_TYPE));
        return jsonArray;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeviceInformation deviceInformation = (DeviceInformation) obj;
        String str = this.agentName;
        String str2 = deviceInformation.agentName;
        if (str == null ? str2 != null : !str.equals(str2)) {
            return false;
        }
        String str3 = this.agentVersion;
        String str4 = deviceInformation.agentVersion;
        if (str3 == null ? str4 != null : !str3.equals(str4)) {
            return false;
        }
        String str5 = this.architecture;
        String str6 = deviceInformation.architecture;
        if (str5 == null ? str6 != null : !str5.equals(str6)) {
            return false;
        }
        String str7 = this.deviceId;
        String str8 = deviceInformation.deviceId;
        if (str7 == null ? str8 != null : !str7.equals(str8)) {
            return false;
        }
        String str9 = this.manufacturer;
        String str10 = deviceInformation.manufacturer;
        if (str9 == null ? str10 != null : !str9.equals(str10)) {
            return false;
        }
        String str11 = this.model;
        String str12 = deviceInformation.model;
        if (str11 == null ? str12 != null : !str11.equals(str12)) {
            return false;
        }
        String str13 = this.osBuild;
        String str14 = deviceInformation.osBuild;
        if (str13 == null ? str14 != null : !str13.equals(str14)) {
            return false;
        }
        String str15 = this.osName;
        String str16 = deviceInformation.osName;
        if (str15 == null ? str16 != null : !str15.equals(str16)) {
            return false;
        }
        String str17 = this.osVersion;
        String str18 = deviceInformation.osVersion;
        if (str17 == null ? str18 != null : !str17.equals(str18)) {
            return false;
        }
        String str19 = this.runTime;
        String str20 = deviceInformation.runTime;
        if (str19 == null ? str20 != null : !str19.equals(str20)) {
            return false;
        }
        String str21 = this.size;
        String str22 = deviceInformation.size;
        return str21 == null ? str22 == null : str21.equals(str22);
    }

    public String getAgentName() {
        return this.agentName;
    }

    public String getAgentVersion() {
        return this.agentVersion;
    }

    public ApplicationFramework getApplicationFramework() {
        return this.applicationFramework;
    }

    public String getApplicationFrameworkVersion() {
        return this.applicationFrameworkVersion;
    }

    public String getArchitecture() {
        return this.architecture;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public String getOsBuild() {
        return this.osBuild;
    }

    public String getOsName() {
        return this.osName;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getRegionCode() {
        return this.regionCode;
    }

    public String getRunTime() {
        return this.runTime;
    }

    public String getSize() {
        return this.size;
    }

    public int hashCode() {
        String str = this.osName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.osVersion;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.osBuild;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.model;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.agentName;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.agentVersion;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.deviceId;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.manufacturer;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.architecture;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.runTime;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.size;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public void setAgentName(String str) {
        this.agentName = str;
    }

    public void setAgentVersion(String str) {
        this.agentVersion = str;
    }

    public void setApplicationFramework(ApplicationFramework applicationFramework) {
        this.applicationFramework = applicationFramework;
    }

    public void setApplicationFrameworkVersion(String str) {
        this.applicationFrameworkVersion = str;
    }

    public void setArchitecture(String str) {
        this.architecture = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setMisc(Map<String, String> map) {
        this.misc = new HashMap(map);
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOsBuild(String str) {
        this.osBuild = str;
    }

    public void setOsName(String str) {
        this.osName = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setRegionCode(String str) {
        this.regionCode = str;
    }

    public void setRunTime(String str) {
        this.runTime = str;
    }

    public void setSize(String str) {
        this.size = str;
        addMisc("size", str);
    }

    @Override // com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public String toJsonString() {
        String str = this.manufacturer;
        String str2 = this.osName;
        String str3 = this.osVersion;
        String str4 = this.model;
        String str5 = this.agentName;
        String str6 = this.agentVersion;
        String str7 = this.deviceId;
        String str8 = this.countryCode;
        String str9 = this.regionCode;
        StringBuilder sbW = w.w("DeviceInformation{manufacturer='", str, "', osName='", str2, "', osVersion='");
        a.z(sbW, str3, "', model='", str4, "', agentName='");
        a.z(sbW, str5, "', agentVersion='", str6, "', deviceId='");
        a.z(sbW, str7, "', countryCode='", str8, "', regionCode='");
        return l.v(sbW, str9, "'}");
    }
}
