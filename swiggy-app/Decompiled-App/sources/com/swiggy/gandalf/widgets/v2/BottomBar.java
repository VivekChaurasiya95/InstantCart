package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0007!\"#$%&'BK\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006("}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options;", "options", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "variant", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "orientation", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "getVariant", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "getOrientation", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "BottomBarVariant", "LayoutOrientation", "Options", "ThemeConfig", "IconOpacity", "StrokeDetails", "Overlay", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BottomBar extends Message {

    @NotNull
    public static final ProtoAdapter<BottomBar> ADAPTER = new m1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BottomBar.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomBar", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bottom_bar.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$Options#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Options> options;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$LayoutOrientation#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final LayoutOrientation orientation;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$BottomBarVariant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final BottomBarVariant variant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String widget_id;

    public BottomBar(List list, BottomBarVariant bottomBarVariant, LayoutOrientation layoutOrientation, String str, ContainerStyle containerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? BottomBarVariant.BOTTOM_BAR_VARIANT_INVALID.INSTANCE : bottomBarVariant, (i2 & 4) != 0 ? LayoutOrientation.LAYOUT_ORIENTATION_INVALID.INSTANCE : layoutOrientation, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static BottomBar a(BottomBar bottomBar, List list, ContainerStyle containerStyle, ByteString byteString) {
        BottomBarVariant bottomBarVariant = bottomBar.variant;
        LayoutOrientation layoutOrientation = bottomBar.orientation;
        String str = bottomBar.widget_id;
        bottomBar.getClass();
        return new BottomBar(list, bottomBarVariant, layoutOrientation, str, containerStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BottomBar)) {
            return false;
        }
        BottomBar bottomBar = (BottomBar) obj;
        return Intrinsics.e(unknownFields(), bottomBar.unknownFields()) && Intrinsics.e(this.options, bottomBar.options) && Intrinsics.e(this.variant, bottomBar.variant) && Intrinsics.e(this.orientation, bottomBar.orientation) && Intrinsics.e(this.widget_id, bottomBar.widget_id) && Intrinsics.e(this.container_style, bottomBar.container_style);
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final List<Options> getOptions() {
        return this.options;
    }

    @NotNull
    public final LayoutOrientation getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final BottomBarVariant getVariant() {
        return this.variant;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b((this.orientation.hashCode() + ((this.variant.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.options)) * 37)) * 37, 37, this.widget_id);
        ContainerStyle containerStyle = this.container_style;
        int iHashCode = iB + (containerStyle != null ? containerStyle.hashCode() : 0);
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
        if (!this.options.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("options=", arrayList, this.options);
        }
        arrayList.add("variant=" + this.variant);
        arrayList.add("orientation=" + this.orientation);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BottomBar{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\bM\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0085\u0001B³\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u001f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e\u0012\b\b\u0002\u0010,\u001a\u00020\u0005\u0012\b\b\u0002\u0010-\u001a\u00020\u0005\u0012\b\b\u0002\u0010.\u001a\u00020\u0005\u0012\b\b\u0002\u0010/\u001a\u00020\u0005\u0012\b\b\u0002\u00100\u001a\u00020\u0005\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000507\u0012\b\b\u0002\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bC\u0010BR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010@\u001a\u0004\bD\u0010BR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010@\u001a\u0004\bE\u0010BR \u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010@\u0012\u0004\bG\u0010H\u001a\u0004\bF\u0010BR \u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010@\u0012\u0004\bJ\u0010H\u001a\u0004\bI\u0010BR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010@\u001a\u0004\bQ\u0010BR\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010@\u001a\u0004\bR\u0010BR\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010@\u001a\u0004\bS\u0010BR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010T\u001a\u0004\bU\u0010VR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010@\u001a\u0004\bZ\u0010BR\u001a\u0010\u001a\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010@\u001a\u0004\b[\u0010BR\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010\u001d\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010@\u001a\u0004\b_\u0010BR\u001a\u0010\u001e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010@\u001a\u0004\b`\u0010BR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010a\u001a\u0004\bb\u0010cR\u001a\u0010!\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010a\u001a\u0004\bd\u0010cR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010e\u001a\u0004\bf\u0010gR\u001c\u0010$\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010e\u001a\u0004\bh\u0010gR\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010i\u001a\u0004\bj\u0010kR\u001c\u0010'\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010i\u001a\u0004\bl\u0010kR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010,\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010@\u001a\u0004\bp\u0010BR\u001a\u0010-\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010@\u001a\u0004\bq\u0010BR\u001a\u0010.\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010@\u001a\u0004\br\u0010BR\u001a\u0010/\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010@\u001a\u0004\bs\u0010BR\u001a\u00100\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010@\u001a\u0004\bt\u0010BR\u001c\u00102\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010u\u001a\u0004\bv\u0010wR\u001c\u00104\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010x\u001a\u0004\by\u0010zR\u001c\u00106\u001a\u0004\u0018\u0001058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010{\u001a\u0004\b|\u0010}R!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000f\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\"\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0004\b+\u0010~\u001a\u0006\b\u0081\u0001\u0010\u0080\u0001R)\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005078\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b8\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "type", "", EntityTileTextContainer.TITLE, "subtitle", "selected_text_color", "unselected_text_color", "selected_image_id", "unselected_image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "selected_background_color", "unselected_background_color", "selected_image_tint", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "selected_asset_id", "unselected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "asset_media_type", "selected_placeholder_image_id", "unselected_placeholder_image_id", "", "default_bl_option", "pre_selected_option", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "selected_lotte_style", "unselected_lotte_style", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "dark_theme", "light_theme", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info_v2", "selected_text_style", "unselected_text_style", "bl_identifier", "id", "transition_asset_id", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "bottom_bar_theme", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay;", "overlay", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "tooltip_v2", "", "bl_configs", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Ljava/lang/String;Ljava/lang/String;ZZLcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay;Lcom/swiggy/gandalf/widgets/v2/TooltipV2;Ljava/util/Map;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getSelected_text_color", "getUnselected_text_color", "getSelected_image_id", "getSelected_image_id$annotations", "()V", "getUnselected_image_id", "getUnselected_image_id$annotations", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "getSelected_background_color", "getUnselected_background_color", "getSelected_image_tint", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getSelected_asset_id", "getUnselected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getAsset_media_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getSelected_placeholder_image_id", "getUnselected_placeholder_image_id", "Z", "getDefault_bl_option", "()Z", "getPre_selected_option", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getSelected_lotte_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getUnselected_lotte_style", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "getDark_theme", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "getLight_theme", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getSelected_text_style", "getUnselected_text_style", "getBl_identifier", "getId", "getTransition_asset_id", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "getBottom_bar_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay;", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "getTooltip_v2", "()Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getDynamic_info_v2", "Ljava/util/Map;", "getBl_configs", "()Ljava/util/Map;", "Type", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Options extends Message {

        @NotNull
        public static final ProtoAdapter<Options> ADAPTER = new p1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Options.class), Syntax.PROTO_3);
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 15)
        private final ImageInfoLayoutCard.Accessibility accessibility;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 16)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "assetMediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = Argon2Parameters.ARGON2_VERSION_13)
        @NotNull
        private final CreativeType asset_media_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "blConfigs", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 36, tag = 38)
        @NotNull
        private final Map<String, String> bl_configs;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "blIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 32)
        @NotNull
        private final String bl_identifier;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo#ADAPTER", jsonName = "bottomBarTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
        private final Layout.Theme.ThemeInfo bottom_bar_theme;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 9)
        private final Cta cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$ThemeConfig#ADAPTER", jsonName = "darkTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 26)
        private final ThemeConfig dark_theme;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "defaultBlOption", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 22)
        private final boolean default_bl_option;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 29)
        @NotNull
        private final List<DynamicInfoV2> dynamic_info_v2;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 33)
        @NotNull
        private final String id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = 28)
        private final ImageInfoLayoutCard.ItemStyle item_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$Options#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 10)
        @NotNull
        private final List<Options> items;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 11)
        private final Layout layout;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$ThemeConfig#ADAPTER", jsonName = "lightTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
        private final ThemeConfig light_theme;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$Overlay#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = 36)
        private final Overlay overlay;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "preSelectedOption", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 23)
        private final boolean pre_selected_option;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 17)
        @NotNull
        private final String selected_asset_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 12)
        @NotNull
        private final String selected_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String selected_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedImageTint", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 14)
        @NotNull
        private final String selected_image_tint;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "selectedLotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 24)
        private final LotteInfoLayoutCard.LotteStyle selected_lotte_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedPlaceholderImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = 20)
        @NotNull
        private final String selected_placeholder_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String selected_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTextStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 30)
        @NotNull
        private final String selected_text_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipV2#ADAPTER", jsonName = "tooltipV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 37)
        private final TooltipV2 tooltip_v2;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "transitionAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 34)
        @NotNull
        private final String transition_asset_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$Options$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final Type type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 18)
        @NotNull
        private final String unselected_asset_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 13)
        @NotNull
        private final String unselected_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String unselected_image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "unselectedLotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 25)
        private final LotteInfoLayoutCard.LotteStyle unselected_lotte_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedPlaceholderImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 21)
        @NotNull
        private final String unselected_placeholder_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String unselected_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTextStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 31)
        @NotNull
        private final String unselected_text_style;

        public Options(Type type, String str, String str2, String str3, String str4, String str5, String str6, Cta cta, List list, Layout layout, String str7, String str8, String str9, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, String str10, String str11, CreativeType creativeType, String str12, String str13, boolean z, boolean z2, LotteInfoLayoutCard.LotteStyle lotteStyle, LotteInfoLayoutCard.LotteStyle lotteStyle2, ThemeConfig themeConfig, ThemeConfig themeConfig2, ImageInfoLayoutCard.ItemStyle itemStyle, List list2, String str14, String str15, String str16, String str17, String str18, Layout.Theme.ThemeInfo themeInfo, Overlay overlay, TooltipV2 tooltipV2, Map map, ByteString byteString, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? EmptyList.f87280a : list, (i2 & 512) != 0 ? null : layout, (i2 & 1024) != 0 ? "" : str7, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str8, (i2 & 4096) != 0 ? "" : str9, (i2 & 8192) != 0 ? null : accessibility, (i2 & 16384) != 0 ? null : analytics, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str10, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str11, (i2 & 131072) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 262144) != 0 ? "" : str12, (i2 & 524288) != 0 ? "" : str13, (i2 & 1048576) != 0 ? false : z, (i2 & 2097152) == 0 ? z2 : false, (i2 & 4194304) != 0 ? null : lotteStyle, (i2 & 8388608) != 0 ? null : lotteStyle2, (i2 & 16777216) != 0 ? null : themeConfig, (i2 & 33554432) != 0 ? null : themeConfig2, (i2 & 67108864) != 0 ? null : itemStyle, (i2 & 134217728) != 0 ? EmptyList.f87280a : list2, (i2 & 268435456) != 0 ? "" : str14, (i2 & 536870912) != 0 ? "" : str15, (i2 & 1073741824) != 0 ? "" : str16, (i2 & Integer.MIN_VALUE) != 0 ? "" : str17, (i3 & 1) == 0 ? str18 : "", (i3 & 2) != 0 ? null : themeInfo, (i3 & 4) != 0 ? null : overlay, (i3 & 8) != 0 ? null : tooltipV2, (i3 & 16) != 0 ? kotlin.collections.p0.c() : map, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Options a(Options options, Cta cta, List list, Layout layout, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, LotteInfoLayoutCard.LotteStyle lotteStyle, LotteInfoLayoutCard.LotteStyle lotteStyle2, ThemeConfig themeConfig, ThemeConfig themeConfig2, ImageInfoLayoutCard.ItemStyle itemStyle, List list2, Layout.Theme.ThemeInfo themeInfo, Overlay overlay, TooltipV2 tooltipV2, ByteString byteString) {
            Type type = options.type;
            String str = options.title;
            String str2 = options.subtitle;
            String str3 = options.selected_text_color;
            String str4 = options.unselected_text_color;
            String str5 = options.selected_image_id;
            String str6 = options.unselected_image_id;
            String str7 = options.selected_background_color;
            String str8 = options.unselected_background_color;
            String str9 = options.selected_image_tint;
            String str10 = options.selected_asset_id;
            String str11 = options.unselected_asset_id;
            CreativeType creativeType = options.asset_media_type;
            String str12 = options.selected_placeholder_image_id;
            String str13 = options.unselected_placeholder_image_id;
            boolean z = options.default_bl_option;
            boolean z2 = options.pre_selected_option;
            String str14 = options.selected_text_style;
            String str15 = options.unselected_text_style;
            String str16 = options.bl_identifier;
            String str17 = options.id;
            String str18 = options.transition_asset_id;
            Map<String, String> map = options.bl_configs;
            options.getClass();
            return new Options(type, str, str2, str3, str4, str5, str6, cta, list, layout, str7, str8, str9, accessibility, analytics, str10, str11, creativeType, str12, str13, z, z2, lotteStyle, lotteStyle2, themeConfig, themeConfig2, itemStyle, list2, str14, str15, str16, str17, str18, themeInfo, overlay, tooltipV2, map, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getSelected_image_id$annotations() {
        }

        @kotlin.d
        public static /* synthetic */ void getUnselected_image_id$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Options)) {
                return false;
            }
            Options options = (Options) obj;
            return Intrinsics.e(unknownFields(), options.unknownFields()) && Intrinsics.e(this.type, options.type) && Intrinsics.e(this.title, options.title) && Intrinsics.e(this.subtitle, options.subtitle) && Intrinsics.e(this.selected_text_color, options.selected_text_color) && Intrinsics.e(this.unselected_text_color, options.unselected_text_color) && Intrinsics.e(this.selected_image_id, options.selected_image_id) && Intrinsics.e(this.unselected_image_id, options.unselected_image_id) && Intrinsics.e(this.cta, options.cta) && Intrinsics.e(this.items, options.items) && Intrinsics.e(this.layout, options.layout) && Intrinsics.e(this.selected_background_color, options.selected_background_color) && Intrinsics.e(this.unselected_background_color, options.unselected_background_color) && Intrinsics.e(this.selected_image_tint, options.selected_image_tint) && Intrinsics.e(this.accessibility, options.accessibility) && Intrinsics.e(this.analytics, options.analytics) && Intrinsics.e(this.selected_asset_id, options.selected_asset_id) && Intrinsics.e(this.unselected_asset_id, options.unselected_asset_id) && Intrinsics.e(this.asset_media_type, options.asset_media_type) && Intrinsics.e(this.selected_placeholder_image_id, options.selected_placeholder_image_id) && Intrinsics.e(this.unselected_placeholder_image_id, options.unselected_placeholder_image_id) && this.default_bl_option == options.default_bl_option && this.pre_selected_option == options.pre_selected_option && Intrinsics.e(this.selected_lotte_style, options.selected_lotte_style) && Intrinsics.e(this.unselected_lotte_style, options.unselected_lotte_style) && Intrinsics.e(this.dark_theme, options.dark_theme) && Intrinsics.e(this.light_theme, options.light_theme) && Intrinsics.e(this.item_style, options.item_style) && Intrinsics.e(this.dynamic_info_v2, options.dynamic_info_v2) && Intrinsics.e(this.selected_text_style, options.selected_text_style) && Intrinsics.e(this.unselected_text_style, options.unselected_text_style) && Intrinsics.e(this.bl_identifier, options.bl_identifier) && Intrinsics.e(this.id, options.id) && Intrinsics.e(this.transition_asset_id, options.transition_asset_id) && Intrinsics.e(this.bottom_bar_theme, options.bottom_bar_theme) && Intrinsics.e(this.overlay, options.overlay) && Intrinsics.e(this.tooltip_v2, options.tooltip_v2) && Intrinsics.e(this.bl_configs, options.bl_configs);
        }

        public final ImageInfoLayoutCard.Accessibility getAccessibility() {
            return this.accessibility;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final CreativeType getAsset_media_type() {
            return this.asset_media_type;
        }

        @NotNull
        public final Map<String, String> getBl_configs() {
            return this.bl_configs;
        }

        @NotNull
        public final String getBl_identifier() {
            return this.bl_identifier;
        }

        public final Layout.Theme.ThemeInfo getBottom_bar_theme() {
            return this.bottom_bar_theme;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final ThemeConfig getDark_theme() {
            return this.dark_theme;
        }

        public final boolean getDefault_bl_option() {
            return this.default_bl_option;
        }

        @NotNull
        public final List<DynamicInfoV2> getDynamic_info_v2() {
            return this.dynamic_info_v2;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final ImageInfoLayoutCard.ItemStyle getItem_style() {
            return this.item_style;
        }

        @NotNull
        public final List<Options> getItems() {
            return this.items;
        }

        public final Layout getLayout() {
            return this.layout;
        }

        public final ThemeConfig getLight_theme() {
            return this.light_theme;
        }

        public final Overlay getOverlay() {
            return this.overlay;
        }

        public final boolean getPre_selected_option() {
            return this.pre_selected_option;
        }

        @NotNull
        public final String getSelected_asset_id() {
            return this.selected_asset_id;
        }

        @NotNull
        public final String getSelected_background_color() {
            return this.selected_background_color;
        }

        @NotNull
        public final String getSelected_image_id() {
            return this.selected_image_id;
        }

        @NotNull
        public final String getSelected_image_tint() {
            return this.selected_image_tint;
        }

        public final LotteInfoLayoutCard.LotteStyle getSelected_lotte_style() {
            return this.selected_lotte_style;
        }

        @NotNull
        public final String getSelected_placeholder_image_id() {
            return this.selected_placeholder_image_id;
        }

        @NotNull
        public final String getSelected_text_color() {
            return this.selected_text_color;
        }

        @NotNull
        public final String getSelected_text_style() {
            return this.selected_text_style;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final TooltipV2 getTooltip_v2() {
            return this.tooltip_v2;
        }

        @NotNull
        public final String getTransition_asset_id() {
            return this.transition_asset_id;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @NotNull
        public final String getUnselected_asset_id() {
            return this.unselected_asset_id;
        }

        @NotNull
        public final String getUnselected_background_color() {
            return this.unselected_background_color;
        }

        @NotNull
        public final String getUnselected_image_id() {
            return this.unselected_image_id;
        }

        public final LotteInfoLayoutCard.LotteStyle getUnselected_lotte_style() {
            return this.unselected_lotte_style;
        }

        @NotNull
        public final String getUnselected_placeholder_image_id() {
            return this.unselected_placeholder_image_id;
        }

        @NotNull
        public final String getUnselected_text_color() {
            return this.unselected_text_color;
        }

        @NotNull
        public final String getUnselected_text_style() {
            return this.unselected_text_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.title), 37, this.subtitle), 37, this.selected_text_color), 37, this.unselected_text_color), 37, this.selected_image_id), 37, this.unselected_image_id);
            Cta cta = this.cta;
            int iD = androidx.camera.camera2.internal.l.d((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.items);
            Layout layout = this.layout;
            int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iD + (layout != null ? layout.hashCode() : 0)) * 37, 37, this.selected_background_color), 37, this.unselected_background_color), 37, this.selected_image_tint);
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            int iHashCode = (iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b((this.asset_media_type.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.selected_asset_id), 37, this.unselected_asset_id)) * 37, 37, this.selected_placeholder_image_id), 37, this.unselected_placeholder_image_id), 37, this.default_bl_option), 37, this.pre_selected_option);
            LotteInfoLayoutCard.LotteStyle lotteStyle = this.selected_lotte_style;
            int iHashCode2 = (iC + (lotteStyle != null ? lotteStyle.hashCode() : 0)) * 37;
            LotteInfoLayoutCard.LotteStyle lotteStyle2 = this.unselected_lotte_style;
            int iHashCode3 = (iHashCode2 + (lotteStyle2 != null ? lotteStyle2.hashCode() : 0)) * 37;
            ThemeConfig themeConfig = this.dark_theme;
            int iHashCode4 = (iHashCode3 + (themeConfig != null ? themeConfig.hashCode() : 0)) * 37;
            ThemeConfig themeConfig2 = this.light_theme;
            int iHashCode5 = (iHashCode4 + (themeConfig2 != null ? themeConfig2.hashCode() : 0)) * 37;
            ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
            int iB3 = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode5 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.dynamic_info_v2), 37, this.selected_text_style), 37, this.unselected_text_style), 37, this.bl_identifier), 37, this.id), 37, this.transition_asset_id);
            Layout.Theme.ThemeInfo themeInfo = this.bottom_bar_theme;
            int iHashCode6 = (iB3 + (themeInfo != null ? themeInfo.hashCode() : 0)) * 37;
            Overlay overlay = this.overlay;
            int iHashCode7 = (iHashCode6 + (overlay != null ? overlay.hashCode() : 0)) * 37;
            TooltipV2 tooltipV2 = this.tooltip_v2;
            int iHashCode8 = this.bl_configs.hashCode() + ((iHashCode7 + (tooltipV2 != null ? tooltipV2.hashCode() : 0)) * 37);
            this.hashCode = iHashCode8;
            return iHashCode8;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_text_color=", Internal.sanitize(this.selected_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_text_color=", Internal.sanitize(this.unselected_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_image_id=", Internal.sanitize(this.selected_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_image_id=", Internal.sanitize(this.unselected_image_id), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            if (!this.items.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
            }
            Layout layout = this.layout;
            if (layout != null) {
                arrayList.add("layout=" + layout);
            }
            com.google.android.gms.internal.ads.a.v("selected_background_color=", Internal.sanitize(this.selected_background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_background_color=", Internal.sanitize(this.unselected_background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_image_tint=", Internal.sanitize(this.selected_image_tint), arrayList);
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                h.y("accessibility=", accessibility, arrayList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("selected_asset_id=", Internal.sanitize(this.selected_asset_id), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_asset_id=", Internal.sanitize(this.unselected_asset_id), arrayList);
            arrayList.add("asset_media_type=" + this.asset_media_type);
            com.google.android.gms.internal.ads.a.v("selected_placeholder_image_id=", Internal.sanitize(this.selected_placeholder_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_placeholder_image_id=", Internal.sanitize(this.unselected_placeholder_image_id), arrayList);
            com.appsflyer.internal.k.y("default_bl_option=", arrayList, this.default_bl_option);
            com.appsflyer.internal.k.y("pre_selected_option=", arrayList, this.pre_selected_option);
            LotteInfoLayoutCard.LotteStyle lotteStyle = this.selected_lotte_style;
            if (lotteStyle != null) {
                arrayList.add("selected_lotte_style=" + lotteStyle);
            }
            LotteInfoLayoutCard.LotteStyle lotteStyle2 = this.unselected_lotte_style;
            if (lotteStyle2 != null) {
                arrayList.add("unselected_lotte_style=" + lotteStyle2);
            }
            ThemeConfig themeConfig = this.dark_theme;
            if (themeConfig != null) {
                arrayList.add("dark_theme=" + themeConfig);
            }
            ThemeConfig themeConfig2 = this.light_theme;
            if (themeConfig2 != null) {
                arrayList.add("light_theme=" + themeConfig2);
            }
            ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
            }
            if (!this.dynamic_info_v2.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
            }
            com.google.android.gms.internal.ads.a.v("selected_text_style=", Internal.sanitize(this.selected_text_style), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_text_style=", Internal.sanitize(this.unselected_text_style), arrayList);
            com.google.android.gms.internal.ads.a.v("bl_identifier=", Internal.sanitize(this.bl_identifier), arrayList);
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("transition_asset_id=", Internal.sanitize(this.transition_asset_id), arrayList);
            Layout.Theme.ThemeInfo themeInfo = this.bottom_bar_theme;
            if (themeInfo != null) {
                arrayList.add("bottom_bar_theme=" + themeInfo);
            }
            Overlay overlay = this.overlay;
            if (overlay != null) {
                arrayList.add("overlay=" + overlay);
            }
            TooltipV2 tooltipV2 = this.tooltip_v2;
            if (tooltipV2 != null) {
                arrayList.add("tooltip_v2=" + tooltipV2);
            }
            if (!this.bl_configs.isEmpty()) {
                com.swiggy.assure.v1.x0.A("bl_configs=", this.bl_configs, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Options{", "}", null, 56);
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_INLINE", "TYPE_EXPANDABLE", "TYPE_EXPANDABLE_HORIZONTAL", "TYPE_EXPANDABLE_VERTICAL", "TYPE_FULL_IMAGE", "TYPE_FLICKER", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_EXPANDABLE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_EXPANDABLE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_EXPANDABLE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_FLICKER;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_FULL_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_INLINE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class Type implements WireEnum {

            @NotNull
            public static final ProtoAdapter<Type> ADAPTER = new q1(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26689a;

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static Type a(int i2) {
                    switch (i2) {
                        case 0:
                            return TYPE_INVALID.INSTANCE;
                        case 1:
                            return TYPE_INLINE.INSTANCE;
                        case 2:
                            return TYPE_EXPANDABLE.INSTANCE;
                        case 3:
                            return TYPE_EXPANDABLE_HORIZONTAL.INSTANCE;
                        case 4:
                            return TYPE_EXPANDABLE_VERTICAL.INSTANCE;
                        case 5:
                            return TYPE_FULL_IMAGE.INSTANCE;
                        case 6:
                            return TYPE_FLICKER.INSTANCE;
                        default:
                            return new Unrecognized(i2);
                    }
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_EXPANDABLE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            @kotlin.d
            public static final /* data */ class TYPE_EXPANDABLE extends Type {

                @NotNull
                public static final TYPE_EXPANDABLE INSTANCE = new TYPE_EXPANDABLE();

                private TYPE_EXPANDABLE() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_EXPANDABLE);
                }

                public final int hashCode() {
                    return 1874307646;
                }

                public final String toString() {
                    return "TYPE_EXPANDABLE";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_EXPANDABLE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_EXPANDABLE_HORIZONTAL extends Type {

                @NotNull
                public static final TYPE_EXPANDABLE_HORIZONTAL INSTANCE = new TYPE_EXPANDABLE_HORIZONTAL();

                private TYPE_EXPANDABLE_HORIZONTAL() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_EXPANDABLE_HORIZONTAL);
                }

                public final int hashCode() {
                    return -314707771;
                }

                public final String toString() {
                    return "TYPE_EXPANDABLE_HORIZONTAL";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_EXPANDABLE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_EXPANDABLE_VERTICAL extends Type {

                @NotNull
                public static final TYPE_EXPANDABLE_VERTICAL INSTANCE = new TYPE_EXPANDABLE_VERTICAL();

                private TYPE_EXPANDABLE_VERTICAL() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_EXPANDABLE_VERTICAL);
                }

                public final int hashCode() {
                    return -86473641;
                }

                public final String toString() {
                    return "TYPE_EXPANDABLE_VERTICAL";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_FLICKER;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_FLICKER extends Type {

                @NotNull
                public static final TYPE_FLICKER INSTANCE = new TYPE_FLICKER();

                private TYPE_FLICKER() {
                    super(6, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_FLICKER);
                }

                public final int hashCode() {
                    return 1847392974;
                }

                public final String toString() {
                    return "TYPE_FLICKER";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_FULL_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_FULL_IMAGE extends Type {

                @NotNull
                public static final TYPE_FULL_IMAGE INSTANCE = new TYPE_FULL_IMAGE();

                private TYPE_FULL_IMAGE() {
                    super(5, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_FULL_IMAGE);
                }

                public final int hashCode() {
                    return 1793191637;
                }

                public final String toString() {
                    return "TYPE_FULL_IMAGE";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_INLINE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_INLINE extends Type {

                @NotNull
                public static final TYPE_INLINE INSTANCE = new TYPE_INLINE();

                private TYPE_INLINE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_INLINE);
                }

                public final int hashCode() {
                    return 1117254371;
                }

                public final String toString() {
                    return "TYPE_INLINE";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TYPE_INVALID extends Type {

                @NotNull
                public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

                private TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TYPE_INVALID);
                }

                public final int hashCode() {
                    return 284142285;
                }

                public final String toString() {
                    return "TYPE_INVALID";
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Options$Type;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends Type {
                public final int b;

                public Unrecognized(int i2) {
                    super(i2, null);
                    this.b = i2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
                }

                @Override // com.swiggy.gandalf.widgets.v2.BottomBar.Options.Type, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27050a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private Type(int i2) {
                this.f26689a = i2;
            }

            @NotNull
            public static final Type fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF27050a() {
                return this.f26689a;
            }

            public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public Options() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
        }

        public Options(@NotNull Type type, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, Cta cta, @NotNull List<Options> list, Layout layout, @NotNull String str7, @NotNull String str8, @NotNull String str9, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, @NotNull String str10, @NotNull String str11, @NotNull CreativeType creativeType, @NotNull String str12, @NotNull String str13, boolean z, boolean z2, LotteInfoLayoutCard.LotteStyle lotteStyle, LotteInfoLayoutCard.LotteStyle lotteStyle2, ThemeConfig themeConfig, ThemeConfig themeConfig2, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull List<DynamicInfoV2> list2, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, Layout.Theme.ThemeInfo themeInfo, Overlay overlay, TooltipV2 tooltipV2, @NotNull Map<String, String> map, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = type;
            this.title = str;
            this.subtitle = str2;
            this.selected_text_color = str3;
            this.unselected_text_color = str4;
            this.selected_image_id = str5;
            this.unselected_image_id = str6;
            this.cta = cta;
            this.layout = layout;
            this.selected_background_color = str7;
            this.unselected_background_color = str8;
            this.selected_image_tint = str9;
            this.accessibility = accessibility;
            this.analytics = analytics;
            this.selected_asset_id = str10;
            this.unselected_asset_id = str11;
            this.asset_media_type = creativeType;
            this.selected_placeholder_image_id = str12;
            this.unselected_placeholder_image_id = str13;
            this.default_bl_option = z;
            this.pre_selected_option = z2;
            this.selected_lotte_style = lotteStyle;
            this.unselected_lotte_style = lotteStyle2;
            this.dark_theme = themeConfig;
            this.light_theme = themeConfig2;
            this.item_style = itemStyle;
            this.selected_text_style = str14;
            this.unselected_text_style = str15;
            this.bl_identifier = str16;
            this.id = str17;
            this.transition_asset_id = str18;
            this.bottom_bar_theme = themeInfo;
            this.overlay = overlay;
            this.tooltip_v2 = tooltipV2;
            this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
            this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list2);
            this.bl_configs = Internal.immutableCopyOf("bl_configs", map);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "overlay_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "", "background_color", "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "getOverlay_type", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "getText_color", "OverlayType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Overlay extends Message {

        @NotNull
        public static final ProtoAdapter<Overlay> ADAPTER = new r1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Overlay.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomBar.Overlay", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bottom_bar.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$Overlay$OverlayType#ADAPTER", jsonName = "overlayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final OverlayType overlay_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final ImageInfoLayoutCard.ItemStyle style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_color;

        public /* synthetic */ Overlay(OverlayType overlayType, ImageInfoLayoutCard.ItemStyle itemStyle, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? OverlayType.OVERLAY_TYPE_INVALID.INSTANCE : overlayType, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Overlay a(Overlay overlay, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
            OverlayType overlayType = overlay.overlay_type;
            String str = overlay.background_color;
            String str2 = overlay.text_color;
            overlay.getClass();
            return new Overlay(overlayType, itemStyle, str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Overlay)) {
                return false;
            }
            Overlay overlay = (Overlay) obj;
            return Intrinsics.e(unknownFields(), overlay.unknownFields()) && Intrinsics.e(this.overlay_type, overlay.overlay_type) && Intrinsics.e(this.style, overlay.style) && Intrinsics.e(this.background_color, overlay.background_color) && Intrinsics.e(this.text_color, overlay.text_color);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final OverlayType getOverlay_type() {
            return this.overlay_type;
        }

        public final ImageInfoLayoutCard.ItemStyle getStyle() {
            return this.style;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.overlay_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
            ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
            int iHashCode2 = this.text_color.hashCode() + defpackage.w.b((iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.background_color);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("overlay_type=" + this.overlay_type);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Overlay{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OVERLAY_TYPE_INVALID", "OVERLAY_TYPE_BADGE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType$OVERLAY_TYPE_BADGE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType$OVERLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class OverlayType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<OverlayType> ADAPTER = new s1(kotlin.jvm.internal.q.a(OverlayType.class), Syntax.PROTO_3, OVERLAY_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26690a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType$OVERLAY_TYPE_BADGE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OVERLAY_TYPE_BADGE extends OverlayType {

                @NotNull
                public static final OVERLAY_TYPE_BADGE INSTANCE = new OVERLAY_TYPE_BADGE();

                private OVERLAY_TYPE_BADGE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OVERLAY_TYPE_BADGE);
                }

                public final int hashCode() {
                    return 836601624;
                }

                public final String toString() {
                    return "OVERLAY_TYPE_BADGE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType$OVERLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OVERLAY_TYPE_INVALID extends OverlayType {

                @NotNull
                public static final OVERLAY_TYPE_INVALID INSTANCE = new OVERLAY_TYPE_INVALID();

                private OVERLAY_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OVERLAY_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -1173499860;
                }

                public final String toString() {
                    return "OVERLAY_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$Overlay$OverlayType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends OverlayType {
                public final int b;

                public Unrecognized(int i2) {
                    super(i2, null);
                    this.b = i2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
                }

                @Override // com.swiggy.gandalf.widgets.v2.BottomBar.Overlay.OverlayType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27050a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private OverlayType(int i2) {
                this.f26690a = i2;
            }

            @NotNull
            public static final OverlayType fromValue(int i2) {
                if (i2 != 0) {
                    return i2 != 1 ? new Unrecognized(i2) : OVERLAY_TYPE_BADGE.INSTANCE;
                }
                return OVERLAY_TYPE_INVALID.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF27050a() {
                return this.f26690a;
            }

            public /* synthetic */ OverlayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public Overlay() {
            this(null, null, null, null, null, 31, null);
        }

        public Overlay(@NotNull OverlayType overlayType, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.overlay_type = overlayType;
            this.style = itemStyle;
            this.background_color = str;
            this.text_color = str2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BOTTOM_BAR_VARIANT_INVALID", "BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR", "BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE", "BOTTOM_BAR_VARIANT_OVERLAY", "BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BottomBarVariant implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BottomBarVariant> ADAPTER = new l1(kotlin.jvm.internal.q.a(BottomBarVariant.class), Syntax.PROTO_3, BOTTOM_BAR_VARIANT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26687a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOTTOM_BAR_VARIANT_INVALID extends BottomBarVariant {

            @NotNull
            public static final BOTTOM_BAR_VARIANT_INVALID INSTANCE = new BOTTOM_BAR_VARIANT_INVALID();

            private BOTTOM_BAR_VARIANT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOTTOM_BAR_VARIANT_INVALID);
            }

            public final int hashCode() {
                return 36103461;
            }

            public final String toString() {
                return "BOTTOM_BAR_VARIANT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOTTOM_BAR_VARIANT_OVERLAY extends BottomBarVariant {

            @NotNull
            public static final BOTTOM_BAR_VARIANT_OVERLAY INSTANCE = new BOTTOM_BAR_VARIANT_OVERLAY();

            private BOTTOM_BAR_VARIANT_OVERLAY() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOTTOM_BAR_VARIANT_OVERLAY);
            }

            public final int hashCode() {
                return 1279997822;
            }

            public final String toString() {
                return "BOTTOM_BAR_VARIANT_OVERLAY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR extends BottomBarVariant {

            @NotNull
            public static final BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR INSTANCE = new BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR();

            private BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR);
            }

            public final int hashCode() {
                return -1126887548;
            }

            public final String toString() {
                return "BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE extends BottomBarVariant {

            @NotNull
            public static final BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE INSTANCE = new BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE();

            private BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE);
            }

            public final int hashCode() {
                return 2140656569;
            }

            public final String toString() {
                return "BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2 extends BottomBarVariant {

            @NotNull
            public static final BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2 INSTANCE = new BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2();

            private BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2);
            }

            public final int hashCode() {
                return -1642462921;
            }

            public final String toString() {
                return "BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static BottomBarVariant a(int i2) {
                if (i2 == 0) {
                    return BOTTOM_BAR_VARIANT_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR.INSTANCE;
                }
                if (i2 == 2) {
                    return BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_FTUE.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2.INSTANCE;
                }
                return BOTTOM_BAR_VARIANT_OVERLAY.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$BottomBarVariant;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BottomBarVariant {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.BottomBar.BottomBarVariant, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27050a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BottomBarVariant(int i2) {
            this.f26687a = i2;
        }

        @NotNull
        public static final BottomBarVariant fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27050a() {
            return this.f26687a;
        }

        public /* synthetic */ BottomBarVariant(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LAYOUT_ORIENTATION_INVALID", "LAYOUT_ORIENTATION_VERTICAL", "LAYOUT_ORIENTATION_HORIZONTAL", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$LAYOUT_ORIENTATION_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$LAYOUT_ORIENTATION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$LAYOUT_ORIENTATION_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LayoutOrientation implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LayoutOrientation> ADAPTER = new o1(kotlin.jvm.internal.q.a(LayoutOrientation.class), Syntax.PROTO_3, LAYOUT_ORIENTATION_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26688a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$LAYOUT_ORIENTATION_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LAYOUT_ORIENTATION_HORIZONTAL extends LayoutOrientation {

            @NotNull
            public static final LAYOUT_ORIENTATION_HORIZONTAL INSTANCE = new LAYOUT_ORIENTATION_HORIZONTAL();

            private LAYOUT_ORIENTATION_HORIZONTAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LAYOUT_ORIENTATION_HORIZONTAL);
            }

            public final int hashCode() {
                return -2072333801;
            }

            public final String toString() {
                return "LAYOUT_ORIENTATION_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$LAYOUT_ORIENTATION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LAYOUT_ORIENTATION_INVALID extends LayoutOrientation {

            @NotNull
            public static final LAYOUT_ORIENTATION_INVALID INSTANCE = new LAYOUT_ORIENTATION_INVALID();

            private LAYOUT_ORIENTATION_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LAYOUT_ORIENTATION_INVALID);
            }

            public final int hashCode() {
                return -678641468;
            }

            public final String toString() {
                return "LAYOUT_ORIENTATION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$LAYOUT_ORIENTATION_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LAYOUT_ORIENTATION_VERTICAL extends LayoutOrientation {

            @NotNull
            public static final LAYOUT_ORIENTATION_VERTICAL INSTANCE = new LAYOUT_ORIENTATION_VERTICAL();

            private LAYOUT_ORIENTATION_VERTICAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LAYOUT_ORIENTATION_VERTICAL);
            }

            public final int hashCode() {
                return 2123985449;
            }

            public final String toString() {
                return "LAYOUT_ORIENTATION_VERTICAL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$LayoutOrientation;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LayoutOrientation {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.BottomBar.LayoutOrientation, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27050a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LayoutOrientation(int i2) {
            this.f26688a = i2;
        }

        @NotNull
        public static final LayoutOrientation fromValue(int i2) {
            if (i2 == 0) {
                return LAYOUT_ORIENTATION_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : LAYOUT_ORIENTATION_HORIZONTAL.INSTANCE;
            }
            return LAYOUT_ORIENTATION_VERTICAL.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27050a() {
            return this.f26688a;
        }

        public /* synthetic */ LayoutOrientation(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$IconOpacity;", "Lcom/squareup/wire/Message;", "", "", "overlay", "shadow", "Lokio/ByteString;", "unknownFields", "<init>", "(FFLokio/ByteString;)V", "F", "getOverlay", "()F", "getShadow", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class IconOpacity extends Message {

        @NotNull
        public static final ProtoAdapter<IconOpacity> ADAPTER = new n1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IconOpacity.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomBar.IconOpacity", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bottom_bar.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final float overlay;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float shadow;

        public /* synthetic */ IconOpacity(float f2, float f3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static IconOpacity a(IconOpacity iconOpacity, ByteString byteString) {
            float f2 = iconOpacity.overlay;
            float f3 = iconOpacity.shadow;
            iconOpacity.getClass();
            return new IconOpacity(f2, f3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IconOpacity)) {
                return false;
            }
            IconOpacity iconOpacity = (IconOpacity) obj;
            return Intrinsics.e(unknownFields(), iconOpacity.unknownFields()) && this.overlay == iconOpacity.overlay && this.shadow == iconOpacity.shadow;
        }

        public final float getOverlay() {
            return this.overlay;
        }

        public final float getShadow() {
            return this.shadow;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.shadow) + androidx.appcompat.widget.a1.c(this.overlay, unknownFields().hashCode() * 37, 37);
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
            com.google.android.gms.internal.ads.a.p("overlay=", this.overlay, arrayList);
            com.google.android.gms.internal.ads.a.p("shadow=", this.shadow, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "IconOpacity{", "}", null, 56);
        }

        public IconOpacity() {
            this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
        }

        public IconOpacity(float f2, float f3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.overlay = f2;
            this.shadow = f3;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$StrokeDetails;", "Lcom/squareup/wire/Message;", "", "", "radius", ComposeSessionReplayConstants.CSS.WIDTH, "", "hexcolor", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;Lokio/ByteString;)V", "I", "getRadius", "()I", "getWidth", "Ljava/lang/String;", "getHexcolor", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StrokeDetails extends Message {

        @NotNull
        public static final ProtoAdapter<StrokeDetails> ADAPTER = new t1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StrokeDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomBar.StrokeDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bottom_bar.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String hexcolor;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int width;

        public /* synthetic */ StrokeDetails(int i2, int i3, String str, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static StrokeDetails a(StrokeDetails strokeDetails, ByteString byteString) {
            int i2 = strokeDetails.radius;
            int i3 = strokeDetails.width;
            String str = strokeDetails.hexcolor;
            strokeDetails.getClass();
            return new StrokeDetails(i2, i3, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StrokeDetails)) {
                return false;
            }
            StrokeDetails strokeDetails = (StrokeDetails) obj;
            return Intrinsics.e(unknownFields(), strokeDetails.unknownFields()) && this.radius == strokeDetails.radius && this.width == strokeDetails.width && Intrinsics.e(this.hexcolor, strokeDetails.hexcolor);
        }

        @NotNull
        public final String getHexcolor() {
            return this.hexcolor;
        }

        public final int getRadius() {
            return this.radius;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.hexcolor.hashCode() + androidx.camera.camera2.internal.l.b(this.width, androidx.camera.camera2.internal.l.b(this.radius, unknownFields().hashCode() * 37, 37), 37);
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
            com.appsflyer.internal.k.q(this.radius, "radius=", arrayList);
            com.appsflyer.internal.k.q(this.width, "width=", arrayList);
            com.google.android.gms.internal.ads.a.v("hexcolor=", Internal.sanitize(this.hexcolor), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "StrokeDetails{", "}", null, 56);
        }

        public StrokeDetails() {
            this(0, 0, null, null, 15, null);
        }

        public StrokeDetails(int i2, int i3, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.radius = i2;
            this.width = i3;
            this.hexcolor = str;
        }
    }

    public BottomBar() {
        this(null, null, null, null, null, null, 63, null);
    }

    public BottomBar(@NotNull List<Options> list, @NotNull BottomBarVariant bottomBarVariant, @NotNull LayoutOrientation layoutOrientation, @NotNull String str, ContainerStyle containerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.variant = bottomBarVariant;
        this.orientation = layoutOrientation;
        this.widget_id = str;
        this.container_style = containerStyle;
        this.options = Internal.immutableCopyOf("options", list);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b$\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b(\u0010!R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "selected_background_details", "unselected_background_details", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$StrokeDetails;", "selected_stroke_details", "unselected_stroke_details", "", "selected_text_color", "unselected_text_color", "selected_asset_id", "unselected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "top_linear_gradient", "background_overlay_color", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$IconOpacity;", "selected_icon_opacity", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/BottomBar$StrokeDetails;Lcom/swiggy/gandalf/widgets/v2/BottomBar$StrokeDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/BottomBar$IconOpacity;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getSelected_background_details", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getUnselected_background_details", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$StrokeDetails;", "getSelected_stroke_details", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$StrokeDetails;", "getUnselected_stroke_details", "Ljava/lang/String;", "getSelected_text_color", "()Ljava/lang/String;", "getUnselected_text_color", "getSelected_asset_id", "getUnselected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getTop_linear_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground_overlay_color", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$IconOpacity;", "getSelected_icon_opacity", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$IconOpacity;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ThemeConfig extends Message {

        @NotNull
        public static final ProtoAdapter<ThemeConfig> ADAPTER = new u1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomBar.ThemeConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bottom_bar.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundOverlayColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String background_overlay_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String selected_asset_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "selectedBackgroundDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final BackgroundDetails selected_background_details;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$IconOpacity#ADAPTER", jsonName = "selectedIconOpacity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final IconOpacity selected_icon_opacity;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$StrokeDetails#ADAPTER", jsonName = "selectedStrokeDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final StrokeDetails selected_stroke_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String selected_text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "topLinearGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final LinearGradient top_linear_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String unselected_asset_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "unselectedBackgroundDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final BackgroundDetails unselected_background_details;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$StrokeDetails#ADAPTER", jsonName = "unselectedStrokeDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final StrokeDetails unselected_stroke_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String unselected_text_color;

        public /* synthetic */ ThemeConfig(BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, String str, String str2, String str3, String str4, LinearGradient linearGradient, String str5, IconOpacity iconOpacity, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : backgroundDetails, (i2 & 2) != 0 ? null : backgroundDetails2, (i2 & 4) != 0 ? null : strokeDetails, (i2 & 8) != 0 ? null : strokeDetails2, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? null : linearGradient, (i2 & 512) == 0 ? str5 : "", (i2 & 1024) == 0 ? iconOpacity : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
        }

        public static ThemeConfig a(ThemeConfig themeConfig, BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, LinearGradient linearGradient, IconOpacity iconOpacity, ByteString byteString) {
            String str = themeConfig.selected_text_color;
            String str2 = themeConfig.unselected_text_color;
            String str3 = themeConfig.selected_asset_id;
            String str4 = themeConfig.unselected_asset_id;
            String str5 = themeConfig.background_overlay_color;
            themeConfig.getClass();
            return new ThemeConfig(backgroundDetails, backgroundDetails2, strokeDetails, strokeDetails2, str, str2, str3, str4, linearGradient, str5, iconOpacity, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ThemeConfig)) {
                return false;
            }
            ThemeConfig themeConfig = (ThemeConfig) obj;
            return Intrinsics.e(unknownFields(), themeConfig.unknownFields()) && Intrinsics.e(this.selected_background_details, themeConfig.selected_background_details) && Intrinsics.e(this.unselected_background_details, themeConfig.unselected_background_details) && Intrinsics.e(this.selected_stroke_details, themeConfig.selected_stroke_details) && Intrinsics.e(this.unselected_stroke_details, themeConfig.unselected_stroke_details) && Intrinsics.e(this.selected_text_color, themeConfig.selected_text_color) && Intrinsics.e(this.unselected_text_color, themeConfig.unselected_text_color) && Intrinsics.e(this.selected_asset_id, themeConfig.selected_asset_id) && Intrinsics.e(this.unselected_asset_id, themeConfig.unselected_asset_id) && Intrinsics.e(this.top_linear_gradient, themeConfig.top_linear_gradient) && Intrinsics.e(this.background_overlay_color, themeConfig.background_overlay_color) && Intrinsics.e(this.selected_icon_opacity, themeConfig.selected_icon_opacity);
        }

        @NotNull
        public final String getBackground_overlay_color() {
            return this.background_overlay_color;
        }

        @NotNull
        public final String getSelected_asset_id() {
            return this.selected_asset_id;
        }

        public final BackgroundDetails getSelected_background_details() {
            return this.selected_background_details;
        }

        public final IconOpacity getSelected_icon_opacity() {
            return this.selected_icon_opacity;
        }

        public final StrokeDetails getSelected_stroke_details() {
            return this.selected_stroke_details;
        }

        @NotNull
        public final String getSelected_text_color() {
            return this.selected_text_color;
        }

        public final LinearGradient getTop_linear_gradient() {
            return this.top_linear_gradient;
        }

        @NotNull
        public final String getUnselected_asset_id() {
            return this.unselected_asset_id;
        }

        public final BackgroundDetails getUnselected_background_details() {
            return this.unselected_background_details;
        }

        public final StrokeDetails getUnselected_stroke_details() {
            return this.unselected_stroke_details;
        }

        @NotNull
        public final String getUnselected_text_color() {
            return this.unselected_text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            BackgroundDetails backgroundDetails = this.selected_background_details;
            int iHashCode2 = (iHashCode + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
            BackgroundDetails backgroundDetails2 = this.unselected_background_details;
            int iHashCode3 = (iHashCode2 + (backgroundDetails2 != null ? backgroundDetails2.hashCode() : 0)) * 37;
            StrokeDetails strokeDetails = this.selected_stroke_details;
            int iHashCode4 = (iHashCode3 + (strokeDetails != null ? strokeDetails.hashCode() : 0)) * 37;
            StrokeDetails strokeDetails2 = this.unselected_stroke_details;
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode4 + (strokeDetails2 != null ? strokeDetails2.hashCode() : 0)) * 37, 37, this.selected_text_color), 37, this.unselected_text_color), 37, this.selected_asset_id), 37, this.unselected_asset_id);
            LinearGradient linearGradient = this.top_linear_gradient;
            int iB2 = defpackage.w.b((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.background_overlay_color);
            IconOpacity iconOpacity = this.selected_icon_opacity;
            int iHashCode5 = iB2 + (iconOpacity != null ? iconOpacity.hashCode() : 0);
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
            BackgroundDetails backgroundDetails = this.selected_background_details;
            if (backgroundDetails != null) {
                arrayList.add("selected_background_details=" + backgroundDetails);
            }
            BackgroundDetails backgroundDetails2 = this.unselected_background_details;
            if (backgroundDetails2 != null) {
                arrayList.add("unselected_background_details=" + backgroundDetails2);
            }
            StrokeDetails strokeDetails = this.selected_stroke_details;
            if (strokeDetails != null) {
                arrayList.add("selected_stroke_details=" + strokeDetails);
            }
            StrokeDetails strokeDetails2 = this.unselected_stroke_details;
            if (strokeDetails2 != null) {
                arrayList.add("unselected_stroke_details=" + strokeDetails2);
            }
            com.google.android.gms.internal.ads.a.v("selected_text_color=", Internal.sanitize(this.selected_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_text_color=", Internal.sanitize(this.unselected_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_asset_id=", Internal.sanitize(this.selected_asset_id), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_asset_id=", Internal.sanitize(this.unselected_asset_id), arrayList);
            LinearGradient linearGradient = this.top_linear_gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("top_linear_gradient=", linearGradient, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_overlay_color=", Internal.sanitize(this.background_overlay_color), arrayList);
            IconOpacity iconOpacity = this.selected_icon_opacity;
            if (iconOpacity != null) {
                arrayList.add("selected_icon_opacity=" + iconOpacity);
            }
            return CollectionsKt.b0(arrayList, ", ", "ThemeConfig{", "}", null, 56);
        }

        public ThemeConfig() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }

        public ThemeConfig(BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, LinearGradient linearGradient, @NotNull String str5, IconOpacity iconOpacity, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.selected_background_details = backgroundDetails;
            this.unselected_background_details = backgroundDetails2;
            this.selected_stroke_details = strokeDetails;
            this.unselected_stroke_details = strokeDetails2;
            this.selected_text_color = str;
            this.unselected_text_color = str2;
            this.selected_asset_id = str3;
            this.unselected_asset_id = str4;
            this.top_linear_gradient = linearGradient;
            this.background_overlay_color = str5;
            this.selected_icon_opacity = iconOpacity;
        }
    }
}
