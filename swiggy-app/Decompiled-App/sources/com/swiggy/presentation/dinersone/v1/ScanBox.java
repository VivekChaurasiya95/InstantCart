package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/ScanBox;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "camera_access", "camera_access_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/presentation/dinersone/v1/AccessInfo;Lcom/swiggy/presentation/dinersone/v1/AccessInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "getCamera_access", "()Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "getCamera_access_v2", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScanBox extends Message {

    @NotNull
    public static final ProtoAdapter<ScanBox> ADAPTER = new b3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScanBox.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.ScanBox", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.AccessInfo#ADAPTER", jsonName = "cameraAccess", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AccessInfo camera_access;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.AccessInfo#ADAPTER", jsonName = "cameraAccessV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final AccessInfo camera_access_v2;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ContainerStyle container_style;

    public /* synthetic */ ScanBox(ContainerStyle containerStyle, AccessInfo accessInfo, AccessInfo accessInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : containerStyle, (i2 & 2) != 0 ? null : accessInfo, (i2 & 4) != 0 ? null : accessInfo2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScanBox)) {
            return false;
        }
        ScanBox scanBox = (ScanBox) obj;
        return Intrinsics.e(unknownFields(), scanBox.unknownFields()) && Intrinsics.e(this.container_style, scanBox.container_style) && Intrinsics.e(this.camera_access, scanBox.camera_access) && Intrinsics.e(this.camera_access_v2, scanBox.camera_access_v2);
    }

    public final AccessInfo getCamera_access() {
        return this.camera_access;
    }

    public final AccessInfo getCamera_access_v2() {
        return this.camera_access_v2;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode2 = (iHashCode + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        AccessInfo accessInfo = this.camera_access;
        int iHashCode3 = (iHashCode2 + (accessInfo != null ? accessInfo.hashCode() : 0)) * 37;
        AccessInfo accessInfo2 = this.camera_access_v2;
        int iHashCode4 = iHashCode3 + (accessInfo2 != null ? accessInfo2.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        AccessInfo accessInfo = this.camera_access;
        if (accessInfo != null) {
            arrayList.add("camera_access=" + accessInfo);
        }
        AccessInfo accessInfo2 = this.camera_access_v2;
        if (accessInfo2 != null) {
            arrayList.add("camera_access_v2=" + accessInfo2);
        }
        return CollectionsKt.b0(arrayList, ", ", "ScanBox{", "}", null, 56);
    }

    public ScanBox() {
        this(null, null, null, null, 15, null);
    }

    public ScanBox(ContainerStyle containerStyle, AccessInfo accessInfo, AccessInfo accessInfo2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.container_style = containerStyle;
        this.camera_access = accessInfo;
        this.camera_access_v2 = accessInfo2;
    }
}
