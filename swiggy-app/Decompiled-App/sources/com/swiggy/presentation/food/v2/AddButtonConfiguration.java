package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddButtonConfiguration;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "icon", "", "hidden", "Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "action", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/AddButtonIcon;ZLcom/swiggy/presentation/food/v2/AddButtonActionType;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "getIcon", "()Lcom/swiggy/presentation/food/v2/AddButtonIcon;", "Z", "getHidden", "()Z", "Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "getAction", "()Lcom/swiggy/presentation/food/v2/AddButtonActionType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddButtonConfiguration extends Message {

    @NotNull
    public static final ProtoAdapter<AddButtonConfiguration> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddButtonConfiguration.class), "type.googleapis.com/swiggy.presentation.food.v2.AddButtonConfiguration", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddButtonActionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final AddButtonActionType action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean hidden;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddButtonIcon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final AddButtonIcon icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ AddButtonConfiguration(String str, AddButtonIcon addButtonIcon, boolean z, AddButtonActionType addButtonActionType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? AddButtonIcon.ADD_BUTTON_ICON_INVALID.INSTANCE : addButtonIcon, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? AddButtonActionType.ADD_BUTTON_ACTION_TYPE_INVALID.INSTANCE : addButtonActionType, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddButtonConfiguration a(AddButtonConfiguration addButtonConfiguration, ByteString byteString) {
        String str = addButtonConfiguration.text;
        AddButtonIcon addButtonIcon = addButtonConfiguration.icon;
        boolean z = addButtonConfiguration.hidden;
        AddButtonActionType addButtonActionType = addButtonConfiguration.action;
        addButtonConfiguration.getClass();
        return new AddButtonConfiguration(str, addButtonIcon, z, addButtonActionType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddButtonConfiguration)) {
            return false;
        }
        AddButtonConfiguration addButtonConfiguration = (AddButtonConfiguration) obj;
        return Intrinsics.e(unknownFields(), addButtonConfiguration.unknownFields()) && Intrinsics.e(this.text, addButtonConfiguration.text) && Intrinsics.e(this.icon, addButtonConfiguration.icon) && this.hidden == addButtonConfiguration.hidden && Intrinsics.e(this.action, addButtonConfiguration.action);
    }

    @NotNull
    public final AddButtonActionType getAction() {
        return this.action;
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    @NotNull
    public final AddButtonIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.action.hashCode() + defpackage.w.c((this.icon.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text)) * 37, 37, this.hidden);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        arrayList.add("icon=" + this.icon);
        com.appsflyer.internal.k.y("hidden=", arrayList, this.hidden);
        arrayList.add("action=" + this.action);
        return CollectionsKt.b0(arrayList, ", ", "AddButtonConfiguration{", "}", null, 56);
    }

    public AddButtonConfiguration() {
        this(null, null, false, null, null, 31, null);
    }

    public AddButtonConfiguration(@NotNull String str, @NotNull AddButtonIcon addButtonIcon, boolean z, @NotNull AddButtonActionType addButtonActionType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.icon = addButtonIcon;
        this.hidden = z;
        this.action = addButtonActionType;
    }
}
