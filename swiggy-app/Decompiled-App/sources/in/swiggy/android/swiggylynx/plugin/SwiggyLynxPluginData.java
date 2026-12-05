package in.swiggy.android.swiggylynx.plugin;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.restempathy.RestEmpathyResponsePayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u0082\u0001\f\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "Landroid/os/Parcelable;", "SwiggyLynxCorePluginData", "PaymentLynxPluginData", "EmpathyLynxPluginData", "CartLynxPluginData", "DashPluginData", "PermissionPluginData", "LocationPluginData", "MenuListPluginData", "IrctcPluginData", "AppScannerPluginData", "FileUploadPluginData", "DynamicHeightWebViewPluginData", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$AppScannerPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$CartLynxPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$DashPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$DynamicHeightWebViewPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$EmpathyLynxPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$FileUploadPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$IrctcPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$LocationPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$MenuListPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$PaymentLynxPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$PermissionPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$SwiggyLynxCorePluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SwiggyLynxPluginData implements Parcelable {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$AppScannerPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AppScannerPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AppScannerPluginData f64922a = new AppScannerPluginData();

        @NotNull
        public static final Parcelable.Creator<AppScannerPluginData> CREATOR = new c();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$DashPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DashPluginData extends SwiggyLynxPluginData {

        @NotNull
        public static final Parcelable.Creator<DashPluginData> CREATOR = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64924a;

        public DashPluginData(String str) {
            str.getClass();
            this.f64924a = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF64924a() {
            return this.f64924a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DashPluginData) && Intrinsics.e(this.f64924a, ((DashPluginData) obj).f64924a);
        }

        public final int hashCode() {
            return this.f64924a.hashCode();
        }

        public final String toString() {
            return w.D("DashPluginData(url=", this.f64924a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeString(this.f64924a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$DynamicHeightWebViewPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DynamicHeightWebViewPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DynamicHeightWebViewPluginData f64925a = new DynamicHeightWebViewPluginData();

        @NotNull
        public static final Parcelable.Creator<DynamicHeightWebViewPluginData> CREATOR = new f();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$EmpathyLynxPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class EmpathyLynxPluginData extends SwiggyLynxPluginData {

        @NotNull
        public static final Parcelable.Creator<EmpathyLynxPluginData> CREATOR = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RestEmpathyResponsePayload f64926a;

        public EmpathyLynxPluginData(RestEmpathyResponsePayload restEmpathyResponsePayload) {
            restEmpathyResponsePayload.getClass();
            this.f64926a = restEmpathyResponsePayload;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RestEmpathyResponsePayload getF64926a() {
            return this.f64926a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EmpathyLynxPluginData) && Intrinsics.e(this.f64926a, ((EmpathyLynxPluginData) obj).f64926a);
        }

        public final int hashCode() {
            return this.f64926a.hashCode();
        }

        public final String toString() {
            return "EmpathyLynxPluginData(payload=" + this.f64926a + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            this.f64926a.writeToParcel(parcel, i2);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$FileUploadPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FileUploadPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final FileUploadPluginData f64927a = new FileUploadPluginData();

        @NotNull
        public static final Parcelable.Creator<FileUploadPluginData> CREATOR = new h();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$IrctcPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class IrctcPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final IrctcPluginData f64928a = new IrctcPluginData();

        @NotNull
        public static final Parcelable.Creator<IrctcPluginData> CREATOR = new i();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$LocationPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LocationPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LocationPluginData f64929a = new LocationPluginData();

        @NotNull
        public static final Parcelable.Creator<LocationPluginData> CREATOR = new j();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$MenuListPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MenuListPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final MenuListPluginData f64930a = new MenuListPluginData();

        @NotNull
        public static final Parcelable.Creator<MenuListPluginData> CREATOR = new k();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$PermissionPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PermissionPluginData extends SwiggyLynxPluginData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PermissionPluginData f64932a = new PermissionPluginData();

        @NotNull
        public static final Parcelable.Creator<PermissionPluginData> CREATOR = new m();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$SwiggyLynxCorePluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SwiggyLynxCorePluginData extends SwiggyLynxPluginData {

        @NotNull
        public static final Parcelable.Creator<SwiggyLynxCorePluginData> CREATOR = new n();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f64933a;
        public final Map b;

        public SwiggyLynxCorePluginData(Intent intent, Map map) {
            map.getClass();
            this.f64933a = intent;
            this.b = map;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Map getB() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SwiggyLynxCorePluginData)) {
                return false;
            }
            SwiggyLynxCorePluginData swiggyLynxCorePluginData = (SwiggyLynxCorePluginData) obj;
            return Intrinsics.e(this.f64933a, swiggyLynxCorePluginData.f64933a) && Intrinsics.e(this.b, swiggyLynxCorePluginData.b);
        }

        public final int hashCode() {
            Intent intent = this.f64933a;
            return this.b.hashCode() + ((intent == null ? 0 : intent.hashCode()) * 31);
        }

        public final String toString() {
            return "SwiggyLynxCorePluginData(switchToNativeIntent=" + this.f64933a + ", headers=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeParcelable(this.f64933a, i2);
            Map map = this.b;
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$CartLynxPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CartLynxPluginData extends SwiggyLynxPluginData {

        @NotNull
        public static final Parcelable.Creator<CartLynxPluginData> CREATOR = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64923a;

        public CartLynxPluginData(String str) {
            this.f64923a = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF64923a() {
            return this.f64923a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CartLynxPluginData) && Intrinsics.e(this.f64923a, ((CartLynxPluginData) obj).f64923a);
        }

        public final int hashCode() {
            String str = this.f64923a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return w.D("CartLynxPluginData(source=", this.f64923a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeString(this.f64923a);
        }

        public /* synthetic */ CartLynxPluginData() {
            this(null);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData$PaymentLynxPluginData;", "Lin/swiggy/android/swiggylynx/plugin/SwiggyLynxPluginData;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PaymentLynxPluginData extends SwiggyLynxPluginData {

        @NotNull
        public static final Parcelable.Creator<PaymentLynxPluginData> CREATOR = new l();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64931a;

        public PaymentLynxPluginData(String str) {
            this.f64931a = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF64931a() {
            return this.f64931a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PaymentLynxPluginData) && Intrinsics.e(this.f64931a, ((PaymentLynxPluginData) obj).f64931a);
        }

        public final int hashCode() {
            String str = this.f64931a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return w.D("PaymentLynxPluginData(source=", this.f64931a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeString(this.f64931a);
        }

        public /* synthetic */ PaymentLynxPluginData() {
            this(null);
        }
    }
}
