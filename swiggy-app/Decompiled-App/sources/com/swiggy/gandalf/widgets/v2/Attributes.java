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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Attributes;", "Lcom/squareup/wire/Message;", "", "", "portion_size", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "spice_level", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "veg_classifier", "accompaniments", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;Lcom/swiggy/gandalf/widgets/v2/VegClassifier;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getPortion_size", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "getSpice_level", "()Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getAccompaniments", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Attributes extends Message {

    @NotNull
    public static final ProtoAdapter<Attributes> ADAPTER = new h0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Attributes.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Attributes", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cart_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String accompaniments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "portionSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String portion_size;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SpiceLevel#ADAPTER", jsonName = "spiceLevel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final SpiceLevel spice_level;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final VegClassifier veg_classifier;

    public /* synthetic */ Attributes(String str, SpiceLevel spiceLevel, VegClassifier vegClassifier, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? SpiceLevel.SPICE_LEVEL_INVALID.INSTANCE : spiceLevel, (i2 & 4) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Attributes a(Attributes attributes, ByteString byteString) {
        String str = attributes.portion_size;
        SpiceLevel spiceLevel = attributes.spice_level;
        VegClassifier vegClassifier = attributes.veg_classifier;
        String str2 = attributes.accompaniments;
        attributes.getClass();
        return new Attributes(str, spiceLevel, vegClassifier, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Attributes)) {
            return false;
        }
        Attributes attributes = (Attributes) obj;
        return Intrinsics.e(unknownFields(), attributes.unknownFields()) && Intrinsics.e(this.portion_size, attributes.portion_size) && Intrinsics.e(this.spice_level, attributes.spice_level) && Intrinsics.e(this.veg_classifier, attributes.veg_classifier) && Intrinsics.e(this.accompaniments, attributes.accompaniments);
    }

    @NotNull
    public final String getAccompaniments() {
        return this.accompaniments;
    }

    @NotNull
    public final String getPortion_size() {
        return this.portion_size;
    }

    @NotNull
    public final SpiceLevel getSpice_level() {
        return this.spice_level;
    }

    @NotNull
    public final VegClassifier getVeg_classifier() {
        return this.veg_classifier;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.accompaniments.hashCode() + ((this.veg_classifier.hashCode() + ((this.spice_level.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.portion_size)) * 37)) * 37);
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
        com.google.android.gms.internal.ads.a.v("portion_size=", Internal.sanitize(this.portion_size), arrayList);
        arrayList.add("spice_level=" + this.spice_level);
        arrayList.add("veg_classifier=" + this.veg_classifier);
        com.google.android.gms.internal.ads.a.v("accompaniments=", Internal.sanitize(this.accompaniments), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Attributes{", "}", null, 56);
    }

    public Attributes() {
        this(null, null, null, null, null, 31, null);
    }

    public Attributes(@NotNull String str, @NotNull SpiceLevel spiceLevel, @NotNull VegClassifier vegClassifier, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.portion_size = str;
        this.spice_level = spiceLevel;
        this.veg_classifier = vegClassifier;
        this.accompaniments = str2;
    }
}
