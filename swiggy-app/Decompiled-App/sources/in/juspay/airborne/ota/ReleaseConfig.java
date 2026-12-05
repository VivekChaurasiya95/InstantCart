package in.juspay.airborne.ota;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0080\b\u0018\u0000 \u001f2\u00020\u0001:\u0005\u001f !\"#B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0006\u0010\u001d\u001a\u00020\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"Lin/juspay/airborne/ota/ReleaseConfig;", "", LoggingConstants.VERSION_KEY, "", PaymentConstants.Category.CONFIG, "Lin/juspay/airborne/ota/ReleaseConfig$Config;", "pkg", "Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", Constants.RESOURCES_DIR_NAME, "Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "(Ljava/lang/String;Lin/juspay/airborne/ota/ReleaseConfig$Config;Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;)V", "getConfig", "()Lin/juspay/airborne/ota/ReleaseConfig$Config;", "getPkg", "()Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "getResources", "()Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "serialize", "toString", "Companion", "Config", "PackageManifest", "ResourceManifest", "Split", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final /* data */ class ReleaseConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Config config;

    @NotNull
    private final PackageManifest pkg;

    @NotNull
    private final ResourceManifest resources;

    @NotNull
    private final String version;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000f\u0010\rJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0012\u0010\rJ$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\n\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u0014\u0010\u001a\u001a\u00020\u001b*\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0014\u0010\u001e\u001a\u00020\u001f*\u00020\u00062\u0006\u0010 \u001a\u00020\u000bH\u0002\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lin/juspay/airborne/ota/ReleaseConfig$Companion;", "", "()V", "configFromJSON", "Lin/juspay/airborne/ota/ReleaseConfig$Config;", "json", "Lorg/json/JSONObject;", "deSerialize", "Lkotlin/Result;", "Lin/juspay/airborne/ota/ReleaseConfig;", "serialized", "", "deSerialize-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "deSerializeConfig", "deSerializeConfig-IoAF18A", "deSerializePackage", "Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "deSerializePackage-IoAF18A", "deSerializeResources", "Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "deSerializeResources-IoAF18A", "packageFromJSON", "resourcesFromJSON", "array", "Lorg/json/JSONArray;", "getSplit", "Lin/juspay/airborne/ota/ReleaseConfig$Split;", "i", "", "getURL", "Ljava/net/URL;", PayU3DS2Constants.KEY, "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Config configFromJSON(JSONObject json) throws JSONException {
            String string = json.getString(LoggingConstants.VERSION_KEY);
            string.getClass();
            long j2 = json.getLong("release_config_timeout");
            long j3 = json.getLong("boot_timeout");
            JSONObject jSONObject = json.getJSONObject("properties");
            jSONObject.getClass();
            return new Config(string, j2, j3, jSONObject);
        }

        private final Split getSplit(JSONArray jSONArray, int i2) throws JSONException {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                jSONObject.getClass();
                URL url = getURL(jSONObject, PaymentConstants.URL);
                String string = jSONObject.getString("file_path");
                string.getClass();
                return new Split(url, string, jSONObject.has("is_downloaded") ? Boolean.valueOf(jSONObject.getBoolean("is_downloaded")) : null);
            } catch (JSONException unused) {
                throw new JSONException(l.j(i2, "JSON at index '", "' is not a valid Split"));
            }
        }

        private final URL getURL(JSONObject jSONObject, String str) throws JSONException {
            try {
                return new URL(jSONObject.getString(str));
            } catch (MalformedURLException unused) {
                throw new JSONException(w.D("Property '", str, "' is not a valid URL."));
            }
        }

        @NotNull
        /* JADX INFO: renamed from: deSerialize-IoAF18A, reason: not valid java name */
        public final Object m268deSerializeIoAF18A(@NotNull String serialized) {
            serialized.getClass();
            try {
                JSONObject jSONObject = new JSONObject(serialized);
                String string = jSONObject.getString(LoggingConstants.VERSION_KEY);
                string.getClass();
                JSONObject jSONObject2 = jSONObject.getJSONObject(PaymentConstants.Category.CONFIG);
                jSONObject2.getClass();
                Config configConfigFromJSON = configFromJSON(jSONObject2);
                JSONObject jSONObject3 = jSONObject.getJSONObject(Constants.PACKAGE_DIR_NAME);
                jSONObject3.getClass();
                PackageManifest packageManifestPackageFromJSON = packageFromJSON(jSONObject3);
                JSONArray jSONArray = jSONObject.getJSONArray(Constants.RESOURCES_DIR_NAME);
                jSONArray.getClass();
                ReleaseConfig releaseConfig = new ReleaseConfig(string, configConfigFromJSON, packageManifestPackageFromJSON, resourcesFromJSON(jSONArray));
                k kVar = Result.b;
                return releaseConfig;
            } catch (JSONException e2) {
                k kVar2 = Result.b;
                return new Result.Failure(e2);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: deSerializeConfig-IoAF18A, reason: not valid java name */
        public final Object m269deSerializeConfigIoAF18A(@NotNull String serialized) {
            serialized.getClass();
            try {
                k kVar = Result.b;
                return configFromJSON(new JSONObject(serialized));
            } catch (JSONException e2) {
                k kVar2 = Result.b;
                return new Result.Failure(e2);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: deSerializePackage-IoAF18A, reason: not valid java name */
        public final Object m270deSerializePackageIoAF18A(@NotNull String serialized) {
            serialized.getClass();
            try {
                k kVar = Result.b;
                return packageFromJSON(new JSONObject(serialized));
            } catch (JSONException e2) {
                k kVar2 = Result.b;
                return new Result.Failure(e2);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: deSerializeResources-IoAF18A, reason: not valid java name */
        public final Object m271deSerializeResourcesIoAF18A(@NotNull String serialized) {
            serialized.getClass();
            try {
                k kVar = Result.b;
                return resourcesFromJSON(new JSONArray(serialized));
            } catch (JSONException e2) {
                k kVar2 = Result.b;
                return new Result.Failure(e2);
            }
        }

        @NotNull
        public final PackageManifest packageFromJSON(@NotNull JSONObject json) {
            Split split;
            json.getClass();
            Object obj = json.get(FirebaseAnalytics.Param.INDEX);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                URL url = getURL(jSONObject, PaymentConstants.URL);
                String string = jSONObject.getString("file_path");
                string.getClass();
                split = new Split(url, string, json.has("is_downloaded") ? Boolean.valueOf(json.getBoolean("is_downloaded")) : null);
            } else {
                split = new Split(getURL(json, FirebaseAnalytics.Param.INDEX));
            }
            String string2 = json.getString("name");
            string2.getClass();
            String string3 = json.getString(LoggingConstants.VERSION_KEY);
            string3.getClass();
            JSONObject jSONObject2 = json.getJSONObject("properties");
            jSONObject2.getClass();
            JSONArray jSONArray = json.getJSONArray("important");
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(ReleaseConfig.INSTANCE.getSplit(jSONArray, i2));
            }
            JSONArray jSONArray2 = json.getJSONArray("lazy");
            int length2 = jSONArray2.length();
            ArrayList arrayList2 = new ArrayList(length2);
            for (int i3 = 0; i3 < length2; i3++) {
                arrayList2.add(ReleaseConfig.INSTANCE.getSplit(jSONArray2, i3));
            }
            return new PackageManifest(string2, string3, jSONObject2, split, arrayList, arrayList2);
        }

        @NotNull
        public final ResourceManifest resourcesFromJSON(@NotNull JSONArray array) {
            array.getClass();
            int length = array.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(ReleaseConfig.INSTANCE.getSplit(array, i2));
            }
            return new ResourceManifest(arrayList);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0006\u0010\u001b\u001a\u00020\bJ\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lin/juspay/airborne/ota/ReleaseConfig$Config;", "", LoggingConstants.VERSION_KEY, "", "releaseConfigTimeout", "", "bootTimeout", "properties", "Lorg/json/JSONObject;", "(Ljava/lang/String;JJLorg/json/JSONObject;)V", "getBootTimeout", "()J", "getProperties", "()Lorg/json/JSONObject;", "getReleaseConfigTimeout", "getVersion", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toJSON", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Config {
        private final long bootTimeout;

        @NotNull
        private final JSONObject properties;
        private final long releaseConfigTimeout;

        @NotNull
        private final String version;

        public Config(@NotNull String str, long j2, long j3, @NotNull JSONObject jSONObject) {
            str.getClass();
            jSONObject.getClass();
            this.version = str;
            this.releaseConfigTimeout = j2;
            this.bootTimeout = j3;
            this.properties = jSONObject;
        }

        public static /* synthetic */ Config copy$default(Config config, String str, long j2, long j3, JSONObject jSONObject, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = config.version;
            }
            if ((i2 & 2) != 0) {
                j2 = config.releaseConfigTimeout;
            }
            if ((i2 & 4) != 0) {
                j3 = config.bootTimeout;
            }
            if ((i2 & 8) != 0) {
                jSONObject = config.properties;
            }
            JSONObject jSONObject2 = jSONObject;
            return config.copy(str, j2, j3, jSONObject2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getReleaseConfigTimeout() {
            return this.releaseConfigTimeout;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getBootTimeout() {
            return this.bootTimeout;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final JSONObject getProperties() {
            return this.properties;
        }

        @NotNull
        public final Config copy(@NotNull String version, long releaseConfigTimeout, long bootTimeout, @NotNull JSONObject properties) {
            version.getClass();
            properties.getClass();
            return new Config(version, releaseConfigTimeout, bootTimeout, properties);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.e(this.version, config.version) && this.releaseConfigTimeout == config.releaseConfigTimeout && this.bootTimeout == config.bootTimeout && Intrinsics.e(this.properties, config.properties);
        }

        public final long getBootTimeout() {
            return this.bootTimeout;
        }

        @NotNull
        public final JSONObject getProperties() {
            return this.properties;
        }

        public final long getReleaseConfigTimeout() {
            return this.releaseConfigTimeout;
        }

        @NotNull
        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return this.properties.hashCode() + l.c(l.c(this.version.hashCode() * 31, 31, this.releaseConfigTimeout), 31, this.bootTimeout);
        }

        @NotNull
        public final JSONObject toJSON() {
            JSONObject jSONObjectPut = new JSONObject().put(LoggingConstants.VERSION_KEY, this.version).put("release_config_timeout", this.releaseConfigTimeout).put("boot_timeout", this.bootTimeout).put("properties", this.properties);
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }

        @NotNull
        public String toString() {
            return "Config(version=" + this.version + ", releaseConfigTimeout=" + this.releaseConfigTimeout + ", bootTimeout=" + this.bootTimeout + ", properties=" + this.properties + ')';
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003JS\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\u0006\u0010+\u001a\u00020\u0006J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001b¨\u0006-"}, d2 = {"Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "", "name", "", LoggingConstants.VERSION_KEY, "properties", "Lorg/json/JSONObject;", FirebaseAnalytics.Param.INDEX, "Lin/juspay/airborne/ota/ReleaseConfig$Split;", "important", "", "lazy", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lin/juspay/airborne/ota/ReleaseConfig$Split;Ljava/util/List;Ljava/util/List;)V", "allSplits", "getAllSplits", "()Ljava/util/List;", "fileNames", "getFileNames", "filePaths", "getFilePaths", "getImportant", "importantSplits", "getImportantSplits", "getIndex", "()Lin/juspay/airborne/ota/ReleaseConfig$Split;", "getLazy", "getName", "()Ljava/lang/String;", "getProperties", "()Lorg/json/JSONObject;", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toJSON", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PackageManifest {

        @NotNull
        private final List<Split> important;
        private final Split index;

        @NotNull
        private final List<Split> lazy;

        @NotNull
        private final String name;

        @NotNull
        private final JSONObject properties;

        @NotNull
        private final String version;

        public PackageManifest(@NotNull String str, @NotNull String str2, @NotNull JSONObject jSONObject, Split split, @NotNull List<Split> list, @NotNull List<Split> list2) {
            str.getClass();
            str2.getClass();
            jSONObject.getClass();
            list.getClass();
            list2.getClass();
            this.name = str;
            this.version = str2;
            this.properties = jSONObject;
            this.index = split;
            this.important = list;
            this.lazy = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PackageManifest copy$default(PackageManifest packageManifest, String str, String str2, JSONObject jSONObject, Split split, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = packageManifest.name;
            }
            if ((i2 & 2) != 0) {
                str2 = packageManifest.version;
            }
            if ((i2 & 4) != 0) {
                jSONObject = packageManifest.properties;
            }
            if ((i2 & 8) != 0) {
                split = packageManifest.index;
            }
            if ((i2 & 16) != 0) {
                list = packageManifest.important;
            }
            if ((i2 & 32) != 0) {
                list2 = packageManifest.lazy;
            }
            List list3 = list;
            List list4 = list2;
            return packageManifest.copy(str, str2, jSONObject, split, list3, list4);
        }

        private final List<Split> getAllSplits() {
            List<Split> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.j0(CollectionsKt.G0(this.lazy), CollectionsKt.j0(a0.k(this.index), CollectionsKt.G0(this.important))));
            listUnmodifiableList.getClass();
            return listUnmodifiableList;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JSONObject getProperties() {
            return this.properties;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Split getIndex() {
            return this.index;
        }

        @NotNull
        public final List<Split> component5() {
            return this.important;
        }

        @NotNull
        public final List<Split> component6() {
            return this.lazy;
        }

        @NotNull
        public final PackageManifest copy(@NotNull String name, @NotNull String version, @NotNull JSONObject properties, Split index, @NotNull List<Split> important, @NotNull List<Split> lazy) {
            name.getClass();
            version.getClass();
            properties.getClass();
            important.getClass();
            lazy.getClass();
            return new PackageManifest(name, version, properties, index, important, lazy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageManifest)) {
                return false;
            }
            PackageManifest packageManifest = (PackageManifest) other;
            return Intrinsics.e(this.name, packageManifest.name) && Intrinsics.e(this.version, packageManifest.version) && Intrinsics.e(this.properties, packageManifest.properties) && Intrinsics.e(this.index, packageManifest.index) && Intrinsics.e(this.important, packageManifest.important) && Intrinsics.e(this.lazy, packageManifest.lazy);
        }

        @NotNull
        public final List<String> getFileNames() {
            List<Split> allSplits = getAllSplits();
            ArrayList arrayList = new ArrayList(b0.q(allSplits, 10));
            Iterator<T> it = allSplits.iterator();
            while (it.hasNext()) {
                arrayList.add(((Split) it.next()).getFileName());
            }
            return arrayList;
        }

        @NotNull
        public final List<String> getFilePaths() {
            List<Split> allSplits = getAllSplits();
            ArrayList arrayList = new ArrayList(b0.q(allSplits, 10));
            Iterator<T> it = allSplits.iterator();
            while (it.hasNext()) {
                arrayList.add(((Split) it.next()).getFilePath());
            }
            return arrayList;
        }

        @NotNull
        public final List<Split> getImportant() {
            return this.important;
        }

        @NotNull
        public final List<Split> getImportantSplits() {
            List<Split> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.j0(a0.k(this.index), CollectionsKt.G0(this.important)));
            listUnmodifiableList.getClass();
            return listUnmodifiableList;
        }

        public final Split getIndex() {
            return this.index;
        }

        @NotNull
        public final List<Split> getLazy() {
            return this.lazy;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final JSONObject getProperties() {
            return this.properties;
        }

        @NotNull
        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = (this.properties.hashCode() + w.b(this.name.hashCode() * 31, 31, this.version)) * 31;
            Split split = this.index;
            return this.lazy.hashCode() + l.d((iHashCode + (split == null ? 0 : split.hashCode())) * 31, 31, this.important);
        }

        @NotNull
        public final JSONObject toJSON() {
            JSONObject jSONObjectPut = new JSONObject().put("name", this.name).put(LoggingConstants.VERSION_KEY, this.version).put("properties", this.properties);
            Split split = this.index;
            JSONObject jSONObjectPut2 = jSONObjectPut.put(FirebaseAnalytics.Param.INDEX, split != null ? split.toJSON() : null);
            List<Split> list = this.important;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Split) it.next()).toJSON());
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("important", new JSONArray((Collection) arrayList));
            List<Split> list2 = this.lazy;
            ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Split) it2.next()).toJSON());
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("lazy", new JSONArray((Collection) arrayList2));
            jSONObjectPut4.getClass();
            return jSONObjectPut4;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("PackageManifest(name=");
            sb.append(this.name);
            sb.append(", version=");
            sb.append(this.version);
            sb.append(", properties=");
            sb.append(this.properties);
            sb.append(", index=");
            sb.append(this.index);
            sb.append(", important=");
            sb.append(this.important);
            sb.append(", lazy=");
            return androidx.activity.a.p(sb, this.lazy, ')');
        }
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0004J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001HÂ\u0003J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0003J\u0017\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0096\u0001J\u0019\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\u0011\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\nH\u0096\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u0006J\t\u0010\u001c\u001a\u00020\nHÖ\u0001J\u0011\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0001J\t\u0010\u001e\u001a\u00020\u000fH\u0096\u0001J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0096\u0003J\u0011\u0010!\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0001J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0096\u0001J\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020#2\u0006\u0010\u0019\u001a\u00020\nH\u0096\u0001J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0096\u0001J\u0006\u0010'\u001a\u00020(J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00018F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006*"}, d2 = {"Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "", "Lin/juspay/airborne/ota/ReleaseConfig$Split;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "(Ljava/util/List;)V", "filePaths", "", "getFilePaths", "()Ljava/util/List;", "size", "", "getSize", "()I", "component1", "contains", "", "element", "containsAll", "elements", "", "copy", "equals", "other", "", "get", FirebaseAnalytics.Param.INDEX, "getResource", "name", "hashCode", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "toJSON", "Lorg/json/JSONArray;", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ResourceManifest implements List<Split>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final List<Split> entries;

        public ResourceManifest(@NotNull List<Split> list) {
            list.getClass();
            this.entries = list;
        }

        private final List<Split> component1() {
            return this.entries;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ResourceManifest copy$default(ResourceManifest resourceManifest, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = resourceManifest.entries;
            }
            return resourceManifest.copy(list);
        }

        /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
        public void add2(int i2, Split split) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i2, Collection<? extends Split> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Split) {
                return contains((Split) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> elements) {
            elements.getClass();
            return this.entries.containsAll(elements);
        }

        @NotNull
        public final ResourceManifest copy(@NotNull List<Split> entries) {
            entries.getClass();
            return new ResourceManifest(entries);
        }

        @Override // java.util.List, java.util.Collection
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResourceManifest) && Intrinsics.e(this.entries, ((ResourceManifest) other).entries);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.List
        @NotNull
        public Split get(int index) {
            return this.entries.get(index);
        }

        @NotNull
        public final List<String> getFilePaths() {
            List<Split> list = this.entries;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Split) it.next()).getFilePath());
            }
            return arrayList;
        }

        public final Split getResource(@NotNull String name) {
            Object next;
            name.getClass();
            Iterator<T> it = this.entries.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.e(((Split) next).getFilePath(), name)) {
                    return (Split) next;
                }
            }
            next = null;
            return (Split) next;
        }

        public int getSize() {
            return this.entries.size();
        }

        @Override // java.util.List, java.util.Collection
        public int hashCode() {
            return this.entries.hashCode();
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Split) {
                return indexOf((Split) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.entries.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<Split> iterator() {
            return this.entries.iterator();
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Split) {
                return lastIndexOf((Split) obj);
            }
            return -1;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Split> listIterator() {
            return this.entries.listIterator();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.List
        public Split remove(int i2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<Split> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
        public Split set2(int i2, Split split) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        public void sort(Comparator<? super Split> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public List<Split> subList(int fromIndex, int toIndex) {
            return this.entries.subList(fromIndex, toIndex);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            tArr.getClass();
            return (T[]) kotlin.jvm.internal.g.b(this, tArr);
        }

        @NotNull
        public final JSONArray toJSON() {
            JSONArray jSONArray = new JSONArray();
            Iterator<Split> it = this.entries.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJSON());
            }
            return jSONArray;
        }

        @NotNull
        public String toString() {
            return androidx.activity.a.p(new StringBuilder("ResourceManifest(entries="), this.entries, ')');
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i2, Split split) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends Split> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Split> listIterator(int index) {
            return this.entries.listIterator(index);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Split remove(int i2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Split set(int i2, Split split) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return kotlin.jvm.internal.g.a(this);
        }

        public boolean add(Split split) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean contains(@NotNull Split element) {
            element.getClass();
            return this.entries.contains(element);
        }

        public int indexOf(@NotNull Split element) {
            element.getClass();
            return this.entries.indexOf(element);
        }

        public int lastIndexOf(@NotNull Split element) {
            element.getClass();
            return this.entries.lastIndexOf(element);
        }
    }

    public ReleaseConfig(@NotNull String str, @NotNull Config config, @NotNull PackageManifest packageManifest, @NotNull ResourceManifest resourceManifest) {
        str.getClass();
        config.getClass();
        packageManifest.getClass();
        resourceManifest.getClass();
        this.version = str;
        this.config = config;
        this.pkg = packageManifest;
        this.resources = resourceManifest;
    }

    public static /* synthetic */ ReleaseConfig copy$default(ReleaseConfig releaseConfig, String str, Config config, PackageManifest packageManifest, ResourceManifest resourceManifest, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = releaseConfig.version;
        }
        if ((i2 & 2) != 0) {
            config = releaseConfig.config;
        }
        if ((i2 & 4) != 0) {
            packageManifest = releaseConfig.pkg;
        }
        if ((i2 & 8) != 0) {
            resourceManifest = releaseConfig.resources;
        }
        return releaseConfig.copy(str, config, packageManifest, resourceManifest);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Config getConfig() {
        return this.config;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PackageManifest getPkg() {
        return this.pkg;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ResourceManifest getResources() {
        return this.resources;
    }

    @NotNull
    public final ReleaseConfig copy(@NotNull String version, @NotNull Config config, @NotNull PackageManifest pkg, @NotNull ResourceManifest resources) {
        version.getClass();
        config.getClass();
        pkg.getClass();
        resources.getClass();
        return new ReleaseConfig(version, config, pkg, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReleaseConfig)) {
            return false;
        }
        ReleaseConfig releaseConfig = (ReleaseConfig) other;
        return Intrinsics.e(this.version, releaseConfig.version) && Intrinsics.e(this.config, releaseConfig.config) && Intrinsics.e(this.pkg, releaseConfig.pkg) && Intrinsics.e(this.resources, releaseConfig.resources);
    }

    @NotNull
    public final Config getConfig() {
        return this.config;
    }

    @NotNull
    public final PackageManifest getPkg() {
        return this.pkg;
    }

    @NotNull
    public final ResourceManifest getResources() {
        return this.resources;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.resources.hashCode() + ((this.pkg.hashCode() + ((this.config.hashCode() + (this.version.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public final String serialize() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(LoggingConstants.VERSION_KEY, this.version).put(PaymentConstants.Category.CONFIG, this.config.toJSON()).put(Constants.PACKAGE_DIR_NAME, this.pkg.toJSON()).put(Constants.RESOURCES_DIR_NAME, this.resources.toJSON());
        String string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
        string.getClass();
        return string;
    }

    @NotNull
    public String toString() {
        return "ReleaseConfig(version=" + this.version + ", config=" + this.config + ", pkg=" + this.pkg + ", resources=" + this.resources + ')';
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J.\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0006\u0010\u001f\u001a\u00020 J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lin/juspay/airborne/ota/ReleaseConfig$Split;", "", PaymentConstants.URL, "Ljava/net/URL;", "(Ljava/net/URL;)V", "filePath", "", "isDownloaded", "", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/Boolean;)V", HexAttribute.HEX_ATTR_FILENAME, "getFileName", "()Ljava/lang/String;", "getFilePath", "setFilePath", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setDownloaded", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getUrl", "()Ljava/net/URL;", "component1", "component2", "component3", "copy", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/Boolean;)Lin/juspay/airborne/ota/ReleaseConfig$Split;", "equals", "other", "hashCode", "", "toJSON", "Lorg/json/JSONObject;", "toString", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Split {

        @NotNull
        private final String fileName;

        @NotNull
        private String filePath;
        private Boolean isDownloaded;

        @NotNull
        private final URL url;

        public Split(@NotNull URL url, @NotNull String str, Boolean bool) {
            url.getClass();
            str.getClass();
            this.url = url;
            this.filePath = str;
            this.isDownloaded = bool;
            this.fileName = (String) CollectionsKt.c0(StringsKt__StringsKt.split$default(str, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
        }

        public static /* synthetic */ Split copy$default(Split split, URL url, String str, Boolean bool, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                url = split.url;
            }
            if ((i2 & 2) != 0) {
                str = split.filePath;
            }
            if ((i2 & 4) != 0) {
                bool = split.isDownloaded;
            }
            return split.copy(url, str, bool);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final URL getUrl() {
            return this.url;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFilePath() {
            return this.filePath;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getIsDownloaded() {
            return this.isDownloaded;
        }

        @NotNull
        public final Split copy(@NotNull URL url, @NotNull String filePath, Boolean isDownloaded) {
            url.getClass();
            filePath.getClass();
            return new Split(url, filePath, isDownloaded);
        }

        public boolean equals(Object other) {
            if (!(other instanceof Split)) {
                return false;
            }
            Split split = (Split) other;
            return Intrinsics.e(this.url.toURI(), split.url.toURI()) && Intrinsics.e(this.filePath, split.filePath);
        }

        @NotNull
        public final String getFileName() {
            return this.fileName;
        }

        @NotNull
        public final String getFilePath() {
            return this.filePath;
        }

        @NotNull
        public final URL getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.filePath.hashCode() + (this.url.toURI().hashCode() * 31);
        }

        public final Boolean isDownloaded() {
            return this.isDownloaded;
        }

        public final void setDownloaded(Boolean bool) {
            this.isDownloaded = bool;
        }

        public final void setFilePath(@NotNull String str) {
            str.getClass();
            this.filePath = str;
        }

        @NotNull
        public final JSONObject toJSON() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put(PaymentConstants.URL, this.url.toString()).put("file_path", this.filePath);
            Boolean bool = this.isDownloaded;
            if (bool != null) {
                jSONObjectPut.put("is_downloaded", bool);
            }
            jSONObjectPut.getClass();
            return jSONObjectPut;
        }

        @NotNull
        public String toString() {
            return "Split(url=" + this.url + ", filePath=" + this.filePath + ", isDownloaded=" + this.isDownloaded + ')';
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Split(@NotNull URL url) {
            url.getClass();
            String path = url.getPath();
            path.getClass();
            this(url, (String) CollectionsKt.c0(StringsKt__StringsKt.split$default(path, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null)), null);
        }
    }
}
