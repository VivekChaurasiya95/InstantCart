package in.swiggy.android.tejas.commons.feature.dynamicwidget.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.payu.threeDS2.constants.LoggingConstants;
import com.swiggy.android.dw.schema.model.v2.m1;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJN\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "", "", LoggingConstants.VERSION_KEY, "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;", "loadType", "template", "", "Lcom/swiggy/android/dw/schema/model/v2/m1;", "templatingConfig", "protoBindingJson", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;", "component3", "component4", "()Ljava/util/Map;", "component5", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVersion", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;", "getLoadType", "getTemplate", "Ljava/util/Map;", "getTemplatingConfig", "getProtoBindingJson", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicWidgetConfig {

    @NotNull
    private final DynamicWidgetLoadType loadType;

    @NotNull
    private final String protoBindingJson;

    @NotNull
    private final String template;

    @NotNull
    private final Map<String, m1> templatingConfig;

    @NotNull
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicWidgetConfig(@NotNull String str, @NotNull DynamicWidgetLoadType dynamicWidgetLoadType, @NotNull String str2, @NotNull Map<String, ? extends m1> map, @NotNull String str3) {
        str.getClass();
        dynamicWidgetLoadType.getClass();
        str2.getClass();
        map.getClass();
        str3.getClass();
        this.version = str;
        this.loadType = dynamicWidgetLoadType;
        this.template = str2;
        this.templatingConfig = map;
        this.protoBindingJson = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicWidgetConfig copy$default(DynamicWidgetConfig dynamicWidgetConfig, String str, DynamicWidgetLoadType dynamicWidgetLoadType, String str2, Map map, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dynamicWidgetConfig.version;
        }
        if ((i2 & 2) != 0) {
            dynamicWidgetLoadType = dynamicWidgetConfig.loadType;
        }
        if ((i2 & 4) != 0) {
            str2 = dynamicWidgetConfig.template;
        }
        if ((i2 & 8) != 0) {
            map = dynamicWidgetConfig.templatingConfig;
        }
        if ((i2 & 16) != 0) {
            str3 = dynamicWidgetConfig.protoBindingJson;
        }
        String str4 = str3;
        String str5 = str2;
        return dynamicWidgetConfig.copy(str, dynamicWidgetLoadType, str5, map, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DynamicWidgetLoadType getLoadType() {
        return this.loadType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    @NotNull
    public final Map<String, m1> component4() {
        return this.templatingConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProtoBindingJson() {
        return this.protoBindingJson;
    }

    @NotNull
    public final DynamicWidgetConfig copy(@NotNull String version, @NotNull DynamicWidgetLoadType loadType, @NotNull String template, @NotNull Map<String, ? extends m1> templatingConfig, @NotNull String protoBindingJson) {
        version.getClass();
        loadType.getClass();
        template.getClass();
        templatingConfig.getClass();
        protoBindingJson.getClass();
        return new DynamicWidgetConfig(version, loadType, template, templatingConfig, protoBindingJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicWidgetConfig)) {
            return false;
        }
        DynamicWidgetConfig dynamicWidgetConfig = (DynamicWidgetConfig) other;
        return Intrinsics.e(this.version, dynamicWidgetConfig.version) && Intrinsics.e(this.loadType, dynamicWidgetConfig.loadType) && Intrinsics.e(this.template, dynamicWidgetConfig.template) && Intrinsics.e(this.templatingConfig, dynamicWidgetConfig.templatingConfig) && Intrinsics.e(this.protoBindingJson, dynamicWidgetConfig.protoBindingJson);
    }

    @NotNull
    public final DynamicWidgetLoadType getLoadType() {
        return this.loadType;
    }

    @NotNull
    public final String getProtoBindingJson() {
        return this.protoBindingJson;
    }

    @NotNull
    public final String getTemplate() {
        return this.template;
    }

    @NotNull
    public final Map<String, m1> getTemplatingConfig() {
        return this.templatingConfig;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.protoBindingJson.hashCode() + a.d(this.templatingConfig, w.b((this.loadType.hashCode() + (this.version.hashCode() * 31)) * 31, 31, this.template), 31);
    }

    @NotNull
    public String toString() {
        String str = this.version;
        DynamicWidgetLoadType dynamicWidgetLoadType = this.loadType;
        String str2 = this.template;
        Map<String, m1> map = this.templatingConfig;
        String str3 = this.protoBindingJson;
        StringBuilder sb = new StringBuilder("DynamicWidgetConfig(version=");
        sb.append(str);
        sb.append(", loadType=");
        sb.append(dynamicWidgetLoadType);
        sb.append(", template=");
        sb.append(str2);
        sb.append(", templatingConfig=");
        sb.append(map);
        sb.append(", protoBindingJson=");
        return l.v(sb, str3, ")");
    }

    public /* synthetic */ DynamicWidgetConfig(String str, DynamicWidgetLoadType dynamicWidgetLoadType, String str2, Map map, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, dynamicWidgetLoadType, str2, map, (i2 & 16) != 0 ? "" : str3);
    }
}
