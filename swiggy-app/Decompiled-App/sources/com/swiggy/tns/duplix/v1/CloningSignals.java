package com.swiggy.tns.duplix.v1;

import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.payu.otpparser.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/swiggy/tns/duplix/v1/CloningSignals;", "Lcom/squareup/wire/Message;", "", "", "app_files_dir_path_invalid", "work_profile_enabled", "device_model_vmos", "developer_mode_enabled", "", Constants.PACKAGE_NAME, "emulator_status", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZZZLjava/lang/String;ZLokio/ByteString;)V", "Z", "getApp_files_dir_path_invalid", "()Z", "getWork_profile_enabled", "getDevice_model_vmos", "getDeveloper_mode_enabled", "Ljava/lang/String;", "getPackage_name", "()Ljava/lang/String;", "getEmulator_status", "duplix"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CloningSignals extends Message {

    @NotNull
    public static final ProtoAdapter<CloningSignals> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(CloningSignals.class), "type.googleapis.com/swiggy.tns.duplix.v1.CloningSignals", Syntax.PROTO_3, null, "swiggy/tns/duplix/v1/cloning_signals.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "appFilesDirPathInvalid", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean app_files_dir_path_invalid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "developerModeEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean developer_mode_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "deviceModelVmos", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean device_model_vmos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "emulatorStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean emulator_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String package_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "workProfileEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean work_profile_enabled;

    public /* synthetic */ CloningSignals(boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? false : z5, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static CloningSignals a(CloningSignals cloningSignals, ByteString byteString) {
        boolean z = cloningSignals.app_files_dir_path_invalid;
        boolean z2 = cloningSignals.work_profile_enabled;
        boolean z3 = cloningSignals.device_model_vmos;
        boolean z4 = cloningSignals.developer_mode_enabled;
        String str = cloningSignals.package_name;
        boolean z5 = cloningSignals.emulator_status;
        cloningSignals.getClass();
        return new CloningSignals(z, z2, z3, z4, str, z5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CloningSignals)) {
            return false;
        }
        CloningSignals cloningSignals = (CloningSignals) obj;
        return Intrinsics.e(unknownFields(), cloningSignals.unknownFields()) && this.app_files_dir_path_invalid == cloningSignals.app_files_dir_path_invalid && this.work_profile_enabled == cloningSignals.work_profile_enabled && this.device_model_vmos == cloningSignals.device_model_vmos && this.developer_mode_enabled == cloningSignals.developer_mode_enabled && Intrinsics.e(this.package_name, cloningSignals.package_name) && this.emulator_status == cloningSignals.emulator_status;
    }

    public final boolean getApp_files_dir_path_invalid() {
        return this.app_files_dir_path_invalid;
    }

    public final boolean getDeveloper_mode_enabled() {
        return this.developer_mode_enabled;
    }

    public final boolean getDevice_model_vmos() {
        return this.device_model_vmos;
    }

    public final boolean getEmulator_status() {
        return this.emulator_status;
    }

    @NotNull
    public final String getPackage_name() {
        return this.package_name;
    }

    public final boolean getWork_profile_enabled() {
        return this.work_profile_enabled;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.emulator_status) + w.b(w.c(w.c(w.c(w.c(unknownFields().hashCode() * 37, 37, this.app_files_dir_path_invalid), 37, this.work_profile_enabled), 37, this.device_model_vmos), 37, this.developer_mode_enabled), 37, this.package_name);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        k.y("app_files_dir_path_invalid=", arrayList, this.app_files_dir_path_invalid);
        k.y("work_profile_enabled=", arrayList, this.work_profile_enabled);
        k.y("device_model_vmos=", arrayList, this.device_model_vmos);
        k.y("developer_mode_enabled=", arrayList, this.developer_mode_enabled);
        com.google.android.gms.internal.ads.a.v("package_name=", Internal.sanitize(this.package_name), arrayList);
        k.y("emulator_status=", arrayList, this.emulator_status);
        return CollectionsKt.b0(arrayList, ", ", "CloningSignals{", "}", null, 56);
    }

    public CloningSignals() {
        this(false, false, false, false, null, false, null, 127, null);
    }

    public CloningSignals(boolean z, boolean z2, boolean z3, boolean z4, @NotNull String str, boolean z5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.app_files_dir_path_invalid = z;
        this.work_profile_enabled = z2;
        this.device_model_vmos = z3;
        this.developer_mode_enabled = z4;
        this.package_name = str;
        this.emulator_status = z5;
    }
}
