package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DynamicValue;", "Lcom/squareup/wire/Message;", "", "", "value_", "Lcom/swiggy/gandalf/widgets/v2/TimerInfo;", "timer_info", "Lcom/swiggy/gandalf/widgets/v2/ProgressBar;", "progress_bar", "Lcom/swiggy/gandalf/widgets/v2/ImageInfo;", "image_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TimerInfo;Lcom/swiggy/gandalf/widgets/v2/ProgressBar;Lcom/swiggy/gandalf/widgets/v2/ImageInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getValue_", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TimerInfo;", "getTimer_info", "()Lcom/swiggy/gandalf/widgets/v2/TimerInfo;", "Lcom/swiggy/gandalf/widgets/v2/ProgressBar;", "getProgress_bar", "()Lcom/swiggy/gandalf/widgets/v2/ProgressBar;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfo;", "getImage_info", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicValue extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicValue> ADAPTER = new b6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicValue.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.DynamicValue", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_data.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfo#ADAPTER", jsonName = "imageInfo", oneofName = "dynamic_value", schemaIndex = 3, tag = 4)
    private final ImageInfo image_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ProgressBar#ADAPTER", jsonName = "progressBar", oneofName = "dynamic_value", schemaIndex = 2, tag = 3)
    private final ProgressBar progress_bar;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TimerInfo#ADAPTER", jsonName = "timerInfo", oneofName = "dynamic_value", schemaIndex = 1, tag = 2)
    private final TimerInfo timer_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", oneofName = "dynamic_value", schemaIndex = 0, tag = 1)
    private final String value_;

    public /* synthetic */ DynamicValue(String str, TimerInfo timerInfo, ProgressBar progressBar, ImageInfo imageInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : timerInfo, (i2 & 4) != 0 ? null : progressBar, (i2 & 8) != 0 ? null : imageInfo, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicValue a(DynamicValue dynamicValue, TimerInfo timerInfo, ProgressBar progressBar, ImageInfo imageInfo, ByteString byteString) {
        String str = dynamicValue.value_;
        dynamicValue.getClass();
        return new DynamicValue(str, timerInfo, progressBar, imageInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicValue)) {
            return false;
        }
        DynamicValue dynamicValue = (DynamicValue) obj;
        return Intrinsics.e(unknownFields(), dynamicValue.unknownFields()) && Intrinsics.e(this.value_, dynamicValue.value_) && Intrinsics.e(this.timer_info, dynamicValue.timer_info) && Intrinsics.e(this.progress_bar, dynamicValue.progress_bar) && Intrinsics.e(this.image_info, dynamicValue.image_info);
    }

    public final ImageInfo getImage_info() {
        return this.image_info;
    }

    public final ProgressBar getProgress_bar() {
        return this.progress_bar;
    }

    public final TimerInfo getTimer_info() {
        return this.timer_info;
    }

    public final String getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.value_;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        TimerInfo timerInfo = this.timer_info;
        int iHashCode3 = (iHashCode2 + (timerInfo != null ? timerInfo.hashCode() : 0)) * 37;
        ProgressBar progressBar = this.progress_bar;
        int iHashCode4 = (iHashCode3 + (progressBar != null ? progressBar.hashCode() : 0)) * 37;
        ImageInfo imageInfo = this.image_info;
        int iHashCode5 = iHashCode4 + (imageInfo != null ? imageInfo.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        String str = this.value_;
        if (str != null) {
            com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(str), arrayList);
        }
        TimerInfo timerInfo = this.timer_info;
        if (timerInfo != null) {
            arrayList.add("timer_info=" + timerInfo);
        }
        ProgressBar progressBar = this.progress_bar;
        if (progressBar != null) {
            arrayList.add("progress_bar=" + progressBar);
        }
        ImageInfo imageInfo = this.image_info;
        if (imageInfo != null) {
            arrayList.add("image_info=" + imageInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicValue{", "}", null, 56);
    }

    public DynamicValue() {
        this(null, null, null, null, null, 31, null);
    }

    public DynamicValue(String str, TimerInfo timerInfo, ProgressBar progressBar, ImageInfo imageInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.value_ = str;
        this.timer_info = timerInfo;
        this.progress_bar = progressBar;
        this.image_info = imageInfo;
        if (Internal.countNonNull(str, timerInfo, progressBar, imageInfo, new Object[0]) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of value_, timer_info, progress_bar, image_info may be non-null");
        throw null;
    }
}
