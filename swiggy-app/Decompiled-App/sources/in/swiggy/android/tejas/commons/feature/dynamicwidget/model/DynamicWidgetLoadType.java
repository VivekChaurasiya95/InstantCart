package in.swiggy.android.tejas.commons.feature.dynamicwidget.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;", "", "<init>", "()V", "CDN", "BACKEND", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType$BACKEND;", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType$CDN;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DynamicWidgetLoadType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType$BACKEND;", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class BACKEND extends DynamicWidgetLoadType {

        @NotNull
        public static final BACKEND INSTANCE = new BACKEND();

        private BACKEND() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType$CDN;", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetLoadType;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CDN extends DynamicWidgetLoadType {

        @NotNull
        public static final CDN INSTANCE = new CDN();

        private CDN() {
            super(null);
        }
    }

    public /* synthetic */ DynamicWidgetLoadType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DynamicWidgetLoadType() {
    }
}
